package r03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.ClientSideAnalytics;
import o03.ClientSideImpressionAnalytics;
import o03.ErrorStandardMessageCard;
import o03.IdentityOneTapSelection;
import o03.IdentitySocialSubmitAction;
import o03.IdentitySubmitAction;
import o03.Link;
import o03.LinkAction;
import org.jetbrains.annotations.NotNull;
import v03.EventData;

/* compiled from: Analytics.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\u0001*\u00020\n¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\u0001*\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0001*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0014\u001a\u00020\u0001*\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0017\u001a\u00020\u0001*\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u001b\u001a\u00020\u001a*\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001d\u001a\u00020\u0001*\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\u0001*\u00020\u001f¢\u0006\u0004\b \u0010!\u001a\u0011\u0010#\u001a\u00020\u0001*\u00020\"¢\u0006\u0004\b#\u0010$\u001a\u0011\u0010&\u001a\u00020\u0001*\u00020%¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lo03/q;", "Lv03/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/q;)Lv03/l;", "Lo03/d5$a;", "g", "(Lo03/d5$a;)Lv03/l;", "Lo03/s5$a;", "k", "(Lo03/s5$a;)Lv03/l;", "Lo03/m3$b;", "e", "(Lo03/m3$b;)Lv03/l;", "Lo03/m3$a;", "d", "(Lo03/m3$a;)Lv03/l;", "Lo03/d5;", "j", "(Lo03/d5;)Lv03/l;", "Lo03/s;", "b", "(Lo03/s;)Lv03/l;", "Lo03/m3$c;", PhoneLaunchActivity.TAG, "(Lo03/m3$c;)Lv03/l;", "Lo03/e7;", "Lo03/f7;", "m", "(Lo03/e7;)Lo03/f7;", "l", "(Lo03/f7;)Lv03/l;", "Lo03/t0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/t0$a;)Lv03/l;", "Lo03/d5$c;", "h", "(Lo03/d5$c;)Lv03/l;", "Lo03/d5$e;", "i", "(Lo03/d5$e;)Lv03/l;", "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: r03.a */
/* loaded from: classes3.dex */
public final class C63528a {
    @NotNull
    /* renamed from: a */
    public static final EventData m197810a(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return new EventData(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), null, 4, null);
    }

    @NotNull
    /* renamed from: b */
    public static final EventData m197811b(@NotNull ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideImpressionAnalytics, "<this>");
        return new EventData(clientSideImpressionAnalytics.getReferrerId(), clientSideImpressionAnalytics.getLinkName(), null, 4, null);
    }

    @NotNull
    /* renamed from: c */
    public static final EventData m197812c(@NotNull ErrorStandardMessageCard.Dismiss dismiss) {
        Intrinsics.checkNotNullParameter(dismiss, "<this>");
        return m197810a(dismiss.getDismissAction().getAnalytics().getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: d */
    public static final EventData m197813d(@NotNull IdentityOneTapSelection.CancelAnalytics cancelAnalytics) {
        Intrinsics.checkNotNullParameter(cancelAnalytics, "<this>");
        return m197810a(cancelAnalytics.getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: e */
    public static final EventData m197814e(@NotNull IdentityOneTapSelection.ClientFailureAnalytics clientFailureAnalytics) {
        Intrinsics.checkNotNullParameter(clientFailureAnalytics, "<this>");
        return m197810a(clientFailureAnalytics.getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: f */
    public static final EventData m197815f(@NotNull IdentityOneTapSelection.ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "<this>");
        ClientSideImpressionAnalytics clientSideImpressionAnalytics = clientSideImpressionEventAnalytics.getClientSideImpressionAnalytics();
        return new EventData(clientSideImpressionAnalytics.getReferrerId(), clientSideImpressionAnalytics.getLinkName(), null, 4, null);
    }

    @NotNull
    /* renamed from: g */
    public static final EventData m197816g(@NotNull IdentitySocialSubmitAction.Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        return m197810a(analytics.getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: h */
    public static final EventData m197817h(@NotNull IdentitySocialSubmitAction.CancelAnalytics cancelAnalytics) {
        Intrinsics.checkNotNullParameter(cancelAnalytics, "<this>");
        return m197810a(cancelAnalytics.getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: i */
    public static final EventData m197818i(@NotNull IdentitySocialSubmitAction.ClientFailureAnalytics clientFailureAnalytics) {
        Intrinsics.checkNotNullParameter(clientFailureAnalytics, "<this>");
        return m197810a(clientFailureAnalytics.getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: j */
    public static final EventData m197819j(@NotNull IdentitySocialSubmitAction identitySocialSubmitAction) {
        Intrinsics.checkNotNullParameter(identitySocialSubmitAction, "<this>");
        ClientSideAnalytics clientSideAnalytics = identitySocialSubmitAction.getAnalytics().getClientSideAnalytics();
        return new EventData(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), null, 4, null);
    }

    @NotNull
    /* renamed from: k */
    public static final EventData m197820k(@NotNull IdentitySubmitAction.Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        return m197810a(analytics.getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: l */
    public static final EventData m197821l(@NotNull LinkAction linkAction) {
        Intrinsics.checkNotNullParameter(linkAction, "<this>");
        return m197810a(linkAction.getAnalytics().getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: m */
    public static final LinkAction m197822m(@NotNull Link link) {
        Intrinsics.checkNotNullParameter(link, "<this>");
        return link.getAction().getLinkAction();
    }
}
