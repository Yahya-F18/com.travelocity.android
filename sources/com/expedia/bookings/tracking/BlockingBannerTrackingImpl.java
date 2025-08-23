package com.expedia.bookings.tracking;

import com.expedia.bookings.androidcommon.tracking.BlockingBannerTracking;
import com.p063eg.clickstream.Tracker;
import com.p063eg.clickstream.schema_v5.rebranding_banner_app_download_selected_v1_0_0.Event;
import com.p063eg.clickstream.schema_v5.rebranding_banner_app_download_selected_v1_0_0.Experience;
import com.p063eg.clickstream.schema_v5.rebranding_banner_app_download_selected_v1_0_0.Identifiers;
import com.p063eg.clickstream.schema_v5.rebranding_banner_app_download_selected_v1_0_0.RebrandingBannerAppDownloadSelected;
import com.p063eg.clickstream.schema_v5.rebranding_banner_help_selected_v1_0_0.RebrandingBannerHelpSelected;
import com.p063eg.clickstream.schema_v5.rebranding_banner_presented_v1_0_0.RebrandingBannerPresented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BlockingBannerTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/tracking/BlockingBannerTrackingImpl;", "Lcom/expedia/bookings/androidcommon/tracking/BlockingBannerTracking;", "clickstreamTracker", "Lcom/eg/clickstream/Tracker;", "<init>", "(Lcom/eg/clickstream/Tracker;)V", "trackBannerPresented", "", "trackBannerAppDownloadSelected", "trackBannerHelpSelected", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BlockingBannerTrackingImpl implements BlockingBannerTracking {
    public static final int $stable = 8;

    @NotNull
    private Tracker clickstreamTracker;

    public BlockingBannerTrackingImpl(@NotNull Tracker clickstreamTracker) {
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        this.clickstreamTracker = clickstreamTracker;
    }

    @Override // com.expedia.bookings.androidcommon.tracking.BlockingBannerTracking
    public void trackBannerAppDownloadSelected() {
        this.clickstreamTracker.track(new RebrandingBannerAppDownloadSelected(new Event(null, null, null, null, null, null, 63, null), new Identifiers(null), new Experience("Home", null, 2, null)), "");
    }

    @Override // com.expedia.bookings.androidcommon.tracking.BlockingBannerTracking
    public void trackBannerHelpSelected() {
        this.clickstreamTracker.track(new RebrandingBannerHelpSelected(new com.p063eg.clickstream.schema_v5.rebranding_banner_help_selected_v1_0_0.Event(null, null, null, null, null, null, 63, null), new com.p063eg.clickstream.schema_v5.rebranding_banner_help_selected_v1_0_0.Identifiers(null), new com.p063eg.clickstream.schema_v5.rebranding_banner_help_selected_v1_0_0.Experience("Home", null, 2, null)), "");
    }

    @Override // com.expedia.bookings.androidcommon.tracking.BlockingBannerTracking
    public void trackBannerPresented() {
        this.clickstreamTracker.track(new RebrandingBannerPresented(new com.p063eg.clickstream.schema_v5.rebranding_banner_presented_v1_0_0.Event(null, null, null, null, null, null, 63, null), new com.p063eg.clickstream.schema_v5.rebranding_banner_presented_v1_0_0.Identifiers(null), new com.p063eg.clickstream.schema_v5.rebranding_banner_presented_v1_0_0.Experience("Home", null, 2, null)), "");
    }
}
