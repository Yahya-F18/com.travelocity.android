package pi1;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ActivitySelectedValueInput;
import md0.ContextInput;
import md0.PaginationInput;
import md0.jc3;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43179n0;
import p401l7.C43171j0;
import p401l7.C43173k0;
import p401l7.C43175l0;
import qi1.C62438b;
import qi1.C62439c;
import ri1.InterfaceC65477c;
import ri1.LXReviewsHeaderData;
import ri1.ReviewItem;
import sk.ActivityReviewSummaryQuery;
import sk.ActivityReviewsCommentQuery;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;

/* compiled from: LXReviewsRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJN\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019JD\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a0\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lpi1/d;", "Lri1/c;", "Luz2/n;", "sharedUIRepo", "Lqi1/c;", "lxReviewsListMapper", "Lqi1/b;", "lxReviewsHeaderMapper", "<init>", "(Luz2/n;Lqi1/c;Lqi1/b;)V", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/fm2;", "pagination", "", "Lmd0/u4;", "selections", "Lmd0/jc3;", "shoppingPath", "Law3/i;", "Ll7/l0;", "Lri1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/fm2;Ljava/util/List;Lmd0/jc3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/d;", "Lri1/a;", "b", "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;Lmd0/jc3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Luz2/n;", "Lqi1/c;", "Lqi1/b;", "Lpi1/b;", "d", "Lpi1/b;", "currentPagingSource", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi1.d */
/* loaded from: classes18.dex */
public final class C60267d implements InterfaceC65477c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C62439c lxReviewsListMapper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C62438b lxReviewsHeaderMapper;

    /* renamed from: d, reason: from kotlin metadata */
    public C60265b currentPagingSource;

    /* compiled from: LXReviewsRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.reviews.data.LXReviewsRepositoryImpl", m123675f = "LXReviewsRepositoryImpl.kt", m123676l = {72, 79}, m123677m = "invokeReviewsHeader")
    /* renamed from: pi1.d$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f239565d;

        /* renamed from: e */
        public Object f239566e;

        /* renamed from: f */
        public /* synthetic */ Object f239567f;

        /* renamed from: h */
        public int f239569h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f239567f = obj;
            this.f239569h |= Integer.MIN_VALUE;
            return C60267d.this.mo188172b(null, null, null, null, this);
        }
    }

    /* compiled from: LXReviewsRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi1.d$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<LXReviewsHeaderData>> f239570d;

        /* renamed from: e */
        public final /* synthetic */ C60267d f239571e;

        public b(InterfaceC5597e0<AbstractC76863d<LXReviewsHeaderData>> interfaceC5597e0, C60267d c60267d) {
            this.f239570d = interfaceC5597e0;
            this.f239571e = c60267d;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<ActivityReviewSummaryQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f239570d.emit(this.f239571e.lxReviewsHeaderMapper.m194507d(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    public C60267d(@NotNull InterfaceC76873n sharedUIRepo, @NotNull C62439c lxReviewsListMapper, @NotNull C62438b lxReviewsHeaderMapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(lxReviewsListMapper, "lxReviewsListMapper");
        Intrinsics.checkNotNullParameter(lxReviewsHeaderMapper, "lxReviewsHeaderMapper");
        this.sharedUIRepo = sharedUIRepo;
        this.lxReviewsListMapper = lxReviewsListMapper;
        this.lxReviewsHeaderMapper = lxReviewsHeaderMapper;
    }

    /* renamed from: f */
    public static final AbstractC43179n0 m188170f(C60267d c60267d, ActivityReviewsCommentQuery activityReviewsCommentQuery) {
        C60265b c60265b = new C60265b(c60267d.sharedUIRepo, activityReviewsCommentQuery, c60267d.lxReviewsListMapper);
        c60267d.currentPagingSource = c60265b;
        return c60265b;
    }

    @Override // ri1.InterfaceC65477c
    /* renamed from: a */
    public void mo188171a() {
        C60265b c60265b = this.currentPagingSource;
        if (c60265b != null) {
            c60265b.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // ri1.InterfaceC65477c
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo188172b(@org.jetbrains.annotations.NotNull md0.ContextInput r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.NotNull java.util.List<md0.ActivitySelectedValueInput> r19, @org.jetbrains.annotations.NotNull md0.jc3 r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<ri1.LXReviewsHeaderData>>> r21) {
        /*
            r16 = this;
            r0 = r16
            r1 = r21
            boolean r2 = r1 instanceof pi1.C60267d.a
            if (r2 == 0) goto L18
            r2 = r1
            pi1.d$a r2 = (pi1.C60267d.a) r2
            int r3 = r2.f239569h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f239569h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            pi1.d$a r2 = new pi1.d$a
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f239567f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f239569h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L4f
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f239565d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f239566e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f239565d
            pi1.d r3 = (pi1.C60267d) r3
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
            sk.g r5 = new sk.g
            ma.w0$b r6 = ma.AbstractC46506w0.INSTANCE
            r7 = r19
            ma.w0 r7 = r6.m146519c(r7)
            r8 = r20
            ma.w0 r6 = r6.m146519c(r8)
            r8 = r17
            r9 = r18
            r5.<init>(r8, r9, r7, r6)
            r10.f239565d = r0
            r10.f239566e = r1
            r10.f239569h = r4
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
            pi1.d$b r4 = new pi1.d$b
            r4.<init>(r1, r0)
            r10.f239565d = r1
            r10.f239566e = r14
            r10.f239569h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto La2
        La1:
            return r2
        La2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pi1.C60267d.mo188172b(md0.u40, java.lang.String, java.util.List, md0.jc3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ri1.InterfaceC65477c
    /* renamed from: c */
    public Object mo188173c(@NotNull ContextInput contextInput, @NotNull String str, PaginationInput paginationInput, List<ActivitySelectedValueInput> list, @NotNull jc3 jc3Var, @NotNull Continuation<? super InterfaceC5604i<C43175l0<ReviewItem>>> continuation) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        final ActivityReviewsCommentQuery activityReviewsCommentQuery = new ActivityReviewsCommentQuery(contextInput, str, companion.m146519c(paginationInput), companion.m146519c(list), companion.m146519c(jc3Var));
        return new C43171j0(new C43173k0(10, 0, false, 0, 0, 0, 62, null), null, new Function0() { // from class: pi1.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C60267d.m188170f(this.f239559d, activityReviewsCommentQuery);
            }
        }, 2, null).m136234a();
    }
}
