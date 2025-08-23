package z32;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.p063eg.shareduicomponents.flights.common.DataNotPresentException;
import cr.FlightsAncillaryBagUpdateMutation;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.TravellerAncillarySelectionInput;
import mp.FlightsBagSelectionToastMessagesFragment;
import mp.FlightsBaggageAvailableJourneySelectionFragment;
import mp.FlightsClickStreamAnalyticsFragment;
import mp.FlightsStandardSwitchFragment;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import w32.AbstractC78809a;
import w32.AbstractC78813e;
import w32.AbstractC78815g;
import w32.C78811c;
import w32.EnumC78819k;
import w32.TravelerData;
import w32.WeightSelectionData;
import x42.AbstractC81561a;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import y32.BagsMutationTravelerData;
import y32.C84760a;
import z32.AbstractC86720d;

/* compiled from: BagDetailsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 \u009e\u00012\u00020\u0001:\u0002\u009f\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00142\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"JE\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u000e2.\u0010'\u001a*\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000e0#j\u0014\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000e`&H\u0002¢\u0006\u0004\b)\u0010*J;\u00101\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00142\u0006\u0010,\u001a\u00020$2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020.0-2\u0006\u00100\u001a\u00020$H\u0002¢\u0006\u0004\b1\u00102J;\u00105\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00142\u0006\u0010,\u001a\u00020$2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u0002030-2\u0006\u00100\u001a\u00020$H\u0002¢\u0006\u0004\b5\u00102J\u0017\u00106\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b8\u00109J!\u0010<\u001a\u00020\u00062\u0006\u0010:\u001a\u00020%2\b\u0010;\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020%H\u0016¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\u00062\u0006\u0010:\u001a\u00020%2\b\u0010;\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\bA\u0010=J\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\bJ'\u0010E\u001a\u00020\u00062\u000e\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\u00062\u0006\u0010G\u001a\u00020$H\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020%H\u0016¢\u0006\u0004\bJ\u0010KJS\u0010P\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010M\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010\u000e2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010\u000e2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001bH\u0016¢\u0006\u0004\bP\u0010QJ;\u0010U\u001a\u00020\u00062\u0006\u0010R\u001a\u00020$2\u0006\u0010T\u001a\u00020S2\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u001bH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u000b0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R \u0010c\u001a\b\u0012\u0004\u0012\u00020\u000b0^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001c\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0h8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u0016\u0010q\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010t\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sRD\u0010x\u001a0\u0012,\u0012*\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000e0#j\u0014\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000e`&0u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wRD\u0010z\u001a0\u0012,\u0012*\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000e0#j\u0014\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000e`&0u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010wR\u0016\u0010|\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010sR\u0016\u0010:\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010;\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010~R@\u0010'\u001a*\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000e0#j\u0014\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000e`&8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0087\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010sR\u0019\u0010\u008a\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001e\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020$0Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\\R2\u0010\u0090\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020$\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008e\u00010\u000e0\u008d\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\\R2\u0010\u0092\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020$\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008e\u00010\u000e0\u008d\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010\\R7\u0010\u0095\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020$\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008e\u00010\u000e0\u008d\u00010^8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010`\u001a\u0005\b\u0094\u0001\u0010bR$\u0010\u0097\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140u0Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010\\R)\u0010\u009a\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000e0^8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010`\u001a\u0005\b\u0099\u0001\u0010bR\u0018\u0010\u009c\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010sR\u0017\u0010>\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010~¨\u0006 \u0001"}, m122960d2 = {"Lz32/f;", "Lz32/e;", "Ly32/a;", "bagDetailsUseCase", "<init>", "(Ly32/a;)V", "", "Q3", "()V", "Lw32/a;", "bagDetailsResult", "Lz32/d;", "b4", "(Lw32/a;)Lz32/d;", "", "Lw32/m;", "journeyAncillaryDetails", "U3", "(Ljava/util/List;)V", "a4", "", "canRetryNetworkCall", "()Z", "Ltz2/v;", "tracking", "isToggleEnabled", "isSelectableAncillaryClicked", "Lkotlin/Function1;", "Lx42/a;", "viewState", "V3", "(Ltz2/v;ZZLkotlin/jvm/functions/Function1;)V", "Ly32/c;", "R3", "()Ly32/c;", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "ancillaryOptionsPerJourney", "Lmd0/hp3;", "T3", "(Ljava/util/HashMap;)Ljava/util/List;", "isSelected", "currentIndex", "", "Lw32/k;", "currentCheckBoxMap", "travellerIndex", "X3", "(ZILjava/util/Map;I)V", "Lw32/q;", "currentRadioButtonMap", "Y3", "Z3", "(Z)V", "S3", "(Z)Ljava/lang/String;", "journeyContinuationId", "selectedOfferToken", "t3", "(Ljava/lang/String;Ljava/lang/String;)V", "tripType", "z3", "(Ljava/lang/String;)V", "o3", "x3", "Lmp/c2$d;", "egcsDisplayAnalytics", "A3", "(Ljava/util/List;Ltz2/v;)V", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "v3", "(I)V", "getTripType", "()Ljava/lang/String;", "Lmp/h6$c;", "toggleOnAnalytics", "Lmp/h6$b;", "toggleOffAnalytics", "w3", "(ZLtz2/v;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "travelerIndex", "Lw32/g;", "onBaggageSteppedAncillaryAction", "u3", "(ILw32/g;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "y3", "d", "Ly32/a;", "Law3/e0;", "e", "Law3/e0;", "_bagDetailsUiState", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "q3", "()Law3/s0;", "bagDetailsUiState", "Law3/d0;", "g", "Law3/d0;", "_showToastData", "Law3/i0;", "h", "Law3/i0;", "r3", "()Law3/i0;", "showToastData", "Lmp/i1;", "i", "Lmp/i1;", "bagsToastMessages", "j", "I", "firstTravelerIndex", "", "k", "Ljava/util/List;", "ancillaryOptions", "l", "cachedAncillaryOptions", "m", "journeyIndex", "n", "Ljava/lang/String;", "o", "p", "Ljava/util/HashMap;", "Lxv3/b2;", "q", "Lxv3/b2;", "bagsSelectionMutationJob", "r", "currentBaggageSelectedIndex", "s", "Z", "isBaggageSelected", "t", "_currentTravellerIndex", "", "Lw32/p;", "u", "_ancillaryBaggageSelectionState", Defaults.ABLY_VERSION_PARAM, "_cachedAncillaryBaggageSelectionState", "w", "p3", "ancillaryBaggageSelectionState", "x", "_toggleStates", "y", "s3", "toggleStates", "z", "remainingErrorRetryCount", "A", "B", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z32.f */
/* loaded from: classes19.dex */
public final class C86724f extends AbstractC86722e {

