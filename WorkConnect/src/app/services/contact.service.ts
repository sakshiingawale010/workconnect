import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Contact } from '../models/contact';
import url from './serverurl';

@Injectable({
  providedIn: 'root'
})
export class ContactService {

  constructor(private http: HttpClient) { }

  getAllContacts(): Observable<Contact[]> {
    return this.http.get<Contact[]>(url + "/contact")
  }
  addContact(ad: Contact): Observable<Contact> {
    return this.http.post<Contact>(url + "/contact", ad)
  }
  deleteContact(conid: any): Observable<any> {
    return this.http.delete(url + "/contact/" + conid)
  }
  updateContact(conid: any, ad: Contact): Observable<Contact> {
    return this.http.put<Contact>(url + "/contact/" + conid, ad)
  }
  getContactById(conid: any): Observable<Contact> {
    return this.http.get<Contact>(url + "/contact/" + conid)
  }
  getContactByEmail(em: any): Observable<Contact[]> {
    return this.http.get<Contact[]>(url + "/contact/" + em)
  }
}
