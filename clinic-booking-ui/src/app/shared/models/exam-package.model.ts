export interface ExamPackage {
  id: number;
  name: string;
  description?: string;
  price?: number;
  scheduleDescription?: string;
  departmentId?: number;
  departmentName?: string;
}
