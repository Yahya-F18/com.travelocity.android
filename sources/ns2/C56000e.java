package ns2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jf3.AbstractC36591b;
import jf3.EnumC36592c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rs2.AbstractC65936k;
import rs2.C65933h;
import rs2.InterfaceC65938m;
import tz2.InterfaceC74591w;

/* compiled from: TravelAdsVideoEventsTracker.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lns2/e;", "Lrs2/m;", "Ltz2/w;", "trackingProvider", "", "pageName", "propertyId", "", "searchResultsIndex", "Lkotlin/Function0;", "getCompletedLoops", "<init>", "(Ltz2/w;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", "Ljf3/b$a;", "clickAction", "", "d", "(Ljf3/b$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Lrs2/k;", "playbackUpdateMessage", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrs2/k;)V", "", "playedMs", "b", "(J)V", "Ltz2/w;", "Ljava/lang/String;", "I", "e", "Lkotlin/jvm/functions/Function0;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ns2.e */
/* loaded from: classes2.dex */
public final class C56000e implements InterfaceC65938m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74591w trackingProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String pageName;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String propertyId;

    /* renamed from: d, reason: from kotlin metadata */
    public final int searchResultsIndex;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> getCompletedLoops;

    public C56000e(@NotNull InterfaceC74591w trackingProvider, @NotNull String pageName, @NotNull String propertyId, int i14, @NotNull Function0<Integer> getCompletedLoops) {
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(getCompletedLoops, "getCompletedLoops");
        this.trackingProvider = trackingProvider;
        this.pageName = pageName;
        this.propertyId = propertyId;
        this.searchResultsIndex = i14;
        this.getCompletedLoops = getCompletedLoops;
    }

    @Override // rs2.InterfaceC65938m
    /* renamed from: a */
    public void mo25007a(@NotNull AbstractC65936k playbackUpdateMessage) {
        double percentage;
        Intrinsics.checkNotNullParameter(playbackUpdateMessage, "playbackUpdateMessage");
        int iIntValue = this.getCompletedLoops.invoke().intValue();
        boolean z14 = playbackUpdateMessage instanceof AbstractC65936k.OnVideoComplete;
        if (z14) {
            if (iIntValue > 10) {
                return;
            }
        } else if (iIntValue != 0) {
            return;
        }
        if (playbackUpdateMessage instanceof AbstractC65936k.a) {
            percentage = ((AbstractC65936k.a) playbackUpdateMessage).getPercentage();
        } else if (z14) {
            percentage = 100.0d;
        } else {
            if (!(playbackUpdateMessage instanceof AbstractC65936k.b)) {
                throw new NoWhenBranchMatchedException();
            }
            percentage = 2.0d;
        }
        C65933h.m206956f(this.trackingProvider, this.pageName, this.propertyId, this.searchResultsIndex, percentage);
    }

    @Override // rs2.InterfaceC65938m
    /* renamed from: b */
    public void mo25008b(long playedMs) {
        C65933h.m206952b(this.trackingProvider, this.pageName, this.propertyId, this.searchResultsIndex, playedMs / 1000);
    }

    /* renamed from: c */
    public void m174787c() {
        C65933h.m206957g(this.trackingProvider, this.pageName, this.propertyId, this.searchResultsIndex);
    }

    /* renamed from: d */
    public void m174788d(@NotNull AbstractC36591b.OnClick clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        if (clickAction.getActionOrigin() == EnumC36592c.f140384e) {
            return;
        }
        C65933h.m206951a(clickAction.getElementType(), this.trackingProvider, this.pageName, this.propertyId, this.searchResultsIndex);
    }
}
