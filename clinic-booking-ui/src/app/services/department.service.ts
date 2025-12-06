import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Department } from '../shared/models/department.model';
import { Doctor } from '../shared/models/doctor.model';
import { ExamPackage } from '../shared/models/exam-package.model';

@Injectable({ providedIn: 'root' })
export class DepartmentService {

  constructor(private http: HttpClient) {}

  getAllPublic(): Observable<Department[]> {
    return this.http.get<Department[]>(`${environment.apiUrl}/public/departments`);
  }

  getAllAdmin(): Observable<Department[]> {
    return this.http.get<Department[]>(`${environment.apiUrl}/admin/departments`);
  }

  create(dept: Department): Observable<Department> {
    return this.http.post<Department>(`${environment.apiUrl}/admin/departments`, dept);
  }

  update(id: number, dept: Department): Observable<Department> {
    return this.http.put<Department>(`${environment.apiUrl}/admin/departments/${id}`, dept);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${environment.apiUrl}/admin/departments/${id}`);
  }

  getDoctorsByDepartment(departmentId: number): Observable<Doctor[]> {
    return this.http.get<Doctor[]>(`${environment.apiUrl}/public/departments/${departmentId}/doctors`);
  }

  getExamPackagesByDepartment(departmentId: number): Observable<ExamPackage[]> {
    return this.http.get<ExamPackage[]>(`${environment.apiUrl}/public/departments/${departmentId}/exam-packages`);
  }
}
