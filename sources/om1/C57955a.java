package om1;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import be.ApplyCouponMutation;
import be.RemoveCouponMutation;
import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pm1.InterfaceC60565a;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import vm1.CouponSessionInput;
import xv3.AbstractC84087k0;

/* compiled from: CouponModuleRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lom1/a;", "Lpm1/a;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "Lxv3/k0;", "dispatcher", "<init>", "(Luz2/n;Ltz2/g;Lxv3/k0;)V", "Lvm1/a;", "couponSessionInput", "Law3/i;", "Luz2/d;", "Lbe/a$e;", "b", "(Lvm1/a;)Law3/i;", "Lbe/c$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/n;", "Ltz2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxv3/k0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: om1.a */
/* loaded from: classes18.dex */
public final class C57955a implements InterfaceC60565a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* compiled from: CouponModuleRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lbe/a$e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.coupon.data.CouponModuleRepositoryImpl$applyCoupon$1", m123675f = "CouponModuleRepositoryImpl.kt", m123676l = {31, 32, RequestError.NO_DEV_KEY}, m123677m = "invokeSuspend")
    /* renamed from: om1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends ApplyCouponMutation.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230465d;

        /* renamed from: e */
        public /* synthetic */ Object f230466e;

        /* renamed from: g */
        public final /* synthetic */ CouponSessionInput f230468g;

        /* compiled from: CouponModuleRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: om1.a$a$a, reason: collision with other inner class name */
        public static final class C90033a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<ApplyCouponMutation.Data>> f230469d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90033a(InterfaceC5606j<? super AbstractC76863d<ApplyCouponMutation.Data>> interfaceC5606j) {
                this.f230469d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ApplyCouponMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f230469d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CouponSessionInput couponSessionInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f230468g = couponSessionInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C57955a.this.new a(this.f230468g, continuation);
            aVar.f230466e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<ApplyCouponMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00a2, code lost:
        
            if (r11.collect(r3, r10) != r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f230465d
                r2 = 3
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L27
                if (r1 == r4) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r11)
                goto La5
            L17:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1f:
                java.lang.Object r1 = r10.f230466e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r11)
                goto L85
            L27:
                java.lang.Object r1 = r10.f230466e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r11)
                goto L47
            L2f:
                kotlin.ResultKt.m122984b(r11)
                java.lang.Object r11 = r10.f230466e
                aw3.j r11 = (aw3.InterfaceC5606j) r11
                uz2.d$b r1 = new uz2.d$b
                r1.<init>(r5, r5, r4, r5)
                r10.f230466e = r11
                r10.f230465d = r3
                java.lang.Object r1 = r11.emit(r1, r10)
                if (r1 != r0) goto L46
                goto La4
            L46:
                r1 = r11
            L47:
                om1.a r11 = om1.C57955a.this
                uz2.n r11 = om1.C57955a.m181246e(r11)
                be.a r3 = new be.a
                om1.a r6 = om1.C57955a.this
                tz2.g r6 = om1.C57955a.m181244c(r6)
                md0.u40 r6 = r6.contextInput()
                vm1.a r7 = r10.f230468g
                java.util.List r7 = r7.m245229a()
                vm1.a r8 = r10.f230468g
                md0.l00 r8 = r8.getSessionInfoInput()
                java.lang.String r8 = r8.getSessionId()
                vm1.a r9 = r10.f230468g
                md0.l00 r9 = r9.getSessionInfoInput()
                java.lang.String r9 = r9.getSessionToken()
                r3.<init>(r6, r7, r8, r9)
                java.util.List r6 = kotlin.collections.C41063f.m123527n()
                r10.f230466e = r1
                r10.f230465d = r4
                java.lang.Object r11 = r11.mo240797c(r3, r6, r5, r10)
                if (r11 != r0) goto L85
                goto La4
            L85:
                aw3.i r11 = (aw3.InterfaceC5604i) r11
                om1.a r3 = om1.C57955a.this
                xv3.k0 r3 = om1.C57955a.m181245d(r3)
                aw3.i r11 = aw3.C5608k.m25663N(r11, r3)
                aw3.i r11 = aw3.C5608k.m25686f(r11)
                om1.a$a$a r3 = new om1.a$a$a
                r3.<init>(r1)
                r10.f230466e = r5
                r10.f230465d = r2
                java.lang.Object r10 = r11.collect(r3, r10)
                if (r10 != r0) goto La5
            La4:
                return r0
            La5:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: om1.C57955a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends ApplyCouponMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<ApplyCouponMutation.Data>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: CouponModuleRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lbe/c$b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.coupon.data.CouponModuleRepositoryImpl$removeCoupon$1", m123675f = "CouponModuleRepositoryImpl.kt", m123676l = {51, 52, Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: om1.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends RemoveCouponMutation.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230470d;

        /* renamed from: e */
        public /* synthetic */ Object f230471e;

        /* renamed from: g */
        public final /* synthetic */ CouponSessionInput f230473g;

        /* compiled from: CouponModuleRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: om1.a$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<RemoveCouponMutation.Data>> f230474d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5606j<? super AbstractC76863d<RemoveCouponMutation.Data>> interfaceC5606j) {
                this.f230474d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<RemoveCouponMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f230474d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CouponSessionInput couponSessionInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f230473g = couponSessionInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C57955a.this.new b(this.f230473g, continuation);
            bVar.f230471e = obj;
            return bVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<RemoveCouponMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
        
            if (r15.collect(r3, r14) != r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r14.f230470d
                r2 = 3
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L27
                if (r1 == r4) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r15)
                goto La8
            L17:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1f:
                java.lang.Object r1 = r14.f230471e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r15)
                goto L88
            L27:
                java.lang.Object r1 = r14.f230471e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r15)
                goto L47
            L2f:
                kotlin.ResultKt.m122984b(r15)
                java.lang.Object r15 = r14.f230471e
                aw3.j r15 = (aw3.InterfaceC5606j) r15
                uz2.d$b r1 = new uz2.d$b
                r1.<init>(r5, r5, r4, r5)
                r14.f230471e = r15
                r14.f230470d = r3
                java.lang.Object r1 = r15.emit(r1, r14)
                if (r1 != r0) goto L46
                goto La7
            L46:
                r1 = r15
            L47:
                om1.a r15 = om1.C57955a.this
                uz2.n r15 = om1.C57955a.m181246e(r15)
                be.c r6 = new be.c
                om1.a r3 = om1.C57955a.this
                tz2.g r3 = om1.C57955a.m181244c(r3)
                md0.u40 r8 = r3.contextInput()
                vm1.a r3 = r14.f230473g
                java.util.List r9 = r3.m245229a()
                vm1.a r3 = r14.f230473g
                md0.l00 r3 = r3.getSessionInfoInput()
                java.lang.String r10 = r3.getSessionId()
                vm1.a r3 = r14.f230473g
                md0.l00 r3 = r3.getSessionInfoInput()
                java.lang.String r11 = r3.getSessionToken()
                r12 = 1
                r13 = 0
                r7 = 0
                r6.<init>(r7, r8, r9, r10, r11, r12, r13)
                java.util.List r3 = kotlin.collections.C41063f.m123527n()
                r14.f230471e = r1
                r14.f230470d = r4
                java.lang.Object r15 = r15.mo240797c(r6, r3, r5, r14)
                if (r15 != r0) goto L88
                goto La7
            L88:
                aw3.i r15 = (aw3.InterfaceC5604i) r15
                om1.a r3 = om1.C57955a.this
                xv3.k0 r3 = om1.C57955a.m181245d(r3)
                aw3.i r15 = aw3.C5608k.m25663N(r15, r3)
                aw3.i r15 = aw3.C5608k.m25686f(r15)
                om1.a$b$a r3 = new om1.a$b$a
                r3.<init>(r1)
                r14.f230471e = r5
                r14.f230470d = r2
                java.lang.Object r14 = r15.collect(r3, r14)
                if (r14 != r0) goto La8
            La7:
                return r0
            La8:
                kotlin.Unit r14 = kotlin.Unit.f159932a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: om1.C57955a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends RemoveCouponMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<RemoveCouponMutation.Data>>) interfaceC5606j, continuation);
        }
    }

    public C57955a(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.dispatcher = dispatcher;
    }

    @Override // pm1.InterfaceC60565a
    @NotNull
    /* renamed from: a */
    public InterfaceC5604i<AbstractC76863d<RemoveCouponMutation.Data>> mo181247a(@NotNull CouponSessionInput couponSessionInput) {
        Intrinsics.checkNotNullParameter(couponSessionInput, "couponSessionInput");
        return C5608k.m25659J(new b(couponSessionInput, null));
    }

    @Override // pm1.InterfaceC60565a
    @NotNull
    /* renamed from: b */
    public InterfaceC5604i<AbstractC76863d<ApplyCouponMutation.Data>> mo181248b(@NotNull CouponSessionInput couponSessionInput) {
        Intrinsics.checkNotNullParameter(couponSessionInput, "couponSessionInput");
        return C5608k.m25659J(new a(couponSessionInput, null));
    }
}
