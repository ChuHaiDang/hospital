import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { ExamPackage } from '../shared/models/exam-package.model';

@Injectable({ providedIn: 'root' })
export class ExamPackageService {

  constructor(private http: HttpClient) {}

  getAll(): Observable<ExamPackage[]> {
    return this.http.get<ExamPackage[]>(`${environment.apiUrl}/admin/exam-packages`);
  }

  create(pkg: ExamPackage): Observable<ExamPackage> {
    return this.http.post<ExamPackage>(`${environment.apiUrl}/admin/exam-packages`, pkg);
  }

  update(id: number, pkg: ExamPackage): Observable<ExamPackage> {
    return this.http.put<ExamPackage>(`${environment.apiUrl}/admin/exam-packages/${id}`, pkg);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${environment.apiUrl}/admin/exam-packages/${id}`);
  }
}
