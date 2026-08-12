import { Injectable } from '@angular/core';
import { Client, IMessage } from '@stomp/stompjs';
import SockJS from 'sockjs-client';
import { Subject } from 'rxjs';
import { WsMessage } from './models';
import { APP_CONFIG } from './app-config';

@Injectable({ providedIn: 'root' })
export class WsService {
  private client?: Client;
  readonly messages$ = new Subject<WsMessage>();
  connect(sender: string) {
    if (this.client?.active) return;
    this.client = new Client({ webSocketFactory: () => new SockJS(`${APP_CONFIG.backendUrl}/ws`) as any, reconnectDelay: 3000,
      onConnect: () => {
        this.client?.subscribe('/topic/public', (msg: IMessage) => this.messages$.next(JSON.parse(msg.body) as WsMessage));
        this.client?.publish({ destination: '/app/addUser', body: JSON.stringify({ type: 'JOIN', sender, content: '' }) });
      }
    });
    this.client.activate();
  }
  send(sender: string, content: string) { this.client?.publish({ destination: '/app/sendMessage', body: JSON.stringify({ type: 'CHAT', sender, content }) }); }
  disconnect(sender: string) {
    if (this.client?.active) this.client.deactivate();
    this.client = undefined;
    this.messages$.next({type:'LEAVE', sender, content:''});
  }
}
