package com.expedia.bookings.p082lx.deeplinkrouter;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.deeplink.ActivityDeepLink;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.tracking.LXSearchTrackingSource;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ActivityDestinationInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LXDeepLinkRouterImpl.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/lx/deeplinkrouter/LXDeepLinkRouterImpl;", "Lcom/expedia/bookings/lx/deeplinkrouter/LXDeepLinkRouter;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "lxUtils", "Lcom/expedia/lx/common/LXUtils;", "lxSearchTracking", "Lcom/expedia/lx/tracking/LXSearchTrackingSource;", "lxNavigator", "Lcom/expedia/lx/common/LXNavigator;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/lx/common/LXUtils;Lcom/expedia/lx/tracking/LXSearchTrackingSource;Lcom/expedia/lx/common/LXNavigator;)V", "routeToScreen", "", "context", "Landroid/content/Context;", "activityDeepLink", "Lcom/expedia/bookings/deeplink/ActivityDeepLink;", "lxToolbarCloseBtn", "", "trackDeeplink", "getActivitySearchParamsInfo", "Lcom/expedia/lx/common/SearchParamsInfo;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LXDeepLinkRouterImpl implements LXDeepLinkRouter {
    public static final int $stable = 8;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final LXNavigator lxNavigator;

    @NotNull
    private final LXSearchTrackingSource lxSearchTracking;

    @NotNull
    private final LXUtils lxUtils;

    public LXDeepLinkRouterImpl(@NotNull IFetchResources fetchResources, @NotNull LXUtils lxUtils, @NotNull LXSearchTrackingSource lxSearchTracking, @NotNull LXNavigator lxNavigator) {
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(lxUtils, "lxUtils");
        Intrinsics.checkNotNullParameter(lxSearchTracking, "lxSearchTracking");
        Intrinsics.checkNotNullParameter(lxNavigator, "lxNavigator");
        this.fetchResources = fetchResources;
        this.lxUtils = lxUtils;
        this.lxSearchTracking = lxSearchTracking;
        this.lxNavigator = lxNavigator;
    }

    private final SearchParamsInfo getActivitySearchParamsInfo(ActivityDeepLink activityDeepLink) {
        return LXUtils.createExternalSearchParamsInfo$default(this.lxUtils, this.fetchResources, activityDeepLink.getStartDate(), activityDeepLink.getEndDate(), activityDeepLink.getDestinationInput(), false, LXUtils.delimitedFiltersToSelections$default(this.lxUtils, activityDeepLink.getFilters(), null, 2, null), 16, null);
    }

    @Override // com.expedia.bookings.p082lx.deeplinkrouter.LXDeepLinkRouter
    public void routeToScreen(@NotNull Context context, @NotNull ActivityDeepLink activityDeepLink, boolean lxToolbarCloseBtn) {
        AbstractC46506w0<String> abstractC46506w0M149176e;
        AbstractC46506w0<String> abstractC46506w0M149175d;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityDeepLink, "activityDeepLink");
        String activityID = activityDeepLink.getActivityID();
        if (activityDeepLink.getShouldDeeplinkSearchForm()) {
            this.lxNavigator.goToActivities(context, getActivitySearchParamsInfo(activityDeepLink), true, lxToolbarCloseBtn, 1);
            return;
        }
        if (activityID == null || StringsKt.m130339n0(activityID)) {
            this.lxNavigator.goToActivities(context, getActivitySearchParamsInfo(activityDeepLink), false, lxToolbarCloseBtn, 1);
            return;
        }
        Pair<LocalDate, LocalDate> pairAdjustDates = this.lxUtils.adjustDates(activityDeepLink.getStartDate(), activityDeepLink.getEndDate(), this.fetchResources);
        LocalDate localDateM122967a = pairAdjustDates.m122967a();
        LocalDate localDateM122968b = pairAdjustDates.m122968b();
        ActivityDestinationInput destinationInput = activityDeepLink.getDestinationInput();
        String strM146515a = null;
        String strM146515a2 = (destinationInput == null || (abstractC46506w0M149175d = destinationInput.m149175d()) == null) ? null : abstractC46506w0M149175d.m146515a();
        ActivityDestinationInput destinationInput2 = activityDeepLink.getDestinationInput();
        if (destinationInput2 != null && (abstractC46506w0M149176e = destinationInput2.m149176e()) != null) {
            strM146515a = abstractC46506w0M149176e.m146515a();
        }
        this.lxNavigator.goToLXInfosite(context, new LXInfositeParcelableParams(activityID, false, strM146515a2, strM146515a, null, null, localDateM122967a, localDateM122968b, 50, null), lxToolbarCloseBtn);
    }

    @Override // com.expedia.bookings.p082lx.deeplinkrouter.LXDeepLinkRouter
    public void trackDeeplink(@NotNull ActivityDeepLink activityDeepLink) {
        Intrinsics.checkNotNullParameter(activityDeepLink, "activityDeepLink");
        String rfrr = activityDeepLink.getRfrr();
        String mcicid = activityDeepLink.getMcicid();
        if (rfrr == null || mcicid == null) {
            return;
        }
        this.lxSearchTracking.trackDeepLinkReferral(rfrr, mcicid);
    }
}
