package com.expedia.packages.psr.network.removeProduct;

import aw3.InterfaceC5604i;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.packages.utils.NetworkCallUtilKt;
import com.expedia.packages.utils.NetworkResult;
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
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ActivityNaturalKeyInput;
import md0.CarNaturalKeyInput;
import md0.ContextInput;
import md0.GroundTransfersNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import p699wb.PackagesRemoveProductMutation;

/* compiled from: PackagesRemoveProductNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JT\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "<init>", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "multiItemSessionId", "", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/t2;", "activities", "Lmd0/kf1;", "groundTransfers", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/x0$b;", "removeProduct", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lla/c;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesRemoveProductNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    /* compiled from: PackagesRemoveProductNetworkDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lma/e;", "Lwb/x0$b;", "<anonymous>", "()Lma/e;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductNetworkDataSource$removeProduct$2", m123675f = "PackagesRemoveProductNetworkDataSource.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductNetworkDataSource$removeProduct$2 */
    public static final class C167342 extends SuspendLambda implements Function1<Continuation<? super C46469e<PackagesRemoveProductMutation.Data>>, Object> {
        final /* synthetic */ C43323a<PackagesRemoveProductMutation.Data> $apiCall;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C167342(C43323a<PackagesRemoveProductMutation.Data> c43323a, Continuation<? super C167342> continuation) {
            super(1, continuation);
            this.$apiCall = c43323a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C167342(this.$apiCall, continuation);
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
            C43323a<PackagesRemoveProductMutation.Data> c43323a = this.$apiCall;
            this.label = 1;
            Object objM136638g = c43323a.m136638g(this);
            return objM136638g == objM68194g ? objM68194g : objM136638g;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super C46469e<PackagesRemoveProductMutation.Data>> continuation) {
            return ((C167342) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PackagesRemoveProductNetworkDataSource(@NotNull C43325c apolloClient, @NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        this.apolloClient = apolloClient;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
    }

    public final Object removeProduct(@NotNull String str, List<CarNaturalKeyInput> list, List<ActivityNaturalKeyInput> list2, List<GroundTransfersNaturalKeyInput> list3, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<PackagesRemoveProductMutation.Data>>> continuation) {
        ContextInput contextInput = this.bexApiContextInputProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return NetworkCallUtilKt.performNetworkCall(true, 1, new C167342(this.apolloClient.m136656v(new PackagesRemoveProductMutation(contextInput, str, companion.m146519c(list), companion.m146519c(list2), companion.m146519c(list3))), null), continuation);
    }
}
