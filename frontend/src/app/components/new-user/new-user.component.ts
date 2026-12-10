import { HttpErrorResponse } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { finalize } from 'rxjs';
import { MaterialModule } from '../../material.module';
import { UserService } from '../../services/user.service';

@Component({
  selector: 'app-new-user',
  imports: [ReactiveFormsModule, RouterLink, MaterialModule],
  templateUrl: './new-user.component.html',
  styleUrl: './new-user.component.css',
})
export class NewUserComponent {
  private readonly builder = inject(NonNullableFormBuilder);
  private readonly router = inject(Router);
  private readonly service = inject(UserService);
  readonly saving = signal(false);
  readonly error = signal('');

  readonly form = this.builder.group({
    firstname: ['', [Validators.required, Validators.pattern(/\S/), Validators.maxLength(60)]],
    lastname: ['', [Validators.required, Validators.pattern(/\S/), Validators.maxLength(60)]],
    username: ['', [Validators.required, Validators.pattern(/^[A-Za-z0-9_.-]{3,32}$/)]],
    email: ['', [Validators.required, Validators.email, Validators.maxLength(254)]],
    password: ['', [Validators.required, Validators.minLength(8), Validators.maxLength(72)]],
    bio: ['', [Validators.maxLength(300)]],
  });

  submit(): void {
    if (this.saving()) return;

    this.error.set('');
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const user = this.form.getRawValue();
    if (!user.password.trim() || new TextEncoder().encode(user.password).length > 72) {
      this.error.set('Пароль должен содержать непробельный символ и занимать до 72 байт UTF-8.');
      return;
    }

    this.saving.set(true);
    this.service.createUser(user).pipe(
      finalize(() => this.saving.set(false)),
    ).subscribe({
      next: () => void this.router.navigate(['/users']),
      error: (error: HttpErrorResponse) => {
        if (error.status === 409) {
          this.error.set('Этот логин или адрес уже используется.');
        } else if (error.status === 400) {
          this.error.set('Проверьте значения полей и попробуйте снова.');
        } else {
          this.error.set('Не удалось сохранить пользователя. Повторите попытку.');
        }
      },
    });
  }
}
