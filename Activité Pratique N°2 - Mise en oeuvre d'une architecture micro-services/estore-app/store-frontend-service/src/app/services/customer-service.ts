import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {CustomerModel} from '../models/customer-model';
import {environment} from '../../environments/environment';

@Injectable(
  {providedIn: 'root'}
)
export class CustomerService {
  constructor(private http:HttpClient) {
  }

  public getAllCustomers():Observable<Array<CustomerModel>>{
    return this.http.get<Array<CustomerModel>>(environment.customer_backend+'/customers');
  }

  public addCustomer(customer:CustomerModel){
    return this.http.post(environment.customer_backend+'/customers', customer)
  }
}
