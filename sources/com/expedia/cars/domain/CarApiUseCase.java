package com.expedia.cars.domain;

import com.expedia.bookings.utils.NetworkInteractor;
import com.expedia.cars.data.feedback.CarFeedBackRequest;
import com.expedia.cars.network.search.CarsSearchRepository;
import com.expedia.cars.utils.Navigation;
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
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: CarApiUseCase.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u001b\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0094@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/cars/domain/CarApiUseCase;", "Lcom/expedia/bookings/utils/NetworkInteractor;", "Lcom/expedia/cars/domain/CarApiUseCase$Params;", "Lcom/expedia/cars/network/search/CarsSearchRepository;", "carRepository", "Lxv3/k0;", "ioCoroutineDispatcher", "<init>", "(Lcom/expedia/cars/network/search/CarsSearchRepository;Lxv3/k0;)V", Navigation.CAR_SEARCH_PARAMS, "", "doWork", "(Lcom/expedia/cars/domain/CarApiUseCase$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/cars/network/search/CarsSearchRepository;", "Lxv3/k0;", "Params", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarApiUseCase extends NetworkInteractor<Params> {
    public static final int $stable = 8;

    @NotNull
    private final CarsSearchRepository carRepository;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    /* compiled from: CarApiUseCase.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/cars/domain/CarApiUseCase$Params;", "", "url", "", ReqResponseLog.KEY_REQUEST, "Lcom/expedia/cars/data/feedback/CarFeedBackRequest;", "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/feedback/CarFeedBackRequest;)V", "getUrl", "()Ljava/lang/String;", "getRequest", "()Lcom/expedia/cars/data/feedback/CarFeedBackRequest;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Params {
        public static final int $stable = 0;

        @NotNull
        private final CarFeedBackRequest request;

        @NotNull
        private final String url;

        public Params(@NotNull String url, @NotNull CarFeedBackRequest request) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(request, "request");
            this.url = url;
            this.request = request;
        }

        public static /* synthetic */ Params copy$default(Params params, String str, CarFeedBackRequest carFeedBackRequest, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = params.url;
            }
            if ((i14 & 2) != 0) {
                carFeedBackRequest = params.request;
            }
            return params.copy(str, carFeedBackRequest);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final CarFeedBackRequest getRequest() {
            return this.request;
        }

        @NotNull
        public final Params copy(@NotNull String url, @NotNull CarFeedBackRequest request) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(request, "request");
            return new Params(url, request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Params)) {
                return false;
            }
            Params params = (Params) other;
            return Intrinsics.m123810e(this.url, params.url) && Intrinsics.m123810e(this.request, params.request);
        }

        @NotNull
        public final CarFeedBackRequest getRequest() {
            return this.request;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + this.request.hashCode();
        }

        @NotNull
        public String toString() {
            return "Params(url=" + this.url + ", request=" + this.request + ")";
        }
    }

    /* compiled from: CarApiUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.domain.CarApiUseCase$doWork$2", m123675f = "CarApiUseCase.kt", m123676l = {18}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.domain.CarApiUseCase$doWork$2 */
    public static final class C137982 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Params $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C137982(Params params, Continuation<? super C137982> continuation) {
            super(2, continuation);
            this.$params = params;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarApiUseCase.this.new C137982(this.$params, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                CarsSearchRepository carsSearchRepository = CarApiUseCase.this.carRepository;
                String url = this.$params.getUrl();
                CarFeedBackRequest request = this.$params.getRequest();
                this.label = 1;
                if (carsSearchRepository.sendFeedBack(url, request, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C137982) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CarApiUseCase(@NotNull CarsSearchRepository carRepository, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(carRepository, "carRepository");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.carRepository = carRepository;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
    }

    @Override // com.expedia.bookings.utils.NetworkInteractor
    public /* bridge */ /* synthetic */ Object doWork(Params params, Continuation continuation) {
        return doWork2(params, (Continuation<? super Unit>) continuation);
    }

    /* renamed from: doWork, reason: avoid collision after fix types in other method */
    public Object doWork2(@NotNull Params params, @NotNull Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(this.ioCoroutineDispatcher, new C137982(params, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }
}
