package f42;

import androidx.view.C4089e1;
import as.EGDSLocalizedTextFragment;
import as.FlightsSeatCellFragment;
import as.FlightsSeatInfoFragment;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import c42.AbstractC7505e;
import c42.AbstractC7507g;
import c42.EnumC7510j;
import c42.SeatAutoProgressionAccessibilityMessages;
import c42.SeatSelectionToastData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.p063eg.shareduicomponents.flights.common.DataNotPresentException;
import d42.C21259g;
import du3.C23268a;
import e42.C23943b;
import f42.AbstractC26344c;
import f42.AbstractC26351f0;
import g42.FlightsInfoSiteAncillaryInput;
import ge.EgdsToast;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AncillaryContentInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import md0.ShoppingContextInput;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import p516pp.SeatDetailsUpdateMutation;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import w22.EnumC78746l0;
import x42.AbstractC81561a;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SeatDetailsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010!\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00060\u001eH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\bJ\u000f\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b)\u0010*J)\u0010.\u001a\u00020\u00062\u0006\u0010+\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010#2\u0006\u0010-\u001a\u00020#H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002022\u0006\u00105\u001a\u000200H\u0016¢\u0006\u0004\b6\u00104J\u000f\u00107\u001a\u000200H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J+\u0010=\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00060\u001eH\u0016¢\u0006\u0004\b=\u0010>J+\u0010?\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00060\u001eH\u0016¢\u0006\u0004\b?\u0010>J\u0017\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\bJ\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u0011\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\bJ\u000f\u0010L\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\bJ\u000f\u0010M\u001a\u00020\u0006H\u0016¢\u0006\u0004\bM\u0010\bJ\u000f\u0010N\u001a\u00020@H\u0016¢\u0006\u0004\bN\u0010OJ)\u0010P\u001a\u00020\u00062\u0006\u0010+\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010#2\u0006\u0010-\u001a\u00020#H\u0016¢\u0006\u0004\bP\u0010/J\u000f\u0010Q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010\bJ\u000f\u0010R\u001a\u00020#H\u0016¢\u0006\u0004\bR\u0010SR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR \u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020X0W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR&\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020X0W0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u0002000V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010ZR \u0010f\u001a\b\u0012\u0004\u0012\u0002000\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010^\u001a\u0004\be\u0010`R\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020@0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010ZR \u0010k\u001a\b\u0012\u0004\u0012\u00020@0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010^\u001a\u0004\bj\u0010`R\u001a\u0010m\u001a\b\u0012\u0004\u0012\u0002000V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010ZR \u0010p\u001a\b\u0012\u0004\u0012\u0002000\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bn\u0010^\u001a\u0004\bo\u0010`R\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020q0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010ZR \u0010v\u001a\b\u0012\u0004\u0012\u00020q0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010^\u001a\u0004\bu\u0010`R(\u0010{\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020x\u0012\u0006\u0012\u0004\u0018\u00010y0w0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010ZR.\u0010~\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020x\u0012\u0006\u0012\u0004\u0018\u00010y0w0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b|\u0010^\u001a\u0004\b}\u0010`R\u001d\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010ZR%\u0010\u0083\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\\8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010^\u001a\u0005\b\u0082\u0001\u0010`R\u001c\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020@0V8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010ZR#\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020@0\\8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010^\u001a\u0005\b\u0087\u0001\u0010`R\u001e\u0010\u008a\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001090V8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010ZR%\u0010\u008d\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001090\\8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010^\u001a\u0005\b\u008c\u0001\u0010`R*\u0010\u008f\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020x\u0012\u0006\u0012\u0004\u0018\u00010#0w0V8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010ZR1\u0010\u0092\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020x\u0012\u0006\u0012\u0004\u0018\u00010#0w0\\8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010^\u001a\u0005\b\u0091\u0001\u0010`R\u0018\u0010+\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010,\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0094\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0094\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R.\u0010¢\u0001\u001a\u0017\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0W0\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001a\u0010¦\u0001\u001a\u00030£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010-\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b§\u0001\u0010\u0094\u0001R\u001d\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030¨\u00010V8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b©\u0001\u0010ZR$\u0010\u00ad\u0001\u001a\t\u0012\u0005\u0012\u00030¨\u00010\\8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b«\u0001\u0010^\u001a\u0005\b¬\u0001\u0010`R\u001c\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020@0V8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b®\u0001\u0010ZR#\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020@0\\8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b°\u0001\u0010^\u001a\u0005\b±\u0001\u0010`R!\u0010µ\u0001\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0019\u0010¸\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001¨\u0006¹\u0001"}, m122960d2 = {"Lf42/h0;", "Lf42/g0;", "Le42/b;", "seatDetailsUseCase", "<init>", "(Le42/b;)V", "", "e4", "()V", "Lc42/e;", "dataModel", "l4", "(Lc42/e;)V", "Lc42/j;", "toastTypes", "Las/f;", "f4", "(Lc42/j;)Las/f;", "Lf42/v0;", "seatState", "a4", "(Lf42/v0;)Lf42/v0;", "k4", "Lmd0/u21;", "d4", "()Lmd0/u21;", "Lw22/l0;", "seatAction", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lx42/a;", "viewState", "i4", "(Lw22/l0;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "", "toastMessage", "g4", "(Lw22/l0;Ljava/lang/String;)V", "h4", "Lg42/b;", "c4", "()Lg42/b;", "journeyContinuationId", "selectedOfferToken", "tripType", "o3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "legIndex", "Lxv3/b2;", "H3", "(I)Lxv3/b2;", "tabIndex", "I3", "F3", "()I", "Las/g3;", "seatCellFragment", "G3", "(Las/g3;)V", "C3", "(Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "D3", "", "shouldAnimate", "b4", "(Z)V", "s3", "Lmd0/b01;", "p3", "()Lmd0/b01;", "Lmd0/db3;", "getShoppingContext", "()Lmd0/db3;", "S1", "j4", "P2", "B3", "()Z", "A3", "E3", "getTripType", "()Ljava/lang/String;", "d", "Le42/b;", "Law3/e0;", "", "Lf42/u0;", "e", "Law3/e0;", "_seatConfirmedDetails", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "K1", "()Law3/s0;", "seatConfirmedDetails", "g", "_selectedRouteIndex", "h", "v3", "selectedRouteIndex", "i", "_animationChangeRequired", "j", "Z0", "animationChangeRequired", "k", "_selectedTravelerIndex", "l", "w3", "selectedTravelerIndex", "Lf42/f0;", "m", "_seatDetailsUiState", "n", "u3", "seatDetailsUiState", "Lkotlin/Pair;", "", "Lc42/i;", "o", "_showToastData", "p", "z3", "showToastData", "q", "_currentSelectedSeat", "r", "q3", "currentSelectedSeat", "s", "_allowMoveToUnselection", "t", "getAllowMoveToUnselection", "allowMoveToUnselection", "u", "_exitRowDialogData", Defaults.ABLY_VERSION_PARAM, "r3", "exitRowDialogData", "w", "_showExitRowDialogData", "x", "x3", "showExitRowDialogData", "y", "Ljava/lang/String;", "z", "A", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "B", "ancillaryId", "Lc42/a;", "C", "Lc42/a;", "seatAccessibilityMessages", "", "D", "Ljava/util/Map;", "seatMapToast", "Lf42/t0;", "E", "Lf42/t0;", "_seatMapSelectionState", "F", "Lf42/c;", "G", "_seatCellDetailsLoadingUiState", "H", "t3", "seatCellDetailsLoadingUiState", "I", "_showSeatSelectionFooter", "J", "y3", "showSeatSelectionFooter", "K", "Ljava/util/List;", "previousSeatConfirmedDetails", "L", "Lg42/b;", "ancillaryCriteriaInput", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f42.h0 */
/* loaded from: classes19.dex */
public final class C26355h0 extends AbstractC26353g0 {

