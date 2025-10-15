import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink, NavbarComponent, CommonModule],
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css'
})
export class NavbarComponent implements OnInit {
  usertype = "guest"
  constructor(private router: Router) {

  }
  ngOnInit(): void {
    this.router.events.subscribe((val: any) => {

      if (val.url) {
        var cemail = localStorage.getItem("cemailid")
        if (cemail != null) {
          this.usertype = "customer"
        }
        else {
          var wemail = localStorage.getItem("wemailid")
          if (wemail != null) {
            this.usertype = "worker"
          }


          else {
            var aemail = localStorage.getItem("aemail")
            if (aemail != null) {
              this.usertype = "admin"
            }
            else
              this.usertype = "guest"
          }
        }
      }
    })
  }
  clogout() {
    localStorage.removeItem("cemailid")
    this.router.navigate(["/login"])
  }
  alogout() {
    localStorage.removeItem("aemail")
    this.router.navigate(["/"])
  }
  wlogout() {
    localStorage.removeItem("wemailid")
    this.router.navigate(["/wl"])
  }
}
