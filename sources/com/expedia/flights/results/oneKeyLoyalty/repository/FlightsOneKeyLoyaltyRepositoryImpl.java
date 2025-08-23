package com.expedia.flights.results.oneKeyLoyalty.repository;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.results.oneKeyLoyalty.domain.dataModels.OneKeyLoyaltyCardContentRequest;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ContextInput;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsOneKeyLoyaltyRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyRepositoryImpl;", "Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyRepository;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextProvider", "Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyNetworkDataSource;", "networkDataSource", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyNetworkDataSource;Lxv3/k0;)V", "Lcom/expedia/flights/results/oneKeyLoyalty/domain/dataModels/OneKeyLoyaltyCardContentRequest;", "requestParams", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lsw/a$h;", "oneKeyLoyalty", "(Lcom/expedia/flights/results/oneKeyLoyalty/domain/dataModels/OneKeyLoyaltyCardContentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyNetworkDataSource;", "Lxv3/k0;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsOneKeyLoyaltyRepositoryImpl implements FlightsOneKeyLoyaltyRepository {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider contextProvider;

    @NotNull
    private final AbstractC84087k0 dispatcher;

    @NotNull
    private final FlightsOneKeyLoyaltyNetworkDataSource networkDataSource;

    /* compiled from: FlightsOneKeyLoyaltyRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lsw/a$h;", "<anonymous>", "(Lxv3/o0;)Lcom/expedia/bookings/platformfeatures/result/EGResult;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyRepositoryImpl$oneKeyLoyalty$2", m123675f = "FlightsOneKeyLoyaltyRepositoryImpl.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyRepositoryImpl$oneKeyLoyalty$2 */
    public static final class C149402 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super EGResult<? extends AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner>>, Object> {
        final /* synthetic */ AndroidOneKeyLoyaltyBannerQuery $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C149402(AndroidOneKeyLoyaltyBannerQuery androidOneKeyLoyaltyBannerQuery, Continuation<? super C149402> continuation) {
            super(2, continuation);
            this.$query = androidOneKeyLoyaltyBannerQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsOneKeyLoyaltyRepositoryImpl.this.new C149402(this.$query, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super EGResult<? extends AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner>> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<? super EGResult<AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner oneKeyLoyaltyBanner;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    FlightsOneKeyLoyaltyNetworkDataSource flightsOneKeyLoyaltyNetworkDataSource = FlightsOneKeyLoyaltyRepositoryImpl.this.networkDataSource;
                    AndroidOneKeyLoyaltyBannerQuery androidOneKeyLoyaltyBannerQuery = this.$query;
                    this.label = 1;
                    obj = flightsOneKeyLoyaltyNetworkDataSource.oneKeyLoyalty(androidOneKeyLoyaltyBannerQuery, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                AndroidOneKeyLoyaltyBannerQuery.Data data = (AndroidOneKeyLoyaltyBannerQuery.Data) ((C46469e) obj).data;
                return (data == null || (oneKeyLoyaltyBanner = data.getOneKeyLoyaltyBanner()) == null) ? new EGResult.Error(null, new Throwable()) : new EGResult.Success(oneKeyLoyaltyBanner);
            } catch (Exception unused) {
                return new EGResult.Error(null, new Throwable());
            }
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super EGResult<AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner>> continuation) {
            return ((C149402) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsOneKeyLoyaltyRepositoryImpl(@NotNull BexApiContextInputProvider contextProvider, @NotNull FlightsOneKeyLoyaltyNetworkDataSource networkDataSource, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.contextProvider = contextProvider;
        this.networkDataSource = networkDataSource;
        this.dispatcher = dispatcher;
    }

    @Override // com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyRepository
    public Object oneKeyLoyalty(@NotNull OneKeyLoyaltyCardContentRequest oneKeyLoyaltyCardContentRequest, @NotNull Continuation<? super EGResult<AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner>> continuation) {
        ContextInput contextInput = this.contextProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return C84078i.m264606g(this.dispatcher, new C149402(new AndroidOneKeyLoyaltyBannerQuery(contextInput, companion.m146519c(Boxing.m123669a(false)), zl2.f207722r, oneKeyLoyaltyCardContentRequest.getLineOfBusiness(), companion.m146519c(oneKeyLoyaltyCardContentRequest.getPackageType()), null, null, companion.m146519c(oneKeyLoyaltyCardContentRequest.getPageLocationContext()), companion.m146519c(xx1.f206406j), 96, null), null), continuation);
    }

    public /* synthetic */ FlightsOneKeyLoyaltyRepositoryImpl(BexApiContextInputProvider bexApiContextInputProvider, FlightsOneKeyLoyaltyNetworkDataSource flightsOneKeyLoyaltyNetworkDataSource, AbstractC84087k0 abstractC84087k0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(bexApiContextInputProvider, flightsOneKeyLoyaltyNetworkDataSource, (i14 & 4) != 0 ? C84060e1.m264494a() : abstractC84087k0);
    }
}
