package com.expedia.cars.domain;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.cars.data.ServerResponse;
import com.expedia.cars.data.details.CarDetails;
import com.expedia.cars.domain.PaginationInteractor;
import com.expedia.cars.network.detail.CarDetailRepository;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.CarDetailContextInput;
import md0.EnumC52003zu;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: CarDetailsUseCase.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u001b\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f0\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/cars/domain/CarDetailsUseCase;", "Lcom/expedia/cars/domain/SuspendingWorkInteractor;", "Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;", "Lcom/expedia/cars/data/details/CarDetails;", "Lcom/expedia/cars/network/detail/CarDetailRepository;", "carDetailRepository", "Lxv3/k0;", "ioCoroutineDispatcher", "<init>", "(Lcom/expedia/cars/network/detail/CarDetailRepository;Lxv3/k0;)V", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Lcom/expedia/cars/data/ServerResponse;", "doWork", "(Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/cars/network/detail/CarDetailRepository;", "Lxv3/k0;", "Parameters", "CarDetailsRequest", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarDetailsUseCase extends SuspendingWorkInteractor<CarDetailsRequest, CarDetails> {
    public static final int $stable = 8;

    @NotNull
    private final CarDetailRepository carDetailRepository;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    /* compiled from: CarDetailsUseCase.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010Jn\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b+\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b,\u0010\u0010R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b-\u0010\u0015R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b.\u0010\u0010¨\u0006/"}, m122960d2 = {"Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;", "", "", CarConstants.CAR_OFFER_TOKEN, "continuationId", "", "selectedAccessories", "Lmd0/zu;", "selectionState", "rewardPointSelection", "optionToken", "optionAction", "originalDeeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/zu;Ljava/lang/String;Ljava/lang/String;Lmd0/zu;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lmd0/zu;", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/zu;Ljava/lang/String;Ljava/lang/String;Lmd0/zu;Ljava/lang/String;)Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCarOfferToken", "getContinuationId", "Ljava/util/List;", "getSelectedAccessories", "Lmd0/zu;", "getSelectionState", "getRewardPointSelection", "getOptionToken", "getOptionAction", "getOriginalDeeplink", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CarDetailsRequest {
        public static final int $stable = 8;

        @NotNull
        private final String carOfferToken;
        private final String continuationId;
        private final EnumC52003zu optionAction;
        private final String optionToken;

        @NotNull
        private final String originalDeeplink;

        @NotNull
        private final String rewardPointSelection;

        @NotNull
        private final List<String> selectedAccessories;
        private final EnumC52003zu selectionState;

        public CarDetailsRequest() {
            this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
        }

        public static /* synthetic */ CarDetailsRequest copy$default(CarDetailsRequest carDetailsRequest, String str, String str2, List list, EnumC52003zu enumC52003zu, String str3, String str4, EnumC52003zu enumC52003zu2, String str5, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = carDetailsRequest.carOfferToken;
            }
            if ((i14 & 2) != 0) {
                str2 = carDetailsRequest.continuationId;
            }
            if ((i14 & 4) != 0) {
                list = carDetailsRequest.selectedAccessories;
            }
            if ((i14 & 8) != 0) {
                enumC52003zu = carDetailsRequest.selectionState;
            }
            if ((i14 & 16) != 0) {
                str3 = carDetailsRequest.rewardPointSelection;
            }
            if ((i14 & 32) != 0) {
                str4 = carDetailsRequest.optionToken;
            }
            if ((i14 & 64) != 0) {
                enumC52003zu2 = carDetailsRequest.optionAction;
            }
            if ((i14 & 128) != 0) {
                str5 = carDetailsRequest.originalDeeplink;
            }
            EnumC52003zu enumC52003zu3 = enumC52003zu2;
            String str6 = str5;
            String str7 = str3;
            String str8 = str4;
            return carDetailsRequest.copy(str, str2, list, enumC52003zu, str7, str8, enumC52003zu3, str6);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCarOfferToken() {
            return this.carOfferToken;
        }

        /* renamed from: component2, reason: from getter */
        public final String getContinuationId() {
            return this.continuationId;
        }

        @NotNull
        public final List<String> component3() {
            return this.selectedAccessories;
        }

        /* renamed from: component4, reason: from getter */
        public final EnumC52003zu getSelectionState() {
            return this.selectionState;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final String getRewardPointSelection() {
            return this.rewardPointSelection;
        }

        /* renamed from: component6, reason: from getter */
        public final String getOptionToken() {
            return this.optionToken;
        }

        /* renamed from: component7, reason: from getter */
        public final EnumC52003zu getOptionAction() {
            return this.optionAction;
        }

        @NotNull
        /* renamed from: component8, reason: from getter */
        public final String getOriginalDeeplink() {
            return this.originalDeeplink;
        }

        @NotNull
        public final CarDetailsRequest copy(@NotNull String carOfferToken, String continuationId, @NotNull List<String> selectedAccessories, EnumC52003zu selectionState, @NotNull String rewardPointSelection, String optionToken, EnumC52003zu optionAction, @NotNull String originalDeeplink) {
            Intrinsics.checkNotNullParameter(carOfferToken, "carOfferToken");
            Intrinsics.checkNotNullParameter(selectedAccessories, "selectedAccessories");
            Intrinsics.checkNotNullParameter(rewardPointSelection, "rewardPointSelection");
            Intrinsics.checkNotNullParameter(originalDeeplink, "originalDeeplink");
            return new CarDetailsRequest(carOfferToken, continuationId, selectedAccessories, selectionState, rewardPointSelection, optionToken, optionAction, originalDeeplink);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarDetailsRequest)) {
                return false;
            }
            CarDetailsRequest carDetailsRequest = (CarDetailsRequest) other;
            return Intrinsics.m123810e(this.carOfferToken, carDetailsRequest.carOfferToken) && Intrinsics.m123810e(this.continuationId, carDetailsRequest.continuationId) && Intrinsics.m123810e(this.selectedAccessories, carDetailsRequest.selectedAccessories) && this.selectionState == carDetailsRequest.selectionState && Intrinsics.m123810e(this.rewardPointSelection, carDetailsRequest.rewardPointSelection) && Intrinsics.m123810e(this.optionToken, carDetailsRequest.optionToken) && this.optionAction == carDetailsRequest.optionAction && Intrinsics.m123810e(this.originalDeeplink, carDetailsRequest.originalDeeplink);
        }

        @NotNull
        public final String getCarOfferToken() {
            return this.carOfferToken;
        }

        public final String getContinuationId() {
            return this.continuationId;
        }

        public final EnumC52003zu getOptionAction() {
            return this.optionAction;
        }

        public final String getOptionToken() {
            return this.optionToken;
        }

        @NotNull
        public final String getOriginalDeeplink() {
            return this.originalDeeplink;
        }

        @NotNull
        public final String getRewardPointSelection() {
            return this.rewardPointSelection;
        }

        @NotNull
        public final List<String> getSelectedAccessories() {
            return this.selectedAccessories;
        }

        public final EnumC52003zu getSelectionState() {
            return this.selectionState;
        }

        public int hashCode() {
            int iHashCode = this.carOfferToken.hashCode() * 31;
            String str = this.continuationId;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.selectedAccessories.hashCode()) * 31;
            EnumC52003zu enumC52003zu = this.selectionState;
            int iHashCode3 = (((iHashCode2 + (enumC52003zu == null ? 0 : enumC52003zu.hashCode())) * 31) + this.rewardPointSelection.hashCode()) * 31;
            String str2 = this.optionToken;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            EnumC52003zu enumC52003zu2 = this.optionAction;
            return ((iHashCode4 + (enumC52003zu2 != null ? enumC52003zu2.hashCode() : 0)) * 31) + this.originalDeeplink.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarDetailsRequest(carOfferToken=" + this.carOfferToken + ", continuationId=" + this.continuationId + ", selectedAccessories=" + this.selectedAccessories + ", selectionState=" + this.selectionState + ", rewardPointSelection=" + this.rewardPointSelection + ", optionToken=" + this.optionToken + ", optionAction=" + this.optionAction + ", originalDeeplink=" + this.originalDeeplink + ")";
        }

        public CarDetailsRequest(@NotNull String carOfferToken, String str, @NotNull List<String> selectedAccessories, EnumC52003zu enumC52003zu, @NotNull String rewardPointSelection, String str2, EnumC52003zu enumC52003zu2, @NotNull String originalDeeplink) {
            Intrinsics.checkNotNullParameter(carOfferToken, "carOfferToken");
            Intrinsics.checkNotNullParameter(selectedAccessories, "selectedAccessories");
            Intrinsics.checkNotNullParameter(rewardPointSelection, "rewardPointSelection");
            Intrinsics.checkNotNullParameter(originalDeeplink, "originalDeeplink");
            this.carOfferToken = carOfferToken;
            this.continuationId = str;
            this.selectedAccessories = selectedAccessories;
            this.selectionState = enumC52003zu;
            this.rewardPointSelection = rewardPointSelection;
            this.optionToken = str2;
            this.optionAction = enumC52003zu2;
            this.originalDeeplink = originalDeeplink;
        }

        public /* synthetic */ CarDetailsRequest(String str, String str2, List list, EnumC52003zu enumC52003zu, String str3, String str4, EnumC52003zu enumC52003zu2, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? C41063f.m123527n() : list, (i14 & 8) != 0 ? null : enumC52003zu, (i14 & 16) != 0 ? "APPLY_REWARD_POINTS" : str3, (i14 & 32) != 0 ? null : str4, (i14 & 64) != 0 ? null : enumC52003zu2, (i14 & 128) != 0 ? "" : str5);
        }
    }

    /* compiled from: CarDetailsUseCase.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/cars/domain/CarDetailsUseCase$Parameters;", "Lcom/expedia/cars/domain/PaginationInteractor$Parameters;", "Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;", "Lmd0/ov;", "carDetailContextInput", "<init>", "(Lmd0/ov;)V", "component1", "()Lmd0/ov;", "copy", "(Lmd0/ov;)Lcom/expedia/cars/domain/CarDetailsUseCase$Parameters;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/ov;", "getCarDetailContextInput", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Parameters implements PaginationInteractor.Parameters<CarDetailsRequest> {
        public static final int $stable = 8;

        @NotNull
        private final CarDetailContextInput carDetailContextInput;

        public Parameters(@NotNull CarDetailContextInput carDetailContextInput) {
            Intrinsics.checkNotNullParameter(carDetailContextInput, "carDetailContextInput");
            this.carDetailContextInput = carDetailContextInput;
        }

        public static /* synthetic */ Parameters copy$default(Parameters parameters, CarDetailContextInput c49740ov, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                c49740ov = parameters.carDetailContextInput;
            }
            return parameters.copy(c49740ov);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final CarDetailContextInput getCarDetailContextInput() {
            return this.carDetailContextInput;
        }

        @NotNull
        public final Parameters copy(@NotNull CarDetailContextInput carDetailContextInput) {
            Intrinsics.checkNotNullParameter(carDetailContextInput, "carDetailContextInput");
            return new Parameters(carDetailContextInput);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Parameters) && Intrinsics.m123810e(this.carDetailContextInput, ((Parameters) other).carDetailContextInput);
        }

        @NotNull
        public final CarDetailContextInput getCarDetailContextInput() {
            return this.carDetailContextInput;
        }

        public int hashCode() {
            return this.carDetailContextInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "Parameters(carDetailContextInput=" + this.carDetailContextInput + ")";
        }
    }

    /* compiled from: CarDetailsUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Law3/i;", "Lcom/expedia/cars/data/ServerResponse;", "Lcom/expedia/cars/data/details/CarDetails;", "<anonymous>", "(Lxv3/o0;)Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.domain.CarDetailsUseCase$doWork$2", m123675f = "CarDetailsUseCase.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.domain.CarDetailsUseCase$doWork$2 */
    public static final class C137992 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends ServerResponse<CarDetails>>>, Object> {
        final /* synthetic */ CarDetailsRequest $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C137992(CarDetailsRequest carDetailsRequest, Continuation<? super C137992> continuation) {
            super(2, continuation);
            this.$params = carDetailsRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarDetailsUseCase.this.new C137992(this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends ServerResponse<CarDetails>>> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<? super InterfaceC5604i<ServerResponse<CarDetails>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return CarDetailsUseCase.this.carDetailRepository.carDetails(this.$params);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<ServerResponse<CarDetails>>> continuation) {
            return ((C137992) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CarDetailsUseCase(@NotNull CarDetailRepository carDetailRepository, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(carDetailRepository, "carDetailRepository");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.carDetailRepository = carDetailRepository;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
    }

    @Override // com.expedia.cars.domain.SuspendingWorkInteractor
    public Object doWork(@NotNull CarDetailsRequest carDetailsRequest, @NotNull Continuation<? super InterfaceC5604i<ServerResponse<CarDetails>>> continuation) {
        return C84078i.m264606g(this.ioCoroutineDispatcher, new C137992(carDetailsRequest, null), continuation);
    }
}
