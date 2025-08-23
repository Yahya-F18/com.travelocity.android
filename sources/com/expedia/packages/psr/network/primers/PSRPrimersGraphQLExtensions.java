package com.expedia.packages.psr.network.primers;

import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.packages.network.extensions.PackagesGraphQLExtensions;
import com.expedia.packages.network.extensions.PackagesUdpExtensions;
import com.expedia.packages.psr.detailsPage.compose.priceSummary.data.PriceSummaryInputData;
import com.expedia.packages.shared.data.FlightNaturalKey;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.shared.data.Traveler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ActivityNaturalKeyInput;
import md0.CarNaturalKeyInput;
import md0.DateInput;
import md0.FlightNaturalKeyInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.MishopUIPlacardNotificationInput;
import md0.MultiItemProductsInput;
import md0.PackageNaturalKeyInput;
import md0.PriceDetailsOptionsInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.ShoppedProductInput;
import md0.TravelerDetailsInput;
import md0.ax1;
import md0.jb2;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageDetailsPrimersQuery;
import p755xw.FlightNaturalKey;
import p755xw.PropertyNaturalKey;
import p813zj.ShoppingContext;
import re.EgdsHeadingFragment;
import re.MishopUIPlacardNotification;

/* compiled from: PSRPrimersGraphQLExtensions.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u00020\u0018*\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u0004\u0018\u00010#*\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\"\u001a\u00020\u001b¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/packages/psr/network/primers/PSRPrimersGraphQLExtensions;", "", "<init>", "()V", "Lwb/r0$f0;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;", "toPropertyContentPrimers", "(Lwb/r0$f0;)Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;", "Lwb/r0$e0;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers;", "toFlightContentPrimers", "(Lwb/r0$e0;)Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers;", "Lwb/r0$o;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$DetailsCriteria;", "toDetailsCriteria", "(Lwb/r0$o;)Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$DetailsCriteria;", "Lwb/r0$b0;", "Lcom/expedia/packages/shared/data/FlightNaturalKey;", "toFlightNaturalKey", "(Lwb/r0$b0;)Lcom/expedia/packages/shared/data/FlightNaturalKey;", "Lwb/r0$m;", "Lre/c30;", "getMishopUIPlacardNotification", "(Lwb/r0$m;)Lre/c30;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "toPrimersData", "(Lwb/r0$m;)Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "", "toToolbarData", "(Lwb/r0$m;)Ljava/lang/String;", "Lmd0/ib2;", "toMishopUIPlacardNotificationInput", "(Lwb/r0$m;)Lmd0/ib2;", "priceToken", "sessionId", "Lcom/expedia/packages/psr/detailsPage/compose/priceSummary/data/PriceSummaryInputData;", "toPriceSummaryInput", "(Lwb/r0$m;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/packages/psr/detailsPage/compose/priceSummary/data/PriceSummaryInputData;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PSRPrimersGraphQLExtensions {
    public static final int $stable = 0;

    @NotNull
    public static final PSRPrimersGraphQLExtensions INSTANCE = new PSRPrimersGraphQLExtensions();

    private PSRPrimersGraphQLExtensions() {
    }

    private final MishopUIPlacardNotification getMishopUIPlacardNotification(PackageDetailsPrimersQuery.Data data) {
        PackageDetailsPrimersQuery.Primers primers;
        PackageDetailsPrimersQuery.NotificationPrimer notificationPrimer;
        List<PackageDetailsPrimersQuery.Notification> listM249011a;
        PackageDetailsPrimersQuery.OnPrebundlePackageDetailsPrimersSuccess onPrebundlePackageDetailsPrimersSuccess = data.getPackagePrimers().getPrebundlePackageDetailsPrimers().getOnPrebundlePackageDetailsPrimersSuccess();
        if (onPrebundlePackageDetailsPrimersSuccess == null || (primers = onPrebundlePackageDetailsPrimersSuccess.getPrimers()) == null || (notificationPrimer = primers.getNotificationPrimer()) == null || (listM249011a = notificationPrimer.m249011a()) == null) {
            return null;
        }
        for (PackageDetailsPrimersQuery.Notification notification : listM249011a) {
            if (Intrinsics.m123810e(notification.get__typename(), "MishopUIPlacardNotification")) {
                if (notification != null) {
                    return notification.getMishopUIPlacardNotification();
                }
                return null;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final ShoppingPathPrimers.FlightPrimers.DetailsCriteria toDetailsCriteria(PackageDetailsPrimersQuery.DetailsCriteria detailsCriteria) {
        ShoppingPathPrimers.FlightPrimers.DetailsCriteria detailsCriteria2 = new ShoppingPathPrimers.FlightPrimers.DetailsCriteria();
        List<PackageDetailsPrimersQuery.JourneyCriterium> listM249070a = detailsCriteria.m249070a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM249070a, 10));
        for (PackageDetailsPrimersQuery.JourneyCriterium journeyCriterium : listM249070a) {
            ShoppingPathPrimers.FlightPrimers.JourneyCriteria journeyCriteria = new ShoppingPathPrimers.FlightPrimers.JourneyCriteria();
            journeyCriteria.setOrigin(journeyCriterium.getOrigin());
            journeyCriteria.setDestination(journeyCriterium.getDestination());
            journeyCriteria.setDepartureDate(PackagesGraphQLExtensions.INSTANCE.toDate(journeyCriterium.getDepartureDate().getDate()));
            journeyCriteria.setCabinClass(journeyCriterium.getFlightsCabinClass());
            arrayList.add(journeyCriteria);
        }
        detailsCriteria2.setJourneyCriteria(arrayList);
        List<PackageDetailsPrimersQuery.TravelerDetail> listM249071b = detailsCriteria.m249071b();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM249071b, 10));
        for (PackageDetailsPrimersQuery.TravelerDetail travelerDetail : listM249071b) {
            ShoppingPathPrimers.FlightPrimers.TravelerDetails travelerDetails = new ShoppingPathPrimers.FlightPrimers.TravelerDetails();
            List<Integer> listM249039a = travelerDetail.m249039a();
            if (listM249039a == null) {
                listM249039a = C41063f.m123527n();
            }
            travelerDetails.setAges(listM249039a);
            travelerDetails.setCount(travelerDetail.getCount());
            travelerDetails.setType(travelerDetail.getTravelerType());
            arrayList2.add(travelerDetails);
        }
        detailsCriteria2.setTravelerDetails(arrayList2);
        return detailsCriteria2;
    }

    private final ShoppingPathPrimers.FlightPrimers toFlightContentPrimers(PackageDetailsPrimersQuery.OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer) {
        List<PackageDetailsPrimersQuery.Secondary> listM249050b;
        PackageDetailsPrimersQuery.Primary primary;
        ShoppingPathPrimers.FlightPrimers flightPrimers = new ShoppingPathPrimers.FlightPrimers();
        PackageDetailsPrimersQuery.ContentHeader contentHeader = onMishopUIFlightContentPrimer.getContentHeader();
        ArrayList arrayList = null;
        flightPrimers.setPrimaryHeading((contentHeader == null || (primary = contentHeader.getPrimary()) == null) ? null : primary.getText());
        PackageDetailsPrimersQuery.ContentHeader contentHeader2 = onMishopUIFlightContentPrimer.getContentHeader();
        if (contentHeader2 != null && (listM249050b = contentHeader2.m249050b()) != null) {
            List<PackageDetailsPrimersQuery.Secondary> list = listM249050b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PackageDetailsPrimersQuery.Secondary) it.next()).getText());
            }
        }
        flightPrimers.setSecondaries(arrayList);
        flightPrimers.setDetailsCriteria(toDetailsCriteria(onMishopUIFlightContentPrimer.getDetailsCriteria()));
        flightPrimers.setNaturalKey(toFlightNaturalKey(onMishopUIFlightContentPrimer.getNaturalKey()));
        flightPrimers.setUpsellOfferToken(onMishopUIFlightContentPrimer.getUpsellOfferToken());
        return flightPrimers;
    }

    private final FlightNaturalKey toFlightNaturalKey(PackageDetailsPrimersQuery.NaturalKey naturalKey) {
        String ancillaryId = naturalKey.getFlightNaturalKey().getAncillaryId();
        String offerToken = naturalKey.getFlightNaturalKey().getOfferToken();
        List<String> listM264929c = naturalKey.getFlightNaturalKey().m264929c();
        List<FlightNaturalKey.Traveler> listM264930d = naturalKey.getFlightNaturalKey().m264930d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM264930d, 10));
        for (FlightNaturalKey.Traveler traveler : listM264930d) {
            arrayList.add(new Traveler(traveler.getAge(), traveler.getType()));
        }
        return new com.expedia.packages.shared.data.FlightNaturalKey(ancillaryId, offerToken, listM264929c, arrayList);
    }

    private final ShoppingPathPrimers.PropertyPrimers toPropertyContentPrimers(PackageDetailsPrimersQuery.OnMishopUIPropertyContentPrimer onMishopUIPropertyContentPrimer) {
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = new ShoppingPathPrimers.PropertyPrimers();
        ShoppingContext.MultiItem multiItem = onMishopUIPropertyContentPrimer.getChangePropertyAction().getShoppingContext().getShoppingContext().getMultiItem();
        if (multiItem != null) {
            propertyPrimers.setChangeProperty(new MultiItemSessionInfo(multiItem.getId(), multiItem.getPackageType().getRawValue()));
        }
        ShoppingContext.MultiItem multiItem2 = onMishopUIPropertyContentPrimer.getChangeRoomAction().getShoppingContext().getShoppingContext().getMultiItem();
        if (multiItem2 != null) {
            propertyPrimers.setChangeRoom(new MultiItemSessionInfo(multiItem2.getId(), multiItem2.getPackageType().getRawValue()));
        }
        propertyPrimers.setPropertyNaturalKey(PackagesGraphQLExtensions.INSTANCE.toPropertyNaturalKey(onMishopUIPropertyContentPrimer.getNaturalKey().getPropertyNaturalKey()));
        propertyPrimers.setChangeRooomLink(onMishopUIPropertyContentPrimer.getRelativeChangeRoomLink());
        propertyPrimers.setChangePropertyLink(onMishopUIPropertyContentPrimer.getRelativeChangePropertyLink());
        return propertyPrimers;
    }

    public final MishopUIPlacardNotificationInput toMishopUIPlacardNotificationInput(@NotNull PackageDetailsPrimersQuery.Data data) {
        List<MishopUIPlacardNotification.ShoppedProduct> listM199636d;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        Intrinsics.checkNotNullParameter(data, "<this>");
        MishopUIPlacardNotification mishopUIPlacardNotification = getMishopUIPlacardNotification(data);
        if (mishopUIPlacardNotification == null || (listM199636d = mishopUIPlacardNotification.m199636d()) == null) {
            return null;
        }
        List<MishopUIPlacardNotification.ShoppedProduct> list = listM199636d;
        int i14 = 10;
        ArrayList arrayList8 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MishopUIPlacardNotification.ShoppedProduct shoppedProduct = (MishopUIPlacardNotification.ShoppedProduct) it.next();
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            List<MishopUIPlacardNotification.Activity> listM199644a = shoppedProduct.getProducts().getOnMultiItemProducts().m199644a();
            if (listM199644a != null) {
                List<MishopUIPlacardNotification.Activity> list2 = listM199644a;
                arrayList = new ArrayList(C41064g.m123540y(list2, i14));
                for (MishopUIPlacardNotification.Activity activity : list2) {
                    arrayList.add(new ActivityNaturalKeyInput(activity.getOfferToken(), activity.getProductToken()));
                }
            } else {
                arrayList = null;
            }
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList);
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            List<MishopUIPlacardNotification.Car> listM199645b = shoppedProduct.getProducts().getOnMultiItemProducts().m199645b();
            if (listM199645b != null) {
                List<MishopUIPlacardNotification.Car> list3 = listM199645b;
                arrayList2 = new ArrayList(C41064g.m123540y(list3, i14));
                for (MishopUIPlacardNotification.Car car : list3) {
                    arrayList2.add(new CarNaturalKeyInput(car.getOfferToken(), AbstractC46506w0.INSTANCE.m146519c(car.m199640b())));
                }
            } else {
                arrayList2 = null;
            }
            AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(arrayList2);
            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
            List<MishopUIPlacardNotification.Flight> listM199646c = shoppedProduct.getProducts().getOnMultiItemProducts().m199646c();
            if (listM199646c != null) {
                List<MishopUIPlacardNotification.Flight> list4 = listM199646c;
                arrayList4 = new ArrayList(C41064g.m123540y(list4, i14));
                for (MishopUIPlacardNotification.Flight flight : list4) {
                    String offerToken = flight.getFlightNaturalKey().getOfferToken();
                    List<String> listM264929c = flight.getFlightNaturalKey().m264929c();
                    List<FlightNaturalKey.Traveler> listM264930d = flight.getFlightNaturalKey().m264930d();
                    ArrayList arrayList9 = new ArrayList(C41064g.m123540y(listM264930d, i14));
                    for (FlightNaturalKey.Traveler traveler : listM264930d) {
                        arrayList9.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(traveler.getAge()), traveler.getType()));
                    }
                    arrayList4.add(new FlightNaturalKeyInput(null, null, offerToken, listM264929c, arrayList9, 3, null));
                }
                arrayList3 = null;
            } else {
                arrayList3 = null;
                arrayList4 = null;
            }
            AbstractC46506w0 abstractC46506w0M146519c3 = companion3.m146519c(arrayList4);
            AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
            List<MishopUIPlacardNotification.GroundTransfer> listM199647d = shoppedProduct.getProducts().getOnMultiItemProducts().m199647d();
            if (listM199647d != null) {
                List<MishopUIPlacardNotification.GroundTransfer> list5 = listM199647d;
                arrayList5 = new ArrayList(C41064g.m123540y(list5, i14));
                Iterator<T> it4 = list5.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(new GroundTransfersNaturalKeyInput(((MishopUIPlacardNotification.GroundTransfer) it4.next()).getOfferToken()));
                }
            } else {
                arrayList5 = arrayList3;
            }
            AbstractC46506w0 abstractC46506w0M146519c4 = companion4.m146519c(arrayList5);
            AbstractC46506w0.Companion companion5 = AbstractC46506w0.INSTANCE;
            List<MishopUIPlacardNotification.Package> listM199648e = shoppedProduct.getProducts().getOnMultiItemProducts().m199648e();
            if (listM199648e != null) {
                List<MishopUIPlacardNotification.Package> list6 = listM199648e;
                arrayList6 = new ArrayList(C41064g.m123540y(list6, i14));
                Iterator<T> it5 = list6.iterator();
                while (it5.hasNext()) {
                    arrayList6.add(new PackageNaturalKeyInput(((MishopUIPlacardNotification.Package) it5.next()).getOfferToken()));
                }
            } else {
                arrayList6 = arrayList3;
            }
            AbstractC46506w0 abstractC46506w0M146519c5 = companion5.m146519c(arrayList6);
            AbstractC46506w0.Companion companion6 = AbstractC46506w0.INSTANCE;
            List<MishopUIPlacardNotification.Property> listM199649f = shoppedProduct.getProducts().getOnMultiItemProducts().m199649f();
            if (listM199649f != null) {
                List<MishopUIPlacardNotification.Property> list7 = listM199649f;
                arrayList7 = new ArrayList(C41064g.m123540y(list7, i14));
                for (MishopUIPlacardNotification.Property property : list7) {
                    MishopUIPlacardNotification mishopUIPlacardNotification2 = mishopUIPlacardNotification;
                    DateInput dateInput = new DateInput(property.getPropertyNaturalKey().getCheckIn().getDate().getDay(), property.getPropertyNaturalKey().getCheckIn().getDate().getMonth(), property.getPropertyNaturalKey().getCheckIn().getDate().getYear());
                    Iterator it6 = it;
                    DateInput dateInput2 = new DateInput(property.getPropertyNaturalKey().getCheckOut().getDate().getDay(), property.getPropertyNaturalKey().getCheckOut().getDate().getMonth(), property.getPropertyNaturalKey().getCheckOut().getDate().getYear());
                    String id4 = property.getPropertyNaturalKey().getId();
                    ax1 inventoryType = property.getPropertyNaturalKey().getInventoryType();
                    AbstractC46506w0.Companion companion7 = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0 abstractC46506w0M146519c6 = companion7.m146519c(property.getPropertyNaturalKey().getNoCreditCard());
                    String ratePlanId = property.getPropertyNaturalKey().getRatePlanId();
                    AbstractC46506w0 abstractC46506w0M146519c7 = companion7.m146519c(property.getPropertyNaturalKey().getRatePlanType());
                    String roomTypeId = property.getPropertyNaturalKey().getRoomTypeId();
                    List<PropertyNaturalKey.Room> listM265126j = property.getPropertyNaturalKey().m265126j();
                    ArrayList arrayList10 = new ArrayList(C41064g.m123540y(listM265126j, 10));
                    for (PropertyNaturalKey.Room room : listM265126j) {
                        arrayList10.add(new PropertyRoomInput(room.m265132a(), room.getNumberOfAdults(), null, 4, null));
                    }
                    arrayList7.add(new PropertyNaturalKeyInput(null, dateInput, dateInput2, null, id4, inventoryType, null, null, null, abstractC46506w0M146519c6, null, ratePlanId, abstractC46506w0M146519c7, arrayList10, roomTypeId, AbstractC46506w0.INSTANCE.m146519c(property.getPropertyNaturalKey().getShoppingPath()), 1481, null));
                    i14 = 10;
                    mishopUIPlacardNotification = mishopUIPlacardNotification2;
                    it = it6;
                }
            } else {
                arrayList7 = arrayList3;
            }
            MishopUIPlacardNotification mishopUIPlacardNotification3 = mishopUIPlacardNotification;
            Iterator it7 = it;
            int i15 = i14;
            arrayList8.add(new ShoppedProductInput(new MultiItemProductsInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, abstractC46506w0M146519c4, abstractC46506w0M146519c5, companion6.m146519c(arrayList7)), shoppedProduct.getShoppingPath()));
            i14 = i15;
            mishopUIPlacardNotification = mishopUIPlacardNotification3;
            it = it7;
        }
        MishopUIPlacardNotification mishopUIPlacardNotification4 = mishopUIPlacardNotification;
        AbstractC46506w0.Companion companion8 = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c8 = companion8.m146519c(mishopUIPlacardNotification4.getMultiItemPriceToken());
        jb2 placardType = mishopUIPlacardNotification4.getPlacardType();
        MishopUIPlacardNotification.PriceDetailsOptions priceDetailsOptions = mishopUIPlacardNotification4.getPriceDetailsOptions();
        return new MishopUIPlacardNotificationInput(abstractC46506w0M146519c8, placardType, companion8.m146519c(priceDetailsOptions != null ? new PriceDetailsOptionsInput(null, priceDetailsOptions.getMetaDeeplink(), companion8.m146519c(priceDetailsOptions.getNative()), null, 9, null) : null), arrayList8);
    }

    public final PriceSummaryInputData toPriceSummaryInput(@NotNull PackageDetailsPrimersQuery.Data data, String str, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ShoppingPathPrimers primersData = toPrimersData(data);
        PackagesUdpExtensions packagesUdpExtensions = PackagesUdpExtensions.INSTANCE;
        List<ShoppedProductInput> shoppedProducts = packagesUdpExtensions.getShoppedProducts(primersData);
        MishopUIPlacardNotification mishopUIPlacardNotification = getMishopUIPlacardNotification(data);
        PriceDetailsOptionsInput priceDetailsInput = packagesUdpExtensions.getPriceDetailsInput(mishopUIPlacardNotification != null ? mishopUIPlacardNotification.getPriceDetailsOptions() : null);
        if (str == null || shoppedProducts == null) {
            return null;
        }
        return new PriceSummaryInputData(shoppedProducts, str, sessionId, priceDetailsInput);
    }

    @NotNull
    public final ShoppingPathPrimers toPrimersData(@NotNull PackageDetailsPrimersQuery.Data data) {
        ArrayList arrayList;
        PackageDetailsPrimersQuery.State state;
        PackageDetailsPrimersQuery.Primers primers;
        PackageDetailsPrimersQuery.PricingDetailsPrimer pricingDetailsPrimer;
        List<PackageDetailsPrimersQuery.ShoppedProduct> listM249080a;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        PackageDetailsPrimersQuery.Primers primers2;
        List<PackageDetailsPrimersQuery.ProductContentPrimer> listM249095c;
        ShoppingPathPrimers.FlightPrimers flightContentPrimers;
        ShoppingPathPrimers.PropertyPrimers propertyContentPrimers;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ShoppingPathPrimers shoppingPathPrimers = new ShoppingPathPrimers();
        PackageDetailsPrimersQuery.OnPrebundlePackageDetailsPrimersSuccess onPrebundlePackageDetailsPrimersSuccess = data.getPackagePrimers().getPrebundlePackageDetailsPrimers().getOnPrebundlePackageDetailsPrimersSuccess();
        if (onPrebundlePackageDetailsPrimersSuccess != null && (primers2 = onPrebundlePackageDetailsPrimersSuccess.getPrimers()) != null && (listM249095c = primers2.m249095c()) != null) {
            for (PackageDetailsPrimersQuery.ProductContentPrimer productContentPrimer : listM249095c) {
                PackageDetailsPrimersQuery.OnMishopUIPropertyContentPrimer onMishopUIPropertyContentPrimer = productContentPrimer.getProductContentPrimer().getOnMishopUIPropertyContentPrimer();
                if (onMishopUIPropertyContentPrimer != null && (propertyContentPrimers = INSTANCE.toPropertyContentPrimers(onMishopUIPropertyContentPrimer)) != null) {
                    shoppingPathPrimers.setPropertyPrimers(propertyContentPrimers);
                }
                PackageDetailsPrimersQuery.OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer = productContentPrimer.getProductContentPrimer().getOnMishopUIFlightContentPrimer();
                if (onMishopUIFlightContentPrimer != null && (flightContentPrimers = INSTANCE.toFlightContentPrimers(onMishopUIFlightContentPrimer)) != null) {
                    shoppingPathPrimers.setFlightPrimers(flightContentPrimers);
                }
            }
        }
        String multiItemSessionId = null;
        if (onPrebundlePackageDetailsPrimersSuccess == null || (primers = onPrebundlePackageDetailsPrimersSuccess.getPrimers()) == null || (pricingDetailsPrimer = primers.getPricingDetailsPrimer()) == null || (listM249080a = pricingDetailsPrimer.m249080a()) == null) {
            arrayList = null;
        } else {
            List<PackageDetailsPrimersQuery.ShoppedProduct> list = listM249080a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (PackageDetailsPrimersQuery.ShoppedProduct shoppedProduct : list) {
                ShoppingPathPrimers.ShoppedProducts shoppedProducts = new ShoppingPathPrimers.ShoppedProducts();
                ShoppingPathPrimers.ShoppedProducts.MultiItemProducts multiItemProducts = new ShoppingPathPrimers.ShoppedProducts.MultiItemProducts();
                List<PackageDetailsPrimersQuery.Flight> listM249109a = shoppedProduct.getProducts().m249109a();
                if (listM249109a != null) {
                    List<PackageDetailsPrimersQuery.Flight> list2 = listM249109a;
                    arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(PackagesGraphQLExtensions.INSTANCE.toFlightNaturalKey(((PackageDetailsPrimersQuery.Flight) it.next()).getFlightNaturalKey()));
                    }
                } else {
                    arrayList2 = null;
                }
                multiItemProducts.setFlights(arrayList2);
                List<PackageDetailsPrimersQuery.Property> listM249111c = shoppedProduct.getProducts().m249111c();
                if (listM249111c != null) {
                    List<PackageDetailsPrimersQuery.Property> list3 = listM249111c;
                    arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
                    Iterator<T> it4 = list3.iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(PackagesGraphQLExtensions.INSTANCE.toPropertyNaturalKey(((PackageDetailsPrimersQuery.Property) it4.next()).getPropertyNaturalKey()));
                    }
                } else {
                    arrayList3 = null;
                }
                multiItemProducts.setProperty(arrayList3);
                List<PackageDetailsPrimersQuery.Package> listM249110b = shoppedProduct.getProducts().m249110b();
                if (listM249110b != null) {
                    List<PackageDetailsPrimersQuery.Package> list4 = listM249110b;
                    arrayList4 = new ArrayList(C41064g.m123540y(list4, 10));
                    Iterator<T> it5 = list4.iterator();
                    while (it5.hasNext()) {
                        arrayList4.add(PackagesGraphQLExtensions.INSTANCE.toPackageNaturalKey(((PackageDetailsPrimersQuery.Package) it5.next()).getPackageNaturalKey()));
                    }
                } else {
                    arrayList4 = null;
                }
                multiItemProducts.setPackages(arrayList4);
                shoppedProducts.setProducts(multiItemProducts);
                shoppedProducts.setShoppingPath(shoppedProduct.getShoppingPath());
                arrayList.add(shoppedProducts);
            }
        }
        shoppingPathPrimers.setPricingDetailsPrimers(arrayList);
        if (onPrebundlePackageDetailsPrimersSuccess != null && (state = onPrebundlePackageDetailsPrimersSuccess.getState()) != null) {
            multiItemSessionId = state.getMultiItemSessionId();
        }
        shoppingPathPrimers.setSessionId(multiItemSessionId);
        return shoppingPathPrimers;
    }

    public final String toToolbarData(@NotNull PackageDetailsPrimersQuery.Data data) {
        PackageDetailsPrimersQuery.Heading heading;
        EgdsHeadingFragment egdsHeadingFragment;
        Intrinsics.checkNotNullParameter(data, "<this>");
        PackageDetailsPrimersQuery.OnPrebundlePackageDetailsPrimersSuccess onPrebundlePackageDetailsPrimersSuccess = data.getPackagePrimers().getPrebundlePackageDetailsPrimers().getOnPrebundlePackageDetailsPrimersSuccess();
        if (onPrebundlePackageDetailsPrimersSuccess == null || (heading = onPrebundlePackageDetailsPrimersSuccess.getHeading()) == null || (egdsHeadingFragment = heading.getEgdsHeadingFragment()) == null) {
            return null;
        }
        return egdsHeadingFragment.getText();
    }
}
