package mo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityValidationData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmo2/l;", "", "Ln10/a;", "locationField", "Lj10/f0;", "datePicker", "<init>", "(Ln10/a;Lj10/f0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln10/a;", "b", "()Ln10/a;", "Lj10/f0;", "()Lj10/f0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo2.l, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ActivityValidationData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField locationField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormDatePickerField datePicker;

    public ActivityValidationData(EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        this.locationField = egdsSearchFormLocationField;
        this.datePicker = egdsSearchFormDatePickerField;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsSearchFormDatePickerField getDatePicker() {
        return this.datePicker;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsSearchFormLocationField getLocationField() {
        return this.locationField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityValidationData)) {
            return false;
        }
        ActivityValidationData activityValidationData = (ActivityValidationData) other;
        return Intrinsics.m123810e(this.locationField, activityValidationData.locationField) && Intrinsics.m123810e(this.datePicker, activityValidationData.datePicker);
    }

    public int hashCode() {
        EgdsSearchFormLocationField egdsSearchFormLocationField = this.locationField;
        int iHashCode = (egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode()) * 31;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = this.datePicker;
        return iHashCode + (egdsSearchFormDatePickerField != null ? egdsSearchFormDatePickerField.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityValidationData(locationField=" + this.locationField + ", datePicker=" + this.datePicker + ")";
    }
}
