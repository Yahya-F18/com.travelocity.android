package com.expedia.bookings.launch.profilecompleteness;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import bj2.ProfileCompletenessData;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import du3.C23268a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: ProfileCompletenessRepository.kt */
@kotlin.Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R&\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessRepositoryImpl;", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessRepository;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lxv3/k0;", "iODispatcher", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDataTransformer;", "profileCompletenessDataTransformer", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lxv3/k0;Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDataTransformer;)V", "", "fetchProfileCompletenessBottomSheetData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lxv3/k0;", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDataTransformer;", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lbj2/a0;", "bottomSheetFlow", "Law3/e0;", "getBottomSheetFlow", "()Law3/e0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileCompletenessRepositoryImpl implements ProfileCompletenessRepository {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<EGResult<ProfileCompletenessData>> bottomSheetFlow;

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final AbstractC84087k0 iODispatcher;

    @NotNull
    private final ProfileCompletenessDataTransformer profileCompletenessDataTransformer;

    /* compiled from: ProfileCompletenessRepository.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl$fetchProfileCompletenessBottomSheetData$2", m123675f = "ProfileCompletenessRepository.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS, 48, 50, 53}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl$fetchProfileCompletenessBottomSheetData$2 */
    public static final class C117882 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C117882(Continuation<? super C117882> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileCompletenessRepositoryImpl.this.new C117882(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x00a6, code lost:
        
            if (r0.emit(r1, r18) == r7) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00ba, code lost:
        
            if (r1.emit(r2, r18) != r7) goto L31;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                r18 = this;
                r4 = r18
                java.lang.Object r7 = du3.C23268a.m68194g()
                int r0 = r4.label
                r8 = 4
                r9 = 3
                r10 = 2
                r1 = 1
                r11 = 0
                if (r0 == 0) goto L32
                if (r0 == r1) goto L2c
                if (r0 == r10) goto L24
                if (r0 == r9) goto L24
                if (r0 != r8) goto L1c
                kotlin.ResultKt.m122984b(r19)
                goto Lbd
            L1c:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L24:
                kotlin.ResultKt.m122984b(r19)     // Catch: java.lang.Throwable -> L29
                goto Lbd
            L29:
                r0 = move-exception
                goto La9
            L2c:
                kotlin.ResultKt.m122984b(r19)     // Catch: java.lang.Throwable -> L29
                r0 = r19
                goto L6c
            L32:
                kotlin.ResultKt.m122984b(r19)
                cy.c r0 = new cy.c     // Catch: java.lang.Throwable -> L29
                com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl r2 = com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl.this     // Catch: java.lang.Throwable -> L29
                com.expedia.bookings.services.graphql.BexApiContextInputProvider r2 = com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl.access$getContextInputProvider$p(r2)     // Catch: java.lang.Throwable -> L29
                md0.u40 r2 = r2.getContextInput()     // Catch: java.lang.Throwable -> L29
                md0.iu4 r12 = new md0.iu4     // Catch: java.lang.Throwable -> L29
                r16 = 7
                r17 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r12.<init>(r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L29
                md0.nt4 r3 = new md0.nt4     // Catch: java.lang.Throwable -> L29
                md0.ot4 r5 = md0.ot4.f197256g     // Catch: java.lang.Throwable -> L29
                r3.<init>(r11, r5, r1, r11)     // Catch: java.lang.Throwable -> L29
                r0.<init>(r2, r12, r3)     // Catch: java.lang.Throwable -> L29
                com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl r2 = com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl.this     // Catch: java.lang.Throwable -> L29
                com.expedia.bookings.services.graphql.GraphQLCoroutinesClient r2 = com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl.access$getClient$p(r2)     // Catch: java.lang.Throwable -> L29
                r4.label = r1     // Catch: java.lang.Throwable -> L29
                r1 = r0
                r0 = r2
                r2 = 0
                r3 = 0
                r5 = 6
                r6 = 0
                java.lang.Object r0 = com.expedia.bookings.services.graphql.GraphQLCoroutinesClient.DefaultImpls.query$default(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L29
                if (r0 != r7) goto L6c
                goto Lbc
            L6c:
                ma.e r0 = (ma.C46469e) r0     // Catch: java.lang.Throwable -> L29
                com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl r1 = com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl.this     // Catch: java.lang.Throwable -> L29
                com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformer r1 = com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl.access$getProfileCompletenessDataTransformer$p(r1)     // Catch: java.lang.Throwable -> L29
                bj2.a0 r0 = r1.transform(r0)     // Catch: java.lang.Throwable -> L29
                if (r0 == 0) goto L8e
                com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl r1 = com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl.this     // Catch: java.lang.Throwable -> L29
                aw3.e0 r1 = r1.getBottomSheetFlow()     // Catch: java.lang.Throwable -> L29
                com.expedia.bookings.platformfeatures.result.EGResult$Success r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Throwable -> L29
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L29
                r4.label = r10     // Catch: java.lang.Throwable -> L29
                java.lang.Object r0 = r1.emit(r2, r4)     // Catch: java.lang.Throwable -> L29
                if (r0 != r7) goto Lbd
                goto Lbc
            L8e:
                com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl r0 = com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl.this     // Catch: java.lang.Throwable -> L29
                aw3.e0 r0 = r0.getBottomSheetFlow()     // Catch: java.lang.Throwable -> L29
                com.expedia.bookings.platformfeatures.result.EGResult$Error r1 = new com.expedia.bookings.platformfeatures.result.EGResult$Error     // Catch: java.lang.Throwable -> L29
                java.lang.Throwable r2 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L29
                java.lang.String r3 = "Empty list"
                r2.<init>(r3)     // Catch: java.lang.Throwable -> L29
                r1.<init>(r11, r2)     // Catch: java.lang.Throwable -> L29
                r4.label = r9     // Catch: java.lang.Throwable -> L29
                java.lang.Object r0 = r0.emit(r1, r4)     // Catch: java.lang.Throwable -> L29
                if (r0 != r7) goto Lbd
                goto Lbc
            La9:
                com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl r1 = com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl.this
                aw3.e0 r1 = r1.getBottomSheetFlow()
                com.expedia.bookings.platformfeatures.result.EGResult$Error r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                r2.<init>(r11, r0)
                r4.label = r8
                java.lang.Object r0 = r1.emit(r2, r4)
                if (r0 != r7) goto Lbd
            Lbc:
                return r7
            Lbd:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepositoryImpl.C117882.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117882) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ProfileCompletenessRepositoryImpl(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull AbstractC84087k0 iODispatcher, @NotNull ProfileCompletenessDataTransformer profileCompletenessDataTransformer) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(iODispatcher, "iODispatcher");
        Intrinsics.checkNotNullParameter(profileCompletenessDataTransformer, "profileCompletenessDataTransformer");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
        this.iODispatcher = iODispatcher;
        this.profileCompletenessDataTransformer = profileCompletenessDataTransformer;
        this.bottomSheetFlow = C5629u0.m25784a(new EGResult.Loading(null));
    }

    @Override // com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepository
    public Object fetchProfileCompletenessBottomSheetData(@NotNull Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(this.iODispatcher, new C117882(null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }

    @Override // com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessRepository
    @NotNull
    public InterfaceC5597e0<EGResult<ProfileCompletenessData>> getBottomSheetFlow() {
        return this.bottomSheetFlow;
    }
}
