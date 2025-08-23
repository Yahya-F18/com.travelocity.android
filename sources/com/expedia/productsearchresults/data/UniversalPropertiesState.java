package com.expedia.productsearchresults.data;

import com.expedia.data.UniversalStateError;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingPlaybackMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsChangeSaveItemState;

/* compiled from: UniversalPropertiesState.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JP\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b\u0005\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b\u0006\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010\u0017¨\u0006+"}, m122960d2 = {"Lcom/expedia/productsearchresults/data/UniversalPropertiesState;", "", "Lcom/expedia/data/UniversalStateError;", "productSearchResultsError", "", "isEmptySearchResults", "isPrivacyTrackingEnable", "showUSFTCLoadingScreen", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingPlaybackMode;", "lodgingPlaybackModel", "Ls30/o4;", "tripsChangeSaveItemState", "<init>", "(Lcom/expedia/data/UniversalStateError;ZZZLcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingPlaybackMode;Ls30/o4;)V", "component1", "()Lcom/expedia/data/UniversalStateError;", "component2", "()Z", "component3", "component4", "component5", "()Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingPlaybackMode;", "component6", "()Ls30/o4;", "copy", "(Lcom/expedia/data/UniversalStateError;ZZZLcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingPlaybackMode;Ls30/o4;)Lcom/expedia/productsearchresults/data/UniversalPropertiesState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/data/UniversalStateError;", "getProductSearchResultsError", "Z", "getShowUSFTCLoadingScreen", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingPlaybackMode;", "getLodgingPlaybackModel", "Ls30/o4;", "getTripsChangeSaveItemState", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class UniversalPropertiesState {
    public static final int $stable = 8;
    private final boolean isEmptySearchResults;
    private final boolean isPrivacyTrackingEnable;

    @NotNull
    private final LodgingPlaybackMode lodgingPlaybackModel;
    private final UniversalStateError productSearchResultsError;
    private final boolean showUSFTCLoadingScreen;
    private final TripsChangeSaveItemState tripsChangeSaveItemState;

    public UniversalPropertiesState() {
        this(null, false, false, false, null, null, 63, null);
    }

    public static /* synthetic */ UniversalPropertiesState copy$default(UniversalPropertiesState universalPropertiesState, UniversalStateError universalStateError, boolean z14, boolean z15, boolean z16, LodgingPlaybackMode lodgingPlaybackMode, TripsChangeSaveItemState c67564o4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            universalStateError = universalPropertiesState.productSearchResultsError;
        }
        if ((i14 & 2) != 0) {
            z14 = universalPropertiesState.isEmptySearchResults;
        }
        if ((i14 & 4) != 0) {
            z15 = universalPropertiesState.isPrivacyTrackingEnable;
        }
        if ((i14 & 8) != 0) {
            z16 = universalPropertiesState.showUSFTCLoadingScreen;
        }
        if ((i14 & 16) != 0) {
            lodgingPlaybackMode = universalPropertiesState.lodgingPlaybackModel;
        }
        if ((i14 & 32) != 0) {
            c67564o4 = universalPropertiesState.tripsChangeSaveItemState;
        }
        LodgingPlaybackMode lodgingPlaybackMode2 = lodgingPlaybackMode;
        TripsChangeSaveItemState c67564o42 = c67564o4;
        return universalPropertiesState.copy(universalStateError, z14, z15, z16, lodgingPlaybackMode2, c67564o42);
    }

    /* renamed from: component1, reason: from getter */
    public final UniversalStateError getProductSearchResultsError() {
        return this.productSearchResultsError;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsEmptySearchResults() {
        return this.isEmptySearchResults;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsPrivacyTrackingEnable() {
        return this.isPrivacyTrackingEnable;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getShowUSFTCLoadingScreen() {
        return this.showUSFTCLoadingScreen;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final LodgingPlaybackMode getLodgingPlaybackModel() {
        return this.lodgingPlaybackModel;
    }

    /* renamed from: component6, reason: from getter */
    public final TripsChangeSaveItemState getTripsChangeSaveItemState() {
        return this.tripsChangeSaveItemState;
    }

    @NotNull
    public final UniversalPropertiesState copy(UniversalStateError productSearchResultsError, boolean isEmptySearchResults, boolean isPrivacyTrackingEnable, boolean showUSFTCLoadingScreen, @NotNull LodgingPlaybackMode lodgingPlaybackModel, TripsChangeSaveItemState tripsChangeSaveItemState) {
        Intrinsics.checkNotNullParameter(lodgingPlaybackModel, "lodgingPlaybackModel");
        return new UniversalPropertiesState(productSearchResultsError, isEmptySearchResults, isPrivacyTrackingEnable, showUSFTCLoadingScreen, lodgingPlaybackModel, tripsChangeSaveItemState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalPropertiesState)) {
            return false;
        }
        UniversalPropertiesState universalPropertiesState = (UniversalPropertiesState) other;
        return Intrinsics.m123810e(this.productSearchResultsError, universalPropertiesState.productSearchResultsError) && this.isEmptySearchResults == universalPropertiesState.isEmptySearchResults && this.isPrivacyTrackingEnable == universalPropertiesState.isPrivacyTrackingEnable && this.showUSFTCLoadingScreen == universalPropertiesState.showUSFTCLoadingScreen && Intrinsics.m123810e(this.lodgingPlaybackModel, universalPropertiesState.lodgingPlaybackModel) && Intrinsics.m123810e(this.tripsChangeSaveItemState, universalPropertiesState.tripsChangeSaveItemState);
    }

    @NotNull
    public final LodgingPlaybackMode getLodgingPlaybackModel() {
        return this.lodgingPlaybackModel;
    }

    public final UniversalStateError getProductSearchResultsError() {
        return this.productSearchResultsError;
    }

    public final boolean getShowUSFTCLoadingScreen() {
        return this.showUSFTCLoadingScreen;
    }

    public final TripsChangeSaveItemState getTripsChangeSaveItemState() {
        return this.tripsChangeSaveItemState;
    }

    public int hashCode() {
        UniversalStateError universalStateError = this.productSearchResultsError;
        int iHashCode = (((((((((universalStateError == null ? 0 : universalStateError.hashCode()) * 31) + Boolean.hashCode(this.isEmptySearchResults)) * 31) + Boolean.hashCode(this.isPrivacyTrackingEnable)) * 31) + Boolean.hashCode(this.showUSFTCLoadingScreen)) * 31) + this.lodgingPlaybackModel.hashCode()) * 31;
        TripsChangeSaveItemState c67564o4 = this.tripsChangeSaveItemState;
        return iHashCode + (c67564o4 != null ? c67564o4.hashCode() : 0);
    }

    public final boolean isEmptySearchResults() {
        return this.isEmptySearchResults;
    }

    public final boolean isPrivacyTrackingEnable() {
        return this.isPrivacyTrackingEnable;
    }

    @NotNull
    public String toString() {
        return "UniversalPropertiesState(productSearchResultsError=" + this.productSearchResultsError + ", isEmptySearchResults=" + this.isEmptySearchResults + ", isPrivacyTrackingEnable=" + this.isPrivacyTrackingEnable + ", showUSFTCLoadingScreen=" + this.showUSFTCLoadingScreen + ", lodgingPlaybackModel=" + this.lodgingPlaybackModel + ", tripsChangeSaveItemState=" + this.tripsChangeSaveItemState + ")";
    }

    public UniversalPropertiesState(UniversalStateError universalStateError, boolean z14, boolean z15, boolean z16, @NotNull LodgingPlaybackMode lodgingPlaybackModel, TripsChangeSaveItemState c67564o4) {
        Intrinsics.checkNotNullParameter(lodgingPlaybackModel, "lodgingPlaybackModel");
        this.productSearchResultsError = universalStateError;
        this.isEmptySearchResults = z14;
        this.isPrivacyTrackingEnable = z15;
        this.showUSFTCLoadingScreen = z16;
        this.lodgingPlaybackModel = lodgingPlaybackModel;
        this.tripsChangeSaveItemState = c67564o4;
    }

    public /* synthetic */ UniversalPropertiesState(UniversalStateError universalStateError, boolean z14, boolean z15, boolean z16, LodgingPlaybackMode lodgingPlaybackMode, TripsChangeSaveItemState c67564o4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : universalStateError, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? false : z15, (i14 & 8) != 0 ? false : z16, (i14 & 16) != 0 ? new LodgingPlaybackMode.Collapsed(0L, 1, null) : lodgingPlaybackMode, (i14 & 32) != 0 ? null : c67564o4);
    }
}
