package jj2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrackingUtils.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0001*\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\u0001*\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0001*\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0018\u001a\u0004\u0018\u00010\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001c\u001a\u0004\u0018\u00010\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Lod0/a$k;", "Lke/l;", "d", "(Lod0/a$k;)Lke/l;", "Lod0/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lod0/a$b;)Lke/l;", "Lod0/a$x;", "e", "(Lod0/a$x;)Lke/l;", "Lod0/a$i0;", PhoneLaunchActivity.TAG, "(Lod0/a$i0;)Lke/l;", "Lod0/a$s0;", "g", "(Lod0/a$s0;)Lke/l;", "Lod0/a$w0;", "h", "(Lod0/a$w0;)Lke/l;", "", "Lod0/a$j;", "clickAnalytics", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "b", "(Ljava/util/List;Ljava/lang/String;)Lke/l;", "Lod0/a$w;", "impressionAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj2.b */
/* loaded from: classes2.dex */
public final class C37003b {
    /* renamed from: a */
    public static final ClientSideAnalytics m110541a(@NotNull List<VideoExperienceCarousalQuery.ImpressionAnalytic> impressionAnalytics, @NotNull String linkName) {
        Object next;
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Iterator<T> it = impressionAnalytics.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((VideoExperienceCarousalQuery.ImpressionAnalytic) next).getLinkName(), linkName)) {
                break;
            }
        }
        VideoExperienceCarousalQuery.ImpressionAnalytic impressionAnalytic = (VideoExperienceCarousalQuery.ImpressionAnalytic) next;
        if (impressionAnalytic == null) {
            return null;
        }
        String linkName2 = impressionAnalytic.getLinkName();
        if (linkName2 == null) {
            linkName2 = "";
        }
        return new ClientSideAnalytics(linkName2, impressionAnalytic.getReferrerId(), vr0.INSTANCE.m161354b(impressionAnalytic.getEvent()));
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m110542b(@NotNull List<VideoExperienceCarousalQuery.ClickAnalytic> clickAnalytics, @NotNull String linkName) {
        Object next;
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Iterator<T> it = clickAnalytics.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((VideoExperienceCarousalQuery.ClickAnalytic) next).getLinkName(), linkName)) {
                break;
            }
        }
        VideoExperienceCarousalQuery.ClickAnalytic clickAnalytic = (VideoExperienceCarousalQuery.ClickAnalytic) next;
        if (clickAnalytic != null) {
            return new ClientSideAnalytics(clickAnalytic.getLinkName(), clickAnalytic.getReferrerId(), clickAnalytic.getEventType());
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final ClientSideAnalytics m110543c(@NotNull VideoExperienceCarousalQuery.Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        return new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), analytics.getEventType());
    }

    @NotNull
    /* renamed from: d */
    public static final ClientSideAnalytics m110544d(@NotNull VideoExperienceCarousalQuery.ClickAnalytics clickAnalytics) {
        Intrinsics.checkNotNullParameter(clickAnalytics, "<this>");
        return new ClientSideAnalytics(clickAnalytics.getLinkName(), clickAnalytics.getReferrerId(), clickAnalytics.getEventType());
    }

    @NotNull
    /* renamed from: e */
    public static final ClientSideAnalytics m110545e(@NotNull VideoExperienceCarousalQuery.ImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(impressionAnalytics, "<this>");
        String linkName = impressionAnalytics.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        return new ClientSideAnalytics(linkName, impressionAnalytics.getReferrerId(), vr0.INSTANCE.m161354b(impressionAnalytics.getEvent()));
    }

    @NotNull
    /* renamed from: f */
    public static final ClientSideAnalytics m110546f(@NotNull VideoExperienceCarousalQuery.LeftSwipeAnalytics leftSwipeAnalytics) {
        Intrinsics.checkNotNullParameter(leftSwipeAnalytics, "<this>");
        return new ClientSideAnalytics(leftSwipeAnalytics.getLinkName(), leftSwipeAnalytics.getReferrerId(), leftSwipeAnalytics.getEventType());
    }

    @NotNull
    /* renamed from: g */
    public static final ClientSideAnalytics m110547g(@NotNull VideoExperienceCarousalQuery.RightSwipeAnalytics rightSwipeAnalytics) {
        Intrinsics.checkNotNullParameter(rightSwipeAnalytics, "<this>");
        return new ClientSideAnalytics(rightSwipeAnalytics.getLinkName(), rightSwipeAnalytics.getReferrerId(), rightSwipeAnalytics.getEventType());
    }

    @NotNull
    /* renamed from: h */
    public static final ClientSideAnalytics m110548h(@NotNull VideoExperienceCarousalQuery.WatchAllAnalytics watchAllAnalytics) {
        Intrinsics.checkNotNullParameter(watchAllAnalytics, "<this>");
        return new ClientSideAnalytics(watchAllAnalytics.getLinkName(), watchAllAnalytics.getReferrerId(), watchAllAnalytics.getEventType());
    }
}
