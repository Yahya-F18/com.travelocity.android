package il1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingStepperData.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0013\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lil1/b;", "", "", "initialValue", "", PillElement.JSON_PROPERTY_LABEL, "description", "increaseAccessibilityText", "decreaseAccessibilityText", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getInitialValue", "setInitialValue", "(I)V", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: il1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingStepperData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int initialValue;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String increaseAccessibilityText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String decreaseAccessibilityText;

    public BookingServicingStepperData(int i14, @NotNull String label, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.initialValue = i14;
        this.label = label;
        this.description = str;
        this.increaseAccessibilityText = str2;
        this.decreaseAccessibilityText = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getDecreaseAccessibilityText() {
        return this.decreaseAccessibilityText;
    }

    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: c, reason: from getter */
    public final String getIncreaseAccessibilityText() {
        return this.increaseAccessibilityText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingStepperData)) {
            return false;
        }
        BookingServicingStepperData bookingServicingStepperData = (BookingServicingStepperData) other;
        return this.initialValue == bookingServicingStepperData.initialValue && Intrinsics.m123810e(this.label, bookingServicingStepperData.label) && Intrinsics.m123810e(this.description, bookingServicingStepperData.description) && Intrinsics.m123810e(this.increaseAccessibilityText, bookingServicingStepperData.increaseAccessibilityText) && Intrinsics.m123810e(this.decreaseAccessibilityText, bookingServicingStepperData.decreaseAccessibilityText);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.initialValue) * 31) + this.label.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.increaseAccessibilityText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.decreaseAccessibilityText;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingStepperData(initialValue=" + this.initialValue + ", label=" + this.label + ", description=" + this.description + ", increaseAccessibilityText=" + this.increaseAccessibilityText + ", decreaseAccessibilityText=" + this.decreaseAccessibilityText + ")";
    }
}
