import { Component, OnInit, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { finalize } from 'rxjs';
import { MaterialModule } from '../../material.module';
import { User } from '../../models/user';
import { UserService } from '../../services/user.service';

@Component({
  selector: 'app-user',
  imports: [RouterLink, MaterialModule],
  templateUrl: './user.component.html',
  styleUrl: './user.component.css',
})
export class UserComponent implements OnInit {
  private readonly service = inject(UserService);
  readonly users = signal<User[]>([]);
  readonly loading = signal(false);
  readonly failed = signal(false);

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading.set(true);
    this.failed.set(false);
    this.service.getAllUsers().pipe(
      finalize(() => this.loading.set(false)),
    ).subscribe({
      next: users => this.users.set(users),
      error: () => this.failed.set(true),
    });
  }
}
