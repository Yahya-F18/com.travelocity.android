package et2;

import ao0.ExploreBabyquipSelected;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d50.SharedUIAndroid_BabyQuipCarouselQuery;
import f50.TripsUIBabyQuipCarouselButton;
import gn0.BabyquipItemSelected;
import gn0.Event;
import hn0.BabyquipPresented;
import i50.TripsUIMessagingLinkActionCard;
import k50.TripsUIEGClickstreamEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIButton;
import t50.TripsUILinkActionButton;
import t50.TripsUiLinkAction;
import xo0.RedirectNoticePresented;
import yo0.RedirectNoticeSelected;
import zn0.ExploreBabyquipPresented;

/* compiled from: BabyQuipUtils.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u000e*\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ld50/a$f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld50/a$f;)Ljava/lang/String;", "Lk50/g;", "Lhn0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lk50/g;)Lhn0/a;", "Lgn0/a;", "b", "(Lk50/g;)Lgn0/a;", "Lzn0/b;", "d", "(Lk50/g;)Lzn0/b;", "Lao0/b;", "e", "(Lk50/g;)Lao0/b;", "Lxo0/b;", PhoneLaunchActivity.TAG, "(Lk50/g;)Lxo0/b;", "Lyo0/b;", "g", "(Lk50/g;)Lyo0/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: et2.h0 */
/* loaded from: classes2.dex */
public final class C25634h0 {
    /* renamed from: a */
    public static final String m76215a(@NotNull SharedUIAndroid_BabyQuipCarouselQuery.ExploreButton exploreButton) {
        TripsUIBabyQuipCarouselButton.OnTripsUILinkActionButton onTripsUILinkActionButton;
        TripsUILinkActionButton tripsUILinkActionButton;
        TripsUILinkActionButton.Button button;
        TripsUIButton tripsUIButton;
        TripsUIMessagingLinkActionCard tripsUIMessagingLinkActionCard;
        TripsUIMessagingLinkActionCard.Link link;
        TripsUiLinkAction tripsUiLinkAction;
        Intrinsics.checkNotNullParameter(exploreButton, "<this>");
        TripsUIBabyQuipCarouselButton.Action action = exploreButton.getTripsUIBabyQuipCarouselButton().getAction();
        String str = action.get__typename();
        if (Intrinsics.m123810e(str, "TripsUIMessagingLinkActionCard")) {
            TripsUIBabyQuipCarouselButton.OnTripsUIMessagingLinkActionCard onTripsUIMessagingLinkActionCard = action.getOnTripsUIMessagingLinkActionCard();
            if (onTripsUIMessagingLinkActionCard == null || (tripsUIMessagingLinkActionCard = onTripsUIMessagingLinkActionCard.getTripsUIMessagingLinkActionCard()) == null || (link = tripsUIMessagingLinkActionCard.getLink()) == null || (tripsUiLinkAction = link.getTripsUiLinkAction()) == null) {
                return null;
            }
            return tripsUiLinkAction.getAccessibility();
        }
        if (!Intrinsics.m123810e(str, "TripsUILinkActionButton") || (onTripsUILinkActionButton = action.getOnTripsUILinkActionButton()) == null || (tripsUILinkActionButton = onTripsUILinkActionButton.getTripsUILinkActionButton()) == null || (button = tripsUILinkActionButton.getButton()) == null || (tripsUIButton = button.getTripsUIButton()) == null) {
            return null;
        }
        return tripsUIButton.getAccessibility();
    }

    @NotNull
    /* renamed from: b */
    public static final BabyquipItemSelected m76216b(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new BabyquipItemSelected(new Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }

    @NotNull
    /* renamed from: c */
    public static final BabyquipPresented m76217c(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new BabyquipPresented(new hn0.Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }

    @NotNull
    /* renamed from: d */
    public static final ExploreBabyquipPresented m76218d(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new ExploreBabyquipPresented(new zn0.Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }

    @NotNull
    /* renamed from: e */
    public static final ExploreBabyquipSelected m76219e(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new ExploreBabyquipSelected(new ao0.Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }

    @NotNull
    /* renamed from: f */
    public static final RedirectNoticePresented m76220f(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new RedirectNoticePresented(new xo0.Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }

    @NotNull
    /* renamed from: g */
    public static final RedirectNoticeSelected m76221g(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new RedirectNoticeSelected(new yo0.Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }
}
