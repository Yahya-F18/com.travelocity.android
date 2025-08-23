package g62;

import a62.AbstractC0300e;
import a62.AbstractC0304i;
import a62.FlightListingLoadedFlightSearch;
import a62.FlightListingLoadedListingResult;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import c62.C7574a;
import c62.C7575b;
import com.expedia.flights.shared.FlightsConstants;
import d52.C21272c;
import d62.C21291b;
import du3.C23268a;
import e62.AbstractC24249c;
import e62.FlightListingResults;
import h62.FlightListingsQueryInputs;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p584rr.FlightListingsLoadingQuery;
import tr.LoadedListingResultFragment;
import tr.LoadingListingResultFragment;
import tz2.InterfaceC74590v;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: FlightListingsVm.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%J#\u0010*\u001a\u00020\u00112\n\u0010(\u001a\u00060&j\u0002`'2\u0006\u0010)\u001a\u00020#H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100JE\u00105\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\u00112\u0006\u0010(\u001a\u00020&2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u00112\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u00112\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b<\u0010;J\u0015\u0010=\u001a\u00020\f2\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00112\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b?\u0010;J\u0015\u0010@\u001a\u00020\u00112\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b@\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010CR(\u0010E\u001a\u0014\u0012\b\u0012\u00060&j\u0002`'\u0012\u0006\u0012\u0004\u0018\u00010\n0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010GR\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010HR(\u0010I\u001a\u0014\u0012\b\u0012\u00060&j\u0002`'\u0012\u0006\u0012\u0004\u0018\u00010.0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010FR(\u0010J\u001a\u0014\u0012\b\u0012\u00060&j\u0002`'\u0012\u0006\u0012\u0004\u0018\u00010.0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010FR\u001e\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR*\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR.\u0010V\u001a\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u00060&j\u0002`'\u0012\u0006\u0012\u0004\u0018\u00010\u001c0U0K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010MR:\u0010W\u001a\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u00060&j\u0002`'\u0012\u0006\u0012\u0004\u0018\u00010\u001c0U0N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010P\u001a\u0004\bX\u0010R\"\u0004\bY\u0010TR,\u0010Z\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060&j\u0002`'\u0012\u0004\u0012\u00020#0U0K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010MR8\u0010[\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060&j\u0002`'\u0012\u0004\u0012\u00020#0U0N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010P\u001a\u0004\b\\\u0010R\"\u0004\b]\u0010TR\u001e\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010_0^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u001f\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010_0b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR*\u0010g\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060&j\u0002`'\u0012\u0004\u0012\u00020\f0U0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010MR-\u0010h\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060&j\u0002`'\u0012\u0004\u0012\u00020\f0U0N8\u0006¢\u0006\f\n\u0004\bh\u0010P\u001a\u0004\bi\u0010RR&\u0010j\u001a\u0012\u0012\b\u0012\u00060&j\u0002`'\u0012\u0004\u0012\u00020\f0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010FR\u0014\u0010k\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\bk\u0010lR&\u0010m\u001a\u0012\u0012\b\u0012\u00060&j\u0002`'\u0012\u0004\u0012\u00020&0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010FR,\u0010o\u001a\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u00060&j\u0002`'\u0012\u0004\u0012\u00020_\u0018\u00010n0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010MR/\u0010p\u001a\u001a\u0012\u0016\u0012\u0014\u0012\b\u0012\u00060&j\u0002`'\u0012\u0004\u0012\u00020_\u0018\u00010n0N8\u0006¢\u0006\f\n\u0004\bp\u0010P\u001a\u0004\bq\u0010R¨\u0006r"}, m122960d2 = {"Lg62/a;", "Landroidx/lifecycle/d1;", "Lc62/b;", "getLoadingQuery", "Lc62/a;", "getLoadedListingQueryUseCase", "Ltz2/v;", "tracking", "<init>", "(Lc62/b;Lc62/a;Ltz2/v;)V", "Lh62/c;", "queryInputs", "", "skipLoadingCall", "", "Ltr/k$c;", "paginationConfig", "", "listingQuery", "(Lh62/c;ZLjava/util/List;)V", "doLoadingQuery", "(Lh62/c;)V", "doLoadedQueries", "(Lh62/c;Ljava/util/List;)V", "La62/i;", "loadingData", "handleLoadingQueryResponse", "(La62/i;)V", "La62/e;", "loadedResult", "handleLoadedQueryResponse", "(La62/e;)V", "La62/a;", "data", "allSlicesHandled", "Le62/c;", "handleDataAsSuccess", "(La62/a;Z)Le62/c;", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "state", "updateStatesForUiConsumers", "(ILe62/c;)V", "Ltr/d$b;", "analytics", "Lxv3/b2;", "flightsListingsAnalyticsTracking", "(Ltr/d$b;)Lxv3/b2;", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "makeListingQuery", "(Lh62/c;Lwz2/a;Luz2/f;ZLjava/util/List;)V", "updatedInputs", "retryQueryForLeg", "(ILh62/c;)V", "resetListingQuery", "(I)V", "cancelQueryForLeg", "canRetry", "(I)Z", "retryLoadingQuery", "retryLoadedQuery", "Lc62/b;", "Lc62/a;", "Ltz2/v;", "", "cachedInputs", "Ljava/util/Map;", "Lwz2/a;", "Luz2/f;", "loadingJob", "loadedJob", "Law3/e0;", "_loadingQueryResponse", "Law3/e0;", "Law3/s0;", "loadingQueryResponse", "Law3/s0;", "getLoadingQueryResponse", "()Law3/s0;", "setLoadingQueryResponse", "(Law3/s0;)V", "", "_loadedQueryResponse", "loadedQueryResponse", "getLoadedQueryResponse", "setLoadedQueryResponse", "_uiState", "uiState", "getUiState", "setUiState", "Law3/d0;", "", "_debugToastText", "Law3/d0;", "Law3/i0;", "debugToastText", "Law3/i0;", "getDebugToastText", "()Law3/i0;", "_hasCompletedQueryForLeg", "hasCompletedQueryForLeg", "getHasCompletedQueryForLeg", "skipLoadingCallForLeg", "maxRetryCount", "I", "retryCountForLeg", "Lkotlin/Pair;", "_listingToast", "listingToast", "getListingToast", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g62.a */
/* loaded from: classes19.dex */
public class C29046a extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private InterfaceC5595d0<String> _debugToastText;

    @NotNull
    private final InterfaceC5597e0<Map<Integer, Boolean>> _hasCompletedQueryForLeg;

    @NotNull
    private final InterfaceC5597e0<Pair<Integer, String>> _listingToast;

    @NotNull
    private InterfaceC5597e0<Map<Integer, AbstractC0300e>> _loadedQueryResponse;

    @NotNull
    private InterfaceC5597e0<AbstractC0304i> _loadingQueryResponse;

    @NotNull
    private InterfaceC5597e0<Map<Integer, AbstractC24249c>> _uiState;

    @NotNull
    private EnumC81214a cacheStrategy;

    @NotNull
    private Map<Integer, FlightListingsQueryInputs> cachedInputs;

    @NotNull
    private final InterfaceC5605i0<String> debugToastText;

    @NotNull
    private EnumC76865f fetchStrategy;

    @NotNull
    private final C7574a getLoadedListingQueryUseCase;

    @NotNull
    private final C7575b getLoadingQuery;

    @NotNull
    private final InterfaceC5625s0<Map<Integer, Boolean>> hasCompletedQueryForLeg;

    @NotNull
    private final InterfaceC5625s0<Pair<Integer, String>> listingToast;

    @NotNull
    private Map<Integer, InterfaceC84046b2> loadedJob;

    @NotNull
    private InterfaceC5625s0<? extends Map<Integer, ? extends AbstractC0300e>> loadedQueryResponse;

    @NotNull
    private Map<Integer, InterfaceC84046b2> loadingJob;

    @NotNull
    private InterfaceC5625s0<? extends AbstractC0304i> loadingQueryResponse;
    private final int maxRetryCount;

    @NotNull
    private Map<Integer, Integer> retryCountForLeg;

    @NotNull
    private Map<Integer, Boolean> skipLoadingCallForLeg;

    @NotNull
    private final InterfaceC74590v tracking;

    @NotNull
    private InterfaceC5625s0<? extends Map<Integer, ? extends AbstractC24249c>> uiState;

    /* compiled from: FlightListingsVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.presentation.vm.FlightListingsVm$doLoadedQueries$1", m123675f = "FlightListingsVm.kt", m123676l = {241, 246}, m123677m = "invokeSuspend")
    /* renamed from: g62.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f107812d;

        /* renamed from: f */
        public final /* synthetic */ FlightListingsQueryInputs f107814f;

        /* renamed from: g */
        public final /* synthetic */ List<LoadingListingResultFragment.PaginationConfig> f107815g;

        /* compiled from: FlightListingsVm.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: g62.a$a$a, reason: collision with other inner class name */
        public static final class C89715a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C29046a f107816d;

            /* renamed from: e */
            public final /* synthetic */ FlightListingsQueryInputs f107817e;

            /* compiled from: FlightListingsVm.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.presentation.vm.FlightListingsVm$doLoadedQueries$1$1", m123675f = "FlightListingsVm.kt", m123676l = {247}, m123677m = "emit")
            /* renamed from: g62.a$a$a$a, reason: collision with other inner class name */
            public static final class C89716a extends ContinuationImpl {

                /* renamed from: d */
                public Object f107818d;

                /* renamed from: e */
                public Object f107819e;

                /* renamed from: f */
                public /* synthetic */ Object f107820f;

                /* renamed from: g */
                public final /* synthetic */ C89715a<T> f107821g;

                /* renamed from: h */
                public int f107822h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89716a(C89715a<? super T> c89715a, Continuation<? super C89716a> continuation) {
                    super(continuation);
                    this.f107821g = c89715a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f107820f = obj;
                    this.f107822h |= Integer.MIN_VALUE;
                    return this.f107821g.emit(null, this);
                }
            }

            public C89715a(C29046a c29046a, FlightListingsQueryInputs c31457c) {
                this.f107816d = c29046a;
                this.f107817e = c31457c;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(a62.AbstractC0300e r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof g62.C29046a.a.C89715a.C89716a
                    if (r0 == 0) goto L13
                    r0 = r8
                    g62.a$a$a$a r0 = (g62.C29046a.a.C89715a.C89716a) r0
                    int r1 = r0.f107822h
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f107822h = r1
                    goto L18
                L13:
                    g62.a$a$a$a r0 = new g62.a$a$a$a
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f107820f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f107822h
                    r3 = 1
                    if (r2 == 0) goto L3a
                    if (r2 != r3) goto L32
                    java.lang.Object r6 = r0.f107819e
                    r7 = r6
                    a62.e r7 = (a62.AbstractC0300e) r7
                    java.lang.Object r6 = r0.f107818d
                    g62.a$a$a r6 = (g62.C29046a.a.C89715a) r6
                    kotlin.ResultKt.m122984b(r8)
                    goto L67
                L32:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L3a:
                    kotlin.ResultKt.m122984b(r8)
                    g62.a r8 = r6.f107816d
                    aw3.d0 r8 = g62.C29046a.access$get_debugToastText$p(r8)
                    h62.c r2 = r6.f107817e
                    int r2 = r2.getLegNumber()
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    r4.<init>()
                    java.lang.String r5 = "Loaded query collected legNum="
                    r4.append(r5)
                    r4.append(r2)
                    java.lang.String r2 = r4.toString()
                    r0.f107818d = r6
                    r0.f107819e = r7
                    r0.f107822h = r3
                    java.lang.Object r8 = r8.emit(r2, r0)
                    if (r8 != r1) goto L67
                    return r1
                L67:
                    g62.a r6 = r6.f107816d
                    g62.C29046a.access$handleLoadedQueryResponse(r6, r7)
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: g62.C29046a.a.C89715a.emit(a62.e, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightListingsQueryInputs c31457c, List<LoadingListingResultFragment.PaginationConfig> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f107814f = c31457c;
            this.f107815g = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C29046a.this.new a(this.f107814f, this.f107815g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
        
            if (((aw3.InterfaceC5604i) r11).collect(r10, r9) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f107812d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r11)
                goto L56
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                kotlin.ResultKt.m122984b(r11)
                r9 = r10
                goto L42
            L1f:
                kotlin.ResultKt.m122984b(r11)
                g62.a r11 = g62.C29046a.this
                c62.a r4 = g62.C29046a.access$getGetLoadedListingQueryUseCase$p(r11)
                h62.c r5 = r10.f107814f
                java.util.List<tr.k$c> r6 = r10.f107815g
                g62.a r11 = g62.C29046a.this
                wz2.a r7 = g62.C29046a.access$getCacheStrategy$p(r11)
                g62.a r11 = g62.C29046a.this
                uz2.f r8 = g62.C29046a.access$getFetchStrategy$p(r11)
                r10.f107812d = r3
                r9 = r10
                java.lang.Object r11 = r4.m31594c(r5, r6, r7, r8, r9)
                if (r11 != r0) goto L42
                goto L55
            L42:
                aw3.i r11 = (aw3.InterfaceC5604i) r11
                g62.a$a$a r10 = new g62.a$a$a
                g62.a r1 = g62.C29046a.this
                h62.c r3 = r9.f107814f
                r10.<init>(r1, r3)
                r9.f107812d = r2
                java.lang.Object r10 = r11.collect(r10, r9)
                if (r10 != r0) goto L56
            L55:
                return r0
            L56:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: g62.C29046a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightListingsVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.presentation.vm.FlightListingsVm$doLoadingQuery$1", m123675f = "FlightListingsVm.kt", m123676l = {218, 222}, m123677m = "invokeSuspend")
    /* renamed from: g62.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f107823d;

        /* renamed from: f */
        public final /* synthetic */ FlightListingsQueryInputs f107825f;

        /* compiled from: FlightListingsVm.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: g62.a$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C29046a f107826d;

            /* compiled from: FlightListingsVm.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.presentation.vm.FlightListingsVm$doLoadingQuery$1$1", m123675f = "FlightListingsVm.kt", m123676l = {223}, m123677m = "emit")
            /* renamed from: g62.a$b$a$a, reason: collision with other inner class name */
            public static final class C89717a extends ContinuationImpl {

                /* renamed from: d */
                public Object f107827d;

                /* renamed from: e */
                public Object f107828e;

                /* renamed from: f */
                public /* synthetic */ Object f107829f;

                /* renamed from: g */
                public final /* synthetic */ a<T> f107830g;

                /* renamed from: h */
                public int f107831h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89717a(a<? super T> aVar, Continuation<? super C89717a> continuation) {
                    super(continuation);
                    this.f107830g = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f107829f = obj;
                    this.f107831h |= Integer.MIN_VALUE;
                    return this.f107830g.emit(null, this);
                }
            }

            public a(C29046a c29046a) {
                this.f107826d = c29046a;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(a62.AbstractC0304i r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof g62.C29046a.b.a.C89717a
                    if (r0 == 0) goto L13
                    r0 = r8
                    g62.a$b$a$a r0 = (g62.C29046a.b.a.C89717a) r0
                    int r1 = r0.f107831h
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f107831h = r1
                    goto L18
                L13:
                    g62.a$b$a$a r0 = new g62.a$b$a$a
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f107829f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f107831h
                    r3 = 1
                    if (r2 == 0) goto L3a
                    if (r2 != r3) goto L32
                    java.lang.Object r6 = r0.f107828e
                    r7 = r6
                    a62.i r7 = (a62.AbstractC0304i) r7
                    java.lang.Object r6 = r0.f107827d
                    g62.a$b$a r6 = (g62.C29046a.b.a) r6
                    kotlin.ResultKt.m122984b(r8)
                    goto L65
                L32:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L3a:
                    kotlin.ResultKt.m122984b(r8)
                    g62.a r8 = r6.f107826d
                    aw3.d0 r8 = g62.C29046a.access$get_debugToastText$p(r8)
                    int r2 = r7.getLegNumber()
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    r4.<init>()
                    java.lang.String r5 = "Loading query collected legNum="
                    r4.append(r5)
                    r4.append(r2)
                    java.lang.String r2 = r4.toString()
                    r0.f107827d = r6
                    r0.f107828e = r7
                    r0.f107831h = r3
                    java.lang.Object r8 = r8.emit(r2, r0)
                    if (r8 != r1) goto L65
                    return r1
                L65:
                    g62.a r6 = r6.f107826d
                    g62.C29046a.access$handleLoadingQueryResponse(r6, r7)
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: g62.C29046a.b.a.emit(a62.i, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FlightListingsQueryInputs c31457c, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f107825f = c31457c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C29046a.this.new b(this.f107825f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r1, r6) == r0) goto L15;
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
                int r1 = r6.f107823d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L50
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L3e
            L1e:
                kotlin.ResultKt.m122984b(r7)
                g62.a r7 = g62.C29046a.this
                c62.b r7 = g62.C29046a.access$getGetLoadingQuery$p(r7)
                h62.c r1 = r6.f107825f
                g62.a r4 = g62.C29046a.this
                wz2.a r4 = g62.C29046a.access$getCacheStrategy$p(r4)
                g62.a r5 = g62.C29046a.this
                uz2.f r5 = g62.C29046a.access$getFetchStrategy$p(r5)
                r6.f107823d = r3
                java.lang.Object r7 = r7.m31597a(r1, r4, r5, r6)
                if (r7 != r0) goto L3e
                goto L4f
            L3e:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                g62.a$b$a r1 = new g62.a$b$a
                g62.a r3 = g62.C29046a.this
                r1.<init>(r3)
                r6.f107823d = r2
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L50
            L4f:
                return r0
            L50:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: g62.C29046a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightListingsVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.presentation.vm.FlightListingsVm$flightsListingsAnalyticsTracking$1", m123675f = "FlightListingsVm.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: g62.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f107832d;

        /* renamed from: e */
        public final /* synthetic */ LoadedListingResultFragment.FlightsListingsAnalytics f107833e;

        /* renamed from: f */
        public final /* synthetic */ C29046a f107834f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LoadedListingResultFragment.FlightsListingsAnalytics bVar, C29046a c29046a, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f107833e = bVar;
            this.f107834f = c29046a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f107833e, this.f107834f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LoadedListingResultFragment.BestSortDisplayedAnalytics aVarM233407a;
            List<LoadedListingResultFragment.OnViewedAnalyticsList> listM233408b;
            C23268a.m68194g();
            if (this.f107832d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            LoadedListingResultFragment.FlightsListingsAnalytics bVar = this.f107833e;
            if (bVar != null && (listM233408b = bVar.m233408b()) != null) {
                C29046a c29046a = this.f107834f;
                Iterator<T> it = listM233408b.iterator();
                while (it.hasNext()) {
                    C21272c.m62466e(c29046a.tracking, ((LoadedListingResultFragment.OnViewedAnalyticsList) it.next()).getFlightsAnalytics());
                }
            }
            LoadedListingResultFragment.FlightsListingsAnalytics bVar2 = this.f107833e;
            C21272c.m62466e(this.f107834f.tracking, (bVar2 == null || (aVarM233407a = bVar2.getBestSortDisplayedAnalytics()) == null) ? null : aVarM233407a.getFlightsAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C29046a(@NotNull C7575b getLoadingQuery, @NotNull C7574a getLoadedListingQueryUseCase, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(getLoadingQuery, "getLoadingQuery");
        Intrinsics.checkNotNullParameter(getLoadedListingQueryUseCase, "getLoadedListingQueryUseCase");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.getLoadingQuery = getLoadingQuery;
        this.getLoadedListingQueryUseCase = getLoadedListingQueryUseCase;
        this.tracking = tracking;
        this.cachedInputs = new LinkedHashMap();
        this.cacheStrategy = EnumC81214a.f335354d;
        this.fetchStrategy = EnumC76865f.f311915g;
        this.loadingJob = new LinkedHashMap();
        this.loadedJob = new LinkedHashMap();
        InterfaceC5597e0<AbstractC0304i> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._loadingQueryResponse = interfaceC5597e0M25784a;
        this.loadingQueryResponse = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<Map<Integer, AbstractC0300e>> interfaceC5597e0M25784a2 = C5629u0.m25784a(C41077t.m123590j());
        this._loadedQueryResponse = interfaceC5597e0M25784a2;
        this.loadedQueryResponse = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<Map<Integer, AbstractC24249c>> interfaceC5597e0M25784a3 = C5629u0.m25784a(C41077t.m123590j());
        this._uiState = interfaceC5597e0M25784a3;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._debugToastText = interfaceC5595d0M25715b;
        this.debugToastText = C5608k.m25676a(interfaceC5595d0M25715b);
        InterfaceC5597e0<Map<Integer, Boolean>> interfaceC5597e0M25784a4 = C5629u0.m25784a(C41077t.m123590j());
        this._hasCompletedQueryForLeg = interfaceC5597e0M25784a4;
        this.hasCompletedQueryForLeg = C5608k.m25678b(interfaceC5597e0M25784a4);
        this.skipLoadingCallForLeg = new LinkedHashMap();
        this.maxRetryCount = 3;
        this.retryCountForLeg = new LinkedHashMap();
        InterfaceC5597e0<Pair<Integer, String>> interfaceC5597e0M25784a5 = C5629u0.m25784a(null);
        this._listingToast = interfaceC5597e0M25784a5;
        this.listingToast = C5608k.m25678b(interfaceC5597e0M25784a5);
    }

    private final void doLoadedQueries(FlightListingsQueryInputs queryInputs, List<LoadingListingResultFragment.PaginationConfig> paginationConfig) {
        updateStatesForUiConsumers(queryInputs.getLegNumber(), AbstractC24249c.b.C89656b.f85766a);
        this.cachedInputs.put(Integer.valueOf(queryInputs.getLegNumber()), queryInputs);
        InterfaceC84046b2 interfaceC84046b2 = this.loadedJob.get(Integer.valueOf(queryInputs.getLegNumber()));
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.loadedJob.put(Integer.valueOf(queryInputs.getLegNumber()), C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(queryInputs, paginationConfig, null), 3, null));
    }

    private final void doLoadingQuery(FlightListingsQueryInputs queryInputs) {
        updateStatesForUiConsumers(queryInputs.getLegNumber(), AbstractC24249c.c.a.f85767a);
        this.cachedInputs.put(Integer.valueOf(queryInputs.getLegNumber()), queryInputs);
        InterfaceC84046b2 interfaceC84046b2 = this.loadingJob.get(Integer.valueOf(queryInputs.getLegNumber()));
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.loadingJob.put(Integer.valueOf(queryInputs.getLegNumber()), C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(queryInputs, null), 3, null));
    }

    private final InterfaceC84046b2 flightsListingsAnalyticsTracking(LoadedListingResultFragment.FlightsListingsAnalytics analytics) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(analytics, this, null), 3, null);
    }

    private final AbstractC24249c handleDataAsSuccess(FlightListingLoadedFlightSearch data, boolean allSlicesHandled) {
        return data.getNoListingMessaging() != null ? new AbstractC24249c.a.NoFlightsFound(data.getNoListingMessaging()) : new AbstractC24249c.b.a.Success(new FlightListingResults(data.getListingResult().m853b(), data.m848b(), data.getListingResult().getAnalytics(), data.getAccessibilityMessage(), data.m851e()), allSlicesHandled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLoadedQueryResponse(AbstractC0300e loadedResult) {
        AbstractC24249c c89654a;
        Map<Integer, AbstractC0300e> value;
        Map<Integer, Boolean> value2;
        List<String> listM851e;
        String str;
        FlightListingLoadedListingResult c0297bM849c;
        int iMo856b = loadedResult.getCom.expedia.flights.shared.FlightsConstants.LEG_NUMBER java.lang.String();
        boolean z14 = false;
        if (loadedResult instanceof AbstractC0300e.Loading) {
            c89654a = this._uiState.getValue().get(Integer.valueOf(iMo856b));
            if (c89654a == null) {
                c89654a = AbstractC24249c.b.C89656b.f85766a;
            }
        } else if (loadedResult instanceof AbstractC0300e.SliceSuccess) {
            c89654a = handleDataAsSuccess(((AbstractC0300e.SliceSuccess) loadedResult).mo857a(), false);
        } else {
            if (loadedResult instanceof AbstractC0300e.AllSlicesSuccess) {
                c89654a = handleDataAsSuccess(((AbstractC0300e.AllSlicesSuccess) loadedResult).mo857a(), true);
            } else if (loadedResult instanceof AbstractC0300e.PartialSuccess) {
                c89654a = handleDataAsSuccess(((AbstractC0300e.PartialSuccess) loadedResult).mo857a(), true);
            } else if (loadedResult instanceof AbstractC0300e.SliceError) {
                AbstractC0300e.SliceError eVar = (AbstractC0300e.SliceError) loadedResult;
                c89654a = new AbstractC24249c.b.a.Error(new FlightListingResults(eVar.mo857a().getListingResult().m853b(), eVar.mo857a().m848b(), eVar.mo857a().getListingResult().getAnalytics(), eVar.mo857a().getAccessibilityMessage(), eVar.mo857a().m851e()), false, eVar.getError());
            } else {
                if (!(loadedResult instanceof AbstractC0300e.AllSlicesFailed)) {
                    throw new NoWhenBranchMatchedException();
                }
                c89654a = AbstractC24249c.a.C89653a.f85756a;
            }
            z14 = true;
        }
        updateStatesForUiConsumers(iMo856b, c89654a);
        InterfaceC5597e0<Map<Integer, AbstractC0300e>> interfaceC5597e0 = this._loadedQueryResponse;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, C41077t.m123597q(value, C41076s.m123584f(TuplesKt.m122991a(Integer.valueOf(iMo856b), loadedResult)))));
        InterfaceC5597e0<Map<Integer, Boolean>> interfaceC5597e02 = this._hasCompletedQueryForLeg;
        do {
            value2 = interfaceC5597e02.getValue();
        } while (!interfaceC5597e02.compareAndSet(value2, C41077t.m123597q(value2, C41076s.m123584f(TuplesKt.m122991a(Integer.valueOf(iMo856b), Boolean.valueOf(z14))))));
        if (z14) {
            FlightListingLoadedFlightSearch c0296aMo857a = loadedResult.getData();
            flightsListingsAnalyticsTracking((c0296aMo857a == null || (c0297bM849c = c0296aMo857a.getListingResult()) == null) ? null : c0297bM849c.getAnalytics());
        }
        FlightListingLoadedFlightSearch c0296aMo857a2 = loadedResult.getData();
        if (c0296aMo857a2 == null || (listM851e = c0296aMo857a2.m851e()) == null || (str = (String) CollectionsKt.firstOrNull(listM851e)) == null) {
            return;
        }
        this._listingToast.setValue(new Pair<>(Integer.valueOf(iMo856b), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLoadingQueryResponse(AbstractC0304i loadingData) {
        Map<Integer, Boolean> value;
        AbstractC24249c abstractC24249c;
        FlightListingsQueryInputs c31457c;
        FlightListingsLoadingQuery.FlightsSearch cVarM206864a;
        int iMo874b = loadingData.getLegNumber();
        if (loadingData instanceof AbstractC0304i.Loading) {
            abstractC24249c = AbstractC24249c.c.a.f85767a;
        } else if (loadingData instanceof AbstractC0304i.Success) {
            abstractC24249c = AbstractC24249c.c.b.f85768a;
        } else {
            if (!(loadingData instanceof AbstractC0304i.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC5597e0<Map<Integer, Boolean>> interfaceC5597e0 = this._hasCompletedQueryForLeg;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, C41077t.m123597q(value, C41076s.m123584f(TuplesKt.m122991a(Integer.valueOf(iMo874b), Boolean.TRUE)))));
            abstractC24249c = AbstractC24249c.a.b.f85757a;
        }
        updateStatesForUiConsumers(iMo874b, abstractC24249c);
        this._loadingQueryResponse.setValue(loadingData);
        if (!(loadingData instanceof AbstractC0304i.Success) || (c31457c = this.cachedInputs.get(Integer.valueOf(iMo874b))) == null) {
            return;
        }
        FlightListingsLoadingQuery.Data bVarMo873a = ((AbstractC0304i.Success) loadingData).getData();
        doLoadedQueries(c31457c, (bVarMo873a == null || (cVarM206864a = bVarMo873a.getFlightsSearch()) == null) ? null : C21291b.m62525a(cVarM206864a));
    }

    private final void listingQuery(FlightListingsQueryInputs queryInputs, boolean skipLoadingCall, List<LoadingListingResultFragment.PaginationConfig> paginationConfig) {
        FlightListingsLoadingQuery.Data bVarMo873a;
        FlightListingsLoadingQuery.FlightsSearch cVarM206864a;
        if (!skipLoadingCall) {
            doLoadingQuery(queryInputs);
            return;
        }
        this.skipLoadingCallForLeg.put(Integer.valueOf(queryInputs.getLegNumber()), Boolean.TRUE);
        if (paginationConfig == null) {
            AbstractC0304i value = this._loadingQueryResponse.getValue();
            paginationConfig = (value == null || (bVarMo873a = value.getData()) == null || (cVarM206864a = bVarMo873a.getFlightsSearch()) == null) ? null : C21291b.m62525a(cVarM206864a);
        }
        doLoadedQueries(queryInputs, paginationConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void listingQuery$default(C29046a c29046a, FlightListingsQueryInputs c31457c, boolean z14, List list, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listingQuery");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            list = null;
        }
        c29046a.listingQuery(c31457c, z14, list);
    }

    public static /* synthetic */ void makeListingQuery$default(C29046a c29046a, FlightListingsQueryInputs c31457c, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, List list, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeListingQuery");
        }
        if ((i14 & 2) != 0) {
            enumC81214a = EnumC81214a.f335354d;
        }
        EnumC81214a enumC81214a2 = enumC81214a;
        if ((i14 & 4) != 0) {
            enumC76865f = EnumC76865f.f311915g;
        }
        EnumC76865f enumC76865f2 = enumC76865f;
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        boolean z15 = z14;
        if ((i14 & 16) != 0) {
            list = null;
        }
        c29046a.makeListingQuery(c31457c, enumC81214a2, enumC76865f2, z15, list);
    }

    public static /* synthetic */ void retryQueryForLeg$default(C29046a c29046a, int i14, FlightListingsQueryInputs c31457c, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: retryQueryForLeg");
        }
        if ((i15 & 2) != 0) {
            c31457c = null;
        }
        c29046a.retryQueryForLeg(i14, c31457c);
    }

    private final void updateStatesForUiConsumers(int legNumber, AbstractC24249c state) {
        Map<Integer, AbstractC24249c> value;
        InterfaceC5597e0<Map<Integer, AbstractC24249c>> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, C41077t.m123597q(value, C41076s.m123584f(TuplesKt.m122991a(Integer.valueOf(legNumber), state)))));
    }

    public final boolean canRetry(int legNumber) {
        Integer num = this.retryCountForLeg.get(Integer.valueOf(legNumber));
        return (num != null ? num.intValue() : 0) < this.maxRetryCount;
    }

    public final void cancelQueryForLeg(int legNumber) {
        InterfaceC84046b2 interfaceC84046b2 = this.loadingJob.get(Integer.valueOf(legNumber));
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        InterfaceC84046b2 interfaceC84046b22 = this.loadedJob.get(Integer.valueOf(legNumber));
        if (interfaceC84046b22 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
        }
    }

    @NotNull
    public final InterfaceC5605i0<String> getDebugToastText() {
        return this.debugToastText;
    }

    @NotNull
    public final InterfaceC5625s0<Map<Integer, Boolean>> getHasCompletedQueryForLeg() {
        return this.hasCompletedQueryForLeg;
    }

    @NotNull
    public final InterfaceC5625s0<Pair<Integer, String>> getListingToast() {
        return this.listingToast;
    }

    @NotNull
    public final InterfaceC5625s0<Map<Integer, AbstractC0300e>> getLoadedQueryResponse() {
        return this.loadedQueryResponse;
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC0304i> getLoadingQueryResponse() {
        return this.loadingQueryResponse;
    }

    @NotNull
    public final InterfaceC5625s0<Map<Integer, AbstractC24249c>> getUiState() {
        return this.uiState;
    }

    public final void makeListingQuery(@NotNull FlightListingsQueryInputs queryInputs, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean skipLoadingCall, List<LoadingListingResultFragment.PaginationConfig> paginationConfig) {
        Intrinsics.checkNotNullParameter(queryInputs, "queryInputs");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        resetListingQuery(queryInputs.getLegNumber());
        this.cacheStrategy = cacheStrategy;
        this.fetchStrategy = fetchStrategy;
        listingQuery(queryInputs, skipLoadingCall, paginationConfig);
    }

    public final void resetListingQuery(int legNumber) {
        Map<Integer, Boolean> value;
        Map<Integer, Boolean> mapM123589B;
        InterfaceC5597e0<Map<Integer, Boolean>> interfaceC5597e0 = this._hasCompletedQueryForLeg;
        do {
            value = interfaceC5597e0.getValue();
            mapM123589B = C41077t.m123589B(value);
            mapM123589B.remove(Integer.valueOf(legNumber));
        } while (!interfaceC5597e0.compareAndSet(value, mapM123589B));
        this.cachedInputs.remove(Integer.valueOf(legNumber));
        this.retryCountForLeg.remove(Integer.valueOf(legNumber));
        cancelQueryForLeg(legNumber);
    }

    public final void retryLoadedQuery(int legNumber) {
        FlightListingsQueryInputs c31457c;
        FlightListingsLoadingQuery.Data bVarMo873a;
        FlightListingsLoadingQuery.FlightsSearch cVarM206864a;
        if (!canRetry(legNumber) || (c31457c = this.cachedInputs.get(Integer.valueOf(legNumber))) == null) {
            return;
        }
        AbstractC0304i value = this._loadingQueryResponse.getValue();
        doLoadedQueries(c31457c, (value == null || (bVarMo873a = value.getData()) == null || (cVarM206864a = bVarMo873a.getFlightsSearch()) == null) ? null : C21291b.m62525a(cVarM206864a));
        Map<Integer, Integer> map = this.retryCountForLeg;
        Integer numValueOf = Integer.valueOf(legNumber);
        Integer num = this.retryCountForLeg.get(Integer.valueOf(legNumber));
        map.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    public final void retryLoadingQuery(int legNumber) {
        FlightListingsQueryInputs c31457c;
        if (!canRetry(legNumber) || (c31457c = this.cachedInputs.get(Integer.valueOf(legNumber))) == null) {
            return;
        }
        doLoadingQuery(c31457c);
        Map<Integer, Integer> map = this.retryCountForLeg;
        Integer numValueOf = Integer.valueOf(legNumber);
        Integer num = this.retryCountForLeg.get(Integer.valueOf(legNumber));
        map.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    public final void retryQueryForLeg(int legNumber, FlightListingsQueryInputs updatedInputs) {
        if (updatedInputs != null) {
            this.cachedInputs.put(Integer.valueOf(legNumber), updatedInputs);
        }
        FlightListingsQueryInputs c31457c = this.cachedInputs.get(Integer.valueOf(legNumber));
        if (c31457c != null) {
            Boolean bool = this.skipLoadingCallForLeg.get(Integer.valueOf(legNumber));
            listingQuery$default(this, c31457c, bool != null ? bool.booleanValue() : false, null, 4, null);
            Map<Integer, Integer> map = this.retryCountForLeg;
            Integer numValueOf = Integer.valueOf(legNumber);
            Integer num = this.retryCountForLeg.get(Integer.valueOf(legNumber));
            map.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
    }

    public final void setLoadedQueryResponse(@NotNull InterfaceC5625s0<? extends Map<Integer, ? extends AbstractC0300e>> interfaceC5625s0) {
        Intrinsics.checkNotNullParameter(interfaceC5625s0, "<set-?>");
        this.loadedQueryResponse = interfaceC5625s0;
    }

    public final void setLoadingQueryResponse(@NotNull InterfaceC5625s0<? extends AbstractC0304i> interfaceC5625s0) {
        Intrinsics.checkNotNullParameter(interfaceC5625s0, "<set-?>");
        this.loadingQueryResponse = interfaceC5625s0;
    }

    public final void setUiState(@NotNull InterfaceC5625s0<? extends Map<Integer, ? extends AbstractC24249c>> interfaceC5625s0) {
        Intrinsics.checkNotNullParameter(interfaceC5625s0, "<set-?>");
        this.uiState = interfaceC5625s0;
    }
}
