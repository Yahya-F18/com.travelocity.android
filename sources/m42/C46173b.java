package m42;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import n42.InterfaceC53680a;
import org.jetbrains.annotations.NotNull;
import p649up.FlightsInfoSitePriceMatchPromiseQuery;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;

/* compiled from: PriceDropProtectionRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lm42/b;", "Ln42/a;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "<init>", "(Luz2/n;Ltz2/g;)V", "Lmd0/x21;", "input", "Law3/i;", "Luz2/d;", "Lm42/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/x21;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "b", "Ltz2/g;", "Lm42/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lm42/a;", "responseMapper", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m42.b */
/* loaded from: classes19.dex */
public final class C46173b implements InterfaceC53680a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C46172a responseMapper;

    /* compiled from: PriceDropProtectionRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.pricedropprotection.data.PriceDropProtectionRepositoryImpl", m123675f = "PriceDropProtectionRepositoryImpl.kt", m123676l = {27, 32}, m123677m = "invoke")
    /* renamed from: m42.b$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f185404d;

        /* renamed from: e */
        public Object f185405e;

        /* renamed from: f */
        public /* synthetic */ Object f185406f;

        /* renamed from: h */
        public int f185408h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f185406f = obj;
            this.f185408h |= Integer.MIN_VALUE;
            return C46173b.this.mo145615a(null, this);
        }
    }

    /* compiled from: PriceDropProtectionRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m42.b$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<PriceDropProtectionToggleCard>> f185409d;

        /* renamed from: e */
        public final /* synthetic */ C46173b f185410e;

        public b(InterfaceC5597e0<AbstractC76863d<PriceDropProtectionToggleCard>> interfaceC5597e0, C46173b c46173b) {
            this.f185409d = interfaceC5597e0;
            this.f185410e = c46173b;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<FlightsInfoSitePriceMatchPromiseQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f185409d.emit(this.f185410e.responseMapper.m145613e(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    public C46173b(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.responseMapper = new C46172a();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // n42.InterfaceC53680a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo145615a(@org.jetbrains.annotations.NotNull md0.FlightsDetailCriteriaInput r25, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<m42.PriceDropProtectionToggleCard>>> r26) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            boolean r2 = r1 instanceof m42.C46173b.a
            if (r2 == 0) goto L18
            r2 = r1
            m42.b$a r2 = (m42.C46173b.a) r2
            int r3 = r2.f185408h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f185408h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            m42.b$a r2 = new m42.b$a
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f185406f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f185408h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L51
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f185404d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f185405e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f185404d
            m42.b r3 = (m42.C46173b) r3
            kotlin.ResultKt.m122984b(r1)
            r23 = r1
            r1 = r0
            r0 = r3
            r3 = r23
            goto L92
        L51:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            uz2.n r3 = r0.sharedUIRepo
            up.c r15 = new up.c
            tz2.g r5 = r0.contextInputProvider
            md0.u40 r16 = r5.contextInput()
            ma.w0$b r5 = ma.AbstractC46506w0.INSTANCE
            r6 = r25
            ma.w0$c r18 = r5.m146518b(r6)
            r21 = 26
            r22 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r10.f185404d = r0
            r10.f185405e = r1
            r10.f185408h = r4
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 62
            r12 = 0
            r4 = r15
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto L92
            goto La9
        L92:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            m42.b$b r4 = new m42.b$b
            r4.<init>(r1, r0)
            r10.f185404d = r1
            r10.f185405e = r14
            r10.f185408h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto Laa
        La9:
            return r2
        Laa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m42.C46173b.mo145615a(md0.x21, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
