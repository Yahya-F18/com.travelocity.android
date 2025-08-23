package hh1;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ih1.C34617a;
import ih1.C34619c;
import jh1.InterfaceC36642i;
import jh1.LXCarouselDataModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.ActivityCrossSellQuery;
import sk.ActivityRecommendationCarousalQuery;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;

/* compiled from: LXCarouselRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJB\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016Jx\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00192\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lhh1/a;", "Ljh1/i;", "Luz2/n;", "sharedUIRepo", "Lih1/a;", "lxPdpCarouselResponseMapper", "Lih1/c;", "lxUdpCarouselResponseMapper", "<init>", "(Luz2/n;Lih1/a;Lih1/c;)V", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/d1;", "activityDateRangeInput", "Lmd0/e1;", "activityDestinationInput", "Law3/i;", "Luz2/d;", "Ljh1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/d1;Lmd0/e1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/m4;", "activitySearchFiltersInput", "", "pinnedActivityIds", "Lmd0/d3;", "selectedOffers", "shoppingPath", "Lmd0/m5;", "travelers", "b", "(Lmd0/u40;Lmd0/d1;Lmd0/e1;Lmd0/m4;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lmd0/m5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "Lih1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lih1/c;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hh1.a */
/* loaded from: classes18.dex */
public final class C32102a implements InterfaceC36642i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C34617a lxPdpCarouselResponseMapper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C34619c lxUdpCarouselResponseMapper;

    /* compiled from: LXCarouselRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.lxcarousel.data.LXCarouselRepositoryImpl", m123675f = "LXCarouselRepositoryImpl.kt", m123676l = {38, PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokePDPCarousel")
    /* renamed from: hh1.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f120715d;

        /* renamed from: e */
        public Object f120716e;

        /* renamed from: f */
        public /* synthetic */ Object f120717f;

        /* renamed from: h */
        public int f120719h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f120717f = obj;
            this.f120719h |= Integer.MIN_VALUE;
            return C32102a.this.mo95036a(null, null, null, null, this);
        }
    }

    /* compiled from: LXCarouselRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hh1.a$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<LXCarouselDataModel>> f120720d;

        /* renamed from: e */
        public final /* synthetic */ C32102a f120721e;

        public b(InterfaceC5597e0<AbstractC76863d<LXCarouselDataModel>> interfaceC5597e0, C32102a c32102a) {
            this.f120720d = interfaceC5597e0;
            this.f120721e = c32102a;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<ActivityRecommendationCarousalQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f120720d.emit(this.f120721e.lxPdpCarouselResponseMapper.m103134d(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    /* compiled from: LXCarouselRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.lxcarousel.data.LXCarouselRepositoryImpl", m123675f = "LXCarouselRepositoryImpl.kt", m123676l = {64, 74}, m123677m = "invokeUDPCarousel")
    /* renamed from: hh1.a$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f120722d;

        /* renamed from: e */
        public Object f120723e;

        /* renamed from: f */
        public /* synthetic */ Object f120724f;

        /* renamed from: h */
        public int f120726h;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f120724f = obj;
            this.f120726h |= Integer.MIN_VALUE;
            return C32102a.this.mo95037b(null, null, null, null, null, null, null, null, this);
        }
    }

    /* compiled from: LXCarouselRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hh1.a$d */
    public static final class d<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<LXCarouselDataModel>> f120727d;

        /* renamed from: e */
        public final /* synthetic */ C32102a f120728e;

        public d(InterfaceC5597e0<AbstractC76863d<LXCarouselDataModel>> interfaceC5597e0, C32102a c32102a) {
            this.f120727d = interfaceC5597e0;
            this.f120728e = c32102a;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<ActivityCrossSellQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f120727d.emit(this.f120728e.lxUdpCarouselResponseMapper.m103146d(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    public C32102a(@NotNull InterfaceC76873n sharedUIRepo, @NotNull C34617a lxPdpCarouselResponseMapper, @NotNull C34619c lxUdpCarouselResponseMapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(lxPdpCarouselResponseMapper, "lxPdpCarouselResponseMapper");
        Intrinsics.checkNotNullParameter(lxUdpCarouselResponseMapper, "lxUdpCarouselResponseMapper");
        this.sharedUIRepo = sharedUIRepo;
        this.lxPdpCarouselResponseMapper = lxPdpCarouselResponseMapper;
        this.lxUdpCarouselResponseMapper = lxUdpCarouselResponseMapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // jh1.InterfaceC36642i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo95036a(@org.jetbrains.annotations.NotNull md0.ContextInput r17, @org.jetbrains.annotations.NotNull java.lang.String r18, md0.ActivityDateRangeInput r19, md0.ActivityDestinationInput r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<jh1.LXCarouselDataModel>>> r21) {
        /*
            r16 = this;
            r0 = r16
            r1 = r21
            boolean r2 = r1 instanceof hh1.C32102a.a
            if (r2 == 0) goto L18
            r2 = r1
            hh1.a$a r2 = (hh1.C32102a.a) r2
            int r3 = r2.f120719h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f120719h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            hh1.a$a r2 = new hh1.a$a
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f120717f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f120719h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L4f
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f120715d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f120716e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f120715d
            hh1.a r3 = (hh1.C32102a) r3
            kotlin.ResultKt.m122984b(r1)
            r15 = r1
            r1 = r0
            r0 = r3
            r3 = r15
            goto L8a
        L4f:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            uz2.n r3 = r0.sharedUIRepo
            sk.f r5 = new sk.f
            ma.w0$b r6 = ma.AbstractC46506w0.INSTANCE
            r7 = r19
            ma.w0 r7 = r6.m146519c(r7)
            r8 = r20
            ma.w0 r6 = r6.m146519c(r8)
            r8 = r17
            r9 = r18
            r5.<init>(r8, r9, r7, r6)
            r10.f120715d = r0
            r10.f120716e = r1
            r10.f120719h = r4
            r4 = r5
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 62
            r12 = 0
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto L8a
            goto La1
        L8a:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            hh1.a$b r4 = new hh1.a$b
            r4.<init>(r1, r0)
            r10.f120715d = r1
            r10.f120716e = r14
            r10.f120719h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto La2
        La1:
            return r2
        La2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: hh1.C32102a.mo95036a(md0.u40, java.lang.String, md0.d1, md0.e1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // jh1.InterfaceC36642i
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo95037b(@org.jetbrains.annotations.NotNull md0.ContextInput r28, md0.ActivityDateRangeInput r29, md0.ActivityDestinationInput r30, md0.ActivitySearchFiltersInput r31, java.util.List<java.lang.String> r32, java.util.List<md0.ActivityOfferNaturalKeyInput> r33, java.lang.String r34, md0.ActivityXsellTravelerInfoInput r35, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<jh1.LXCarouselDataModel>>> r36) {
        /*
            r27 = this;
            r0 = r27
            r1 = r36
            boolean r2 = r1 instanceof hh1.C32102a.c
            if (r2 == 0) goto L18
            r2 = r1
            hh1.a$c r2 = (hh1.C32102a.c) r2
            int r3 = r2.f120726h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f120726h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            hh1.a$c r2 = new hh1.a$c
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f120724f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f120726h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L51
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f120722d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f120723e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f120722d
            hh1.a r3 = (hh1.C32102a) r3
            kotlin.ResultKt.m122984b(r1)
            r26 = r1
            r1 = r0
            r0 = r3
            r3 = r26
            goto La8
        L51:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            uz2.n r3 = r0.sharedUIRepo
            sk.a r15 = new sk.a
            ma.w0$b r5 = ma.AbstractC46506w0.INSTANCE
            r6 = r29
            ma.w0 r17 = r5.m146519c(r6)
            r6 = r30
            ma.w0 r18 = r5.m146519c(r6)
            r6 = r31
            ma.w0 r19 = r5.m146519c(r6)
            r6 = r32
            ma.w0 r20 = r5.m146519c(r6)
            r6 = r33
            ma.w0 r21 = r5.m146519c(r6)
            r6 = r35
            ma.w0 r23 = r5.m146519c(r6)
            r24 = 64
            r25 = 0
            r22 = 0
            r16 = r28
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r10.f120722d = r0
            r10.f120723e = r1
            r10.f120726h = r4
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 62
            r12 = 0
            r4 = r15
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto La8
            goto Lbf
        La8:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            hh1.a$d r4 = new hh1.a$d
            r4.<init>(r1, r0)
            r10.f120722d = r1
            r10.f120723e = r14
            r10.f120726h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto Lc0
        Lbf:
            return r2
        Lc0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: hh1.C32102a.mo95037b(md0.u40, md0.d1, md0.e1, md0.m4, java.util.List, java.util.List, java.lang.String, md0.m5, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
