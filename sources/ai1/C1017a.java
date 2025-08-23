package ai1;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import bi1.C6598b;
import bi1.C6599c;
import ci1.InterfaceC8234j;
import ci1.LXOfferComponentResult;
import ci1.Offers;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.AndroidActivityDetailsActivityOffersComponentQuery;
import sk.OfferDetailsLazyQuery;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;

/* compiled from: LXOfferRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJl\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a0\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0010H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJl\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u001a0\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0010H\u0096@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lai1/a;", "Lci1/j;", "Luz2/n;", "sharedUIRepo", "Lbi1/b;", "lxOfferMapper", "Lbi1/c;", "lxOfferUpdateMapper", "<init>", "(Luz2/n;Lbi1/b;Lbi1/c;)V", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/fc0;", "selectedDate", "", "Lmd0/f1;", "detailsViewOptions", "Lmd0/jc3;", "shoppingPathType", "Lmd0/d1;", "dateRangeInput", "Lmd0/d3;", "selectedOffers", "Law3/i;", "Luz2/d;", "Lci1/h;", "b", "(Lmd0/u40;Ljava/lang/String;Lmd0/fc0;Ljava/util/List;Lmd0/jc3;Lmd0/d1;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offerId", "Lmd0/z2;", "filterInput", "Lci1/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lmd0/fc0;Lmd0/z2;Lmd0/jc3;Lmd0/d1;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "Lbi1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbi1/c;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ai1.a */
/* loaded from: classes18.dex */
public final class C1017a implements InterfaceC8234j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C6598b lxOfferMapper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C6599c lxOfferUpdateMapper;

    /* compiled from: LXOfferRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.data.LXOfferRepositoryImpl", m123675f = "LXOfferRepositoryImpl.kt", m123676l = {42, 52}, m123677m = "invokeOffers")
    /* renamed from: ai1.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f5378d;

        /* renamed from: e */
        public Object f5379e;

        /* renamed from: f */
        public /* synthetic */ Object f5380f;

        /* renamed from: h */
        public int f5382h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f5380f = obj;
            this.f5382h |= Integer.MIN_VALUE;
            return C1017a.this.mo3318b(null, null, null, null, null, null, null, this);
        }
    }

    /* compiled from: LXOfferRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai1.a$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<LXOfferComponentResult>> f5383d;

        /* renamed from: e */
        public final /* synthetic */ C1017a f5384e;

        public b(InterfaceC5597e0<AbstractC76863d<LXOfferComponentResult>> interfaceC5597e0, C1017a c1017a) {
            this.f5383d = interfaceC5597e0;
            this.f5384e = c1017a;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<AndroidActivityDetailsActivityOffersComponentQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f5383d.emit(this.f5384e.lxOfferMapper.m28677g(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    /* compiled from: LXOfferRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.data.LXOfferRepositoryImpl", m123675f = "LXOfferRepositoryImpl.kt", m123676l = {71, 82}, m123677m = "invokeUpdateOffer")
    /* renamed from: ai1.a$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f5385d;

        /* renamed from: e */
        public Object f5386e;

        /* renamed from: f */
        public /* synthetic */ Object f5387f;

        /* renamed from: h */
        public int f5389h;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f5387f = obj;
            this.f5389h |= Integer.MIN_VALUE;
            return C1017a.this.mo3317a(null, null, null, null, null, null, null, null, this);
        }
    }

    /* compiled from: LXOfferRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai1.a$d */
    public static final class d<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<Offers>> f5390d;

        /* renamed from: e */
        public final /* synthetic */ C1017a f5391e;

        public d(InterfaceC5597e0<AbstractC76863d<Offers>> interfaceC5597e0, C1017a c1017a) {
            this.f5390d = interfaceC5597e0;
            this.f5391e = c1017a;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<OfferDetailsLazyQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f5390d.emit(this.f5391e.lxOfferUpdateMapper.m28680d(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    public C1017a(@NotNull InterfaceC76873n sharedUIRepo, @NotNull C6598b lxOfferMapper, @NotNull C6599c lxOfferUpdateMapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(lxOfferMapper, "lxOfferMapper");
        Intrinsics.checkNotNullParameter(lxOfferUpdateMapper, "lxOfferUpdateMapper");
        this.sharedUIRepo = sharedUIRepo;
        this.lxOfferMapper = lxOfferMapper;
        this.lxOfferUpdateMapper = lxOfferUpdateMapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // ci1.InterfaceC8234j
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo3317a(@org.jetbrains.annotations.NotNull md0.ContextInput r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.NotNull md0.DateInput r33, md0.ActivityOfferFilterInput r34, md0.jc3 r35, md0.ActivityDateRangeInput r36, java.util.List<md0.ActivityOfferNaturalKeyInput> r37, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<ci1.Offers>>> r38) {
        /*
            r29 = this;
            r0 = r29
            r1 = r38
            boolean r2 = r1 instanceof ai1.C1017a.c
            if (r2 == 0) goto L18
            r2 = r1
            ai1.a$c r2 = (ai1.C1017a.c) r2
            int r3 = r2.f5389h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f5389h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            ai1.a$c r2 = new ai1.a$c
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f5387f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f5389h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L51
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f5385d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f5386e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f5385d
            ai1.a r3 = (ai1.C1017a) r3
            kotlin.ResultKt.m122984b(r1)
            r28 = r1
            r1 = r0
            r0 = r3
            r3 = r28
            goto La4
        L51:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            uz2.n r3 = r0.sharedUIRepo
            ma.w0$b r5 = ma.AbstractC46506w0.INSTANCE
            r6 = r34
            ma.w0 r21 = r5.m146519c(r6)
            r6 = r35
            ma.w0 r24 = r5.m146519c(r6)
            r6 = r36
            ma.w0 r18 = r5.m146519c(r6)
            r6 = r37
            ma.w0 r25 = r5.m146519c(r6)
            sk.k r15 = new sk.k
            r26 = 24
            r27 = 0
            r19 = 0
            r20 = 0
            r16 = r30
            r17 = r31
            r22 = r32
            r23 = r33
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r10.f5385d = r0
            r10.f5386e = r1
            r10.f5389h = r4
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 62
            r12 = 0
            r4 = r15
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto La4
            goto Lbb
        La4:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            ai1.a$d r4 = new ai1.a$d
            r4.<init>(r1, r0)
            r10.f5385d = r1
            r10.f5386e = r14
            r10.f5389h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto Lbc
        Lbb:
            return r2
        Lbc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ai1.C1017a.mo3317a(md0.u40, java.lang.String, java.lang.String, md0.fc0, md0.z2, md0.jc3, md0.d1, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // ci1.InterfaceC8234j
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo3318b(@org.jetbrains.annotations.NotNull md0.ContextInput r25, @org.jetbrains.annotations.NotNull java.lang.String r26, md0.DateInput r27, java.util.List<? extends md0.EnumC47699f1> r28, md0.jc3 r29, md0.ActivityDateRangeInput r30, java.util.List<md0.ActivityOfferNaturalKeyInput> r31, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<ci1.LXOfferComponentResult>>> r32) {
        /*
            r24 = this;
            r0 = r24
            r1 = r32
            boolean r2 = r1 instanceof ai1.C1017a.a
            if (r2 == 0) goto L18
            r2 = r1
            ai1.a$a r2 = (ai1.C1017a.a) r2
            int r3 = r2.f5382h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f5382h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            ai1.a$a r2 = new ai1.a$a
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f5380f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f5382h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L51
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f5378d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f5379e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f5378d
            ai1.a r3 = (ai1.C1017a) r3
            kotlin.ResultKt.m122984b(r1)
            r23 = r1
            r1 = r0
            r0 = r3
            r3 = r23
            goto L9e
        L51:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            uz2.n r3 = r0.sharedUIRepo
            sk.j r15 = new sk.j
            ma.w0$b r5 = ma.AbstractC46506w0.INSTANCE
            r6 = r27
            ma.w0 r18 = r5.m146519c(r6)
            r6 = r28
            ma.w0 r19 = r5.m146519c(r6)
            r6 = r29
            ma.w0 r20 = r5.m146519c(r6)
            r6 = r30
            ma.w0 r21 = r5.m146519c(r6)
            r6 = r31
            ma.w0 r22 = r5.m146519c(r6)
            r16 = r25
            r17 = r26
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r10.f5378d = r0
            r10.f5379e = r1
            r10.f5382h = r4
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 62
            r12 = 0
            r4 = r15
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto L9e
            goto Lb5
        L9e:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            ai1.a$b r4 = new ai1.a$b
            r4.<init>(r1, r0)
            r10.f5378d = r1
            r10.f5379e = r14
            r10.f5382h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto Lb6
        Lb5:
            return r2
        Lb6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ai1.C1017a.mo3318b(md0.u40, java.lang.String, md0.fc0, java.util.List, md0.jc3, md0.d1, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
