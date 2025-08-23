package com.expedia.packages.psr.detailsPage.p131vm;

import com.expedia.bookings.platformfeatures.Money;
import com.expedia.packages.data.ClickAnalytics;
import com.expedia.packages.shared.data.ActivityProduct;
import com.expedia.packages.shared.data.CheckoutButtonPrimers;
import com.expedia.packages.shared.data.CheckoutOption;
import com.expedia.packages.shared.data.CheckoutPrimerProducts;
import com.expedia.packages.shared.data.Date;
import com.expedia.packages.shared.data.FlightProduct;
import com.expedia.packages.shared.data.GTProduct;
import com.expedia.packages.shared.data.PackagesProduct;
import com.expedia.packages.shared.data.PropertyProduct;
import com.expedia.packages.shared.data.PropertyRoom;
import com.expedia.packages.shared.data.TravelerDetail;
import com.expedia.packages.udp.extensions.PackagesUdpExtensions;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p699wb.PackagePriceSummaryQuery;
import p755xw.FlightNaturalKey;
import p755xw.PropertyNaturalKey;
import p813zj.Money;

/* compiled from: PackageDetailsGraphQLExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwb/s0$b;", "Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;", "toCheckoutButtonPrimers", "(Lwb/s0$b;)Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageDetailsGraphQLExtensionsKt {
    @NotNull
    public static final CheckoutButtonPrimers toCheckoutButtonPrimers(@NotNull PackagePriceSummaryQuery.CheckoutButtonPrimer checkoutButtonPrimer) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        Money money;
        p813zj.Money money2;
        Intrinsics.checkNotNullParameter(checkoutButtonPrimer, "<this>");
        String text = checkoutButtonPrimer.getText();
        List<PackagePriceSummaryQuery.Flight> listM249203b = checkoutButtonPrimer.getProducts().m249203b();
        if (listM249203b != null) {
            List<PackagePriceSummaryQuery.Flight> list = listM249203b;
            ArrayList arrayList6 = new ArrayList(C41064g.m123540y(list, 10));
            for (PackagePriceSummaryQuery.Flight flight : list) {
                List<String> listM264929c = flight.getFlightNaturalKey().m264929c();
                String offerToken = flight.getFlightNaturalKey().getOfferToken();
                List<FlightNaturalKey.Traveler> listM264930d = flight.getFlightNaturalKey().m264930d();
                ArrayList arrayList7 = new ArrayList(C41064g.m123540y(listM264930d, 10));
                for (FlightNaturalKey.Traveler traveler : listM264930d) {
                    arrayList7.add(new TravelerDetail(traveler.getAge(), traveler.getType()));
                }
                arrayList6.add(new FlightProduct(listM264929c, offerToken, arrayList7));
            }
            arrayList = arrayList6;
        } else {
            arrayList = null;
        }
        List<PackagePriceSummaryQuery.Property> listM249206e = checkoutButtonPrimer.getProducts().m249206e();
        if (listM249206e != null) {
            List<PackagePriceSummaryQuery.Property> list2 = listM249206e;
            ArrayList arrayList8 = new ArrayList(C41064g.m123540y(list2, 10));
            for (PackagePriceSummaryQuery.Property property : list2) {
                Date date = new Date(property.getPropertyNaturalKey().getCheckIn().getDate().getDay(), property.getPropertyNaturalKey().getCheckIn().getDate().getMonth(), property.getPropertyNaturalKey().getCheckIn().getDate().getYear());
                Date date2 = new Date(property.getPropertyNaturalKey().getCheckOut().getDate().getDay(), property.getPropertyNaturalKey().getCheckOut().getDate().getMonth(), property.getPropertyNaturalKey().getCheckOut().getDate().getYear());
                String id4 = property.getPropertyNaturalKey().getId();
                String ratePlanId = property.getPropertyNaturalKey().getRatePlanId();
                String ratePlanType = property.getPropertyNaturalKey().getRatePlanType();
                String roomTypeId = property.getPropertyNaturalKey().getRoomTypeId();
                List<PropertyNaturalKey.Room> listM265126j = property.getPropertyNaturalKey().m265126j();
                ArrayList arrayList9 = new ArrayList(C41064g.m123540y(listM265126j, 10));
                for (PropertyNaturalKey.Room room : listM265126j) {
                    arrayList9.add(new PropertyRoom(room.m265132a(), room.getNumberOfAdults()));
                }
                arrayList8.add(new PropertyProduct(date, date2, id4, property.getPropertyNaturalKey().getInventoryType(), property.getPropertyNaturalKey().getNoCreditCard(), ratePlanId, ratePlanType, roomTypeId, arrayList9, property.getPropertyNaturalKey().getShoppingPath()));
            }
            arrayList2 = arrayList8;
        } else {
            arrayList2 = null;
        }
        List<PackagePriceSummaryQuery.GroundTransfer> listM249204c = checkoutButtonPrimer.getProducts().m249204c();
        if (listM249204c != null) {
            List<PackagePriceSummaryQuery.GroundTransfer> list3 = listM249204c;
            ArrayList arrayList10 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList10.add(new GTProduct(((PackagePriceSummaryQuery.GroundTransfer) it.next()).getGroundTransfersNaturalKey().getOfferToken()));
            }
            arrayList3 = arrayList10;
        } else {
            arrayList3 = null;
        }
        List<PackagePriceSummaryQuery.Activity> listM249202a = checkoutButtonPrimer.getProducts().m249202a();
        if (listM249202a != null) {
            List<PackagePriceSummaryQuery.Activity> list4 = listM249202a;
            ArrayList arrayList11 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList11.add(new ActivityProduct(((PackagePriceSummaryQuery.Activity) it4.next()).getOfferToken()));
            }
            arrayList4 = arrayList11;
        } else {
            arrayList4 = null;
        }
        List<PackagePriceSummaryQuery.Package> listM249205d = checkoutButtonPrimer.getProducts().m249205d();
        if (listM249205d != null) {
            List<PackagePriceSummaryQuery.Package> list5 = listM249205d;
            ArrayList arrayList12 = new ArrayList(C41064g.m123540y(list5, 10));
            Iterator<T> it5 = list5.iterator();
            while (it5.hasNext()) {
                arrayList12.add(new PackagesProduct(((PackagePriceSummaryQuery.Package) it5.next()).getPackageNaturalKey().getOfferToken()));
            }
            arrayList5 = arrayList12;
        } else {
            arrayList5 = null;
        }
        CheckoutPrimerProducts checkoutPrimerProducts = new CheckoutPrimerProducts(arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
        PackagesUdpExtensions packagesUdpExtensions = PackagesUdpExtensions.INSTANCE;
        ClickAnalytics clickAnalytics = packagesUdpExtensions.toClickAnalytics(checkoutButtonPrimer.getClickAnalytics().getClientSideAnalytics());
        ClickAnalytics clickAnalytics2 = packagesUdpExtensions.toClickAnalytics(checkoutButtonPrimer.getErrorAnalytics().getClientSideAnalytics());
        PackagePriceSummaryQuery.TotalPrice totalPrice = checkoutButtonPrimer.getTotalPrice();
        if (totalPrice == null || (money2 = totalPrice.getMoney()) == null) {
            money = null;
        } else {
            BigDecimal bigDecimal = new BigDecimal(String.valueOf(money2.getAmount()));
            Money.CurrencyInfo currencyInfo = money2.getCurrencyInfo();
            money = new com.expedia.bookings.platformfeatures.Money(bigDecimal, currencyInfo != null ? currencyInfo.getCode() : null);
        }
        List<PackagePriceSummaryQuery.CheckoutOption> listM249159b = checkoutButtonPrimer.m249159b();
        ArrayList arrayList13 = new ArrayList(C41064g.m123540y(listM249159b, 10));
        for (PackagePriceSummaryQuery.CheckoutOption checkoutOption : listM249159b) {
            arrayList13.add(new CheckoutOption(checkoutOption.getType(), checkoutOption.getValue()));
        }
        return new CheckoutButtonPrimers(text, checkoutPrimerProducts, clickAnalytics, clickAnalytics2, money, arrayList13);
    }
}
