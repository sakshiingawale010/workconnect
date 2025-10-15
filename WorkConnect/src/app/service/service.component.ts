import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-service',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './service.component.html',
  styleUrls: ['./service.component.css']
})
export class ServiceComponent {

  searchTerm: string = '';
  selectedCategory: string = 'All';

  categories = ['All', 'Home Services', 'Vehicle Services', 'Cleaning', 'Delivery', 'Repair', 'Personal Care'];

  services = [
    { name: 'House Cleaning', category: 'Cleaning', description: 'Professional house cleaning and sanitization services.', image: 'assets/houseclean.jpg' },
    { name: 'Electrician', category: 'Home Services', description: 'Fix electrical wiring, lights, and switches.', image: 'assets/electric.jpeg' },
    { name: 'Plumber', category: 'Home Services', description: 'Leak repair, pipe fitting, and bathroom fixtures installation.', image: 'assets/plumber.png' },
    { name: 'Mechanic', category: 'Vehicle Services', description: 'Two-wheeler and four-wheeler repair and maintenance.', image: 'assets/mechanic.png' },
    { name: 'Car Wash', category: 'Vehicle Services', description: 'Interior and exterior cleaning of your car.', image: 'assets/carwash.png' },
    { name: 'Delivery Partner', category: 'Delivery', description: 'Fast and reliable parcel delivery across the city.', image: 'assets/delivery.png' },
    { name: 'House Help', category: 'Home Services', description: 'Daily household assistance like cooking and cleaning.', image: 'assets/househelp.png' }
  ];

  get filteredServices() {
    return this.services.filter(service =>
      (this.selectedCategory === 'All' || service.category === this.selectedCategory) &&
      service.name.toLowerCase().includes(this.searchTerm.toLowerCase())
    );
  }

}