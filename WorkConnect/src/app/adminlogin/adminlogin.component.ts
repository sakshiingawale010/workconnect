import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Admin } from '../models/admin';
import { AdminService } from '../services/admin.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-adminlogin',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './adminlogin.component.html',
  styleUrl: './adminlogin.component.css'
})
export class AdminloginComponent {

  admn: Admin = new Admin()
  constructor(private adl: AdminService, private router: Router) {

  }

  submitdata() {
    this.adl.login(this.admn.email, this.admn.password).subscribe(data => {

      if (data.length > 0) {
        alert("Admin Login successfull!!")
        localStorage.setItem("aemail", this.admn.email)
        this.router.navigate(["/"])
      }
    })

  }

}
