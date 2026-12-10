import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { CreateUser, User } from '../models/user';

@Injectable({ providedIn: 'root' })
export class UserService {
  private readonly http = inject(HttpClient);
  private readonly api = '/api/user';

  getAllUsers(): Observable<User[]> {
    return this.http.get<User[]>(this.api + '/all');
  }

  createUser(user: CreateUser): Observable<User> {
    return this.http.post<User>(this.api + '/create', user);
  }
}
