package z32;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import mp.FlightsBaggageAvailableJourneySelectionFragment;
import mp.FlightsStandardSwitchFragment;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import w32.AbstractC78815g;
import w32.TravelerData;
import x42.AbstractC81561a;

/* compiled from: BagDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003J;\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\fH&¢\u0006\u0004\b\u000f\u0010\u0010JS\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00132\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\fH&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0006H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001dH&¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b%\u0010&J!\u0010'\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0004H&¢\u0006\u0004\b(\u0010\u0003J'\u0010+\u001a\u00020\u00042\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R,\u00105\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u0013020-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00100R \u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00130-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00100R\u001c\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d088&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, m122960d2 = {"Lz32/e;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "y3", "", "travelerIndex", "Lw32/g;", "onBaggageSteppedAncillaryAction", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lx42/a;", "viewState", "u3", "(ILw32/g;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "", "isToggleEnabled", "", "Lmp/h6$c;", "toggleOnAnalytics", "Lmp/h6$b;", "toggleOffAnalytics", "w3", "(ZLtz2/v;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "v3", "(I)V", "", "tripType", "z3", "(Ljava/lang/String;)V", "getTripType", "()Ljava/lang/String;", "journeyContinuationId", "selectedOfferToken", "o3", "(Ljava/lang/String;Ljava/lang/String;)V", "t3", "x3", "Lmp/c2$d;", "egcsDisplayAnalytics", "A3", "(Ljava/util/List;Ltz2/v;)V", "Law3/s0;", "Lz32/d;", "q3", "()Law3/s0;", "bagDetailsUiState", "", "Lw32/p;", "p3", "ancillaryBaggageSelectionState", "s3", "toggleStates", "Law3/i0;", "r3", "()Law3/i0;", "showToastData", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z32.e */
/* loaded from: classes19.dex */
public abstract class AbstractC86722e extends AbstractC4086d1 {
    /* renamed from: A3 */
    public abstract void mo272213A3(List<FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic> egcsDisplayAnalytics, @NotNull InterfaceC74590v tracking);

    @NotNull
    public abstract String getTripType();

    /* renamed from: o3 */
    public abstract void mo272214o3(@NotNull String journeyContinuationId, String selectedOfferToken);

    @NotNull
    /* renamed from: p3 */
    public abstract InterfaceC5625s0<Map<Integer, List<TravelerData>>> mo272215p3();

    @NotNull
    /* renamed from: q3 */
    public abstract InterfaceC5625s0<AbstractC86720d> mo272216q3();

    @NotNull
    /* renamed from: r3 */
    public abstract InterfaceC5605i0<String> mo272217r3();

    @NotNull
    /* renamed from: s3 */
    public abstract InterfaceC5625s0<List<Boolean>> mo272218s3();

    /* renamed from: t3 */
    public abstract void mo272219t3(@NotNull String journeyContinuationId, String selectedOfferToken);

    /* renamed from: u3 */
    public abstract void mo272220u3(int travelerIndex, @NotNull AbstractC78815g onBaggageSteppedAncillaryAction, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super AbstractC81561a, Unit> viewState);

    /* renamed from: v3 */
    public abstract void mo272221v3(int selectedIndex);

    /* renamed from: w3 */
    public abstract void mo272222w3(boolean isToggleEnabled, @NotNull InterfaceC74590v tracking, List<FlightsStandardSwitchFragment.ToggleOnAnalytic> toggleOnAnalytics, List<FlightsStandardSwitchFragment.ToggleOffAnalytic> toggleOffAnalytics, @NotNull Function1<? super AbstractC81561a, Unit> viewState);

    /* renamed from: x3 */
    public abstract void mo272223x3();

    /* renamed from: y3 */
    public abstract void mo272224y3();

    /* renamed from: z3 */
    public abstract void mo272225z3(@NotNull String tripType);
}
