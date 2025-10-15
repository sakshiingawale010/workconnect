import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Contact } from '../models/contact';
import { ContactService } from '../services/contact.service';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-contact',
  standalone: true,
  imports: [RouterLink, FormsModule],
  templateUrl: './contact.component.html',
  styleUrl: './contact.component.css'
})
export class ContactComponent {
  cnt: Contact = new Contact()

  constructor(private cn: ContactService) {

  }
  submitdata() {
    this.cn.addContact(this.cnt).subscribe(data => {
      if (data != null)
        alert("Contact given successfully!!")
    })
  }
}
