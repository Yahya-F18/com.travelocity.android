package com.expedia.bookings.androidcommon.presenter;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PresenterLifecycleLogging.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rJ\u001e\u0010\u000e\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\rJ\u001c\u0010\u0010\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/presenter/PresenterLifecycleLogging;", "", "<init>", "()V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/androidcommon/presenter/PresenterStateListener;", "getListener", "()Lcom/expedia/bookings/androidcommon/presenter/PresenterStateListener;", "setListener", "(Lcom/expedia/bookings/androidcommon/presenter/PresenterStateListener;)V", "onBack", "", "presenter", "Ljava/lang/Class;", "onShow", UrlParamsAndKeys.destinationKey, "currentState", "state", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PresenterLifecycleLogging {

    @NotNull
    public static final PresenterLifecycleLogging INSTANCE = new PresenterLifecycleLogging();

    @NotNull
    private static PresenterStateListener listener = new PresenterStateListener() { // from class: com.expedia.bookings.androidcommon.presenter.PresenterLifecycleLogging$listener$1
        @Override // com.expedia.bookings.androidcommon.presenter.PresenterStateListener
        public void currentState(Class<?> presenter, String state) {
            Intrinsics.checkNotNullParameter(presenter, "presenter");
        }

        @Override // com.expedia.bookings.androidcommon.presenter.PresenterStateListener
        public void onBack(Class<?> presenter) {
            Intrinsics.checkNotNullParameter(presenter, "presenter");
        }

        @Override // com.expedia.bookings.androidcommon.presenter.PresenterStateListener
        public void onShow(Class<?> presenter, Class<?> to4) {
            Intrinsics.checkNotNullParameter(presenter, "presenter");
            Intrinsics.checkNotNullParameter(to4, "to");
        }
    };
    public static final int $stable = 8;

    private PresenterLifecycleLogging() {
    }

    public final void currentState(@NotNull Class<?> presenter, String state) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        listener.currentState(presenter, state);
    }

    @NotNull
    public final PresenterStateListener getListener() {
        return listener;
    }

    public final void onBack(@NotNull Class<?> presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        listener.onBack(presenter);
    }

    public final void onShow(@NotNull Class<?> presenter, @NotNull Class<?> to4) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(to4, "to");
        listener.onShow(presenter, to4);
    }

    public final void setListener(@NotNull PresenterStateListener presenterStateListener) {
        Intrinsics.checkNotNullParameter(presenterStateListener, "<set-?>");
        listener = presenterStateListener;
    }
}
