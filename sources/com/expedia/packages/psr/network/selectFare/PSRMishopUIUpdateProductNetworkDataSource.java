package com.expedia.packages.psr.network.selectFare;

import aw3.InterfaceC5604i;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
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
import md0.ActivityUpdateInput;
import md0.ContextInput;
import md0.FlightNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidMishopSharedUIUpdateProductMutation;

/* compiled from: PSRMishopUIUpdateProductNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JH\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "<init>", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "multiItemSessionId", "priceToken", "", "Lmd0/py0;", "flights", "Lmd0/k5;", "activity", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/d$b;", "updateProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/k5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lla/c;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PSRMishopUIUpdateProductNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    /* compiled from: PSRMishopUIUpdateProductNetworkDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lma/e;", "Lwb/d$b;", "<anonymous>", "()Lma/e;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductNetworkDataSource$updateProduct$2", m123675f = "PSRMishopUIUpdateProductNetworkDataSource.kt", m123676l = {32}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductNetworkDataSource$updateProduct$2 */
    public static final class C167352 extends SuspendLambda implements Function1<Continuation<? super C46469e<AndroidMishopSharedUIUpdateProductMutation.Data>>, Object> {
        final /* synthetic */ C43323a<AndroidMishopSharedUIUpdateProductMutation.Data> $apiCall;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C167352(C43323a<AndroidMishopSharedUIUpdateProductMutation.Data> c43323a, Continuation<? super C167352> continuation) {
            super(1, continuation);
            this.$apiCall = c43323a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C167352(this.$apiCall, continuation);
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
            C43323a<AndroidMishopSharedUIUpdateProductMutation.Data> c43323a = this.$apiCall;
            this.label = 1;
            Object objM136638g = c43323a.m136638g(this);
            return objM136638g == objM68194g ? objM68194g : objM136638g;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super C46469e<AndroidMishopSharedUIUpdateProductMutation.Data>> continuation) {
            return ((C167352) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PSRMishopUIUpdateProductNetworkDataSource(@NotNull C43325c apolloClient, @NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        this.apolloClient = apolloClient;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
    }

    public final Object updateProduct(@NotNull String str, String str2, List<FlightNaturalKeyInput> list, ActivityUpdateInput activityUpdateInput, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidMishopSharedUIUpdateProductMutation.Data>>> continuation) {
        ContextInput contextInput = this.bexApiContextInputProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return NetworkCallUtilKt.performNetworkCall(true, 2, new C167352(this.apolloClient.m136656v(new AndroidMishopSharedUIUpdateProductMutation(contextInput, str, companion.m146519c(str2), companion.m146519c(list), companion.m146519c(activityUpdateInput))), null), continuation);
    }
}
