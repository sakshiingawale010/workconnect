import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Worker } from '../models/worker';
import { WorkerService } from '../services/worker.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-workerlogin',
  standalone: true,
  imports: [RouterLink, FormsModule, CommonModule],
  templateUrl: './workerlogin.component.html',
  styleUrl: './workerlogin.component.css'
})
export class WorkerloginComponent {
  work: Worker = new Worker()
  constructor(private ws: WorkerService) {

  }
  submitdata() {
    this.ws.addem(this.work).subscribe(data => {
      if (data != null)
        alert("Registration is successfull!!")
    })
  }
}
