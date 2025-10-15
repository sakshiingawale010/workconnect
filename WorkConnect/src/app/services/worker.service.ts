import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import url from './serverurl';
import { Worker } from '../models/worker';

@Injectable({
  providedIn: 'root'
})
export class WorkerService {

  constructor(private http: HttpClient) { }

  getallemps(): Observable<Worker[]> {
    return this.http.get<Worker[]>(url + "/workers")
  }
  addem(ad: Worker): Observable<Worker> {
    return this.http.post<Worker>(url + "/workers", ad)
  }
  del(workerid: any): Observable<any> {
    return this.http.delete(url + "/workers/" + workerid)
  }
  update(workerid: any, ad: Worker): Observable<Worker> {
    return this.http.put<Worker>(url + "/workers/" + workerid, ad)
  }
  search(workerid: any): Observable<Worker> {
    return this.http.get<Worker>(url + "/workers/" + workerid)
  }
  login(em: any, ps: any): Observable<Worker[]> {
    return this.http.get<Worker[]>(url + "/workers/" + em + "/" + ps)
  }
  searchByEmail(em: any): Observable<Worker[]> {
    return this.http.get<Worker[]>(url + "/workers/" + em)
  }
  findByCategory(ca: any): Observable<Worker[]> {
    return this.http.get<Worker[]>(url + "/workers/" + ca)
  }
}