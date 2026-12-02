package club.app;

import club.model.*;

public class Main{
    public static void main(String[] args){

        Membership[] m = {new BasicMembership("Homi", 3), new BasicMembership("Aalok"),
            new PremiumMembership("Shrey", 6), new PremiumMembership("Krishna", 12)};

        for(Membership x : m)
            System.out.println("Created: " + x.receipt());

        try{
            new BasicMembership("Tina", 0);
        } catch(InvalidDurationException e){
            System.out.println("Rejected: " + e.getMessage());
        }

        Main obj = new Main();

        obj.request(m[2], 20);
        obj.request(m[2], 15);
        obj.request(m[3], 30);
        obj.request(m[0], 10);

        double total = 0;

        for(Membership x : m)
            total += x.totalFee();

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf("Total fees: Rs.%.2f%n", total);
    }

    void request(Membership m, int days){
        if(m instanceof Freezable){
            try{
                Freezable f = (Freezable) m;
                f.freeze(days);

                System.out.println(m.getName() + ": frozen " + days + " day(s)");

            } catch(FreezeLimitException e){
                System.out.println(m.getName() + ": " + e.getMessage());
            }
        } else{
            System.out.println(m.getName() + ": freezing not available for " + m.type());
        }
    }
}