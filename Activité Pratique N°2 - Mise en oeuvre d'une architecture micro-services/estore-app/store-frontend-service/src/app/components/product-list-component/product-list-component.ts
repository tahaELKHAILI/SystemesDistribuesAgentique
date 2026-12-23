import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {CustomerModel} from '../../models/customer-model';
import {ProductModel} from '../../models/product-model';
import {ProductService} from '../../services/product-service';
import {CurrencyPipe} from '@angular/common';

@Component({
  imports: [
    CurrencyPipe
  ],
  selector: 'app-product-list-component',
  styleUrl: './product-list-component.css',
  templateUrl: './product-list-component.html',
})
export class ProductListComponent implements OnInit{
  products!: Array<ProductModel>;
  isLoading = true;
  errorMessage = "";

  constructor(private productService:ProductService, private cdr: ChangeDetectorRef) {
  }

  ngOnInit() {
    this.loadProducts();
  }

  protected loadProducts() {
    this.isLoading = true;
    this.errorMessage = "";
    this.cdr.detectChanges();

    this.productService.getAllProducts().subscribe({
      next:value => {
        this.products = value;
        this.isLoading=false;
        this.cdr.detectChanges();
      },
      error:err => {
        this.isLoading=false;
        this.errorMessage="Failed to load products. Check if the backend service is running."
        this.cdr.detectChanges();
      }
    });
  }
}
