package xt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.CreditCardApplicationBonusEligibilityCheckMutation;
import tz2.InterfaceC74575g;
import uz2.InterfaceC76873n;
import yt1.InterfaceC86102a;

/* compiled from: IntroOfferEligibilityCheckService.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lxt1/a;", "Lyt1/a;", "Lwb/p$c;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "<init>", "(Luz2/n;Ltz2/g;)V", "Lmd0/z90;", "input", "Law3/i;", "Luz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/z90;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "b", "Ltz2/g;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xt1.a */
/* loaded from: classes18.dex */
public final class C83970a implements InterfaceC86102a<CreditCardApplicationBonusEligibilityCheckMutation.Data> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* compiled from: IntroOfferEligibilityCheckService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.domain.services.form.IntroOfferEligibilityCheckService", m123675f = "IntroOfferEligibilityCheckService.kt", m123676l = {25}, m123677m = "performRemoteValidation")
    /* renamed from: xt1.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f346428d;

        /* renamed from: f */
        public int f346430f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f346428d = obj;
            this.f346430f |= Integer.MIN_VALUE;
            return C83970a.this.mo264296a(null, this);
        }
    }

    public C83970a(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // yt1.InterfaceC86102a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo264296a(@org.jetbrains.annotations.NotNull md0.CreditCardRemoteValidationInput r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<? extends p699wb.CreditCardApplicationBonusEligibilityCheckMutation.Data>>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof xt1.C83970a.a
            if (r0 == 0) goto L14
            r0 = r9
            xt1.a$a r0 = (xt1.C83970a.a) r0
            int r1 = r0.f346430f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f346430f = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            xt1.a$a r0 = new xt1.a$a
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.f346428d
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.f346430f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.m122984b(r9)
            goto L50
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.m122984b(r9)
            r9 = r2
            wb.p r2 = new wb.p
            tz2.g r1 = r7.contextInputProvider
            md0.u40 r1 = r1.contextInput()
            r2.<init>(r1, r8)
            uz2.n r1 = r7.sharedUIRepo
            r4.f346430f = r9
            r3 = 0
            r5 = 2
            r6 = 0
            java.lang.Object r9 = uz2.InterfaceC76873n.a.m240801c(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L50
            return r0
        L50:
            aw3.i r9 = (aw3.InterfaceC5604i) r9
            xv3.k0 r7 = xv3.C84060e1.m264495b()
            aw3.i r7 = aw3.C5608k.m25663N(r9, r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: xt1.C83970a.mo264296a(md0.z90, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
