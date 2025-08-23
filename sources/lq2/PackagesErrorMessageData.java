package lq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchFormLocationsFieldFragment;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesValidationData.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\u001e\u0010!R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b\u001a\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b'\u0010&R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010\u0012¨\u0006*"}, m122960d2 = {"Llq2/h;", "", "Llq2/i;", "packagesErrorType", "Ln10/a;", "originLocation", "destinationLocation", "", "Ll10/j0$d;", "locationsValidation", "Lj10/f0;", "datePicker", "partialStayDatePicker", "", "partialStayOutsideOfTripError", "<init>", "(Llq2/i;Ln10/a;Ln10/a;Ljava/util/List;Lj10/f0;Lj10/f0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq2/i;", "e", "()Llq2/i;", "b", "Ln10/a;", "d", "()Ln10/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Lj10/f0;", "()Lj10/f0;", PhoneLaunchActivity.TAG, "g", "Ljava/lang/String;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PackagesErrorMessageData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EnumC45076i packagesErrorType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField originLocation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField destinationLocation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSSearchFormLocationsFieldFragment.Validation> locationsValidation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormDatePickerField datePicker;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormDatePickerField partialStayDatePicker;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String partialStayOutsideOfTripError;

    public PackagesErrorMessageData(EnumC45076i enumC45076i, EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormLocationField egdsSearchFormLocationField2, @NotNull List<EGDSSearchFormLocationsFieldFragment.Validation> locationsValidation, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField2, String str) {
        Intrinsics.checkNotNullParameter(locationsValidation, "locationsValidation");
        this.packagesErrorType = enumC45076i;
        this.originLocation = egdsSearchFormLocationField;
        this.destinationLocation = egdsSearchFormLocationField2;
        this.locationsValidation = locationsValidation;
        this.datePicker = egdsSearchFormDatePickerField;
        this.partialStayDatePicker = egdsSearchFormDatePickerField2;
        this.partialStayOutsideOfTripError = str;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsSearchFormDatePickerField getDatePicker() {
        return this.datePicker;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsSearchFormLocationField getDestinationLocation() {
        return this.destinationLocation;
    }

    @NotNull
    /* renamed from: c */
    public final List<EGDSSearchFormLocationsFieldFragment.Validation> m142215c() {
        return this.locationsValidation;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsSearchFormLocationField getOriginLocation() {
        return this.originLocation;
    }

    /* renamed from: e, reason: from getter */
    public final EnumC45076i getPackagesErrorType() {
        return this.packagesErrorType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesErrorMessageData)) {
            return false;
        }
        PackagesErrorMessageData packagesErrorMessageData = (PackagesErrorMessageData) other;
        return this.packagesErrorType == packagesErrorMessageData.packagesErrorType && Intrinsics.m123810e(this.originLocation, packagesErrorMessageData.originLocation) && Intrinsics.m123810e(this.destinationLocation, packagesErrorMessageData.destinationLocation) && Intrinsics.m123810e(this.locationsValidation, packagesErrorMessageData.locationsValidation) && Intrinsics.m123810e(this.datePicker, packagesErrorMessageData.datePicker) && Intrinsics.m123810e(this.partialStayDatePicker, packagesErrorMessageData.partialStayDatePicker) && Intrinsics.m123810e(this.partialStayOutsideOfTripError, packagesErrorMessageData.partialStayOutsideOfTripError);
    }

    /* renamed from: f, reason: from getter */
    public final EgdsSearchFormDatePickerField getPartialStayDatePicker() {
        return this.partialStayDatePicker;
    }

    /* renamed from: g, reason: from getter */
    public final String getPartialStayOutsideOfTripError() {
        return this.partialStayOutsideOfTripError;
    }

    public int hashCode() {
        EnumC45076i enumC45076i = this.packagesErrorType;
        int iHashCode = (enumC45076i == null ? 0 : enumC45076i.hashCode()) * 31;
        EgdsSearchFormLocationField egdsSearchFormLocationField = this.originLocation;
        int iHashCode2 = (iHashCode + (egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode())) * 31;
        EgdsSearchFormLocationField egdsSearchFormLocationField2 = this.destinationLocation;
        int iHashCode3 = (((iHashCode2 + (egdsSearchFormLocationField2 == null ? 0 : egdsSearchFormLocationField2.hashCode())) * 31) + this.locationsValidation.hashCode()) * 31;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = this.datePicker;
        int iHashCode4 = (iHashCode3 + (egdsSearchFormDatePickerField == null ? 0 : egdsSearchFormDatePickerField.hashCode())) * 31;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField2 = this.partialStayDatePicker;
        int iHashCode5 = (iHashCode4 + (egdsSearchFormDatePickerField2 == null ? 0 : egdsSearchFormDatePickerField2.hashCode())) * 31;
        String str = this.partialStayOutsideOfTripError;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackagesErrorMessageData(packagesErrorType=" + this.packagesErrorType + ", originLocation=" + this.originLocation + ", destinationLocation=" + this.destinationLocation + ", locationsValidation=" + this.locationsValidation + ", datePicker=" + this.datePicker + ", partialStayDatePicker=" + this.partialStayDatePicker + ", partialStayOutsideOfTripError=" + this.partialStayOutsideOfTripError + ")";
    }
}