    /* renamed from: A, reason: from kotlin metadata */
    public ShoppingContextInput shoppingContext;

    /* renamed from: B, reason: from kotlin metadata */
    public String ancillaryId;

    /* renamed from: C, reason: from kotlin metadata */
    public SeatAutoProgressionAccessibilityMessages seatAccessibilityMessages;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public Map<EnumC7510j, ? extends List<EGDSLocalizedTextFragment>> seatMapToast;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public SeatMapSelectionState _seatMapSelectionState;

    /* renamed from: F, reason: from kotlin metadata */
    public String tripType;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC26344c> _seatCellDetailsLoadingUiState;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC26344c> seatCellDetailsLoadingUiState;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showSeatSelectionFooter;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showSeatSelectionFooter;

    /* renamed from: K, reason: from kotlin metadata */
    public List<SeatSelectionDetails> previousSeatConfirmedDetails;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public FlightsInfoSiteAncillaryInput ancillaryCriteriaInput;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C23943b seatDetailsUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<SeatSelectionDetails>> _seatConfirmedDetails;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<SeatSelectionDetails>> seatConfirmedDetails;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Integer> _selectedRouteIndex;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Integer> selectedRouteIndex;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _animationChangeRequired;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> animationChangeRequired;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Integer> _selectedTravelerIndex;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Integer> selectedTravelerIndex;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC26351f0> _seatDetailsUiState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC26351f0> seatDetailsUiState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Pair<Long, SeatSelectionToastData>> _showToastData;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Pair<Long, SeatSelectionToastData>> showToastData;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<SelectedSeatState> _currentSelectedSeat;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<SelectedSeatState> currentSelectedSeat;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _allowMoveToUnselection;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> allowMoveToUnselection;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<FlightsSeatCellFragment> _exitRowDialogData;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<FlightsSeatCellFragment> exitRowDialogData;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Pair<Long, String>> _showExitRowDialogData;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Pair<Long, String>> showExitRowDialogData;

    /* renamed from: y, reason: from kotlin metadata */
    public String journeyContinuationId;

    /* renamed from: z, reason: from kotlin metadata */
    public String selectedOfferToken;

    /* compiled from: SeatDetailsViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f42.h0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f95822a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f95823b;

        static {
            int[] iArr = new int[EnumC7510j.values().length];
            try {
                iArr[EnumC7510j.f38775d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7510j.f38776e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7510j.f38777f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f95822a = iArr;
            int[] iArr2 = new int[EnumC78746l0.values().length];
            try {
                iArr2[EnumC78746l0.f323186d.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC78746l0.f323187e.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f95823b = iArr2;
        }
    }

    /* compiled from: SeatDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsViewModelImpl$getSeatCellDetailsLoadingData$1", m123675f = "SeatDetailsViewModelImpl.kt", m123676l = {487, 489}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: f42.h0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95824d;

        /* renamed from: e */
        public /* synthetic */ Object f95825e;

        /* compiled from: SeatDetailsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: f42.h0$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f95827d;

            /* renamed from: e */
            public final /* synthetic */ C26355h0 f95828e;

