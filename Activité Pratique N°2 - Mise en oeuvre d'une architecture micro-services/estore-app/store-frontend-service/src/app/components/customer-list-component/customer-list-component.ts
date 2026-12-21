import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {CustomerService} from '../../services/customer-service';
import {CustomerModel} from '../../models/customer-model';
import {timeout} from 'rxjs';

@Component({
  imports: [],
  selector: 'app-customer-list-component',
  styleUrl: './customer-list-component.css',
  templateUrl: './customer-list-component.html',
})
export class CustomerListComponent implements OnInit{
  customers!: Array<CustomerModel>;
  isLoading = true;
  errorMessage = "";


  constructor(private customerService:CustomerService, private cdr: ChangeDetectorRef) {
  }
  ngOnInit() {
    this.loadCustomers();
  }

  loadCustomers(){

    this.isLoading = true;
    this.errorMessage = "";
    this.cdr.detectChanges();

    this.customerService.getAllCustomers()
      .subscribe({
      next: value => {
        this.customers = value;
        this.isLoading = false;
        this.cdr.detectChanges();
      },
      error: err => {
        this.isLoading = false;
        this.errorMessage = "Failed to load customers. Check if the backend service is running."
        this.cdr.detectChanges();
      }
    });
  }
}
