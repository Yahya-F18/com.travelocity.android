package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: UniversalOnboardingRepository.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/Result;", "", "<anonymous>", "(Lxv3/o0;)Lkotlin/Result;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2", m123675f = "UniversalOnboardingRepository.kt", m123676l = {RequestError.NO_DEV_KEY, 44, PendingPointsDialogFragment.CRUISE_DAYS, 52}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Result<? extends Unit>>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ UniversalOnboardingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2(UniversalOnboardingRepositoryImpl universalOnboardingRepositoryImpl, Continuation<? super UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2> continuation) {
        super(2, continuation);
        this.this$0 = universalOnboardingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(interfaceC84103o0, (Continuation<? super Result<Unit>>) continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e6, code lost:
    
        if (r15.emit(r0, r11) == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d A[Catch: all -> 0x00c2, PHI: r0 r11 r15
  0x008d: PHI (r0v8 re.p60) = (r0v3 re.p60), (r0v11 re.p60) binds: [B:17:0x003e, B:27:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x008d: PHI (r11v5 com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2) = 
  (r11v2 com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2)
  (r11v6 com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2)
 binds: [B:17:0x003e, B:27:0x008a] A[DONT_GENERATE, DONT_INLINE]
  0x008d: PHI (r15v12 ma.e) = (r15v2 ma.e), (r15v14 ma.e) binds: [B:17:0x003e, B:27:0x008a] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x00c2, blocks: (B:33:0x009d, B:35:0x00a3, B:38:0x00c5, B:29:0x008d, B:26:0x0070, B:23:0x0068), top: B:49:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3 A[Catch: all -> 0x00c2, TryCatch #1 {all -> 0x00c2, blocks: (B:33:0x009d, B:35:0x00a3, B:38:0x00c5, B:29:0x008d, B:26:0x0070, B:23:0x0068), top: B:49:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5 A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, blocks: (B:33:0x009d, B:35:0x00a3, B:38:0x00c5, B:29:0x008d, B:26:0x0070, B:23:0x0068), top: B:49:0x0068 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<Unit>> continuation) {
        return ((UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
