import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { HomeComponent } from './home/home.component';
import { LoginComponent } from './auth/login/login.component';
import { AdminDashboardComponent } from './admin/admin-dashboard/admin-dashboard.component';
import { AdminAccountsComponent } from './admin/admin-accounts/admin-accounts.component';
import { AdminDepartmentsComponent } from './admin/admin-departments/admin-departments.component';
import { AdminDoctorsComponent } from './admin/admin-doctors/admin-doctors.component';
import { AdminExamPackagesComponent } from './admin/admin-exam-packages/admin-exam-packages.component';
import { CustomerHomeComponent } from './customer/customer-home/customer-home.component';
import { CustomerDepartmentDetailComponent } from './customer/customer-department-detail/customer-department-detail.component';
import { CustomerAppointmentBookComponent } from './customer/customer-appointment-book/customer-appointment-book.component';
import { CustomerAppointmentHistoryComponent } from './customer/customer-appointment-history/customer-appointment-history.component';
import { CustomerMedicalRecordsComponent } from './customer/customer-medical-records/customer-medical-records.component';
import { DoctorScheduleComponent } from './doctor/doctor-schedule/doctor-schedule.component';
import { AuthGuard } from './services/auth.guard';
import {AnalysAdminComponent} from "./admin/admin-analys/analys-admin.component";

const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: HomeComponent },
  { path: 'login', component: LoginComponent },

  {
    path: 'admin',
    canActivate: [AuthGuard],
    data: { roles: ['ADMIN'] },
    children: [
      { path: 'dashboard', component: AdminDashboardComponent },
      { path: 'accounts', component: AdminAccountsComponent },
      { path: 'departments', component: AdminDepartmentsComponent },
      { path: 'doctors', component: AdminDoctorsComponent },
      { path: 'exam-packages', component: AdminExamPackagesComponent },
      {path: 'analys-admin', component: AnalysAdminComponent}
    ]
  },

  {
    path: 'customer',
    canActivate: [AuthGuard],
    data: { roles: ['CUSTOMER'] },
    children: [
      { path: 'home', component: CustomerHomeComponent },
      { path: 'departments/:id', component: CustomerDepartmentDetailComponent },
      { path: 'book', component: CustomerAppointmentBookComponent },
      { path: 'appointments', component: CustomerAppointmentHistoryComponent },
      { path: 'records', component: CustomerMedicalRecordsComponent }
    ]
  },

  {
    path: 'doctor',
    canActivate: [AuthGuard],
    data: { roles: ['DOCTOR'] },
    children: [
      { path: 'schedule', component: DoctorScheduleComponent }
    ]
  },

  { path: '**', redirectTo: 'home' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
