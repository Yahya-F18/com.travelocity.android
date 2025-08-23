package jt1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import wt1.InterfaceC80865a;

/* compiled from: OKCCApplicationPrefillRepository.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Ljt1/c;", "Lwt1/a;", "Loz2/a;", "commonVMComponent", "<init>", "(Loz2/a;)V", "Lmd0/v90;", "data", "Law3/i;", "Luz2/d;", "Lwb/d0$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/v90;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loz2/a;", "Ltz2/g;", "b", "Lkotlin/Lazy;", "e", "()Ltz2/g;", "contextInputProvider", "Luz2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "()Luz2/n;", "sharedUIRepo", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jt1.c */
/* loaded from: classes18.dex */
public final class C37988c implements InterfaceC80865a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC59117a commonVMComponent;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy sharedUIRepo;

    /* compiled from: OKCCApplicationPrefillRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.data.repository.prefill.savetime.OKCCApplicationPrefillRepository", m123675f = "OKCCApplicationPrefillRepository.kt", m123676l = {31}, m123677m = "submitPrefillData")
    /* renamed from: jt1.c$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f146229d;

        /* renamed from: f */
        public int f146231f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f146229d = obj;
            this.f146231f |= Integer.MIN_VALUE;
            return C37988c.this.mo113986a(null, this);
        }
    }

    public C37988c(@NotNull InterfaceC59117a commonVMComponent) {
        Intrinsics.checkNotNullParameter(commonVMComponent, "commonVMComponent");
        this.commonVMComponent = commonVMComponent;
        this.contextInputProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: jt1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C37988c.m113984d(this.f146224d);
            }
        });
        this.sharedUIRepo = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: jt1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C37988c.m113985g(this.f146225d);
            }
        });
    }

    /* renamed from: d */
    public static final InterfaceC74575g m113984d(C37988c c37988c) {
        return c37988c.commonVMComponent.contextInputProvider();
    }

    /* renamed from: g */
    public static final InterfaceC76873n m113985g(C37988c c37988c) {
        return c37988c.commonVMComponent.mo184982c();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // wt1.InterfaceC80865a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo113986a(@org.jetbrains.annotations.NotNull md0.CreditCardPrefillSendTextInput r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<p699wb.CreditCardPrefillSendTextMutation.Data>>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof jt1.C37988c.a
            if (r0 == 0) goto L14
            r0 = r9
            jt1.c$a r0 = (jt1.C37988c.a) r0
            int r1 = r0.f146231f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f146231f = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            jt1.c$a r0 = new jt1.c$a
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.f146229d
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.f146231f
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
            tz2.g r9 = r7.m113987e()
            md0.u40 r9 = r9.contextInput()
            r1 = r2
            wb.d0 r2 = new wb.d0
            r2.<init>(r9, r8)
            uz2.n r7 = r7.m113988f()
            r4.f146231f = r1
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
        throw new UnsupportedOperationException("Method not decompiled: jt1.C37988c.mo113986a(md0.v90, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e */
    public final InterfaceC74575g m113987e() {
        return (InterfaceC74575g) this.contextInputProvider.getValue();
    }

    /* renamed from: f */
    public final InterfaceC76873n m113988f() {
        return (InterfaceC76873n) this.sharedUIRepo.getValue();
    }
}
