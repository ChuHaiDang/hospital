import { Component, OnInit } from '@angular/core';
import { AuthService } from './services/auth.service';
import { User } from './shared/models/user.model';
import { RoleName } from './shared/models/role-name';
import { Router } from '@angular/router';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html'
})
export class AppComponent implements OnInit {
  title = 'Clinic Booking';
  currentUser: User | null = null;
  currentYear = new Date().getFullYear();

  constructor(private authService: AuthService, private router: Router) {}

  ngOnInit(): void {
    this.authService.currentUser$.subscribe(user => {
      this.currentUser = user;
    });
  }

  get isLoggedIn(): boolean {
    return !!this.currentUser;
  }

  hasRole(role: RoleName): boolean {
    return this.currentUser?.role === role;
  }

  logout(): void {
    this.authService.logout().subscribe(() => {
      this.router.navigate(['/login']);
    });
  }
}
