package com.expedia.bookings.itin.flight.pricingRewards.additionalInfo;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.data.AirportInfo;
import com.expedia.bookings.itin.tripstore.data.FlightOrLegRules;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.RulesWithURL;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightItinPricingRewardsAdditionalInfoDialogFragmentViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR,\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190 0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001dR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001dR \u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u001d¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/FlightItinPricingRewardsAdditionalInfoDialogFragmentViewModelImpl;", "Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoDialogFragmentViewModel;", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "webViewLauncher", "<init>", "(Lvt3/a;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;)V", "it", "", "setBodyTextIfAvailable", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "createAdditionalFeesLinkTextViewsIfApplicable", "setSubscriptions", "()V", "Lvt3/a;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "Lvt3/b;", "", "bodyTextSubject", "Lvt3/b;", "getBodyTextSubject", "()Lvt3/b;", "dismissDialogSubject", "getDismissDialogSubject", "Lkotlin/Pair;", "createAdditionalFeesLinkSubject", "getCreateAdditionalFeesLinkSubject", "openAdditionalFeesLinkInBrowserSubject", "getOpenAdditionalFeesLinkInBrowserSubject", "clearAdditionalFeesLinksSubject", "getClearAdditionalFeesLinksSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.FlightItinPricingRewardsAdditionalInfoDialogFragmentViewModelImpl */
/* loaded from: classes4.dex */
public final class C11498x15aebcf9 implements ItinPricingRewardsAdditionalInfoDialogFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> bodyTextSubject;

    @NotNull
    private final C78332b<Unit> clearAdditionalFeesLinksSubject;

    @NotNull
    private final C78332b<Pair<String, String>> createAdditionalFeesLinkSubject;

    @NotNull
    private final C78332b<Unit> dismissDialogSubject;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final C78331a<Itin> itinSubject;

    @NotNull
    private final C78332b<String> openAdditionalFeesLinkInBrowserSubject;

    @NotNull
    private final StringSource stringProvider;

    @NotNull
    private final WebViewLauncher webViewLauncher;

    public C11498x15aebcf9(@NotNull C78331a<Itin> itinSubject, @NotNull ItinIdentifier identifier, @NotNull StringSource stringProvider, @NotNull WebViewLauncher webViewLauncher) {
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        this.itinSubject = itinSubject;
        this.identifier = identifier;
        this.stringProvider = stringProvider;
        this.webViewLauncher = webViewLauncher;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.bodyTextSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.dismissDialogSubject = c78332bM246056c2;
        C78332b<Pair<String, String>> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.createAdditionalFeesLinkSubject = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.openAdditionalFeesLinkInBrowserSubject = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.clearAdditionalFeesLinksSubject = c78332bM246056c5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createAdditionalFeesLinkTextViewsIfApplicable(Itin it) {
        RulesWithURL additionalAirlineFees;
        ItinLeg itinLeg;
        AirportInfo arrivalAirport;
        for (ItinFlight itinFlight : it.getAllFlights()) {
            List<ItinLeg> legs = itinFlight.getLegs();
            String url = null;
            String city = (legs == null || (itinLeg = (ItinLeg) CollectionsKt.firstOrNull(legs)) == null || (arrivalAirport = itinLeg.getArrivalAirport()) == null) ? null : arrivalAirport.getCity();
            FlightOrLegRules rules = itinFlight.getRules();
            if (rules != null && (additionalAirlineFees = rules.getAdditionalAirlineFees()) != null) {
                url = additionalAirlineFees.getUrl();
            }
            if (city != null && url != null) {
                getCreateAdditionalFeesLinkSubject().onNext(new Pair<>(this.stringProvider.fetchWithPhrase(C9867R.string.f46943xca3d847c, C41076s.m123584f(TuplesKt.m122991a("city", city))), url));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBodyTextIfAvailable(Itin it) {
        FlightOrLegRules rules;
        RulesWithURL additionalAirlineFees;
        String text;
        ItinFlight flightMatchingUniqueIdOrFirstFlightIfPresent = TripExtensionsKt.getFlightMatchingUniqueIdOrFirstFlightIfPresent(it, this.identifier.getUniqueId());
        if (flightMatchingUniqueIdOrFirstFlightIfPresent == null || (rules = flightMatchingUniqueIdOrFirstFlightIfPresent.getRules()) == null || (additionalAirlineFees = rules.getAdditionalAirlineFees()) == null || (text = additionalAirlineFees.getText()) == null) {
            return;
        }
        getBodyTextSubject().onNext(text);
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragmentViewModel
    @NotNull
    public C78332b<String> getBodyTextSubject() {
        return this.bodyTextSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragmentViewModel
    @NotNull
    public C78332b<Unit> getClearAdditionalFeesLinksSubject() {
        return this.clearAdditionalFeesLinksSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragmentViewModel
    @NotNull
    public C78332b<Pair<String, String>> getCreateAdditionalFeesLinkSubject() {
        return this.createAdditionalFeesLinkSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragmentViewModel
    @NotNull
    public C78332b<Unit> getDismissDialogSubject() {
        return this.dismissDialogSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragmentViewModel
    @NotNull
    public C78332b<String> getOpenAdditionalFeesLinkInBrowserSubject() {
        return this.openAdditionalFeesLinkInBrowserSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragmentViewModel
    public void setSubscriptions() {
        this.itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.FlightItinPricingRewardsAdditionalInfoDialogFragmentViewModelImpl.setSubscriptions.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                C11498x15aebcf9.this.getClearAdditionalFeesLinksSubject().onNext(Unit.f159932a);
                C11498x15aebcf9 c11498x15aebcf9 = C11498x15aebcf9.this;
                Intrinsics.m123812g(itin);
                c11498x15aebcf9.setBodyTextIfAvailable(itin);
                C11498x15aebcf9.this.createAdditionalFeesLinkTextViewsIfApplicable(itin);
            }
        });
        getOpenAdditionalFeesLinkInBrowserSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.FlightItinPricingRewardsAdditionalInfoDialogFragmentViewModelImpl.setSubscriptions.2
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                WebViewLauncher webViewLauncher = C11498x15aebcf9.this.webViewLauncher;
                Intrinsics.m123812g(str);
                webViewLauncher.launchBrowserWithURL(str);
                C11498x15aebcf9.this.getDismissDialogSubject().onNext(Unit.f159932a);
            }
        });
    }
}
