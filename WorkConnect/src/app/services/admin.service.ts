import { Injectable } from '@angular/core';
import url from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Admin } from '../models/admin';
@Injectable({
  providedIn: 'root'
})
export class AdminService {

  constructor(private http: HttpClient) { }

  getallemps(): Observable<Admin[]> {
    return this.http.get<Admin[]>(url + "/admin")
  }
  addem(ad: Admin): Observable<Admin> {
    return this.http.post<Admin>(url + "/admin", ad)
  }
  del(adminid:any):Observable<any>
  {
    return this .http.delete(url+"/admin/"+adminid)
  }
  update(adminid:any,ad:Admin):Observable<Admin>
  {
    return this.http.put<Admin>(url+"/admin/"+adminid,ad)
  }
search(adminid:any):Observable<Admin>
{
  return this.http.get<Admin>(url+"/admin/"+adminid)
}
login(em:any,ps:any):Observable<Admin[]>
{
  return this.http.get<Admin[]>(url+"/admin/"+em+"/"+ps)
}
}
