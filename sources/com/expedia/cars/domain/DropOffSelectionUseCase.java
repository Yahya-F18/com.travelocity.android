package com.expedia.cars.domain;

import aw3.InterfaceC5604i;
import com.expedia.cars.data.ServerResponse;
import com.expedia.cars.data.dropoff.DropOffSelection;
import com.expedia.cars.network.dropoffselection.CarDropOffSearchRepository;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.PrimaryCarCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: DropOffSelectionUsecase.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u001b\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f0\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/domain/DropOffSelectionUseCase;", "Lcom/expedia/cars/domain/SuspendingWorkInteractor;", "Lcom/expedia/cars/domain/DropOffSelectionUseCase$DropOffSearchRequest;", "Lcom/expedia/cars/data/dropoff/DropOffSelection;", "Lcom/expedia/cars/network/dropoffselection/CarDropOffSearchRepository;", "carDropOffSearchRepository", "Lxv3/k0;", "ioCoroutineDispatcher", "<init>", "(Lcom/expedia/cars/network/dropoffselection/CarDropOffSearchRepository;Lxv3/k0;)V", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Lcom/expedia/cars/data/ServerResponse;", "doWork", "(Lcom/expedia/cars/domain/DropOffSelectionUseCase$DropOffSearchRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/cars/network/dropoffselection/CarDropOffSearchRepository;", "Lxv3/k0;", "DropOffSearchRequest", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class DropOffSelectionUseCase extends SuspendingWorkInteractor<DropOffSearchRequest, DropOffSelection> {
    public static final int $stable = 8;

    @NotNull
    private final CarDropOffSearchRepository carDropOffSearchRepository;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    /* compiled from: DropOffSelectionUsecase.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/cars/domain/DropOffSelectionUseCase$DropOffSearchRequest;", "", "Lmd0/wv2;", "primaryCarCriteriaInput", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "<init>", "(Lmd0/wv2;Lmd0/ge3;)V", "component1", "()Lmd0/wv2;", "component2", "()Lmd0/ge3;", "copy", "(Lmd0/wv2;Lmd0/ge3;)Lcom/expedia/cars/domain/DropOffSelectionUseCase$DropOffSearchRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/wv2;", "getPrimaryCarCriteriaInput", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DropOffSearchRequest {
        public static final int $stable = 8;

        @NotNull
        private final PrimaryCarCriteriaInput primaryCarCriteriaInput;

        @NotNull
        private final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;

        public DropOffSearchRequest(@NotNull PrimaryCarCriteriaInput primaryCarCriteriaInput, @NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
            Intrinsics.checkNotNullParameter(primaryCarCriteriaInput, "primaryCarCriteriaInput");
            Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
            this.primaryCarCriteriaInput = primaryCarCriteriaInput;
            this.shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
        }

        public static /* synthetic */ DropOffSearchRequest copy$default(DropOffSearchRequest dropOffSearchRequest, PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                primaryCarCriteriaInput = dropOffSearchRequest.primaryCarCriteriaInput;
            }
            if ((i14 & 2) != 0) {
                shoppingSearchCriteriaInput = dropOffSearchRequest.shoppingSearchCriteriaInput;
            }
            return dropOffSearchRequest.copy(primaryCarCriteriaInput, shoppingSearchCriteriaInput);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PrimaryCarCriteriaInput getPrimaryCarCriteriaInput() {
            return this.primaryCarCriteriaInput;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
            return this.shoppingSearchCriteriaInput;
        }

        @NotNull
        public final DropOffSearchRequest copy(@NotNull PrimaryCarCriteriaInput primaryCarCriteriaInput, @NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
            Intrinsics.checkNotNullParameter(primaryCarCriteriaInput, "primaryCarCriteriaInput");
            Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
            return new DropOffSearchRequest(primaryCarCriteriaInput, shoppingSearchCriteriaInput);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DropOffSearchRequest)) {
                return false;
            }
            DropOffSearchRequest dropOffSearchRequest = (DropOffSearchRequest) other;
            return Intrinsics.m123810e(this.primaryCarCriteriaInput, dropOffSearchRequest.primaryCarCriteriaInput) && Intrinsics.m123810e(this.shoppingSearchCriteriaInput, dropOffSearchRequest.shoppingSearchCriteriaInput);
        }

        @NotNull
        public final PrimaryCarCriteriaInput getPrimaryCarCriteriaInput() {
            return this.primaryCarCriteriaInput;
        }

        @NotNull
        public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
            return this.shoppingSearchCriteriaInput;
        }

        public int hashCode() {
            return (this.primaryCarCriteriaInput.hashCode() * 31) + this.shoppingSearchCriteriaInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "DropOffSearchRequest(primaryCarCriteriaInput=" + this.primaryCarCriteriaInput + ", shoppingSearchCriteriaInput=" + this.shoppingSearchCriteriaInput + ")";
        }
    }

    /* compiled from: DropOffSelectionUsecase.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Law3/i;", "Lcom/expedia/cars/data/ServerResponse;", "Lcom/expedia/cars/data/dropoff/DropOffSelection;", "<anonymous>", "(Lxv3/o0;)Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.domain.DropOffSelectionUseCase$doWork$2", m123675f = "DropOffSelectionUsecase.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.domain.DropOffSelectionUseCase$doWork$2 */
    public static final class C138002 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends ServerResponse<DropOffSelection>>>, Object> {
        final /* synthetic */ DropOffSearchRequest $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C138002(DropOffSearchRequest dropOffSearchRequest, Continuation<? super C138002> continuation) {
            super(2, continuation);
            this.$params = dropOffSearchRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DropOffSelectionUseCase.this.new C138002(this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends ServerResponse<DropOffSelection>>> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<? super InterfaceC5604i<ServerResponse<DropOffSelection>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return DropOffSelectionUseCase.this.carDropOffSearchRepository.carDropOff(this.$params);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<ServerResponse<DropOffSelection>>> continuation) {
            return ((C138002) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public DropOffSelectionUseCase(@NotNull CarDropOffSearchRepository carDropOffSearchRepository, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(carDropOffSearchRepository, "carDropOffSearchRepository");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.carDropOffSearchRepository = carDropOffSearchRepository;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
    }

    public static /* synthetic */ Object doWork$suspendImpl(DropOffSelectionUseCase dropOffSelectionUseCase, DropOffSearchRequest dropOffSearchRequest, Continuation<? super InterfaceC5604i<ServerResponse<DropOffSelection>>> continuation) {
        return C84078i.m264606g(dropOffSelectionUseCase.ioCoroutineDispatcher, dropOffSelectionUseCase.new C138002(dropOffSearchRequest, null), continuation);
    }

    @Override // com.expedia.cars.domain.SuspendingWorkInteractor
    public Object doWork(@NotNull DropOffSearchRequest dropOffSearchRequest, @NotNull Continuation<? super InterfaceC5604i<ServerResponse<DropOffSelection>>> continuation) {
        return doWork$suspendImpl(this, dropOffSearchRequest, continuation);
    }
}