            public a(InterfaceC84103o0 interfaceC84103o0, C26355h0 c26355h0) {
                this.f95827d = interfaceC84103o0;
                this.f95828e = c26355h0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object value;
                Object value2;
                Object value3;
                Object value4;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    AndroidFlightsAncillarySummaryLoadingQuery.Data data = (AndroidFlightsAncillarySummaryLoadingQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                    if (data != null) {
                        C26355h0 c26355h0 = this.f95828e;
                        InterfaceC5597e0 interfaceC5597e0 = c26355h0._seatCellDetailsLoadingUiState;
                        do {
                            value4 = interfaceC5597e0.getValue();
                        } while (!interfaceC5597e0.compareAndSet(value4, new AbstractC26344c.Success(data, c26355h0.getAncillaryCriteriaInput())));
                    } else {
                        InterfaceC5597e0 interfaceC5597e02 = this.f95828e._seatCellDetailsLoadingUiState;
                        do {
                            value3 = interfaceC5597e02.getValue();
                        } while (!interfaceC5597e02.compareAndSet(value3, new AbstractC26344c.Error(DataNotPresentException.f45365d)));
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    InterfaceC5597e0 interfaceC5597e03 = this.f95828e._seatCellDetailsLoadingUiState;
                    do {
                        value2 = interfaceC5597e03.getValue();
                    } while (!interfaceC5597e03.compareAndSet(value2, new AbstractC26344c.Error(((AbstractC76863d.Error) abstractC76863d).getThrowable())));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC5597e0 interfaceC5597e04 = this.f95828e._seatCellDetailsLoadingUiState;
                    do {
                        value = interfaceC5597e04.getValue();
                    } while (!interfaceC5597e04.compareAndSet(value, AbstractC26344c.b.f95760a));
                }
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C26355h0.this.new b(continuation);
            bVar.f95825e = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r3, r6) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f95824d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L6b
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.f95825e
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                kotlin.ResultKt.m122984b(r7)
                goto L56
            L22:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f95825e
                r1 = r7
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                f42.h0 r7 = f42.C26355h0.this
                aw3.e0 r7 = f42.C26355h0.m78320P3(r7)
            L30:
                java.lang.Object r4 = r7.getValue()
                r5 = r4
                f42.c r5 = (f42.AbstractC26344c) r5
                f42.c$b r5 = f42.AbstractC26344c.b.f95760a
                boolean r4 = r7.compareAndSet(r4, r5)
                if (r4 == 0) goto L30
                f42.h0 r7 = f42.C26355h0.this
                e42.b r7 = f42.C26355h0.m78316L3(r7)
                f42.h0 r4 = f42.C26355h0.this
                g42.b r4 = r4.getAncillaryCriteriaInput()
                r6.f95825e = r1
                r6.f95824d = r3
                java.lang.Object r7 = r7.m70414a(r4, r6)
                if (r7 != r0) goto L56
                goto L6a
            L56:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                f42.h0$b$a r3 = new f42.h0$b$a
                f42.h0 r4 = f42.C26355h0.this
                r3.<init>(r1, r4)
                r1 = 0
                r6.f95825e = r1
                r6.f95824d = r2
                java.lang.Object r6 = r7.collect(r3, r6)
                if (r6 != r0) goto L6b
            L6a:
                return r0
            L6b:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: f42.C26355h0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsViewModelImpl$getSeatDetailsData$1", m123675f = "SeatDetailsViewModelImpl.kt", m123676l = {121, 122}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: f42.h0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95829d;

        /* renamed from: e */
        public /* synthetic */ Object f95830e;

        /* compiled from: SeatDetailsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: f42.h0$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C26355h0 f95832d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f95833e;

            public a(C26355h0 c26355h0, InterfaceC84103o0 interfaceC84103o0) {
                this.f95832d = c26355h0;
                this.f95833e = interfaceC84103o0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends AbstractC7505e> abstractC76863d, Continuation<? super Unit> continuation) {
                Object value;
                Object value2;
                Object value3;
                Object value4;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f95832d.m78332P2();
                    AbstractC7505e abstractC7505e = (AbstractC7505e) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                    if (abstractC7505e != null) {
                        C26355h0 c26355h0 = this.f95832d;
                        InterfaceC5597e0 interfaceC5597e0 = c26355h0._seatDetailsUiState;
                        do {
                            value4 = interfaceC5597e0.getValue();
                        } while (!interfaceC5597e0.compareAndSet(value4, new AbstractC26351f0.Success(abstractC7505e, c26355h0.getAncillaryCriteriaInput())));
                        c26355h0.m78343l4(abstractC7505e);
                    } else {
                        InterfaceC5597e0 interfaceC5597e02 = this.f95832d._seatDetailsUiState;
                        do {
                            value3 = interfaceC5597e02.getValue();
                        } while (!interfaceC5597e02.compareAndSet(value3, new AbstractC26351f0.Error(DataNotPresentException.f45365d)));
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    InterfaceC5597e0 interfaceC5597e03 = this.f95832d._seatDetailsUiState;
                    do {
                        value2 = interfaceC5597e03.getValue();
                    } while (!interfaceC5597e03.compareAndSet(value2, new AbstractC26351f0.Error(((AbstractC76863d.Error) abstractC76863d).getThrowable())));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC5597e0 interfaceC5597e04 = this.f95832d._seatDetailsUiState;
                    do {
                        value = interfaceC5597e04.getValue();
                    } while (!interfaceC5597e04.compareAndSet(value, AbstractC26351f0.c.f95778a));
                }
                return Unit.f159932a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C26355h0.this.new c(continuation);
            cVar.f95830e = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r3, r6) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f95829d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L6b
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.f95830e
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                kotlin.ResultKt.m122984b(r7)
                goto L56
            L22:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f95830e
                r1 = r7
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                f42.h0 r7 = f42.C26355h0.this
                aw3.e0 r7 = f42.C26355h0.m78322R3(r7)
            L30:
                java.lang.Object r4 = r7.getValue()
                r5 = r4
                f42.f0 r5 = (f42.AbstractC26351f0) r5
                f42.f0$c r5 = f42.AbstractC26351f0.c.f95778a
                boolean r4 = r7.compareAndSet(r4, r5)
                if (r4 == 0) goto L30
                f42.h0 r7 = f42.C26355h0.this
                e42.b r7 = f42.C26355h0.m78316L3(r7)
                f42.h0 r4 = f42.C26355h0.this
                g42.b r4 = r4.getAncillaryCriteriaInput()
                r6.f95830e = r1
                r6.f95829d = r3
                java.lang.Object r7 = r7.m70415b(r4, r6)
                if (r7 != r0) goto L56
                goto L6a
            L56:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                f42.h0$c$a r3 = new f42.h0$c$a
                f42.h0 r4 = f42.C26355h0.this
                r3.<init>(r4, r1)
                r1 = 0
                r6.f95830e = r1
                r6.f95829d = r2
                java.lang.Object r6 = r7.collect(r3, r6)
                if (r6 != r0) goto L6b
            L6a:
                return r0
            L6b:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: f42.C26355h0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsViewModelImpl$invokeSeatUpdateMutation$1", m123675f = "SeatDetailsViewModelImpl.kt", m123676l = {346, 351}, m123677m = "invokeSuspend")
    /* renamed from: f42.h0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95834d;

        /* renamed from: f */
        public final /* synthetic */ EnumC78746l0 f95836f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC81561a, Unit> f95837g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f95838h;

        /* compiled from: SeatDetailsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: f42.h0$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C26355h0 f95839d;

            /* renamed from: e */
            public final /* synthetic */ EnumC78746l0 f95840e;

            /* renamed from: f */
            public final /* synthetic */ Function1<AbstractC81561a, Unit> f95841f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC74590v f95842g;

            /* compiled from: SeatDetailsViewModelImpl.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: f42.h0$d$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89676a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f95843a;

                static {
                    int[] iArr = new int[EnumC78746l0.values().length];
                    try {
                        iArr[EnumC78746l0.f323186d.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC78746l0.f323187e.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f95843a = iArr;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(C26355h0 c26355h0, EnumC78746l0 enumC78746l0, Function1<? super AbstractC81561a, Unit> function1, InterfaceC74590v interfaceC74590v) {
                this.f95839d = c26355h0;
                this.f95840e = enumC78746l0;
                this.f95841f = function1;
                this.f95842g = interfaceC74590v;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends AbstractC7507g> abstractC76863d, Continuation<? super Unit> continuation) {
                RouteLevelState routeLevelState;
                String text;
                RouteLevelState routeLevelState2;
                List<SeatDetailsUpdateMutation.EgcsDisplayAnalytic> listM31439a;
                if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    if (abstractC76863d instanceof AbstractC76863d.Success) {
                        AbstractC7507g abstractC7507g = (AbstractC7507g) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                        if (abstractC7507g != null) {
                            C26355h0 c26355h0 = this.f95839d;
                            EnumC78746l0 enumC78746l0 = this.f95840e;
                            Function1<AbstractC81561a, Unit> function1 = this.f95841f;
                            InterfaceC74590v interfaceC74590v = this.f95842g;
                            SeatSelectionToastData seatSelectionToastData = null;
                            seatSelectionToastData = null;
                            if (abstractC7507g instanceof AbstractC7507g.Success) {
                                AbstractC7507g.Success success = (AbstractC7507g.Success) abstractC7507g;
                                c26355h0.ancillaryId = success.getAncillaryId();
                                EgdsToast toast = success.getToast();
                                c26355h0.m78339g4(enumC78746l0, toast != null ? toast.getText() : null);
                                function1.invoke(AbstractC81561a.c.f337145a);
                            } else {
                                boolean z14 = abstractC7507g instanceof AbstractC7507g.Error;
                                if (!z14) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                AbstractC7507g.Error error = z14 ? (AbstractC7507g.Error) abstractC7507g : null;
                                if (error != null && (listM31439a = error.m31439a()) != null) {
                                    String str = c26355h0.tripType;
                                    if (str == null) {
                                        Intrinsics.m123828w("tripType");
                                        str = null;
                                    }
                                    C21259g.m62416d(listM31439a, interfaceC74590v, str);
                                }
                                InterfaceC5597e0 interfaceC5597e0 = c26355h0._seatConfirmedDetails;
                                List listM123527n = c26355h0.previousSeatConfirmedDetails;
                                if (listM123527n == null) {
                                    listM123527n = C41063f.m123527n();
                                }
                                interfaceC5597e0.setValue(listM123527n);
                                List<RouteLevelState> listM78377b = c26355h0._seatMapSelectionState.m78377b();
                                if (listM78377b != null && (routeLevelState2 = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, c26355h0.mo78295F3())) != null) {
                                    List<SeatSelectionDetails> listM123527n2 = c26355h0.previousSeatConfirmedDetails;
                                    if (listM123527n2 == null) {
                                        listM123527n2 = C41063f.m123527n();
                                    }
                                    routeLevelState2.m78285g(listM123527n2);
                                }
                                InterfaceC5597e0 interfaceC5597e02 = c26355h0._showToastData;
                                Long lM123673e = Boxing.m123673e(System.currentTimeMillis());
                                EgdsToast toast2 = ((AbstractC7507g.Error) abstractC7507g).getToast();
                                if (toast2 != null && (text = toast2.getText()) != null) {
                                    seatSelectionToastData = new SeatSelectionToastData(text, text);
                                }
                                interfaceC5597e02.setValue(new Pair(lM123673e, seatSelectionToastData));
                            }
                        }
                    } else {
                        if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        InterfaceC5597e0 interfaceC5597e03 = this.f95839d._seatConfirmedDetails;
                        List listM123527n3 = this.f95839d.previousSeatConfirmedDetails;
                        if (listM123527n3 == null) {
                            listM123527n3 = C41063f.m123527n();
                        }
                        interfaceC5597e03.setValue(listM123527n3);
                        List<RouteLevelState> listM78377b2 = this.f95839d._seatMapSelectionState.m78377b();
                        if (listM78377b2 != null && (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b2, this.f95839d.mo78295F3())) != null) {
                            List<SeatSelectionDetails> listM123527n4 = this.f95839d.previousSeatConfirmedDetails;
                            if (listM123527n4 == null) {
                                listM123527n4 = C41063f.m123527n();
                            }
                            routeLevelState.m78285g(listM123527n4);
                        }
                        int i14 = C89676a.f95843a[this.f95840e.ordinal()];
                        if (i14 == 1) {
                            String strM78273b = C26340a.m78273b(new String[0], this.f95839d.m78338f4(EnumC7510j.f38775d));
                            this.f95839d._showToastData.setValue(new Pair(Boxing.m123673e(System.currentTimeMillis()), new SeatSelectionToastData(strM78273b, strM78273b)));
                        } else {
                            if (i14 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String strM78273b2 = C26340a.m78273b(new String[0], this.f95839d.m78338f4(EnumC7510j.f38776e));
                            this.f95839d._showToastData.setValue(new Pair(Boxing.m123673e(System.currentTimeMillis()), new SeatSelectionToastData(strM78273b2, strM78273b2)));
                        }
                    }
                }
                this.f95839d._showSeatSelectionFooter.setValue(Boxing.m123669a(false));
                this.f95839d.m78342j4();
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(EnumC78746l0 enumC78746l0, Function1<? super AbstractC81561a, Unit> function1, InterfaceC74590v interfaceC74590v, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f95836f = enumC78746l0;
            this.f95837g = function1;
            this.f95838h = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C26355h0.this.new d(this.f95836f, this.f95837g, this.f95838h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
        
            if (((aw3.InterfaceC5604i) r8).collect(r1, r7) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f95834d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r8)
                goto L5f
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                kotlin.ResultKt.m122984b(r8)
                goto L47
            L1e:
                kotlin.ResultKt.m122984b(r8)
                f42.h0 r8 = f42.C26355h0.this
                e42.b r8 = f42.C26355h0.m78316L3(r8)
                ma.w0$b r1 = ma.AbstractC46506w0.INSTANCE
                f42.h0 r4 = f42.C26355h0.this
                md0.db3 r4 = f42.C26355h0.m78317M3(r4)
                ma.w0 r1 = r1.m146519c(r4)
                f42.h0 r4 = f42.C26355h0.this
                md0.u21 r4 = f42.C26355h0.m78314J3(r4)
                c42.f r5 = new c42.f
                r5.<init>(r4, r1)
                r7.f95834d = r3
                java.lang.Object r8 = r8.m70416c(r5, r7)
                if (r8 != r0) goto L47
                goto L5e
            L47:
                aw3.i r8 = (aw3.InterfaceC5604i) r8
                f42.h0$d$a r1 = new f42.h0$d$a
                f42.h0 r3 = f42.C26355h0.this
                w22.l0 r4 = r7.f95836f
                kotlin.jvm.functions.Function1<x42.a, kotlin.Unit> r5 = r7.f95837g
                tz2.v r6 = r7.f95838h
                r1.<init>(r3, r4, r5, r6)
                r7.f95834d = r2
                java.lang.Object r7 = r8.collect(r1, r7)
                if (r7 != r0) goto L5f
            L5e:
                return r0
            L5f:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: f42.C26355h0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsViewModelImpl$resetDialogState$1", m123675f = "SeatDetailsViewModelImpl.kt", m123676l = {548}, m123677m = "invokeSuspend")
    /* renamed from: f42.h0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95844d;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C26355h0.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f95844d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C26355h0.this._showExitRowDialogData;
                Pair pair = new Pair(Boxing.m123673e(System.currentTimeMillis()), null);
                this.f95844d = 1;
                if (interfaceC5597e0.emit(pair, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsViewModelImpl$updateFooterAppearanceState$1", m123675f = "SeatDetailsViewModelImpl.kt", m123676l = {246}, m123677m = "invokeSuspend")
    /* renamed from: f42.h0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95846d;

        /* renamed from: f */
        public final /* synthetic */ FlightsSeatCellFragment f95848f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(FlightsSeatCellFragment flightsSeatCellFragment, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f95848f = flightsSeatCellFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C26355h0.this.new f(this.f95848f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f95846d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C26355h0.this._showExitRowDialogData;
                Pair pair = new Pair(Boxing.m123673e(System.currentTimeMillis()), this.f95848f.getExitRowDialog().getFlightsDialogFragment().getDialogId().name());
                this.f95846d = 1;
                if (interfaceC5597e0.emit(pair, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsViewModelImpl$updateJourneyRouteIndex$1", m123675f = "SeatDetailsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: f42.h0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95849d;

        /* renamed from: f */
        public final /* synthetic */ int f95851f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i14, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f95851f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C26355h0.this.new g(this.f95851f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<SeatSelectionDetails> listM123527n;
            RouteLevelState routeLevelState;
            String text;
            RouteLevelState routeLevelState2;
            RouteLevelState routeLevelState3;
            C23268a.m68194g();
            if (this.f95849d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<RouteLevelState> listM78377b = C26355h0.this._seatMapSelectionState.m78377b();
            List<SeatSelectionDetails> listM123527n2 = null;
            if (listM78377b != null && (routeLevelState3 = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, C26355h0.this.mo78295F3())) != null) {
                routeLevelState3.m78284f(null);
            }
            InterfaceC5597e0 interfaceC5597e0 = C26355h0.this._seatConfirmedDetails;
            List<RouteLevelState> listM78377b2 = C26355h0.this._seatMapSelectionState.m78377b();
            if (listM78377b2 == null || (routeLevelState2 = (RouteLevelState) CollectionsKt.m123365x0(listM78377b2, C26355h0.this.mo78295F3())) == null || (listM123527n = routeLevelState2.m78280b()) == null) {
                listM123527n = C41063f.m123527n();
            }
            interfaceC5597e0.setValue(listM123527n);
            int i14 = this.f95851f;
            if (i14 >= 0) {
                List<RouteLevelState> listM78377b3 = C26355h0.this._seatMapSelectionState.m78377b();
                if (i14 < (listM78377b3 != null ? listM78377b3.size() : 0)) {
                    C26355h0.this._seatMapSelectionState.m78378c(this.f95851f);
                    EGDSLocalizedTextFragment eGDSLocalizedTextFragmentM78338f4 = C26355h0.this.m78338f4(EnumC7510j.f38777f);
                    if (eGDSLocalizedTextFragmentM78338f4 != null && (text = eGDSLocalizedTextFragmentM78338f4.getText()) != null) {
                        if (text.length() <= 0) {
                            text = null;
                        }
                        if (text != null) {
                            C26355h0.this._showToastData.setValue(new Pair(Boxing.m123673e(System.currentTimeMillis()), new SeatSelectionToastData(text, text)));
                        }
                    }
                }
            }
            C26355h0.this.m78331k4();
            InterfaceC5597e0 interfaceC5597e02 = C26355h0.this._seatConfirmedDetails;
            List<RouteLevelState> listM78377b4 = C26355h0.this._seatMapSelectionState.m78377b();
            if (listM78377b4 != null && (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b4, C26355h0.this.mo78295F3())) != null) {
                listM123527n2 = routeLevelState.m78280b();
            }
            if (listM123527n2 == null) {
                listM123527n2 = C41063f.m123527n();
            }
            interfaceC5597e02.setValue(listM123527n2);
            C26355h0.this._showSeatSelectionFooter.setValue(Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.presentation.SeatDetailsViewModelImpl$updateTravelerIndex$1", m123675f = "SeatDetailsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: f42.h0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95852d;

        /* renamed from: f */
        public final /* synthetic */ int f95854f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i14, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f95854f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C26355h0.this.new h(this.f95854f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RouteLevelState routeLevelState;
            RouteLevelState routeLevelState2;
            C23268a.m68194g();
            if (this.f95852d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<RouteLevelState> listM78377b = C26355h0.this._seatMapSelectionState.m78377b();
            List<SeatSelectionDetails> listM123527n = null;
            if (listM78377b != null && (routeLevelState2 = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, C26355h0.this.mo78295F3())) != null) {
                int i14 = this.f95854f;
                if (i14 >= 0 && i14 < routeLevelState2.getTotalTravelerCount()) {
                    routeLevelState2.m78286h(i14);
                }
                routeLevelState2.m78284f(null);
            }
            C26355h0.this.m78331k4();
            InterfaceC5597e0 interfaceC5597e0 = C26355h0.this._seatConfirmedDetails;
            List<RouteLevelState> listM78377b2 = C26355h0.this._seatMapSelectionState.m78377b();
            if (listM78377b2 != null && (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b2, C26355h0.this.mo78295F3())) != null) {
                listM123527n = routeLevelState.m78280b();
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            interfaceC5597e0.setValue(listM123527n);
            C26355h0.this._showSeatSelectionFooter.setValue(Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C26355h0(@NotNull C23943b seatDetailsUseCase) {
        Intrinsics.checkNotNullParameter(seatDetailsUseCase, "seatDetailsUseCase");
        this.seatDetailsUseCase = seatDetailsUseCase;
        InterfaceC5597e0<List<SeatSelectionDetails>> interfaceC5597e0M25784a = C5629u0.m25784a(new ArrayList());
        this._seatConfirmedDetails = interfaceC5597e0M25784a;
        this.seatConfirmedDetails = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<Integer> interfaceC5597e0M25784a2 = C5629u0.m25784a(0);
        this._selectedRouteIndex = interfaceC5597e0M25784a2;
        this.selectedRouteIndex = C5608k.m25678b(interfaceC5597e0M25784a2);
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(bool);
        this._animationChangeRequired = interfaceC5597e0M25784a3;
        this.animationChangeRequired = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<Integer> interfaceC5597e0M25784a4 = C5629u0.m25784a(0);
        this._selectedTravelerIndex = interfaceC5597e0M25784a4;
        this.selectedTravelerIndex = C5608k.m25678b(interfaceC5597e0M25784a4);
        InterfaceC5597e0<AbstractC26351f0> interfaceC5597e0M25784a5 = C5629u0.m25784a(AbstractC26351f0.b.f95777a);
        this._seatDetailsUiState = interfaceC5597e0M25784a5;
        this.seatDetailsUiState = C5608k.m25678b(interfaceC5597e0M25784a5);
        InterfaceC5597e0<Pair<Long, SeatSelectionToastData>> interfaceC5597e0M25784a6 = C5629u0.m25784a(new Pair(Long.valueOf(System.currentTimeMillis()), null));
        this._showToastData = interfaceC5597e0M25784a6;
        this.showToastData = C5608k.m25678b(interfaceC5597e0M25784a6);
        InterfaceC5597e0<SelectedSeatState> interfaceC5597e0M25784a7 = C5629u0.m25784a(null);
        this._currentSelectedSeat = interfaceC5597e0M25784a7;
        this.currentSelectedSeat = C5608k.m25678b(interfaceC5597e0M25784a7);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a8 = C5629u0.m25784a(bool);
        this._allowMoveToUnselection = interfaceC5597e0M25784a8;
        this.allowMoveToUnselection = C5608k.m25678b(interfaceC5597e0M25784a8);
        InterfaceC5597e0<FlightsSeatCellFragment> interfaceC5597e0M25784a9 = C5629u0.m25784a(null);
        this._exitRowDialogData = interfaceC5597e0M25784a9;
        this.exitRowDialogData = C5608k.m25678b(interfaceC5597e0M25784a9);
        InterfaceC5597e0<Pair<Long, String>> interfaceC5597e0M25784a10 = C5629u0.m25784a(new Pair(Long.valueOf(System.currentTimeMillis()), null));
        this._showExitRowDialogData = interfaceC5597e0M25784a10;
        this.showExitRowDialogData = C5608k.m25678b(interfaceC5597e0M25784a10);
        this.seatMapToast = new LinkedHashMap();
        this._seatMapSelectionState = new SeatMapSelectionState(0, null, 3, null);
        InterfaceC5597e0<AbstractC26344c> interfaceC5597e0M25784a11 = C5629u0.m25784a(AbstractC26344c.b.f95760a);
        this._seatCellDetailsLoadingUiState = interfaceC5597e0M25784a11;
        this.seatCellDetailsLoadingUiState = C5608k.m25678b(interfaceC5597e0M25784a11);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a12 = C5629u0.m25784a(bool);
        this._showSeatSelectionFooter = interfaceC5597e0M25784a12;
        this.showSeatSelectionFooter = C5608k.m25678b(interfaceC5597e0M25784a12);
        this.ancillaryCriteriaInput = new FlightsInfoSiteAncillaryInput(new FlightsAncillaryCriteriaInput(null, null, null, null, p01.f197417j, null, null, "", null, 367, null), null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k4 */
    public final void m78331k4() {
        RouteLevelState routeLevelState;
        RouteLevelState routeLevelState2;
        this._selectedRouteIndex.setValue(Integer.valueOf(this._seatMapSelectionState.getCurrentLegIndex()));
        InterfaceC5597e0<Integer> interfaceC5597e0 = this._selectedTravelerIndex;
        List<RouteLevelState> listM78377b = this._seatMapSelectionState.m78377b();
        interfaceC5597e0.setValue(Integer.valueOf((listM78377b == null || (routeLevelState2 = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, mo78295F3())) == null) ? 0 : routeLevelState2.getSelectedTabIndex()));
        InterfaceC5597e0<SelectedSeatState> interfaceC5597e02 = this._currentSelectedSeat;
        List<RouteLevelState> listM78377b2 = this._seatMapSelectionState.m78377b();
        interfaceC5597e02.setValue((listM78377b2 == null || (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b2, mo78295F3())) == null) ? null : routeLevelState.getCurrentSelectedSeat());
    }

    @Override // f42.AbstractC26353g0
    /* renamed from: A3 */
    public void mo78290A3(@NotNull String journeyContinuationId, String selectedOfferToken, @NotNull String tripType) {
        String journeyContinuationId2 = journeyContinuationId;
        Intrinsics.checkNotNullParameter(journeyContinuationId2, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        if (this.journeyContinuationId == null || !Intrinsics.m123810e(selectedOfferToken, this.selectedOfferToken)) {
            this.tripType = tripType;
            this.journeyContinuationId = journeyContinuationId2;
            this.selectedOfferToken = selectedOfferToken;
            FlightsInfoSiteAncillaryInput flightsInfoSiteAncillaryInput = this.ancillaryCriteriaInput;
            if (journeyContinuationId2 == null) {
                Intrinsics.m123828w("journeyContinuationId");
                journeyContinuationId2 = null;
            }
            String str = journeyContinuationId2;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            this.ancillaryCriteriaInput = FlightsInfoSiteAncillaryInput.m86000b(flightsInfoSiteAncillaryInput, new FlightsAncillaryCriteriaInput(null, companion.m146519c(this.ancillaryId), null, null, p01.f197417j, null, null, str, companion.m146519c(this.selectedOfferToken), 109, null), null, null, 6, null);
        }
    }

    @Override // f42.AbstractC26353g0
    /* renamed from: B3 */
    public boolean mo78291B3() {
        RouteLevelState routeLevelState;
        List<RouteLevelState> listM78377b = this._seatMapSelectionState.m78377b();
        return (listM78377b == null || (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, mo78295F3())) == null || !routeLevelState.getIsCabinSuccess()) ? false : true;
    }

    @Override // f42.AbstractC26353g0
    /* renamed from: C3 */
    public void mo78292C3(@NotNull InterfaceC74590v tracking, @NotNull Function1<? super AbstractC81561a, Unit> viewState) {
        RouteLevelState routeLevelState;
        FlightsSeatCellFragment selectedSeatInfo;
        FlightsSeatCellFragment selectedSeatInfo2;
        FlightsSeatCellFragment.Info info;
        FlightsSeatInfoFragment flightsSeatInfoFragment;
        FlightsSeatCellFragment selectedSeatInfo3;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        List<RouteLevelState> listM78377b = this._seatMapSelectionState.m78377b();
        if (listM78377b == null || (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, mo78295F3())) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.previousSeatConfirmedDetails = routeLevelState.m78280b();
        List<SeatSelectionDetails> listM78280b = routeLevelState.m78280b();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM78280b, 10));
        for (SeatSelectionDetails seatSelectionDetails : listM78280b) {
            if (seatSelectionDetails.getTravelerIndex() != routeLevelState.getSelectedTabIndex() + 1) {
                arrayList.add(seatSelectionDetails);
            }
            arrayList2.add(Unit.f159932a);
        }
        int selectedTabIndex = routeLevelState.getSelectedTabIndex() + 1;
        SelectedSeatState currentSelectedSeat = routeLevelState.getCurrentSelectedSeat();
        String id4 = null;
        String name = (currentSelectedSeat == null || (selectedSeatInfo3 = currentSelectedSeat.getSelectedSeatInfo()) == null) ? null : selectedSeatInfo3.getName();
        SelectedSeatState currentSelectedSeat2 = routeLevelState.getCurrentSelectedSeat();
        String ancillaryToken = (currentSelectedSeat2 == null || (selectedSeatInfo2 = currentSelectedSeat2.getSelectedSeatInfo()) == null || (info = selectedSeatInfo2.getInfo()) == null || (flightsSeatInfoFragment = info.getFlightsSeatInfoFragment()) == null) ? null : flightsSeatInfoFragment.getAncillaryToken();
        SelectedSeatState currentSelectedSeat3 = routeLevelState.getCurrentSelectedSeat();
        if (currentSelectedSeat3 != null && (selectedSeatInfo = currentSelectedSeat3.getSelectedSeatInfo()) != null) {
            id4 = selectedSeatInfo.getId();
        }
        arrayList.add(new SeatSelectionDetails(selectedTabIndex, null, name, id4, ancillaryToken, 2, null));
        routeLevelState.m78285g(arrayList);
        m78341i4(EnumC78746l0.f323186d, tracking, viewState);
    }

    @Override // f42.AbstractC26353g0
    /* renamed from: D3 */
    public void mo78293D3(@NotNull InterfaceC74590v tracking, @NotNull Function1<? super AbstractC81561a, Unit> viewState) {
        RouteLevelState routeLevelState;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        List<RouteLevelState> listM78377b = this._seatMapSelectionState.m78377b();
        if (listM78377b != null && (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, mo78295F3())) != null) {
            this.previousSeatConfirmedDetails = routeLevelState.m78280b();
            ArrayList arrayList = new ArrayList();
            List<SeatSelectionDetails> listM78280b = routeLevelState.m78280b();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM78280b, 10));
            for (SeatSelectionDetails seatSelectionDetails : listM78280b) {
                if (seatSelectionDetails.getTravelerIndex() != routeLevelState.getSelectedTabIndex() + 1) {
                    arrayList.add(seatSelectionDetails);
                }
                arrayList2.add(Unit.f159932a);
            }
            routeLevelState.m78285g(arrayList);
            routeLevelState.m78284f(null);
        }
        m78341i4(EnumC78746l0.f323187e, tracking, viewState);
    }

    @Override // f42.AbstractC26353g0
    /* renamed from: E3 */
    public void mo78294E3() {
        m78337e4();
    }

    @Override // f42.AbstractC26353g0
    /* renamed from: F3 */
    public int mo78295F3() {
        return this._seatMapSelectionState.getCurrentLegIndex();
    }

    @Override // f42.AbstractC26353g0
    /* renamed from: G3 */
    public void mo78296G3(@NotNull FlightsSeatCellFragment seatCellFragment) {
        RouteLevelState routeLevelState;
        RouteLevelState routeLevelState2;
        String name;
        Intrinsics.checkNotNullParameter(seatCellFragment, "seatCellFragment");
        SelectedSeatState value = this._currentSelectedSeat.getValue();
        FlightsSeatCellFragment selectedSeatInfo = value != null ? value.getSelectedSeatInfo() : null;
        String name2 = (Intrinsics.m123810e(selectedSeatInfo != null ? selectedSeatInfo.getName() : null, seatCellFragment.getName()) || (name = seatCellFragment.getName()) == null || name.length() == 0) ? "" : seatCellFragment.getName();
        SelectedSeatState selectedSeatState = new SelectedSeatState(seatCellFragment, (name2 == null || name2.length() == 0) ? EnumC78746l0.f323187e : EnumC78746l0.f323186d, false);
        int i14 = a.f95823b[selectedSeatState.getActionState().ordinal()];
        if (i14 == 1) {
            SelectedSeatState selectedSeatStateM78333a4 = m78333a4(selectedSeatState);
            List<RouteLevelState> listM78377b = this._seatMapSelectionState.m78377b();
            if (listM78377b != null && (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, mo78295F3())) != null) {
                routeLevelState.m78284f(selectedSeatStateM78333a4);
            }
            if (seatCellFragment.getExitRowDialog() == null || selectedSeatStateM78333a4.getConfirmed()) {
                this._showSeatSelectionFooter.setValue(Boolean.TRUE);
            } else {
                this._exitRowDialogData.setValue(seatCellFragment);
                C84086k.m264625d(C4089e1.m18680a(this), null, null, new f(seatCellFragment, null), 3, null);
                this._showSeatSelectionFooter.setValue(Boolean.FALSE);
            }
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            List<RouteLevelState> listM78377b2 = this._seatMapSelectionState.m78377b();
            if (listM78377b2 != null && (routeLevelState2 = (RouteLevelState) CollectionsKt.m123365x0(listM78377b2, mo78295F3())) != null) {
                routeLevelState2.m78284f(null);
            }
            this._showSeatSelectionFooter.setValue(Boolean.FALSE);
        }
        m78331k4();
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: H3 */
    public InterfaceC84046b2 mo78297H3(int legIndex) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new g(legIndex, null), 3, null);
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: I3 */
    public InterfaceC84046b2 mo78298I3(int tabIndex) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new h(tabIndex, null), 3, null);
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: K1 */
    public InterfaceC5625s0<List<SeatSelectionDetails>> mo78299K1() {
        return this.seatConfirmedDetails;
    }

    /* renamed from: P2 */
    public void m78332P2() {
        this._selectedRouteIndex.setValue(0);
        this._selectedTravelerIndex.setValue(0);
        this._currentSelectedSeat.setValue(null);
        this._seatConfirmedDetails.setValue(new ArrayList());
        this._seatMapSelectionState = new SeatMapSelectionState(0, null, 3, null);
    }

    @Override // f42.AbstractC26353g0
    /* renamed from: S1 */
    public void mo78300S1() {
        this._showToastData.setValue(new Pair<>(Long.valueOf(System.currentTimeMillis()), null));
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: Z0 */
    public InterfaceC5625s0<Boolean> mo78301Z0() {
        return this.animationChangeRequired;
    }

    /* renamed from: a4 */
    public final SelectedSeatState m78333a4(SelectedSeatState seatState) {
        Object obj;
        Iterator<T> it = this._seatConfirmedDetails.getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String name = ((SeatSelectionDetails) next).getName();
            FlightsSeatCellFragment selectedSeatInfo = seatState.getSelectedSeatInfo();
            if (Intrinsics.m123810e(name, selectedSeatInfo != null ? selectedSeatInfo.getName() : null)) {
                obj = next;
                break;
            }
        }
        if (((SeatSelectionDetails) obj) == null) {
            return seatState;
        }
        mo78298I3(r2.getTravelerIndex() - 1);
        return SelectedSeatState.m78384b(seatState, null, null, true, 3, null);
    }

    /* renamed from: b4 */
    public void m78334b4(boolean shouldAnimate) {
        this._animationChangeRequired.setValue(Boolean.valueOf(shouldAnimate));
    }

    @NotNull
    /* renamed from: c4, reason: from getter */
    public final FlightsInfoSiteAncillaryInput getAncillaryCriteriaInput() {
        return this.ancillaryCriteriaInput;
    }

    /* renamed from: d4 */
    public final FlightsDetailAncillaryUpdateCriteriaInput m78336d4() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.a aVarM146517a = companion.m146517a();
        String str = this.selectedOfferToken;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        List listM123527n = C41063f.m123527n();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(C26340a.m78272a(this._seatMapSelectionState));
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(p01.f197417j);
        String str3 = this.journeyContinuationId;
        if (str3 == null) {
            Intrinsics.m123828w("journeyContinuationId");
            str3 = null;
        }
        return new FlightsDetailAncillaryUpdateCriteriaInput(listM123527n, abstractC46506w0M146519c, aVarM146517a, abstractC46506w0M146519c2, null, null, str3, str2, 48, null);
    }

