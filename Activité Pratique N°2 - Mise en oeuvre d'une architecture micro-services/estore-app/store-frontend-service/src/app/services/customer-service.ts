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

  public getCustomer(id:number):Observable<CustomerModel>{
    return this.http.get<CustomerModel>(environment.customer_backend+'/customers/'+id);
  }

  public updateCustomer(id:number, customer:CustomerModel):Observable<CustomerModel>{
    return this.http.put<CustomerModel>(environment.customer_backend+'/customers/'+id, customer);
  }
}
