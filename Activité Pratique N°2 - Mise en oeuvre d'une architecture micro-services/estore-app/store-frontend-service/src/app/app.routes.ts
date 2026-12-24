import { Routes } from '@angular/router';
import {CustomerListComponent} from './components/customer-list-component/customer-list-component';
import {HomeComponent} from './components/home-component/home-component';
import {AddCustomerComponent} from './components/add-customer-component/add-customer-component';
import {UpdateCustomerComponent} from './components/update-customer-component/update-customer-component';
import {ProductListComponent} from './components/product-list-component/product-list-component';
import {AddProductComponent} from './components/add-product-component/add-product-component';
import {UpdateProductComponent} from './components/update-product-component/update-product-component';

export const routes: Routes = [
  {component:HomeComponent, path:""},
  {component:HomeComponent, path:"home"},
  {component:CustomerListComponent, path:'customers'},
  {component:AddCustomerComponent, path:'new-customer'},
  {component:UpdateCustomerComponent, path:'update-customer/:id'},
  {component:ProductListComponent, path:'products'},
  {component:AddProductComponent, path:'new-product'},
  {component:UpdateProductComponent, path:'update-product/:id'},
];
