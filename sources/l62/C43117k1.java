package l62;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import as.FlightsExperienceActionButtonFragment;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import c32.EnumC7468c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.FlightsActionAnalytics;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.InsuranceCriteriaInput;
import md0.ShoppingContextInput;
import md0.f81;
import md0.vr0;
import o62.C57030a;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientSideAnalyticsFragment;
import p415lq.FlightsSelectionActionFragment;
import p452nq.FlightsJourneySummaryLoadedQuery;
import p452nq.FlightsJourneySummaryLoadingQuery;
import p603sq.FlightsOneClickFareUpgradeLoadedQuery;
import p603sq.FlightsOneClickFareUpgradeLoadingQuery;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: OneClickFareUpgradeViewModel.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J¡\u0001\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 J5\u0010)\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0000¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00020\u00162\b\b\u0002\u0010+\u001a\u00020\u0012H\u0000¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0016H\u0000¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020\u0016H\u0000¢\u0006\u0004\b/\u0010\u0003J\u0019\u00100\u001a\u00020\u00162\b\b\u0002\u0010+\u001a\u00020\u0012H\u0000¢\u0006\u0004\b0\u0010-J#\u00103\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u0001012\b\u0010(\u001a\u0004\u0018\u00010'H\u0000¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020%¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\u00162\u0006\u00107\u001a\u00020%¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\u0019\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u001e\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u001e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010GR\u001e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010GR\u001e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010GR.\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00148\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\"\u0010Z\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020W\u0018\u00010V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR \u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010YR \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010YR#\u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0V0a8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR \u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010YR#\u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0V0a8\u0006¢\u0006\f\n\u0004\bj\u0010c\u001a\u0004\bk\u0010eR\u0016\u0010n\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010AR\u0016\u0010p\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010AR\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010t\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010AR\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010rR\u001f\u0010w\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020W\u0018\u00010V0a8F¢\u0006\u0006\u001a\u0004\bv\u0010eR\u001d\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0V0a8F¢\u0006\u0006\u001a\u0004\bx\u0010e¨\u0006z"}, m122960d2 = {"Ll62/k1;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Luz2/n;", "sharedUIRepo", "Lmd0/u40;", "contextInput", "Lma/w0;", "Lmd0/db3;", "shoppingContextInput", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/hq1;", "flightsInsuranceCriteria", "Lkotlin/Function0;", "", "shouldForceRefreshUi", "Lkotlin/Function1;", "Lc32/c;", "", "markPageLoaded", "isRaaoFareUpgrade", "isFlightDetailsSheetEnabled", "shouldToastDnf", "S3", "(Luz2/n;Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZZLkotlin/jvm/functions/Function0;)V", "Lsq/b;", "query", "G3", "(Lsq/b;)V", "Las/x0;", "flightsActionButton", "Lmd0/c81;", "selectedOfferToken", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll62/w;", "dataHelper", "V3", "(Las/x0;Lmd0/c81;ILl62/w;)V", "isFirstLaunch", "E3", "(Z)V", "T3", "R3", "P3", "Ll62/c;", "dnfTrigger", "U3", "(Ll62/c;Ll62/w;)V", "I3", "()I", "newFareIndex", "Z3", "(I)V", "", "O3", "()Ljava/lang/String;", "d", "Ljava/lang/String;", "toastId", "e", "Z", PhoneLaunchActivity.TAG, "Lmd0/u40;", "g", "Luz2/n;", "h", "Lma/w0;", FlightsConstants.SHOPPING_CONTEXT, "i", "j", "k", "l", "Lkotlin/jvm/functions/Function1;", "L3", "()Lkotlin/jvm/functions/Function1;", "W3", "(Lkotlin/jvm/functions/Function1;)V", "m", "I", "currentFareIndex", "Law3/e0;", "Luz2/d;", "Lsq/b$b;", "n", "Law3/e0;", "_oneClickFareUpgradeLoading", "Lsq/a$b;", "o", "_oneClickFareUpgradeLoaded", "Lnq/b$b;", "p", "_journeySummaryLoadingState", "Law3/s0;", "q", "Law3/s0;", "K3", "()Law3/s0;", "journeySummaryLoadingState", "Lnq/a$b;", "r", "_journeySummaryLoadedState", "s", "J3", "journeySummaryLoadedState", "t", "shouldRefreshJourneySummary", "u", "shouldRefreshOCU", Defaults.ABLY_VERSION_PARAM, "Lkotlin/jvm/functions/Function0;", "w", "shouldToastRaao", "x", "N3", "oneClickFareUpgradeLoading", "M3", "oneClickFareUpgradeLoaded", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.k1 */
/* loaded from: classes19.dex */
public final class C43117k1 extends AbstractC4086d1 {

