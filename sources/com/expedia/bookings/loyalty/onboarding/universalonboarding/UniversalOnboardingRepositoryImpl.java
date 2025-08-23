package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p699wb.OneKeyUniversalOnboardingQuery;
import re.OneKeyUniversalOnboardingContextualScreenFragment;
import re.OneKeyUniversalOnboardingWelcomeScreen;
import xv3.AbstractC84087k0;

/* compiled from: UniversalOnboardingRepository.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001aH\u0096@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R&\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\"0!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R&\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\"0!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R\"\u0010*\u001a\u00020)8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepositoryImpl;", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lxv3/k0;", "iODispatcher", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lxv3/k0;)V", "Lre/o70;", "universalOnboardingWelcomeScreen", "", "emitWelcomeScreenData", "(Lre/o70;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lre/p60;", "universalContextualOnboardingScreen", "emitContextualScreenData", "(Lre/p60;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/e;", "Lwb/p0$b;", "universalOnboardingData", "getUniversalOnboardingWelcomeScreen", "(Lma/e;)Lre/o70;", "getUniversalContextualOnboardingScreen", "(Lma/e;)Lre/p60;", "Lkotlin/Result;", "fetchUniversalOnboardingData-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUniversalOnboardingData", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lxv3/k0;", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "welcomeScreenFlow", "Law3/e0;", "getWelcomeScreenFlow", "()Law3/e0;", "contextualScreenFlow", "getContextualScreenFlow", "", "hasContextualData", "Z", "getHasContextualData", "()Z", "setHasContextualData", "(Z)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UniversalOnboardingRepositoryImpl implements UniversalOnboardingRepository {
    public static final int $stable = 8;

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingContextualScreenFragment>> contextualScreenFlow;
    private boolean hasContextualData;

    @NotNull
    private final AbstractC84087k0 iODispatcher;

    @NotNull
    private final InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingWelcomeScreen>> welcomeScreenFlow;

    public UniversalOnboardingRepositoryImpl(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull AbstractC84087k0 iODispatcher) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(iODispatcher, "iODispatcher");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
        this.iODispatcher = iODispatcher;
        this.welcomeScreenFlow = C5629u0.m25784a(new EGResult.Loading(null));
        this.contextualScreenFlow = C5629u0.m25784a(new EGResult.Loading(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emitContextualScreenData(OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment, Continuation<? super Unit> continuation) {
        if (oneKeyUniversalOnboardingContextualScreenFragment != null) {
            Object objEmit = getContextualScreenFlow().emit(new EGResult.Success(oneKeyUniversalOnboardingContextualScreenFragment), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
        Object objEmit2 = getContextualScreenFlow().emit(new EGResult.Error(null, new Throwable(UniversalOnboardingRepositoryKt.ERROR_MESSAGE)), continuation);
        return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emitWelcomeScreenData(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Continuation<? super Unit> continuation) {
        if (oneKeyUniversalOnboardingWelcomeScreen != null) {
            Object objEmit = getWelcomeScreenFlow().emit(new EGResult.Success(oneKeyUniversalOnboardingWelcomeScreen), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
        Object objEmit2 = getWelcomeScreenFlow().emit(new EGResult.Error(null, new Throwable(UniversalOnboardingRepositoryKt.ERROR_MESSAGE)), continuation);
        return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneKeyUniversalOnboardingContextualScreenFragment getUniversalContextualOnboardingScreen(C46469e<OneKeyUniversalOnboardingQuery.Data> universalOnboardingData) {
        List<OneKeyUniversalOnboardingQuery.OneKeyUniversalOnboarding> listM248927a;
        OneKeyUniversalOnboardingQuery.Data bVar = (OneKeyUniversalOnboardingQuery.Data) universalOnboardingData.data;
        if (bVar == null || (listM248927a = bVar.m248927a()) == null || listM248927a.isEmpty() || listM248927a.size() <= 1) {
            return null;
        }
        OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragmentM248929a = ((OneKeyUniversalOnboardingQuery.OneKeyUniversalOnboarding) CollectionsKt.m123304G0(listM248927a)).getScreen().getOneKeyUniversalOnboardingContextualScreenFragment();
        setHasContextualData(true);
        return oneKeyUniversalOnboardingContextualScreenFragmentM248929a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneKeyUniversalOnboardingWelcomeScreen getUniversalOnboardingWelcomeScreen(C46469e<OneKeyUniversalOnboardingQuery.Data> universalOnboardingData) {
        List<OneKeyUniversalOnboardingQuery.OneKeyUniversalOnboarding> listM248927a;
        OneKeyUniversalOnboardingQuery.Data bVar = (OneKeyUniversalOnboardingQuery.Data) universalOnboardingData.data;
        if (bVar == null || (listM248927a = bVar.m248927a()) == null || listM248927a.isEmpty()) {
            return null;
        }
        return ((OneKeyUniversalOnboardingQuery.OneKeyUniversalOnboarding) CollectionsKt.m123361v0(listM248927a)).getScreen().getOneKeyUniversalOnboardingWelcomeScreen();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository
    /* renamed from: fetchUniversalOnboardingData-IoAF18A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279886fetchUniversalOnboardingDataIoAF18A(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$1
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$1 r0 = (com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$1 r0 = new com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.m122984b(r6)
            xv3.k0 r6 = r5.iODispatcher
            com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2 r2 = new com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$2
            r4 = 0
            r2.<init>(r5, r4)
            r0.label = r3
            java.lang.Object r6 = xv3.C84078i.m264606g(r6, r2, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r5 = r6.getValue()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl.mo279886fetchUniversalOnboardingDataIoAF18A(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository
    @NotNull
    public InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingContextualScreenFragment>> getContextualScreenFlow() {
        return this.contextualScreenFlow;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository
    public boolean getHasContextualData() {
        return this.hasContextualData;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository
    @NotNull
    public InterfaceC5597e0<EGResult<OneKeyUniversalOnboardingWelcomeScreen>> getWelcomeScreenFlow() {
        return this.welcomeScreenFlow;
    }

    public void setHasContextualData(boolean z14) {
        this.hasContextualData = z14;
    }
}