    /* renamed from: C */
    public static final int f357885C = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public String tripType;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C84760a bagDetailsUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC86720d> _bagDetailsUiState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC86720d> bagDetailsUiState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> _showToastData;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<String> showToastData;

    /* renamed from: i, reason: from kotlin metadata */
    public FlightsBagSelectionToastMessagesFragment bagsToastMessages;

    /* renamed from: j, reason: from kotlin metadata */
    public int firstTravelerIndex;

    /* renamed from: k, reason: from kotlin metadata */
    public List<HashMap<Integer, List<String>>> ancillaryOptions;

    /* renamed from: l, reason: from kotlin metadata */
    public List<HashMap<Integer, List<String>>> cachedAncillaryOptions;

    /* renamed from: m, reason: from kotlin metadata */
    public int journeyIndex;

    /* renamed from: n, reason: from kotlin metadata */
    public String journeyContinuationId;

    /* renamed from: o, reason: from kotlin metadata */
    public String selectedOfferToken;

    /* renamed from: p, reason: from kotlin metadata */
    public HashMap<Integer, List<String>> ancillaryOptionsPerJourney;

    /* renamed from: q, reason: from kotlin metadata */
    public InterfaceC84046b2 bagsSelectionMutationJob;

    /* renamed from: r, reason: from kotlin metadata */
    public int currentBaggageSelectedIndex;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isBaggageSelected;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<Integer> _currentTravellerIndex;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<Map<Integer, List<TravelerData>>> _ancillaryBaggageSelectionState;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<Map<Integer, List<TravelerData>>> _cachedAncillaryBaggageSelectionState;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<Integer, List<TravelerData>>> ancillaryBaggageSelectionState;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<List<Boolean>> _toggleStates;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<Boolean>> toggleStates;

    /* renamed from: z, reason: from kotlin metadata */
    public int remainingErrorRetryCount;

    /* compiled from: BagDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagDetailsViewModelImpl$fetchBags$1", m123675f = "BagDetailsViewModelImpl.kt", m123676l = {124, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: z32.f$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f357910d;

        /* renamed from: e */
        public /* synthetic */ Object f357911e;

        /* compiled from: BagDetailsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: z32.f$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f357913d;

            /* renamed from: e */
            public final /* synthetic */ C86724f f357914e;

