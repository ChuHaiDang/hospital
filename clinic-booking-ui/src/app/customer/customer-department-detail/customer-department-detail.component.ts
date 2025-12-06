import { Component, OnInit } from '@angular/core';
import { Department } from '../../shared/models/department.model';
import { Doctor } from '../../shared/models/doctor.model';
import { ExamPackage } from '../../shared/models/exam-package.model';
import { ActivatedRoute, Router } from '@angular/router';
import { DepartmentService } from '../../services/department.service';

@Component({
  selector: 'app-customer-department-detail',
  templateUrl: './customer-department-detail.component.html'
})
export class CustomerDepartmentDetailComponent implements OnInit {

  departmentId!: number;
  department: Department | null = null;
  doctors: Doctor[] = [];
  packages: ExamPackage[] = [];
  loading = false;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private departmentService: DepartmentService
  ) {}

  ngOnInit(): void {
    this.departmentId = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;

    this.departmentService.getAllPublic().subscribe(all => {
      this.department = all.find(d => d.id === this.departmentId) || null;
    });

    this.departmentService.getDoctorsByDepartment(this.departmentId).subscribe(d => this.doctors = d);
    this.departmentService.getExamPackagesByDepartment(this.departmentId).subscribe(p => {
      this.packages = p;
      this.loading = false;
    });
  }

  book(pkg: ExamPackage, doctor?: Doctor): void {
    this.router.navigate(['/customer/book'], {
      queryParams: {
        departmentId: this.departmentId,
        doctorId: doctor?.id,
        examPackageId: pkg.id
      }
    });
  }
}
