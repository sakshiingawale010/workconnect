import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent {
  // Carousel images
  carouselImages = [
    'assets/images/carousel1.jpg',
    'assets/images/carousel2.jpg',
    'assets/images/carousel3.jpg'
  ];

  // Service categories
  categories = [
    {
      name: 'House Cleaning',
      icon: 'bi bi-house-door',
      desc: 'Professional cleaning and sanitizing services for your home.',
      link: '/services'
    },
    {
      name: 'Mechanic',
      icon: 'bi bi-tools',
      desc: 'Reliable vehicle repair and maintenance services near you.',
      link: '/services'
    },
    {
      name: 'Electrician',
      icon: 'bi bi-lightning-charge',
      desc: 'Skilled electricians for wiring, installation, and repairs.',
      link: '/services'
    },
    {
      name: 'Delivery',
      icon: 'bi bi-truck',
      desc: 'Fast and safe delivery for parcels and essentials.',
      link: '/services'
    },
    {
      name: 'Plumber',
      icon: 'bi bi-droplet',
      desc: 'Expert plumbers for leakage, fitting, and bathroom work.',
      link: '/services'
    },
    {
      name: 'House Help',
      icon: 'bi bi-person',
      desc: 'Find daily helpers for cleaning, cooking, or assistance.',
      link: '/services'
    }
  ];
}