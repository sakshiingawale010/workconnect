import { Component } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { Bookingform } from '../models/bookingform';
import { FormsModule } from '@angular/forms';
import { BookingformService } from '../services/bookingform.service';

@Component({
  selector: 'app-booking',
  standalone: true,
  imports: [RouterLink, FormsModule],
  templateUrl: './booking.component.html',
  styleUrl: './booking.component.css'
})
export class BookingComponent {
  book: Bookingform = new Bookingform()
  constructor(private bs: BookingformService) {

  }

  submitdata() {
    this.bs.addBooking(this.book).subscribe(data => {
      if (data != null)
        alert("booking Successfull!!")
    })
  }
}