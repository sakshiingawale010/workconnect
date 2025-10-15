import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Feedback } from '../models/feedback';
import { FeedbackService } from '../services/feedback.service';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-feedback',
  standalone: true,
  imports: [RouterLink, FormsModule],
  templateUrl: './feedback.component.html',
  styleUrl: './feedback.component.css'
})
export class FeedbackComponent {
  fb: Feedback = new Feedback()

  constructor(private fs: FeedbackService) {

  }
  submitdata() {
    this.fs.addem(this.fb).subscribe(data => {
      if (data != null)
        alert("feedback given successfully!!")
    })
  }
}
