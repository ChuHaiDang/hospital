import { Component, OnInit } from '@angular/core';
import { Doctor } from '../../shared/models/doctor.model';
import { DoctorService } from '../../services/doctor.service';
import { Department } from '../../shared/models/department.model';
import { DepartmentService } from '../../services/department.service';

@Component({
  selector: 'app-admin-doctors',
  templateUrl: './admin-doctors.component.html'
})
export class AdminDoctorsComponent implements OnInit {

  doctors: Doctor[] = [];
  departments: Department[] = [];
  loading = false;
  editing: Doctor | null = null;
  form: Doctor = {
    id: 0, fullName: '', phone: '', email: '', maxPatientsPerDay: 10,
    trainingProcess: '', description: '', basePrice: 300000, departmentId: undefined
  };

  constructor(
    private doctorService: DoctorService,
    private departmentService: DepartmentService
  ) {}

  ngOnInit(): void {
    this.departmentService.getAllAdmin().subscribe(d => this.departments = d);
    this.load();
  }

  load(): void {
    this.loading = true;
    this.doctorService.getAll().subscribe({
      next: res => { this.doctors = res; this.loading = false; },
      error: () => { this.loading = false; }
    });
  }

  startCreate(): void {
    this.editing = null;
    this.form = {
      id: 0,
      fullName: '',
      phone: '',
      email: '',
      maxPatientsPerDay: 10,
      trainingProcess: '',
      description: '',
      basePrice: 300000,
      departmentId: this.departments[0]?.id
    };
  }

  startEdit(doc: Doctor): void {
    this.editing = doc;
    this.form = { ...doc };
  }

  save(): void {
    if (!this.form.fullName) return;

    const payload: Doctor = { ...this.form };
    if (!this.editing) {
      this.doctorService.create(payload).subscribe(() => this.load());
    } else {
      this.doctorService.update(this.editing.id, payload).subscribe(() => this.load());
    }
  }

  delete(doc: Doctor): void {
    if (!confirm(`Xoá bác sĩ ${doc.fullName}?`)) return;
    this.doctorService.delete(doc.id).subscribe(() => this.load());
  }
}
