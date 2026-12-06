package service;

import model.Subscription;

public class RenewalService {

    private final PriceList priceList;
    private final EmailSender emailSender;

    public RenewalService(PriceList priceList,
                          EmailSender emailSender) {
        this.priceList = priceList;
        this.emailSender = emailSender;
    }

    public double renew(String email, int months) {

        double monthlyPrice = priceList.getMonthlyPrice();

        Subscription subscription = new Subscription();

        double total = subscription.price(months, monthlyPrice);

        emailSender.send(email, "Subscription price: " + total);

        return total;
    }
}