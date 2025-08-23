package com.expedia.bookings.launch.warmstartname;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tracking.IWarmStartNameTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WarmStartNameTracking.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/launch/warmstartname/WarmStartNameTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/bookings/tracking/IWarmStartNameTracking;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "trackWarmStartNameView", "", "isUserAuthenticate", "", "title", "", "trackWarmStartNameClick", "trackWarmStartSignInView", "trackWarmStartSignInClick", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class WarmStartNameTracking extends OmnitureTracking implements IWarmStartNameTracking {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public WarmStartNameTracking(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    @Override // com.expedia.bookings.tracking.IWarmStartNameTracking
    public void trackWarmStartNameClick(boolean isUserAuthenticate) {
        if (isUserAuthenticate) {
            AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.Profile_name.Authenticated.Clicked"), "App.LS.Profile_name.Authenticated.Clicked", null, false, null, 14, null);
        } else {
            AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.Profile_name.Anonymous.Clicked"), "App.LS.Profile_name.Anonymous.Clicked", null, false, null, 14, null);
        }
    }

    @Override // com.expedia.bookings.tracking.IWarmStartNameTracking
    public void trackWarmStartNameView(boolean isUserAuthenticate, @NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (!isUserAuthenticate) {
            AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.Profile_name.Anonymous.Viewed"), "App.LS.Profile_name.Anonymous.Viewed", EventType.Impression.INSTANCE, false, null, 12, null);
        } else {
            String str = title.equals(this.stringSource.fetch(C9869R.string.warm_welcome_name)) ? "App.LS.Profile_name.Authenticated.Generic.Viewed" : "App.LS.Profile_name.Authenticated.FirstName.Viewed";
            AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(str), str, EventType.Impression.INSTANCE, false, null, 12, null);
        }
    }

    @Override // com.expedia.bookings.tracking.IWarmStartNameTracking
    public void trackWarmStartSignInClick() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.Home_sign_in.SignIn.Clicked"), "App.LS.Home_sign_in.SignIn.Clicked", null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.tracking.IWarmStartNameTracking
    public void trackWarmStartSignInView() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.Home_sign_in.SignIn.Viewed"), "App.LS.Home_sign_in.SignIn.Viewed", EventType.Impression.INSTANCE, false, null, 12, null);
    }
}
