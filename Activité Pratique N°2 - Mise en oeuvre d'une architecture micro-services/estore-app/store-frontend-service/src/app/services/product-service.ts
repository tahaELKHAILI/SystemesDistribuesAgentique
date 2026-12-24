import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {ProductModel} from '../models/product-model';
import {environment} from '../../environments/environment';

@Injectable(
  {providedIn: 'root'}
)
export class ProductService {
  constructor(private http:HttpClient) {
  }

  public getAllProducts():Observable<Array<ProductModel>>{
    return this.http.get<Array<ProductModel>>(environment.product_backend+'/products');
  }

  public addProduct(product:ProductModel){
    return this.http.post(environment.product_backend+'/products', product)
  }
}
