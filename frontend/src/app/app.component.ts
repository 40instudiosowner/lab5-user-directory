import { Component } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterLink, RouterOutlet],
  template: `
    <header class="site-header">
      <div class="page-width">
        <a routerLink="/users">Справочник пользователей</a>
      </div>
    </header>
    <main class="page-width">
      <router-outlet />
    </main>
  `,
})
export class AppComponent {}
