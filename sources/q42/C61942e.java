package q42;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p045bq.FlightsDetailPriceSummaryQuery;
import r42.C63660a;
import s42.InterfaceC67909c;
import s42.PriceSummaryModel;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;

/* compiled from: PriceSummaryRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lq42/e;", "Ls42/c;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "<init>", "(Luz2/n;Ltz2/g;)V", "Lq42/b;", "input", "Law3/i;", "Luz2/d;", "Ls42/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq42/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "b", "Ltz2/g;", "Lr42/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lr42/a;", "responseMapper", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q42.e */
/* loaded from: classes19.dex */
public final class C61942e implements InterfaceC67909c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C63660a responseMapper;

    /* compiled from: PriceSummaryRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.data.PriceSummaryRepositoryImpl", m123675f = "PriceSummaryRepositoryImpl.kt", m123676l = {Constants.MAX_NUMBER_OF_DAYS_SELECTED, 36}, m123677m = "invoke")
    /* renamed from: q42.e$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f246279d;

        /* renamed from: e */
        public Object f246280e;

        /* renamed from: f */
        public /* synthetic */ Object f246281f;

        /* renamed from: h */
        public int f246283h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f246281f = obj;
            this.f246283h |= Integer.MIN_VALUE;
            return C61942e.this.mo193194a(null, this);
        }
    }

    /* compiled from: PriceSummaryRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q42.e$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<PriceSummaryModel>> f246284d;

        /* renamed from: e */
        public final /* synthetic */ C61942e f246285e;

        public b(InterfaceC5597e0<AbstractC76863d<PriceSummaryModel>> interfaceC5597e0, C61942e c61942e) {
            this.f246284d = interfaceC5597e0;
            this.f246285e = c61942e;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<FlightsDetailPriceSummaryQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f246284d.emit(this.f246285e.responseMapper.m198208e(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    public C61942e(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.responseMapper = new C63660a();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // s42.InterfaceC67909c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo193194a(@org.jetbrains.annotations.NotNull q42.FlightInfoSitePriceSummaryInputParams r30, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<s42.PriceSummaryModel>>> r31) {
        /*
            r29 = this;
            r0 = r29
            r1 = r31
            boolean r2 = r1 instanceof q42.C61942e.a
            if (r2 == 0) goto L18
            r2 = r1
            q42.e$a r2 = (q42.C61942e.a) r2
            int r3 = r2.f246283h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f246283h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            q42.e$a r2 = new q42.e$a
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f246281f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f246283h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L51
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f246279d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f246280e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f246279d
            q42.e r3 = (q42.C61942e) r3
            kotlin.ResultKt.m122984b(r1)
            r28 = r1
            r1 = r0
            r0 = r3
            r3 = r28
            goto Lb5
        L51:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            ma.w0 r3 = r30.m193183d()
            java.lang.Object r3 = r3.m146515a()
            r15 = r3
            md0.x21 r15 = (md0.FlightsDetailCriteriaInput) r15
            if (r15 == 0) goto Lcd
            uz2.n r3 = r0.sharedUIRepo
            tz2.g r5 = r0.contextInputProvider
            md0.u40 r5 = r5.contextInput()
            ma.w0$b r6 = ma.AbstractC46506w0.INSTANCE
            md0.mc1 r7 = r30.getCurrentStep()
            ma.w0 r19 = r6.m146519c(r7)
            r26 = 1015(0x3f7, float:1.422E-42)
            r27 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            md0.x21 r6 = md0.FlightsDetailCriteriaInput.m162037b(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            ma.w0 r7 = r30.m193184e()
            bq.a r8 = new bq.a
            r8.<init>(r6, r7, r5)
            r10.f246279d = r0
            r10.f246280e = r1
            r10.f246283h = r4
            r5 = 0
            r6 = 0
            r7 = 0
            r4 = r8
            r8 = 0
            r9 = 0
            r11 = 62
            r12 = 0
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto Lb5
            goto Lcc
        Lb5:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            q42.e$b r4 = new q42.e$b
            r4.<init>(r1, r0)
            r10.f246279d = r1
            r10.f246280e = r14
            r10.f246283h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto Lcd
        Lcc:
            return r2
        Lcd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q42.C61942e.mo193194a(q42.b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
