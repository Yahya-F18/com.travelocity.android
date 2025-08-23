package f42;

import androidx.view.AbstractC4086d1;
import as.FlightsSeatCellFragment;
import aw3.InterfaceC5625s0;
import c42.SeatSelectionToastData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import md0.FlightsAncillaryCriteriaInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import x42.AbstractC81561a;
import xv3.InterfaceC84046b2;

/* compiled from: SeatDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0010H&¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\u0018H&¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\u0018H&¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\rH&¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\rH&¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0010H&¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0010H&¢\u0006\u0004\b-\u0010\u0015J\u000f\u0010.\u001a\u00020\rH&¢\u0006\u0004\b.\u0010\u0003R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002000/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R \u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000205040/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00102R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u00040/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00102R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020(0/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u00102R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00040/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u00102R\u001c\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u00102R(\u0010E\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020B\u0012\u0006\u0012\u0004\u0018\u00010C0A0/8&X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u00102R\u001c\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0/8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u00102R(\u0010I\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020B\u0012\u0006\u0012\u0004\u0018\u00010\u00100A0/8&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u00102R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020J0/8&X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u00102R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020(0/8&X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u00102¨\u0006O"}, m122960d2 = {"Lf42/g0;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "legIndex", "Lxv3/b2;", "H3", "(I)Lxv3/b2;", "tabIndex", "I3", "Las/g3;", "seatCellFragment", "", "G3", "(Las/g3;)V", "", "journeyContinuationId", "selectedOfferToken", "tripType", "o3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lx42/a;", "viewState", "C3", "(Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "D3", "s3", "Lmd0/b01;", "p3", "()Lmd0/b01;", "Lmd0/db3;", "getShoppingContext", "()Lmd0/db3;", "S1", "F3", "()I", "", "B3", "()Z", "getTripType", "()Ljava/lang/String;", "A3", "E3", "Law3/s0;", "Lf42/f0;", "u3", "()Law3/s0;", "seatDetailsUiState", "", "Lf42/u0;", "K1", "seatConfirmedDetails", "v3", "selectedRouteIndex", "Z0", "animationChangeRequired", "w3", "selectedTravelerIndex", "Lf42/v0;", "q3", "currentSelectedSeat", "Lkotlin/Pair;", "", "Lc42/i;", "z3", "showToastData", "r3", "exitRowDialogData", "x3", "showExitRowDialogData", "Lf42/c;", "t3", "seatCellDetailsLoadingUiState", "y3", "showSeatSelectionFooter", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f42.g0 */
/* loaded from: classes19.dex */
public abstract class AbstractC26353g0 extends AbstractC4086d1 {
    /* renamed from: A3 */
    public abstract void mo78290A3(@NotNull String journeyContinuationId, String selectedOfferToken, @NotNull String tripType);

    /* renamed from: B3 */
    public abstract boolean mo78291B3();

    /* renamed from: C3 */
    public abstract void mo78292C3(@NotNull InterfaceC74590v tracking, @NotNull Function1<? super AbstractC81561a, Unit> viewState);

    /* renamed from: D3 */
    public abstract void mo78293D3(@NotNull InterfaceC74590v tracking, @NotNull Function1<? super AbstractC81561a, Unit> viewState);

    /* renamed from: E3 */
    public abstract void mo78294E3();

    /* renamed from: F3 */
    public abstract int mo78295F3();

    /* renamed from: G3 */
    public abstract void mo78296G3(@NotNull FlightsSeatCellFragment seatCellFragment);

    @NotNull
    /* renamed from: H3 */
    public abstract InterfaceC84046b2 mo78297H3(int legIndex);

    @NotNull
    /* renamed from: I3 */
    public abstract InterfaceC84046b2 mo78298I3(int tabIndex);

    @NotNull
    /* renamed from: K1 */
    public abstract InterfaceC5625s0<List<SeatSelectionDetails>> mo78299K1();

    /* renamed from: S1 */
    public abstract void mo78300S1();

    @NotNull
    /* renamed from: Z0 */
    public abstract InterfaceC5625s0<Boolean> mo78301Z0();

    public abstract ShoppingContextInput getShoppingContext();

    @NotNull
    public abstract String getTripType();

    /* renamed from: o3 */
    public abstract void mo78302o3(@NotNull String journeyContinuationId, String selectedOfferToken, @NotNull String tripType);

    @NotNull
    /* renamed from: p3 */
    public abstract FlightsAncillaryCriteriaInput mo78303p3();

    @NotNull
    /* renamed from: q3 */
    public abstract InterfaceC5625s0<SelectedSeatState> mo78304q3();

    @NotNull
    /* renamed from: r3 */
    public abstract InterfaceC5625s0<FlightsSeatCellFragment> mo78305r3();

    /* renamed from: s3 */
    public abstract void mo78306s3();

    @NotNull
    /* renamed from: t3 */
    public abstract InterfaceC5625s0<AbstractC26344c> mo78307t3();

    @NotNull
    /* renamed from: u3 */
    public abstract InterfaceC5625s0<AbstractC26351f0> mo78308u3();

    @NotNull
    /* renamed from: v3 */
    public abstract InterfaceC5625s0<Integer> mo78309v3();

    @NotNull
    /* renamed from: w3 */
    public abstract InterfaceC5625s0<Integer> mo78310w3();

    @NotNull
    /* renamed from: x3 */
    public abstract InterfaceC5625s0<Pair<Long, String>> mo78311x3();

    @NotNull
    /* renamed from: y3 */
    public abstract InterfaceC5625s0<Boolean> mo78312y3();

    @NotNull
    /* renamed from: z3 */
    public abstract InterfaceC5625s0<Pair<Long, SeatSelectionToastData>> mo78313z3();
}
