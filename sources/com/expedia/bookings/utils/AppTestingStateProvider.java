package com.expedia.bookings.utils;

import com.expedia.bookings.activity.BaseExpediaBookingApp;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import kotlin.Metadata;

/* compiled from: AppTestingStateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/utils/AppTestingStateProvider;", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "<init>", "()V", "isAutomation", "", "isInstrumentation", "isDeviceShitty", "isRobolectric", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AppTestingStateProvider implements AppTestingStateSource {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.utils.AppTestingStateSource
    public boolean isAutomation() {
        return BaseExpediaBookingApp.isAutomation();
    }

    @Override // com.expedia.bookings.androidcommon.utils.AppTestingStateSource
    public boolean isDeviceShitty() {
        return BaseExpediaBookingApp.isDeviceShitty();
    }

    @Override // com.expedia.bookings.androidcommon.utils.AppTestingStateSource
    public boolean isInstrumentation() {
        return BaseExpediaBookingApp.isInstrumentation();
    }

    @Override // com.expedia.bookings.androidcommon.utils.AppTestingStateSource
    public boolean isRobolectric() {
        return BaseExpediaBookingApp.isRobolectric();
    }
}
