package gt2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardLink;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p40.TripsAttachSavingsBannerQuery;
import r40.UIMessagingActionCard;
import za2.C86982b;

/* compiled from: TripSavingsBannerData.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\t\u001a\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u0000H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lp40/a$c;", "", "d", "(Lp40/a$c;)Ljava/lang/String;", "g", "e", PhoneLaunchActivity.TAG, "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp40/a$c;)Lke/l;", "b", "Lrr1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lp40/a$c;Landroidx/compose/runtime/a;I)Lrr1/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gt2.i */
/* loaded from: classes2.dex */
public final class C30654i {
    /* renamed from: a */
    public static final ClientSideAnalytics m91502a(@NotNull TripsAttachSavingsBannerQuery.Data data) {
        TripsAttachSavingsBannerQuery.OnTripsUIAttachSavingsBanner onTripsUIAttachSavingsBanner;
        TripsAttachSavingsBannerQuery.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsBannerQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsBanner = tripsAttachSavings.getOnTripsUIAttachSavingsBanner()) == null || (impressionAnalytics = onTripsUIAttachSavingsBanner.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return C86982b.m272981b(clientSideImpressionEventAnalytics, vr0.f205001h);
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m91503b(@NotNull TripsAttachSavingsBannerQuery.Data data) {
        TripsAttachSavingsBannerQuery.OnTripsUIAttachSavingsBanner onTripsUIAttachSavingsBanner;
        TripsAttachSavingsBannerQuery.Content content;
        UIMessagingActionCard uIMessagingActionCard;
        List<UIMessagingActionCard.Link> listM198119b;
        UIMessagingActionCard.Link link;
        EgdsStandardLink egdsStandardLink;
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsBannerQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsBanner = tripsAttachSavings.getOnTripsUIAttachSavingsBanner()) == null || (content = onTripsUIAttachSavingsBanner.getContent()) == null || (uIMessagingActionCard = content.getUIMessagingActionCard()) == null || (listM198119b = uIMessagingActionCard.m198119b()) == null || (link = (UIMessagingActionCard.Link) CollectionsKt.firstOrNull(listM198119b)) == null || (egdsStandardLink = link.getEgdsStandardLink()) == null || (linkAction = egdsStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00de  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final rr1.AbstractC65899b m91504c(@org.jetbrains.annotations.NotNull p40.TripsAttachSavingsBannerQuery.Data r12, androidx.compose.runtime.InterfaceC3048a r13, int r14) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gt2.C30654i.m91504c(p40.a$c, androidx.compose.runtime.a, int):rr1.b");
    }

    /* renamed from: d */
    public static final String m91505d(@NotNull TripsAttachSavingsBannerQuery.Data data) {
        TripsAttachSavingsBannerQuery.OnTripsUIAttachSavingsBanner onTripsUIAttachSavingsBanner;
        TripsAttachSavingsBannerQuery.Content content;
        UIMessagingActionCard uIMessagingActionCard;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsBannerQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsBanner = tripsAttachSavings.getOnTripsUIAttachSavingsBanner()) == null || (content = onTripsUIAttachSavingsBanner.getContent()) == null || (uIMessagingActionCard = content.getUIMessagingActionCard()) == null) {
            return null;
        }
        return uIMessagingActionCard.getPrimary();
    }

    /* renamed from: e */
    public static final String m91506e(@NotNull TripsAttachSavingsBannerQuery.Data data) {
        TripsAttachSavingsBannerQuery.OnTripsUIAttachSavingsBanner onTripsUIAttachSavingsBanner;
        TripsAttachSavingsBannerQuery.Content content;
        UIMessagingActionCard uIMessagingActionCard;
        List<UIMessagingActionCard.Link> listM198119b;
        UIMessagingActionCard.Link link;
        EgdsStandardLink egdsStandardLink;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsBannerQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsBanner = tripsAttachSavings.getOnTripsUIAttachSavingsBanner()) == null || (content = onTripsUIAttachSavingsBanner.getContent()) == null || (uIMessagingActionCard = content.getUIMessagingActionCard()) == null || (listM198119b = uIMessagingActionCard.m198119b()) == null || (link = (UIMessagingActionCard.Link) CollectionsKt.firstOrNull(listM198119b)) == null || (egdsStandardLink = link.getEgdsStandardLink()) == null) {
            return null;
        }
        return egdsStandardLink.getText();
    }

    /* renamed from: f */
    public static final String m91507f(@NotNull TripsAttachSavingsBannerQuery.Data data) {
        TripsAttachSavingsBannerQuery.OnTripsUIAttachSavingsBanner onTripsUIAttachSavingsBanner;
        TripsAttachSavingsBannerQuery.Content content;
        UIMessagingActionCard uIMessagingActionCard;
        List<UIMessagingActionCard.Link> listM198119b;
        UIMessagingActionCard.Link link;
        EgdsStandardLink egdsStandardLink;
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsBannerQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsBanner = tripsAttachSavings.getOnTripsUIAttachSavingsBanner()) == null || (content = onTripsUIAttachSavingsBanner.getContent()) == null || (uIMessagingActionCard = content.getUIMessagingActionCard()) == null || (listM198119b = uIMessagingActionCard.m198119b()) == null || (link = (UIMessagingActionCard.Link) CollectionsKt.firstOrNull(listM198119b)) == null || (egdsStandardLink = link.getEgdsStandardLink()) == null || (linkAction = egdsStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) {
            return null;
        }
        return uri.getValue();
    }

    /* renamed from: g */
    public static final String m91508g(@NotNull TripsAttachSavingsBannerQuery.Data data) {
        TripsAttachSavingsBannerQuery.OnTripsUIAttachSavingsBanner onTripsUIAttachSavingsBanner;
        TripsAttachSavingsBannerQuery.Content content;
        UIMessagingActionCard uIMessagingActionCard;
        List<String> listM198121d;
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsAttachSavingsBannerQuery.TripsAttachSavings tripsAttachSavings = data.getTripsAttachSavings();
        if (tripsAttachSavings == null || (onTripsUIAttachSavingsBanner = tripsAttachSavings.getOnTripsUIAttachSavingsBanner()) == null || (content = onTripsUIAttachSavingsBanner.getContent()) == null || (uIMessagingActionCard = content.getUIMessagingActionCard()) == null || (listM198121d = uIMessagingActionCard.m198121d()) == null) {
            return null;
        }
        return CollectionsKt.m123302E0(listM198121d, null, null, null, 0, null, null, 63, null);
    }
}
