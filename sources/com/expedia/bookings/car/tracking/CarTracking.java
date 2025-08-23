package com.expedia.bookings.car.tracking;

import com.expedia.analytics.tracking.OmnitureTracking;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/car/tracking/CarTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "CAR_WEBVIEW_CLOSE", "", "CAR_WEBVIEW_BACK", "CAR_DROP_OFF_PICK_UP_SAME", "CAR_SEARCH_BUTTON_CLICK", "CAR_DRIVER_AGE", "trackAppCarWebViewClose", "", "trackAppCarWebViewBack", "trackAppCarDropOffAndPickUpLocationSame", "trackAppCarSearchButtonClick", "trackAppCarDriverAgeSelect", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarTracking extends OmnitureTracking {
    public static final int $stable = 0;

    @NotNull
    private final String CAR_WEBVIEW_CLOSE = "App.Cars.WebView.Close";

    @NotNull
    private final String CAR_WEBVIEW_BACK = "App.Cars.WebView.Back";

    @NotNull
    private final String CAR_DROP_OFF_PICK_UP_SAME = "App.Cars.DropoffDifferrent.Select";

    @NotNull
    private final String CAR_SEARCH_BUTTON_CLICK = "App.Cars.Search.Click";

    @NotNull
    private final String CAR_DRIVER_AGE = "App.Cars.DriverAge.Select";

    public final void trackAppCarDriverAgeSelect() {
        OmnitureTracking.createAndTrackLinkEvent(this.CAR_DRIVER_AGE, "Car Webview");
    }

    public final void trackAppCarDropOffAndPickUpLocationSame() {
        OmnitureTracking.createAndTrackLinkEvent(this.CAR_DROP_OFF_PICK_UP_SAME, "Car Webview");
    }

    public final void trackAppCarSearchButtonClick() {
        OmnitureTracking.createAndTrackLinkEvent(this.CAR_SEARCH_BUTTON_CLICK, "Car Webview");
    }

    public final void trackAppCarWebViewBack() {
        OmnitureTracking.createAndTrackLinkEvent(this.CAR_WEBVIEW_BACK, "Car Webview");
    }

    public final void trackAppCarWebViewClose() {
        OmnitureTracking.createAndTrackLinkEvent(this.CAR_WEBVIEW_CLOSE, "Car Webview");
    }
}
