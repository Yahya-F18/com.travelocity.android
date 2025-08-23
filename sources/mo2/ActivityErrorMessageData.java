package mo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityValidationData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lmo2/a;", "", "Ln10/a;", "location", "Lj10/f0;", "datePicker", "Lmo2/b;", "activityErrorType", "<init>", "(Ln10/a;Lj10/f0;Lmo2/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln10/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln10/a;", "b", "Lj10/f0;", "()Lj10/f0;", "Lmo2/b;", "()Lmo2/b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ActivityErrorMessageData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField location;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormDatePickerField datePicker;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EnumC52669b activityErrorType;

    public ActivityErrorMessageData(EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EnumC52669b enumC52669b) {
        this.location = egdsSearchFormLocationField;
        this.datePicker = egdsSearchFormDatePickerField;
        this.activityErrorType = enumC52669b;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC52669b getActivityErrorType() {
        return this.activityErrorType;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsSearchFormDatePickerField getDatePicker() {
        return this.datePicker;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsSearchFormLocationField getLocation() {
        return this.location;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityErrorMessageData)) {
            return false;
        }
        ActivityErrorMessageData activityErrorMessageData = (ActivityErrorMessageData) other;
        return Intrinsics.m123810e(this.location, activityErrorMessageData.location) && Intrinsics.m123810e(this.datePicker, activityErrorMessageData.datePicker) && this.activityErrorType == activityErrorMessageData.activityErrorType;
    }

    public int hashCode() {
        EgdsSearchFormLocationField egdsSearchFormLocationField = this.location;
        int iHashCode = (egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode()) * 31;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = this.datePicker;
        int iHashCode2 = (iHashCode + (egdsSearchFormDatePickerField == null ? 0 : egdsSearchFormDatePickerField.hashCode())) * 31;
        EnumC52669b enumC52669b = this.activityErrorType;
        return iHashCode2 + (enumC52669b != null ? enumC52669b.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityErrorMessageData(location=" + this.location + ", datePicker=" + this.datePicker + ", activityErrorType=" + this.activityErrorType + ")";
    }
}
