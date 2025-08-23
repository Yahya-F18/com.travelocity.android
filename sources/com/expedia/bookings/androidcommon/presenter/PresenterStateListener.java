package com.expedia.bookings.androidcommon.presenter;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PresenterLifecycleLogging.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&J \u0010\u0006\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0005H&J\u001e\u0010\b\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/presenter/PresenterStateListener;", "", "onBack", "", "presenter", "Ljava/lang/Class;", "onShow", UrlParamsAndKeys.destinationKey, "currentState", "state", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PresenterStateListener {
    void currentState(@NotNull Class<?> presenter, String state);

    void onBack(@NotNull Class<?> presenter);

    void onShow(@NotNull Class<?> presenter, @NotNull Class<?> to4);
}
