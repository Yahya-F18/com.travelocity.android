package com.expedia.bookings.androidcommon.banner.travelAlerts;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelAlertViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/travelAlerts/TravelAlertViewModel;", "", "alertHeadingText", "", "getAlertHeadingText", "()Ljava/lang/String;", "alertDescriptionText", "getAlertDescriptionText", "alertButtonText", "getAlertButtonText", "onButtonClick", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TravelAlertViewModel {
    @NotNull
    String getAlertButtonText();

    @NotNull
    String getAlertDescriptionText();

    @NotNull
    String getAlertHeadingText();

    void onButtonClick();
}
