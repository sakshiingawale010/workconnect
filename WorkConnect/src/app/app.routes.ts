import { Routes } from '@angular/router';
import { HomeComponent } from './home/home.component';
import { ServiceComponent } from './service/service.component';
import { AdminloginComponent } from './adminlogin/adminlogin.component';
import { CustomerloginComponent } from './customerlogin/customerlogin.component';
import { WorkerloginComponent } from './workerlogin/workerlogin.component';
import { BookingComponent } from './booking/booking.component';
import { LoginComponent } from './login/login.component';
import { AboutComponent } from './about/about.component';
import { RegisterComponent } from './register/register.component';
import { ContactComponent } from './contact/contact.component';
import { FeedbackComponent } from './feedback/feedback.component';
import { WloginComponent } from './wlogin/wlogin.component';
import { MybookingsComponent } from './mybookings/mybookings.component';
import { ViewprofilesComponent } from './viewprofiles/viewprofiles.component';
import { ViewbookingComponent } from './viewbooking/viewbooking.component';
import { DashworkerComponent } from './dashworker/dashworker.component';

export const routes: Routes = [
    { path: '', component: HomeComponent },
    { path: 'service', component: ServiceComponent },
    { path: 'login', component: LoginComponent },
    { path: 'alogin', component: AdminloginComponent },
    { path: 'clogin', component: CustomerloginComponent },
    { path: 'wlogin', component: WorkerloginComponent },
    { path: 'booking', component: BookingComponent },
    { path: 'abt', component: AboutComponent },
    { path: 'register', component: RegisterComponent },
    { path: 'con', component: ContactComponent },
    { path: 'feed', component: FeedbackComponent },
    { path: 'wl', component: WloginComponent },
    { path: 'mybook', component: MybookingsComponent },
    { path: 'viewprf', component: ViewprofilesComponent },
    { path: 'viewbk', component: ViewbookingComponent },
    { path: 'dash', component: DashworkerComponent }

];
//i have to do all remaining pages code also worker profile i have to create
