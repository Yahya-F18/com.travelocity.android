package com.expedia.cars.detail;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.common.ReqResponseLoggingManager;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.PriceSummary;
import com.expedia.cars.utils.ReqResponseLog;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;

/* compiled from: CarsPrepareCheckoutMutationNetworkSource.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/cars/detail/CarsPrepareCheckoutMutationNetworkSource;", "", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "requestResponseLoggingManager", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/cars/common/ReqResponseLoggingManager;)V", "", "carDetailsOfferToken", "Lcom/expedia/cars/data/details/PriceSummary;", "carDetailsPriceSummary", "Lcom/expedia/cars/data/details/CarActionableItem;", "carReserveAction", "Law3/i;", "Lma/e;", "Ljg/a$b;", "firePrepareCheckout", "(Ljava/lang/String;Lcom/expedia/cars/data/details/PriceSummary;Lcom/expedia/cars/data/details/CarActionableItem;)Law3/i;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsPrepareCheckoutMutationNetworkSource {
    public static final int $stable = 8;

    @NotNull
    private final GraphqlClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final ReqResponseLoggingManager requestResponseLoggingManager;

    /* compiled from: CarsPrepareCheckoutMutationNetworkSource.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lma/e;", "Ljg/a$b;", ReqResponseLog.KEY_RESPONSE, "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.detail.CarsPrepareCheckoutMutationNetworkSource$firePrepareCheckout$1", m123675f = "CarsPrepareCheckoutMutationNetworkSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.detail.CarsPrepareCheckoutMutationNetworkSource$firePrepareCheckout$1 */
    public static final class C137351 extends SuspendLambda implements Function2<C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data>, Continuation<? super Unit>, Object> {
        final /* synthetic */ AndroidPropertyCheckoutPrepareCheckoutMutation $mutation;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C137351(AndroidPropertyCheckoutPrepareCheckoutMutation c36593a, Continuation<? super C137351> continuation) {
            super(2, continuation);
            this.$mutation = c36593a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C137351 c137351 = CarsPrepareCheckoutMutationNetworkSource.this.new C137351(this.$mutation, continuation);
            c137351.L$0 = obj;
            return c137351;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CarsPrepareCheckoutMutationNetworkSource.this.requestResponseLoggingManager.log(this.$mutation, (C46469e) this.L$0);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data> c46469e, Continuation<? super Unit> continuation) {
            return ((C137351) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CarsPrepareCheckoutMutationNetworkSource(@NotNull GraphqlClient client, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull ReqResponseLoggingManager requestResponseLoggingManager) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(requestResponseLoggingManager, "requestResponseLoggingManager");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
        this.requestResponseLoggingManager = requestResponseLoggingManager;
    }

    @NotNull
    public final InterfaceC5604i<C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data>> firePrepareCheckout(String carDetailsOfferToken, @NotNull PriceSummary carDetailsPriceSummary, CarActionableItem carReserveAction) {
        Intrinsics.checkNotNullParameter(carDetailsPriceSummary, "carDetailsPriceSummary");
        AndroidPropertyCheckoutPrepareCheckoutMutation c36593aCreateCarsPrepareCheckoutMutation = CarsPrepareCheckoutMutationNetworkSourceKt.createCarsPrepareCheckoutMutation(this.contextInputProvider, carDetailsOfferToken, carDetailsPriceSummary, carReserveAction);
        return C5608k.m25669T(GraphqlClient.DefaultImpls.mutate$default(this.client, c36593aCreateCarsPrepareCheckoutMutation, null, null, 6, null), new C137351(c36593aCreateCarsPrepareCheckoutMutation, null));
    }
}
