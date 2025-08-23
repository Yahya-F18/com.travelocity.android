package ap2;

import a03.InterfaceC0087n;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bp2.MonthlyPriceInsights;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import x10.SearchFormPriceInsightsQuery;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightsManager.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001d0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&¨\u0006("}, m122960d2 = {"Lap2/k;", "", "Lmd0/u40;", "context", "La03/n;", "Lx10/c$c;", "monthlyPriceQueryViewModel", "<init>", "(Lmd0/u40;La03/n;)V", "", "gaiaId", "Lxv3/o0;", "scope", "", "d", "(Ljava/lang/String;Lxv3/o0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "e", "()Lmd0/u40;", "b", "La03/n;", "g", "()La03/n;", "Lxv3/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxv3/b2;", "monthlyPriceJob", "", "Lbp2/f;", "Ljava/util/Map;", "cachedMonthlyPriceInsights", "Law3/e0;", "Law3/e0;", "_monthlyPriceInsights", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "()Law3/s0;", "monthlyPriceInsights", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ap2.k */
/* loaded from: classes2.dex */
public final class C5056k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<SearchFormPriceInsightsQuery.Data> monthlyPriceQueryViewModel;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC84046b2 monthlyPriceJob;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, MonthlyPriceInsights> cachedMonthlyPriceInsights;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<MonthlyPriceInsights> _monthlyPriceInsights;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<MonthlyPriceInsights> monthlyPriceInsights;

    /* compiled from: PriceInsightsManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.helpers.PriceInsightsManager$fetchMonthlyPriceInsights$2", m123675f = "PriceInsightsManager.kt", m123676l = {50}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ap2.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f27456d;

        /* renamed from: f */
        public final /* synthetic */ String f27458f;

        /* compiled from: PriceInsightsManager.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ap2.k$a$a, reason: collision with other inner class name */
        public static final class C89281a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C5056k f27459d;

            /* renamed from: e */
            public final /* synthetic */ String f27460e;

            public C89281a(C5056k c5056k, String str) {
                this.f27459d = c5056k;
                this.f27460e = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MonthlyPriceInsights monthlyPriceInsights, Continuation<? super Unit> continuation) {
                Object value;
                InterfaceC84046b2 interfaceC84046b2;
                this.f27459d.cachedMonthlyPriceInsights.put(this.f27460e, monthlyPriceInsights);
                InterfaceC5597e0 interfaceC5597e0 = this.f27459d._monthlyPriceInsights;
                do {
                    value = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value, monthlyPriceInsights));
                if (!monthlyPriceInsights.getIsLoading() && (interfaceC84046b2 = this.f27459d.monthlyPriceJob) != null) {
                    InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
                }
                return Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ap2.k$a$b */
        public static final class b implements InterfaceC5604i<MonthlyPriceInsights> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f27461d;

            /* renamed from: e */
            public final /* synthetic */ String f27462e;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: ap2.k$a$b$a, reason: collision with other inner class name */
            public static final class C89282a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f27463d;

                /* renamed from: e */
                public final /* synthetic */ String f27464e;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.helpers.PriceInsightsManager$fetchMonthlyPriceInsights$2$invokeSuspend$$inlined$map$1$2", m123675f = "PriceInsightsManager.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: ap2.k$a$b$a$a, reason: collision with other inner class name */
                public static final class C89283a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f27465d;

                    /* renamed from: e */
                    public int f27466e;

                    public C89283a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f27465d = obj;
                        this.f27466e |= Integer.MIN_VALUE;
                        return C89282a.this.emit(null, this);
                    }
                }

                public C89282a(InterfaceC5606j interfaceC5606j, String str) {
                    this.f27463d = interfaceC5606j;
                    this.f27464e = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof ap2.C5056k.a.b.C89282a.C89283a
                        if (r0 == 0) goto L13
                        r0 = r7
                        ap2.k$a$b$a$a r0 = (ap2.C5056k.a.b.C89282a.C89283a) r0
                        int r1 = r0.f27466e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f27466e = r1
                        goto L18
                    L13:
                        ap2.k$a$b$a$a r0 = new ap2.k$a$b$a$a
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.f27465d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f27466e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L5d
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.f27463d
                        uz2.d r6 = (uz2.AbstractC76863d) r6
                        boolean r2 = r6 instanceof uz2.AbstractC76863d.Loading
                        if (r2 == 0) goto L45
                        bp2.f r6 = new bp2.f
                        java.lang.String r5 = r5.f27464e
                        r2 = 0
                        r6.<init>(r5, r2, r3)
                        goto L54
                    L45:
                        bp2.f r2 = new bp2.f
                        java.lang.String r5 = r5.f27464e
                        java.lang.Object r6 = r6.mo240752a()
                        x10.c$c r6 = (x10.SearchFormPriceInsightsQuery.Data) r6
                        r4 = 0
                        r2.<init>(r5, r6, r4)
                        r6 = r2
                    L54:
                        r0.f27466e = r3
                        java.lang.Object r5 = r7.emit(r6, r0)
                        if (r5 != r1) goto L5d
                        return r1
                    L5d:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ap2.C5056k.a.b.C89282a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(InterfaceC5604i interfaceC5604i, String str) {
                this.f27461d = interfaceC5604i;
                this.f27462e = str;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super MonthlyPriceInsights> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f27461d.collect(new C89282a(interfaceC5606j, this.f27462e), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f27458f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C5056k.this.new a(this.f27458f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f27456d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0087n.a.m243a(C5056k.this.m23941g(), new SearchFormPriceInsightsQuery(C5056k.this.getContext(), AbstractC46506w0.INSTANCE.m146518b(this.f27458f)), null, null, false, 14, null);
                b bVar = new b(C5056k.this.m23941g().getState(), this.f27458f);
                C89281a c89281a = new C89281a(C5056k.this, this.f27458f);
                this.f27456d = 1;
                if (bVar.collect(c89281a, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C5056k(@NotNull ContextInput context, @NotNull InterfaceC0087n<SearchFormPriceInsightsQuery.Data> monthlyPriceQueryViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(monthlyPriceQueryViewModel, "monthlyPriceQueryViewModel");
        this.context = context;
        this.monthlyPriceQueryViewModel = monthlyPriceQueryViewModel;
        this.cachedMonthlyPriceInsights = new LinkedHashMap();
        InterfaceC5597e0<MonthlyPriceInsights> interfaceC5597e0M25784a = C5629u0.m25784a(new MonthlyPriceInsights(null, null, false, 7, null));
        this._monthlyPriceInsights = interfaceC5597e0M25784a;
        this.monthlyPriceInsights = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    /* renamed from: d */
    public final void m23938d(String gaiaId, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (gaiaId == null) {
            return;
        }
        InterfaceC84046b2 interfaceC84046b2 = this.monthlyPriceJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        MonthlyPriceInsights monthlyPriceInsights = this.cachedMonthlyPriceInsights.get(gaiaId);
        if ((monthlyPriceInsights != null ? monthlyPriceInsights.getMonthlyPrices() : null) == null) {
            this.monthlyPriceJob = C84086k.m264625d(scope, null, null, new a(gaiaId, null), 3, null);
        } else {
            InterfaceC5597e0<MonthlyPriceInsights> interfaceC5597e0 = this._monthlyPriceInsights;
            while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), monthlyPriceInsights)) {
            }
        }
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC5625s0<MonthlyPriceInsights> m23940f() {
        return this.monthlyPriceInsights;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC0087n<SearchFormPriceInsightsQuery.Data> m23941g() {
        return this.monthlyPriceQueryViewModel;
    }
}
