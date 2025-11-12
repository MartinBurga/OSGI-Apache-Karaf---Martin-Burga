package org.example;

import org.example.MessageServices;

import org.osgi.service.component.annotations.*;

@Component(immediate = true)
public class ClientComponent {

    private volatile MessageServices messageService;

    @Reference(cardinality = ReferenceCardinality.OPTIONAL, policy = ReferencePolicy.DYNAMIC)
    void bindMessageService(MessageServices svc) {
        this.messageService = svc;
        System.out.println("[Client] Service connected successfully");

        System.out.println(messageService.message("Martin"));
    }

    void unbindMessageService(MessageServices svc) {
        this.messageService = null;
        System.out.println("[Client] Service Disconnected");
    }

    @Activate
    public void activate() {
        System.out.println("[Client] Component on. Trying to use the service...");

        if (this.messageService != null) {
            System.out.println("[Client] Service Connected");
            System.out.println(messageService.message("Martin"));
        } else {
            System.out.println("[Client] Warning: Service not available.");
        }
    }
}