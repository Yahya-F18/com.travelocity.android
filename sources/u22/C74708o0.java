package u22;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import cr.BaggageAncillaryDetailsFooterQuery;
import cr.BaggageAncillaryDetailsLoadedQuery;
import cr.FlightsAncillaryBagUpdateMutation;
import du3.C23268a;
import e52.C24080m0;
import er.FlightSelectableBaggageAncillaryFragment;
import er.FlightSelectableBaggageAncillaryOptionFragment;
import er.FlightsActionCheckboxFragment;
import er.FlightsBaggageAncillariesPerTravelerFragment;
import er.FlightsBaggageAncillaryFooterFragment;
import er.FlightsBaggageAvailableFlightLegSelectionFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import ma.AbstractC46506w0;
import md0.AncillaryJourneySelectionsInput;
import md0.ContextInput;
import md0.EnumC46789an;
import md0.EnumC51946zk;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.ShoppingContextInput;
import md0.TravellerAncillarySelectionInput;
import md0.bz0;
import md0.i91;
import md0.kl0;
import md0.p01;
import o22.AbstractC56850a;
import o22.C56851b;
import o22.JourneyFooterButton;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsDialogFragment;
import p689w1.EnumC78664a;
import p760y0.SnapshotStateMap;
import uz2.AbstractC76863d;
import v22.AncillaryOption;
import v22.AncillaryOptions;
import v22.BagSelection;
import v22.BaggageDetailsData;
import v22.C77197g;
import v22.FlightsBaggageAncillaryDetailsLoadedData;
import v22.JourneySelection;
import v22.SelectedAncillary;
import v22.TravelerAncillary;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightBaggageViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001aH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002¢\u0006\u0004\b.\u0010/J!\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u001a2\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u0002062\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001aH\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b>\u0010+J+\u0010D\u001a\u00020\u000b2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020-0?2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0AH\u0000¢\u0006\u0004\bD\u0010EJE\u0010O\u001a\u00020\u000b2\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\"2\u0006\u0010)\u001a\u00020(2\b\u0010N\u001a\u0004\u0018\u00010MH\u0000¢\u0006\u0004\bO\u0010PJ\u001f\u0010S\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020Q2\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\bS\u0010TJ7\u0010Y\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u00062\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b[\u0010+J\u000f\u0010\\\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\\\u0010\u0003J\u0017\u0010]\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b]\u0010+J\u001f\u0010^\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b^\u0010_R$\u0010L\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010i\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bf\u0010a\u001a\u0004\bg\u0010c\"\u0004\bh\u0010eR\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020-0?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020\u001e0p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\"\u0010u\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000200\u0018\u00010,0p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010rR\u0018\u0010x\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010~\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010aR0\u0010\u0083\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u0002090\u007f0p8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u0080\u0001\u0010r\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R,\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008d\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010aR,\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R)\u0010\u009c\u0001\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R'\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u009d\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001*\u0006\b \u0001\u0010¡\u0001R.\u0010¥\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000200\u0018\u00010,0p8@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b£\u0001\u0010\u0082\u0001*\u0006\b¤\u0001\u0010¡\u0001¨\u0006¦\u0001"}, m122960d2 = {"Lu22/o0;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lcr/b$i;", "journey", "", "journeyIndex", "", "Lv22/n;", "bagSelectionJourneyList", "", "I3", "(Lcr/b$i;ILjava/util/List;)V", "Ler/a0$a;", "traveler", "Lv22/q;", "ancillariesPerTravelerList", "J3", "(Ler/a0$a;Ljava/util/List;)V", "Ler/r$a;", "ancillary", "Lv22/a;", "ancillaryOptionList", "G3", "(Ler/r$a;Ljava/util/List;)V", "", "firstTravelerAncillaries", "O3", "(Ljava/util/List;)V", "Lv22/f;", "R3", "()Lv22/f;", "state", "", "F3", "(Lv22/f;)Ljava/lang/String;", "Lmd0/yk;", "E3", "()Ljava/util/List;", "Lmd0/u40;", "contextInput", "U3", "(Lmd0/u40;)V", "Luz2/d;", "Lcr/a$c;", "V3", "(Luz2/d;)V", "Lo22/a;", "footer", "Lo22/r;", "z3", "(Lo22/a;)Ljava/util/List;", "ancillaryJourneySelectionsInputList", "Lmd0/u21;", "D3", "(Ljava/util/List;)Lmd0/u21;", "", "continueBooking", "Lu22/c0;", "u3", "(Z)Lu22/c0;", "T3", "La03/n;", "selectionViewModel", "La03/e;", "Lcr/c$b;", "bookingViewModel", "K3", "(La03/n;La03/e;)V", "Lmd0/zk;", "ancillaryShoppingPath", "Lmd0/v21;", "flightsDetailComponentsCriteriaInput", "Lcr/b$f;", "flightsAncillary", "journeyContinuationId", "Lmd0/db3;", "shoppingContextInput", "H3", "(Lmd0/zk;Lmd0/v21;Lcr/b$f;Ljava/lang/String;Lmd0/u40;Lmd0/db3;)V", "Lw1/a;", "toggleState", "S3", "(Lw1/a;Lmd0/u40;)V", "travelerIndex", "Lv22/b;", "ancillaryOptions", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "N3", "(IILv22/b;ILmd0/u40;)V", "t3", "M3", "L3", "W3", "(ILmd0/u40;)V", "d", "Ljava/lang/String;", "getJourneyContinuationId$flights_productionRelease", "()Ljava/lang/String;", "setJourneyContinuationId$flights_productionRelease", "(Ljava/lang/String;)V", "e", "getOfferIdentifier$flights_productionRelease", "setOfferIdentifier$flights_productionRelease", "offerIdentifier", PhoneLaunchActivity.TAG, "La03/n;", "g", "La03/e;", "h", "Lcr/b$f;", "Law3/e0;", "i", "Law3/e0;", "_baggageSelectionState", "j", "_baggageFooterUpdateQueryResultState", "k", "Lmd0/zk;", "baggageAncillaryShoppingPath", "l", "Lmd0/db3;", "m", "Lmd0/v21;", "n", "oldStateIdentifier", "Ly0/x;", "o", "C3", "()Law3/e0;", "dialogState", "Lcr/b$g;", "p", "Lcr/b$g;", "getDialogFragment$flights_productionRelease", "()Lcr/b$g;", "Q3", "(Lcr/b$g;)V", "dialogFragment", "q", "initialStateIdentifier", "Lu22/b;", "r", "Lu22/b;", "y3", "()Lu22/b;", "P3", "(Lu22/b;)V", "ancillarySelectionDataModel", "s", "Z", "getBookingCallInProgress", "()Z", "setBookingCallInProgress", "(Z)V", "bookingCallInProgress", "Law3/s0;", "B3", "()Law3/s0;", "getBaggageSelectionState$flights_productionRelease$delegate", "(Lu22/o0;)Ljava/lang/Object;", "baggageSelectionState", "A3", "getBaggageFooterUpdateQueryResultState$flights_productionRelease$delegate", "baggageFooterUpdateQueryResultState", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u22.o0 */
/* loaded from: classes19.dex */
public final class C74708o0 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public String journeyContinuationId;

    /* renamed from: e, reason: from kotlin metadata */
    public String offerIdentifier;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC0087n<BaggageAncillaryDetailsFooterQuery.Data> selectionViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC0078e<FlightsAncillaryBagUpdateMutation.Data> bookingViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    public BaggageAncillaryDetailsLoadedQuery.FlightsAncillary flightsAncillary;

    /* renamed from: k, reason: from kotlin metadata */
    public EnumC51946zk baggageAncillaryShoppingPath;

    /* renamed from: l, reason: from kotlin metadata */
    public ShoppingContextInput shoppingContextInput;

    /* renamed from: m, reason: from kotlin metadata */
    public FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput;

    /* renamed from: p, reason: from kotlin metadata */
    public BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog dialogFragment;

    /* renamed from: r, reason: from kotlin metadata */
    public AncillaryBaggageSelectionDataModel ancillarySelectionDataModel;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean bookingCallInProgress;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<BagSelection> _baggageSelectionState = C5629u0.m25784a(new BagSelection(0, new ArrayList()));

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<AbstractC56850a>> _baggageFooterUpdateQueryResultState = C5629u0.m25784a(null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String oldStateIdentifier = "init";

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<SnapshotStateMap<String, Boolean>> dialogState = C5629u0.m25784a(C24080m0.f85030a.m70969b());

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String initialStateIdentifier = "";

    /* compiled from: FlightBaggageViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u22.o0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f302067a;

        static {
            int[] iArr = new int[EnumC74684c0.values().length];
            try {
                iArr[EnumC74684c0.f301979d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC74684c0.f301980e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f302067a = iArr;
        }
    }

    /* compiled from: FlightBaggageViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightBaggageViewModel$callFooterMutation$1", m123675f = "FlightBaggageViewModel.kt", m123676l = {451}, m123677m = "invokeSuspend")
    /* renamed from: u22.o0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f302068d;

        /* compiled from: FlightBaggageViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: u22.o0$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C74708o0 f302070d;

            public a(C74708o0 c74708o0) {
                this.f302070d = c74708o0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Function1<AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data>, Unit> function1M234865f;
                AncillaryBaggageSelectionDataModel ancillarySelectionDataModel = this.f302070d.getAncillarySelectionDataModel();
                if (ancillarySelectionDataModel != null && (function1M234865f = ancillarySelectionDataModel.m234865f()) != null) {
                    function1M234865f.invoke(abstractC76863d);
                }
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C74708o0.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f302068d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0078e interfaceC0078e = C74708o0.this.bookingViewModel;
                if (interfaceC0078e == null) {
                    Intrinsics.m123828w("bookingViewModel");
                    interfaceC0078e = null;
                }
                InterfaceC5625s0 state = interfaceC0078e.getState();
                a aVar = new a(C74708o0.this);
                this.f302068d = 1;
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

    /* compiled from: FlightBaggageViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightBaggageViewModel$initViewModels$1", m123675f = "FlightBaggageViewModel.kt", m123676l = {76}, m123677m = "invokeSuspend")
    /* renamed from: u22.o0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f302071d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<BaggageAncillaryDetailsFooterQuery.Data> f302072e;

        /* renamed from: f */
        public final /* synthetic */ C74708o0 f302073f;

        /* compiled from: FlightBaggageViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: u22.o0$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C74708o0 f302074d;

            public a(C74708o0 c74708o0) {
                this.f302074d = c74708o0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<BaggageAncillaryDetailsFooterQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f302074d.m234923V3(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC0087n<BaggageAncillaryDetailsFooterQuery.Data> interfaceC0087n, C74708o0 c74708o0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f302072e = interfaceC0087n;
            this.f302073f = c74708o0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f302072e, this.f302073f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f302071d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 state = this.f302072e.getState();
                a aVar = new a(this.f302073f);
                this.f302071d = 1;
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: v3 */
    public static final int m234899v3(AncillaryOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m242356e().getValue().intValue();
    }

    /* renamed from: w3 */
    public static final List m234900w3(JourneySelection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m242401a();
    }

    /* renamed from: x3 */
    public static final List m234901x3(TravelerAncillary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m242408a();
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC5597e0<AbstractC76863d<AbstractC56850a>> m234902A3() {
        return this._baggageFooterUpdateQueryResultState;
    }

    @NotNull
    /* renamed from: B3 */
    public final InterfaceC5625s0<BagSelection> m234903B3() {
        return this._baggageSelectionState;
    }

    @NotNull
    /* renamed from: C3 */
    public final InterfaceC5597e0<SnapshotStateMap<String, Boolean>> m234904C3() {
        return this.dialogState;
    }

    /* renamed from: D3 */
    public final FlightsDetailAncillaryUpdateCriteriaInput m234905D3(List<AncillaryJourneySelectionsInput> ancillaryJourneySelectionsInputList) {
        String str = this.journeyContinuationId;
        String str2 = str == null ? "" : str;
        EnumC51946zk enumC51946zk = this.baggageAncillaryShoppingPath;
        AbstractC46506w0 abstractC46506w0M146517a = enumC51946zk == null ? AbstractC46506w0.INSTANCE.m146517a() : AbstractC46506w0.INSTANCE.m146518b(enumC51946zk);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(p01.f197415h);
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(ancillaryJourneySelectionsInputList);
        AbstractC46506w0.Present presentM146518b = companion.m146518b(this.flightsDetailComponentsCriteriaInput);
        String str3 = this.offerIdentifier;
        return new FlightsDetailAncillaryUpdateCriteriaInput(C41063f.m123527n(), abstractC46506w0M146519c2, abstractC46506w0M146517a, abstractC46506w0M146519c, companion.m146519c(null), presentM146518b, str2, str3 == null ? "" : str3);
    }

    /* renamed from: E3 */
    public final List<AncillaryJourneySelectionsInput> m234906E3() {
        BagSelection value = this._baggageSelectionState.getValue();
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : value.m242369a()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList.add(new AncillaryJourneySelectionsInput(i14, null, arrayList2, 2, null));
            for (TravelerAncillary travelerAncillary : ((JourneySelection) obj).m242401a()) {
                ArrayList arrayList3 = new ArrayList();
                for (AncillaryOption ancillaryOption : travelerAncillary.m242408a()) {
                    arrayList3.add(ancillaryOption.m242352a().get(ancillaryOption.m242356e().getValue().intValue()).getAncillaryToken());
                }
                arrayList2.add(new TravellerAncillarySelectionInput(arrayList3, travelerAncillary.getTravelerIndex()));
            }
            i14 = i15;
        }
        return arrayList;
    }

    /* renamed from: F3 */
    public final String m234907F3(BagSelection state) {
        StringBuffer stringBuffer = new StringBuffer();
        for (JourneySelection journeySelection : state.m242369a()) {
            stringBuffer.append(journeySelection.getJourneyIndex());
            for (TravelerAncillary travelerAncillary : journeySelection.m242401a()) {
                stringBuffer.append(travelerAncillary.getTravelerIndex());
                Iterator<AncillaryOption> it = travelerAncillary.m242408a().iterator();
                while (it.hasNext()) {
                    stringBuffer.append(it.next().m242356e().getValue().intValue());
                }
            }
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "with(...)");
        return string;
    }

    /* renamed from: G3 */
    public final void m234908G3(FlightsBaggageAncillariesPerTravelerFragment.AncillaryOption ancillary, List<AncillaryOption> ancillaryOptionList) {
        Object next;
        FlightSelectableBaggageAncillaryOptionFragment flightSelectableBaggageAncillaryOptionFragment;
        FlightSelectableBaggageAncillaryFragment flightSelectableBaggageAncillaryFragment = ancillary.getFlightSelectableBaggageAncillaryFragment();
        List<FlightSelectableBaggageAncillaryFragment.Option> listM75578e = flightSelectableBaggageAncillaryFragment.m75578e();
        List<FlightSelectableBaggageAncillaryFragment.Option> list = listM75578e;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m123810e(((FlightSelectableBaggageAncillaryFragment.Option) next).getFlightSelectableBaggageAncillaryOptionFragment().getValue(), flightSelectableBaggageAncillaryFragment.getSelected())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        List<AncillaryOption> list2 = ancillaryOptionList;
        EnumC46789an baggageType = flightSelectableBaggageAncillaryFragment.getBaggageType();
        String groupName = flightSelectableBaggageAncillaryFragment.getGroupName();
        bz0 optionType = flightSelectableBaggageAncillaryFragment.getOptionType();
        InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Integer.valueOf(CollectionsKt.m123369z0(listM75578e, (FlightSelectableBaggageAncillaryFragment.Option) next)), null, 2, null);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (FlightSelectableBaggageAncillaryFragment.Option option : list) {
            arrayList.add(new SelectedAncillary(listM75578e.indexOf(option), option.getFlightSelectableBaggageAncillaryOptionFragment().getValue(), option.getFlightSelectableBaggageAncillaryOptionFragment().getSelectableAncillaryToken()));
        }
        FlightSelectableBaggageAncillaryFragment.Option option2 = (FlightSelectableBaggageAncillaryFragment.Option) CollectionsKt.firstOrNull(listM75578e);
        boolean disabled = true;
        if (option2 != null && (flightSelectableBaggageAncillaryOptionFragment = option2.getFlightSelectableBaggageAncillaryOptionFragment()) != null) {
            disabled = true ^ flightSelectableBaggageAncillaryOptionFragment.getDisabled();
        }
        list2.add(new AncillaryOption(baggageType, groupName, optionType, interfaceC53449i1M167685f, arrayList, disabled));
    }

    /* renamed from: H3 */
    public final void m234909H3(EnumC51946zk ancillaryShoppingPath, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, @NotNull BaggageAncillaryDetailsLoadedQuery.FlightsAncillary flightsAncillary, @NotNull String journeyContinuationId, @NotNull ContextInput contextInput, ShoppingContextInput shoppingContextInput) {
        List<BaggageAncillaryDetailsLoadedQuery.JourneyAncillaryDetail> listM123527n;
        BaggageDetailsData baggageDetailsDataM242375e;
        FlightsBaggageAncillaryDetailsLoadedData ancillaryDetailsLoadedData;
        BaggageAncillaryDetailsLoadedQuery.OnFlightsBaggageAncillaryDetailsLoaded onFlightsBaggageAncillaryDetailsLoaded;
        BaggageAncillaryDetailsLoadedQuery.Content content;
        Intrinsics.checkNotNullParameter(flightsAncillary, "flightsAncillary");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this.flightsAncillary = flightsAncillary;
        BaggageAncillaryDetailsLoadedQuery.BaggageDetails baggageDetails = flightsAncillary.getBaggageDetails();
        if (baggageDetails == null || (onFlightsBaggageAncillaryDetailsLoaded = baggageDetails.getOnFlightsBaggageAncillaryDetailsLoaded()) == null || (content = onFlightsBaggageAncillaryDetailsLoaded.getContent()) == null || (listM123527n = content.m59894b()) == null) {
            listM123527n = C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        this.baggageAncillaryShoppingPath = ancillaryShoppingPath;
        this.flightsDetailComponentsCriteriaInput = flightsDetailComponentsCriteriaInput;
        this.shoppingContextInput = shoppingContextInput;
        Iterator<T> it = listM123527n.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            m234910I3((BaggageAncillaryDetailsLoadedQuery.JourneyAncillaryDetail) it.next(), i14, arrayList);
            i14++;
        }
        this._baggageSelectionState.setValue(new BagSelection(0, arrayList));
        BaggageAncillaryDetailsLoadedQuery.BaggageDetails baggageDetails2 = flightsAncillary.getBaggageDetails();
        this.offerIdentifier = (baggageDetails2 == null || (baggageDetailsDataM242375e = C77197g.m242375e(baggageDetails2)) == null || (ancillaryDetailsLoadedData = baggageDetailsDataM242375e.getAncillaryDetailsLoadedData()) == null) ? null : ancillaryDetailsLoadedData.getOfferIdentifier();
        this.journeyContinuationId = journeyContinuationId;
        m234922U3(contextInput);
        this.initialStateIdentifier = m234907F3(m234903B3().getValue());
    }

    /* renamed from: I3 */
    public final void m234910I3(BaggageAncillaryDetailsLoadedQuery.JourneyAncillaryDetail journey, int journeyIndex, List<JourneySelection> bagSelectionJourneyList) {
        List<FlightsBaggageAvailableFlightLegSelectionFragment.AncillariesPerTravelerList> listM123527n;
        FlightsBaggageAvailableFlightLegSelectionFragment.ApplySameAncillaryCheckBox applySameAncillaryCheckBox;
        FlightsActionCheckboxFragment flightsActionCheckboxFragment;
        BaggageAncillaryDetailsLoadedQuery.JourneyContent journeyContent;
        BaggageAncillaryDetailsLoadedQuery.OnFlightsJourneyBaggageSelectionSuccess onFlightsJourneyBaggageSelectionSuccess = journey.getOnFlightsJourneyBaggageSelectionSuccess();
        FlightsBaggageAvailableFlightLegSelectionFragment flightsBaggageAvailableFlightLegSelectionFragment = (onFlightsJourneyBaggageSelectionSuccess == null || (journeyContent = onFlightsJourneyBaggageSelectionSuccess.getJourneyContent()) == null) ? null : journeyContent.getFlightsBaggageAvailableFlightLegSelectionFragment();
        kl0 state = (flightsBaggageAvailableFlightLegSelectionFragment == null || (applySameAncillaryCheckBox = flightsBaggageAvailableFlightLegSelectionFragment.getApplySameAncillaryCheckBox()) == null || (flightsActionCheckboxFragment = applySameAncillaryCheckBox.getFlightsActionCheckboxFragment()) == null) ? null : flightsActionCheckboxFragment.getState();
        ArrayList arrayList = new ArrayList();
        bagSelectionJourneyList.add(new JourneySelection(journeyIndex, C53513x2.m167685f(state == kl0.f194392g ? EnumC78664a.On : EnumC78664a.Off, null, 2, null), arrayList));
        if (flightsBaggageAvailableFlightLegSelectionFragment == null || (listM123527n = flightsBaggageAvailableFlightLegSelectionFragment.m75584b()) == null) {
            listM123527n = C41063f.m123527n();
        }
        Iterator<FlightsBaggageAvailableFlightLegSelectionFragment.AncillariesPerTravelerList> it = listM123527n.iterator();
        while (it.hasNext()) {
            m234911J3(it.next(), arrayList);
        }
    }

    /* renamed from: J3 */
    public final void m234911J3(FlightsBaggageAvailableFlightLegSelectionFragment.AncillariesPerTravelerList traveler, List<TravelerAncillary> ancillariesPerTravelerList) {
        FlightsBaggageAncillariesPerTravelerFragment flightsBaggageAncillariesPerTravelerFragment = traveler.getFlightsBaggageAncillariesPerTravelerFragment();
        ArrayList arrayList = new ArrayList();
        List<TravelerAncillary> list = ancillariesPerTravelerList;
        String travellerIdentifier = flightsBaggageAncillariesPerTravelerFragment.getTravellerIdentifier();
        if (travellerIdentifier == null) {
            travellerIdentifier = "";
        }
        list.add(new TravelerAncillary(flightsBaggageAncillariesPerTravelerFragment.getTravelerIndex(), travellerIdentifier, arrayList));
        List<FlightsBaggageAncillariesPerTravelerFragment.AncillaryOption> listM75679a = flightsBaggageAncillariesPerTravelerFragment.m75679a();
        if (listM75679a == null) {
            listM75679a = C41063f.m123527n();
        }
        Iterator<FlightsBaggageAncillariesPerTravelerFragment.AncillaryOption> it = listM75679a.iterator();
        while (it.hasNext()) {
            m234908G3(it.next(), arrayList);
        }
    }

    /* renamed from: K3 */
    public final void m234912K3(@NotNull InterfaceC0087n<BaggageAncillaryDetailsFooterQuery.Data> selectionViewModel, @NotNull InterfaceC0078e<FlightsAncillaryBagUpdateMutation.Data> bookingViewModel) {
        Intrinsics.checkNotNullParameter(selectionViewModel, "selectionViewModel");
        Intrinsics.checkNotNullParameter(bookingViewModel, "bookingViewModel");
        this.selectionViewModel = selectionViewModel;
        this.bookingViewModel = bookingViewModel;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(selectionViewModel, this, null), 3, null);
    }

    /* renamed from: L3 */
    public final void m234913L3(@NotNull ContextInput contextInput) {
        Function0<Unit> function0M234866g;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        if (!Intrinsics.m123810e(this.initialStateIdentifier, m234907F3(m234903B3().getValue()))) {
            m234921T3(contextInput);
            return;
        }
        AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel = this.ancillarySelectionDataModel;
        if (ancillaryBaggageSelectionDataModel == null || (function0M234866g = ancillaryBaggageSelectionDataModel.m234866g()) == null) {
            return;
        }
        function0M234866g.invoke();
    }

    /* renamed from: M3 */
    public final void m234914M3() {
        FlightsDialogFragment flightsDialogFragmentM242377g;
        FlightsDialogFragment flightsDialogFragmentM242382l;
        Function0<Unit> function0M234866g;
        int i14 = a.f302067a[m234926u3(false).ordinal()];
        if (i14 == 1) {
            BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog = this.dialogFragment;
            if (flightsAncillaryDialog == null || (flightsDialogFragmentM242377g = C77197g.m242377g(flightsAncillaryDialog)) == null) {
                return;
            }
            C24080m0.f85030a.m70970c(flightsDialogFragmentM242377g.getDialogId().name(), this.dialogState.getValue());
            return;
        }
        if (i14 != 2) {
            AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel = this.ancillarySelectionDataModel;
            if (ancillaryBaggageSelectionDataModel == null || (function0M234866g = ancillaryBaggageSelectionDataModel.m234866g()) == null) {
                return;
            }
            function0M234866g.invoke();
            return;
        }
        BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog2 = this.dialogFragment;
        if (flightsAncillaryDialog2 == null || (flightsDialogFragmentM242382l = C77197g.m242382l(flightsAncillaryDialog2)) == null) {
            return;
        }
        C24080m0.f85030a.m70970c(flightsDialogFragmentM242382l.getDialogId().name(), this.dialogState.getValue());
    }

    /* renamed from: N3 */
    public final void m234915N3(int journeyIndex, int travelerIndex, @NotNull AncillaryOptions ancillaryOptions, int selectedIndex, @NotNull ContextInput contextInput) {
        Object next;
        Intrinsics.checkNotNullParameter(ancillaryOptions, "ancillaryOptions");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        JourneySelection journeySelection = m234903B3().getValue().m242369a().get(journeyIndex);
        TravelerAncillary travelerAncillary = journeySelection.m242401a().get(travelerIndex);
        Iterator<T> it = travelerAncillary.m242408a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((AncillaryOption) next).getGroupName(), ancillaryOptions.getGroupName())) {
                    break;
                }
            }
        }
        AncillaryOption ancillaryOption = (AncillaryOption) next;
        if (ancillaryOption != null) {
            ancillaryOption.m242356e().setValue(Integer.valueOf(selectedIndex));
        }
        int iZ0 = CollectionsKt.m123369z0(travelerAncillary.m242408a(), ancillaryOption);
        int size = travelerAncillary.m242408a().size() - 1;
        int i14 = iZ0 + 1;
        if (selectedIndex == 0 && size > iZ0) {
            int size2 = travelerAncillary.m242408a().size();
            while (i14 < size2) {
                AncillaryOption ancillaryOption2 = travelerAncillary.m242408a().get(i14);
                if (travelerAncillary.m242408a().get(i14 - 1).getBaggageType() != ancillaryOption2.getBaggageType()) {
                    break;
                }
                ancillaryOption2.m242356e().setValue(0);
                ancillaryOption2.m242358g(false);
                i14++;
            }
        } else if (selectedIndex > 0 && size > iZ0) {
            travelerAncillary.m242408a().get(i14).m242358g(true);
        }
        if (journeySelection.m242402b().getValue() == EnumC78664a.On) {
            BagSelection value = m234903B3().getValue();
            m234916O3(((TravelerAncillary) CollectionsKt.m123361v0(value.m242369a().get(value.getSelectedJourney()).m242401a())).m242408a());
        }
        this._baggageSelectionState.setValue(m234919R3());
        m234922U3(contextInput);
    }

    /* renamed from: O3 */
    public final void m234916O3(List<AncillaryOption> firstTravelerAncillaries) {
        BagSelection value = m234903B3().getValue();
        JourneySelection journeySelection = value.m242369a().get(value.getSelectedJourney());
        if (journeySelection.m242401a().size() <= 1) {
            return;
        }
        int size = journeySelection.m242401a().size();
        for (int i14 = 1; i14 < size; i14++) {
            int i15 = 0;
            for (AncillaryOption ancillaryOption : journeySelection.m242401a().get(i14).m242408a()) {
                ancillaryOption.m242356e().setValue(firstTravelerAncillaries.get(i15).m242356e().getValue());
                ancillaryOption.m242358g(firstTravelerAncillaries.get(i15).getIsEnabled());
                i15++;
            }
        }
    }

    /* renamed from: P3 */
    public final void m234917P3(AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel) {
        this.ancillarySelectionDataModel = ancillaryBaggageSelectionDataModel;
    }

    /* renamed from: Q3 */
    public final void m234918Q3(BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog) {
        this.dialogFragment = flightsAncillaryDialog;
    }

    /* renamed from: R3 */
    public final BagSelection m234919R3() {
        BagSelection value = m234903B3().getValue();
        ArrayList arrayList = new ArrayList();
        BagSelection bagSelection = new BagSelection(value.getSelectedJourney(), arrayList);
        for (JourneySelection journeySelection : value.m242369a()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList.add(new JourneySelection(journeySelection.getJourneyIndex(), C53513x2.m167685f(journeySelection.m242402b().getValue(), null, 2, null), arrayList2));
            for (TravelerAncillary travelerAncillary : journeySelection.m242401a()) {
                ArrayList arrayList3 = new ArrayList();
                arrayList2.add(new TravelerAncillary(travelerAncillary.getTravelerIndex(), travelerAncillary.getTravelerIdentifier(), arrayList3));
                for (AncillaryOption ancillaryOption : travelerAncillary.m242408a()) {
                    arrayList3.add(new AncillaryOption(ancillaryOption.getBaggageType(), ancillaryOption.getGroupName(), ancillaryOption.getOptionType(), C53513x2.m167685f(ancillaryOption.m242356e().getValue(), null, 2, null), ancillaryOption.m242352a(), ancillaryOption.getIsEnabled()));
                }
            }
        }
        return bagSelection;
    }

    /* renamed from: S3 */
    public final void m234920S3(@NotNull EnumC78664a toggleState, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(toggleState, "toggleState");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        BagSelection value = m234903B3().getValue();
        JourneySelection journeySelection = value.m242369a().get(value.getSelectedJourney());
        if (toggleState == EnumC78664a.On) {
            m234916O3(((TravelerAncillary) CollectionsKt.m123361v0(journeySelection.m242401a())).m242408a());
        }
        value.m242369a().get(value.getSelectedJourney()).m242402b().setValue(toggleState);
        m234922U3(contextInput);
    }

    /* renamed from: T3 */
    public final void m234921T3(ContextInput contextInput) {
        FlightsDialogFragment flightsDialogFragmentM242378h;
        if (this._baggageSelectionState.getValue().getSelectedJourney() != C41063f.m123529p(this._baggageSelectionState.getValue().m242369a())) {
            int selectedJourney = this._baggageSelectionState.getValue().getSelectedJourney() + 1;
            if (selectedJourney < this._baggageSelectionState.getValue().m242369a().size()) {
                m234924W3(selectedJourney, contextInput);
                return;
            }
            return;
        }
        if (a.f302067a[m234926u3(true).ordinal()] != 2) {
            m234925t3(contextInput);
            return;
        }
        BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog = this.dialogFragment;
        if (flightsAncillaryDialog == null || (flightsDialogFragmentM242378h = C77197g.m242378h(flightsAncillaryDialog)) == null) {
            return;
        }
        C24080m0.f85030a.m70970c(flightsDialogFragmentM242378h.getDialogId().name(), this.dialogState.getValue());
    }

    /* renamed from: U3 */
    public final void m234922U3(ContextInput contextInput) {
        if (Intrinsics.m123810e(this.oldStateIdentifier, m234907F3(m234903B3().getValue()))) {
            return;
        }
        this.oldStateIdentifier = m234907F3(m234903B3().getValue());
        List<AncillaryJourneySelectionsInput> listM234906E3 = m234906E3();
        p01 p01Var = p01.f197415h;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(this.baggageAncillaryShoppingPath);
        AbstractC46506w0.Present presentM146518b = companion.m146518b(this.flightsDetailComponentsCriteriaInput);
        String str = this.journeyContinuationId;
        if (str == null) {
            str = "";
        }
        BaggageAncillaryDetailsFooterQuery baggageAncillaryDetailsFooterQuery = new BaggageAncillaryDetailsFooterQuery(contextInput, new FlightsAncillaryCriteriaInput(null, null, companion.m146518b(listM234906E3), abstractC46506w0M146519c, p01Var, null, presentM146518b, str, companion.m146519c(this.offerIdentifier), 35, null), companion.m146518b(i91.f192828g), companion.m146519c(this.shoppingContextInput));
        InterfaceC0087n<BaggageAncillaryDetailsFooterQuery.Data> interfaceC0087n = this.selectionViewModel;
        if (interfaceC0087n == null) {
            Intrinsics.m123828w("selectionViewModel");
            interfaceC0087n = null;
        }
        InterfaceC0087n.a.m243a(interfaceC0087n, baggageAncillaryDetailsFooterQuery, null, null, false, 14, null);
    }

    /* renamed from: V3 */
    public final void m234923V3(AbstractC76863d<BaggageAncillaryDetailsFooterQuery.Data> state) {
        BaggageAncillaryDetailsLoadedQuery.BaggageDetails baggageDetails;
        BaggageDetailsData baggageDetailsDataM242375e;
        FlightsBaggageAncillaryDetailsLoadedData ancillaryDetailsLoadedData;
        BaggageAncillaryDetailsFooterQuery.FlightsAncillary flightsAncillary;
        BaggageAncillaryDetailsFooterQuery.BaggageDetails baggageDetails2;
        BaggageAncillaryDetailsFooterQuery.OnFlightsBaggageAncillaryDetailsSelectionChange onFlightsBaggageAncillaryDetailsSelectionChange;
        BaggageAncillaryDetailsFooterQuery.Footer footer;
        FlightsBaggageAncillaryFooterFragment flightsBaggageAncillaryFooterFragment;
        BaggageAncillaryDetailsLoadedQuery.BaggageDetails baggageDetails3;
        BaggageDetailsData baggageDetailsDataM242375e2;
        FlightsBaggageAncillaryDetailsLoadedData ancillaryDetailsLoadedData2;
        BaggageAncillaryDetailsFooterQuery.OnFlightsBaggageAncillaryDetailsSelectionChange onFlightsBaggageAncillaryDetailsSelectionChange2;
        BaggageAncillaryDetailsFooterQuery.Footer footer2;
        FlightsBaggageAncillaryFooterFragment flightsBaggageAncillaryFooterFragment2;
        BaggageAncillaryDetailsLoadedQuery.BaggageDetails baggageDetails4;
        BaggageDetailsData baggageDetailsDataM242375e3;
        FlightsBaggageAncillaryDetailsLoadedData ancillaryDetailsLoadedData3;
        BaggageAncillaryDetailsFooterQuery.FlightsAncillary flightsAncillary2;
        BaggageAncillaryDetailsFooterQuery.BaggageDetails baggageDetails5;
        BaggageAncillaryDetailsFooterQuery.OnFlightsBaggageAncillaryDetailsSelectionChange onFlightsBaggageAncillaryDetailsSelectionChange3;
        BaggageAncillaryDetailsFooterQuery.Footer footer3;
        FlightsBaggageAncillaryFooterFragment flightsBaggageAncillaryFooterFragment3;
        AbstractC56850a footer4 = null;
        if (state instanceof AbstractC76863d.Loading) {
            BaggageAncillaryDetailsFooterQuery.Data data = (BaggageAncillaryDetailsFooterQuery.Data) ((AbstractC76863d.Loading) state).mo240752a();
            AbstractC56850a.BaggageAncillaryDetailsFooterData baggageAncillaryDetailsFooterDataM177285b = (data == null || (flightsAncillary2 = data.getFlightsAncillary()) == null || (baggageDetails5 = flightsAncillary2.getBaggageDetails()) == null || (onFlightsBaggageAncillaryDetailsSelectionChange3 = baggageDetails5.getOnFlightsBaggageAncillaryDetailsSelectionChange()) == null || (footer3 = onFlightsBaggageAncillaryDetailsSelectionChange3.getFooter()) == null || (flightsBaggageAncillaryFooterFragment3 = footer3.getFlightsBaggageAncillaryFooterFragment()) == null) ? null : C56851b.m177285b(flightsBaggageAncillaryFooterFragment3);
            if (baggageAncillaryDetailsFooterDataM177285b != null) {
                BaggageAncillaryDetailsLoadedQuery.FlightsAncillary flightsAncillary3 = this.flightsAncillary;
                baggageAncillaryDetailsFooterDataM177285b.m177278h(m234928z3((flightsAncillary3 == null || (baggageDetails4 = flightsAncillary3.getBaggageDetails()) == null || (baggageDetailsDataM242375e3 = C77197g.m242375e(baggageDetails4)) == null || (ancillaryDetailsLoadedData3 = baggageDetailsDataM242375e3.getAncillaryDetailsLoadedData()) == null) ? null : ancillaryDetailsLoadedData3.getFooter()));
            }
            this._baggageFooterUpdateQueryResultState.setValue(new AbstractC76863d.Loading(baggageAncillaryDetailsFooterDataM177285b, null, 2, null));
            Unit unit = Unit.f159932a;
            return;
        }
        if (!(state instanceof AbstractC76863d.Success)) {
            if (!(state instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            BaggageAncillaryDetailsFooterQuery.Data data2 = (BaggageAncillaryDetailsFooterQuery.Data) ((AbstractC76863d.Error) state).mo240752a();
            AbstractC56850a.BaggageAncillaryDetailsFooterData baggageAncillaryDetailsFooterDataM177285b2 = (data2 == null || (flightsAncillary = data2.getFlightsAncillary()) == null || (baggageDetails2 = flightsAncillary.getBaggageDetails()) == null || (onFlightsBaggageAncillaryDetailsSelectionChange = baggageDetails2.getOnFlightsBaggageAncillaryDetailsSelectionChange()) == null || (footer = onFlightsBaggageAncillaryDetailsSelectionChange.getFooter()) == null || (flightsBaggageAncillaryFooterFragment = footer.getFlightsBaggageAncillaryFooterFragment()) == null) ? null : C56851b.m177285b(flightsBaggageAncillaryFooterFragment);
            if (baggageAncillaryDetailsFooterDataM177285b2 != null) {
                BaggageAncillaryDetailsLoadedQuery.FlightsAncillary flightsAncillary4 = this.flightsAncillary;
                if (flightsAncillary4 != null && (baggageDetails = flightsAncillary4.getBaggageDetails()) != null && (baggageDetailsDataM242375e = C77197g.m242375e(baggageDetails)) != null && (ancillaryDetailsLoadedData = baggageDetailsDataM242375e.getAncillaryDetailsLoadedData()) != null) {
                    footer4 = ancillaryDetailsLoadedData.getFooter();
                }
                baggageAncillaryDetailsFooterDataM177285b2.m177278h(m234928z3(footer4));
            }
            new AbstractC76863d.Error(baggageAncillaryDetailsFooterDataM177285b2, new NullPointerException(), null, null, 12, null);
            return;
        }
        BaggageAncillaryDetailsFooterQuery.BaggageDetails baggageDetails6 = ((BaggageAncillaryDetailsFooterQuery.Data) ((AbstractC76863d.Success) state).mo240752a()).getFlightsAncillary().getBaggageDetails();
        AbstractC56850a.BaggageAncillaryDetailsFooterData baggageAncillaryDetailsFooterDataM177285b3 = (baggageDetails6 == null || (onFlightsBaggageAncillaryDetailsSelectionChange2 = baggageDetails6.getOnFlightsBaggageAncillaryDetailsSelectionChange()) == null || (footer2 = onFlightsBaggageAncillaryDetailsSelectionChange2.getFooter()) == null || (flightsBaggageAncillaryFooterFragment2 = footer2.getFlightsBaggageAncillaryFooterFragment()) == null) ? null : C56851b.m177285b(flightsBaggageAncillaryFooterFragment2);
        if (baggageAncillaryDetailsFooterDataM177285b3 != null) {
            BaggageAncillaryDetailsLoadedQuery.FlightsAncillary flightsAncillary5 = this.flightsAncillary;
            if (flightsAncillary5 != null && (baggageDetails3 = flightsAncillary5.getBaggageDetails()) != null && (baggageDetailsDataM242375e2 = C77197g.m242375e(baggageDetails3)) != null && (ancillaryDetailsLoadedData2 = baggageDetailsDataM242375e2.getAncillaryDetailsLoadedData()) != null) {
                footer4 = ancillaryDetailsLoadedData2.getFooter();
            }
            baggageAncillaryDetailsFooterDataM177285b3.m177278h(m234928z3(footer4));
        }
        if (baggageAncillaryDetailsFooterDataM177285b3 == null) {
            new AbstractC76863d.Error(null, new NullPointerException(), null, null, 12, null);
        } else {
            this._baggageFooterUpdateQueryResultState.setValue(new AbstractC76863d.Success(baggageAncillaryDetailsFooterDataM177285b3, false, null, null, 14, null));
            Unit unit2 = Unit.f159932a;
        }
    }

    /* renamed from: W3 */
    public final void m234924W3(int selectedIndex, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this._baggageSelectionState.setValue(m234919R3());
        this._baggageSelectionState.setValue(new BagSelection(selectedIndex, this._baggageSelectionState.getValue().m242369a()));
        m234922U3(contextInput);
    }

    /* renamed from: t3 */
    public final void m234925t3(@NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        if (this.bookingCallInProgress) {
            return;
        }
        this.bookingCallInProgress = true;
        FlightsAncillaryBagUpdateMutation flightsAncillaryBagUpdateMutation = new FlightsAncillaryBagUpdateMutation(contextInput, m234905D3(m234906E3()), AbstractC46506w0.INSTANCE.m146519c(this.shoppingContextInput), null, 8, null);
        InterfaceC0078e<FlightsAncillaryBagUpdateMutation.Data> interfaceC0078e = this.bookingViewModel;
        if (interfaceC0078e == null) {
            Intrinsics.m123828w("bookingViewModel");
            interfaceC0078e = null;
        }
        InterfaceC0078e.a.m222a(interfaceC0078e, flightsAncillaryBagUpdateMutation, null, 2, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
    }

    /* renamed from: u3 */
    public final EnumC74684c0 m234926u3(boolean continueBooking) {
        String strM234907F3 = m234907F3(m234903B3().getValue());
        List listM130130J = SequencesKt___SequencesKt.m130130J(SequencesKt___SequencesKt.m130121A(SequencesKt__SequencesKt.m130114h(SequencesKt___SequencesKt.m130121A(SequencesKt__SequencesKt.m130114h(SequencesKt___SequencesKt.m130121A(CollectionsKt.m123333h0(this._baggageSelectionState.getValue().m242369a()), new Function1() { // from class: u22.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C74708o0.m234900w3((JourneySelection) obj);
            }
        })), new Function1() { // from class: u22.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C74708o0.m234901x3((TravelerAncillary) obj);
            }
        })), new Function1() { // from class: u22.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C74708o0.m234899v3((AncillaryOption) obj));
            }
        }));
        if (continueBooking) {
            List list = listM130130J;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Number) it.next()).intValue() > 0) {
                        return EnumC74684c0.f301979d;
                    }
                }
            }
            return EnumC74684c0.f301980e;
        }
        if (Intrinsics.m123810e(this.initialStateIdentifier, strM234907F3)) {
            return EnumC74684c0.f301981f;
        }
        List list2 = listM130130J;
        boolean z14 = list2 instanceof Collection;
        if (!z14 || !list2.isEmpty()) {
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                if (((Number) it4.next()).intValue() <= 0) {
                    if (!z14 || !list2.isEmpty()) {
                        Iterator it5 = list2.iterator();
                        while (it5.hasNext()) {
                            if (((Number) it5.next()).intValue() == 0) {
                                return EnumC74684c0.f301980e;
                            }
                        }
                    }
                    return EnumC74684c0.f301981f;
                }
            }
        }
        return EnumC74684c0.f301979d;
    }

    /* renamed from: y3, reason: from getter */
    public final AncillaryBaggageSelectionDataModel getAncillarySelectionDataModel() {
        return this.ancillarySelectionDataModel;
    }

    /* renamed from: z3 */
    public final List<JourneyFooterButton> m234928z3(AbstractC56850a footer) {
        if (footer == null || !footer.m177271a()) {
            return C41063f.m123527n();
        }
        Intrinsics.m123813h(footer, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.ancillary.common.journeyfooter.AncillaryDetailsFooterData.BaggageAncillaryDetailsFooterData");
        return ((AbstractC56850a.BaggageAncillaryDetailsFooterData) footer).m177273c();
    }
}
