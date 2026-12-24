import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {disabled} from '@angular/forms/signals';
import {ActivatedRoute, Router} from '@angular/router';
import {ProductService} from '../../services/product-service';
import {ProductModel} from '../../models/product-model';

@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-update-product-component',
  styleUrl: './update-product-component.css',
  templateUrl: './update-product-component.html',
})
export class UpdateProductComponent implements OnInit{
    protected updateProductFormGroup!: FormGroup;
    productId!:number;
    product!:ProductModel;

    constructor(private formBuilder: FormBuilder,
                private router:Router,
                private activeRoute:ActivatedRoute,
                private productService:ProductService) {
    }

    ngOnInit() {
      this.updateProductFormGroup = this.formBuilder.group({
        id: this.formBuilder.control({value:null, disabled:true}, [Validators.required]),
        name: this.formBuilder.control("",[Validators.required]),
        price: this.formBuilder.control("", [Validators.required]),
        quantity: this.formBuilder.control("", [Validators.required]),
      })

      this.productId = Number(this.activeRoute.snapshot.paramMap.get('id'));

      this.productService.getProduct(this.productId).subscribe({
        next:value => {
          this.product = value
          this.updateProductFormGroup.patchValue({
            id:value.id,
            name:value.name,
            price:value.price,
            quantity:value.quantity
          })
        },
        error:err => {
          console.error(err)
        }
      });


    }

  protected handleUpdateProduct() {
      this.product = this.updateProductFormGroup.getRawValue();
      this.productService.updateProduct(this.productId, this.product).subscribe({
        next:value => {
          alert(`${this.product.name} was updated successfully`);
          this.router.navigateByUrl("/products")
        },
        error:err => {
          console.error(err['message'])
          alert(err)
        }
      });

  }
}
