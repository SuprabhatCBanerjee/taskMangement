// sockjs-client 1.6.x expects the Node-style global variable in its browser bundle.
// Define it before Angular (and therefore SockJS) is loaded.
(globalThis as typeof globalThis & { global: typeof globalThis }).global = globalThis;

import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { AppComponent } from './app/app.component';

bootstrapApplication(AppComponent, appConfig).catch(err => console.error(err));
