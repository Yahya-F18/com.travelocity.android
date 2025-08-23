package com.expedia.bookings.androidcommon.travelerselector;

import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.DoneButtonClickListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorLifeCycleObserver.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorLifeCycleObserver;", "Landroidx/lifecycle/u;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;", "doneButtonClickListener", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;)V", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/q$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/DoneButtonClickListener;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelerSelectorLifeCycleObserver implements InterfaceC4139u {
    public static final int $stable = 8;

    @NotNull
    private final DoneButtonClickListener doneButtonClickListener;

    public TravelerSelectorLifeCycleObserver(@NotNull DoneButtonClickListener doneButtonClickListener) {
        Intrinsics.checkNotNullParameter(doneButtonClickListener, "doneButtonClickListener");
        this.doneButtonClickListener = doneButtonClickListener;
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        TravelerSelectorFragment travelerSelectorFragment = source instanceof TravelerSelectorFragment ? (TravelerSelectorFragment) source : null;
        if (travelerSelectorFragment == null) {
            return;
        }
        if (event == AbstractC4126q.a.ON_CREATE) {
            travelerSelectorFragment.setDoneButtonListener$AndroidCommon_release(this.doneButtonClickListener);
        } else if (event == AbstractC4126q.a.ON_DESTROY) {
            travelerSelectorFragment.setDoneButtonListener$AndroidCommon_release(null);
        }
    }
}
