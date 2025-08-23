package com.expedia.flights.rateDetails.banners;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.flights.C14424R;
import com.expedia.flights.rateDetails.banners.tracking.FlightsBannerCardTracking;
import com.expediagroup.egds.tokens.C18515R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPlacard;
import p415lq.FlightsPlacardFields;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FlightRateDetailsBanners.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\b*\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0019\u001a\u00020\b2\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00120\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\nR\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR$\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00120\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lcom/expedia/flights/rateDetails/banners/FlightRateDetailsBanners;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setupVMSubscriptions", "()V", "Llq/qc$b;", "toTrackImpressionAnalytics", "(Llq/qc$b;)V", "Llq/qc;", "trackImpressionWithMicroMessages", "(Llq/qc;)V", "Lvt3/b;", "", "Llq/pc;", "flightsBannerSubject", "Lcom/expedia/flights/rateDetails/banners/tracking/FlightsBannerCardTracking;", "rateDetailsTracking", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "setup", "(Lvt3/b;Lcom/expedia/flights/rateDetails/banners/tracking/FlightsBannerCardTracking;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "disposeSubscriptions", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lvt3/b;", "Lcom/expedia/flights/rateDetails/banners/tracking/FlightsBannerCardTracking;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightRateDetailsBanners extends LinearLayout {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;
    private C78332b<List<FlightsPlacard>> flightsBannerSubject;
    private NamedDrawableFinder namedDrawableFinder;
    private FlightsBannerCardTracking rateDetailsTracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightRateDetailsBanners(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.compositeDisposable = new C83961b();
    }

    private final void setupVMSubscriptions() {
        C78332b<List<FlightsPlacard>> c78332b = this.flightsBannerSubject;
        if (c78332b == null) {
            Intrinsics.m123828w("flightsBannerSubject");
            c78332b = null;
        }
        InterfaceC83962c interfaceC83962cSubscribe = c78332b.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.banners.FlightRateDetailsBanners.setupVMSubscriptions.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<FlightsPlacard> list) {
                FlightsPlacardFields.OnViewedAnalytics onViewedAnalytics;
                FlightRateDetailsBanners.this.removeAllViews();
                Intrinsics.m123812g(list);
                FlightRateDetailsBanners flightRateDetailsBanners = FlightRateDetailsBanners.this;
                int i14 = 0;
                for (T t14 : list) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    FlightsPlacard flightsPlacard = (FlightsPlacard) t14;
                    FlightsPlacard.OnFlightsIconPlacard onFlightsIconPlacard = flightsPlacard != null ? flightsPlacard.getOnFlightsIconPlacard() : null;
                    FlightsPlacardFields flightsPlacardFields = flightsPlacard != null ? flightsPlacard.getFlightsPlacardFields() : null;
                    if (onFlightsIconPlacard != null) {
                        View viewInflate = LayoutInflater.from(flightRateDetailsBanners.getContext()).inflate(C14424R.layout.frd_banner, (ViewGroup) flightRateDetailsBanners, false);
                        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.android.design.component.UDSBanner");
                        UDSBanner uDSBanner = (UDSBanner) viewInflate;
                        FlightsPlacard.Icon icon = onFlightsIconPlacard.getIcon();
                        uDSBanner.setHeading(flightsPlacardFields != null ? flightsPlacardFields.getHeading() : null);
                        uDSBanner.setBody(flightsPlacardFields != null ? flightsPlacardFields.getMessage() : null);
                        NamedDrawableFinder namedDrawableFinder = flightRateDetailsBanners.namedDrawableFinder;
                        if (namedDrawableFinder == null) {
                            Intrinsics.m123828w("namedDrawableFinder");
                            namedDrawableFinder = null;
                        }
                        uDSBanner.setLeftIconImage(namedDrawableFinder.getIconDrawableFromName(icon != null ? icon.getId() : null));
                        if (i14 != 0) {
                            ViewGroup.LayoutParams layoutParams = uDSBanner.getLayoutParams();
                            Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) uDSBanner.getContext().getResources().getDimension(C18515R.dimen.spacing__3x);
                        }
                        flightRateDetailsBanners.addView(uDSBanner);
                        if (flightsPlacardFields != null && (onViewedAnalytics = flightsPlacardFields.getOnViewedAnalytics()) != null) {
                            flightRateDetailsBanners.toTrackImpressionAnalytics(onViewedAnalytics);
                        }
                        if (flightsPlacardFields != null) {
                            flightRateDetailsBanners.trackImpressionWithMicroMessages(flightsPlacardFields);
                        }
                    }
                    i14 = i15;
                }
                FlightRateDetailsBanners flightRateDetailsBanners2 = FlightRateDetailsBanners.this;
                ViewExtensionsKt.setVisibility(flightRateDetailsBanners2, flightRateDetailsBanners2.getChildCount() != 0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toTrackImpressionAnalytics(FlightsPlacardFields.OnViewedAnalytics onViewedAnalytics) {
        FlightsBannerCardTracking flightsBannerCardTracking = this.rateDetailsTracking;
        if (flightsBannerCardTracking == null) {
            Intrinsics.m123828w("rateDetailsTracking");
            flightsBannerCardTracking = null;
        }
        flightsBannerCardTracking.trackImpressionEvent(C41062e.m123518e(new Pair(onViewedAnalytics.getFlightsAnalytics().getLinkName(), onViewedAnalytics.getFlightsAnalytics().getReferrerId())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackImpressionWithMicroMessages(FlightsPlacardFields flightsPlacardFields) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = flightsPlacardFields.m141542f().iterator();
        while (it.hasNext()) {
            UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = ((FlightsPlacardFields.OnViewedAnalyticsList) it.next()).getUisPrimeClientSideAnalytics();
            arrayList.add(new Pair(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName()));
            List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c = uisPrimeClientSideAnalytics.m120756c();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM120756c, 10));
            for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : listM120756c) {
                arrayList3.add(new Pair(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent()));
            }
            C41068k.m123544E(arrayList2, arrayList3);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        FlightsBannerCardTracking flightsBannerCardTracking = this.rateDetailsTracking;
        if (flightsBannerCardTracking == null) {
            Intrinsics.m123828w("rateDetailsTracking");
            flightsBannerCardTracking = null;
        }
        flightsBannerCardTracking.trackMicroMessageWithReferrer(arrayList, arrayList2, EventType.Impression.INSTANCE);
    }

    public final void disposeSubscriptions() {
        this.compositeDisposable.dispose();
    }

    public final void setup(@NotNull C78332b<List<FlightsPlacard>> flightsBannerSubject, @NotNull FlightsBannerCardTracking rateDetailsTracking, @NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(flightsBannerSubject, "flightsBannerSubject");
        Intrinsics.checkNotNullParameter(rateDetailsTracking, "rateDetailsTracking");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        this.flightsBannerSubject = flightsBannerSubject;
        this.rateDetailsTracking = rateDetailsTracking;
        this.namedDrawableFinder = namedDrawableFinder;
        setupVMSubscriptions();
    }
}
