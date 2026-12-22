import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators} from "@angular/forms";
import {CustomerService} from '../../services/customer-service';
import {ActivatedRoute, Router} from '@angular/router';
import {CustomerModel} from '../../models/customer-model';
import {disabled} from '@angular/forms/signals';

@Component({
    imports: [
        FormsModule,
        ReactiveFormsModule
    ],
  selector: 'app-update-customer-component',
  styleUrl: './update-customer-component.css',
  templateUrl: './update-customer-component.html',
})
export class UpdateCustomerComponent implements OnInit{
  protected updateCustomerFormGroup!: FormGroup;
  customer!:CustomerModel;
  customerId!:number;

  constructor(private formBuilder:FormBuilder,
              private customerService:CustomerService,
              private router:Router,
              private route:ActivatedRoute) {
  }

  ngOnInit() {
    this.updateCustomerFormGroup = this.formBuilder.group({
      id:this.formBuilder.control({value:null, disabled:true},  [Validators.required]),
      name:this.formBuilder.control(null, [Validators.required]),
      email:this.formBuilder.control(null, [Validators.email, Validators.required]),
    });

    this.customerId = Number(this.route.snapshot.paramMap.get('id'));

    this.customerService.getCustomer(this.customerId).subscribe({
      next:value => {
        this.customer = value
        this.updateCustomerFormGroup.patchValue({
          id:value.id,
          name:value.name,
          email:value.email,
        })
      },
      error:err => {
        console.error(err)
      }
    });

  }

  protected handleUpdateCustomer() {
    this.customer = this.updateCustomerFormGroup.getRawValue();
    this.customerService.updateCustomer(this.customerId, this.customer).subscribe({
      next:value => {
        alert(`${this.customer.name} was updated successfully`);
        this.router.navigateByUrl("/customers")
      },
      error:err => {
        console.error(err['message'])
        alert(err)
      }
    });
  }
}
