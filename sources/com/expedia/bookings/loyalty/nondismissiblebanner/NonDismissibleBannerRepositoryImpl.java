package com.expedia.bookings.loyalty.nondismissiblebanner;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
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
import re.LoyaltyHeritageBlockingScreenFragment;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: NonDismissibleBannerRepository.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR&\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerRepositoryImpl;", "Lcom/expedia/bookings/loyalty/nondismissiblebanner/NonDismissibleBannerRepository;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lxv3/k0;", "iODispatcher", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lxv3/k0;)V", "", "fetchNonDismissibleBannerData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lxv3/k0;", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lre/h00;", "nonDismissibleBannerFlow", "Law3/e0;", "getNonDismissibleBannerFlow", "()Law3/e0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NonDismissibleBannerRepositoryImpl implements NonDismissibleBannerRepository {
    public static final int $stable = 8;

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final AbstractC84087k0 iODispatcher;

    @NotNull
    private final InterfaceC5597e0<EGResult<LoyaltyHeritageBlockingScreenFragment>> nonDismissibleBannerFlow;

    /* compiled from: NonDismissibleBannerRepository.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerRepositoryImpl$fetchNonDismissibleBannerData$2", m123675f = "NonDismissibleBannerRepository.kt", m123676l = {PendingPointsDialogFragment.HOTEL_DAYS, 40, 43, 46}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerRepositoryImpl$fetchNonDismissibleBannerData$2 */
    public static final class C119292 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C119292(Continuation<? super C119292> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NonDismissibleBannerRepositoryImpl.this.new C119292(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x00d4, code lost:
        
            if (r14.emit(r0, r11) == r1) goto L51;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:45:0x00bd, B:39:0x009e, B:23:0x005f, B:25:0x0067, B:27:0x006d, B:32:0x007a, B:34:0x0084, B:36:0x008a, B:42:0x00a2, B:20:0x0057), top: B:56:0x0057 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00a2 A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:45:0x00bd, B:39:0x009e, B:23:0x005f, B:25:0x0067, B:27:0x006d, B:32:0x007a, B:34:0x0084, B:36:0x008a, B:42:0x00a2, B:20:0x0057), top: B:56:0x0057 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 218
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerRepositoryImpl.C119292.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C119292) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public NonDismissibleBannerRepositoryImpl(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull AbstractC84087k0 iODispatcher) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(iODispatcher, "iODispatcher");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
        this.iODispatcher = iODispatcher;
        this.nonDismissibleBannerFlow = C5629u0.m25784a(new EGResult.Loading(null));
    }

    @Override // com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerRepository
    public Object fetchNonDismissibleBannerData(@NotNull Continuation<? super Unit> continuation) {
        return C84078i.m264606g(this.iODispatcher, new C119292(null), continuation);
    }

    @Override // com.expedia.bookings.loyalty.nondismissiblebanner.NonDismissibleBannerRepository
    @NotNull
    public InterfaceC5597e0<EGResult<LoyaltyHeritageBlockingScreenFragment>> getNonDismissibleBannerFlow() {
        return this.nonDismissibleBannerFlow;
    }
}
