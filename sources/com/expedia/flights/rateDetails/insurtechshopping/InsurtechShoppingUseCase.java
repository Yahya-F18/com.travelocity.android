package com.expedia.flights.rateDetails.insurtechshopping;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ExposureInput;
import md0.InsurtechShoppingCriteriaInput;
import md0.InsurtechShoppingIdentifierInput;
import md0.ResidencyDetailsInput;
import md0.kv1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechShoppingUseCase.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingUseCase;", "", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "getJourneyContinuationId", "()Ljava/lang/String;", "responseId", "insuranceContinuationToken", "Lmd0/l53;", "residencyDetailsInput", "Lmd0/iv1;", "getInsurtechShoppingCriteriaInput", "(Ljava/lang/String;Ljava/lang/String;Lmd0/l53;)Lmd0/iv1;", "Lmd0/u40;", "insuretechContextInput", "()Lmd0/u40;", "Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingParams;", "getInsurtechInputParams", "(Ljava/lang/String;Ljava/lang/String;Lmd0/l53;)Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingParams;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "getFlightsSharedViewModel", "()Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "setFlightsSharedViewModel", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getBexApiContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setBexApiContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InsurtechShoppingUseCase {
    public static final int $stable = 8;

    @NotNull
    private BexApiContextInputProvider bexApiContextInputProvider;

    @NotNull
    private FlightsSharedViewModel flightsSharedViewModel;

    @NotNull
    private TnLEvaluator tnLEvaluator;

    public InsurtechShoppingUseCase(@NotNull FlightsSharedViewModel flightsSharedViewModel, @NotNull BexApiContextInputProvider bexApiContextInputProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "flightsSharedViewModel");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.flightsSharedViewModel = flightsSharedViewModel;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
        this.tnLEvaluator = tnLEvaluator;
    }

    public static /* synthetic */ InsurtechShoppingParams getInsurtechInputParams$default(InsurtechShoppingUseCase insurtechShoppingUseCase, String str, String str2, ResidencyDetailsInput residencyDetailsInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "";
        }
        if ((i14 & 2) != 0) {
            str2 = "";
        }
        if ((i14 & 4) != 0) {
            residencyDetailsInput = null;
        }
        return insurtechShoppingUseCase.getInsurtechInputParams(str, str2, residencyDetailsInput);
    }

    @NotNull
    public final BexApiContextInputProvider getBexApiContextInputProvider() {
        return this.bexApiContextInputProvider;
    }

    @NotNull
    public final FlightsSharedViewModel getFlightsSharedViewModel() {
        return this.flightsSharedViewModel;
    }

    @NotNull
    public final InsurtechShoppingParams getInsurtechInputParams(@NotNull String responseId, @NotNull String insuranceContinuationToken, ResidencyDetailsInput residencyDetailsInput) {
        Intrinsics.checkNotNullParameter(responseId, "responseId");
        Intrinsics.checkNotNullParameter(insuranceContinuationToken, "insuranceContinuationToken");
        ContextInput contextInputInsuretechContextInput = insuretechContextInput();
        return new InsurtechShoppingParams(getJourneyContinuationId(), getInsurtechShoppingCriteriaInput(responseId, insuranceContinuationToken, residencyDetailsInput), contextInputInsuretechContextInput);
    }

    @NotNull
    public final InsurtechShoppingCriteriaInput getInsurtechShoppingCriteriaInput(String responseId, String insuranceContinuationToken, ResidencyDetailsInput residencyDetailsInput) {
        kv1 kv1Var = (responseId == null || responseId.length() == 0) ? kv1.f194630h : kv1.f194632j;
        if (responseId == null || responseId.length() == 0) {
            responseId = getJourneyContinuationId();
        }
        InsurtechShoppingIdentifierInput insurtechShoppingIdentifierInput = new InsurtechShoppingIdentifierInput(kv1Var, responseId);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new InsurtechShoppingCriteriaInput(insurtechShoppingIdentifierInput, companion.m146519c(insuranceContinuationToken), null, companion.m146519c(residencyDetailsInput), 4, null);
    }

    @NotNull
    public final String getJourneyContinuationId() {
        return this.flightsSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getDetailsJourneyContinuationId();
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @NotNull
    public final ContextInput insuretechContextInput() {
        BexApiContextInputProvider bexApiContextInputProvider = this.bexApiContextInputProvider;
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.INSURTECH_FLIGHTS_UPFUNNEL_SHOPPING_GENERALI;
        ExposureInput exposureInput = new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator, tnLMVTValue, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue, false, 2, null).getExperimentId()));
        TnLEvaluator tnLEvaluator2 = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue2 = TnLMVTValue.FLIGHTS_INTERNATIONAL_VENDOR_SPLIT;
        ExposureInput exposureInput2 = new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator2, tnLMVTValue2, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue2, false, 2, null).getExperimentId()));
        TnLEvaluator tnLEvaluator3 = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue3 = TnLMVTValue.FLIGHTS_DOMESTIC_VENDOR_SPLIT;
        ExposureInput exposureInput3 = new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator3, tnLMVTValue3, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue3, false, 2, null).getExperimentId()));
        TnLEvaluator tnLEvaluator4 = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue4 = TnLMVTValue.INSURTECH_FLIGHTS_UPFUNNEL_SHOPPING_FEATURE_GATE;
        ExposureInput exposureInput4 = new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator4, tnLMVTValue4, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue4, false, 2, null).getExperimentId()));
        TnLEvaluator tnLEvaluator5 = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue5 = TnLMVTValue.INSURTECH_FLIGHTS_UPFUNNEL_SHOPPING_ANDROID;
        ExposureInput exposureInput5 = new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator5, tnLMVTValue5, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue5, false, 2, null).getExperimentId()));
        TnLEvaluator tnLEvaluator6 = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue6 = TnLMVTValue.INSURTECH_FLIGHTS_UPFUNNEL_SHOPPING_AIG;
        return bexApiContextInputProvider.createContextInput(C41063f.m123530q(exposureInput, exposureInput2, exposureInput3, exposureInput4, exposureInput5, new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator6, tnLMVTValue6, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue6, false, 2, null).getExperimentId()))));
    }

    public final void setBexApiContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.bexApiContextInputProvider = bexApiContextInputProvider;
    }

    public final void setFlightsSharedViewModel(@NotNull FlightsSharedViewModel flightsSharedViewModel) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "<set-?>");
        this.flightsSharedViewModel = flightsSharedViewModel;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }
}
