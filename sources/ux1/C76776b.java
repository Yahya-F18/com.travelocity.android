package ux1;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ey1.InterfaceC26106b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p457nx.PriceInsightSubscriptionsQuery;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import wx1.DealTrackingInsightsData;
import xv3.C84060e1;

/* compiled from: DealsTrackingRepository.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lux1/b;", "Lux1/a;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "Ley1/b;", "Lnx/c$b;", "Lwx1/d;", "mapper", "<init>", "(Luz2/n;Ltz2/g;Ley1/b;)V", "Law3/i;", "Luz2/d;", "fetch", "()Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/n;", "b", "Ltz2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ley1/b;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ux1.b */
/* loaded from: classes18.dex */
public final class C76776b implements InterfaceC76775a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26106b<PriceInsightSubscriptionsQuery.Data, DealTrackingInsightsData> mapper;

    /* compiled from: DealsTrackingRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lwx1/d;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.data.DealsTrackingRepositoryImpl$fetch$1", m123675f = "DealsTrackingRepository.kt", m123676l = {42, PendingPointsDialogFragment.CRUISE_DAYS, 52}, m123677m = "invokeSuspend")
    /* renamed from: ux1.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends DealTrackingInsightsData>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311451d;

        /* renamed from: e */
        public /* synthetic */ Object f311452e;

        /* compiled from: DealsTrackingRepository.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ux1.b$a$a, reason: collision with other inner class name */
        public static final class C90199a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<DealTrackingInsightsData>> f311454d;

            /* renamed from: e */
            public final /* synthetic */ C76776b f311455e;

            /* JADX WARN: Multi-variable type inference failed */
            public C90199a(InterfaceC5606j<? super AbstractC76863d<DealTrackingInsightsData>> interfaceC5606j, C76776b c76776b) {
                this.f311454d = interfaceC5606j;
                this.f311455e = c76776b;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<PriceInsightSubscriptionsQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f311454d.emit(this.f311455e.mapper.mo77404b(abstractC76863d), continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C76776b.this.new a(continuation);
            aVar.f311452e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<DealTrackingInsightsData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
        
            if (r0.collect(r1, r14) != r10) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r10 = du3.C23268a.m68194g()
                int r0 = r14.f311451d
                r11 = 3
                r1 = 1
                r2 = 2
                r12 = 0
                if (r0 == 0) goto L32
                if (r0 == r1) goto L29
                if (r0 == r2) goto L1f
                if (r0 != r11) goto L17
                kotlin.ResultKt.m122984b(r15)
                goto L96
            L17:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1f:
                java.lang.Object r0 = r14.f311452e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r15)
                r13 = r0
                r0 = r15
                goto L7e
            L29:
                java.lang.Object r0 = r14.f311452e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r15)
            L30:
                r13 = r0
                goto L49
            L32:
                kotlin.ResultKt.m122984b(r15)
                java.lang.Object r0 = r14.f311452e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                uz2.d$b r3 = new uz2.d$b
                r3.<init>(r12, r12, r2, r12)
                r14.f311452e = r0
                r14.f311451d = r1
                java.lang.Object r1 = r0.emit(r3, r14)
                if (r1 != r10) goto L30
                goto L95
            L49:
                ux1.b r0 = ux1.C76776b.this
                uz2.n r0 = ux1.C76776b.m240526c(r0)
                nx.c r1 = new nx.c
                ux1.b r3 = ux1.C76776b.this
                tz2.g r3 = ux1.C76776b.m240524a(r3)
                md0.u40 r3 = r3.contextInput()
                ma.w0$b r4 = ma.AbstractC46506w0.INSTANCE
                md0.op1 r5 = md0.op1.f197182g
                java.util.List r5 = kotlin.collections.C41062e.m123518e(r5)
                ma.w0$c r4 = r4.m146518b(r5)
                r1.<init>(r3, r4)
                r14.f311452e = r13
                r14.f311451d = r2
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r8 = 62
                r9 = 0
                r7 = r14
                java.lang.Object r0 = uz2.InterfaceC76873n.a.m240799a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto L7e
                goto L95
            L7e:
                aw3.i r0 = (aw3.InterfaceC5604i) r0
                aw3.i r0 = aw3.C5608k.m25686f(r0)
                ux1.b$a$a r1 = new ux1.b$a$a
                ux1.b r2 = ux1.C76776b.this
                r1.<init>(r13, r2)
                r14.f311452e = r12
                r14.f311451d = r11
                java.lang.Object r0 = r0.collect(r1, r14)
                if (r0 != r10) goto L96
            L95:
                return r10
            L96:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ux1.C76776b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends DealTrackingInsightsData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<DealTrackingInsightsData>>) interfaceC5606j, continuation);
        }
    }

    public C76776b(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider, @NotNull InterfaceC26106b<PriceInsightSubscriptionsQuery.Data, DealTrackingInsightsData> mapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.mapper = mapper;
    }

    @Override // ux1.InterfaceC76775a
    @NotNull
    public InterfaceC5604i<AbstractC76863d<DealTrackingInsightsData>> fetch() {
        return C5608k.m25663N(C5608k.m25659J(new a(null)), C84060e1.m264496c());
    }
}
