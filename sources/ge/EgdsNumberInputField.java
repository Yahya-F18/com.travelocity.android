package ge;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsNumberInputField.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b\u0017\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b\u001a\u0010\u000f¨\u0006&"}, m122960d2 = {"Lge/w5;", "Lma/m0;", "", "errorMessage", PillElement.JSON_PROPERTY_LABEL, "value", "", "required", "", "max", "min", "placeholder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "g", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "h", "Ljava/lang/Double;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Double;", "i", "j", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.w5, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsNumberInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String value;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Boolean required;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Double max;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Double min;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String placeholder;

    public EgdsNumberInputField(String str, String str2, String str3, Boolean bool, Double d14, Double d15, String str4) {
        this.errorMessage = str;
        this.label = str2;
        this.value = str3;
        this.required = bool;
        this.max = d14;
        this.min = d15;
        this.placeholder = str4;
    }

    /* renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: c, reason: from getter */
    public final Double getMax() {
        return this.max;
    }

    /* renamed from: d, reason: from getter */
    public final Double getMin() {
        return this.min;
    }

    /* renamed from: e, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsNumberInputField)) {
            return false;
        }
        EgdsNumberInputField egdsNumberInputField = (EgdsNumberInputField) other;
        return Intrinsics.m123810e(this.errorMessage, egdsNumberInputField.errorMessage) && Intrinsics.m123810e(this.label, egdsNumberInputField.label) && Intrinsics.m123810e(this.value, egdsNumberInputField.value) && Intrinsics.m123810e(this.required, egdsNumberInputField.required) && Intrinsics.m123810e(this.max, egdsNumberInputField.max) && Intrinsics.m123810e(this.min, egdsNumberInputField.min) && Intrinsics.m123810e(this.placeholder, egdsNumberInputField.placeholder);
    }

    /* renamed from: f, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    /* renamed from: g, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.errorMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.label;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.value;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.required;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d14 = this.max;
        int iHashCode5 = (iHashCode4 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.min;
        int iHashCode6 = (iHashCode5 + (d15 == null ? 0 : d15.hashCode())) * 31;
        String str4 = this.placeholder;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsNumberInputField(errorMessage=" + this.errorMessage + ", label=" + this.label + ", value=" + this.value + ", required=" + this.required + ", max=" + this.max + ", min=" + this.min + ", placeholder=" + this.placeholder + ")";
    }
}
