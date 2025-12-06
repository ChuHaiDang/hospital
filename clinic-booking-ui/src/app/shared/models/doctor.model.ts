export interface Doctor {
  id: number;
  fullName: string;
  phone?: string;
  email?: string;
  maxPatientsPerDay?: number;
  trainingProcess?: string;
  description?: string;
  basePrice?: number;
  departmentId?: number;
  departmentName?: string;
}
