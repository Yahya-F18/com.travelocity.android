package com.expedia.packages.network.analytics;

import aw3.InterfaceC5604i;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.utils.NetworkCallUtilKt;
import com.expedia.packages.utils.NetworkResult;
import com.google.android.gms.common.ConnectionResult;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p699wb.PackagesMergeMultiItemAnalyticsMutation;

/* compiled from: MergeMultiItemAnalyticsRepoImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/network/analytics/MergeMultiItemAnalyticsRepoImpl;", "Lcom/expedia/packages/network/analytics/MergeMultiItemAnalyticsRepo;", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "messageType", "", "traceIDs", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/w0$b;", "track", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lla/c;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class MergeMultiItemAnalyticsRepoImpl implements MergeMultiItemAnalyticsRepo {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    /* compiled from: MergeMultiItemAnalyticsRepoImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lma/e;", "Lwb/w0$b;", "<anonymous>", "()Lma/e;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.network.analytics.MergeMultiItemAnalyticsRepoImpl$track$2", m123675f = "MergeMultiItemAnalyticsRepoImpl.kt", m123676l = {ConnectionResult.API_DISABLED}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.network.analytics.MergeMultiItemAnalyticsRepoImpl$track$2 */
    public static final class C165502 extends SuspendLambda implements Function1<Continuation<? super C46469e<PackagesMergeMultiItemAnalyticsMutation.Data>>, Object> {
        final /* synthetic */ C43323a<PackagesMergeMultiItemAnalyticsMutation.Data> $apiCall;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C165502(C43323a<PackagesMergeMultiItemAnalyticsMutation.Data> c43323a, Continuation<? super C165502> continuation) {
            super(1, continuation);
            this.$apiCall = c43323a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C165502(this.$apiCall, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            C43323a<PackagesMergeMultiItemAnalyticsMutation.Data> c43323a = this.$apiCall;
            this.label = 1;
            Object objM136637f = c43323a.m136637f(this);
            return objM136637f == objM68194g ? objM68194g : objM136637f;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super C46469e<PackagesMergeMultiItemAnalyticsMutation.Data>> continuation) {
            return ((C165502) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public MergeMultiItemAnalyticsRepoImpl(@NotNull C43325c apolloClient, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.contextInputProvider = contextInputProvider;
    }

    @Override // com.expedia.packages.network.analytics.MergeMultiItemAnalyticsRepo
    public Object track(@NotNull String str, @NotNull List<String> list, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<PackagesMergeMultiItemAnalyticsMutation.Data>>> continuation) {
        return NetworkCallUtilKt.performNetworkCall(true, 2, new C165502(this.apolloClient.m136656v(new PackagesMergeMultiItemAnalyticsMutation(this.contextInputProvider.getContextInput(), str, list)), null), continuation);
    }
}
