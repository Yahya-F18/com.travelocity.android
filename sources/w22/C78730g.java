package w22;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import android.annotation.SuppressLint;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import as.EGDSLocalizedTextFragment;
import as.FlightsJourneySeatContentFragment;
import as.FlightsSeatCellFragment;
import as.FlightsSeatInfoFragment;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AncillaryContentInput;
import md0.EnumC51946zk;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.ShoppingContextInput;
import md0.gb1;
import md0.p01;
import o22.AbstractC56850a;
import org.jetbrains.annotations.NotNull;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import p786yr.FlightsAncillarySeatsUpdateMutation;
import p786yr.SeatFooterOnSelectionQuery;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import uz2.AbstractC76863d;
import w22.AbstractC78741j1;
import x22.C81476a;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: FlightSeatMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0015\u0010\u0004J\u0087\u0001\u0010-\u001a\u00020\u00052\n\u0010\u0018\u001a\u00060\u0016j\u0002`\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\u0004\u0018\u0001`\u001c2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001ej\u0004\u0018\u0001` 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020&2\u000e\u0010*\u001a\n\u0018\u00010(j\u0004\u0018\u0001`)2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J+\u00105\u001a\u00020\u00052\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001012\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00109\u001a\u0004\u0018\u00010\u000b2\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020;2\u0006\u0010<\u001a\u00020;H\u0001¢\u0006\u0004\b=\u0010>J'\u0010C\u001a\u00020\u000e2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001b0?2\b\u0010B\u001a\u0004\u0018\u00010AH\u0000¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\tH\u0001¢\u0006\u0004\bE\u0010FJ\u0015\u0010I\u001a\b\u0012\u0004\u0012\u00020H0GH\u0001¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\b\u0012\u0004\u0012\u00020K0GH\u0001¢\u0006\u0004\bL\u0010JJ\u0017\u0010O\u001a\u00020\u00052\u0006\u0010N\u001a\u00020MH\u0001¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00052\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bS\u0010PJ\u000f\u0010T\u001a\u00020\u000eH\u0016¢\u0006\u0004\bT\u0010\u0004J1\u0010Y\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020U2\u0018\u0010X\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0W\u0012\u0004\u0012\u00020\u000e0VH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u000eH\u0000¢\u0006\u0004\b[\u0010\u0004J\u0017\u0010\\\u001a\u00020\u00052\u0006\u0010N\u001a\u00020UH\u0016¢\u0006\u0004\b\\\u0010]J\u001d\u0010`\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020_\u0018\u00010?0^H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\u000e2\u0006\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bf\u0010\u0004J\u000f\u0010g\u001a\u00020HH\u0016¢\u0006\u0004\bg\u0010hJ\u0011\u0010i\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\bi\u0010jR\u0016\u0010n\u001a\u00020k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR$\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010x\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bu\u0010p\u001a\u0004\bv\u0010r\"\u0004\bw\u0010tR$\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\u0004\u0018\u0001`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R$\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001ej\u0004\u0018\u0001` 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010\u007fR\u001a\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0^8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0005\b\u008e\u0001\u0010aR\u001e\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020b0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008a\u0001R$\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020b0^8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0091\u0001\u0010\u008d\u0001\u001a\u0005\b\u0092\u0001\u0010aR\u001e\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020\u000b0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008a\u0001R$\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0^8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u008d\u0001\u001a\u0005\b\u0097\u0001\u0010aR\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u008a\u0001R$\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\t0^8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u009b\u0001\u0010\u008d\u0001\u001a\u0005\b\u009c\u0001\u0010aR&\u0010¡\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009f\u00010\u009e\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u008a\u0001R&\u0010£\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020_\u0018\u00010?0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010\u008a\u0001R,\u0010¦\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020_\u0018\u00010?0^8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b¤\u0001\u0010\u008d\u0001\u001a\u0005\b¥\u0001\u0010aR\u001e\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020b0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010\u008a\u0001R \u0010ª\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010;0\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010\u008a\u0001R&\u0010\u00ad\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0^8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b«\u0001\u0010\u008d\u0001\u001a\u0005\b¬\u0001\u0010aR\u001b\u0010°\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R#\u0010³\u0001\u001a\f\u0012\u0005\u0012\u00030\u009f\u0001\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0018\u0010µ\u0001\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bg\u0010´\u0001R$\u0010·\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009f\u00010\u009e\u00010^8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010aR\u001c\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020b0^8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010aR\u001c\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020H0G8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010JR\u001c\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020K0G8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010J¨\u0006¾\u0001"}, m122960d2 = {"Lw22/g;", "Landroidx/lifecycle/d1;", "Lw22/m1;", "<init>", "()V", "Lxv3/b2;", "M3", "()Lxv3/b2;", "Lkotlin/Pair;", "", "unselectedData", "", "O3", "(Lkotlin/Pair;)Ljava/lang/String;", "", "b4", "legIndex", "z0", "(I)Lxv3/b2;", "tabIndex", "J1", "U3", "Lyr/b$n;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/SeatAncillaryLoadedData;", "data", "journeyContinuationId", "La03/n;", "Lyr/d$b;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/FooterVMType;", "seatSelectionViewModel", "La03/e;", "Lyr/c$b;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/BookingVMType;", "bookingViewModel", "Lmd0/zk;", "ancillaryShoppingPath", "Lmd0/v21;", "flightsDetailComponentsCriteriaInput", "Lmd0/gb1;", "flightExperience", "Lro/b$p;", "Lcom/eg/shareduicomponents/flights/ancillary/seats/SeatCellDetailsLoadingData;", "seatCellDetailsLoadingData", "Lmd0/db3;", "shoppingContextInput", "H1", "(Lyr/b$n;Ljava/lang/String;La03/n;La03/e;Lmd0/zk;Lmd0/v21;Lmd0/gb1;Lro/b$p;Lmd0/db3;)Lxv3/b2;", "Las/g3;", "seatItem", "Las/j1$g;", "seatSelectionMessages", "Las/j1$a;", "cabinToastMessages", "m2", "(Las/g3;Las/j1$g;Las/j1$a;)Lxv3/b2;", "Lw22/k1;", "toastAction", "R3", "(Lw22/k1;)Ljava/lang/String;", "Lw22/o1;", "seatState", "L3", "(Lw22/o1;)Lw22/o1;", "Luz2/d;", "state", "Lw22/f0;", "footerOperation", "c4", "(Luz2/d;Lw22/f0;)V", "Y3", "()I", "Lma/w0;", "Lmd0/b01;", "P3", "()Lma/w0;", "Lmd0/u21;", "Q3", "Lyr/d;", "query", "T3", "(Lyr/d;)Lxv3/b2;", "j", "(Lyr/d;)Ljava/lang/String;", "P1", "S1", "Lyr/c;", "Lkotlin/Function1;", "Lkotlin/Function0;", "action", "X1", "(Lyr/c;Lkotlin/jvm/functions/Function1;)V", "S3", "X3", "(Lyr/c;)Lxv3/b2;", "Law3/s0;", "Lo22/a;", "q2", "()Law3/s0;", "", "flag", "h3", "(Z)V", "P2", "D", "()Lmd0/b01;", "getShoppingContext", "()Lmd0/db3;", "Lw22/l1;", "d", "Lw22/l1;", "_seatMapUiState", "e", "Ljava/lang/String;", "getJourneyContinuationId$flights_productionRelease", "()Ljava/lang/String;", "Z3", "(Ljava/lang/String;)V", PhoneLaunchActivity.TAG, "getSelectedOfferToken$flights_productionRelease", "a4", "selectedOfferToken", "g", "La03/n;", "h", "Lmd0/zk;", "i", "Lmd0/db3;", "La03/e;", "k", "Lw22/f0;", "l", "Lmd0/v21;", "Lyr/b$s;", "m", "Lyr/b$s;", "flightsSeatSelectionToastMessages", "Law3/e0;", "n", "Law3/e0;", "_currentLegIndex", "o", "Law3/s0;", "S2", "p", "_animationChangeRequired", "q", "Z0", "animationChangeRequired", "r", "_toastUpdates", "s", "H0", "toastUpdateMessage", "t", "_currentTabIndex", "u", "Y2", "travelerIndex", "", "Lw22/i1;", Defaults.ABLY_VERSION_PARAM, "_seatConfirmedDetails", "w", "_journeySeatFooter", "x", "getJourneySeatFooter$flights_productionRelease", "journeySeatFooter", "y", "_allowMoveToUnselection", "z", "_currentSelectedSeatState", "A", "W2", "currentSelectedSeatState", "B", "Lw22/o1;", "currentSelectedInvoked", "C", "Ljava/util/List;", "previousSeatConfirmedDetails", "Z", "footerStateInitialized", "K1", "seatConfirmedDetails", "N3", "allowMoveToUnselection", "T2", "seatSelectionInputs", "Q0", "seatBookingInputs", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w22.g */
/* loaded from: classes19.dex */
public final class C78730g extends AbstractC4086d1 implements InterfaceC78750m1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<SelectedSeatState> currentSelectedSeatState;

    /* renamed from: B, reason: from kotlin metadata */
    public SelectedSeatState currentSelectedInvoked;

    /* renamed from: C, reason: from kotlin metadata */
    public List<SeatConfirmedDetails> previousSeatConfirmedDetails;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean footerStateInitialized;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public SeatMapUiState _seatMapUiState = new SeatMapUiState(0, null, null, 7, null);

    /* renamed from: e, reason: from kotlin metadata */
    public String journeyContinuationId;

    /* renamed from: f, reason: from kotlin metadata */
    public String selectedOfferToken;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC0087n<SeatFooterOnSelectionQuery.Data> seatSelectionViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    public EnumC51946zk ancillaryShoppingPath;

    /* renamed from: i, reason: from kotlin metadata */
    public ShoppingContextInput shoppingContextInput;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> bookingViewModel;

    /* renamed from: k, reason: from kotlin metadata */
    public EnumC78728f0 footerOperation;

    /* renamed from: l, reason: from kotlin metadata */
    public FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput;

    /* renamed from: m, reason: from kotlin metadata */
    public AndroidSeatMapDetailsLoadedQuery.SeatSelectionToastMessages flightsSeatSelectionToastMessages;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Integer> _currentLegIndex;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Integer> legIndex;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _animationChangeRequired;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> animationChangeRequired;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> _toastUpdates;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<String> toastUpdateMessage;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Integer> _currentTabIndex;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Integer> travelerIndex;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<SeatConfirmedDetails>> _seatConfirmedDetails;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<AbstractC56850a>> _journeySeatFooter;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<AbstractC56850a>> journeySeatFooter;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _allowMoveToUnselection;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<SelectedSeatState> _currentSelectedSeatState;

    /* compiled from: FlightSeatMapViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f323049a;

        static {
            int[] iArr = new int[EnumC78728f0.values().length];
            try {
                iArr[EnumC78728f0.f323017d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78728f0.f323018e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f323049a = iArr;
        }
    }

    /* compiled from: FlightSeatMapViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightSeatMapViewModel$collectSeatUpdation$1", m123675f = "FlightSeatMapViewModel.kt", m123676l = {88}, m123677m = "invokeSuspend")
    /* renamed from: w22.g$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323050d;

        /* compiled from: FlightSeatMapViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w22.g$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C78730g f323052d;

            public a(C78730g c78730g) {
                this.f323052d = c78730g;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<SeatFooterOnSelectionQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f323052d.footerStateInitialized = true;
                C78730g c78730g = this.f323052d;
                c78730g.m247345c4(abstractC76863d, c78730g.footerOperation);
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C78730g.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC5625s0 state;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f323050d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0087n interfaceC0087n = C78730g.this.seatSelectionViewModel;
                if (interfaceC0087n == null || (state = interfaceC0087n.getState()) == null) {
                    return Unit.f159932a;
                }
                a aVar = new a(C78730g.this);
                this.f323050d = 1;
                if (state.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSeatMapViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightSeatMapViewModel$initializeSeatSelectionState$1", m123675f = "FlightSeatMapViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w22.g$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323053d;

        /* renamed from: f */
        public final /* synthetic */ AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded f323055f;

        /* renamed from: g */
        public final /* synthetic */ String f323056g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0087n<SeatFooterOnSelectionQuery.Data> f323057h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> f323058i;

        /* renamed from: j */
        public final /* synthetic */ EnumC51946zk f323059j;

        /* renamed from: k */
        public final /* synthetic */ ShoppingContextInput f323060k;

        /* renamed from: l */
        public final /* synthetic */ FlightsDetailComponentsCriteriaInput f323061l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded, String str, InterfaceC0087n<SeatFooterOnSelectionQuery.Data> interfaceC0087n, InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> interfaceC0078e, EnumC51946zk enumC51946zk, ShoppingContextInput shoppingContextInput, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f323055f = onFlightsSeatAncillaryDetailsLoaded;
            this.f323056g = str;
            this.f323057h = interfaceC0087n;
            this.f323058i = interfaceC0078e;
            this.f323059j = enumC51946zk;
            this.f323060k = shoppingContextInput;
            this.f323061l = flightsDetailComponentsCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C78730g.this.new c(this.f323055f, this.f323056g, this.f323057h, this.f323058i, this.f323059j, this.f323060k, this.f323061l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<SeatConfirmedDetails> listM123527n;
            LegLevelState legLevelState;
            C23268a.m68194g();
            if (this.f323053d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C78730g.this._seatMapUiState = C78753n1.f323197a.m247389i(this.f323055f.getContent(), this.f323055f.getFooter(), this.f323055f.getFlightsExperience());
            C78730g.this.m247343a4(this.f323055f.getOfferIdentifier());
            C78730g.this.flightsSeatSelectionToastMessages = this.f323055f.getSeatSelectionToastMessages();
            C78730g.this.m247342Z3(this.f323056g);
            C78730g.this.seatSelectionViewModel = this.f323057h;
            C78730g.this.bookingViewModel = this.f323058i;
            C78730g.this.ancillaryShoppingPath = this.f323059j;
            C78730g.this.shoppingContextInput = this.f323060k;
            C78730g.this.flightsDetailComponentsCriteriaInput = this.f323061l;
            C78730g.this.m247344b4();
            InterfaceC5597e0 interfaceC5597e0 = C78730g.this._seatConfirmedDetails;
            List<LegLevelState> listM247379b = C78730g.this._seatMapUiState.m247379b();
            if (listM247379b == null || (legLevelState = listM247379b.get(C78730g.this.m247340Y3())) == null || (listM123527n = legLevelState.m247354c()) == null) {
                listM123527n = C41063f.m123527n();
            }
            interfaceC5597e0.setValue(listM123527n);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSeatMapViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightSeatMapViewModel$invokeSeatSelection$1", m123675f = "FlightSeatMapViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w22.g$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323062d;

        /* renamed from: f */
        public final /* synthetic */ SeatFooterOnSelectionQuery f323064f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(SeatFooterOnSelectionQuery seatFooterOnSelectionQuery, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f323064f = seatFooterOnSelectionQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C78730g.this.new d(this.f323064f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LegLevelState legLevelState;
            C23268a.m68194g();
            if (this.f323062d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInputM146515a = C78730g.this.m247326P3().m146515a();
            if (flightsAncillaryCriteriaInputM146515a != null) {
                C78730g c78730g = C78730g.this;
                SeatFooterOnSelectionQuery seatFooterOnSelectionQuery = this.f323064f;
                InterfaceC0087n interfaceC0087n = c78730g.seatSelectionViewModel;
                if (interfaceC0087n != null) {
                    InterfaceC0087n.a.m243a(interfaceC0087n, SeatFooterOnSelectionQuery.m270048b(seatFooterOnSelectionQuery, null, flightsAncillaryCriteriaInputM146515a, AbstractC46506w0.INSTANCE.m146519c(c78730g.shoppingContextInput), 1, null), null, null, false, 14, null);
                }
            }
            List<LegLevelState> listM247379b = C78730g.this._seatMapUiState.m247379b();
            if (listM247379b != null && (legLevelState = listM247379b.get(C78730g.this.m247340Y3())) != null) {
                C78730g.this.currentSelectedInvoked = legLevelState.getCurrentSelectedSeat();
                legLevelState.m247357f(null);
            }
            if (!C78730g.this.footerStateInitialized) {
                C78730g.this.m247321M3();
            }
            C78730g.this.m247344b4();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSeatMapViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightSeatMapViewModel$onSeatButtonClicked$1", m123675f = "FlightSeatMapViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w22.g$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323065d;

        /* renamed from: f */
        public final /* synthetic */ FlightsSeatCellFragment f323067f;

        /* renamed from: g */
        public final /* synthetic */ FlightsJourneySeatContentFragment.SeatSelectionMessages f323068g;

        /* renamed from: h */
        public final /* synthetic */ FlightsJourneySeatContentFragment.CabinToastMessages f323069h;

        /* compiled from: FlightSeatMapViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w22.g$e$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f323070a;

            static {
                int[] iArr = new int[EnumC78746l0.values().length];
                try {
                    iArr[EnumC78746l0.f323186d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f323070a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(FlightsSeatCellFragment flightsSeatCellFragment, FlightsJourneySeatContentFragment.SeatSelectionMessages seatSelectionMessages, FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f323067f = flightsSeatCellFragment;
            this.f323068g = seatSelectionMessages;
            this.f323069h = cabinToastMessages;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C78730g.this.new e(this.f323067f, this.f323068g, this.f323069h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LegLevelState legLevelState;
            LegLevelState legLevelState2;
            String name;
            String name2;
            FlightsSeatCellFragment selectedSeatInfo;
            C23268a.m68194g();
            if (this.f323065d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            SelectedSeatState selectedSeatState = (SelectedSeatState) C78730g.this._currentSelectedSeatState.getValue();
            String str = "";
            if (!Intrinsics.m123810e((selectedSeatState == null || (selectedSeatInfo = selectedSeatState.getSelectedSeatInfo()) == null) ? null : selectedSeatInfo.getName(), this.f323067f.getName()) && (name = this.f323067f.getName()) != null && name.length() != 0 && (name2 = this.f323067f.getName()) != null) {
                str = name2;
            }
            SelectedSeatState selectedSeatState2 = new SelectedSeatState(this.f323067f, str.length() == 0 ? EnumC78746l0.f323187e : EnumC78746l0.f323186d, this.f323068g, this.f323069h, false, 16, null);
            if (a.f323070a[selectedSeatState2.getActionState().ordinal()] == 1) {
                List<LegLevelState> listM247379b = C78730g.this._seatMapUiState.m247379b();
                if (listM247379b != null && (legLevelState2 = listM247379b.get(C78730g.this.m247340Y3())) != null) {
                    legLevelState2.m247357f(C78730g.this.m247320L3(selectedSeatState2));
                }
            } else {
                List<LegLevelState> listM247379b2 = C78730g.this._seatMapUiState.m247379b();
                if (listM247379b2 != null && (legLevelState = listM247379b2.get(C78730g.this.m247340Y3())) != null) {
                    legLevelState.m247357f(null);
                }
            }
            C78730g.this.m247344b4();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSeatMapViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightSeatMapViewModel$saveBooking$1", m123675f = "FlightSeatMapViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w22.g$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323071d;

        /* renamed from: f */
        public final /* synthetic */ FlightsAncillarySeatsUpdateMutation f323073f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(FlightsAncillarySeatsUpdateMutation flightsAncillarySeatsUpdateMutation, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f323073f = flightsAncillarySeatsUpdateMutation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C78730g.this.new f(this.f323073f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC0078e interfaceC0078e;
            C23268a.m68194g();
            if (this.f323071d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightsDetailAncillaryUpdateCriteriaInput flightsDetailAncillaryUpdateCriteriaInputM146515a = C78730g.this.m247328Q3().m146515a();
            if (flightsDetailAncillaryUpdateCriteriaInputM146515a != null) {
                FlightsAncillarySeatsUpdateMutation flightsAncillarySeatsUpdateMutationM270038b = FlightsAncillarySeatsUpdateMutation.m270038b(this.f323073f, null, flightsDetailAncillaryUpdateCriteriaInputM146515a, AbstractC46506w0.INSTANCE.m146519c(C78730g.this.shoppingContextInput), 1, null);
                if (flightsAncillarySeatsUpdateMutationM270038b != null && (interfaceC0078e = C78730g.this.bookingViewModel) != null) {
                    InterfaceC0078e.a.m222a(interfaceC0078e, flightsAncillarySeatsUpdateMutationM270038b, null, 2, null);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSeatMapViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightSeatMapViewModel$unselectSeat$1", m123675f = "FlightSeatMapViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: w22.g$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323074d;

        /* renamed from: f */
        public final /* synthetic */ SeatFooterOnSelectionQuery f323076f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(SeatFooterOnSelectionQuery seatFooterOnSelectionQuery, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f323076f = seatFooterOnSelectionQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C78730g.this.new g(this.f323076f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LegLevelState legLevelState;
            SeatFooterOnSelectionQuery seatFooterOnSelectionQueryM270048b;
            InterfaceC0087n interfaceC0087n;
            C23268a.m68194g();
            if (this.f323074d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<LegLevelState> listM247379b = C78730g.this._seatMapUiState.m247379b();
            if (listM247379b != null && (legLevelState = listM247379b.get(C78730g.this.m247340Y3())) != null) {
                C78730g c78730g = C78730g.this;
                SeatFooterOnSelectionQuery seatFooterOnSelectionQuery = this.f323076f;
                c78730g.previousSeatConfirmedDetails = legLevelState.m247354c();
                ArrayList arrayList = new ArrayList();
                List<SeatConfirmedDetails> listM247354c = legLevelState.m247354c();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM247354c, 10));
                for (SeatConfirmedDetails seatConfirmedDetails : listM247354c) {
                    if (seatConfirmedDetails.getTravelerIndex() != legLevelState.getSelectedTabIndex() + 1) {
                        arrayList.add(seatConfirmedDetails);
                    }
                    arrayList2.add(Unit.f159932a);
                }
                c78730g.footerOperation = EnumC78728f0.f323018e;
                legLevelState.m247359h(arrayList);
                FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInputM146515a = c78730g.m247326P3().m146515a();
                if (flightsAncillaryCriteriaInputM146515a != null && (seatFooterOnSelectionQueryM270048b = SeatFooterOnSelectionQuery.m270048b(seatFooterOnSelectionQuery, null, flightsAncillaryCriteriaInputM146515a, AbstractC46506w0.INSTANCE.m146519c(c78730g.shoppingContextInput), 1, null)) != null && (interfaceC0087n = c78730g.seatSelectionViewModel) != null) {
                    InterfaceC0087n.a.m243a(interfaceC0087n, seatFooterOnSelectionQueryM270048b, null, null, false, 14, null);
                }
                c78730g.currentSelectedInvoked = legLevelState.getCurrentSelectedSeat();
                legLevelState.m247357f(null);
            }
            if (!C78730g.this.footerStateInitialized) {
                C78730g.this.m247321M3();
            }
            C78730g.this.m247344b4();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSeatMapViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightSeatMapViewModel$updateFlightLeg$1", m123675f = "FlightSeatMapViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w22.g$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323077d;

        /* renamed from: e */
        public final /* synthetic */ int f323078e;

        /* renamed from: f */
        public final /* synthetic */ C78730g f323079f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i14, C78730g c78730g, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f323078e = i14;
            this.f323079f = c78730g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f323078e, this.f323079f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<SeatConfirmedDetails> listM123527n;
            LegLevelState legLevelState;
            C23268a.m68194g();
            if (this.f323077d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            int i14 = this.f323078e;
            if (i14 >= 0) {
                List<LegLevelState> listM247379b = this.f323079f._seatMapUiState.m247379b();
                if (i14 < (listM247379b != null ? listM247379b.size() : 0)) {
                    this.f323079f._seatMapUiState.m247380c(this.f323078e);
                }
            }
            this.f323079f.m247344b4();
            InterfaceC5597e0 interfaceC5597e0 = this.f323079f._seatConfirmedDetails;
            List<LegLevelState> listM247379b2 = this.f323079f._seatMapUiState.m247379b();
            if (listM247379b2 == null || (legLevelState = listM247379b2.get(this.f323079f.m247340Y3())) == null || (listM123527n = legLevelState.m247354c()) == null) {
                listM123527n = C41063f.m123527n();
            }
            interfaceC5597e0.setValue(listM123527n);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSeatMapViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightSeatMapViewModel$updateTabIndex$1", m123675f = "FlightSeatMapViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w22.g$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323080d;

        /* renamed from: f */
        public final /* synthetic */ int f323082f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i14, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f323082f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C78730g.this.new i(this.f323082f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<SeatConfirmedDetails> listM123527n;
            LegLevelState legLevelState;
            LegLevelState legLevelState2;
            int i14;
            C23268a.m68194g();
            if (this.f323080d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<LegLevelState> listM247379b = C78730g.this._seatMapUiState.m247379b();
            if (listM247379b != null && (legLevelState2 = listM247379b.get(C78730g.this.m247340Y3())) != null && (i14 = this.f323082f) >= 0 && i14 < legLevelState2.getTotalTravelerCount()) {
                legLevelState2.m247360i(i14);
            }
            C78730g.this.m247344b4();
            InterfaceC5597e0 interfaceC5597e0 = C78730g.this._seatConfirmedDetails;
            List<LegLevelState> listM247379b2 = C78730g.this._seatMapUiState.m247379b();
            if (listM247379b2 == null || (legLevelState = listM247379b2.get(C78730g.this.m247340Y3())) == null || (listM123527n = legLevelState.m247354c()) == null) {
                listM123527n = C41063f.m123527n();
            }
            interfaceC5597e0.setValue(listM123527n);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C78730g() {
        InterfaceC5597e0<Integer> interfaceC5597e0M25784a = C5629u0.m25784a(0);
        this._currentLegIndex = interfaceC5597e0M25784a;
        this.legIndex = C5608k.m25678b(interfaceC5597e0M25784a);
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this._animationChangeRequired = interfaceC5597e0M25784a2;
        this.animationChangeRequired = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<String> interfaceC5597e0M25784a3 = C5629u0.m25784a("");
        this._toastUpdates = interfaceC5597e0M25784a3;
        this.toastUpdateMessage = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<Integer> interfaceC5597e0M25784a4 = C5629u0.m25784a(0);
        this._currentTabIndex = interfaceC5597e0M25784a4;
        this.travelerIndex = C5608k.m25678b(interfaceC5597e0M25784a4);
        this._seatConfirmedDetails = C5629u0.m25784a(new ArrayList());
        InterfaceC5597e0<AbstractC76863d<AbstractC56850a>> interfaceC5597e0M25784a5 = C5629u0.m25784a(null);
        this._journeySeatFooter = interfaceC5597e0M25784a5;
        this.journeySeatFooter = C5608k.m25678b(interfaceC5597e0M25784a5);
        this._allowMoveToUnselection = C5629u0.m25784a(bool);
        InterfaceC5597e0<SelectedSeatState> interfaceC5597e0M25784a6 = C5629u0.m25784a(null);
        this._currentSelectedSeatState = interfaceC5597e0M25784a6;
        this.currentSelectedSeatState = C5608k.m25678b(interfaceC5597e0M25784a6);
    }

    /* renamed from: V3 */
    public static final Unit m247301V3(C78730g c78730g) {
        c78730g.m247332S3();
        return Unit.f159932a;
    }

    /* renamed from: W3 */
    public static final Unit m247302W3(C78730g c78730g, FlightsAncillarySeatsUpdateMutation flightsAncillarySeatsUpdateMutation) {
        c78730g.m247338X3(flightsAncillarySeatsUpdateMutation);
        return Unit.f159932a;
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: D */
    public FlightsAncillaryCriteriaInput mo247315D() {
        FlightsSeatCellFragment selectedSeatInfo;
        FlightsSeatCellFragment.Info info;
        FlightsSeatInfoFragment flightsSeatInfoFragment;
        LegLevelState legLevelState;
        List<LegLevelState> listM247379b = this._seatMapUiState.m247379b();
        SelectedSeatState currentSelectedSeat = (listM247379b == null || (legLevelState = listM247379b.get(m247340Y3())) == null) ? null : legLevelState.getCurrentSelectedSeat();
        String ancillaryToken = (currentSelectedSeat == null || (selectedSeatInfo = currentSelectedSeat.getSelectedSeatInfo()) == null || (info = selectedSeatInfo.getInfo()) == null || (flightsSeatInfoFragment = info.getFlightsSeatInfoFragment()) == null) ? null : flightsSeatInfoFragment.getAncillaryToken();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        String str = this.selectedOfferToken;
        if (str == null) {
            str = "";
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(str);
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(ancillaryToken != null ? new AncillaryContentInput(ancillaryToken) : null);
        p01 p01Var = p01.f197417j;
        String str2 = this.journeyContinuationId;
        return new FlightsAncillaryCriteriaInput(abstractC46506w0M146519c2, null, null, null, p01Var, null, null, str2 == null ? "" : str2, abstractC46506w0M146519c, 110, null);
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: H0 */
    public InterfaceC5625s0<String> mo247316H0() {
        return this.toastUpdateMessage;
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: H1 */
    public InterfaceC84046b2 mo247317H1(@NotNull AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded data, String journeyContinuationId, InterfaceC0087n<SeatFooterOnSelectionQuery.Data> seatSelectionViewModel, InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> bookingViewModel, EnumC51946zk ancillaryShoppingPath, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, @NotNull gb1 flightExperience, AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatCellDetailsLoading seatCellDetailsLoadingData, ShoppingContextInput shoppingContextInput) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(flightExperience, "flightExperience");
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(data, journeyContinuationId, seatSelectionViewModel, bookingViewModel, ancillaryShoppingPath, shoppingContextInput, flightsDetailComponentsCriteriaInput, null), 3, null);
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: J1 */
    public InterfaceC84046b2 mo247318J1(int tabIndex) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new i(tabIndex, null), 3, null);
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: K1 */
    public InterfaceC5625s0<List<SeatConfirmedDetails>> mo247319K1() {
        return this._seatConfirmedDetails;
    }

    @NotNull
    /* renamed from: L3 */
    public final SelectedSeatState m247320L3(@NotNull SelectedSeatState seatState) {
        Object obj;
        Intrinsics.checkNotNullParameter(seatState, "seatState");
        Iterator<T> it = this._seatConfirmedDetails.getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String name = ((SeatConfirmedDetails) next).getName();
            FlightsSeatCellFragment selectedSeatInfo = seatState.getSelectedSeatInfo();
            if (Intrinsics.m123810e(name, selectedSeatInfo != null ? selectedSeatInfo.getName() : null)) {
                obj = next;
                break;
            }
        }
        if (((SeatConfirmedDetails) obj) == null) {
            return seatState;
        }
        mo247318J1(r2.getTravelerIndex() - 1);
        return SelectedSeatState.m247393b(seatState, null, null, null, null, true, 15, null);
    }

    /* renamed from: M3 */
    public final InterfaceC84046b2 m247321M3() {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
    }

    @NotNull
    /* renamed from: N3 */
    public InterfaceC5625s0<Boolean> m247322N3() {
        return C5608k.m25678b(this._allowMoveToUnselection);
    }

    @SuppressLint({"VisibleForTests"})
    /* renamed from: O3 */
    public final String m247323O3(Pair<Integer, Integer> unselectedData) {
        FlightsJourneySeatContentFragment.ContinueSeatSelectionMessage continueSeatSelectionMessage;
        SelectedSeatState selectedSeatState = this.currentSelectedInvoked;
        EGDSLocalizedTextFragment eGDSLocalizedTextFragment = null;
        FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages = selectedSeatState != null ? selectedSeatState.getCabinToastMessages() : null;
        C78753n1 c78753n1 = C78753n1.f323197a;
        String[] strArr = {String.valueOf(unselectedData.m122970e().intValue() + 1), String.valueOf(unselectedData.m122971f().intValue() + 1)};
        if (cabinToastMessages != null && (continueSeatSelectionMessage = cabinToastMessages.getContinueSeatSelectionMessage()) != null) {
            eGDSLocalizedTextFragment = continueSeatSelectionMessage.getEGDSLocalizedTextFragment();
        }
        return c78753n1.m247384d(strArr, eGDSLocalizedTextFragment);
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: P1 */
    public InterfaceC84046b2 mo247324P1(@NotNull SeatFooterOnSelectionQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new g(query, null), 3, null);
    }

    @Override // w22.InterfaceC78750m1
    /* renamed from: P2 */
    public void mo247325P2() {
        List<SeatConfirmedDetails> listM123527n;
        LegLevelState legLevelState;
        LegLevelState legLevelState2;
        List<LegLevelState> listM247379b = this._seatMapUiState.m247379b();
        if (listM247379b != null && (legLevelState2 = listM247379b.get(m247340Y3())) != null) {
            legLevelState2.m247357f(null);
        }
        m247344b4();
        InterfaceC5597e0<List<SeatConfirmedDetails>> interfaceC5597e0 = this._seatConfirmedDetails;
        List<LegLevelState> listM247379b2 = this._seatMapUiState.m247379b();
        if (listM247379b2 == null || (legLevelState = listM247379b2.get(m247340Y3())) == null || (listM123527n = legLevelState.m247354c()) == null) {
            listM123527n = C41063f.m123527n();
        }
        interfaceC5597e0.setValue(listM123527n);
    }

    @NotNull
    /* renamed from: P3 */
    public final AbstractC46506w0<FlightsAncillaryCriteriaInput> m247326P3() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        EnumC51946zk enumC51946zk = this.ancillaryShoppingPath;
        AbstractC46506w0 abstractC46506w0M146517a = enumC51946zk == null ? companion.m146517a() : companion.m146518b(enumC51946zk);
        String str = this.selectedOfferToken;
        if (str == null) {
            str = "";
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(str);
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(C78753n1.f323197a.m247381a(this._seatMapUiState));
        AbstractC46506w0.Present presentM146518b = companion.m146518b(this.flightsDetailComponentsCriteriaInput);
        p01 p01Var = p01.f197417j;
        String str2 = this.journeyContinuationId;
        return companion.m146519c(new FlightsAncillaryCriteriaInput(null, null, abstractC46506w0M146519c2, abstractC46506w0M146517a, p01Var, null, presentM146518b, str2 == null ? "" : str2, abstractC46506w0M146519c, 35, null));
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: Q0 */
    public AbstractC46506w0<FlightsDetailAncillaryUpdateCriteriaInput> mo247327Q0() {
        return C78753n1.f323197a.m247382b();
    }

    @NotNull
    /* renamed from: Q3 */
    public final AbstractC46506w0<FlightsDetailAncillaryUpdateCriteriaInput> m247328Q3() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        EnumC51946zk enumC51946zk = this.ancillaryShoppingPath;
        AbstractC46506w0 abstractC46506w0M146517a = enumC51946zk == null ? companion.m146517a() : companion.m146518b(enumC51946zk);
        String str = this.selectedOfferToken;
        String str2 = str == null ? "" : str;
        List listM123527n = C41063f.m123527n();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(C78753n1.f323197a.m247381a(this._seatMapUiState));
        AbstractC46506w0.Present presentM146518b = companion.m146518b(this.flightsDetailComponentsCriteriaInput);
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(p01.f197417j);
        String str3 = this.journeyContinuationId;
        return companion.m146519c(new FlightsDetailAncillaryUpdateCriteriaInput(listM123527n, abstractC46506w0M146519c, abstractC46506w0M146517a, abstractC46506w0M146519c2, null, presentM146518b, str3 == null ? "" : str3, str2, 16, null));
    }

    /* renamed from: R3 */
    public final String m247329R3(@NotNull EnumC78744k1 toastAction) {
        FlightsSeatCellFragment selectedSeatInfo;
        Intrinsics.checkNotNullParameter(toastAction, "toastAction");
        SelectedSeatState selectedSeatState = this.currentSelectedInvoked;
        String name = null;
        FlightsJourneySeatContentFragment.SeatSelectionMessages seatSelectionMessages = selectedSeatState != null ? selectedSeatState.getSeatSelectionMessages() : null;
        SelectedSeatState selectedSeatState2 = this.currentSelectedInvoked;
        FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages = selectedSeatState2 != null ? selectedSeatState2.getCabinToastMessages() : null;
        if (seatSelectionMessages == null) {
            return null;
        }
        C78753n1 c78753n1 = C78753n1.f323197a;
        SelectedSeatState selectedSeatState3 = this.currentSelectedInvoked;
        if (selectedSeatState3 != null && (selectedSeatInfo = selectedSeatState3.getSelectedSeatInfo()) != null) {
            name = selectedSeatInfo.getName();
        }
        if (name == null) {
            name = "";
        }
        return c78753n1.m247387g(name, this._seatMapUiState, seatSelectionMessages, this.flightsSeatSelectionToastMessages, cabinToastMessages, toastAction);
    }

    @Override // w22.InterfaceC78750m1
    /* renamed from: S1 */
    public void mo247330S1() {
        this._toastUpdates.setValue("");
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: S2 */
    public InterfaceC5625s0<Integer> mo247331S2() {
        return this.legIndex;
    }

    /* renamed from: S3 */
    public final void m247332S3() {
        mo247350z0(m247340Y3() + 1);
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: T2 */
    public AbstractC46506w0<FlightsAncillaryCriteriaInput> mo247333T2() {
        return C78753n1.f323197a.m247383c();
    }

    @NotNull
    /* renamed from: T3 */
    public final InterfaceC84046b2 m247334T3(@NotNull SeatFooterOnSelectionQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(query, null), 3, null);
    }

    /* renamed from: U3 */
    public final void m247335U3() {
        Pair<Integer, Integer> pairM247388h;
        if (this._allowMoveToUnselection.getValue().booleanValue() && (pairM247388h = C78753n1.f323197a.m247388h(this._seatMapUiState)) != null) {
            mo247350z0(pairM247388h.m122970e().intValue());
            mo247318J1(pairM247388h.m122971f().intValue());
            this._toastUpdates.setValue(m247323O3(pairM247388h));
        }
        this._allowMoveToUnselection.setValue(Boolean.FALSE);
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: W2 */
    public InterfaceC5625s0<SelectedSeatState> mo247336W2() {
        return this.currentSelectedSeatState;
    }

    @Override // w22.InterfaceC78750m1
    /* renamed from: X1 */
    public void mo247337X1(@NotNull final FlightsAncillarySeatsUpdateMutation query, @NotNull Function1<? super Function0<Unit>, Unit> action) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(action, "action");
        AbstractC78741j1 abstractC78741j1M247392l = C78753n1.f323197a.m247392l(this._seatMapUiState, m247340Y3());
        if (Intrinsics.m123810e(abstractC78741j1M247392l, AbstractC78741j1.a.f323155a)) {
            m247332S3();
            return;
        }
        if (Intrinsics.m123810e(abstractC78741j1M247392l, AbstractC78741j1.b.f323156a)) {
            m247338X3(query);
        } else if (abstractC78741j1M247392l instanceof AbstractC78741j1.ShowDialog) {
            if (((AbstractC78741j1.ShowDialog) abstractC78741j1M247392l).getAction() instanceof AbstractC78741j1.a) {
                action.invoke(new Function0() { // from class: w22.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78730g.m247301V3(this.f323006d);
                    }
                });
            } else {
                action.invoke(new Function0() { // from class: w22.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78730g.m247302W3(this.f323015d, query);
                    }
                });
            }
        }
    }

    @NotNull
    /* renamed from: X3 */
    public InterfaceC84046b2 m247338X3(@NotNull FlightsAncillarySeatsUpdateMutation query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new f(query, null), 3, null);
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: Y2 */
    public InterfaceC5625s0<Integer> mo247339Y2() {
        return this.travelerIndex;
    }

    /* renamed from: Y3 */
    public final int m247340Y3() {
        return this._seatMapUiState.getCurrentLegIndex();
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: Z0 */
    public InterfaceC5625s0<Boolean> mo247341Z0() {
        return this.animationChangeRequired;
    }

    /* renamed from: Z3 */
    public final void m247342Z3(String str) {
        this.journeyContinuationId = str;
    }

    /* renamed from: a4 */
    public final void m247343a4(String str) {
        this.selectedOfferToken = str;
    }

    /* renamed from: b4 */
    public final void m247344b4() {
        LegLevelState legLevelState;
        AbstractC76863d<AbstractC56850a> abstractC76863dM247353b;
        LegLevelState legLevelState2;
        LegLevelState legLevelState3;
        this._currentLegIndex.setValue(Integer.valueOf(this._seatMapUiState.getCurrentLegIndex()));
        InterfaceC5597e0<Integer> interfaceC5597e0 = this._currentTabIndex;
        List<LegLevelState> listM247379b = this._seatMapUiState.m247379b();
        interfaceC5597e0.setValue(Integer.valueOf((listM247379b == null || (legLevelState3 = listM247379b.get(m247340Y3())) == null) ? 0 : legLevelState3.getSelectedTabIndex()));
        InterfaceC5597e0<SelectedSeatState> interfaceC5597e02 = this._currentSelectedSeatState;
        List<LegLevelState> listM247379b2 = this._seatMapUiState.m247379b();
        interfaceC5597e02.setValue((listM247379b2 == null || (legLevelState2 = listM247379b2.get(m247340Y3())) == null) ? null : legLevelState2.getCurrentSelectedSeat());
        List<LegLevelState> listM247379b3 = this._seatMapUiState.m247379b();
        if (listM247379b3 == null || (legLevelState = listM247379b3.get(m247340Y3())) == null || (abstractC76863dM247353b = legLevelState.m247353b()) == null) {
            return;
        }
        this._journeySeatFooter.setValue(abstractC76863dM247353b);
    }

    /* renamed from: c4 */
    public final void m247345c4(@NotNull AbstractC76863d<SeatFooterOnSelectionQuery.Data> state, EnumC78728f0 footerOperation) {
        List<SeatConfirmedDetails> listM123527n;
        LegLevelState legLevelState;
        Unit unit;
        LegLevelState legLevelState2;
        LegLevelState legLevelState3;
        AbstractC76863d<AbstractC56850a> abstractC76863dM247353b;
        LegLevelState legLevelState4;
        LegLevelState legLevelState5;
        LegLevelState legLevelState6;
        AbstractC76863d<AbstractC56850a> abstractC76863dM247353b2;
        LegLevelState legLevelState7;
        LegLevelState legLevelState8;
        LegLevelState legLevelState9;
        AbstractC76863d<AbstractC56850a> abstractC76863dM247353b3;
        Intrinsics.checkNotNullParameter(state, "state");
        if (footerOperation == null) {
            return;
        }
        AbstractC56850a abstractC56850aMo240752a = null;
        if (state instanceof AbstractC76863d.Loading) {
            List<LegLevelState> listM247379b = this._seatMapUiState.m247379b();
            if (listM247379b != null && (legLevelState8 = listM247379b.get(m247340Y3())) != null) {
                List<LegLevelState> listM247379b2 = this._seatMapUiState.m247379b();
                legLevelState8.m247358g(new AbstractC76863d.Loading((listM247379b2 == null || (legLevelState9 = listM247379b2.get(m247340Y3())) == null || (abstractC76863dM247353b3 = legLevelState9.m247353b()) == null) ? null : abstractC76863dM247353b3.mo240752a(), null, 2, null));
            }
        } else if (state instanceof AbstractC76863d.Error) {
            InterfaceC5597e0<List<SeatConfirmedDetails>> interfaceC5597e0 = this._seatConfirmedDetails;
            List<SeatConfirmedDetails> listM123527n2 = this.previousSeatConfirmedDetails;
            if (listM123527n2 == null) {
                listM123527n2 = C41063f.m123527n();
            }
            interfaceC5597e0.setValue(listM123527n2);
            List<LegLevelState> listM247379b3 = this._seatMapUiState.m247379b();
            if (listM247379b3 != null && (legLevelState7 = listM247379b3.get(m247340Y3())) != null) {
                List<SeatConfirmedDetails> listM123527n3 = this.previousSeatConfirmedDetails;
                if (listM123527n3 == null) {
                    listM123527n3 = C41063f.m123527n();
                }
                legLevelState7.m247359h(listM123527n3);
            }
            List<LegLevelState> listM247379b4 = this._seatMapUiState.m247379b();
            if (listM247379b4 != null && (legLevelState5 = listM247379b4.get(m247340Y3())) != null) {
                List<LegLevelState> listM247379b5 = this._seatMapUiState.m247379b();
                if (listM247379b5 != null && (legLevelState6 = listM247379b5.get(m247340Y3())) != null && (abstractC76863dM247353b2 = legLevelState6.m247353b()) != null) {
                    abstractC56850aMo240752a = abstractC76863dM247353b2.mo240752a();
                }
                legLevelState5.m247358g(new AbstractC76863d.Error(abstractC56850aMo240752a, new NullPointerException(), null, null, 12, null));
            }
            int i14 = a.f323049a[footerOperation.ordinal()];
            if (i14 == 1) {
                String strM247329R3 = m247329R3(EnumC78744k1.f323172h);
                if (strM247329R3 != null) {
                    this._toastUpdates.setValue(strM247329R3);
                }
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                String strM247329R32 = m247329R3(EnumC78744k1.f323174j);
                if (strM247329R32 != null) {
                    this._toastUpdates.setValue(strM247329R32);
                }
            }
        } else {
            if (!(state instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC5597e0<List<SeatConfirmedDetails>> interfaceC5597e02 = this._seatConfirmedDetails;
            List<LegLevelState> listM247379b6 = this._seatMapUiState.m247379b();
            if (listM247379b6 == null || (legLevelState4 = listM247379b6.get(m247340Y3())) == null || (listM123527n = legLevelState4.m247354c()) == null) {
                listM123527n = C41063f.m123527n();
            }
            interfaceC5597e02.setValue(listM123527n);
            AbstractC76863d.Success success = (AbstractC76863d.Success) state;
            if (C81476a.m258015c(((SeatFooterOnSelectionQuery.Data) success.mo240752a()).getFlightsAncillary(), m247340Y3()) == null) {
                List<LegLevelState> listM247379b7 = this._seatMapUiState.m247379b();
                if (listM247379b7 != null && (legLevelState2 = listM247379b7.get(m247340Y3())) != null) {
                    List<LegLevelState> listM247379b8 = this._seatMapUiState.m247379b();
                    if (listM247379b8 != null && (legLevelState3 = listM247379b8.get(m247340Y3())) != null && (abstractC76863dM247353b = legLevelState3.m247353b()) != null) {
                        abstractC56850aMo240752a = abstractC76863dM247353b.mo240752a();
                    }
                    legLevelState2.m247358g(new AbstractC76863d.Error(abstractC56850aMo240752a, new NullPointerException(), null, null, 12, null));
                }
            } else {
                List<LegLevelState> listM247379b9 = this._seatMapUiState.m247379b();
                if (listM247379b9 != null) {
                    List<LegLevelState> list = listM247379b9;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    int i15 = 0;
                    for (Object obj : list) {
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            C41063f.m123537x();
                        }
                        LegLevelState legLevelState10 = (LegLevelState) obj;
                        AbstractC56850a.SeatAncillaryDetailsFooterData seatAncillaryDetailsFooterDataM258015c = C81476a.m258015c(((SeatFooterOnSelectionQuery.Data) success.mo240752a()).getFlightsAncillary(), i15);
                        if (seatAncillaryDetailsFooterDataM258015c != null) {
                            legLevelState10.m247358g(new AbstractC76863d.Success(seatAncillaryDetailsFooterDataM258015c, false, null, null, 14, null));
                            unit = Unit.f159932a;
                        } else {
                            unit = null;
                        }
                        arrayList.add(unit);
                        i15 = i16;
                    }
                }
                int i17 = a.f323049a[footerOperation.ordinal()];
                if (i17 == 1) {
                    List<LegLevelState> listM247379b10 = this._seatMapUiState.m247379b();
                    if (listM247379b10 != null && (legLevelState = listM247379b10.get(m247340Y3())) != null) {
                        String strM247329R33 = m247329R3(EnumC78744k1.f323170f);
                        if (strM247329R33 != null) {
                            this._toastUpdates.setValue(strM247329R33);
                        }
                        mo247318J1(legLevelState.getSelectedTabIndex() + 1);
                        if (legLevelState.getTotalTravelerCount() == legLevelState.getSelectedTabIndex() + 1 && Intrinsics.m123810e(C78753n1.f323197a.m247392l(this._seatMapUiState, m247340Y3()), AbstractC78741j1.a.f323155a)) {
                            m247332S3();
                            this._animationChangeRequired.setValue(Boolean.TRUE);
                        }
                    }
                } else {
                    if (i17 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String strM247329R34 = m247329R3(EnumC78744k1.f323171g);
                    if (strM247329R34 != null) {
                        this._toastUpdates.setValue(strM247329R34);
                    }
                }
            }
        }
        m247344b4();
    }

    @Override // w22.InterfaceC78750m1
    /* renamed from: getShoppingContext, reason: from getter */
    public ShoppingContextInput getShoppingContextInput() {
        return this.shoppingContextInput;
    }

    @Override // w22.InterfaceC78750m1
    /* renamed from: h3 */
    public void mo247346h3(boolean flag) {
        this._allowMoveToUnselection.setValue(Boolean.valueOf(flag));
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: j */
    public String mo247347j(@NotNull SeatFooterOnSelectionQuery query) {
        LegLevelState legLevelState;
        FlightsSeatCellFragment selectedSeatInfo;
        FlightsSeatCellFragment.Info info;
        FlightsSeatInfoFragment flightsSeatInfoFragment;
        FlightsSeatCellFragment selectedSeatInfo2;
        Intrinsics.checkNotNullParameter(query, "query");
        List<LegLevelState> listM247379b = this._seatMapUiState.m247379b();
        if (listM247379b == null || (legLevelState = listM247379b.get(m247340Y3())) == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        this.previousSeatConfirmedDetails = legLevelState.m247354c();
        List<SeatConfirmedDetails> listM247354c = legLevelState.m247354c();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM247354c, 10));
        for (SeatConfirmedDetails seatConfirmedDetails : listM247354c) {
            if (seatConfirmedDetails.getTravelerIndex() != legLevelState.getSelectedTabIndex() + 1) {
                arrayList.add(seatConfirmedDetails);
            }
            arrayList2.add(Unit.f159932a);
        }
        int selectedTabIndex = legLevelState.getSelectedTabIndex() + 1;
        SelectedSeatState currentSelectedSeat = legLevelState.getCurrentSelectedSeat();
        String ancillaryToken = null;
        String name = (currentSelectedSeat == null || (selectedSeatInfo2 = currentSelectedSeat.getSelectedSeatInfo()) == null) ? null : selectedSeatInfo2.getName();
        SelectedSeatState currentSelectedSeat2 = legLevelState.getCurrentSelectedSeat();
        if (currentSelectedSeat2 != null && (selectedSeatInfo = currentSelectedSeat2.getSelectedSeatInfo()) != null && (info = selectedSeatInfo.getInfo()) != null && (flightsSeatInfoFragment = info.getFlightsSeatInfoFragment()) != null) {
            ancillaryToken = flightsSeatInfoFragment.getAncillaryToken();
        }
        arrayList.add(new SeatConfirmedDetails(selectedTabIndex, name, ancillaryToken, null, null, 24, null));
        legLevelState.m247359h(arrayList);
        this.footerOperation = EnumC78728f0.f323017d;
        m247334T3(query);
        return "";
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: m2 */
    public InterfaceC84046b2 mo247348m2(@NotNull FlightsSeatCellFragment seatItem, FlightsJourneySeatContentFragment.SeatSelectionMessages seatSelectionMessages, FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages) {
        Intrinsics.checkNotNullParameter(seatItem, "seatItem");
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(seatItem, seatSelectionMessages, cabinToastMessages, null), 3, null);
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: q2 */
    public InterfaceC5625s0<AbstractC76863d<AbstractC56850a>> mo247349q2() {
        return this.journeySeatFooter;
    }

    @Override // w22.InterfaceC78750m1
    @NotNull
    /* renamed from: z0 */
    public InterfaceC84046b2 mo247350z0(int legIndex) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new h(legIndex, this, null), 3, null);
    }
}
