import { Component, OnInit } from '@angular/core';
import { AuthService } from '../services/auth.service';
import { DepartmentService } from '../services/department.service';
import { Department } from '../shared/models/department.model';
import { Router } from '@angular/router';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html'
})
export class HomeComponent implements OnInit {

  departments: Department[] = [];
  loading = false;

  constructor(
    public authService: AuthService,
    private deptService: DepartmentService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loading = true;
    this.deptService.getAllPublic().subscribe({
      next: res => { this.departments = res; this.loading = false; },
      error: () => { this.loading = false; }
    });
  }

  goToDepartment(dept: Department): void {
    this.router.navigate(['/customer/departments', dept.id]);
  }
}
