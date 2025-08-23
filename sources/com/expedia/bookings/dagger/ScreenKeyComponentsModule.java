package com.expedia.bookings.dagger;

import ah3.C1009b;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.car.performance.CarLaunchKeyComponents;
import com.expedia.bookings.launch.incentives.IncentivesComponentsKt;
import com.expedia.bookings.launch.performacentti.HomeKeyComponents;
import com.expedia.bookings.loyalty.onboarding.OnboardingComponentsKt;
import com.expedia.bookings.ntti.LoginKeyComponentsKt;
import com.expedia.bookings.shoppingpath.HotelLaunchKeyComponents;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import com.expedia.cars.performance.CarDropOffKeyComponentsKt;
import com.expedia.cars.performance.CarInfositeComponentsKt;
import com.expedia.cars.performance.CarSrpKeyComponentsKt;
import com.expedia.communications.performance.VrboInboxComponentsKt;
import com.expedia.communications.performance.VrboInboxConversationDetailComponentsKt;
import com.expedia.creditcard.analytics.performance.CreditCardPillarPageKeyComponents;
import com.expedia.dealdiscovery.performance.DealDestinationComponents;
import com.expedia.dealdiscovery.performance.DealDiscoveryKeyComponents;
import com.expedia.flights.flightsInfoSite.performance.FlightsInfoSiteKeyComponents;
import com.expedia.flights.rateDetails.performance.FlightRateDetailsKeyComponents;
import com.expedia.flights.results.performance.PackagesFSRKeyComponents;
import com.expedia.hotels.infosite.performance.PackagesPDPKeyComponents;
import com.expedia.hotels.infosite.performance.PdpKeyComponents;
import com.expedia.hotels.searchresults.performance.LodgingSRPKeyComponents;
import com.expedia.hotels.searchresults.performance.PackagesSRPKeyComponents;
import com.expedia.insurtech.performance.confirmation.InsurtechConfirmationKeyComponentKt;
import com.expedia.insurtech.performance.postPurchase.PostPurchaseKeyComponentsKt;
import com.expedia.p125lx.infosite.performance.LXInfositeKeyComponentsKt;
import com.expedia.p125lx.searchresults.performance.LXResultsKeyComponentsKt;
import com.expedia.packages.cars.results.performance.PackagesCarSrpKeyComponentsKt;
import com.expedia.packages.udp.performance.PackagesUDPKeyComponents;
import com.expedia.performance.TripsKeyComponents;
import com.expedia.productdetails.keyComponents.LodgingProductDetailsKeyComponents;
import com.expedia.productsearchforms.keyComponents.CarsSearchFormsKeyComponents;
import com.expedia.productsearchresults.keyComponents.CarsSearchResultsKeyComponents;
import com.expedia.productsearchresults.keyComponents.LodgingSearchResultsKeyComponents;
import com.expedia.profile.account.AccountHomeKeyComponentsKt;
import com.expedia.search.performance.SearchKeyComponents;
import com.expedia.shopping.flights.search.performance.FlightLaunchKeyComponents;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rk0.C65648c;
import rk0.C65649d;

