import { Component, OnInit } from '@angular/core';
import { Department } from '../../shared/models/department.model';
import { DepartmentService } from '../../services/department.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-customer-home',
  templateUrl: './customer-home.component.html'
})
export class CustomerHomeComponent implements OnInit {

  departments: Department[] = [];
  loading = false;

  constructor(
    private departmentService: DepartmentService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loading = true;
    this.departmentService.getAllPublic().subscribe({
      next: res => { this.departments = res; this.loading = false; },
      error: () => { this.loading = false; }
    });
  }

  viewDetail(dept: Department): void {
    this.router.navigate(['/customer/departments', dept.id]);
  }
}
