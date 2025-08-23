package com.expedia.cars.detail;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.cars.common.ViewState;
import com.expedia.cars.data.details.Accessory;
import com.expedia.cars.data.details.CarDetails;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.domain.CarDetailsUseCase;
import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CustomerNotificationOptionalContextInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import tl.RentalProtectionCard;

/* compiled from: DetailViewState.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001Bá\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010%J\u0012\u0010-\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u0010%J\u0010\u00102\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b4\u0010%J\u0012\u00105\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b7\u00108J\u0016\u00109\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b;\u0010%J\u0010\u0010<\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b<\u0010%J\u0010\u0010=\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b=\u0010%J\u0010\u0010>\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b>\u0010%J\u0010\u0010?\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b?\u0010%J\u0012\u0010@\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\b@\u0010AJê\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 HÆ\u0001¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\bD\u0010)J\u0010\u0010F\u001a\u00020EHÖ\u0001¢\u0006\u0004\bF\u0010GJ\u001a\u0010J\u001a\u00020\u00022\b\u0010I\u001a\u0004\u0018\u00010HHÖ\u0003¢\u0006\u0004\bJ\u0010KR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010L\u001a\u0004\b\u0003\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010M\u001a\u0004\bN\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010O\u001a\u0004\bP\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010Q\u001a\u0004\bR\u0010+R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010L\u001a\u0004\bS\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010T\u001a\u0004\bU\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010V\u001a\u0004\bW\u00100R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010L\u001a\u0004\bX\u0010%R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010Y\u001a\u0004\bZ\u00103R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010L\u001a\u0004\b[\u0010%R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\\\u001a\u0004\b]\u00106R\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010^\u001a\u0004\b_\u00108R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010`\u001a\u0004\ba\u0010:R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010L\u001a\u0004\bb\u0010%R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010L\u001a\u0004\b\u001c\u0010%R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010L\u001a\u0004\bc\u0010%R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010L\u001a\u0004\bd\u0010%R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010L\u001a\u0004\be\u0010%R\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010f\u001a\u0004\bg\u0010A¨\u0006h"}, m122960d2 = {"Lcom/expedia/cars/detail/DetailViewState;", "Lcom/expedia/cars/common/ViewState;", "", "isLoading", "Lcom/expedia/cars/detail/DetailError;", "detailError", "", "url", "Lcom/expedia/cars/data/details/CarDetails;", "carDetails", "showPriceDetails", "Lcom/expedia/cars/detail/CommonDialogData;", "attributeDialogData", "Lcom/expedia/cars/detail/ExtrasUpdate;", "extrasUpdate", "shouldShowOneKeyBanner", "Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;", "detailRequest", "showRentalProtectionDialog", "Ltl/u9$d;", "rentalProtectionDialog", "", "Lcom/expedia/cars/data/details/Accessory;", "extrasLocal", "Lma/w0;", "Lmd0/ub0;", "customerNotificationOptionalContextInput", "showLoader", "isColor50GreyToWhiteEnabled", FlightsConstants.SHOW_CLOSE_BUTTON, "showNoInternetDialogue", "showErrorDialogue", "Lcom/expedia/cars/data/details/CarDetailsMap;", "mapDetails", "<init>", "(ZLcom/expedia/cars/detail/DetailError;Ljava/lang/String;Lcom/expedia/cars/data/details/CarDetails;ZLcom/expedia/cars/detail/CommonDialogData;Lcom/expedia/cars/detail/ExtrasUpdate;ZLcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;ZLtl/u9$d;Ljava/util/List;Lma/w0;ZZZZZLcom/expedia/cars/data/details/CarDetailsMap;)V", "component1", "()Z", "component2", "()Lcom/expedia/cars/detail/DetailError;", "component3", "()Ljava/lang/String;", "component4", "()Lcom/expedia/cars/data/details/CarDetails;", "component5", "component6", "()Lcom/expedia/cars/detail/CommonDialogData;", "component7", "()Lcom/expedia/cars/detail/ExtrasUpdate;", "component8", "component9", "()Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;", "component10", "component11", "()Ltl/u9$d;", "component12", "()Ljava/util/List;", "component13", "()Lma/w0;", "component14", "component15", "component16", "component17", "component18", "component19", "()Lcom/expedia/cars/data/details/CarDetailsMap;", "copy", "(ZLcom/expedia/cars/detail/DetailError;Ljava/lang/String;Lcom/expedia/cars/data/details/CarDetails;ZLcom/expedia/cars/detail/CommonDialogData;Lcom/expedia/cars/detail/ExtrasUpdate;ZLcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;ZLtl/u9$d;Ljava/util/List;Lma/w0;ZZZZZLcom/expedia/cars/data/details/CarDetailsMap;)Lcom/expedia/cars/detail/DetailViewState;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Lcom/expedia/cars/detail/DetailError;", "getDetailError", "Ljava/lang/String;", "getUrl", "Lcom/expedia/cars/data/details/CarDetails;", "getCarDetails", "getShowPriceDetails", "Lcom/expedia/cars/detail/CommonDialogData;", "getAttributeDialogData", "Lcom/expedia/cars/detail/ExtrasUpdate;", "getExtrasUpdate", "getShouldShowOneKeyBanner", "Lcom/expedia/cars/domain/CarDetailsUseCase$CarDetailsRequest;", "getDetailRequest", "getShowRentalProtectionDialog", "Ltl/u9$d;", "getRentalProtectionDialog", "Ljava/util/List;", "getExtrasLocal", "Lma/w0;", "getCustomerNotificationOptionalContextInput", "getShowLoader", "getShowCloseButton", "getShowNoInternetDialogue", "getShowErrorDialogue", "Lcom/expedia/cars/data/details/CarDetailsMap;", "getMapDetails", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DetailViewState implements ViewState {
    public static final int $stable = 0;
    private final CommonDialogData attributeDialogData;
    private final CarDetails carDetails;

    @NotNull
    private final AbstractC46506w0<CustomerNotificationOptionalContextInput> customerNotificationOptionalContextInput;
    private final DetailError detailError;

    @NotNull
    private final CarDetailsUseCase.CarDetailsRequest detailRequest;
    private final List<Accessory> extrasLocal;
    private final ExtrasUpdate extrasUpdate;
    private final boolean isColor50GreyToWhiteEnabled;
    private final boolean isLoading;
    private final CarDetailsMap mapDetails;
    private final RentalProtectionCard.Dialog rentalProtectionDialog;
    private final boolean shouldShowOneKeyBanner;
    private final boolean showCloseButton;
    private final boolean showErrorDialogue;
    private final boolean showLoader;
    private final boolean showNoInternetDialogue;
    private final boolean showPriceDetails;
    private final boolean showRentalProtectionDialog;
    private final String url;

    public DetailViewState() {
        this(false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, false, null, 524287, null);
    }

    public static /* synthetic */ DetailViewState copy$default(DetailViewState detailViewState, boolean z14, DetailError detailError, String str, CarDetails carDetails, boolean z15, CommonDialogData commonDialogData, ExtrasUpdate extrasUpdate, boolean z16, CarDetailsUseCase.CarDetailsRequest carDetailsRequest, boolean z17, RentalProtectionCard.Dialog dVar, List list, AbstractC46506w0 abstractC46506w0, boolean z18, boolean z19, boolean z24, boolean z25, boolean z26, CarDetailsMap carDetailsMap, int i14, Object obj) {
        CarDetailsMap carDetailsMap2;
        boolean z27;
        boolean z28 = (i14 & 1) != 0 ? detailViewState.isLoading : z14;
        DetailError detailError2 = (i14 & 2) != 0 ? detailViewState.detailError : detailError;
        String str2 = (i14 & 4) != 0 ? detailViewState.url : str;
        CarDetails carDetails2 = (i14 & 8) != 0 ? detailViewState.carDetails : carDetails;
        boolean z29 = (i14 & 16) != 0 ? detailViewState.showPriceDetails : z15;
        CommonDialogData commonDialogData2 = (i14 & 32) != 0 ? detailViewState.attributeDialogData : commonDialogData;
        ExtrasUpdate extrasUpdate2 = (i14 & 64) != 0 ? detailViewState.extrasUpdate : extrasUpdate;
        boolean z34 = (i14 & 128) != 0 ? detailViewState.shouldShowOneKeyBanner : z16;
        CarDetailsUseCase.CarDetailsRequest carDetailsRequest2 = (i14 & 256) != 0 ? detailViewState.detailRequest : carDetailsRequest;
        boolean z35 = (i14 & 512) != 0 ? detailViewState.showRentalProtectionDialog : z17;
        RentalProtectionCard.Dialog dVar2 = (i14 & 1024) != 0 ? detailViewState.rentalProtectionDialog : dVar;
        List list2 = (i14 & 2048) != 0 ? detailViewState.extrasLocal : list;
        AbstractC46506w0 abstractC46506w02 = (i14 & 4096) != 0 ? detailViewState.customerNotificationOptionalContextInput : abstractC46506w0;
        boolean z36 = (i14 & Segment.SIZE) != 0 ? detailViewState.showLoader : z18;
        boolean z37 = z28;
        boolean z38 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? detailViewState.isColor50GreyToWhiteEnabled : z19;
        boolean z39 = (i14 & 32768) != 0 ? detailViewState.showCloseButton : z24;
        boolean z44 = (i14 & 65536) != 0 ? detailViewState.showNoInternetDialogue : z25;
        boolean z45 = (i14 & 131072) != 0 ? detailViewState.showErrorDialogue : z26;
        if ((i14 & 262144) != 0) {
            z27 = z45;
            carDetailsMap2 = detailViewState.mapDetails;
        } else {
            carDetailsMap2 = carDetailsMap;
            z27 = z45;
        }
        return detailViewState.copy(z37, detailError2, str2, carDetails2, z29, commonDialogData2, extrasUpdate2, z34, carDetailsRequest2, z35, dVar2, list2, abstractC46506w02, z36, z38, z39, z44, z27, carDetailsMap2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getShowRentalProtectionDialog() {
        return this.showRentalProtectionDialog;
    }

    /* renamed from: component11, reason: from getter */
    public final RentalProtectionCard.Dialog getRentalProtectionDialog() {
        return this.rentalProtectionDialog;
    }

    public final List<Accessory> component12() {
        return this.extrasLocal;
    }

    @NotNull
    public final AbstractC46506w0<CustomerNotificationOptionalContextInput> component13() {
        return this.customerNotificationOptionalContextInput;
    }

    /* renamed from: component14, reason: from getter */
    public final boolean getShowLoader() {
        return this.showLoader;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getIsColor50GreyToWhiteEnabled() {
        return this.isColor50GreyToWhiteEnabled;
    }

    /* renamed from: component16, reason: from getter */
    public final boolean getShowCloseButton() {
        return this.showCloseButton;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getShowNoInternetDialogue() {
        return this.showNoInternetDialogue;
    }

    /* renamed from: component18, reason: from getter */
    public final boolean getShowErrorDialogue() {
        return this.showErrorDialogue;
    }

    /* renamed from: component19, reason: from getter */
    public final CarDetailsMap getMapDetails() {
        return this.mapDetails;
    }

    /* renamed from: component2, reason: from getter */
    public final DetailError getDetailError() {
        return this.detailError;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component4, reason: from getter */
    public final CarDetails getCarDetails() {
        return this.carDetails;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getShowPriceDetails() {
        return this.showPriceDetails;
    }

    /* renamed from: component6, reason: from getter */
    public final CommonDialogData getAttributeDialogData() {
        return this.attributeDialogData;
    }

    /* renamed from: component7, reason: from getter */
    public final ExtrasUpdate getExtrasUpdate() {
        return this.extrasUpdate;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getShouldShowOneKeyBanner() {
        return this.shouldShowOneKeyBanner;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final CarDetailsUseCase.CarDetailsRequest getDetailRequest() {
        return this.detailRequest;
    }

    @NotNull
    public final DetailViewState copy(boolean isLoading, DetailError detailError, String url, CarDetails carDetails, boolean showPriceDetails, CommonDialogData attributeDialogData, ExtrasUpdate extrasUpdate, boolean shouldShowOneKeyBanner, @NotNull CarDetailsUseCase.CarDetailsRequest detailRequest, boolean showRentalProtectionDialog, RentalProtectionCard.Dialog rentalProtectionDialog, List<Accessory> extrasLocal, @NotNull AbstractC46506w0<CustomerNotificationOptionalContextInput> customerNotificationOptionalContextInput, boolean showLoader, boolean isColor50GreyToWhiteEnabled, boolean showCloseButton, boolean showNoInternetDialogue, boolean showErrorDialogue, CarDetailsMap mapDetails) {
        Intrinsics.checkNotNullParameter(detailRequest, "detailRequest");
        Intrinsics.checkNotNullParameter(customerNotificationOptionalContextInput, "customerNotificationOptionalContextInput");
        return new DetailViewState(isLoading, detailError, url, carDetails, showPriceDetails, attributeDialogData, extrasUpdate, shouldShowOneKeyBanner, detailRequest, showRentalProtectionDialog, rentalProtectionDialog, extrasLocal, customerNotificationOptionalContextInput, showLoader, isColor50GreyToWhiteEnabled, showCloseButton, showNoInternetDialogue, showErrorDialogue, mapDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailViewState)) {
            return false;
        }
        DetailViewState detailViewState = (DetailViewState) other;
        return this.isLoading == detailViewState.isLoading && Intrinsics.m123810e(this.detailError, detailViewState.detailError) && Intrinsics.m123810e(this.url, detailViewState.url) && Intrinsics.m123810e(this.carDetails, detailViewState.carDetails) && this.showPriceDetails == detailViewState.showPriceDetails && Intrinsics.m123810e(this.attributeDialogData, detailViewState.attributeDialogData) && Intrinsics.m123810e(this.extrasUpdate, detailViewState.extrasUpdate) && this.shouldShowOneKeyBanner == detailViewState.shouldShowOneKeyBanner && Intrinsics.m123810e(this.detailRequest, detailViewState.detailRequest) && this.showRentalProtectionDialog == detailViewState.showRentalProtectionDialog && Intrinsics.m123810e(this.rentalProtectionDialog, detailViewState.rentalProtectionDialog) && Intrinsics.m123810e(this.extrasLocal, detailViewState.extrasLocal) && Intrinsics.m123810e(this.customerNotificationOptionalContextInput, detailViewState.customerNotificationOptionalContextInput) && this.showLoader == detailViewState.showLoader && this.isColor50GreyToWhiteEnabled == detailViewState.isColor50GreyToWhiteEnabled && this.showCloseButton == detailViewState.showCloseButton && this.showNoInternetDialogue == detailViewState.showNoInternetDialogue && this.showErrorDialogue == detailViewState.showErrorDialogue && Intrinsics.m123810e(this.mapDetails, detailViewState.mapDetails);
    }

    public final CommonDialogData getAttributeDialogData() {
        return this.attributeDialogData;
    }

    public final CarDetails getCarDetails() {
        return this.carDetails;
    }

    @NotNull
    public final AbstractC46506w0<CustomerNotificationOptionalContextInput> getCustomerNotificationOptionalContextInput() {
        return this.customerNotificationOptionalContextInput;
    }

    public final DetailError getDetailError() {
        return this.detailError;
    }

    @NotNull
    public final CarDetailsUseCase.CarDetailsRequest getDetailRequest() {
        return this.detailRequest;
    }

    public final List<Accessory> getExtrasLocal() {
        return this.extrasLocal;
    }

    public final ExtrasUpdate getExtrasUpdate() {
        return this.extrasUpdate;
    }

    public final CarDetailsMap getMapDetails() {
        return this.mapDetails;
    }

    public final RentalProtectionCard.Dialog getRentalProtectionDialog() {
        return this.rentalProtectionDialog;
    }

    public final boolean getShouldShowOneKeyBanner() {
        return this.shouldShowOneKeyBanner;
    }

    public final boolean getShowCloseButton() {
        return this.showCloseButton;
    }

    public final boolean getShowErrorDialogue() {
        return this.showErrorDialogue;
    }

    public final boolean getShowLoader() {
        return this.showLoader;
    }

    public final boolean getShowNoInternetDialogue() {
        return this.showNoInternetDialogue;
    }

    public final boolean getShowPriceDetails() {
        return this.showPriceDetails;
    }

    public final boolean getShowRentalProtectionDialog() {
        return this.showRentalProtectionDialog;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        DetailError detailError = this.detailError;
        int iHashCode2 = (iHashCode + (detailError == null ? 0 : detailError.hashCode())) * 31;
        String str = this.url;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CarDetails carDetails = this.carDetails;
        int iHashCode4 = (((iHashCode3 + (carDetails == null ? 0 : carDetails.hashCode())) * 31) + Boolean.hashCode(this.showPriceDetails)) * 31;
        CommonDialogData commonDialogData = this.attributeDialogData;
        int iHashCode5 = (iHashCode4 + (commonDialogData == null ? 0 : commonDialogData.hashCode())) * 31;
        ExtrasUpdate extrasUpdate = this.extrasUpdate;
        int iHashCode6 = (((((((iHashCode5 + (extrasUpdate == null ? 0 : extrasUpdate.hashCode())) * 31) + Boolean.hashCode(this.shouldShowOneKeyBanner)) * 31) + this.detailRequest.hashCode()) * 31) + Boolean.hashCode(this.showRentalProtectionDialog)) * 31;
        RentalProtectionCard.Dialog dVar = this.rentalProtectionDialog;
        int iHashCode7 = (iHashCode6 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        List<Accessory> list = this.extrasLocal;
        int iHashCode8 = (((((((((((((iHashCode7 + (list == null ? 0 : list.hashCode())) * 31) + this.customerNotificationOptionalContextInput.hashCode()) * 31) + Boolean.hashCode(this.showLoader)) * 31) + Boolean.hashCode(this.isColor50GreyToWhiteEnabled)) * 31) + Boolean.hashCode(this.showCloseButton)) * 31) + Boolean.hashCode(this.showNoInternetDialogue)) * 31) + Boolean.hashCode(this.showErrorDialogue)) * 31;
        CarDetailsMap carDetailsMap = this.mapDetails;
        return iHashCode8 + (carDetailsMap != null ? carDetailsMap.hashCode() : 0);
    }

    public final boolean isColor50GreyToWhiteEnabled() {
        return this.isColor50GreyToWhiteEnabled;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "DetailViewState(isLoading=" + this.isLoading + ", detailError=" + this.detailError + ", url=" + this.url + ", carDetails=" + this.carDetails + ", showPriceDetails=" + this.showPriceDetails + ", attributeDialogData=" + this.attributeDialogData + ", extrasUpdate=" + this.extrasUpdate + ", shouldShowOneKeyBanner=" + this.shouldShowOneKeyBanner + ", detailRequest=" + this.detailRequest + ", showRentalProtectionDialog=" + this.showRentalProtectionDialog + ", rentalProtectionDialog=" + this.rentalProtectionDialog + ", extrasLocal=" + this.extrasLocal + ", customerNotificationOptionalContextInput=" + this.customerNotificationOptionalContextInput + ", showLoader=" + this.showLoader + ", isColor50GreyToWhiteEnabled=" + this.isColor50GreyToWhiteEnabled + ", showCloseButton=" + this.showCloseButton + ", showNoInternetDialogue=" + this.showNoInternetDialogue + ", showErrorDialogue=" + this.showErrorDialogue + ", mapDetails=" + this.mapDetails + ")";
    }

    public DetailViewState(boolean z14, DetailError detailError, String str, CarDetails carDetails, boolean z15, CommonDialogData commonDialogData, ExtrasUpdate extrasUpdate, boolean z16, @NotNull CarDetailsUseCase.CarDetailsRequest detailRequest, boolean z17, RentalProtectionCard.Dialog dVar, List<Accessory> list, @NotNull AbstractC46506w0<CustomerNotificationOptionalContextInput> customerNotificationOptionalContextInput, boolean z18, boolean z19, boolean z24, boolean z25, boolean z26, CarDetailsMap carDetailsMap) {
        Intrinsics.checkNotNullParameter(detailRequest, "detailRequest");
        Intrinsics.checkNotNullParameter(customerNotificationOptionalContextInput, "customerNotificationOptionalContextInput");
        this.isLoading = z14;
        this.detailError = detailError;
        this.url = str;
        this.carDetails = carDetails;
        this.showPriceDetails = z15;
        this.attributeDialogData = commonDialogData;
        this.extrasUpdate = extrasUpdate;
        this.shouldShowOneKeyBanner = z16;
        this.detailRequest = detailRequest;
        this.showRentalProtectionDialog = z17;
        this.rentalProtectionDialog = dVar;
        this.extrasLocal = list;
        this.customerNotificationOptionalContextInput = customerNotificationOptionalContextInput;
        this.showLoader = z18;
        this.isColor50GreyToWhiteEnabled = z19;
        this.showCloseButton = z24;
        this.showNoInternetDialogue = z25;
        this.showErrorDialogue = z26;
        this.mapDetails = carDetailsMap;
    }

    public /* synthetic */ DetailViewState(boolean z14, DetailError detailError, String str, CarDetails carDetails, boolean z15, CommonDialogData commonDialogData, ExtrasUpdate extrasUpdate, boolean z16, CarDetailsUseCase.CarDetailsRequest carDetailsRequest, boolean z17, RentalProtectionCard.Dialog dVar, List list, AbstractC46506w0 abstractC46506w0, boolean z18, boolean z19, boolean z24, boolean z25, boolean z26, CarDetailsMap carDetailsMap, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : detailError, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : carDetails, (i14 & 16) != 0 ? false : z15, (i14 & 32) != 0 ? null : commonDialogData, (i14 & 64) != 0 ? null : extrasUpdate, (i14 & 128) != 0 ? false : z16, (i14 & 256) != 0 ? new CarDetailsUseCase.CarDetailsRequest(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null) : carDetailsRequest, (i14 & 512) != 0 ? false : z17, (i14 & 1024) != 0 ? null : dVar, (i14 & 2048) != 0 ? null : list, (i14 & 4096) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w0, (i14 & Segment.SIZE) != 0 ? false : z18, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? false : z19, (i14 & 32768) != 0 ? false : z24, (i14 & 65536) != 0 ? false : z25, (i14 & 131072) != 0 ? false : z26, (i14 & 262144) != 0 ? null : carDetailsMap);
    }
}
