package fx2;

import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import du3.C23268a;
import ex2.AbstractC25960k;
import ex2.C25965p;
import ex2.InterfaceC25962m;
import ex2.TypeaheadData;
import ex2.TypeaheadItem;
import ex2.TypeaheadState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jd0.TripsLocationTypeaheadQuery;
import k50.TripsUIClickstreamAnalytics;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.TripsLocationTypeaheadCriteriaInput;
import od3.EGDSTypeaheadList;
import od3.EGDSTypeaheadListItem;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import v80.TripsUISearchLocationAnalytics;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TypeaheadViewModel.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u001a\u001a\u00020\u000e2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0!*\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b$\u0010%J;\u0010'\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\"2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010*J)\u0010.\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\n2\u0006\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010/J1\u00100\u001a\u00020\u000e2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018H\u0002¢\u0006\u0004\b0\u0010\u001bJ\u001d\u00101\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u0010*J\u0015\u00105\u001a\u0004\u0018\u00010\"*\u000204H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000eH\u0002¢\u0006\u0004\b7\u0010*J\u0015\u0010:\u001a\u00020\u000e2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\t0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020I0Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001c\u0010]\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020_0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0011\u0010e\u001a\u00020D8F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0011\u0010g\u001a\u00020D8F¢\u0006\u0006\u001a\u0004\bf\u0010d¨\u0006h"}, m122960d2 = {"Lfx2/e;", "Landroidx/lifecycle/d1;", "Lex2/l;", "typeaheadData", "Ltz2/v;", "tracking", "Lmd0/u40;", "contextInput", "Lkotlin/Function1;", "", "", "drawableFinder", "<init>", "(Lex2/l;Ltz2/v;Lmd0/u40;Lkotlin/jvm/functions/Function1;)V", "", "F3", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "H3", "searchTerm", "y3", "(Ljava/lang/String;)V", "Lex2/k;", "eventHandler", "Lkotlin/Function0;", "hideTypeAhead", "P3", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "M3", "Ljd0/a$f;", "typeaheadResponseData", "S3", "(Ljd0/a$f;)V", "", "Lex2/n;", "Lod3/d;", "T3", "(Ljava/util/List;)Ljava/util/List;", "item", "N3", "(Lex2/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "R3", "()V", "queryInput", "itemIndex", "name", "J3", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "K3", "D3", "(Lkotlin/jvm/functions/Function0;)V", "I3", "Lod3/c;", "U3", "(Lod3/c;)Lex2/n;", "clearInput", "Lex2/m;", "action", "E3", "(Lex2/m;)V", "d", "Lex2/l;", "B3", "()Lex2/l;", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "", "g", "Z", "shouldDebounce", "Law3/e0;", "Lex2/o;", "h", "Law3/e0;", "_typeaheadState", "Law3/i;", "i", "Law3/i;", "inputFlow", "Law3/s0;", "j", "Law3/s0;", "C3", "()Law3/s0;", "typeaheadState", "Lex2/p;", "k", "Lex2/p;", "tracker", "l", "Ljava/util/List;", "tripsTypeaheadItems", "La03/n;", "Ljd0/a$b;", "m", "La03/n;", "sharedUIViewModel", "A3", "()Z", "showMyLocation", "z3", "showEmptyAttributes", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fx2.e */
/* loaded from: classes2.dex */
public final class C28490e extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TypeaheadData typeaheadData;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Integer> drawableFinder;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean shouldDebounce;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<TypeaheadState> _typeaheadState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<String> inputFlow;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<TypeaheadState> typeaheadState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C25965p tracker;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public List<TypeaheadItem> tripsTypeaheadItems;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<TripsLocationTypeaheadQuery.Data> sharedUIViewModel;

    /* compiled from: TypeaheadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.typeahead.viewmodel.TypeaheadViewModel$1$1", m123675f = "TypeaheadViewModel.kt", m123676l = {67}, m123677m = "invokeSuspend")
    /* renamed from: fx2.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f105663d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C28490e.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f105663d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C28490e c28490e = C28490e.this;
                this.f105663d = 1;
                if (c28490e.m84879H3(this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TypeaheadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.typeahead.viewmodel.TypeaheadViewModel$1$2", m123675f = "TypeaheadViewModel.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: fx2.e$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f105665d;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C28490e.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f105665d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C28490e c28490e = C28490e.this;
                this.f105665d = 1;
                if (c28490e.m84878F3(this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TypeaheadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.typeahead.viewmodel.TypeaheadViewModel$fetchSuggestions$1", m123675f = "TypeaheadViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fx2.e$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f105667d;

        /* renamed from: f */
        public final /* synthetic */ TripsLocationTypeaheadQuery f105669f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(TripsLocationTypeaheadQuery tripsLocationTypeaheadQuery, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f105669f = tripsLocationTypeaheadQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C28490e.this.new c(this.f105669f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f105667d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m244b(C28490e.this.sharedUIViewModel, this.f105669f, null, null, false, null, 14, null);
            C28490e.this.shouldDebounce = true;
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TypeaheadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.typeahead.viewmodel.TypeaheadViewModel$observeInputChange$3", m123675f = "TypeaheadViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fx2.e$d */
    public static final class d extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f105670d;

        /* renamed from: e */
        public /* synthetic */ Object f105671e;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = C28490e.this.new d(continuation);
            dVar.f105671e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            C23268a.m68194g();
            if (this.f105670d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            String str = (String) this.f105671e;
            if (str.length() == 0) {
                InterfaceC5597e0 interfaceC5597e0 = C28490e.this._typeaheadState;
                do {
                    value = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value, TypeaheadState.m76917b((TypeaheadState) value, null, false, C41063f.m123527n(), 1, null)));
            } else {
                C28490e.this.m84890y3(str);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((d) create(str, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TypeaheadViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.typeahead.viewmodel.TypeaheadViewModel", m123675f = "TypeaheadViewModel.kt", m123676l = {107}, m123677m = "observeTypeaheadQueryResponse")
    /* renamed from: fx2.e$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f105673d;

        /* renamed from: f */
        public int f105675f;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f105673d = obj;
            this.f105675f |= Integer.MIN_VALUE;
            return C28490e.this.m84879H3(this);
        }
    }

    /* compiled from: TypeaheadViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fx2.e$f */
    public static final class f<T> implements InterfaceC5606j {
        public f() {
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<TripsLocationTypeaheadQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                C28490e.this.m84877E3(new InterfaceC25962m.OnTypeaheadResponseReceived(((TripsLocationTypeaheadQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getTripsLocationTypeahead()));
            }
            if (abstractC76863d instanceof AbstractC76863d.Error) {
                C28490e.this.m84877E3(new InterfaceC25962m.OnTypeaheadResponseReceived(null));
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fx2.e$g */
    public static final class g implements InterfaceC5604i<String> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f105677d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: fx2.e$g$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f105678d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.typeahead.viewmodel.TypeaheadViewModel$special$$inlined$map$1$2", m123675f = "TypeaheadViewModel.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: fx2.e$g$a$a, reason: collision with other inner class name */
            public static final class C89708a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f105679d;

                /* renamed from: e */
                public int f105680e;

                public C89708a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f105679d = obj;
                    this.f105680e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j) {
                this.f105678d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof fx2.C28490e.g.a.C89708a
                    if (r0 == 0) goto L13
                    r0 = r6
                    fx2.e$g$a$a r0 = (fx2.C28490e.g.a.C89708a) r0
                    int r1 = r0.f105680e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f105680e = r1
                    goto L18
                L13:
                    fx2.e$g$a$a r0 = new fx2.e$g$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f105679d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f105680e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L45
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f105678d
                    ex2.o r5 = (ex2.TypeaheadState) r5
                    java.lang.String r5 = r5.getInput()
                    r0.f105680e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: fx2.C28490e.g.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public g(InterfaceC5604i interfaceC5604i) {
            this.f105677d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super String> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f105677d.collect(new a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C28490e(@NotNull TypeaheadData typeaheadData, @NotNull InterfaceC74590v tracking, @NotNull ContextInput contextInput, @NotNull Function1<? super String, Integer> drawableFinder) {
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(drawableFinder, "drawableFinder");
        this.typeaheadData = typeaheadData;
        this.contextInput = contextInput;
        this.drawableFinder = drawableFinder;
        InterfaceC5597e0<TypeaheadState> interfaceC5597e0M25784a = C5629u0.m25784a(new TypeaheadState(typeaheadData.getInputValue(), false, null, 6, null));
        this._typeaheadState = interfaceC5597e0M25784a;
        this.inputFlow = new g(interfaceC5597e0M25784a);
        this.typeaheadState = interfaceC5597e0M25784a;
        this.tracker = new C25965p(tracking);
        this.tripsTypeaheadItems = C41063f.m123527n();
        this.sharedUIViewModel = C66892f0.m209688m(null, false, false, 7, null);
        InterfaceC84103o0 interfaceC84103o0M18680a = C4089e1.m18680a(this);
        C84086k.m264625d(interfaceC84103o0M18680a, null, null, new a(null), 3, null);
        C84086k.m264625d(interfaceC84103o0M18680a, null, null, new b(null), 3, null);
    }

    /* renamed from: G3 */
    public static final long m84859G3(C28490e c28490e, String it) {
        TypeaheadState value;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it.length() > 0 ? it : null) != null) {
            InterfaceC5597e0<TypeaheadState> interfaceC5597e0 = c28490e._typeaheadState;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, TypeaheadState.m76917b(value, null, c28490e.typeaheadData.getShowLoadingSkeleton(), null, 5, null)));
        }
        if (!c28490e.shouldDebounce || it.length() <= 0 || c28490e.typeaheadData.getDebounceRate() == null) {
            return 0L;
        }
        return c28490e.typeaheadData.getDebounceRate().longValue();
    }

    /* renamed from: L3 */
    public static final Unit m84860L3(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: O3 */
    public static final Unit m84861O3(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Q3 */
    public static final Unit m84862Q3(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final boolean m84873A3() {
        return this.typeaheadData.getShowMyLocation() && this._typeaheadState.getValue().getInput().length() == 0;
    }

    @NotNull
    /* renamed from: B3, reason: from getter */
    public final TypeaheadData getTypeaheadData() {
        return this.typeaheadData;
    }

    @NotNull
    /* renamed from: C3 */
    public final InterfaceC5625s0<TypeaheadState> m84875C3() {
        return this.typeaheadState;
    }

    /* renamed from: D3 */
    public final void m84876D3(Function0<Unit> hideTypeAhead) {
        m84880I3();
        hideTypeAhead.invoke();
        clearInput();
    }

    /* renamed from: E3 */
    public final void m84877E3(@NotNull InterfaceC25962m action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC25962m.OnTypeaheadInputChanged) {
            m84883M3(((InterfaceC25962m.OnTypeaheadInputChanged) action).getInput());
            return;
        }
        if (action instanceof InterfaceC25962m.OnTypeaheadResponseReceived) {
            m84887S3(((InterfaceC25962m.OnTypeaheadResponseReceived) action).getTypeaheadData());
            return;
        }
        if (action instanceof InterfaceC25962m.OnTypeaheadItemClick) {
            InterfaceC25962m.OnTypeaheadItemClick onTypeaheadItemClick = (InterfaceC25962m.OnTypeaheadItemClick) action;
            m84884N3(m84889U3(onTypeaheadItemClick.getTypeaheadBasicItem()), onTypeaheadItemClick.m76909a(), onTypeaheadItemClick.m76910b());
            return;
        }
        if (action instanceof InterfaceC25962m.e) {
            m84886R3();
            return;
        }
        if (action instanceof InterfaceC25962m.OnTypeaheadDismissed) {
            InterfaceC25962m.OnTypeaheadDismissed onTypeaheadDismissed = (InterfaceC25962m.OnTypeaheadDismissed) action;
            m84882K3(onTypeaheadDismissed.m76906a(), onTypeaheadDismissed.m76907b());
        } else {
            if (!(action instanceof InterfaceC25962m.OnMyLocationClicked)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC25962m.OnMyLocationClicked onMyLocationClicked = (InterfaceC25962m.OnMyLocationClicked) action;
            m84885P3(onMyLocationClicked.m76904a(), onMyLocationClicked.m76905b());
        }
    }

    /* renamed from: F3 */
    public final Object m84878F3(Continuation<? super Unit> continuation) {
        Object objM25696k = C5608k.m25696k(C5608k.m25706s(C5608k.m25707t(this.inputFlow), new Function1() { // from class: fx2.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(C28490e.m84859G3(this.f105652d, (String) obj));
            }
        }), new d(null), continuation);
        return objM25696k == C23268a.m68194g() ? objM25696k : Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: H3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m84879H3(kotlin.coroutines.Continuation<?> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof fx2.C28490e.e
            if (r0 == 0) goto L13
            r0 = r5
            fx2.e$e r0 = (fx2.C28490e.e) r0
            int r1 = r0.f105675f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f105675f = r1
            goto L18
        L13:
            fx2.e$e r0 = new fx2.e$e
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f105673d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f105675f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.m122984b(r5)
            goto L48
        L31:
            kotlin.ResultKt.m122984b(r5)
            a03.n<jd0.a$b> r5 = r4.sharedUIViewModel
            aw3.s0 r5 = r5.getState()
            fx2.e$f r2 = new fx2.e$f
            r2.<init>()
            r0.f105675f = r3
            java.lang.Object r4 = r5.collect(r2, r0)
            if (r4 != r1) goto L48
            return r1
        L48:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fx2.C28490e.m84879H3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: I3 */
    public final void m84880I3() {
        TripsUISearchLocationAnalytics.Close close;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        C25965p c25965p = this.tracker;
        boolean isDestination = this.typeaheadData.getIsDestination();
        TripsUISearchLocationAnalytics analytics = this.typeaheadData.getAnalytics();
        c25965p.m76924b(isDestination, (analytics == null || (close = analytics.getClose()) == null || (tripsUIClickstreamAnalytics = close.getTripsUIClickstreamAnalytics()) == null) ? null : tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: J3 */
    public final void m84881J3(String queryInput, Integer itemIndex, String name) {
        TripsUISearchLocationAnalytics.ItemSelected itemSelected;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        C25965p c25965p = this.tracker;
        boolean isDestination = this.typeaheadData.getIsDestination();
        TripsUISearchLocationAnalytics analytics = this.typeaheadData.getAnalytics();
        C25965p.m76922e(c25965p, isDestination, (analytics == null || (itemSelected = analytics.getItemSelected()) == null || (tripsUIClickstreamAnalytics = itemSelected.getTripsUIClickstreamAnalytics()) == null) ? null : tripsUIClickstreamAnalytics.getPayload(), queryInput, name, null, itemIndex, 16, null);
    }

    /* renamed from: K3 */
    public final void m84882K3(Function1<? super AbstractC25960k, Unit> eventHandler, final Function0<Unit> hideTypeAhead) {
        eventHandler.invoke(AbstractC25960k.c.f93971a);
        m84876D3(new Function0() { // from class: fx2.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C28490e.m84860L3(hideTypeAhead);
            }
        });
    }

    /* renamed from: M3 */
    public final void m84883M3(String searchTerm) {
        InterfaceC5597e0<TypeaheadState> interfaceC5597e0 = this._typeaheadState;
        while (true) {
            TypeaheadState value = interfaceC5597e0.getValue();
            String str = searchTerm;
            if (interfaceC5597e0.compareAndSet(value, TypeaheadState.m76917b(value, str, false, null, 6, null))) {
                return;
            } else {
                searchTerm = str;
            }
        }
    }

    /* renamed from: N3 */
    public final void m84884N3(TypeaheadItem item, Function1<? super AbstractC25960k, Unit> eventHandler, final Function0<Unit> hideTypeAhead) {
        if (item != null) {
            m84881J3(this._typeaheadState.getValue().getInput(), Integer.valueOf(this.tripsTypeaheadItems.indexOf(item)), item.getName());
            eventHandler.invoke(new AbstractC25960k.a(item));
            m84876D3(new Function0() { // from class: fx2.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C28490e.m84861O3(hideTypeAhead);
                }
            });
        }
    }

    /* renamed from: P3 */
    public final void m84885P3(Function1<? super AbstractC25960k, Unit> eventHandler, final Function0<Unit> hideTypeAhead) {
        eventHandler.invoke(AbstractC25960k.b.f93970a);
        m84876D3(new Function0() { // from class: fx2.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C28490e.m84862Q3(hideTypeAhead);
            }
        });
    }

    /* renamed from: R3 */
    public final void m84886R3() {
        TripsUISearchLocationAnalytics.Open open;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        C25965p c25965p = this.tracker;
        boolean isDestination = this.typeaheadData.getIsDestination();
        TripsUISearchLocationAnalytics analytics = this.typeaheadData.getAnalytics();
        c25965p.m76925c(isDestination, (analytics == null || (open = analytics.getOpen()) == null || (tripsUIClickstreamAnalytics = open.getTripsUIClickstreamAnalytics()) == null) ? null : tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: S3 */
    public final void m84887S3(TripsLocationTypeaheadQuery.TripsLocationTypeahead typeaheadResponseData) {
        TypeaheadState value;
        TypeaheadState typeaheadState;
        List<EGDSTypeaheadList> listM123527n;
        List<TripsLocationTypeaheadQuery.Item> listM109084a;
        ArrayList arrayList = null;
        if (typeaheadResponseData != null && (listM109084a = typeaheadResponseData.m109084a()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listM109084a.iterator();
            while (it.hasNext()) {
                TripsLocationTypeaheadQuery.OnTripsTypeaheadBasicItem onTripsTypeaheadBasicItem = ((TripsLocationTypeaheadQuery.Item) it.next()).getOnTripsTypeaheadBasicItem();
                TypeaheadItem typeaheadItem = onTripsTypeaheadBasicItem != null ? new TypeaheadItem(onTripsTypeaheadBasicItem.getId(), onTripsTypeaheadBasicItem.getName(), onTripsTypeaheadBasicItem.getLeadingIcon().getIconFragment(), onTripsTypeaheadBasicItem.getAddress(), onTripsTypeaheadBasicItem.getAccessibility()) : null;
                if (typeaheadItem != null) {
                    arrayList2.add(typeaheadItem);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            this.tripsTypeaheadItems = arrayList;
        }
        InterfaceC5597e0<TypeaheadState> interfaceC5597e0 = this._typeaheadState;
        do {
            value = interfaceC5597e0.getValue();
            typeaheadState = value;
            if (arrayList == null || (listM123527n = m84888T3(arrayList)) == null) {
                listM123527n = C41063f.m123527n();
            }
        } while (!interfaceC5597e0.compareAndSet(value, TypeaheadState.m76917b(typeaheadState, null, false, listM123527n, 1, null)));
    }

    /* renamed from: T3 */
    public final List<EGDSTypeaheadList> m84888T3(List<TypeaheadItem> list) {
        List<TypeaheadItem> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (TypeaheadItem typeaheadItem : list2) {
            Integer numInvoke = this.drawableFinder.invoke(typeaheadItem.getIcon().getToken());
            arrayList.add(new EGDSTypeaheadList(null, C41062e.m123518e(new EGDSTypeaheadListItem(typeaheadItem.getName(), typeaheadItem.getAddress(), null, 4, null)), numInvoke != null ? numInvoke.intValue() : C18515R.drawable.icon__place, null, null, 25, null));
        }
        return arrayList;
    }

    /* renamed from: U3 */
    public final TypeaheadItem m84889U3(InterfaceC57374c interfaceC57374c) {
        Object next;
        Iterator<T> it = this.tripsTypeaheadItems.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(interfaceC57374c.getText(), ((TypeaheadItem) next).getName())) {
                break;
            }
        }
        return (TypeaheadItem) next;
    }

    public final void clearInput() {
        TypeaheadState value;
        InterfaceC5597e0<TypeaheadState> interfaceC5597e0 = this._typeaheadState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, TypeaheadState.m76917b(value, "", false, C41063f.m123527n(), 2, null)));
    }

    /* renamed from: y3 */
    public final void m84890y3(String searchTerm) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(new TripsLocationTypeaheadQuery(this.contextInput, new TripsLocationTypeaheadCriteriaInput(searchTerm)), null), 3, null);
    }

    /* renamed from: z3 */
    public final boolean m84891z3() {
        return (m84873A3() || this._typeaheadState.getValue().getIsLoading() || !this._typeaheadState.getValue().m76920d().isEmpty()) ? false : true;
    }
}
