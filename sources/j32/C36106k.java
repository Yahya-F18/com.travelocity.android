package j32;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.eg.sharedui.NoTestCoverageGenerated;
import du3.C23268a;
import i32.FlightsSearchQueryInputs;
import i32.InterfaceC33570c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsSearchResultsListViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R&\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R'\u0010\u001a\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060\u000bj\u0002`\u0017\u0012\u0004\u0012\u00020\f0\n0\u00138F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lj32/k;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Li32/d;", "queryInput", "", "q3", "(Li32/d;)V", "Law3/i;", "", "", "Li32/c;", "r3", "(Li32/d;)Law3/i;", "Law3/d0;", "d", "Law3/d0;", "_queryInput", "Law3/s0;", "e", "Law3/s0;", "_uiState", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", "getUiState", "()Law3/s0;", "uiState", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j32.k */
/* loaded from: classes19.dex */
public final class C36106k extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<FlightsSearchQueryInputs> _queryInput;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<Integer, InterfaceC33570c>> _uiState;

    /* compiled from: FlightsSearchResultsListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.experiencecontainer.searchResults.presentation.FlightsSearchResultsListViewModel$doFlightSearchQuery$1", m123675f = "FlightsSearchResultsListViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: j32.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f138502d;

        /* renamed from: f */
        public final /* synthetic */ FlightsSearchQueryInputs f138504f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsSearchQueryInputs flightsSearchQueryInputs, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f138504f = flightsSearchQueryInputs;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C36106k.this.new a(this.f138504f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f138502d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C36106k.this._queryInput.mo25601h(this.f138504f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsSearchResultsListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "", "", "Li32/c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.experiencecontainer.searchResults.presentation.FlightsSearchResultsListViewModel$processQueryInput$1", m123675f = "FlightsSearchResultsListViewModel.kt", m123676l = {80, 81, 100}, m123677m = "invokeSuspend")
    /* renamed from: j32.k$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super Map<Integer, ? extends InterfaceC33570c>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f138505d;

        /* renamed from: e */
        public /* synthetic */ Object f138506e;

        /* renamed from: f */
        public final /* synthetic */ FlightsSearchQueryInputs f138507f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FlightsSearchQueryInputs flightsSearchQueryInputs, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f138507f = flightsSearchQueryInputs;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f138507f, continuation);
            bVar.f138506e = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super Map<Integer, ? extends InterfaceC33570c>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00b9, code lost:
        
            if (r2.emit(r4, r18) == r1) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0139, code lost:
        
            if (r2.emit(r3, r18) == r1) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0150, code lost:
        
            if (r2.emit(r3, r18) == r1) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0152, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 342
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: j32.C36106k.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: Merge.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.experiencecontainer.searchResults.presentation.FlightsSearchResultsListViewModel$special$$inlined$flatMapLatest$1", m123675f = "FlightsSearchResultsListViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: j32.k$c */
    public static final class c extends SuspendLambda implements Function3<InterfaceC5606j<? super Map<Integer, ? extends InterfaceC33570c>>, FlightsSearchQueryInputs, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f138508d;

        /* renamed from: e */
        public /* synthetic */ Object f138509e;

        /* renamed from: f */
        public /* synthetic */ Object f138510f;

        /* renamed from: g */
        public final /* synthetic */ C36106k f138511g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Continuation continuation, C36106k c36106k) {
            super(3, continuation);
            this.f138511g = c36106k;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super Map<Integer, ? extends InterfaceC33570c>> interfaceC5606j, FlightsSearchQueryInputs flightsSearchQueryInputs, Continuation<? super Unit> continuation) {
            c cVar = new c(continuation, this.f138511g);
            cVar.f138509e = interfaceC5606j;
            cVar.f138510f = flightsSearchQueryInputs;
            return cVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f138508d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f138509e;
                InterfaceC5604i interfaceC5604iM108064r3 = this.f138511g.m108064r3((FlightsSearchQueryInputs) this.f138510f);
                this.f138508d = 1;
                if (C5608k.m25712y(interfaceC5606j, interfaceC5604iM108064r3, this) == objM68194g) {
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
    }

    public C36106k() {
        InterfaceC5595d0<FlightsSearchQueryInputs> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this._queryInput = interfaceC5595d0M25715b;
        this._uiState = C5608k.m25683d0(C5608k.m25697k0(interfaceC5595d0M25715b, new c(null, this)), C4089e1.m18680a(this), InterfaceC5617o0.INSTANCE.m25748c(), C41077t.m123590j());
        m108063q3(new FlightsSearchQueryInputs(0, 0, 1, null));
    }

    @NotNull
    public final InterfaceC5625s0<Map<Integer, InterfaceC33570c>> getUiState() {
        return this._uiState;
    }

    /* renamed from: q3 */
    public final void m108063q3(@NotNull FlightsSearchQueryInputs queryInput) {
        Intrinsics.checkNotNullParameter(queryInput, "queryInput");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(queryInput, null), 3, null);
    }

    @NoTestCoverageGenerated
    /* renamed from: r3 */
    public final InterfaceC5604i<Map<Integer, InterfaceC33570c>> m108064r3(FlightsSearchQueryInputs queryInput) {
        return C5608k.m25659J(new b(queryInput, null));
    }
}
