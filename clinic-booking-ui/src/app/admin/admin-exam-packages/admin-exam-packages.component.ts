import { Component, OnInit } from '@angular/core';
import { ExamPackage } from '../../shared/models/exam-package.model';
import { ExamPackageService } from '../../services/exam-package.service';
import { Department } from '../../shared/models/department.model';
import { DepartmentService } from '../../services/department.service';

@Component({
  selector: 'app-admin-exam-packages',
  templateUrl: './admin-exam-packages.component.html'
})
export class AdminExamPackagesComponent implements OnInit {

  packages: ExamPackage[] = [];
  departments: Department[] = [];
  loading = false;
  editing: ExamPackage | null = null;
  form: ExamPackage = {
    id: 0, name: '', description: '', price: 500000, scheduleDescription: '', departmentId: undefined
  };

  constructor(
    private examPackageService: ExamPackageService,
    private departmentService: DepartmentService
  ) {}

  ngOnInit(): void {
    this.departmentService.getAllAdmin().subscribe(d => this.departments = d);
    this.load();
  }

  load(): void {
    this.loading = true;
    this.examPackageService.getAll().subscribe({
      next: res => { this.packages = res; this.loading = false; },
      error: () => { this.loading = false; }
    });
  }

  startCreate(): void {
    this.editing = null;
    this.form = {
      id: 0,
      name: '',
      description: '',
      price: 500000,
      scheduleDescription: '',
      departmentId: this.departments[0]?.id
    };
  }

  startEdit(pkg: ExamPackage): void {
    this.editing = pkg;
    this.form = { ...pkg };
  }

  save(): void {
    if (!this.form.name || !this.form.departmentId) return;
    const payload: ExamPackage = { ...this.form };

    if (!this.editing) {
      this.examPackageService.create(payload).subscribe(() => this.load());
    } else {
      this.examPackageService.update(this.editing.id, payload).subscribe(() => this.load());
    }
  }

  delete(pkg: ExamPackage): void {
    if (!confirm(`Xoá gói khám ${pkg.name}?`)) return;
    this.examPackageService.delete(pkg.id).subscribe(() => this.load());
  }
}
