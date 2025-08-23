package com.expedia.flights.error.dagger;

import com.expedia.bookings.androidcommon.error.ErrorFragment;
import com.expedia.flights.error.FlightsErrorFragmentViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: FlightsErrorComponent.kt */
@FlightsErrorScope
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/error/dagger/FlightsErrorComponent;", "", "Lxt3/a;", "Lcom/expedia/flights/error/FlightsErrorFragmentViewModel;", "getViewModelProvider", "()Lxt3/a;", "Lcom/expedia/bookings/androidcommon/error/ErrorFragment;", "errorFragment", "", "inject", "(Lcom/expedia/bookings/androidcommon/error/ErrorFragment;)V", "Builder", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsErrorComponent {

    /* compiled from: FlightsErrorComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/flights/error/dagger/FlightsErrorComponent$Builder;", "", "build", "Lcom/expedia/flights/error/dagger/FlightsErrorComponent;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        FlightsErrorComponent build();
    }

    @NotNull
    InterfaceC83974a<FlightsErrorFragmentViewModel> getViewModelProvider();

    void inject(@NotNull ErrorFragment errorFragment);
}
