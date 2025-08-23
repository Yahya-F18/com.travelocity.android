package it1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import tz2.InterfaceC74575g;
import uz2.InterfaceC76873n;
import vt1.InterfaceC78321a;

/* compiled from: OKCCConfirmIdentityRepository.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\u0006\u0010\u0007\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lit1/c;", "Lvt1/a;", "Loz2/a;", "commonVMComponent", "<init>", "(Loz2/a;)V", "Lmd0/v80;", "data", "Law3/i;", "Luz2/d;", "Lwb/z$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/v80;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/s80;", "Lwb/y$c;", "b", "(Lmd0/s80;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loz2/a;", "Ltz2/g;", "Lkotlin/Lazy;", PhoneLaunchActivity.TAG, "()Ltz2/g;", "contextInputProvider", "Luz2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "()Luz2/n;", "sharedUIRepo", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: it1.c */
/* loaded from: classes18.dex */
public final class C35546c implements InterfaceC78321a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC59117a commonVMComponent;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy sharedUIRepo;

    /* compiled from: OKCCConfirmIdentityRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.data.repository.prefill.confirmidentity.OKCCConfirmIdentityRepository", m123675f = "OKCCConfirmIdentityRepository.kt", m123676l = {44}, m123677m = "requestNewCode")
    /* renamed from: it1.c$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f135796d;

        /* renamed from: f */
        public int f135798f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f135796d = obj;
            this.f135798f |= Integer.MIN_VALUE;
            return C35546c.this.mo106112b(null, this);
        }
    }

    /* compiled from: OKCCConfirmIdentityRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.data.repository.prefill.confirmidentity.OKCCConfirmIdentityRepository", m123675f = "OKCCConfirmIdentityRepository.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "sendCode")
    /* renamed from: it1.c$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f135799d;

        /* renamed from: f */
        public int f135801f;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f135799d = obj;
            this.f135801f |= Integer.MIN_VALUE;
            return C35546c.this.mo106111a(null, this);
        }
    }

    public C35546c(@NotNull InterfaceC59117a commonVMComponent) {
        Intrinsics.checkNotNullParameter(commonVMComponent, "commonVMComponent");
        this.commonVMComponent = commonVMComponent;
        this.contextInputProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: it1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C35546c.m106109e(this.f135791d);
            }
        });
        this.sharedUIRepo = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: it1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C35546c.m106110h(this.f135792d);
            }
        });
    }

    /* renamed from: e */
    public static final InterfaceC74575g m106109e(C35546c c35546c) {
        return c35546c.commonVMComponent.contextInputProvider();
    }

    /* renamed from: h */
    public static final InterfaceC76873n m106110h(C35546c c35546c) {
        return c35546c.commonVMComponent.mo184982c();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // vt1.InterfaceC78321a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo106111a(@org.jetbrains.annotations.NotNull md0.CreditCardConfirmIdentitySendCodeInput r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<p699wb.CreditCardConfirmIdentitySendCodeMutation.Data>>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof it1.C35546c.b
            if (r0 == 0) goto L14
            r0 = r9
            it1.c$b r0 = (it1.C35546c.b) r0
            int r1 = r0.f135801f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f135801f = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            it1.c$b r0 = new it1.c$b
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.f135799d
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.f135801f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.m122984b(r9)
            goto L55
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.m122984b(r9)
            tz2.g r9 = r7.m106113f()
            md0.u40 r9 = r9.contextInput()
            r1 = r2
            wb.z r2 = new wb.z
            r2.<init>(r9, r8)
            uz2.n r7 = r7.m106114g()
            r4.f135801f = r1
            r3 = 0
            r5 = 2
            r6 = 0
            r1 = r7
            java.lang.Object r9 = uz2.InterfaceC76873n.a.m240801c(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L55
            return r0
        L55:
            aw3.i r9 = (aw3.InterfaceC5604i) r9
            xv3.k0 r7 = xv3.C84060e1.m264495b()
            aw3.i r7 = aw3.C5608k.m25663N(r9, r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: it1.C35546c.mo106111a(md0.v80, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // vt1.InterfaceC78321a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo106112b(@org.jetbrains.annotations.NotNull md0.CreditCardConfirmIdentityRequestCodeInput r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<p699wb.CreditCardConfirmIdentityRequestCodeMutation.Data>>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof it1.C35546c.a
            if (r0 == 0) goto L14
            r0 = r9
            it1.c$a r0 = (it1.C35546c.a) r0
            int r1 = r0.f135798f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f135798f = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            it1.c$a r0 = new it1.c$a
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.f135796d
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.f135798f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.m122984b(r9)
            goto L55
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.m122984b(r9)
            tz2.g r9 = r7.m106113f()
            md0.u40 r9 = r9.contextInput()
            r1 = r2
            wb.y r2 = new wb.y
            r2.<init>(r9, r8)
            uz2.n r7 = r7.m106114g()
            r4.f135798f = r1
            r3 = 0
            r5 = 2
            r6 = 0
            r1 = r7
            java.lang.Object r9 = uz2.InterfaceC76873n.a.m240801c(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L55
            return r0
        L55:
            aw3.i r9 = (aw3.InterfaceC5604i) r9
            xv3.k0 r7 = xv3.C84060e1.m264495b()
            aw3.i r7 = aw3.C5608k.m25663N(r9, r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: it1.C35546c.mo106112b(md0.s80, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final InterfaceC74575g m106113f() {
        return (InterfaceC74575g) this.contextInputProvider.getValue();
    }

    /* renamed from: g */
    public final InterfaceC76873n m106114g() {
        return (InterfaceC76873n) this.sharedUIRepo.getValue();
    }
}
