package w22;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import as.FlightsJourneySeatContentFragment;
import as.FlightsSeatCellFragment;
import aw3.InterfaceC5625s0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import ma.AbstractC46506w0;
import md0.EnumC51946zk;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.ShoppingContextInput;
import md0.gb1;
import o22.AbstractC56850a;
import org.jetbrains.annotations.NotNull;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import p786yr.FlightsAncillarySeatsUpdateMutation;
import p786yr.SeatFooterOnSelectionQuery;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import uz2.AbstractC76863d;
import xv3.InterfaceC84046b2;

/* compiled from: SeatMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0087\u0001\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\u0004\u0018\u0001`\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0017\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020#\u0018\u00010\"0!H&¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001dH&¢\u0006\u0004\b,\u0010 J+\u00103\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00102\u001a\u0004\u0018\u000101H&¢\u0006\u0004\b3\u00104J1\u0010:\u001a\u00020(2\u0006\u00106\u001a\u0002052\u0018\u00109\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020(08\u0012\u0004\u0012\u00020(07H&¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020(H&¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00052\u0006\u00106\u001a\u00020>H&¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u001a2\u0006\u00106\u001a\u00020>H&¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020(H&¢\u0006\u0004\bC\u0010=J\u0011\u0010E\u001a\u0004\u0018\u00010DH&¢\u0006\u0004\bE\u0010FJ\u0011\u0010G\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\bG\u0010HR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020J0I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020D0I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010LR \u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0P0!8&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010%R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0!8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010%R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020&0!8&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010%R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001d0!8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010%R\u001c\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0!8&X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010%R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00050!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010%¨\u0006^"}, m122960d2 = {"Lw22/m1;", "", "Lyr/b$n;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/SeatAncillaryLoadedData;", "data", "", "journeyContinuationId", "La03/n;", "Lyr/d$b;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/FooterVMType;", "seatSelectionViewModel", "La03/e;", "Lyr/c$b;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/BookingVMType;", "bookingViewModel", "Lmd0/zk;", "ancillaryShoppingPath", "Lmd0/v21;", "flightsDetailComponentsCriteriaInput", "Lmd0/gb1;", "flightExperience", "Lro/b$p;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/SeatCellDetailsLoadingData;", "seatCellDetailsLoadingData", "Lmd0/db3;", "shoppingContextInput", "Lxv3/b2;", "H1", "(Lyr/b$n;Ljava/lang/String;La03/n;La03/e;Lmd0/zk;Lmd0/v21;Lmd0/gb1;Lro/b$p;Lmd0/db3;)Lxv3/b2;", "", "legIndex", "z0", "(I)Lxv3/b2;", "Law3/s0;", "Luz2/d;", "Lo22/a;", "q2", "()Law3/s0;", "", "flag", "", "h3", "(Z)V", "tabIndex", "J1", "Las/g3;", "seatItem", "Las/j1$g;", "seatSelectionMessages", "Las/j1$a;", "cabinToastMessages", "m2", "(Las/g3;Las/j1$g;Las/j1$a;)Lxv3/b2;", "Lyr/c;", "query", "Lkotlin/Function1;", "Lkotlin/Function0;", "action", "X1", "(Lyr/c;Lkotlin/jvm/functions/Function1;)V", "P2", "()V", "Lyr/d;", "j", "(Lyr/d;)Ljava/lang/String;", "P1", "(Lyr/d;)Lxv3/b2;", "S1", "Lmd0/b01;", "D", "()Lmd0/b01;", "getShoppingContext", "()Lmd0/db3;", "Lma/w0;", "Lmd0/u21;", "Q0", "()Lma/w0;", "seatBookingInputs", "T2", "seatSelectionInputs", "", "Lw22/i1;", "K1", "seatConfirmedDetails", "S2", "Z0", "animationChangeRequired", "Y2", "travelerIndex", "Lw22/o1;", "W2", "currentSelectedSeatState", "H0", "toastUpdateMessage", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w22.m1 */
/* loaded from: classes19.dex */
public interface InterfaceC78750m1 {
    /* renamed from: D */
    FlightsAncillaryCriteriaInput mo247315D();

    @NotNull
    /* renamed from: H0 */
    InterfaceC5625s0<String> mo247316H0();

    @NotNull
    /* renamed from: H1 */
    InterfaceC84046b2 mo247317H1(@NotNull AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded data, String journeyContinuationId, InterfaceC0087n<SeatFooterOnSelectionQuery.Data> seatSelectionViewModel, InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> bookingViewModel, EnumC51946zk ancillaryShoppingPath, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, @NotNull gb1 flightExperience, AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading seatCellDetailsLoadingData, ShoppingContextInput shoppingContextInput);

    @NotNull
    /* renamed from: J1 */
    InterfaceC84046b2 mo247318J1(int tabIndex);

    @NotNull
    /* renamed from: K1 */
    InterfaceC5625s0<List<SeatConfirmedDetails>> mo247319K1();

    @NotNull
    /* renamed from: P1 */
    InterfaceC84046b2 mo247324P1(@NotNull SeatFooterOnSelectionQuery query);

    /* renamed from: P2 */
    void mo247325P2();

    @NotNull
    /* renamed from: Q0 */
    AbstractC46506w0<FlightsDetailAncillaryUpdateCriteriaInput> mo247327Q0();

    /* renamed from: S1 */
    void mo247330S1();

    @NotNull
    /* renamed from: S2 */
    InterfaceC5625s0<Integer> mo247331S2();

    @NotNull
    /* renamed from: T2 */
    AbstractC46506w0<FlightsAncillaryCriteriaInput> mo247333T2();

    @NotNull
    /* renamed from: W2 */
    InterfaceC5625s0<SelectedSeatState> mo247336W2();

    /* renamed from: X1 */
    void mo247337X1(@NotNull FlightsAncillarySeatsUpdateMutation query, @NotNull Function1<? super Function0<Unit>, Unit> action);

    @NotNull
    /* renamed from: Y2 */
    InterfaceC5625s0<Integer> mo247339Y2();

    @NotNull
    /* renamed from: Z0 */
    InterfaceC5625s0<Boolean> mo247341Z0();

    ShoppingContextInput getShoppingContext();

    /* renamed from: h3 */
    void mo247346h3(boolean flag);

    @NotNull
    /* renamed from: j */
    String mo247347j(@NotNull SeatFooterOnSelectionQuery query);

    @NotNull
    /* renamed from: m2 */
    InterfaceC84046b2 mo247348m2(@NotNull FlightsSeatCellFragment seatItem, FlightsJourneySeatContentFragment.SeatSelectionMessages seatSelectionMessages, FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages);

    @NotNull
    /* renamed from: q2 */
    InterfaceC5625s0<AbstractC76863d<AbstractC56850a>> mo247349q2();

    @NotNull
    /* renamed from: z0 */
    InterfaceC84046b2 mo247350z0(int legIndex);
}
