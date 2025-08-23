package gx1;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import ey1.InterfaceC26106b;
import jx1.DealsSearchFormData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p577rj.DealsSearchFormQuery;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;

/* compiled from: DealsSearchFormRepository.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lgx1/b;", "Lgx1/a;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "Ley1/b;", "Lrj/a$c;", "Ljx1/b;", "mapper", "<init>", "(Luz2/n;Ltz2/g;Ley1/b;)V", "Lyw1/d;", "searchFormCriteria", "Law3/s0;", "Luz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyw1/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "b", "Ltz2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ley1/b;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gx1.b */
/* loaded from: classes18.dex */
public final class C31004b implements InterfaceC31003a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26106b<DealsSearchFormQuery.Data, DealsSearchFormData> mapper;

    /* compiled from: DealsSearchFormRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.data.DealsSearchFormRepositoryImpl", m123675f = "DealsSearchFormRepository.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP, 51}, m123677m = "invoke")
    /* renamed from: gx1.b$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f116002d;

        /* renamed from: e */
        public Object f116003e;

        /* renamed from: f */
        public /* synthetic */ Object f116004f;

        /* renamed from: h */
        public int f116006h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f116004f = obj;
            this.f116006h |= Integer.MIN_VALUE;
            return C31004b.this.mo92423a(null, this);
        }
    }

    /* compiled from: DealsSearchFormRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gx1.b$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<DealsSearchFormData>> f116007d;

        /* renamed from: e */
        public final /* synthetic */ C31004b f116008e;

        public b(InterfaceC5597e0<AbstractC76863d<DealsSearchFormData>> interfaceC5597e0, C31004b c31004b) {
            this.f116007d = interfaceC5597e0;
            this.f116008e = c31004b;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<DealsSearchFormQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f116007d.emit(this.f116008e.mapper.mo77404b(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    public C31004b(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider, @NotNull InterfaceC26106b<DealsSearchFormQuery.Data, DealsSearchFormData> mapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.mapper = mapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // gx1.InterfaceC31003a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo92423a(@org.jetbrains.annotations.NotNull yw1.DealDiscoveryResultInput r23, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5625s0<? extends uz2.AbstractC76863d<jx1.DealsSearchFormData>>> r24) {
        /*
            r22 = this;
            r0 = r22
            r1 = r24
            boolean r2 = r1 instanceof gx1.C31004b.a
            if (r2 == 0) goto L18
            r2 = r1
            gx1.b$a r2 = (gx1.C31004b.a) r2
            int r3 = r2.f116006h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f116006h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            gx1.b$a r2 = new gx1.b$a
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f116004f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f116006h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L51
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f116002d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f116003e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f116002d
            gx1.b r3 = (gx1.C31004b) r3
            kotlin.ResultKt.m122984b(r1)
            r21 = r1
            r1 = r0
            r0 = r3
            r3 = r21
            goto La3
        L51:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            uz2.n r3 = r0.sharedUIRepo
            rj.a r5 = new rj.a
            tz2.g r6 = r0.contextInputProvider
            md0.u40 r6 = r6.contextInput()
            md0.pd0 r7 = new md0.pd0
            md0.bw2 r8 = new md0.bw2
            ma.w0$b r9 = ma.AbstractC46506w0.INSTANCE
            md0.gw2 r15 = new md0.gw2
            ma.w0 r17 = r23.m270726d()
            java.util.List r18 = r23.m270728f()
            r19 = 1
            r20 = 0
            r16 = 0
            r15.<init>(r16, r17, r18, r19, r20)
            ma.w0$c r9 = r9.m146518b(r15)
            r8.<init>(r9)
            r7.<init>(r8, r14, r13, r14)
            r5.<init>(r6, r7)
            r10.f116002d = r0
            r10.f116003e = r1
            r10.f116006h = r4
            r4 = r5
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 62
            r12 = 0
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto La3
            goto Lba
        La3:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            gx1.b$b r4 = new gx1.b$b
            r4.<init>(r1, r0)
            r10.f116002d = r1
            r10.f116003e = r14
            r10.f116006h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto Lbb
        Lba:
            return r2
        Lbb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gx1.C31004b.mo92423a(yw1.d, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
