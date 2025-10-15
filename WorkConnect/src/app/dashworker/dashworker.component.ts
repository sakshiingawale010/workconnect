import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { WorkerService } from '../services/worker.service';
import { Worker } from '../models/worker'

@Component({
  selector: 'app-dashworker',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashworker.component.html',
  styleUrl: './dashworker.component.css'
})
export class DashworkerComponent implements OnInit {
  work: Worker[] = []
  cemail = localStorage.getItem('cemailid')
  constructor(private ws: WorkerService) {

  }
  ngOnInit(): void {
    this.ws.getallemps().subscribe(data => {
      if (data.length > 0) {
        this.work = data
        console.log(this.work)
      }
    })
  }
}