    /* renamed from: y */
    public static final int f171934y = 8;

    /* renamed from: d, reason: from kotlin metadata */
    public String toastId;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isFlightDetailsSheetEnabled;

    /* renamed from: f, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC76873n sharedUIRepo;

    /* renamed from: h, reason: from kotlin metadata */
    public AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: i, reason: from kotlin metadata */
    public AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: j, reason: from kotlin metadata */
    public AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    /* renamed from: k, reason: from kotlin metadata */
    public AbstractC46506w0<InsuranceCriteriaInput> flightsInsuranceCriteria;

    /* renamed from: l, reason: from kotlin metadata */
    public Function1<? super EnumC7468c, Unit> markPageLoaded;

    /* renamed from: m, reason: from kotlin metadata */
    public int currentFareIndex;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<FlightsOneClickFareUpgradeLoadingQuery.Data>> _oneClickFareUpgradeLoading = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<FlightsOneClickFareUpgradeLoadedQuery.Data>> _oneClickFareUpgradeLoaded = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<FlightsJourneySummaryLoadingQuery.Data>> _journeySummaryLoadingState;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<FlightsJourneySummaryLoadingQuery.Data>> journeySummaryLoadingState;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<FlightsJourneySummaryLoadedQuery.Data>> _journeySummaryLoadedState;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<FlightsJourneySummaryLoadedQuery.Data>> journeySummaryLoadedState;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean shouldRefreshJourneySummary;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean shouldRefreshOCU;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public Function0<Boolean> shouldForceRefreshUi;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean shouldToastRaao;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public Function0<Boolean> shouldToastDnf;

    /* compiled from: OneClickFareUpgradeViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeViewModel$callOneClickFareUpgradeLoadedCall$1", m123675f = "OneClickFareUpgradeViewModel.kt", m123676l = {186, 200, 200}, m123677m = "invokeSuspend")
    /* renamed from: l62.k1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f171956d;

        /* renamed from: f */
        public final /* synthetic */ boolean f171958f;

        /* renamed from: g */
        public final /* synthetic */ FlightsOneClickFareUpgradeLoadedQuery f171959g;

        /* compiled from: OneClickFareUpgradeViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: l62.k1$a$a, reason: collision with other inner class name */
        public static final class C89900a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C43117k1 f171960d;

            public C89900a(C43117k1 c43117k1) {
                this.f171960d = c43117k1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsOneClickFareUpgradeLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f171960d._oneClickFareUpgradeLoaded.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, FlightsOneClickFareUpgradeLoadedQuery flightsOneClickFareUpgradeLoadedQuery, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f171958f = z14;
            this.f171959g = flightsOneClickFareUpgradeLoadedQuery;
        }

