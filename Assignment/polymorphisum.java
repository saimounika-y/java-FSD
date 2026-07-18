#include <iostream>
using namespace std;

// Base class
class Payment {
public:
    virtual void pay(double amount) {
        cout << "Processing generic payment of $" << amount << endl;
    }

    virtual ~Payment() {}
};

// Derived class 1
class CreditCard : public Payment {
public:
    void pay(double amount) override {
        cout << "Paid $" << amount << " using Credit Card." << endl;
    }
};

// Derived class 2
class UPI : public Payment {
public:
    void pay(double amount) override {
        cout << "Paid $" << amount << " using UPI." << endl;
    }
};

// Derived class 3
class PayPal : public Payment {
public:
    void pay(double amount) override {
        cout << "Paid $" << amount << " using PayPal." << endl;
    }
};

int main() {
    Payment *payment;

    CreditCard cc;
    UPI upi;
    PayPal paypal;

    payment = &cc;
    payment->pay(1000);

    payment = &upi;
    payment->pay(500);

    payment = &paypal;
    payment->pay(750);

    return 0;
}