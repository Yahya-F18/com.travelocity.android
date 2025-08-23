package com.expedia.packages.psr.network.details;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.network.extensions.PackagesUdpExtensions;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.utils.NetworkCallUtilKt;
import com.expedia.packages.utils.NetworkResult;
import du3.C23268a;
import eg.PackageDetailsQuery;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import sa.C68114o;
import sa.EnumC68109j;

/* compiled from: PSRDetailsPageNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/psr/network/details/PSRDetailsPageNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "<init>", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "", "priceToken", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Leg/d$b;", "packageDetails", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lla/c;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PSRDetailsPageNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    /* compiled from: PSRDetailsPageNetworkDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lma/e;", "Leg/d$b;", "<anonymous>", "()Lma/e;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.network.details.PSRDetailsPageNetworkDataSource$packageDetails$2", m123675f = "PSRDetailsPageNetworkDataSource.kt", m123676l = {44}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.network.details.PSRDetailsPageNetworkDataSource$packageDetails$2 */
    public static final class C167312 extends SuspendLambda implements Function1<Continuation<? super C46469e<PackageDetailsQuery.Data>>, Object> {
        final /* synthetic */ C43323a<PackageDetailsQuery.Data> $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C167312(C43323a<PackageDetailsQuery.Data> c43323a, Continuation<? super C167312> continuation) {
            super(1, continuation);
            this.$request = c43323a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C167312(this.$request, continuation);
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
            C43323a<PackageDetailsQuery.Data> c43323a = this.$request;
            this.label = 1;
            Object objM136638g = c43323a.m136638g(this);
            return objM136638g == objM68194g ? objM68194g : objM136638g;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super C46469e<PackageDetailsQuery.Data>> continuation) {
            return ((C167312) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PSRDetailsPageNetworkDataSource(@NotNull C43325c apolloClient, @NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        this.apolloClient = apolloClient;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
    }

    public final Object packageDetails(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String str, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<PackageDetailsQuery.Data>>> continuation) {
        PackageDetailsQuery androidPackagesRateDetailPackagesDetailQuery = PackagesUdpExtensions.INSTANCE.toAndroidPackagesRateDetailPackagesDetailQuery(shoppingPathPrimers, this.bexApiContextInputProvider.getContextInput(), str, false);
        if (androidPackagesRateDetailPackagesDetailQuery == null) {
            return C5608k.m25659J(new C16732xd7e19b82(null));
        }
        return NetworkCallUtilKt.performNetworkCall(true, 2, new C167312((C43323a) C68114o.m213793f(this.apolloClient.m136657x(androidPackagesRateDetailPackagesDetailQuery).m136640i(C41062e.m123518e(new HttpHeader("x-page-id", "x-page-id"))), EnumC68109j.f272421g), null), continuation);
    }
}
