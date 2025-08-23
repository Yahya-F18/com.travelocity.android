package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import nu.InsurtechExperienceDialogTrigger;
import org.jetbrains.annotations.NotNull;
import p655uw.OneKeyStandardMessagingCard;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import tz2.InterfaceC74590v;

/* compiled from: OneKeyLoyaltyBannerHelper.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0012\u001a\u00020\u0011*\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Luw/z0$q;", "Lke/l;", "d", "(Luw/z0$q;)Lke/l;", "Luw/z0$p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luw/z0$p;)Lke/l;", "Lnu/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnu/b0;)Lke/l;", "Luw/z0$j;", "b", "(Luw/z0$j;)Lke/l;", "Ltz2/v;", "tracking", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "", "e", "(Lke/l;Ltz2/v;Ls72/s;)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tp1.v0 */
/* loaded from: classes18.dex */
public final class C73890v0 {
    /* renamed from: a */
    public static final ClientSideAnalytics m233043a(@NotNull InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger) {
        Intrinsics.checkNotNullParameter(insurtechExperienceDialogTrigger, "<this>");
        InsurtechExperienceDialogTrigger.Analytics analytics = insurtechExperienceDialogTrigger.getAnalytics();
        if (analytics != null) {
            return analytics.getClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m233044b(@NotNull OneKeyStandardMessagingCard.Link link) {
        Intrinsics.checkNotNullParameter(link, "<this>");
        return link.getAction().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: c */
    public static final ClientSideAnalytics m233045c(@NotNull OneKeyStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton) {
        OneKeyStandardMessagingCard.OnUILinkAction onUILinkAction;
        OneKeyStandardMessagingCard.Analytics1 analytics;
        Intrinsics.checkNotNullParameter(onUIPrimaryButton, "<this>");
        OneKeyStandardMessagingCard.Action1 action = onUIPrimaryButton.getAction();
        if (action == null || (onUILinkAction = action.getOnUILinkAction()) == null || (analytics = onUILinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: d */
    public static final ClientSideAnalytics m233046d(@NotNull OneKeyStandardMessagingCard.OnUITertiaryButton onUITertiaryButton) {
        OneKeyStandardMessagingCard.OnUILinkAction1 onUILinkAction;
        OneKeyStandardMessagingCard.Analytics2 analytics;
        Intrinsics.checkNotNullParameter(onUITertiaryButton, "<this>");
        OneKeyStandardMessagingCard.Action2 action = onUITertiaryButton.getAction();
        if (action == null || (onUILinkAction = action.getOnUILinkAction()) == null || (analytics = onUILinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: e */
    public static final void m233047e(ClientSideAnalytics clientSideAnalytics, @NotNull InterfaceC74590v tracking, UISPrimePageIdentity uISPrimePageIdentity) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (clientSideAnalytics != null) {
            String referrerId = clientSideAnalytics.getReferrerId();
            String linkName = clientSideAnalytics.getLinkName();
            vr0 eventType = clientSideAnalytics.getEventType();
            tracking.trackEvent(referrerId, linkName, eventType != null ? eventType.getRawValue() : null, C68042r.m213547j(uISPrimePageIdentity, null, 1, null));
        }
    }
}
