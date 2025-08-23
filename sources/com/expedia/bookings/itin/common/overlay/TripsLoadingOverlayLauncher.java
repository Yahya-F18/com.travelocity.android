package com.expedia.bookings.itin.common.overlay;

import kotlin.Metadata;

/* compiled from: TripsLoadingOverlayLauncher.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/overlay/TripsLoadingOverlayLauncher;", "", "showOverlay", "", "loadingText", "", "hideOverlay", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripsLoadingOverlayLauncher {

    /* compiled from: TripsLoadingOverlayLauncher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void showOverlay$default(TripsLoadingOverlayLauncher tripsLoadingOverlayLauncher, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showOverlay");
            }
            if ((i14 & 1) != 0) {
                str = null;
            }
            tripsLoadingOverlayLauncher.showOverlay(str);
        }
    }

    void hideOverlay();

    void showOverlay(String loadingText);
}
