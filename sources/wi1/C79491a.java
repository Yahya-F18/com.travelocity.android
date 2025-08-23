package wi1;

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
import org.jetbrains.annotations.NotNull;
import sk.StaticDetailsQuery;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import xi1.C83020b;
import yi1.InterfaceC85502k;
import yi1.LXStaticSection;

/* compiled from: LXStaticDetailsRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwi1/a;", "Lyi1/k;", "Luz2/n;", "sharedUIRepo", "Lxi1/b;", "responseMapper", "<init>", "(Luz2/n;Lxi1/b;)V", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/d1;", "activityDateRangeInput", "Law3/i;", "Luz2/d;", "Lyi1/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/d1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "b", "Lxi1/b;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wi1.a */
/* loaded from: classes18.dex */
public final class C79491a implements InterfaceC85502k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C83020b responseMapper;

    /* compiled from: LXStaticDetailsRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.data.LXStaticDetailsRepositoryImpl", m123675f = "LXStaticDetailsRepositoryImpl.kt", m123676l = {30, 36}, m123677m = "invokeLXStaticDetails")
    /* renamed from: wi1.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f327777d;

        /* renamed from: e */
        public Object f327778e;

        /* renamed from: f */
        public /* synthetic */ Object f327779f;

        /* renamed from: h */
        public int f327781h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f327779f = obj;
            this.f327781h |= Integer.MIN_VALUE;
            return C79491a.this.mo250653a(null, null, null, this);
        }
    }

    /* compiled from: LXStaticDetailsRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wi1.a$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<LXStaticSection>> f327782d;

        /* renamed from: e */
        public final /* synthetic */ C79491a f327783e;

        public b(InterfaceC5597e0<AbstractC76863d<LXStaticSection>> interfaceC5597e0, C79491a c79491a) {
            this.f327782d = interfaceC5597e0;
            this.f327783e = c79491a;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<StaticDetailsQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f327782d.emit(this.f327783e.responseMapper.m262102g(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    public C79491a(@NotNull InterfaceC76873n sharedUIRepo, @NotNull C83020b responseMapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(responseMapper, "responseMapper");
        this.sharedUIRepo = sharedUIRepo;
        this.responseMapper = responseMapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // yi1.InterfaceC85502k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo250653a(@org.jetbrains.annotations.NotNull md0.ContextInput r17, @org.jetbrains.annotations.NotNull java.lang.String r18, md0.ActivityDateRangeInput r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<yi1.LXStaticSection>>> r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r20
            boolean r2 = r1 instanceof wi1.C79491a.a
            if (r2 == 0) goto L18
            r2 = r1
            wi1.a$a r2 = (wi1.C79491a.a) r2
            int r3 = r2.f327781h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f327781h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            wi1.a$a r2 = new wi1.a$a
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f327779f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f327781h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L4f
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f327777d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f327778e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f327777d
            wi1.a r3 = (wi1.C79491a) r3
            kotlin.ResultKt.m122984b(r1)
            r15 = r1
            r1 = r0
            r0 = r3
            r3 = r15
            goto L84
        L4f:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            uz2.n r3 = r0.sharedUIRepo
            sk.l r5 = new sk.l
            ma.w0$b r6 = ma.AbstractC46506w0.INSTANCE
            r7 = r19
            ma.w0 r6 = r6.m146519c(r7)
            r7 = r17
            r8 = r18
            r5.<init>(r7, r8, r6)
            r10.f327777d = r0
            r10.f327778e = r1
            r10.f327781h = r4
            r4 = r5
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 62
            r12 = 0
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto L84
            goto L9b
        L84:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            wi1.a$b r4 = new wi1.a$b
            r4.<init>(r1, r0)
            r10.f327777d = r1
            r10.f327778e = r14
            r10.f327781h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto L9c
        L9b:
            return r2
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: wi1.C79491a.mo250653a(md0.u40, java.lang.String, md0.d1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
