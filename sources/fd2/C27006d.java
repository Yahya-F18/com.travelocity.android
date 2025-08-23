package fd2;

import cd2.C7951r;
import cd2.CardLinkData;
import cd2.LodgingCardData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import ob2.C57251a;
import ob2.C57253c;
import ob2.C57254d;
import ob2.C57255e;
import ob2.C57256f;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p654uv.ShoppingListingContainer;
import tz2.InterfaceC74590v;
import vh2.C77793n;

/* compiled from: LodgingCarouselTracking.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u00020\u001b*\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lfd2/d;", "", "<init>", "()V", "Ltz2/v;", "tracking", "Luv/g$c;", "clickstreamAnalytics", "", PhoneLaunchActivity.TAG, "(Ltz2/v;Luv/g$c;)V", "Lcd2/k;", "cardData", "", "cardIndex", "clickStreamAnalytics", "g", "(Ltz2/v;Lcd2/k;ILuv/g$c;)V", "d", "card", "Lfd2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcd2/k;)Lfd2/a;", "Lke/a;", "actionClickStreamEvent", "h", "(Ltz2/v;Luv/g$c;Lke/a;)V", "", "b", "(Luv/g$c;)Z", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "e", "(Ltz2/v;ILcd2/k;Luv/g$c;)V", "analyticsInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Lfd2/a;)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fd2.d */
/* loaded from: classes19.dex */
public final class C27006d {

    /* renamed from: a */
    @NotNull
    public static final C27006d f99011a = new C27006d();

    /* renamed from: a */
    public final C27000a m80201a(@NotNull LodgingCardData card) {
        String rawValue;
        LodgingCard.Analytics2 analytics;
        Intrinsics.checkNotNullParameter(card, "card");
        String rawValue2 = vr0.f205000g.getRawValue();
        LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURIM32684a = C7951r.m32684a(card);
        ClientSideAnalytics clientSideAnalytics = (onShoppingNavigateToURIM32684a == null || (analytics = onShoppingNavigateToURIM32684a.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        CardLinkData cardLink = card.getCardLink();
        UisPrimeClientSideAnalytics intersectionAnalytics = cardLink != null ? cardLink.getIntersectionAnalytics() : null;
        if (clientSideAnalytics == null) {
            if (intersectionAnalytics != null) {
                return new C27000a(intersectionAnalytics.getReferrerId(), intersectionAnalytics.getLinkName(), rawValue2, C77793n.m244609E(intersectionAnalytics.m120756c()));
            }
            return null;
        }
        String referrerId = clientSideAnalytics.getReferrerId();
        String linkName = clientSideAnalytics.getLinkName();
        vr0 eventType = clientSideAnalytics.getEventType();
        return new C27000a(referrerId, linkName, (eventType == null || (rawValue = eventType.getRawValue()) == null) ? rawValue2 : rawValue, null, 8, null);
    }

    /* renamed from: b */
    public final boolean m80202b(@NotNull ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(clickstreamAnalytics, "<this>");
        ShoppingListingContainer.ContentListAttribute contentListAttribute = (ShoppingListingContainer.ContentListAttribute) CollectionsKt.firstOrNull(clickstreamAnalytics.m239734b());
        return (contentListAttribute == null || contentListAttribute.getShoppingListingContentListAttributes().getOnDestinationListContentEventAttributes() == null) ? false : true;
    }

    /* renamed from: c */
    public final void m80203c(InterfaceC74590v tracking, C27000a analyticsInfo) {
        if (analyticsInfo != null) {
            tracking.trackEvent(analyticsInfo.getReferrerId(), analyticsInfo.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String(), analyticsInfo.getEventType(), analyticsInfo.m80120c());
        }
    }

    /* renamed from: d */
    public final void m80204d(@NotNull InterfaceC74590v tracking, @NotNull LodgingCardData cardData, int cardIndex, ShoppingListingContainer.ClickstreamAnalytics clickStreamAnalytics) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        m80203c(tracking, m80201a(cardData));
        m80205e(tracking, cardIndex, cardData, clickStreamAnalytics);
    }

    /* renamed from: e */
    public final void m80205e(InterfaceC74590v tracking, int index, LodgingCardData card, ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics) {
        if (clickstreamAnalytics == null || !f99011a.m80202b(clickstreamAnalytics)) {
            return;
        }
        InterfaceC74590v.a.m234668b(tracking, C57254d.f227244a.m178508b(clickstreamAnalytics, card, index), null, 2, null);
    }

    /* renamed from: f */
    public final void m80206f(@NotNull InterfaceC74590v tracking, @NotNull ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(clickstreamAnalytics, "clickstreamAnalytics");
        if (m80202b(clickstreamAnalytics)) {
            InterfaceC74590v.a.m234668b(tracking, C57251a.f227241a.m178503a(clickstreamAnalytics), null, 2, null);
        } else {
            C57255e.m178512d(tracking, clickstreamAnalytics);
        }
    }

    /* renamed from: g */
    public final void m80207g(@NotNull InterfaceC74590v tracking, @NotNull LodgingCardData cardData, int cardIndex, ShoppingListingContainer.ClickstreamAnalytics clickStreamAnalytics) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        UisPrimeClientSideAnalytics intersectionAnalytics = cardData.getMediaSection().getGallery().getIntersectionAnalytics();
        if (intersectionAnalytics != null) {
            tracking.trackEvent(intersectionAnalytics.getReferrerId(), intersectionAnalytics.getLinkName(), vr0.f205001h.getRawValue(), C77793n.m244609E(intersectionAnalytics.m120756c()));
        }
        if (clickStreamAnalytics == null || !f99011a.m80202b(clickStreamAnalytics)) {
            return;
        }
        InterfaceC74590v.a.m234668b(tracking, C57253c.f227243a.m178506b(clickStreamAnalytics, cardData, cardIndex), null, 2, null);
    }

    /* renamed from: h */
    public final void m80208h(@NotNull InterfaceC74590v tracking, ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics, ClickStreamEventFragment actionClickStreamEvent) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC74590v.a.m234668b(tracking, C57256f.f227245a.m178513a(clickstreamAnalytics, actionClickStreamEvent), null, 2, null);
    }
}
