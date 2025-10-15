import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { Customer } from '../models/customer';
import { CustomerService } from '../services/customer.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [RouterLink,FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
cust:Customer=new Customer()

constructor(private cs:CustomerService,private router:Router)
{

}

submitdata()
{
this.cs.login(this.cust.email,this.cust.password).subscribe(data=>{

  if(data.length>0)
  {
    alert("Login successful")
    localStorage.setItem("cemailid",this.cust.email)
    this.router.navigate(["/"])//go to home page
  }
  else
    alert("Invalid email and password")
})
}
}
