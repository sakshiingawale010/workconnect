import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import url from './serverurl';
import { Bookingform } from '../models/bookingform';

@Injectable({
  providedIn: 'root'
})
export class BookingformService {

  constructor(private http: HttpClient) { }

  getAllBookings(): Observable<Bookingform[]> {
    return this.http.get<Bookingform[]>(url + "/bookingform")
  }
  addBooking(ad: Bookingform): Observable<Bookingform> {
    return this.http.post<Bookingform>(url + "/bookingform", ad)
  }
  deleteBooking(bookingid: any): Observable<any> {
    return this.http.delete(url + "/bookingform/" + bookingid)
  }
  updateBooking(bookingid: any, ad: Bookingform): Observable<Bookingform> {
    return this.http.put<Bookingform>(url + "/bookingform/" + bookingid, ad)
  }
  searchById(bookingid: any): Observable<Bookingform> {
    return this.http.get<Bookingform>(url + "/bookingform/" + bookingid)
  }
  findByEmail(em: any): Observable<Bookingform[]> {
    return this.http.get<Bookingform[]>(url + "/bookingform/" + em)
  }
}