        /* renamed from: n */
        public static final boolean m135910n() {
            return false;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C43117k1.this.new a(this.f171958f, this.f171959g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x00f8, code lost:
        
            if (((aw3.InterfaceC5604i) r0).collect(r1, r12) != r10) goto L45;
         */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00e9 A[PHI: r0
  0x00e9: PHI (r0v32 java.lang.Object) = (r0v29 java.lang.Object), (r0v36 java.lang.Object) binds: [B:40:0x00e6, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: l62.C43117k1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OneClickFareUpgradeViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeViewModel$callOneClickFareUpgradeLoadingQuery$1", m123675f = "OneClickFareUpgradeViewModel.kt", m123676l = {115, 115}, m123677m = "invokeSuspend")
    /* renamed from: l62.k1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f171961d;

        /* renamed from: f */
        public final /* synthetic */ FlightsOneClickFareUpgradeLoadingQuery f171963f;

        /* compiled from: OneClickFareUpgradeViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: l62.k1$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C43117k1 f171964d;

            public a(C43117k1 c43117k1) {
                this.f171964d = c43117k1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsOneClickFareUpgradeLoadingQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f171964d._oneClickFareUpgradeLoading.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FlightsOneClickFareUpgradeLoadingQuery flightsOneClickFareUpgradeLoadingQuery, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f171963f = flightsOneClickFareUpgradeLoadingQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C43117k1.this.new b(this.f171963f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
        
            if (((aw3.InterfaceC5604i) r15).collect(r14, r11) != r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r14.f171961d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r15)
                goto L65
            L12:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1a:
                kotlin.ResultKt.m122984b(r15)
                r11 = r14
                goto L53
            L1f:
                kotlin.ResultKt.m122984b(r15)
                l62.k1 r15 = l62.C43117k1.this
                aw3.e0 r15 = l62.C43117k1.m135891z3(r15)
                java.lang.Object r15 = r15.getValue()
                boolean r15 = r15 instanceof uz2.AbstractC76863d.Loading
                if (r15 == 0) goto L65
                l62.k1 r15 = l62.C43117k1.this
                uz2.n r15 = l62.C43117k1.m135882q3(r15)
                if (r15 != 0) goto L3e
                java.lang.String r15 = "sharedUIRepo"
                kotlin.jvm.internal.Intrinsics.m123828w(r15)
                r15 = 0
            L3e:
                r4 = r15
                sq.b r5 = r14.f171963f
                r14.f171961d = r3
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r12 = 62
                r13 = 0
                r11 = r14
                java.lang.Object r15 = uz2.InterfaceC76873n.a.m240799a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r15 != r0) goto L53
                goto L64
            L53:
                aw3.i r15 = (aw3.InterfaceC5604i) r15
                l62.k1$b$a r14 = new l62.k1$b$a
                l62.k1 r1 = l62.C43117k1.this
                r14.<init>(r1)
                r11.f171961d = r2
                java.lang.Object r14 = r15.collect(r14, r11)
                if (r14 != r0) goto L65
            L64:
                return r0
            L65:
                kotlin.Unit r14 = kotlin.Unit.f159932a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: l62.C43117k1.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OneClickFareUpgradeViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeViewModel$initFlightsJourneySummaryLoaded$1", m123675f = "OneClickFareUpgradeViewModel.kt", m123676l = {245, 249, 249}, m123677m = "invokeSuspend")
    /* renamed from: l62.k1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f171965d;

        /* renamed from: f */
        public final /* synthetic */ boolean f171967f;

        /* renamed from: g */
        public final /* synthetic */ FlightsJourneySummaryLoadedQuery f171968g;

        /* compiled from: OneClickFareUpgradeViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: l62.k1$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C43117k1 f171969d;

            public a(C43117k1 c43117k1) {
                this.f171969d = c43117k1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsJourneySummaryLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f171969d._journeySummaryLoadedState.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, FlightsJourneySummaryLoadedQuery flightsJourneySummaryLoadedQuery, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f171967f = z14;
            this.f171968g = flightsJourneySummaryLoadedQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C43117k1.this.new c(this.f171967f, this.f171968g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0098, code lost:
        
            if (((aw3.InterfaceC5604i) r0).collect(r1, r12) != r10) goto L32;
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0089 A[PHI: r0
  0x0089: PHI (r0v20 java.lang.Object) = (r0v17 java.lang.Object), (r0v24 java.lang.Object) binds: [B:27:0x0086, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r10 = du3.C23268a.m68194g()
                int r0 = r12.f171965d
                r11 = 3
                r1 = 1
                r2 = 2
                r3 = 0
                if (r0 == 0) goto L28
                if (r0 == r1) goto L24
                if (r0 == r2) goto L1f
                if (r0 != r11) goto L17
                kotlin.ResultKt.m122984b(r13)
                goto L9b
            L17:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1f:
                kotlin.ResultKt.m122984b(r13)
                r0 = r13
                goto L89
            L24:
                kotlin.ResultKt.m122984b(r13)
                goto L61
            L28:
                kotlin.ResultKt.m122984b(r13)
                l62.k1 r0 = l62.C43117k1.this
                boolean r0 = l62.C43117k1.m135884s3(r0)
                if (r0 != 0) goto L45
                boolean r0 = r12.f171967f
                if (r0 == 0) goto L9b
                l62.k1 r0 = l62.C43117k1.this
                aw3.e0 r0 = l62.C43117k1.m135888w3(r0)
                java.lang.Object r0 = r0.getValue()
                boolean r0 = r0 instanceof uz2.AbstractC76863d.Loading
                if (r0 == 0) goto L9b
            L45:
                l62.k1 r0 = l62.C43117k1.this
                boolean r0 = l62.C43117k1.m135884s3(r0)
                if (r0 == 0) goto L61
                l62.k1 r0 = l62.C43117k1.this
                aw3.e0 r0 = l62.C43117k1.m135888w3(r0)
                uz2.d$b r4 = new uz2.d$b
                r4.<init>(r3, r3, r2, r3)
                r12.f171965d = r1
                java.lang.Object r0 = r0.emit(r4, r12)
                if (r0 != r10) goto L61
                goto L9a
            L61:
                l62.k1 r0 = l62.C43117k1.this
                r1 = 0
                l62.C43117k1.m135872B3(r0, r1)
                l62.k1 r0 = l62.C43117k1.this
                uz2.n r0 = l62.C43117k1.m135882q3(r0)
                if (r0 != 0) goto L75
                java.lang.String r0 = "sharedUIRepo"
                kotlin.jvm.internal.Intrinsics.m123828w(r0)
                r0 = r3
            L75:
                nq.a r1 = r12.f171968g
                r12.f171965d = r2
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r8 = 62
                r9 = 0
                r7 = r12
                java.lang.Object r0 = uz2.InterfaceC76873n.a.m240799a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto L89
                goto L9a
            L89:
                aw3.i r0 = (aw3.InterfaceC5604i) r0
                l62.k1$c$a r1 = new l62.k1$c$a
                l62.k1 r2 = l62.C43117k1.this
                r1.<init>(r2)
                r12.f171965d = r11
                java.lang.Object r0 = r0.collect(r1, r12)
                if (r0 != r10) goto L9b
            L9a:
                return r10
            L9b:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: l62.C43117k1.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OneClickFareUpgradeViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeViewModel$initFlightsJourneySummaryLoading$1", m123675f = "OneClickFareUpgradeViewModel.kt", m123676l = {PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: l62.k1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f171970d;

        /* renamed from: f */
        public final /* synthetic */ FlightsJourneySummaryLoadingQuery f171972f;

        /* compiled from: OneClickFareUpgradeViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: l62.k1$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C43117k1 f171973d;

            public a(C43117k1 c43117k1) {
                this.f171973d = c43117k1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsJourneySummaryLoadingQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f171973d._journeySummaryLoadingState.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(FlightsJourneySummaryLoadingQuery flightsJourneySummaryLoadingQuery, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f171972f = flightsJourneySummaryLoadingQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C43117k1.this.new d(this.f171972f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
        
            if (((aw3.InterfaceC5604i) r15).collect(r14, r11) != r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r14.f171970d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r15)
                goto L65
            L12:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1a:
                kotlin.ResultKt.m122984b(r15)
                r11 = r14
                goto L53
            L1f:
                kotlin.ResultKt.m122984b(r15)
                l62.k1 r15 = l62.C43117k1.this
                aw3.e0 r15 = l62.C43117k1.m135889x3(r15)
                java.lang.Object r15 = r15.getValue()
                boolean r15 = r15 instanceof uz2.AbstractC76863d.Loading
                if (r15 == 0) goto L65
                l62.k1 r15 = l62.C43117k1.this
                uz2.n r15 = l62.C43117k1.m135882q3(r15)
                if (r15 != 0) goto L3e
                java.lang.String r15 = "sharedUIRepo"
                kotlin.jvm.internal.Intrinsics.m123828w(r15)
                r15 = 0
            L3e:
                r4 = r15
                nq.b r5 = r14.f171972f
                r14.f171970d = r3
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r12 = 62
                r13 = 0
                r11 = r14
                java.lang.Object r15 = uz2.InterfaceC76873n.a.m240799a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r15 != r0) goto L53
                goto L64
            L53:
                aw3.i r15 = (aw3.InterfaceC5604i) r15
                l62.k1$d$a r14 = new l62.k1$d$a
                l62.k1 r1 = l62.C43117k1.this
                r14.<init>(r1)
                r11.f171970d = r2
                java.lang.Object r14 = r15.collect(r14, r11)
                if (r14 != r0) goto L65
            L64:
                return r0
            L65:
                kotlin.Unit r14 = kotlin.Unit.f159932a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: l62.C43117k1.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C43117k1() {
        InterfaceC5597e0<AbstractC76863d<FlightsJourneySummaryLoadingQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._journeySummaryLoadingState = interfaceC5597e0M25784a;
        this.journeySummaryLoadingState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<AbstractC76863d<FlightsJourneySummaryLoadedQuery.Data>> interfaceC5597e0M25784a2 = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._journeySummaryLoadedState = interfaceC5597e0M25784a2;
        this.journeySummaryLoadedState = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.shouldForceRefreshUi = new Function0() { // from class: l62.h1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C43117k1.m135878X3());
            }
        };
        this.shouldToastDnf = new Function0() { // from class: l62.i1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C43117k1.m135879Y3());
            }
        };
    }

    /* renamed from: F3 */
    public static /* synthetic */ void m135875F3(C43117k1 c43117k1, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        c43117k1.m135892E3(z14);
    }

    /* renamed from: H3 */
    public static /* synthetic */ void m135876H3(C43117k1 c43117k1, FlightsOneClickFareUpgradeLoadingQuery flightsOneClickFareUpgradeLoadingQuery, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            ContextInput contextInput = c43117k1.contextInput;
            AbstractC46506w0<ShoppingContextInput> abstractC46506w0 = null;
            if (contextInput == null) {
                Intrinsics.m123828w("contextInput");
                contextInput = null;
            }
            AbstractC46506w0<FlightsDetailCriteriaInput> abstractC46506w02 = c43117k1.flightsDetailCriteria;
            if (abstractC46506w02 == null) {
                Intrinsics.m123828w("flightsDetailCriteria");
                abstractC46506w02 = null;
            }
            AbstractC46506w0<FlightsDetailComponentsCriteriaInput> abstractC46506w03 = c43117k1.flightsDetailComponentsCriteria;
            if (abstractC46506w03 == null) {
                Intrinsics.m123828w("flightsDetailComponentsCriteria");
                abstractC46506w03 = null;
            }
            AbstractC46506w0<ShoppingContextInput> abstractC46506w04 = c43117k1.shoppingContext;
            if (abstractC46506w04 == null) {
                Intrinsics.m123828w(FlightsConstants.SHOPPING_CONTEXT);
            } else {
                abstractC46506w0 = abstractC46506w04;
            }
            flightsOneClickFareUpgradeLoadingQuery = new FlightsOneClickFareUpgradeLoadingQuery(contextInput, abstractC46506w03, abstractC46506w02, abstractC46506w0);
        }
        c43117k1.m135893G3(flightsOneClickFareUpgradeLoadingQuery);
    }

    /* renamed from: Q3 */
    public static /* synthetic */ void m135877Q3(C43117k1 c43117k1, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        c43117k1.m135901P3(z14);
    }

    /* renamed from: X3 */
    public static final boolean m135878X3() {
        return false;
    }

    /* renamed from: Y3 */
    public static final boolean m135879Y3() {
        return false;
    }

    /* renamed from: E3 */
    public final void m135892E3(boolean isFirstLaunch) {
        ContextInput contextInput;
        AbstractC46506w0<FlightsDetailCriteriaInput> abstractC46506w0;
        AbstractC46506w0<FlightsDetailComponentsCriteriaInput> abstractC46506w02;
        AbstractC46506w0<ShoppingContextInput> abstractC46506w03;
        AbstractC46506w0<InsuranceCriteriaInput> abstractC46506w04;
        ContextInput contextInput2 = this.contextInput;
        if (contextInput2 == null) {
            Intrinsics.m123828w("contextInput");
            contextInput = null;
        } else {
            contextInput = contextInput2;
        }
        AbstractC46506w0<FlightsDetailCriteriaInput> abstractC46506w05 = this.flightsDetailCriteria;
        if (abstractC46506w05 == null) {
            Intrinsics.m123828w("flightsDetailCriteria");
            abstractC46506w0 = null;
        } else {
            abstractC46506w0 = abstractC46506w05;
        }
        AbstractC46506w0<FlightsDetailComponentsCriteriaInput> abstractC46506w06 = this.flightsDetailComponentsCriteria;
        if (abstractC46506w06 == null) {
            Intrinsics.m123828w("flightsDetailComponentsCriteria");
            abstractC46506w02 = null;
        } else {
            abstractC46506w02 = abstractC46506w06;
        }
        AbstractC46506w0<ShoppingContextInput> abstractC46506w07 = this.shoppingContext;
        if (abstractC46506w07 == null) {
            Intrinsics.m123828w(FlightsConstants.SHOPPING_CONTEXT);
            abstractC46506w03 = null;
        } else {
            abstractC46506w03 = abstractC46506w07;
        }
        AbstractC46506w0<InsuranceCriteriaInput> abstractC46506w08 = this.flightsInsuranceCriteria;
        if (abstractC46506w08 == null) {
            Intrinsics.m123828w("flightsInsuranceCriteria");
            abstractC46506w04 = null;
        } else {
            abstractC46506w04 = abstractC46506w08;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(isFirstLaunch, new FlightsOneClickFareUpgradeLoadedQuery(contextInput, abstractC46506w02, abstractC46506w0, abstractC46506w03, abstractC46506w04, null, null, 96, null), null), 3, null);
    }

    /* renamed from: G3 */
    public final void m135893G3(@NotNull FlightsOneClickFareUpgradeLoadingQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(query, null), 3, null);
    }

    /* renamed from: I3, reason: from getter */
    public final int getCurrentFareIndex() {
        return this.currentFareIndex;
    }

    @NotNull
    /* renamed from: J3 */
    public final InterfaceC5625s0<AbstractC76863d<FlightsJourneySummaryLoadedQuery.Data>> m135895J3() {
        return this.journeySummaryLoadedState;
    }

    @NotNull
    /* renamed from: K3 */
    public final InterfaceC5625s0<AbstractC76863d<FlightsJourneySummaryLoadingQuery.Data>> m135896K3() {
        return this.journeySummaryLoadingState;
    }

    @NotNull
    /* renamed from: L3 */
    public final Function1<EnumC7468c, Unit> m135897L3() {
        Function1 function1 = this.markPageLoaded;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.m123828w("markPageLoaded");
        return null;
    }

    @NotNull
    /* renamed from: M3 */
    public final InterfaceC5625s0<AbstractC76863d<FlightsOneClickFareUpgradeLoadedQuery.Data>> m135898M3() {
        return this._oneClickFareUpgradeLoaded;
    }

    @NotNull
    /* renamed from: N3 */
    public final InterfaceC5625s0<AbstractC76863d<FlightsOneClickFareUpgradeLoadingQuery.Data>> m135899N3() {
        return this._oneClickFareUpgradeLoading;
    }

    /* renamed from: O3, reason: from getter */
    public final String getToastId() {
        return this.toastId;
    }

    /* renamed from: P3 */
    public final void m135901P3(boolean isFirstLaunch) {
        ContextInput contextInput = this.contextInput;
        if (contextInput == null) {
            Intrinsics.m123828w("contextInput");
            contextInput = null;
        }
        AbstractC46506w0<FlightsDetailComponentsCriteriaInput> abstractC46506w0 = this.flightsDetailComponentsCriteria;
        if (abstractC46506w0 == null) {
            Intrinsics.m123828w("flightsDetailComponentsCriteria");
            abstractC46506w0 = null;
        }
        AbstractC46506w0<FlightsDetailCriteriaInput> abstractC46506w02 = this.flightsDetailCriteria;
        if (abstractC46506w02 == null) {
            Intrinsics.m123828w("flightsDetailCriteria");
            abstractC46506w02 = null;
        }
        AbstractC46506w0<ShoppingContextInput> abstractC46506w03 = this.shoppingContext;
        if (abstractC46506w03 == null) {
            Intrinsics.m123828w(FlightsConstants.SHOPPING_CONTEXT);
            abstractC46506w03 = null;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(isFirstLaunch, new FlightsJourneySummaryLoadedQuery(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, null, this.isFlightDetailsSheetEnabled, 16, null), null), 3, null);
    }

    /* renamed from: R3 */
    public final void m135902R3() {
        ContextInput contextInput = this.contextInput;
        if (contextInput == null) {
            Intrinsics.m123828w("contextInput");
            contextInput = null;
        }
        AbstractC46506w0<FlightsDetailComponentsCriteriaInput> abstractC46506w0 = this.flightsDetailComponentsCriteria;
        if (abstractC46506w0 == null) {
            Intrinsics.m123828w("flightsDetailComponentsCriteria");
            abstractC46506w0 = null;
        }
        AbstractC46506w0<FlightsDetailCriteriaInput> abstractC46506w02 = this.flightsDetailCriteria;
        if (abstractC46506w02 == null) {
            Intrinsics.m123828w("flightsDetailCriteria");
            abstractC46506w02 = null;
        }
        AbstractC46506w0<ShoppingContextInput> abstractC46506w03 = this.shoppingContext;
        if (abstractC46506w03 == null) {
            Intrinsics.m123828w(FlightsConstants.SHOPPING_CONTEXT);
            abstractC46506w03 = null;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(new FlightsJourneySummaryLoadingQuery(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03), null), 3, null);
    }

    /* renamed from: S3 */
    public final void m135903S3(@NotNull InterfaceC76873n sharedUIRepo, @NotNull ContextInput contextInput, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContextInput, @NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<InsuranceCriteriaInput> flightsInsuranceCriteria, @NotNull Function0<Boolean> shouldForceRefreshUi, @NotNull Function1<? super EnumC7468c, Unit> markPageLoaded, boolean isRaaoFareUpgrade, boolean isFlightDetailsSheetEnabled, @NotNull Function0<Boolean> shouldToastDnf) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(shoppingContextInput, "shoppingContextInput");
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(flightsInsuranceCriteria, "flightsInsuranceCriteria");
        Intrinsics.checkNotNullParameter(shouldForceRefreshUi, "shouldForceRefreshUi");
        Intrinsics.checkNotNullParameter(markPageLoaded, "markPageLoaded");
        Intrinsics.checkNotNullParameter(shouldToastDnf, "shouldToastDnf");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInput = contextInput;
        this.shoppingContext = shoppingContextInput;
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.flightsInsuranceCriteria = flightsInsuranceCriteria;
        this.shouldForceRefreshUi = shouldForceRefreshUi;
        m135907W3(markPageLoaded);
        this.shouldToastRaao = isRaaoFareUpgrade;
        this.isFlightDetailsSheetEnabled = isFlightDetailsSheetEnabled;
        this.shouldToastDnf = shouldToastDnf;
    }

    /* renamed from: T3 */
    public final void m135904T3() {
        this.toastId = null;
    }

    /* renamed from: U3 */
    public final void m135905U3(DetailsAndFaresTrigger dnfTrigger, OneClickFareUpgradeDataHelper dataHelper) {
        AbstractC24049c.FlightsNavigateToDetailsAndFares flightsActionLink;
        C24064h actionHandler;
        if (dnfTrigger != null && (flightsActionLink = dnfTrigger.getFlightsActionLink()) != null && dataHelper != null && (actionHandler = dataHelper.getActionHandler()) != null) {
            actionHandler.mo70884b(flightsActionLink);
        }
        this.shouldRefreshJourneySummary = true;
    }

    /* renamed from: V3 */
    public final void m135906V3(FlightsExperienceActionButtonFragment flightsActionButton, FlightsOneClickFareLastSelectedTokensInput selectedOfferToken, int index, OneClickFareUpgradeDataHelper dataHelper) {
        FlightsDetailCriteriaInput flightsDetailCriteriaInputM162037b;
        C24064h actionHandler;
        ClientSideAnalyticsFragment clientSideAnalyticsFragment;
        if (flightsActionButton != null) {
            FlightsSelectionActionFragment flightsSelectionActionFragment = flightsActionButton.getClientAction().getFlightsSelectionActionFragment();
            if (dataHelper != null && (actionHandler = dataHelper.getActionHandler()) != null) {
                FlightsExperienceActionButtonFragment.Analytics analytics = flightsActionButton.getAnalytics();
                actionHandler.mo70884b(new AbstractC24049c.FlightsSelectionAction(new FlightsActionAnalytics(null, (analytics == null || (clientSideAnalyticsFragment = analytics.getClientSideAnalyticsFragment()) == null) ? null : C57030a.m177845e(clientSideAnalyticsFragment, vr0.f205000g), null, 5, null), flightsSelectionActionFragment, selectedOfferToken, Integer.valueOf(index), f81.f190918g));
            }
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0<FlightsDetailCriteriaInput> abstractC46506w0 = this.flightsDetailCriteria;
            if (abstractC46506w0 == null) {
                Intrinsics.m123828w("flightsDetailCriteria");
                abstractC46506w0 = null;
            }
            FlightsDetailCriteriaInput flightsDetailCriteriaInputM146515a = abstractC46506w0.m146515a();
            if (flightsDetailCriteriaInputM146515a != null) {
                flightsDetailCriteriaInputM162037b = FlightsDetailCriteriaInput.m162037b(flightsDetailCriteriaInputM146515a, null, null, null, null, null, null, null, companion.m146519c(selectedOfferToken), null, companion.m146519c(flightsSelectionActionFragment != null ? flightsSelectionActionFragment.getValue() : null), 383, null);
            } else {
                flightsDetailCriteriaInputM162037b = null;
            }
            this.flightsDetailCriteria = companion.m146519c(flightsDetailCriteriaInputM162037b);
            this.shouldRefreshJourneySummary = true;
            this.shouldRefreshOCU = true;
            m135875F3(this, false, 1, null);
            m135877Q3(this, false, 1, null);
        }
    }

    /* renamed from: W3 */
    public final void m135907W3(@NotNull Function1<? super EnumC7468c, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.markPageLoaded = function1;
    }

    /* renamed from: Z3 */
    public final void m135908Z3(int newFareIndex) {
        this.currentFareIndex = newFareIndex;
    }
}
