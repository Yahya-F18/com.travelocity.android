package uv1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Image;
import ke.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.ClaimIncentivesQuery;
import re.ClaimIncentiveFragment;
import re.ClaimIncentivesLink;

/* compiled from: ClaimIncentivesDataProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0006\u001a\u0013\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0006\u001a\u0011\u0010\u0010\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0006\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0006\u001a\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/g$c;", "Lre/of;", PhoneLaunchActivity.TAG, "(Lwb/g$c;)Lre/of;", "", "l", "(Lwb/g$c;)Ljava/lang/String;", "k", "Lke/c2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwb/g$c;)Lke/c2;", "b", "Lre/uf;", "g", "(Lwb/g$c;)Lre/uf;", "h", "i", "j", "Lke/n;", "e", "(Lwb/g$c;)Lke/n;", "Lke/l;", "d", "(Lwb/g$c;)Lke/l;", "Lre/uf$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwb/g$c;)Lre/uf$b;", "customer_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uv1.a */
/* loaded from: classes18.dex */
public final class C76536a {
    /* renamed from: a */
    public static final Image m239828a(@NotNull ClaimIncentivesQuery.Data data) {
        ClaimIncentiveFragment.Image image;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ClaimIncentiveFragment claimIncentiveFragmentM239833f = m239833f(data);
        if (claimIncentiveFragmentM239833f == null || (image = claimIncentiveFragmentM239833f.getImage()) == null) {
            return null;
        }
        return image.getImage();
    }

    @NotNull
    /* renamed from: b */
    public static final String m239829b(@NotNull ClaimIncentivesQuery.Data data) {
        ClaimIncentiveFragment.Button button;
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ClaimIncentiveFragment claimIncentiveFragmentM239833f = m239833f(data);
        String primary = (claimIncentiveFragmentM239833f == null || (button = claimIncentiveFragmentM239833f.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
        return primary == null ? "" : primary;
    }

    /* renamed from: c */
    public static final ClaimIncentivesLink.Analytics m239830c(@NotNull ClaimIncentivesQuery.Data data) {
        ClaimIncentiveFragment.Link link;
        ClaimIncentivesLink claimIncentivesLink;
        ClaimIncentivesLink.Action action;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ClaimIncentiveFragment claimIncentiveFragmentM239833f = m239833f(data);
        if (claimIncentiveFragmentM239833f == null || (link = claimIncentiveFragmentM239833f.getLink()) == null || (claimIncentivesLink = link.getClaimIncentivesLink()) == null || (action = claimIncentivesLink.getAction()) == null) {
            return null;
        }
        return action.getAnalytics();
    }

    /* renamed from: d */
    public static final ClientSideAnalytics m239831d(@NotNull ClaimIncentivesQuery.Data data) {
        ClaimIncentiveFragment.Button button;
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ClaimIncentiveFragment claimIncentiveFragmentM239833f = m239833f(data);
        if (claimIncentiveFragmentM239833f == null || (button = claimIncentiveFragmentM239833f.getButton()) == null || (egdsButton = button.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: e */
    public static final ClientSideImpressionEventAnalytics m239832e(@NotNull ClaimIncentivesQuery.Data data) {
        ClaimIncentiveFragment.ImpressionAnalytics impressionAnalytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ClaimIncentiveFragment claimIncentiveFragmentM239833f = m239833f(data);
        if (claimIncentiveFragmentM239833f == null || (impressionAnalytics = claimIncentiveFragmentM239833f.getImpressionAnalytics()) == null) {
            return null;
        }
        return impressionAnalytics.getClientSideImpressionEventAnalytics();
    }

    /* renamed from: f */
    public static final ClaimIncentiveFragment m239833f(ClaimIncentivesQuery.Data data) {
        ClaimIncentivesQuery.Notification notification;
        ClaimIncentivesQuery.ClaimIncentive claimIncentive;
        if (data == null || (notification = data.getNotification()) == null || (claimIncentive = notification.getClaimIncentive()) == null) {
            return null;
        }
        return claimIncentive.getClaimIncentiveFragment();
    }

    /* renamed from: g */
    public static final ClaimIncentivesLink m239834g(@NotNull ClaimIncentivesQuery.Data data) {
        ClaimIncentiveFragment.Link link;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ClaimIncentiveFragment claimIncentiveFragmentM239833f = m239833f(data);
        if (claimIncentiveFragmentM239833f == null || (link = claimIncentiveFragmentM239833f.getLink()) == null) {
            return null;
        }
        return link.getClaimIncentivesLink();
    }

    @NotNull
    /* renamed from: h */
    public static final String m239835h(@NotNull ClaimIncentivesQuery.Data data) {
        ClaimIncentiveFragment.Link link;
        ClaimIncentivesLink claimIncentivesLink;
        ClaimIncentivesLink.Action action;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ClaimIncentiveFragment claimIncentiveFragmentM239833f = m239833f(data);
        String accessibility = (claimIncentiveFragmentM239833f == null || (link = claimIncentiveFragmentM239833f.getLink()) == null || (claimIncentivesLink = link.getClaimIncentivesLink()) == null || (action = claimIncentivesLink.getAction()) == null) ? null : action.getAccessibility();
        return accessibility == null ? "" : accessibility;
    }

    @NotNull
    /* renamed from: i */
    public static final String m239836i(@NotNull ClaimIncentivesQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        ClaimIncentivesLink claimIncentivesLinkM239834g = m239834g(data);
        String text = claimIncentivesLinkM239834g != null ? claimIncentivesLinkM239834g.getText() : null;
        return text == null ? "" : text;
    }

    /* renamed from: j */
    public static final String m239837j(@NotNull ClaimIncentivesQuery.Data data) {
        ClaimIncentivesLink.Action action;
        ClaimIncentivesLink.Resource resource;
        Uri uri;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ClaimIncentivesLink claimIncentivesLinkM239834g = m239834g(data);
        if (claimIncentivesLinkM239834g == null || (action = claimIncentivesLinkM239834g.getAction()) == null || (resource = action.getResource()) == null || (uri = resource.getUri()) == null) {
            return null;
        }
        return uri.getValue();
    }

    /* renamed from: k */
    public static final String m239838k(@NotNull ClaimIncentivesQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        ClaimIncentiveFragment claimIncentiveFragmentM239833f = m239833f(data);
        if (claimIncentiveFragmentM239833f != null) {
            return claimIncentiveFragmentM239833f.getSubtext();
        }
        return null;
    }

    /* renamed from: l */
    public static final String m239839l(ClaimIncentivesQuery.Data data) {
        ClaimIncentiveFragment claimIncentiveFragmentM239833f = m239833f(data);
        if (claimIncentiveFragmentM239833f != null) {
            return claimIncentiveFragmentM239833f.getTitle();
        }
        return null;
    }
}
