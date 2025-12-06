import { Component, OnInit } from '@angular/core';
import { MedicalRecord } from '../../shared/models/medical-record.model';
import { MedicalRecordService } from '../../services/medical-record.service';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-customer-medical-records',
  templateUrl: './customer-medical-records.component.html'
})
export class CustomerMedicalRecordsComponent implements OnInit {

  records: MedicalRecord[] = [];
  loading = false;

  constructor(
    private medicalRecordService: MedicalRecordService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    const patientId = this.authService.currentUserId;
    if (!patientId) return;

    this.loading = true;
    this.medicalRecordService.getByPatient(patientId).subscribe({
      next: res => { this.records = res; this.loading = false; },
      error: () => { this.loading = false; }
    });
  }
}
