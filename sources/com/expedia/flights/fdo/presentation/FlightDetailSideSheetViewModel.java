package com.expedia.flights.fdo.presentation;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5625s0;
import com.expedia.flights.fdo.domain.FlightsDetailSearchParams;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import r32.AbstractC63616a;

/* compiled from: FlightDetailSideSheetViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0003R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/flights/fdo/presentation/FlightDetailSideSheetViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "flightsDetailSearchParams", "", "setFlightDetailSearchParams", "(Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;)V", "prefetchFlightDetailFSRData", "", "journeyIdentifier", "getFlightDetailBasisJCID", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "retryExhausted", "retry", "(Lkotlin/jvm/functions/Function0;)V", "resetFlightSelectedJourneyDetailsCache", "Law3/s0;", "Lr32/a;", "getUiState", "()Law3/s0;", "uiState", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "getToolbar", "()Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toolbar", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightDetailSideSheetViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract void getFlightDetailBasisJCID(@NotNull String journeyIdentifier);

    @NotNull
    public abstract Toolbar getToolbar();

    @NotNull
    public abstract InterfaceC5625s0<AbstractC63616a> getUiState();

    public abstract void prefetchFlightDetailFSRData();

    public abstract void resetFlightSelectedJourneyDetailsCache();

    public abstract void retry(@NotNull Function0<Unit> retryExhausted);

    public abstract void setFlightDetailSearchParams(@NotNull FlightsDetailSearchParams flightsDetailSearchParams);
}
