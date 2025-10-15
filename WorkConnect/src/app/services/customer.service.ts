import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import url from './serverurl';
import { Customer } from '../models/customer';

@Injectable({
  providedIn: 'root'
})
export class CustomerService {

  constructor(private http: HttpClient) { }

  getallemps(): Observable<Customer[]> {
    return this.http.get<Customer[]>(url + "/customers")
  }
  addem(ad: Customer): Observable<Customer> {
    return this.http.post<Customer>(url + "/customers", ad)
  }
  del(custid: any): Observable<any> {
    return this.http.delete(url + "/customers/" + custid)
  }
  update(custid: any, ad: Customer): Observable<Customer> {
    return this.http.put<Customer>(url + "/customers/" + custid, ad)
  }
  search(custid: any): Observable<Customer> {
    return this.http.get<Customer>(url + "/customers/" + custid)
  }
  login(em: any, ps: any): Observable<Customer[]> {
    return this.http.get<Customer[]>(url + "/customers/" + em + "/" + ps)
  }
  findByEmail(em: any): Observable<Customer[]> {
    return this.http.get<Customer[]>(url + "/customers/" + em)
  }
}
