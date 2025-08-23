package com.expedia.bookings.presenter;

import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.bookings.androidcommon.presenter.PresenterStateListener;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PresenterStateListenerImp.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016J \u0010\n\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016J\u001e\u0010\f\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/presenter/PresenterStateListenerImp;", "Lcom/expedia/bookings/androidcommon/presenter/PresenterStateListener;", "loggingProvider", "Lcom/expedia/analytics/legacy/LoggingProvider;", "<init>", "(Lcom/expedia/analytics/legacy/LoggingProvider;)V", "onBack", "", "presenter", "Ljava/lang/Class;", "onShow", UrlParamsAndKeys.destinationKey, "currentState", "state", "", "log", "msg", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PresenterStateListenerImp implements PresenterStateListener {
    public static final int $stable = 8;

    @NotNull
    private final LoggingProvider loggingProvider;

    public PresenterStateListenerImp(@NotNull LoggingProvider loggingProvider) {
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        this.loggingProvider = loggingProvider;
    }

    private final void log(String msg) {
        this.loggingProvider.log(msg);
        Log.m40552d(PresenterStateListenerImp.class.getName(), msg);
    }

    @Override // com.expedia.bookings.androidcommon.presenter.PresenterStateListener
    public void currentState(@NotNull Class<?> presenter, String state) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        String name = presenter.getName();
        if (state == null) {
            state = "";
        }
        log("presenter: " + name + " Current: " + state);
    }

    @Override // com.expedia.bookings.androidcommon.presenter.PresenterStateListener
    public void onBack(@NotNull Class<?> presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        log("onBack: " + presenter.getName());
    }

    @Override // com.expedia.bookings.androidcommon.presenter.PresenterStateListener
    public void onShow(@NotNull Class<?> presenter, @NotNull Class<?> to4) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(to4, "to");
        log("onShow: from = " + presenter.getName() + " to " + to4.getName());
    }
}
