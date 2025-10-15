import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { Worker } from '../models/worker';
import { WorkerService } from '../services/worker.service';
@Component({
  selector: 'app-wlogin',
  standalone: true,
  imports: [RouterLink, FormsModule],
  templateUrl: './wlogin.component.html',
  styleUrl: './wlogin.component.css'
})
export class WloginComponent {
  work: Worker = new Worker()

  constructor(private ws: WorkerService, private router: Router) {

  }
  submitdata() {
    this.ws.login(this.work.email, this.work.password).subscribe(data => {

      if (data.length > 0) {
        alert("Login successful")
        localStorage.setItem("wemailid", this.work.email)
        this.router.navigate(["/"])//go to home page
      }
      else
        alert("Invalid email and password")
    })
  }
}