import { Component, OnInit } from '@angular/core';
import { AccountService, AccountRequest } from '../../services/account.service';
import { User } from '../../shared/models/user.model';

@Component({
  selector: 'app-admin-accounts',
  templateUrl: './admin-accounts.component.html'
})
export class AdminAccountsComponent implements OnInit {

  accounts: User[] = [];
  loading = false;
  editing: User | null = null;
  form: AccountRequest = {
    fullName: '',
    email: '',
    password: '',
    phone: '',
    address: '',
    role: 'CUSTOMER'
  };
  error: string | null = null;

  constructor(private accountService: AccountService) {}

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.accountService.getAll().subscribe({
      next: res => { this.accounts = res; this.loading = false; },
      error: () => { this.loading = false; }
    });
  }

  startCreate(): void {
    this.editing = null;
    this.form = {
      fullName: '',
      email: '',
      password: '',
      phone: '',
      address: '',
      role: 'CUSTOMER'
    };
    this.error = null;
  }

  startEdit(acc: User): void {
    this.editing = acc;
    this.form = {
      id: acc.id,
      fullName: acc.fullName,
      email: acc.email,
      password: '',
      phone: acc.phone,
      address: acc.address,
      role: acc.role
    };
    this.error = null;
  }

  save(): void {
    this.error = null;
    const req: AccountRequest = { ...this.form };

    if (!this.editing) {
      if (!req.password) {
        this.error = 'Mật khẩu không được để trống khi tạo mới';
        return;
      }
      this.accountService.create(req).subscribe({
        next: () => this.load(),
        error: err => this.error = err?.error?.error || 'Lỗi khi tạo tài khoản'
      });
    } else {
      this.accountService.update(this.editing.id, req).subscribe({
        next: () => this.load(),
        error: err => this.error = err?.error?.error || 'Lỗi khi cập nhật tài khoản'
      });
    }
  }

  delete(acc: User): void {
    if (!confirm(`Xoá tài khoản ${acc.fullName}?`)) return;
    this.accountService.delete(acc.id).subscribe({
      next: () => this.load()
    });
  }
}