/* compiled from: ScreenKeyComponentsModule.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u0017J\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b-\u0010\u0017J\u0015\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b.\u0010\u0017J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b/\u0010\u0017J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b4\u0010\u0017J\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u00106\u001a\u000205H\u0007¢\u0006\u0004\b7\u00108J\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b;\u0010<J\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b?\u0010@J\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010B\u001a\u00020AH\u0007¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bE\u0010\u0017J\u0015\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bF\u0010\u0017J\u0015\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bG\u0010\u0017J\u0015\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bH\u0010\u0017J\u0015\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bI\u0010\u0017J\u0015\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bJ\u0010\u0017J\u0015\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bK\u0010\u0017J\u0015\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bL\u0010\u0017J\u0015\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bM\u0010\u0017J\u0015\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bN\u0010\u0017J\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010P\u001a\u00020OH\u0007¢\u0006\u0004\bQ\u0010RJ\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010T\u001a\u00020SH\u0007¢\u0006\u0004\bU\u0010VJ\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010X\u001a\u00020WH\u0007¢\u0006\u0004\bY\u0010ZJ\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\\\u001a\u00020[H\u0007¢\u0006\u0004\b]\u0010^J\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010`\u001a\u00020_H\u0007¢\u0006\u0004\ba\u0010bJ\u0015\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bc\u0010\u0017J\u0015\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bd\u0010\u0017J\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010f\u001a\u00020eH\u0007¢\u0006\u0004\bg\u0010hJ\u0015\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bi\u0010\u0017J\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010k\u001a\u00020jH\u0007¢\u0006\u0004\bl\u0010m¨\u0006n"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ScreenKeyComponentsModule;", "", "<init>", "()V", "Lcom/expedia/hotels/infosite/performance/PdpKeyComponents;", "pdpKeyComponents", "", "Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "providePdpKeyComponents", "(Lcom/expedia/hotels/infosite/performance/PdpKeyComponents;)Ljava/util/Set;", "Lcom/expedia/performance/TripsKeyComponents;", "tripsComponents", "provideTripsKeyComponents", "(Lcom/expedia/performance/TripsKeyComponents;)Ljava/util/Set;", "Lcom/expedia/flights/rateDetails/performance/FlightRateDetailsKeyComponents;", "flightsRateDetailsKeyComponents", "provideFlightsRateDetailsKeyComponents", "(Lcom/expedia/flights/rateDetails/performance/FlightRateDetailsKeyComponents;)Ljava/util/Set;", "Lcom/expedia/hotels/searchresults/performance/LodgingSRPKeyComponents;", "lodgingComponents", "provideLodgingKeyComponents", "(Lcom/expedia/hotels/searchresults/performance/LodgingSRPKeyComponents;)Ljava/util/Set;", "providePackagesSRPKeyComponents", "()Ljava/util/Set;", "Lcom/expedia/hotels/infosite/performance/PackagesPDPKeyComponents;", "packagesPDPKeyComponents", "providePackagesPDPKeyComponents", "(Lcom/expedia/hotels/infosite/performance/PackagesPDPKeyComponents;)Ljava/util/Set;", "providePackagesFSRKeyComponents", "Lcom/expedia/packages/udp/performance/PackagesUDPKeyComponents;", "packagesUDPKeyComponents", "providePackagesUDKeyComponents", "(Lcom/expedia/packages/udp/performance/PackagesUDPKeyComponents;)Ljava/util/Set;", "Lcom/expedia/bookings/launch/performacentti/HomeKeyComponents;", "homeKeyComponents", "provideHomeKeyComponents", "(Lcom/expedia/bookings/launch/performacentti/HomeKeyComponents;)Ljava/util/Set;", "Lah3/b;", "merchandisingKeyComponents", "provideMerchandisingKeyComponents", "(Lah3/b;)Ljava/util/Set;", "Lcom/expedia/dealdiscovery/performance/DealDiscoveryKeyComponents;", "dealDiscoveryKeyComponents", "provideDealDiscoveryKeyComponents", "(Lcom/expedia/dealdiscovery/performance/DealDiscoveryKeyComponents;)Ljava/util/Set;", "provideDealDestinationKeyComponents", "provideAccountHomeKeyComponents", "provideLoginKeyComponents", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "provideCheckoutKeyComponents", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)Ljava/util/Set;", "provideCheckoutConfirmationKeyComponents", "Lcom/expedia/shopping/flights/search/performance/FlightLaunchKeyComponents;", "flightLaunchKeyComponents", "provideFlightLaunchKeyComponents", "(Lcom/expedia/shopping/flights/search/performance/FlightLaunchKeyComponents;)Ljava/util/Set;", "Lcom/expedia/bookings/shoppingpath/HotelLaunchKeyComponents;", "hotelLaunchKeyComponents", "provideHotelLaunchKeyComponents", "(Lcom/expedia/bookings/shoppingpath/HotelLaunchKeyComponents;)Ljava/util/Set;", "Lcom/expedia/bookings/car/performance/CarLaunchKeyComponents;", "carLaunchKeyComponents", "provideCarLaunchKeyComponents", "(Lcom/expedia/bookings/car/performance/CarLaunchKeyComponents;)Ljava/util/Set;", "Lcom/expedia/search/performance/SearchKeyComponents;", "searchKeyComponent", "provideSearchKeyComponents", "(Lcom/expedia/search/performance/SearchKeyComponents;)Ljava/util/Set;", "provideLxResultsKeyComponents", "provideLxInfositeKeyComponents", "provideCarSrpKeyComponents", "providePackagesCarSrpKeyComponents", "provideCarDropOffKeyKeyComponents", "provideCarInfoSiteKeyComponents", "provideGetOnboardingKeyComponents", "provideGetPreSignInKeyComponents", "provideGetVrboInboxKeyComponents", "provideGetVrboInboxConversationDetailKeyComponents", "Lcom/expedia/productsearchresults/keyComponents/CarsSearchResultsKeyComponents;", "carsSearchResultsKeyComponents", "provideCarsSearchResultsKeyComponents", "(Lcom/expedia/productsearchresults/keyComponents/CarsSearchResultsKeyComponents;)Ljava/util/Set;", "Lcom/expedia/productsearchresults/keyComponents/LodgingSearchResultsKeyComponents;", "lodgingSearchResultsKeyComponents", "provideLodgingSearchResultsKeyComponents", "(Lcom/expedia/productsearchresults/keyComponents/LodgingSearchResultsKeyComponents;)Ljava/util/Set;", "Lcom/expedia/productsearchforms/keyComponents/CarsSearchFormsKeyComponents;", "carsSearchFormsKeyComponents", "provideCarsSearchFormsKeyComponents", "(Lcom/expedia/productsearchforms/keyComponents/CarsSearchFormsKeyComponents;)Ljava/util/Set;", "Lcom/expedia/productdetails/keyComponents/LodgingProductDetailsKeyComponents;", "lodgingProductDetailsKeyComponents", "provideLodgingProductDetailsKeyComponents", "(Lcom/expedia/productdetails/keyComponents/LodgingProductDetailsKeyComponents;)Ljava/util/Set;", "Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;", "bookingServicingKeyComponents", "provideBookingServicingKeyComponents", "(Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;)Ljava/util/Set;", "provideInsurtechConfirmationKeyComponents", "provideInsurtechPostPurchaseKeyComponents", "Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSiteKeyComponents;", "flightsInfoSiteKeyComponents", "provideFlightsInfoSiteKeyComponents", "(Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSiteKeyComponents;)Ljava/util/Set;", "provideIncentivesKeyComponents", "Lcom/expedia/creditcard/analytics/performance/CreditCardPillarPageKeyComponents;", "creditCardPillarPageKeyComponents", "provideCreditCardPillarPageKeyComponents", "(Lcom/expedia/creditcard/analytics/performance/CreditCardPillarPageKeyComponents;)Ljava/util/Set;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule {
    public static final int $stable = 0;

    @NotNull
    public static final ScreenKeyComponentsModule INSTANCE = new ScreenKeyComponentsModule();

    private ScreenKeyComponentsModule() {
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideAccountHomeKeyComponents() {
        return AccountHomeKeyComponentsKt.getAccountHomeKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideBookingServicingKeyComponents(@NotNull BookingServicingKeyComponents bookingServicingKeyComponents) {
        Intrinsics.checkNotNullParameter(bookingServicingKeyComponents, "bookingServicingKeyComponents");
        return bookingServicingKeyComponents.getComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideCarDropOffKeyKeyComponents() {
        return CarDropOffKeyComponentsKt.carDropOffKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideCarInfoSiteKeyComponents() {
        return CarInfositeComponentsKt.carInfoSiteKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideCarLaunchKeyComponents(@NotNull CarLaunchKeyComponents carLaunchKeyComponents) {
        Intrinsics.checkNotNullParameter(carLaunchKeyComponents, "carLaunchKeyComponents");
        return carLaunchKeyComponents.getKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideCarSrpKeyComponents() {
        return CarSrpKeyComponentsKt.carSrpKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideCarsSearchFormsKeyComponents(@NotNull CarsSearchFormsKeyComponents carsSearchFormsKeyComponents) {
        Intrinsics.checkNotNullParameter(carsSearchFormsKeyComponents, "carsSearchFormsKeyComponents");
        return carsSearchFormsKeyComponents.getComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideCarsSearchResultsKeyComponents(@NotNull CarsSearchResultsKeyComponents carsSearchResultsKeyComponents) {
        Intrinsics.checkNotNullParameter(carsSearchResultsKeyComponents, "carsSearchResultsKeyComponents");
        return carsSearchResultsKeyComponents.getComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideCheckoutConfirmationKeyComponents() {
        return C65648c.m205271b();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideCheckoutKeyComponents(@NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        return C65649d.m205273b(tnlEvaluator);
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideCreditCardPillarPageKeyComponents(@NotNull CreditCardPillarPageKeyComponents creditCardPillarPageKeyComponents) {
        Intrinsics.checkNotNullParameter(creditCardPillarPageKeyComponents, "creditCardPillarPageKeyComponents");
        return creditCardPillarPageKeyComponents.keyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideDealDestinationKeyComponents() {
        return DealDestinationComponents.INSTANCE.getKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideDealDiscoveryKeyComponents(@NotNull DealDiscoveryKeyComponents dealDiscoveryKeyComponents) {
        Intrinsics.checkNotNullParameter(dealDiscoveryKeyComponents, "dealDiscoveryKeyComponents");
        return dealDiscoveryKeyComponents.getKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideFlightLaunchKeyComponents(@NotNull FlightLaunchKeyComponents flightLaunchKeyComponents) {
        Intrinsics.checkNotNullParameter(flightLaunchKeyComponents, "flightLaunchKeyComponents");
        return flightLaunchKeyComponents.getKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideFlightsInfoSiteKeyComponents(@NotNull FlightsInfoSiteKeyComponents flightsInfoSiteKeyComponents) {
        Intrinsics.checkNotNullParameter(flightsInfoSiteKeyComponents, "flightsInfoSiteKeyComponents");
        return flightsInfoSiteKeyComponents.getComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideFlightsRateDetailsKeyComponents(@NotNull FlightRateDetailsKeyComponents flightsRateDetailsKeyComponents) {
        Intrinsics.checkNotNullParameter(flightsRateDetailsKeyComponents, "flightsRateDetailsKeyComponents");
        return flightsRateDetailsKeyComponents.flightRateDetailsComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideGetOnboardingKeyComponents() {
        return OnboardingComponentsKt.getOnboardingKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideGetPreSignInKeyComponents() {
        return OnboardingComponentsKt.getPreSignInKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideGetVrboInboxConversationDetailKeyComponents() {
        return VrboInboxConversationDetailComponentsKt.getVrboInboxConversationDetailComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideGetVrboInboxKeyComponents() {
        return VrboInboxComponentsKt.getVrboInboxComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideHomeKeyComponents(@NotNull HomeKeyComponents homeKeyComponents) {
        Intrinsics.checkNotNullParameter(homeKeyComponents, "homeKeyComponents");
        return homeKeyComponents.getKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideHotelLaunchKeyComponents(@NotNull HotelLaunchKeyComponents hotelLaunchKeyComponents) {
        Intrinsics.checkNotNullParameter(hotelLaunchKeyComponents, "hotelLaunchKeyComponents");
        return hotelLaunchKeyComponents.getKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideIncentivesKeyComponents() {
        return IncentivesComponentsKt.getIncentivesComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideInsurtechConfirmationKeyComponents() {
        return InsurtechConfirmationKeyComponentKt.getInsurtechConfirmationKeyComponent();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideInsurtechPostPurchaseKeyComponents() {
        return PostPurchaseKeyComponentsKt.getInsurtechPostPurchaseKeyComponent();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideLodgingKeyComponents(@NotNull LodgingSRPKeyComponents lodgingComponents) {
        Intrinsics.checkNotNullParameter(lodgingComponents, "lodgingComponents");
        return lodgingComponents.getComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideLodgingProductDetailsKeyComponents(@NotNull LodgingProductDetailsKeyComponents lodgingProductDetailsKeyComponents) {
        Intrinsics.checkNotNullParameter(lodgingProductDetailsKeyComponents, "lodgingProductDetailsKeyComponents");
        return LodgingProductDetailsKeyComponents.getComponents$default(lodgingProductDetailsKeyComponents, null, 1, null);
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideLodgingSearchResultsKeyComponents(@NotNull LodgingSearchResultsKeyComponents lodgingSearchResultsKeyComponents) {
        Intrinsics.checkNotNullParameter(lodgingSearchResultsKeyComponents, "lodgingSearchResultsKeyComponents");
        return lodgingSearchResultsKeyComponents.getComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideLoginKeyComponents() {
        return CollectionsKt.m123362v1(LoginKeyComponentsKt.getLoginKeyComponents());
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideLxInfositeKeyComponents() {
        return LXInfositeKeyComponentsKt.lxInfositeComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideLxResultsKeyComponents() {
        return LXResultsKeyComponentsKt.lxResultsComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideMerchandisingKeyComponents(@NotNull C1009b merchandisingKeyComponents) {
        Intrinsics.checkNotNullParameter(merchandisingKeyComponents, "merchandisingKeyComponents");
        return merchandisingKeyComponents.m3111a();
    }

    @NotNull
    public final Set<ScreenKeyComponent> providePackagesCarSrpKeyComponents() {
        return PackagesCarSrpKeyComponentsKt.packagesCarSrpKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> providePackagesFSRKeyComponents() {
        return PackagesFSRKeyComponents.INSTANCE.getComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> providePackagesPDPKeyComponents(@NotNull PackagesPDPKeyComponents packagesPDPKeyComponents) {
        Intrinsics.checkNotNullParameter(packagesPDPKeyComponents, "packagesPDPKeyComponents");
        return packagesPDPKeyComponents.getComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> providePackagesSRPKeyComponents() {
        return PackagesSRPKeyComponents.INSTANCE.getComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> providePackagesUDKeyComponents(@NotNull PackagesUDPKeyComponents packagesUDPKeyComponents) {
        Intrinsics.checkNotNullParameter(packagesUDPKeyComponents, "packagesUDPKeyComponents");
        return packagesUDPKeyComponents.getComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> providePdpKeyComponents(@NotNull PdpKeyComponents pdpKeyComponents) {
        Intrinsics.checkNotNullParameter(pdpKeyComponents, "pdpKeyComponents");
        return pdpKeyComponents.getKeyComponents();
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideSearchKeyComponents(@NotNull SearchKeyComponents searchKeyComponent) {
        Intrinsics.checkNotNullParameter(searchKeyComponent, "searchKeyComponent");
        return C41082y.m123637m(searchKeyComponent.getKeyComponents(SearchKeyComponents.SearchScreen.SEARCH_LOB), searchKeyComponent.getKeyComponents(SearchKeyComponents.SearchScreen.SEARCH_DIALOG));
    }

    @NotNull
    public final Set<ScreenKeyComponent> provideTripsKeyComponents(@NotNull TripsKeyComponents tripsComponents) {
        Intrinsics.checkNotNullParameter(tripsComponents, "tripsComponents");
        return tripsComponents.components();
    }
}
