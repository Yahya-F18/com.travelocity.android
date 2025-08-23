package com.expedia.flights.fdo.presentation;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5625s0;
import com.expedia.flights.fdo.domain.SelectedFareData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import r32.AbstractC63616a;

/* compiled from: JourneySummaryDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH&¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/flights/fdo/presentation/JourneySummaryDetailsViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "selectedFareData", "", "selectedPillId", "", "getFlightDetails", "(Lcom/expedia/flights/fdo/domain/SelectedFareData;Ljava/lang/String;)V", "Lkotlin/Function0;", "retryExhausted", "retry", "(Lkotlin/jvm/functions/Function0;)V", "Law3/s0;", "Lr32/a;", "getUiState", "()Law3/s0;", "uiState", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class JourneySummaryDetailsViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract void getFlightDetails(@NotNull SelectedFareData selectedFareData, String selectedPillId);

    @NotNull
    public abstract InterfaceC5625s0<AbstractC63616a> getUiState();

    public abstract void retry(@NotNull Function0<Unit> retryExhausted);
}
