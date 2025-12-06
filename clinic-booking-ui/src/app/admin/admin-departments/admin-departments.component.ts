import { Component, OnInit } from '@angular/core';
import { Department } from '../../shared/models/department.model';
import { DepartmentService } from '../../services/department.service';

@Component({
  selector: 'app-admin-departments',
  templateUrl: './admin-departments.component.html'
})
export class AdminDepartmentsComponent implements OnInit {

  departments: Department[] = [];
  loading = false;
  editing: Department | null = null;
  form: Department = { id: 0, name: '', description: '', imageUrl: '' };

  constructor(private departmentService: DepartmentService) {}

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.departmentService.getAllAdmin().subscribe({
      next: res => { this.departments = res; this.loading = false; },
      error: () => { this.loading = false; }
    });
  }

  startCreate(): void {
    this.editing = null;
    this.form = { id: 0, name: '', description: '', imageUrl: '' };
  }

  startEdit(dept: Department): void {
    this.editing = dept;
    this.form = { ...dept };
  }

  save(): void {
    const payload: Department = { ...this.form };
    if (!payload.name) return;

    if (!this.editing) {
      this.departmentService.create(payload).subscribe(() => this.load());
    } else {
      this.departmentService.update(this.editing.id, payload).subscribe(() => this.load());
    }
  }

  delete(dept: Department): void {
    if (!confirm(`Xoá chuyên khoa ${dept.name}?`)) return;
    this.departmentService.delete(dept.id).subscribe(() => this.load());
  }
}
