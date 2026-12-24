import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from "@angular/forms";
import {Router} from '@angular/router';
import {ProductService} from '../../services/product-service';

@Component({
    imports: [
        ReactiveFormsModule
    ],
  selector: 'app-add-product-component',
  styleUrl: './add-product-component.css',
  templateUrl: './add-product-component.html',
})
export class AddProductComponent implements OnInit{
  protected newProductFormGroup!: FormGroup;

  constructor(private router:Router,
              private productService:ProductService,
              private formBuilder:FormBuilder) {
  }

  ngOnInit() {
    this.newProductFormGroup = this.formBuilder.group({
      name: this.formBuilder.control("",[Validators.required]),
      price: this.formBuilder.control("", [Validators.required]),
      quantity: this.formBuilder.control("", [Validators.required]),
    });
  }

  protected handleAddProduct() {
    let newProduct = this.newProductFormGroup.value
    this.productService.addProduct(newProduct).subscribe({
      next:value => {
        alert(`${newProduct.name} was added successfuly`);
        this.newProductFormGroup.reset();
        this.router.navigateByUrl("/products")
      },
      error:err => {
        console.error(err);
        alert(err['message']);
      }
    })
  }
}
