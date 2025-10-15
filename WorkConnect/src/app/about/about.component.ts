import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-about',
  templateUrl: './about.component.html',
  styleUrls: ['./about.component.css'],
  imports: [RouterModule],
  standalone: true
})
export class AboutComponent {

  // Team Members Data
  teamMembers = [
    {
      name: 'Samidha Hagavane',
      role: ' Developer',
      description: 'Passionate about technology and community-driven innovation.',
      image: 'https://via.placeholder.com/300x300'
    },
    {
      name: 'Sakshi Ingawale',
      role: 'Developer',
      description: 'Designs seamless interfaces and beautiful user experiences.',
      image: 'https://via.placeholder.com/300x300'
    },
    {
      name: 'Pooja Shinde',
      role: 'Developer',
      description: 'Ensures seamless connectivity between frontend and backend systems.',
      image: 'https://via.placeholder.com/300x300'
    }
  ];

  // Optional: Mission & Vision
  mission = 'To empower local workers by giving them a digital presence and help customers find trustworthy services easily and quickly.';
  vision = 'To become India’s most reliable platform for connecting communities with essential home and professional services.';

  // Optional: About Hero Info
  heroTitle = 'About WorkConnect';
  heroSubtitle = 'Your trusted partner in finding local professionals for all your service needs';
}