            public a(InterfaceC84103o0 interfaceC84103o0, C86724f c86724f) {
                this.f357913d = interfaceC84103o0;
                this.f357914e = c86724f;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends AbstractC78809a> abstractC76863d, Continuation<? super Unit> continuation) {
                Object value;
                Object value2;
                Object value3;
                Object value4;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    AbstractC78809a abstractC78809a = (AbstractC78809a) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                    if (abstractC78809a != null) {
                        C86724f c86724f = this.f357914e;
                        InterfaceC5597e0 interfaceC5597e0 = c86724f._bagDetailsUiState;
                        do {
                            value4 = interfaceC5597e0.getValue();
                        } while (!interfaceC5597e0.compareAndSet(value4, c86724f.m272252b4(abstractC78809a)));
                    } else {
                        InterfaceC5597e0 interfaceC5597e02 = this.f357914e._bagDetailsUiState;
                        do {
                            value3 = interfaceC5597e02.getValue();
                        } while (!interfaceC5597e02.compareAndSet(value3, new AbstractC86720d.ClientSideError(DataNotPresentException.f45365d)));
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    InterfaceC5597e0 interfaceC5597e03 = this.f357914e._bagDetailsUiState;
                    do {
                        value2 = interfaceC5597e03.getValue();
                    } while (!interfaceC5597e03.compareAndSet(value2, new AbstractC86720d.ClientSideError(((AbstractC76863d.Error) abstractC76863d).getThrowable())));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC5597e0 interfaceC5597e04 = this.f357914e._bagDetailsUiState;
                    do {
                        value = interfaceC5597e04.getValue();
                    } while (!interfaceC5597e04.compareAndSet(value, AbstractC86720d.d.f357866a));
                }
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C86724f.this.new b(continuation);
            bVar.f357911e = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
        
            if (((aw3.InterfaceC5604i) r8).collect(r4, r7) == r0) goto L21;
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
                int r1 = r7.f357910d
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.m122984b(r8)
                goto L79
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                java.lang.Object r1 = r7.f357911e
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                kotlin.ResultKt.m122984b(r8)
                goto L65
            L23:
                kotlin.ResultKt.m122984b(r8)
                java.lang.Object r8 = r7.f357911e
                r1 = r8
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                z32.f r8 = z32.C86724f.this
                aw3.e0 r8 = z32.C86724f.m272235K3(r8)
            L31:
                java.lang.Object r5 = r8.getValue()
                r6 = r5
                z32.d r6 = (z32.AbstractC86720d) r6
                z32.d$d r6 = z32.AbstractC86720d.d.f357866a
                boolean r5 = r8.compareAndSet(r5, r6)
                if (r5 == 0) goto L31
                z32.f r8 = z32.C86724f.this
                y32.a r8 = z32.C86724f.m272228D3(r8)
                z32.f r5 = z32.C86724f.this
                java.lang.String r5 = z32.C86724f.m272232H3(r5)
                if (r5 != 0) goto L54
                java.lang.String r5 = "journeyContinuationId"
                kotlin.jvm.internal.Intrinsics.m123828w(r5)
                r5 = r2
            L54:
                z32.f r6 = z32.C86724f.this
                java.lang.String r6 = z32.C86724f.m272233I3(r6)
                r7.f357911e = r1
                r7.f357910d = r4
                java.lang.Object r8 = r8.m266783a(r5, r6, r7)
                if (r8 != r0) goto L65
                goto L78
            L65:
                aw3.i r8 = (aw3.InterfaceC5604i) r8
                z32.f$b$a r4 = new z32.f$b$a
                z32.f r5 = z32.C86724f.this
                r4.<init>(r1, r5)
                r7.f357911e = r2
                r7.f357910d = r3
                java.lang.Object r7 = r8.collect(r4, r7)
                if (r7 != r0) goto L79
            L78:
                return r0
            L79:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: z32.C86724f.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagDetailsViewModelImpl$makeMutationCall$1", m123675f = "BagDetailsViewModelImpl.kt", m123676l = {353, 354, 354}, m123677m = "invokeSuspend")
    /* renamed from: z32.f$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f357915d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84046b2 f357916e;

        /* renamed from: f */
        public final /* synthetic */ C86724f f357917f;

        /* renamed from: g */
        public final /* synthetic */ boolean f357918g;

        /* renamed from: h */
        public final /* synthetic */ boolean f357919h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC81561a, Unit> f357920i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f357921j;

        /* compiled from: BagDetailsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: z32.f$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C86724f f357922d;

            /* renamed from: e */
            public final /* synthetic */ boolean f357923e;

            /* renamed from: f */
            public final /* synthetic */ boolean f357924f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AbstractC81561a, Unit> f357925g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC74590v f357926h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(C86724f c86724f, boolean z14, boolean z15, Function1<? super AbstractC81561a, Unit> function1, InterfaceC74590v interfaceC74590v) {
                this.f357922d = c86724f;
                this.f357923e = z14;
                this.f357924f = z15;
                this.f357925g = function1;
                this.f357926h = interfaceC74590v;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends AbstractC78813e> abstractC76863d, Continuation<? super Unit> continuation) {
                String strM272244S3;
                List list = null;
                FlightsBagSelectionToastMessagesFragment flightsBagSelectionToastMessagesFragment = null;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    AbstractC78813e abstractC78813e = (AbstractC78813e) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                    if (abstractC78813e != null) {
                        C86724f c86724f = this.f357922d;
                        Function1<AbstractC81561a, Unit> function1 = this.f357925g;
                        boolean z14 = this.f357923e;
                        boolean z15 = this.f357924f;
                        InterfaceC74590v interfaceC74590v = this.f357926h;
                        if (abstractC78813e instanceof AbstractC78813e.Success) {
                            List list2 = c86724f.ancillaryOptions;
                            if (list2 == null) {
                                Intrinsics.m123828w("ancillaryOptions");
                                list2 = null;
                            }
                            c86724f.cachedAncillaryOptions = list2;
                            function1.invoke(AbstractC81561a.c.f337145a);
                            if (z14) {
                                FlightsBagSelectionToastMessagesFragment flightsBagSelectionToastMessagesFragment2 = c86724f.bagsToastMessages;
                                if (flightsBagSelectionToastMessagesFragment2 == null) {
                                    Intrinsics.m123828w("bagsToastMessages");
                                } else {
                                    flightsBagSelectionToastMessagesFragment = flightsBagSelectionToastMessagesFragment2;
                                }
                                strM272244S3 = flightsBagSelectionToastMessagesFragment.getSameSelectionToggleMessage().getEGDSLocalizedTextFragment().getText();
                            } else {
                                strM272244S3 = ((AbstractC78813e.Success) abstractC78813e).getToast();
                            }
                        } else {
                            if (!(abstractC78813e instanceof AbstractC78813e.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            List list3 = c86724f.cachedAncillaryOptions;
                            if (list3 == null) {
                                Intrinsics.m123828w("cachedAncillaryOptions");
                                list3 = null;
                            }
                            c86724f.ancillaryOptions = list3;
                            c86724f.m272250Z3(z14);
                            List<FlightsAncillaryBagUpdateMutation.EgcsDisplayAnalytic> listM247485a = ((AbstractC78813e.Error) abstractC78813e).m247485a();
                            if (listM247485a != null) {
                                Iterator<T> it = listM247485a.iterator();
                                while (it.hasNext()) {
                                    FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment = ((FlightsAncillaryBagUpdateMutation.EgcsDisplayAnalytic) it.next()).getFlightsClickStreamAnalyticsFragment();
                                    String str = c86724f.tripType;
                                    if (str == null) {
                                        Intrinsics.m123828w("tripType");
                                        str = null;
                                    }
                                    C78811c.m247481f(interfaceC74590v, flightsClickStreamAnalyticsFragment, str);
                                }
                            }
                            strM272244S3 = c86724f.m272244S3(z15);
                        }
                        Object objEmit = c86724f._showToastData.emit(strM272244S3, continuation);
                        if (objEmit == C23268a.m68194g()) {
                            return objEmit;
                        }
                    }
                } else {
                    if (abstractC76863d instanceof AbstractC76863d.Error) {
                        C86724f c86724f2 = this.f357922d;
                        List list4 = c86724f2.cachedAncillaryOptions;
                        if (list4 == null) {
                            Intrinsics.m123828w("cachedAncillaryOptions");
                        } else {
                            list = list4;
                        }
                        c86724f2.ancillaryOptions = list;
                        this.f357922d.m272250Z3(this.f357923e);
                        Object objEmit2 = this.f357922d._showToastData.emit(this.f357922d.m272244S3(this.f357924f), continuation);
                        return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
                    }
                    if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC84046b2 interfaceC84046b2, C86724f c86724f, boolean z14, boolean z15, Function1<? super AbstractC81561a, Unit> function1, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f357916e = interfaceC84046b2;
            this.f357917f = c86724f;
            this.f357918g = z14;
            this.f357919h = z15;
            this.f357920i = function1;
            this.f357921j = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f357916e, this.f357917f, this.f357918g, this.f357919h, this.f357920i, this.f357921j, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
        
            if (((aw3.InterfaceC5604i) r10).collect(r3, r9) != r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f357915d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.m122984b(r10)
                goto L64
            L15:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1d:
                kotlin.ResultKt.m122984b(r10)
                goto L4a
            L21:
                kotlin.ResultKt.m122984b(r10)
                goto L35
            L25:
                kotlin.ResultKt.m122984b(r10)
                xv3.b2 r10 = r9.f357916e
                if (r10 == 0) goto L35
                r9.f357915d = r4
                java.lang.Object r10 = xv3.C84056d2.m264470g(r10, r9)
                if (r10 != r0) goto L35
                goto L63
            L35:
                z32.f r10 = r9.f357917f
                y32.a r10 = z32.C86724f.m272228D3(r10)
                z32.f r1 = r9.f357917f
                y32.c r1 = z32.C86724f.m272227C3(r1)
                r9.f357915d = r3
                java.lang.Object r10 = r10.m266784b(r1, r9)
                if (r10 != r0) goto L4a
                goto L63
            L4a:
                aw3.i r10 = (aw3.InterfaceC5604i) r10
                z32.f$c$a r3 = new z32.f$c$a
                z32.f r4 = r9.f357917f
                boolean r5 = r9.f357918g
                boolean r6 = r9.f357919h
                kotlin.jvm.functions.Function1<x42.a, kotlin.Unit> r7 = r9.f357920i
                tz2.v r8 = r9.f357921j
                r3.<init>(r4, r5, r6, r7, r8)
                r9.f357915d = r2
                java.lang.Object r9 = r10.collect(r3, r9)
                if (r9 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: z32.C86724f.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagDetailsViewModelImpl$trackJourneyAncillaryDetails$1", m123675f = "BagDetailsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: z32.f$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f357927d;

        /* renamed from: e */
        public final /* synthetic */ List<FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic> f357928e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f357929f;

        /* renamed from: g */
        public final /* synthetic */ C86724f f357930g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic> list, InterfaceC74590v interfaceC74590v, C86724f c86724f, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f357928e = list;
            this.f357929f = interfaceC74590v;
            this.f357930g = c86724f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f357928e, this.f357929f, this.f357930g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f357927d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic> list = this.f357928e;
            if (list != null) {
                InterfaceC74590v interfaceC74590v = this.f357929f;
                C86724f c86724f = this.f357930g;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment = ((FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic) it.next()).getFlightsClickStreamAnalyticsFragment();
                    String str = c86724f.tripType;
                    if (str == null) {
                        Intrinsics.m123828w("tripType");
                        str = null;
                    }
                    C78811c.m247481f(interfaceC74590v, flightsClickStreamAnalyticsFragment, str);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C86724f(@NotNull C84760a bagDetailsUseCase) {
        Intrinsics.checkNotNullParameter(bagDetailsUseCase, "bagDetailsUseCase");
        this.bagDetailsUseCase = bagDetailsUseCase;
        InterfaceC5597e0<AbstractC86720d> interfaceC5597e0M25784a = C5629u0.m25784a(AbstractC86720d.c.f357865a);
        this._bagDetailsUiState = interfaceC5597e0M25784a;
        this.bagDetailsUiState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._showToastData = interfaceC5595d0M25715b;
        this.showToastData = C5608k.m25676a(interfaceC5595d0M25715b);
        this.currentBaggageSelectedIndex = -1;
        this._currentTravellerIndex = C5629u0.m25784a(-1);
        this._ancillaryBaggageSelectionState = C5629u0.m25784a(C41077t.m123590j());
        this._cachedAncillaryBaggageSelectionState = C5629u0.m25784a(C41077t.m123590j());
        this.ancillaryBaggageSelectionState = this._ancillaryBaggageSelectionState;
        InterfaceC5597e0<List<Boolean>> interfaceC5597e0M25784a2 = C5629u0.m25784a(new ArrayList());
        this._toggleStates = interfaceC5597e0M25784a2;
        this.toggleStates = interfaceC5597e0M25784a2;
        this.remainingErrorRetryCount = 3;
    }

    /* renamed from: W3 */
    public static /* synthetic */ void m272241W3(C86724f c86724f, InterfaceC74590v interfaceC74590v, boolean z14, boolean z15, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        c86724f.m272247V3(interfaceC74590v, z14, z15, function1);
    }

    @Override // z32.AbstractC86722e
    /* renamed from: A3 */
    public void mo272213A3(List<FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic> egcsDisplayAnalytics, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(egcsDisplayAnalytics, tracking, this, null), 3, null);
    }

    /* renamed from: Q3 */
    public final void m272242Q3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
    }

    /* renamed from: R3 */
    public final BagsMutationTravelerData m272243R3() {
        String str = this.selectedOfferToken;
        if (str == null) {
            str = "";
        }
        String str2 = this.journeyContinuationId;
        List<HashMap<Integer, List<String>>> list = null;
        if (str2 == null) {
            Intrinsics.m123828w("journeyContinuationId");
            str2 = null;
        }
        List<HashMap<Integer, List<String>>> list2 = this.ancillaryOptions;
        if (list2 == null) {
            Intrinsics.m123828w("ancillaryOptions");
        } else {
            list = list2;
        }
        List<HashMap<Integer, List<String>>> list3 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list3, 10));
        int i14 = 0;
        for (Object obj : list3) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(TuplesKt.m122991a(Integer.valueOf(i14), m272245T3((HashMap) obj)));
            i14 = i15;
        }
        return new BagsMutationTravelerData((HashMap) C41077t.m123603w(arrayList, new HashMap()), str, str2);
    }

    /* renamed from: S3 */
    public final String m272244S3(boolean isSelectableAncillaryClicked) {
        FlightsBagSelectionToastMessagesFragment flightsBagSelectionToastMessagesFragment = null;
        if (isSelectableAncillaryClicked) {
            FlightsBagSelectionToastMessagesFragment flightsBagSelectionToastMessagesFragment2 = this.bagsToastMessages;
            if (flightsBagSelectionToastMessagesFragment2 == null) {
                Intrinsics.m123828w("bagsToastMessages");
            } else {
                flightsBagSelectionToastMessagesFragment = flightsBagSelectionToastMessagesFragment2;
            }
            return flightsBagSelectionToastMessagesFragment.getBagSelectionErrorMessage().getEGDSLocalizedTextFragment().getText();
        }
        FlightsBagSelectionToastMessagesFragment flightsBagSelectionToastMessagesFragment3 = this.bagsToastMessages;
        if (flightsBagSelectionToastMessagesFragment3 == null) {
            Intrinsics.m123828w("bagsToastMessages");
        } else {
            flightsBagSelectionToastMessagesFragment = flightsBagSelectionToastMessagesFragment3;
        }
        return flightsBagSelectionToastMessagesFragment.getBagDeselectionErrorMessage().getEGDSLocalizedTextFragment().getText();
    }

    /* renamed from: T3 */
    public final List<TravellerAncillarySelectionInput> m272245T3(HashMap<Integer, List<String>> ancillaryOptionsPerJourney) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, List<String>> entry : ancillaryOptionsPerJourney.entrySet()) {
            arrayList.add(new TravellerAncillarySelectionInput(entry.getValue(), entry.getKey().intValue()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e9  */
    /* renamed from: U3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m272246U3(java.util.List<w32.JourneyAncillaryDetails> r9) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86724f.m272246U3(java.util.List):void");
    }

    /* renamed from: V3 */
    public final void m272247V3(InterfaceC74590v tracking, boolean isToggleEnabled, boolean isSelectableAncillaryClicked, Function1<? super AbstractC81561a, Unit> viewState) {
        this.bagsSelectionMutationJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(this.bagsSelectionMutationJob, this, isToggleEnabled, isSelectableAncillaryClicked, viewState, tracking, null), 3, null);
    }

    /* renamed from: X3 */
    public final void m272248X3(boolean isSelected, int currentIndex, Map<Integer, EnumC78819k> currentCheckBoxMap, int travellerIndex) {
        List<TravelerData> listM123527n;
        Map<Integer, List<TravelerData>> value;
        Map<Integer, List<TravelerData>> mapM123589B;
        this._cachedAncillaryBaggageSelectionState.setValue(this._ancillaryBaggageSelectionState.getValue());
        this.isBaggageSelected = isSelected;
        this.currentBaggageSelectedIndex = currentIndex;
        this._currentTravellerIndex.setValue(Integer.valueOf(travellerIndex));
        List<TravelerData> list = this._ancillaryBaggageSelectionState.getValue().get(Integer.valueOf(this.journeyIndex));
        if (list != null) {
            List<TravelerData> list2 = list;
            listM123527n = new ArrayList<>(C41064g.m123540y(list2, 10));
            for (TravelerData travelerDataM247538b : list2) {
                if (mo272218s3().getValue().get(this.journeyIndex).booleanValue()) {
                    travelerDataM247538b = TravelerData.m247538b(travelerDataM247538b, 0, new HashMap(currentCheckBoxMap), null, 5, null);
                } else if (travelerDataM247538b.getTravellerIndex() == travellerIndex) {
                    travelerDataM247538b = TravelerData.m247538b(travelerDataM247538b, 0, new HashMap(currentCheckBoxMap), null, 5, null);
                }
                listM123527n.add(travelerDataM247538b);
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        InterfaceC5597e0<Map<Integer, List<TravelerData>>> interfaceC5597e0 = this._ancillaryBaggageSelectionState;
        do {
            value = interfaceC5597e0.getValue();
            mapM123589B = C41077t.m123589B(value);
            mapM123589B.put(Integer.valueOf(this.journeyIndex), listM123527n);
        } while (!interfaceC5597e0.compareAndSet(value, mapM123589B));
    }

    /* renamed from: Y3 */
    public final void m272249Y3(boolean isSelected, int currentIndex, Map<Integer, WeightSelectionData> currentRadioButtonMap, int travellerIndex) {
        List<TravelerData> listM123527n;
        Map<Integer, List<TravelerData>> value;
        Map<Integer, List<TravelerData>> mapM123589B;
        this._cachedAncillaryBaggageSelectionState.setValue(this._ancillaryBaggageSelectionState.getValue());
        this.isBaggageSelected = isSelected;
        this.currentBaggageSelectedIndex = currentIndex;
        this._currentTravellerIndex.setValue(Integer.valueOf(travellerIndex));
        List<TravelerData> list = this._ancillaryBaggageSelectionState.getValue().get(Integer.valueOf(this.journeyIndex));
        if (list != null) {
            List<TravelerData> list2 = list;
            listM123527n = new ArrayList<>(C41064g.m123540y(list2, 10));
            for (TravelerData travelerDataM247538b : list2) {
                if (mo272218s3().getValue().get(this.journeyIndex).booleanValue()) {
                    travelerDataM247538b = TravelerData.m247538b(travelerDataM247538b, 0, null, new HashMap(currentRadioButtonMap), 3, null);
                } else if (travelerDataM247538b.getTravellerIndex() == travellerIndex) {
                    travelerDataM247538b = TravelerData.m247538b(travelerDataM247538b, 0, null, new HashMap(currentRadioButtonMap), 3, null);
                }
                listM123527n.add(travelerDataM247538b);
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        InterfaceC5597e0<Map<Integer, List<TravelerData>>> interfaceC5597e0 = this._ancillaryBaggageSelectionState;
        do {
            value = interfaceC5597e0.getValue();
            mapM123589B = C41077t.m123589B(value);
            mapM123589B.put(Integer.valueOf(this.journeyIndex), listM123527n);
        } while (!interfaceC5597e0.compareAndSet(value, mapM123589B));
    }

    /* renamed from: Z3 */
    public final void m272250Z3(boolean isToggleEnabled) {
        List<Boolean> value;
        List<Boolean> listT1;
        if (isToggleEnabled) {
            InterfaceC5597e0<List<Boolean>> interfaceC5597e0 = this._toggleStates;
            do {
                value = interfaceC5597e0.getValue();
                listT1 = CollectionsKt.m123358t1(value);
                listT1.set(this.journeyIndex, Boolean.FALSE);
            } while (!interfaceC5597e0.compareAndSet(value, listT1));
        }
        InterfaceC5597e0<Map<Integer, List<TravelerData>>> interfaceC5597e02 = this._ancillaryBaggageSelectionState;
        while (!interfaceC5597e02.compareAndSet(interfaceC5597e02.getValue(), this._cachedAncillaryBaggageSelectionState.getValue())) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a4 */
    public final void m272251a4() {
        List<TravelerData> listM123527n;
        Map<Integer, List<TravelerData>> value;
        Map<Integer, List<TravelerData>> mapM123589B;
        this._cachedAncillaryBaggageSelectionState.setValue(this._ancillaryBaggageSelectionState.getValue());
        List<TravelerData> list = this._ancillaryBaggageSelectionState.getValue().get(Integer.valueOf(this.journeyIndex));
        TravelerData travelerData = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((TravelerData) next).getTravellerIndex() == 1) {
                    travelerData = next;
                    break;
                }
            }
            travelerData = travelerData;
        }
        if (travelerData != null) {
            List<TravelerData> list2 = this._ancillaryBaggageSelectionState.getValue().get(Integer.valueOf(this.journeyIndex));
            if (list2 != null) {
                List<TravelerData> list3 = list2;
                listM123527n = new ArrayList<>(C41064g.m123540y(list3, 10));
                Iterator<T> it4 = list3.iterator();
                while (it4.hasNext()) {
                    listM123527n.add(TravelerData.m247538b((TravelerData) it4.next(), 0, new HashMap(travelerData.m247540c()), new HashMap(travelerData.m247541d()), 1, null));
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            InterfaceC5597e0<Map<Integer, List<TravelerData>>> interfaceC5597e0 = this._ancillaryBaggageSelectionState;
            do {
                value = interfaceC5597e0.getValue();
                mapM123589B = C41077t.m123589B(value);
                mapM123589B.put(Integer.valueOf(this.journeyIndex), listM123527n);
            } while (!interfaceC5597e0.compareAndSet(value, mapM123589B));
        }
    }

    /* renamed from: b4 */
    public final AbstractC86720d m272252b4(AbstractC78809a bagDetailsResult) {
        if (!(bagDetailsResult instanceof AbstractC78809a.BagDetailsModel)) {
            if (bagDetailsResult instanceof AbstractC78809a.BagDetailFailure) {
                return new AbstractC86720d.Error(((AbstractC78809a.BagDetailFailure) bagDetailsResult).getErrorMessaging());
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC78809a.BagDetailsModel bagDetailsModel = (AbstractC78809a.BagDetailsModel) bagDetailsResult;
        this.selectedOfferToken = bagDetailsModel.getSelectedOfferToken();
        this.bagsToastMessages = bagDetailsModel.getBagSelectionToastMessage();
        m272246U3(bagDetailsModel.m247472f());
        return new AbstractC86720d.Success(bagDetailsResult);
    }

    public final boolean canRetryNetworkCall() {
        int i14 = this.remainingErrorRetryCount;
        if (i14 == 0) {
            return false;
        }
        this.remainingErrorRetryCount = i14 - 1;
        return true;
    }

    @Override // z32.AbstractC86722e
    @NotNull
    public String getTripType() {
        String str = this.tripType;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("tripType");
        return null;
    }

    @Override // z32.AbstractC86722e
    /* renamed from: o3 */
    public void mo272214o3(@NotNull String journeyContinuationId, String selectedOfferToken) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        if ((this._bagDetailsUiState.getValue() instanceof AbstractC86720d.c) || (this._bagDetailsUiState.getValue() instanceof AbstractC86720d.Error)) {
            mo272219t3(journeyContinuationId, selectedOfferToken);
            m272242Q3();
        }
    }

    @Override // z32.AbstractC86722e
    @NotNull
    /* renamed from: p3 */
    public InterfaceC5625s0<Map<Integer, List<TravelerData>>> mo272215p3() {
        return this.ancillaryBaggageSelectionState;
    }

    @Override // z32.AbstractC86722e
    @NotNull
    /* renamed from: q3 */
    public InterfaceC5625s0<AbstractC86720d> mo272216q3() {
        return this.bagDetailsUiState;
    }

    @Override // z32.AbstractC86722e
    @NotNull
    /* renamed from: r3 */
    public InterfaceC5605i0<String> mo272217r3() {
        return this.showToastData;
    }

    @Override // z32.AbstractC86722e
    @NotNull
    /* renamed from: s3 */
    public InterfaceC5625s0<List<Boolean>> mo272218s3() {
        return this.toggleStates;
    }

    @Override // z32.AbstractC86722e
    /* renamed from: t3 */
    public void mo272219t3(@NotNull String journeyContinuationId, String selectedOfferToken) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        if (this.journeyContinuationId == null || !Intrinsics.m123810e(selectedOfferToken, this.selectedOfferToken)) {
            this.journeyContinuationId = journeyContinuationId;
            this.selectedOfferToken = selectedOfferToken;
        }
    }

    @Override // z32.AbstractC86722e
    /* renamed from: u3 */
    public void mo272220u3(int travelerIndex, @NotNull AbstractC78815g onBaggageSteppedAncillaryAction, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super AbstractC81561a, Unit> viewState) {
        boolean isSelected;
        Intrinsics.checkNotNullParameter(onBaggageSteppedAncillaryAction, "onBaggageSteppedAncillaryAction");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        List<HashMap<Integer, List<String>>> list = this.ancillaryOptions;
        HashMap<Integer, List<String>> map = null;
        if (list == null) {
            Intrinsics.m123828w("ancillaryOptions");
            list = null;
        }
        this.cachedAncillaryOptions = list;
        HashMap<Integer, List<String>> map2 = this.ancillaryOptionsPerJourney;
        if (map2 == null) {
            Intrinsics.m123828w("ancillaryOptionsPerJourney");
            map2 = null;
        }
        List<String> list2 = map2.get(Integer.valueOf(travelerIndex));
        List<String> listT1 = list2 != null ? CollectionsKt.m123358t1(list2) : null;
        if (onBaggageSteppedAncillaryAction instanceof AbstractC78815g.OnAncillaryCheckedChanged) {
            AbstractC78815g.OnAncillaryCheckedChanged onAncillaryCheckedChanged = (AbstractC78815g.OnAncillaryCheckedChanged) onBaggageSteppedAncillaryAction;
            isSelected = onAncillaryCheckedChanged.getIsSelected();
            m272248X3(onAncillaryCheckedChanged.getIsSelected(), onAncillaryCheckedChanged.getCurrentSelectedIndex(), onAncillaryCheckedChanged.m247492c(), travelerIndex);
            if (!onAncillaryCheckedChanged.getIsSelected()) {
                int currentSelectedIndex = onAncillaryCheckedChanged.getCurrentSelectedIndex();
                Integer num = (Integer) CollectionsKt.m123305H0(onAncillaryCheckedChanged.m247492c().keySet());
                if (num != null && currentSelectedIndex == num.intValue()) {
                    if (listT1 != null) {
                        listT1.remove(onAncillaryCheckedChanged.getToken());
                    }
                } else if (listT1 != null) {
                    listT1.clear();
                }
            } else if (listT1 != null) {
                listT1.add(onAncillaryCheckedChanged.getToken());
            }
        } else {
            if (!(onBaggageSteppedAncillaryAction instanceof AbstractC78815g.OnBaggageWeightSelectionChanged)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC78815g.OnBaggageWeightSelectionChanged onBaggageWeightSelectionChanged = (AbstractC78815g.OnBaggageWeightSelectionChanged) onBaggageSteppedAncillaryAction;
            if (Intrinsics.m123810e(onBaggageWeightSelectionChanged.getPreviousSelectedAncillaryToken(), onBaggageWeightSelectionChanged.getNewSelectedAncillaryToken())) {
                return;
            }
            isSelected = onBaggageWeightSelectionChanged.getIsSelected();
            m272249Y3(onBaggageWeightSelectionChanged.getIsSelected(), onBaggageWeightSelectionChanged.getCurrentSelectedAncillaryIndex(), onBaggageWeightSelectionChanged.m247498c(), travelerIndex);
            if (listT1 != null) {
                listT1.remove(onBaggageWeightSelectionChanged.getPreviousSelectedAncillaryToken());
                listT1.add(onBaggageWeightSelectionChanged.getNewSelectedAncillaryToken());
            }
        }
        HashMap<Integer, List<String>> map3 = this.ancillaryOptionsPerJourney;
        if (map3 == null) {
            Intrinsics.m123828w("ancillaryOptionsPerJourney");
            map3 = null;
        }
        Integer numValueOf = Integer.valueOf(travelerIndex);
        if (listT1 == null) {
            listT1 = C41063f.m123527n();
        }
        map3.put(numValueOf, listT1);
        if (mo272218s3().getValue().get(this.journeyIndex).booleanValue()) {
            HashMap<Integer, List<String>> map4 = this.ancillaryOptionsPerJourney;
            if (map4 == null) {
                Intrinsics.m123828w("ancillaryOptionsPerJourney");
                map4 = null;
            }
            Set<Integer> setKeySet = map4.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            ArrayList<Integer> arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                Integer num2 = (Integer) obj;
                int i14 = this.firstTravelerIndex;
                if (num2 == null || num2.intValue() != i14) {
                    arrayList.add(obj);
                }
            }
            for (Integer num3 : arrayList) {
                List<String> listM123518e = map4.get(Integer.valueOf(this.firstTravelerIndex));
                if (listM123518e == null) {
                    listM123518e = C41062e.m123518e("");
                }
                map4.put(num3, listM123518e);
            }
        }
        List<HashMap<Integer, List<String>>> list3 = this.ancillaryOptions;
        if (list3 == null) {
            Intrinsics.m123828w("ancillaryOptions");
            list3 = null;
        }
        int i15 = this.journeyIndex;
        HashMap<Integer, List<String>> map5 = this.ancillaryOptionsPerJourney;
        if (map5 == null) {
            Intrinsics.m123828w("ancillaryOptionsPerJourney");
        } else {
            map = map5;
        }
        list3.set(i15, map);
        m272241W3(this, tracking, false, isSelected, viewState, 2, null);
    }

    @Override // z32.AbstractC86722e
    /* renamed from: v3 */
    public void mo272221v3(int selectedIndex) {
        this.journeyIndex = selectedIndex;
        List<HashMap<Integer, List<String>>> list = this.ancillaryOptions;
        if (list == null) {
            Intrinsics.m123828w("ancillaryOptions");
            list = null;
        }
        this.ancillaryOptionsPerJourney = list.get(this.journeyIndex);
    }

    @Override // z32.AbstractC86722e
    /* renamed from: w3 */
    public void mo272222w3(boolean isToggleEnabled, @NotNull InterfaceC74590v tracking, List<FlightsStandardSwitchFragment.ToggleOnAnalytic> toggleOnAnalytics, List<FlightsStandardSwitchFragment.ToggleOffAnalytic> toggleOffAnalytics, @NotNull Function1<? super AbstractC81561a, Unit> viewState) {
        List<Boolean> value;
        List<Boolean> listT1;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        InterfaceC5597e0<List<Boolean>> interfaceC5597e0 = this._toggleStates;
        do {
            value = interfaceC5597e0.getValue();
            listT1 = CollectionsKt.m123358t1(value);
            listT1.set(this.journeyIndex, Boolean.valueOf(isToggleEnabled));
        } while (!interfaceC5597e0.compareAndSet(value, listT1));
        if (!isToggleEnabled) {
            if (toggleOffAnalytics != null) {
                Iterator<T> it = toggleOffAnalytics.iterator();
                while (it.hasNext()) {
                    FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment = ((FlightsStandardSwitchFragment.ToggleOffAnalytic) it.next()).getFlightsClickStreamAnalyticsFragment();
                    String str = this.tripType;
                    if (str == null) {
                        Intrinsics.m123828w("tripType");
                        str = null;
                    }
                    C78811c.m247482g(tracking, flightsClickStreamAnalyticsFragment, str);
                }
                return;
            }
            return;
        }
        List<HashMap<Integer, List<String>>> list = this.ancillaryOptions;
        if (list == null) {
            Intrinsics.m123828w("ancillaryOptions");
            list = null;
        }
        this.cachedAncillaryOptions = list;
        HashMap<Integer, List<String>> map = this.ancillaryOptionsPerJourney;
        if (map == null) {
            Intrinsics.m123828w("ancillaryOptionsPerJourney");
            map = null;
        }
        Iterator<Map.Entry<Integer, List<String>>> it4 = map.entrySet().iterator();
        while (it4.hasNext()) {
            int iIntValue = it4.next().getKey().intValue();
            if (iIntValue != this.firstTravelerIndex) {
                HashMap<Integer, List<String>> map2 = this.ancillaryOptionsPerJourney;
                if (map2 == null) {
                    Intrinsics.m123828w("ancillaryOptionsPerJourney");
                    map2 = null;
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                HashMap<Integer, List<String>> map3 = this.ancillaryOptionsPerJourney;
                if (map3 == null) {
                    Intrinsics.m123828w("ancillaryOptionsPerJourney");
                    map3 = null;
                }
                List<String> listM123518e = map3.get(Integer.valueOf(this.firstTravelerIndex));
                if (listM123518e == null) {
                    listM123518e = C41062e.m123518e("");
                }
                map2.put(numValueOf, listM123518e);
            }
        }
        List<HashMap<Integer, List<String>>> list2 = this.ancillaryOptions;
        if (list2 == null) {
            Intrinsics.m123828w("ancillaryOptions");
            list2 = null;
        }
        int i14 = this.journeyIndex;
        HashMap<Integer, List<String>> map4 = this.ancillaryOptionsPerJourney;
        if (map4 == null) {
            Intrinsics.m123828w("ancillaryOptionsPerJourney");
            map4 = null;
        }
        list2.set(i14, map4);
        m272251a4();
        if (toggleOnAnalytics != null) {
            Iterator<T> it5 = toggleOnAnalytics.iterator();
            while (it5.hasNext()) {
                FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment2 = ((FlightsStandardSwitchFragment.ToggleOnAnalytic) it5.next()).getFlightsClickStreamAnalyticsFragment();
                String str2 = this.tripType;
                if (str2 == null) {
                    Intrinsics.m123828w("tripType");
                    str2 = null;
                }
                C78811c.m247482g(tracking, flightsClickStreamAnalyticsFragment2, str2);
            }
        }
        m272241W3(this, tracking, true, false, viewState, 4, null);
    }

    @Override // z32.AbstractC86722e
    /* renamed from: x3 */
    public void mo272223x3() {
        m272242Q3();
    }

    @Override // z32.AbstractC86722e
    /* renamed from: y3 */
    public void mo272224y3() {
        if (canRetryNetworkCall()) {
            m272242Q3();
        }
    }

    @Override // z32.AbstractC86722e
    /* renamed from: z3 */
    public void mo272225z3(@NotNull String tripType) {
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.tripType = tripType;
    }
}
