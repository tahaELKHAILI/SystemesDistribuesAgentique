import { Routes } from '@angular/router';
import {CustomerListComponent} from './components/customer-list-component/customer-list-component';
import {HomeComponent} from './components/home-component/home-component';
import {AddCustomerComponent} from './components/add-customer-component/add-customer-component';
import {UpdateCustomerComponent} from './components/update-customer-component/update-customer-component';

export const routes: Routes = [
  {component:HomeComponent, path:""},
  {component:HomeComponent, path:"home"},
  {component:CustomerListComponent, path:'customers'},
  {component:AddCustomerComponent, path:'addCustomer'},
  {component:UpdateCustomerComponent, path:'updateCustomer/:id'},
];
