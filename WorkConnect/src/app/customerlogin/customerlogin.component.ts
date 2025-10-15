import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Customer } from '../models/customer';
import { CustomerService } from '../services/customer.service';

@Component({
  selector: 'app-customerlogin',
  standalone: true,
  imports: [RouterLink, FormsModule],
  templateUrl: './customerlogin.component.html',
  styleUrl: './customerlogin.component.css'
})
export class CustomerloginComponent {
  cust: Customer = new Customer()
  constructor(private cs: CustomerService) {

  }

  submitdata() {
    this.cs.addem(this.cust).subscribe(data => {
      if (data != null)
        alert("Registration Successfull!!")
    })
  }
}
