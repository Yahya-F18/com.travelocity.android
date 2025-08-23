package ln2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EgdsSearchFormTravelersField;

/* compiled from: ProductTravelerSelectorUiState.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJP\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lln2/b;", "", "", "addButtonFocusRequest", "errorFocusRequest", "shouldShowDialog", "Lln2/c;", "validationErrorSummary", "Lq10/s;", "roomSelectorState", "Lq10/k1;", "travelerSelectorState", "<init>", "(ZZZLln2/c;Lq10/s;Lq10/k1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZZLln2/c;Lq10/s;Lq10/k1;)Lln2/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "d", PhoneLaunchActivity.TAG, "Lln2/c;", "h", "()Lln2/c;", "e", "Lq10/s;", "()Lq10/s;", "Lq10/k1;", "g", "()Lq10/k1;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ln2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductTravelerSelectorUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean addButtonFocusRequest;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean errorFocusRequest;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean shouldShowDialog;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TravelerValidationError validationErrorSummary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EGDSRoomsTravelerSelectorFragment roomSelectorState;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormTravelersField travelerSelectorState;

    public ProductTravelerSelectorUiState() {
        this(false, false, false, null, null, null, 63, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ProductTravelerSelectorUiState m139872b(ProductTravelerSelectorUiState productTravelerSelectorUiState, boolean z14, boolean z15, boolean z16, TravelerValidationError travelerValidationError, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, EgdsSearchFormTravelersField egdsSearchFormTravelersField, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = productTravelerSelectorUiState.addButtonFocusRequest;
        }
        if ((i14 & 2) != 0) {
            z15 = productTravelerSelectorUiState.errorFocusRequest;
        }
        if ((i14 & 4) != 0) {
            z16 = productTravelerSelectorUiState.shouldShowDialog;
        }
        if ((i14 & 8) != 0) {
            travelerValidationError = productTravelerSelectorUiState.validationErrorSummary;
        }
        if ((i14 & 16) != 0) {
            eGDSRoomsTravelerSelectorFragment = productTravelerSelectorUiState.roomSelectorState;
        }
        if ((i14 & 32) != 0) {
            egdsSearchFormTravelersField = productTravelerSelectorUiState.travelerSelectorState;
        }
        EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment2 = eGDSRoomsTravelerSelectorFragment;
        EgdsSearchFormTravelersField egdsSearchFormTravelersField2 = egdsSearchFormTravelersField;
        return productTravelerSelectorUiState.m139873a(z14, z15, z16, travelerValidationError, eGDSRoomsTravelerSelectorFragment2, egdsSearchFormTravelersField2);
    }

    @NotNull
    /* renamed from: a */
    public final ProductTravelerSelectorUiState m139873a(boolean addButtonFocusRequest, boolean errorFocusRequest, boolean shouldShowDialog, @NotNull TravelerValidationError validationErrorSummary, EGDSRoomsTravelerSelectorFragment roomSelectorState, EgdsSearchFormTravelersField travelerSelectorState) {
        Intrinsics.checkNotNullParameter(validationErrorSummary, "validationErrorSummary");
        return new ProductTravelerSelectorUiState(addButtonFocusRequest, errorFocusRequest, shouldShowDialog, validationErrorSummary, roomSelectorState, travelerSelectorState);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getAddButtonFocusRequest() {
        return this.addButtonFocusRequest;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getErrorFocusRequest() {
        return this.errorFocusRequest;
    }

    /* renamed from: e, reason: from getter */
    public final EGDSRoomsTravelerSelectorFragment getRoomSelectorState() {
        return this.roomSelectorState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductTravelerSelectorUiState)) {
            return false;
        }
        ProductTravelerSelectorUiState productTravelerSelectorUiState = (ProductTravelerSelectorUiState) other;
        return this.addButtonFocusRequest == productTravelerSelectorUiState.addButtonFocusRequest && this.errorFocusRequest == productTravelerSelectorUiState.errorFocusRequest && this.shouldShowDialog == productTravelerSelectorUiState.shouldShowDialog && Intrinsics.m123810e(this.validationErrorSummary, productTravelerSelectorUiState.validationErrorSummary) && Intrinsics.m123810e(this.roomSelectorState, productTravelerSelectorUiState.roomSelectorState) && Intrinsics.m123810e(this.travelerSelectorState, productTravelerSelectorUiState.travelerSelectorState);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getShouldShowDialog() {
        return this.shouldShowDialog;
    }

    /* renamed from: g, reason: from getter */
    public final EgdsSearchFormTravelersField getTravelerSelectorState() {
        return this.travelerSelectorState;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final TravelerValidationError getValidationErrorSummary() {
        return this.validationErrorSummary;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.addButtonFocusRequest) * 31) + Boolean.hashCode(this.errorFocusRequest)) * 31) + Boolean.hashCode(this.shouldShowDialog)) * 31) + this.validationErrorSummary.hashCode()) * 31;
        EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment = this.roomSelectorState;
        int iHashCode2 = (iHashCode + (eGDSRoomsTravelerSelectorFragment == null ? 0 : eGDSRoomsTravelerSelectorFragment.hashCode())) * 31;
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.travelerSelectorState;
        return iHashCode2 + (egdsSearchFormTravelersField != null ? egdsSearchFormTravelersField.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductTravelerSelectorUiState(addButtonFocusRequest=" + this.addButtonFocusRequest + ", errorFocusRequest=" + this.errorFocusRequest + ", shouldShowDialog=" + this.shouldShowDialog + ", validationErrorSummary=" + this.validationErrorSummary + ", roomSelectorState=" + this.roomSelectorState + ", travelerSelectorState=" + this.travelerSelectorState + ")";
    }

    public ProductTravelerSelectorUiState(boolean z14, boolean z15, boolean z16, @NotNull TravelerValidationError validationErrorSummary, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        Intrinsics.checkNotNullParameter(validationErrorSummary, "validationErrorSummary");
        this.addButtonFocusRequest = z14;
        this.errorFocusRequest = z15;
        this.shouldShowDialog = z16;
        this.validationErrorSummary = validationErrorSummary;
        this.roomSelectorState = eGDSRoomsTravelerSelectorFragment;
        this.travelerSelectorState = egdsSearchFormTravelersField;
    }

    public /* synthetic */ ProductTravelerSelectorUiState(boolean z14, boolean z15, boolean z16, TravelerValidationError travelerValidationError, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, EgdsSearchFormTravelersField egdsSearchFormTravelersField, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16, (i14 & 8) != 0 ? new TravelerValidationError(false, null, null, 7, null) : travelerValidationError, (i14 & 16) != 0 ? null : eGDSRoomsTravelerSelectorFragment, (i14 & 32) != 0 ? null : egdsSearchFormTravelersField);
    }
}
