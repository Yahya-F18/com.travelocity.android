package com.expedia.flights.rateDetails.freecancellation;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.flights.C14424R;
import com.expedia.flights.shared.FlightsConstants;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md0.o81;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p415lq.FlightsPlacard;
import p415lq.FlightsPlacardFields;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FreeCancellationCard.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/flights/rateDetails/freecancellation/FreeCancellationCard;", "Lcom/expedia/android/design/component/UDSMessagingCard;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setupCardData", "()V", "", "url", "handleWhatApiShouldHaveHandled", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lvt3/b;", "Llq/pc;", "freeCancellationCardSubject", "setup", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lvt3/b;)V", "disposeSubscriptions", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lvt3/b;", "getFreeCancellationCardSubject", "()Lvt3/b;", "setFreeCancellationCardSubject", "(Lvt3/b;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FreeCancellationCard extends UDSMessagingCard {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;
    public C78332b<FlightsPlacard> freeCancellationCardSubject;
    private NamedDrawableFinder namedDrawableFinder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FreeCancellationCard(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.compositeDisposable = new C83961b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleWhatApiShouldHaveHandled(String url) {
        if (Intrinsics.m123810e(CollectionsKt.m123304G0(StringsKt.split$default(url, new String[]{AgentHeaderCreator.AGENT_DIVIDER}, false, 0, 6, null)), FlightsConstants.FREE_CANCELLATION_IMAGE_NAME)) {
            setLeftIconImage(C0149a.getDrawable(getContext(), C14424R.drawable.free_cancellation));
        } else {
            new PicassoHelper.Builder(getLeftIcon()).build().load(url);
        }
    }

    private final void setupCardData() {
        InterfaceC83962c interfaceC83962cSubscribe = getFreeCancellationCardSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.freecancellation.FreeCancellationCard.setupCardData.1
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightsPlacard flightsPlacard) {
                FlightsPlacard.OnFlightsIconPlacard onFlightsIconPlacard = flightsPlacard.getOnFlightsIconPlacard();
                FlightsPlacard.OnFlightsImagePlacard onFlightsImagePlacard = flightsPlacard.getOnFlightsImagePlacard();
                FlightsPlacardFields flightsPlacardFields = flightsPlacard.getFlightsPlacardFields();
                if (onFlightsImagePlacard != null) {
                    FreeCancellationCard.this.setHeading(flightsPlacardFields.getHeading());
                    FreeCancellationCard.this.setBody(flightsPlacardFields.getMessage());
                    FreeCancellationCard.this.getLeftIcon().setVisibility(0);
                    FreeCancellationCard.this.handleWhatApiShouldHaveHandled(onFlightsImagePlacard.getImage().getUrl());
                    FreeCancellationCard.this.setVisibility(0);
                } else if (onFlightsIconPlacard != null) {
                    FlightsPlacard.Icon icon = onFlightsIconPlacard.getIcon();
                    FreeCancellationCard freeCancellationCard = FreeCancellationCard.this;
                    freeCancellationCard.setHeading(flightsPlacardFields.getHeading());
                    freeCancellationCard.setBody(flightsPlacardFields.getMessage());
                    NamedDrawableFinder namedDrawableFinder = freeCancellationCard.namedDrawableFinder;
                    if (namedDrawableFinder == null) {
                        Intrinsics.m123828w("namedDrawableFinder");
                        namedDrawableFinder = null;
                    }
                    freeCancellationCard.setLeftIconImageWithBackground(namedDrawableFinder.getIconDrawableFromName(icon != null ? icon.getId() : null));
                    FreeCancellationCard.this.setVisibility(0);
                }
                if (flightsPlacardFields.getBackgroundTheme() == o81.f196905g) {
                    FreeCancellationCard.this.highlightCard();
                } else if (flightsPlacardFields.getBackgroundTheme() == o81.f196907i) {
                    FreeCancellationCard.this.primaryColorBackground();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    public final void disposeSubscriptions() {
        this.compositeDisposable.dispose();
    }

    @NotNull
    public final C78332b<FlightsPlacard> getFreeCancellationCardSubject() {
        C78332b<FlightsPlacard> c78332b = this.freeCancellationCardSubject;
        if (c78332b != null) {
            return c78332b;
        }
        Intrinsics.m123828w("freeCancellationCardSubject");
        return null;
    }

    public final void setFreeCancellationCardSubject(@NotNull C78332b<FlightsPlacard> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.freeCancellationCardSubject = c78332b;
    }

    public final void setup(@NotNull NamedDrawableFinder namedDrawableFinder, @NotNull C78332b<FlightsPlacard> freeCancellationCardSubject) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(freeCancellationCardSubject, "freeCancellationCardSubject");
        this.namedDrawableFinder = namedDrawableFinder;
        setFreeCancellationCardSubject(freeCancellationCardSubject);
        setupCardData();
    }
}