    /* renamed from: e4 */
    public final void m78337e4() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(null), 3, null);
    }

    /* renamed from: f4 */
    public final EGDSLocalizedTextFragment m78338f4(EnumC7510j toastTypes) {
        int i14 = a.f95822a[toastTypes.ordinal()];
        if (i14 == 1) {
            List<EGDSLocalizedTextFragment> list = this.seatMapToast.get(EnumC7510j.f38775d);
            if (list != null) {
                return (EGDSLocalizedTextFragment) CollectionsKt.m123365x0(list, 0);
            }
            return null;
        }
        if (i14 == 2) {
            List<EGDSLocalizedTextFragment> list2 = this.seatMapToast.get(EnumC7510j.f38776e);
            if (list2 != null) {
                return (EGDSLocalizedTextFragment) CollectionsKt.m123365x0(list2, 0);
            }
            return null;
        }
        if (i14 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        List<EGDSLocalizedTextFragment> list3 = this.seatMapToast.get(EnumC7510j.f38777f);
        if (list3 != null) {
            return (EGDSLocalizedTextFragment) CollectionsKt.m123365x0(list3, mo78295F3());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [c42.i] */
    /* renamed from: g4 */
    public final void m78339g4(EnumC78746l0 seatAction, String toastMessage) {
        List<SeatSelectionDetails> listM123527n;
        RouteLevelState routeLevelState;
        SeatSelectionToastData seatSelectionToastData;
        RouteLevelState routeLevelState2;
        RouteLevelState routeLevelState3;
        InterfaceC5597e0<List<SeatSelectionDetails>> interfaceC5597e0 = this._seatConfirmedDetails;
        List<RouteLevelState> listM78377b = this._seatMapSelectionState.m78377b();
        if (listM78377b == null || (routeLevelState3 = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, mo78295F3())) == null || (listM123527n = routeLevelState3.m78280b()) == null) {
            listM123527n = C41063f.m123527n();
        }
        interfaceC5597e0.setValue(listM123527n);
        int i14 = a.f95823b[seatAction.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            List<RouteLevelState> listM78377b2 = this._seatMapSelectionState.m78377b();
            if (listM78377b2 != null && (routeLevelState2 = (RouteLevelState) CollectionsKt.m123365x0(listM78377b2, mo78295F3())) != null) {
                this.previousSeatConfirmedDetails = routeLevelState2.m78280b();
                ArrayList arrayList = new ArrayList();
                List<SeatSelectionDetails> listM78280b = routeLevelState2.m78280b();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM78280b, 10));
                for (SeatSelectionDetails seatSelectionDetails : listM78280b) {
                    if (seatSelectionDetails.getTravelerIndex() != routeLevelState2.getSelectedTabIndex() + 1) {
                        arrayList.add(seatSelectionDetails);
                    }
                    arrayList2.add(Unit.f159932a);
                }
                routeLevelState2.m78285g(arrayList);
                routeLevelState2.m78284f(null);
            }
            m78331k4();
            return;
        }
        List<RouteLevelState> listM78377b3 = this._seatMapSelectionState.m78377b();
        if (listM78377b3 == null || (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b3, mo78295F3())) == null) {
            return;
        }
        if (routeLevelState.getTotalTravelerCount() != routeLevelState.getSelectedTabIndex() + 1) {
            mo78298I3(routeLevelState.getSelectedTabIndex() + 1);
            InterfaceC5597e0<Pair<Long, SeatSelectionToastData>> interfaceC5597e02 = this._showToastData;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (toastMessage != null) {
                SeatAutoProgressionAccessibilityMessages seatAutoProgressionAccessibilityMessages = this.seatAccessibilityMessages;
                seatSelectionToastData = new SeatSelectionToastData(toastMessage, toastMessage + " " + (seatAutoProgressionAccessibilityMessages != null ? seatAutoProgressionAccessibilityMessages.getAutoProgressionTravelerMessage() : null));
            } else {
                seatSelectionToastData = null;
            }
            interfaceC5597e02.setValue(new Pair<>(lValueOf, seatSelectionToastData));
            routeLevelState.m78284f(null);
            return;
        }
        m78340h4();
        m78334b4(true);
        EGDSLocalizedTextFragment eGDSLocalizedTextFragmentM78338f4 = m78338f4(EnumC7510j.f38777f);
        String text = eGDSLocalizedTextFragmentM78338f4 != null ? eGDSLocalizedTextFragmentM78338f4.getText() : null;
        if (text != null) {
            text.length();
        }
        InterfaceC5597e0<Pair<Long, SeatSelectionToastData>> interfaceC5597e03 = this._showToastData;
        Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
        if (toastMessage != null) {
            SeatAutoProgressionAccessibilityMessages seatAutoProgressionAccessibilityMessages2 = this.seatAccessibilityMessages;
            seatSelectionToastData = new SeatSelectionToastData(toastMessage, toastMessage + " " + (seatAutoProgressionAccessibilityMessages2 != null ? seatAutoProgressionAccessibilityMessages2.getAutoProgressionJourneyMessage() : null));
        }
        interfaceC5597e03.setValue(new Pair<>(lValueOf2, seatSelectionToastData));
    }

    @Override // f42.AbstractC26353g0
    public ShoppingContextInput getShoppingContext() {
        return this.shoppingContext;
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    public String getTripType() {
        String str = this.tripType;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("tripType");
        return null;
    }

    /* renamed from: h4 */
    public final void m78340h4() {
        mo78297H3(mo78295F3() + 1);
    }

    /* renamed from: i4 */
    public final void m78341i4(EnumC78746l0 seatAction, InterfaceC74590v tracking, Function1<? super AbstractC81561a, Unit> viewState) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(seatAction, viewState, tracking, null), 3, null);
    }

    /* renamed from: j4 */
    public void m78342j4() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(null), 3, null);
    }

    /* renamed from: l4 */
    public final void m78343l4(AbstractC7505e dataModel) {
        String text;
        RouteLevelState routeLevelState;
        if (dataModel instanceof AbstractC7505e.SeatDetailsModel) {
            AbstractC7505e.SeatDetailsModel seatDetailsModel = (AbstractC7505e.SeatDetailsModel) dataModel;
            this._seatMapSelectionState = C26340a.m78274c(seatDetailsModel);
            String offerToken = seatDetailsModel.getOfferToken();
            if (offerToken == null || offerToken.length() == 0) {
                offerToken = null;
            }
            this.selectedOfferToken = offerToken;
            this.seatMapToast = seatDetailsModel.m31434j();
            this.seatAccessibilityMessages = seatDetailsModel.getSeatAccessibilityMessages();
            m78331k4();
            InterfaceC5597e0<List<SeatSelectionDetails>> interfaceC5597e0 = this._seatConfirmedDetails;
            List<RouteLevelState> listM78377b = this._seatMapSelectionState.m78377b();
            List<SeatSelectionDetails> listM78280b = (listM78377b == null || (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, mo78295F3())) == null) ? null : routeLevelState.m78280b();
            if (listM78280b == null) {
                listM78280b = C41063f.m123527n();
            }
            interfaceC5597e0.setValue(listM78280b);
            EGDSLocalizedTextFragment eGDSLocalizedTextFragmentM78338f4 = m78338f4(EnumC7510j.f38777f);
            if (eGDSLocalizedTextFragmentM78338f4 == null || (text = eGDSLocalizedTextFragmentM78338f4.getText()) == null) {
                return;
            }
            String str = text.length() > 0 ? text : null;
            if (str != null) {
                this._showToastData.setValue(new Pair<>(Long.valueOf(System.currentTimeMillis()), new SeatSelectionToastData(str, str)));
            }
        }
    }

    @Override // f42.AbstractC26353g0
    /* renamed from: o3 */
    public void mo78302o3(@NotNull String journeyContinuationId, String selectedOfferToken, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        if ((this._seatDetailsUiState.getValue() instanceof AbstractC26351f0.b) || (this._seatDetailsUiState.getValue() instanceof AbstractC26351f0.Error)) {
            mo78290A3(journeyContinuationId, selectedOfferToken, tripType);
            m78337e4();
        }
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: p3 */
    public FlightsAncillaryCriteriaInput mo78303p3() {
        String str;
        FlightsSeatCellFragment selectedSeatInfo;
        FlightsSeatCellFragment.Info info;
        FlightsSeatInfoFragment flightsSeatInfoFragment;
        RouteLevelState routeLevelState;
        List<RouteLevelState> listM78377b = this._seatMapSelectionState.m78377b();
        SelectedSeatState currentSelectedSeat = (listM78377b == null || (routeLevelState = (RouteLevelState) CollectionsKt.m123365x0(listM78377b, mo78295F3())) == null) ? null : routeLevelState.getCurrentSelectedSeat();
        String ancillaryToken = (currentSelectedSeat == null || (selectedSeatInfo = currentSelectedSeat.getSelectedSeatInfo()) == null || (info = selectedSeatInfo.getInfo()) == null || (flightsSeatInfoFragment = info.getFlightsSeatInfoFragment()) == null) ? null : flightsSeatInfoFragment.getAncillaryToken();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(this.selectedOfferToken);
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(ancillaryToken != null ? new AncillaryContentInput(ancillaryToken) : null);
        p01 p01Var = p01.f197417j;
        String str2 = this.journeyContinuationId;
        if (str2 == null) {
            Intrinsics.m123828w("journeyContinuationId");
            str = null;
        } else {
            str = str2;
        }
        return new FlightsAncillaryCriteriaInput(abstractC46506w0M146519c2, null, null, null, p01Var, null, null, str, abstractC46506w0M146519c, 110, null);
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: q3 */
    public InterfaceC5625s0<SelectedSeatState> mo78304q3() {
        return this.currentSelectedSeat;
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: r3 */
    public InterfaceC5625s0<FlightsSeatCellFragment> mo78305r3() {
        return this.exitRowDialogData;
    }

    @Override // f42.AbstractC26353g0
    /* renamed from: s3 */
    public void mo78306s3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: t3 */
    public InterfaceC5625s0<AbstractC26344c> mo78307t3() {
        return this.seatCellDetailsLoadingUiState;
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: u3 */
    public InterfaceC5625s0<AbstractC26351f0> mo78308u3() {
        return this.seatDetailsUiState;
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: v3 */
    public InterfaceC5625s0<Integer> mo78309v3() {
        return this.selectedRouteIndex;
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: w3 */
    public InterfaceC5625s0<Integer> mo78310w3() {
        return this.selectedTravelerIndex;
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: x3 */
    public InterfaceC5625s0<Pair<Long, String>> mo78311x3() {
        return this.showExitRowDialogData;
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: y3 */
    public InterfaceC5625s0<Boolean> mo78312y3() {
        return this.showSeatSelectionFooter;
    }

    @Override // f42.AbstractC26353g0
    @NotNull
    /* renamed from: z3 */
    public InterfaceC5625s0<Pair<Long, SeatSelectionToastData>> mo78313z3() {
        return this.showToastData;
    }
}
