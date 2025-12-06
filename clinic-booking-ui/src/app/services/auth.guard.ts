import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, Router, RouterStateSnapshot } from '@angular/router';
import { AuthService } from './auth.service';
import { RoleName } from '../shared/models/role-name';

@Injectable({ providedIn: 'root' })
export class AuthGuard implements CanActivate {

  constructor(private authService: AuthService, private router: Router) {}

  canActivate(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): boolean {
    const user = this.authService.currentUser;
    if (!user) {
      this.router.navigate(['/login'], { queryParams: { returnUrl: state.url } });
      return false;
    }
    const allowedRoles = route.data['roles'] as RoleName[] | undefined;
    if (allowedRoles && !allowedRoles.includes(user.role)) {
      this.router.navigate(['/home']);
      return false;
    }
    return true;
  }
}
