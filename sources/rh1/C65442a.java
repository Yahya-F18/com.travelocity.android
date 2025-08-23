package rh1;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sh1.C68728a;
import sk.ActivityFaqQuery;
import th1.InterfaceC72570c;
import th1.LXFaqDataModel;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;

/* compiled from: LXFaqRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lrh1/a;", "Lth1/c;", "Luz2/n;", "sharedUIRepo", "Lsh1/a;", "faqMapper", "<init>", "(Luz2/n;Lsh1/a;)V", "", "activityId", "Lmd0/u40;", "contextInput", "Law3/i;", "Luz2/d;", "Lth1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lmd0/u40;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "b", "Lsh1/a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rh1.a */
/* loaded from: classes18.dex */
public final class C65442a implements InterfaceC72570c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C68728a faqMapper;

    /* compiled from: LXFaqRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.faq.data.LXFaqRepositoryImpl", m123675f = "LXFaqRepositoryImpl.kt", m123676l = {ConnectionResult.API_DISABLED, Constants.MAX_NUMBER_OF_DAYS_SELECTED}, m123677m = "invokeLXFaq")
    /* renamed from: rh1.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f262284d;

        /* renamed from: e */
        public Object f262285e;

        /* renamed from: f */
        public /* synthetic */ Object f262286f;

        /* renamed from: h */
        public int f262288h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f262286f = obj;
            this.f262288h |= Integer.MIN_VALUE;
            return C65442a.this.mo204726a(null, null, this);
        }
    }

    /* compiled from: LXFaqRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rh1.a$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<LXFaqDataModel>> f262289d;

        /* renamed from: e */
        public final /* synthetic */ C65442a f262290e;

        public b(InterfaceC5597e0<AbstractC76863d<LXFaqDataModel>> interfaceC5597e0, C65442a c65442a) {
            this.f262289d = interfaceC5597e0;
            this.f262290e = c65442a;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<ActivityFaqQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f262289d.emit(this.f262290e.faqMapper.m214818c(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    public C65442a(@NotNull InterfaceC76873n sharedUIRepo, @NotNull C68728a faqMapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(faqMapper, "faqMapper");
        this.sharedUIRepo = sharedUIRepo;
        this.faqMapper = faqMapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // th1.InterfaceC72570c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo204726a(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull md0.ContextInput r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<th1.LXFaqDataModel>>> r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r19
            boolean r2 = r1 instanceof rh1.C65442a.a
            if (r2 == 0) goto L18
            r2 = r1
            rh1.a$a r2 = (rh1.C65442a.a) r2
            int r3 = r2.f262288h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f262288h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            rh1.a$a r2 = new rh1.a$a
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f262286f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f262288h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L4f
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f262284d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f262285e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f262284d
            rh1.a r3 = (rh1.C65442a) r3
            kotlin.ResultKt.m122984b(r1)
            r15 = r1
            r1 = r0
            r0 = r3
            r3 = r15
            goto L7c
        L4f:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            uz2.n r3 = r0.sharedUIRepo
            sk.b r5 = new sk.b
            r6 = r17
            r7 = r18
            r5.<init>(r6, r7)
            r10.f262284d = r0
            r10.f262285e = r1
            r10.f262288h = r4
            r4 = r5
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 62
            r12 = 0
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto L7c
            goto L93
        L7c:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            rh1.a$b r4 = new rh1.a$b
            r4.<init>(r1, r0)
            r10.f262284d = r1
            r10.f262285e = r14
            r10.f262288h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto L94
        L93:
            return r2
        L94:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rh1.C65442a.mo204726a(java.lang.String, md0.u40, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
