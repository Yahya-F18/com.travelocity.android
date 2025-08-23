package com.expedia.bookings.loyalty.onboarding.presignin;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.LoyaltyAnonymousOnboardingScreenFragment;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: PreSignInRepository.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR&\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepositoryImpl;", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lxv3/k0;", "iODispatcher", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lxv3/k0;)V", "", "fetchPreSignInData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lxv3/k0;", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/kz;", "responseStateFlow", "Law3/e0;", "getResponseStateFlow", "()Law3/e0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PreSignInRepositoryImpl implements PreSignInRepository {
    public static final int $stable = 8;

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final AbstractC84087k0 iODispatcher;

    @NotNull
    private final InterfaceC5597e0<EGResult<LoyaltyAnonymousOnboardingScreenFragment>> responseStateFlow;

    /* compiled from: PreSignInRepository.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl$fetchPreSignInData$2", m123675f = "PreSignInRepository.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME, 39, 42, 46}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl$fetchPreSignInData$2 */
    public static final class C119462 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Boolean>, Object> {
        int label;

        public C119462(Continuation<? super C119462> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreSignInRepositoryImpl.this.new C119462(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
        
            if (r0.emit(r1, r14) == r7) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00c8, code lost:
        
            if (r1.emit(r2, r14) != r7) goto L44;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r7 = du3.C23268a.m68194g()
                int r0 = r14.label
                r8 = 0
                r9 = 4
                r10 = 3
                r11 = 2
                r12 = 0
                r13 = 1
                if (r0 == 0) goto L35
                if (r0 == r13) goto L30
                if (r0 == r11) goto L2b
                if (r0 == r10) goto L23
                if (r0 != r9) goto L1b
                kotlin.ResultKt.m122984b(r15)
                goto Lcb
            L1b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L23:
                kotlin.ResultKt.m122984b(r15)     // Catch: java.lang.Throwable -> L28
                goto Lcb
            L28:
                r0 = move-exception
                goto Lb7
            L2b:
                kotlin.ResultKt.m122984b(r15)     // Catch: java.lang.Throwable -> L28
                goto L9a
            L30:
                kotlin.ResultKt.m122984b(r15)     // Catch: java.lang.Throwable -> L28
                r0 = r15
                goto L5c
            L35:
                kotlin.ResultKt.m122984b(r15)
                wb.m0 r1 = new wb.m0     // Catch: java.lang.Throwable -> L28
                com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl r0 = com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl.this     // Catch: java.lang.Throwable -> L28
                com.expedia.bookings.services.graphql.BexApiContextInputProvider r0 = com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl.access$getContextInputProvider$p(r0)     // Catch: java.lang.Throwable -> L28
                md0.u40 r0 = r0.getContextInput()     // Catch: java.lang.Throwable -> L28
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L28
                com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl r0 = com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl.this     // Catch: java.lang.Throwable -> L28
                com.expedia.bookings.services.graphql.GraphQLCoroutinesClient r0 = com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl.access$getClient$p(r0)     // Catch: java.lang.Throwable -> L28
                r14.label = r13     // Catch: java.lang.Throwable -> L28
                r2 = 0
                r3 = 0
                r5 = 6
                r6 = 0
                r4 = r14
                java.lang.Object r0 = com.expedia.bookings.services.graphql.GraphQLCoroutinesClient.DefaultImpls.query$default(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L28
                if (r0 != r7) goto L5c
                goto Lca
            L5c:
                ma.e r0 = (ma.C46469e) r0     // Catch: java.lang.Throwable -> L28
                D extends ma.u0$a r0 = r0.data     // Catch: java.lang.Throwable -> L28
                wb.m0$b r0 = (p699wb.LoyaltyInitialOnboardingScreensQuery.Data) r0     // Catch: java.lang.Throwable -> L28
                if (r0 == 0) goto L83
                java.util.List r0 = r0.m248806a()     // Catch: java.lang.Throwable -> L28
                if (r0 == 0) goto L83
                java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: java.lang.Throwable -> L28
                wb.m0$c r0 = (p699wb.LoyaltyInitialOnboardingScreensQuery.LoyaltyInitialOnboardingScreen) r0     // Catch: java.lang.Throwable -> L28
                if (r0 == 0) goto L83
                wb.m0$e r0 = r0.getScreen()     // Catch: java.lang.Throwable -> L28
                if (r0 == 0) goto L83
                wb.m0$d r0 = r0.getOnLoyaltyAnonymousOnboardingScreen()     // Catch: java.lang.Throwable -> L28
                if (r0 == 0) goto L83
                re.kz r0 = r0.getLoyaltyAnonymousOnboardingScreenFragment()     // Catch: java.lang.Throwable -> L28
                goto L84
            L83:
                r0 = r12
            L84:
                if (r0 == 0) goto L9c
                com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl r1 = com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl.this     // Catch: java.lang.Throwable -> L28
                aw3.e0 r1 = r1.getResponseStateFlow()     // Catch: java.lang.Throwable -> L28
                com.expedia.bookings.platformfeatures.result.EGResult$Success r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Throwable -> L28
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L28
                r14.label = r11     // Catch: java.lang.Throwable -> L28
                java.lang.Object r0 = r1.emit(r2, r14)     // Catch: java.lang.Throwable -> L28
                if (r0 != r7) goto L9a
                goto Lca
            L9a:
                r8 = r13
                goto Lcb
            L9c:
                com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl r0 = com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl.this     // Catch: java.lang.Throwable -> L28
                aw3.e0 r0 = r0.getResponseStateFlow()     // Catch: java.lang.Throwable -> L28
                com.expedia.bookings.platformfeatures.result.EGResult$Error r1 = new com.expedia.bookings.platformfeatures.result.EGResult$Error     // Catch: java.lang.Throwable -> L28
                java.lang.Throwable r2 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L28
                java.lang.String r3 = "Pre sign-in response is empty"
                r2.<init>(r3)     // Catch: java.lang.Throwable -> L28
                r1.<init>(r12, r2)     // Catch: java.lang.Throwable -> L28
                r14.label = r10     // Catch: java.lang.Throwable -> L28
                java.lang.Object r0 = r0.emit(r1, r14)     // Catch: java.lang.Throwable -> L28
                if (r0 != r7) goto Lcb
                goto Lca
            Lb7:
                com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl r1 = com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl.this
                aw3.e0 r1 = r1.getResponseStateFlow()
                com.expedia.bookings.platformfeatures.result.EGResult$Error r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                r2.<init>(r12, r0)
                r14.label = r9
                java.lang.Object r0 = r1.emit(r2, r14)
                if (r0 != r7) goto Lcb
            Lca:
                return r7
            Lcb:
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r8)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepositoryImpl.C119462.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Boolean> continuation) {
            return ((C119462) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PreSignInRepositoryImpl(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull AbstractC84087k0 iODispatcher) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(iODispatcher, "iODispatcher");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
        this.iODispatcher = iODispatcher;
        this.responseStateFlow = C5629u0.m25784a(new EGResult.Loading(null));
    }

    @Override // com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepository
    public Object fetchPreSignInData(@NotNull Continuation<? super Boolean> continuation) {
        return C84078i.m264606g(this.iODispatcher, new C119462(null), continuation);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepository
    @NotNull
    public InterfaceC5597e0<EGResult<LoyaltyAnonymousOnboardingScreenFragment>> getResponseStateFlow() {
        return this.responseStateFlow;
    }
}
