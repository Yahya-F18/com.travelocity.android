package com.expedia.cars.search;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006!"}, m122960d2 = {"Lcom/expedia/cars/search/FieldErrors;", "", "pickupLocationError", "", "pickupDateError", "pickupTimeError", "dropOffDateError", "dropOffTimeError", "dropOffLocationError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPickupLocationError", "()Ljava/lang/String;", "getPickupDateError", "getPickupTimeError", "getDropOffDateError", "getDropOffTimeError", "getDropOffLocationError", GrowthMobileProviderImpl.MESSAGE, "getMessage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FieldErrors {
    public static final int $stable = 0;
    private final String dropOffDateError;
    private final String dropOffLocationError;
    private final String dropOffTimeError;
    private final String message;
    private final String pickupDateError;
    private final String pickupLocationError;
    private final String pickupTimeError;

    public FieldErrors() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ FieldErrors copy$default(FieldErrors fieldErrors, String str, String str2, String str3, String str4, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = fieldErrors.pickupLocationError;
        }
        if ((i14 & 2) != 0) {
            str2 = fieldErrors.pickupDateError;
        }
        if ((i14 & 4) != 0) {
            str3 = fieldErrors.pickupTimeError;
        }
        if ((i14 & 8) != 0) {
            str4 = fieldErrors.dropOffDateError;
        }
        if ((i14 & 16) != 0) {
            str5 = fieldErrors.dropOffTimeError;
        }
        if ((i14 & 32) != 0) {
            str6 = fieldErrors.dropOffLocationError;
        }
        String str7 = str5;
        String str8 = str6;
        return fieldErrors.copy(str, str2, str3, str4, str7, str8);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPickupLocationError() {
        return this.pickupLocationError;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPickupDateError() {
        return this.pickupDateError;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPickupTimeError() {
        return this.pickupTimeError;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDropOffDateError() {
        return this.dropOffDateError;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDropOffTimeError() {
        return this.dropOffTimeError;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDropOffLocationError() {
        return this.dropOffLocationError;
    }

    @NotNull
    public final FieldErrors copy(String pickupLocationError, String pickupDateError, String pickupTimeError, String dropOffDateError, String dropOffTimeError, String dropOffLocationError) {
        return new FieldErrors(pickupLocationError, pickupDateError, pickupTimeError, dropOffDateError, dropOffTimeError, dropOffLocationError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FieldErrors)) {
            return false;
        }
        FieldErrors fieldErrors = (FieldErrors) other;
        return Intrinsics.m123810e(this.pickupLocationError, fieldErrors.pickupLocationError) && Intrinsics.m123810e(this.pickupDateError, fieldErrors.pickupDateError) && Intrinsics.m123810e(this.pickupTimeError, fieldErrors.pickupTimeError) && Intrinsics.m123810e(this.dropOffDateError, fieldErrors.dropOffDateError) && Intrinsics.m123810e(this.dropOffTimeError, fieldErrors.dropOffTimeError) && Intrinsics.m123810e(this.dropOffLocationError, fieldErrors.dropOffLocationError);
    }

    public final String getDropOffDateError() {
        return this.dropOffDateError;
    }

    public final String getDropOffLocationError() {
        return this.dropOffLocationError;
    }

    public final String getDropOffTimeError() {
        return this.dropOffTimeError;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getPickupDateError() {
        return this.pickupDateError;
    }

    public final String getPickupLocationError() {
        return this.pickupLocationError;
    }

    public final String getPickupTimeError() {
        return this.pickupTimeError;
    }

    public int hashCode() {
        String str = this.pickupLocationError;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pickupDateError;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pickupTimeError;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dropOffDateError;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dropOffTimeError;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dropOffLocationError;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FieldErrors(pickupLocationError=" + this.pickupLocationError + ", pickupDateError=" + this.pickupDateError + ", pickupTimeError=" + this.pickupTimeError + ", dropOffDateError=" + this.dropOffDateError + ", dropOffTimeError=" + this.dropOffTimeError + ", dropOffLocationError=" + this.dropOffLocationError + ")";
    }

    public FieldErrors(String str, String str2, String str3, String str4, String str5, String str6) {
        this.pickupLocationError = str;
        this.pickupDateError = str2;
        this.pickupTimeError = str3;
        this.dropOffDateError = str4;
        this.dropOffTimeError = str5;
        this.dropOffLocationError = str6;
        this.message = str == null ? str3 == null ? str2 == null ? str4 == null ? str5 == null ? str6 : str5 : str4 : str2 : str3 : str;
    }

    public /* synthetic */ FieldErrors(String str, String str2, String str3, String str4, String str5, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6);
    }
}
