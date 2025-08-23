package com.expedia.flights.fdo.p115di;

import com.expedia.flights.fdo.FlightDetailSideSheetFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDetailSideSheetComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/fdo/di/FlightDetailSideSheetComponent;", "", "inject", "", "fragment", "Lcom/expedia/flights/fdo/FlightDetailSideSheetFragment;", "Builder", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightDetailSideSheetComponent {

    /* compiled from: FlightDetailSideSheetComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/fdo/di/FlightDetailSideSheetComponent$Builder;", "", "flightDetailSideSheetModule", "module", "Lcom/expedia/flights/fdo/di/FlightDetailSideSheetModule;", "build", "Lcom/expedia/flights/fdo/di/FlightDetailSideSheetComponent;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        FlightDetailSideSheetComponent build();

        @NotNull
        Builder flightDetailSideSheetModule(@NotNull FlightDetailSideSheetModule module);
    }

    void inject(@NotNull FlightDetailSideSheetFragment fragment);
}
