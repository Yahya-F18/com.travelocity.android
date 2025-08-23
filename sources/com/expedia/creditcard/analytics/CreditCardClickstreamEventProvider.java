package com.expedia.creditcard.analytics;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.creditcard.analytics.CreditCardTrackingEvent;
import com.p063eg.clickstream.Event;
import g51.AdditionalContext;
import g51.OnekeyCreditCardWalletSelected;
import g51.UserInterface;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y41.Experience;
import y41.OnekeyCreditCardLandingViewed;

/* compiled from: CreditCardClickstreamEventProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/creditcard/analytics/CreditCardClickstreamEventProvider;", "", "<init>", "()V", "getTrackingEvent", "Lcom/eg/clickstream/Event;", "event", "Lcom/expedia/creditcard/analytics/CreditCardTrackingEvent;", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardClickstreamEventProvider {
    public static final int $stable = 0;

    @NotNull
    public static final CreditCardClickstreamEventProvider INSTANCE = new CreditCardClickstreamEventProvider();

    private CreditCardClickstreamEventProvider() {
    }

    @NotNull
    public final Event getTrackingEvent(@NotNull CreditCardTrackingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof CreditCardTrackingEvent.LandingViewed) {
            CreditCardTrackingEvent.LandingViewed landingViewed = (CreditCardTrackingEvent.LandingViewed) event;
            return new OnekeyCreditCardLandingViewed(new y41.Event(null, landingViewed.getEventCategory(), null, null, null, null, null, null, 253, null), new Experience(landingViewed.getPageName()));
        }
        if (!(event instanceof CreditCardTrackingEvent.WalletSelected)) {
            throw new NoWhenBranchMatchedException();
        }
        CreditCardTrackingEvent.WalletSelected walletSelected = (CreditCardTrackingEvent.WalletSelected) event;
        return new OnekeyCreditCardWalletSelected(new g51.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new g51.Experience(walletSelected.getPageName()), new AdditionalContext(new UserInterface(walletSelected.getComponentName())));
    }
}
