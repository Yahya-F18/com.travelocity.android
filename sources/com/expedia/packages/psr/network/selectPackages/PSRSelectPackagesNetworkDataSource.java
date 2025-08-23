package com.expedia.packages.psr.network.selectPackages;

import aw3.InterfaceC5604i;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.utils.NetworkCallUtilKt;
import com.expedia.packages.utils.NetworkResult;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.PackageSearchCardAction;
import kotlin.PackageSearchCardMultiItemShoppingAction;
import kotlin.ResultKt;
import kotlin.ShoppingContext;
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
import p699wb.AndroidPackageSearchSelectPackagesMutation;

/* compiled from: PSRSelectPackagesNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "<init>", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "sessionID", "packageOfferID", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/e$c;", "handleMutation", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldh1/l;", "packageSearchCardAction", "selectPackages", "(Ldh1/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lla/c;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PSRSelectPackagesNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    /* compiled from: PSRSelectPackagesNetworkDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lma/e;", "Lwb/e$c;", "<anonymous>", "()Lma/e;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesNetworkDataSource$handleMutation$2", m123675f = "PSRSelectPackagesNetworkDataSource.kt", m123676l = {43}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesNetworkDataSource$handleMutation$2 */
    public static final class C167362 extends SuspendLambda implements Function1<Continuation<? super C46469e<AndroidPackageSearchSelectPackagesMutation.Data>>, Object> {
        final /* synthetic */ C43323a<AndroidPackageSearchSelectPackagesMutation.Data> $apiCall;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C167362(C43323a<AndroidPackageSearchSelectPackagesMutation.Data> c43323a, Continuation<? super C167362> continuation) {
            super(1, continuation);
            this.$apiCall = c43323a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C167362(this.$apiCall, continuation);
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
            C43323a<AndroidPackageSearchSelectPackagesMutation.Data> c43323a = this.$apiCall;
            this.label = 1;
            Object objM136638g = c43323a.m136638g(this);
            return objM136638g == objM68194g ? objM68194g : objM136638g;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super C46469e<AndroidPackageSearchSelectPackagesMutation.Data>> continuation) {
            return ((C167362) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PSRSelectPackagesNetworkDataSource(@NotNull C43325c apolloClient, @NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        this.apolloClient = apolloClient;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleMutation(String str, String str2, Continuation<? super InterfaceC5604i<NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>>> continuation) {
        return NetworkCallUtilKt.performNetworkCall(true, 2, new C167362(this.apolloClient.m136656v(new AndroidPackageSearchSelectPackagesMutation(this.bexApiContextInputProvider.getContextInput(), str, str2)), null), continuation);
    }

    public final Object selectPackages(@NotNull PackageSearchCardAction packageSearchCardAction, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>>> continuation) {
        ShoppingContext shoppingContext;
        PackageSearchCardMultiItemShoppingAction action = packageSearchCardAction.getAction();
        String multiItemId = (action == null || (shoppingContext = action.getShoppingContext()) == null) ? null : shoppingContext.getMultiItemId();
        PackageSearchCardMultiItemShoppingAction action2 = packageSearchCardAction.getAction();
        String packageOfferId = action2 != null ? action2.getPackageOfferId() : null;
        if (multiItemId == null) {
            multiItemId = "";
        }
        if (packageOfferId == null) {
            packageOfferId = "";
        }
        return handleMutation(multiItemId, packageOfferId, continuation);
    }

    public final Object selectPackages(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>>> continuation) {
        return handleMutation(str, str2, continuation);
    }
}
