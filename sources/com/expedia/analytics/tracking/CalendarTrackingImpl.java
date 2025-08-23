package com.expedia.analytics.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CalendarTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/analytics/tracking/CalendarTrackingImpl;", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "rfrrId", "", "getRfrrId", "()Ljava/lang/String;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "trackCalendarDisplayed", "", "trackCalendarDoneClicked", "trackCalendarCloseClicked", "trackCalendarStartDateTabClicked", "trackCalendarEndDateTabClicked", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class CalendarTrackingImpl extends OmnitureTracking implements CalendarTracking {

    @NotNull
    private final String linkName = "Calendar Selection";

    @NotNull
    public abstract String getRfrrId();

    @Override // com.expedia.android.design.component.datepicker.CalendarTracking
    public void trackCalendarCloseClicked() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(getRfrrId() + ".Close"), this.linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.android.design.component.datepicker.CalendarTracking
    public void trackCalendarDisplayed() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(getRfrrId()), this.linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.android.design.component.datepicker.CalendarTracking
    public void trackCalendarDoneClicked() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(getRfrrId() + ".Done"), this.linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.android.design.component.datepicker.CalendarTracking
    public void trackCalendarEndDateTabClicked() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(getRfrrId() + ".EndDateTab"), this.linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.android.design.component.datepicker.CalendarTracking
    public void trackCalendarStartDateTabClicked() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(getRfrrId() + ".StartDateTab"), this.linkName, null, false, null, 14, null);
    }
}
