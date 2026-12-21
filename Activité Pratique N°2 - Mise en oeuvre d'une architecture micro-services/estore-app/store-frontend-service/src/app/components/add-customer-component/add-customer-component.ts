import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {CustomerService} from '../../services/customer-service';
import {CustomerModel} from '../../models/customer-model';
import {Router} from '@angular/router';

@Component({
  imports: [
    ReactiveFormsModule
  ],
  selector: 'app-add-customer-component',
  styleUrl: './add-customer-component.css',
  templateUrl: './add-customer-component.html',
})
export class AddCustomerComponent implements OnInit{
  protected newCustomerFormGroup!: FormGroup;

  constructor( private formBuilder: FormBuilder,
               private customerService: CustomerService,
               private router: Router) {
  }

  ngOnInit() {
    this.newCustomerFormGroup = this.formBuilder.group({
      name: this.formBuilder.control(null, [Validators.required]),
      email: this.formBuilder.control(null, [Validators.email, Validators.required]),
    });
  }

  protected handleAddCustomer() {
      let newCustomer:CustomerModel = this.newCustomerFormGroup.value;
      this.customerService.addCustomer(newCustomer).subscribe({
        next:value => {
          alert(`${newCustomer.name} was added successfuly`);
          this.newCustomerFormGroup.reset();
          this.router.navigateByUrl("/customers")
        },
        error:err => {
          console.error(err);
          alert(err['message']);
        }
      });
  }
}
