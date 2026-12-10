import { Routes } from '@angular/router';
import { NewUserComponent } from './components/new-user/new-user.component';
import { UserComponent } from './components/user/user.component';

export const routes: Routes = [
  { path: '', pathMatch: 'full', redirectTo: 'users' },
  { path: 'users', component: UserComponent, title: 'Пользователи · Справочник' },
  { path: 'user/new', component: NewUserComponent, title: 'Новый пользователь · Справочник' },
  { path: '**', redirectTo: 'users' },
];
