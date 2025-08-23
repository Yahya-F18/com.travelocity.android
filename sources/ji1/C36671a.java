package ji1;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ki1.C40509a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import li1.InterfaceC44039i;
import li1.LXOverviewDataModel;
import org.jetbrains.annotations.NotNull;
import sk.ActivityOverviewQuery;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;

/* compiled from: LXOverviewRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JJ\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00130\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lji1/a;", "Lli1/i;", "Luz2/n;", "sharedUIRepo", "Lki1/a;", "responseMapper", "<init>", "(Luz2/n;Lki1/a;)V", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/d1;", "activityDateRangeInput", "Lmd0/jc3;", "shoppingPathType", "Lvz2/e;", "batching", "Law3/i;", "Luz2/d;", "Lli1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/d1;Lmd0/jc3;Lvz2/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "b", "Lki1/a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ji1.a */
/* loaded from: classes18.dex */
public final class C36671a implements InterfaceC44039i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C40509a responseMapper;

    /* compiled from: LXOverviewRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.overview.data.LXOverviewRepositoryImpl", m123675f = "LXOverviewRepositoryImpl.kt", m123676l = {38, 46}, m123677m = "invokeLXOverview")
    /* renamed from: ji1.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f140832d;

        /* renamed from: e */
        public Object f140833e;

        /* renamed from: f */
        public /* synthetic */ Object f140834f;

        /* renamed from: h */
        public int f140836h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f140834f = obj;
            this.f140836h |= Integer.MIN_VALUE;
            return C36671a.this.mo109586a(null, null, null, null, null, this);
        }
    }

    /* compiled from: LXOverviewRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ji1.a$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<LXOverviewDataModel>> f140837d;

        /* renamed from: e */
        public final /* synthetic */ C36671a f140838e;

        public b(InterfaceC5597e0<AbstractC76863d<LXOverviewDataModel>> interfaceC5597e0, C36671a c36671a) {
            this.f140837d = interfaceC5597e0;
            this.f140838e = c36671a;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<ActivityOverviewQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f140837d.emit(this.f140838e.responseMapper.m121667k(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    public C36671a(@NotNull InterfaceC76873n sharedUIRepo, @NotNull C40509a responseMapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(responseMapper, "responseMapper");
        this.sharedUIRepo = sharedUIRepo;
        this.responseMapper = responseMapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // li1.InterfaceC44039i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo109586a(@org.jetbrains.annotations.NotNull md0.ContextInput r26, @org.jetbrains.annotations.NotNull java.lang.String r27, md0.ActivityDateRangeInput r28, md0.jc3 r29, @org.jetbrains.annotations.NotNull vz2.AbstractC78634e r30, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<li1.LXOverviewDataModel>>> r31) {
        /*
            r25 = this;
            r0 = r25
            r1 = r31
            boolean r2 = r1 instanceof ji1.C36671a.a
            if (r2 == 0) goto L18
            r2 = r1
            ji1.a$a r2 = (ji1.C36671a.a) r2
            int r3 = r2.f140836h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f140836h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            ji1.a$a r2 = new ji1.a$a
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f140834f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f140836h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L51
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f140832d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f140833e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f140832d
            ji1.a r3 = (ji1.C36671a) r3
            kotlin.ResultKt.m122984b(r1)
            r24 = r1
            r1 = r0
            r0 = r3
            r3 = r24
            goto L9e
        L51:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            uz2.n r3 = r0.sharedUIRepo
            sk.e r15 = new sk.e
            ma.w0$b r5 = ma.AbstractC46506w0.INSTANCE
            r6 = r28
            ma.w0 r18 = r5.m146519c(r6)
            r6 = r29
            ma.w0 r20 = r5.m146519c(r6)
            r22 = 40
            r23 = 0
            r19 = 0
            r21 = 0
            r16 = r26
            r17 = r27
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
            vz2.e$c r5 = new vz2.e$c
            java.lang.String r6 = "activityOverview"
            r5.<init>(r6)
            vz2.e r5 = ji1.C36672b.m109588a(r5)
            r10.f140832d = r0
            r10.f140833e = r1
            r10.f140836h = r4
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 60
            r12 = 0
            r4 = r15
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto L9e
            goto Lb5
        L9e:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            ji1.a$b r4 = new ji1.a$b
            r4.<init>(r1, r0)
            r10.f140832d = r1
            r10.f140833e = r14
            r10.f140836h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto Lb6
        Lb5:
            return r2
        Lb6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ji1.C36671a.mo109586a(md0.u40, java.lang.String, md0.d1, md0.jc3, vz2.e, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
