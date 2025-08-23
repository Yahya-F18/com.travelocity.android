package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsNumberInputField.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001e\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b!\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b#\u0010\u0016R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b%\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b*\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b'\u0010)R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b+\u00102R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b,\u0010\u0016¨\u00064"}, m122960d2 = {"Lo03/j0;", "Lma/m0;", "", "__typename", "egdsElementId", "errorMessage", "instructions", "", "max", "min", "placeholder", "", "readOnly", "stringLabelNullable", "step", "", "Lo03/j0$a;", "validations", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "l", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Ljava/lang/Double;", "()Ljava/lang/Double;", "i", "j", "k", "Z", "()Z", "m", "n", "Ljava/util/List;", "()Ljava/util/List;", "o", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.j0, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EgdsNumberInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String instructions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Double max;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Double min;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String stringLabelNullable;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Double step;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final String value;

    /* compiled from: EgdsNumberInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/j0$a;", "", "", "__typename", "Lo03/ab;", "validations", "<init>", "(Ljava/lang/String;Lo03/ab;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/ab;", "()Lo03/ab;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.j0$a, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Validations validations;

        public Validation(@NotNull String __typename, @NotNull Validations validations) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(validations, "validations");
            this.__typename = __typename;
            this.validations = validations;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Validations getValidations() {
            return this.validations;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.validations, validation.validations);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.validations.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", validations=" + this.validations + ")";
        }
    }

    public EgdsNumberInputField(@NotNull String __typename, String str, String str2, String str3, Double d14, Double d15, String str4, boolean z14, String str5, Double d16, List<Validation> list, String str6) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsElementId = str;
        this.errorMessage = str2;
        this.instructions = str3;
        this.max = d14;
        this.min = d15;
        this.placeholder = str4;
        this.readOnly = z14;
        this.stringLabelNullable = str5;
        this.step = d16;
        this.validations = list;
        this.value = str6;
    }

    /* renamed from: a, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: c, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    /* renamed from: d, reason: from getter */
    public final Double getMax() {
        return this.max;
    }

    /* renamed from: e, reason: from getter */
    public final Double getMin() {
        return this.min;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsNumberInputField)) {
            return false;
        }
        EgdsNumberInputField egdsNumberInputField = (EgdsNumberInputField) other;
        return Intrinsics.m123810e(this.__typename, egdsNumberInputField.__typename) && Intrinsics.m123810e(this.egdsElementId, egdsNumberInputField.egdsElementId) && Intrinsics.m123810e(this.errorMessage, egdsNumberInputField.errorMessage) && Intrinsics.m123810e(this.instructions, egdsNumberInputField.instructions) && Intrinsics.m123810e(this.max, egdsNumberInputField.max) && Intrinsics.m123810e(this.min, egdsNumberInputField.min) && Intrinsics.m123810e(this.placeholder, egdsNumberInputField.placeholder) && this.readOnly == egdsNumberInputField.readOnly && Intrinsics.m123810e(this.stringLabelNullable, egdsNumberInputField.stringLabelNullable) && Intrinsics.m123810e(this.step, egdsNumberInputField.step) && Intrinsics.m123810e(this.validations, egdsNumberInputField.validations) && Intrinsics.m123810e(this.value, egdsNumberInputField.value);
    }

    /* renamed from: f, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* renamed from: h, reason: from getter */
    public final Double getStep() {
        return this.step;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.egdsElementId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.instructions;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d14 = this.max;
        int iHashCode5 = (iHashCode4 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.min;
        int iHashCode6 = (iHashCode5 + (d15 == null ? 0 : d15.hashCode())) * 31;
        String str4 = this.placeholder;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31;
        String str5 = this.stringLabelNullable;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d16 = this.step;
        int iHashCode9 = (iHashCode8 + (d16 == null ? 0 : d16.hashCode())) * 31;
        List<Validation> list = this.validations;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.value;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getStringLabelNullable() {
        return this.stringLabelNullable;
    }

    /* renamed from: j */
    public final List<Validation> m176523j() {
        return this.validations;
    }

    /* renamed from: k, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "EgdsNumberInputField(__typename=" + this.__typename + ", egdsElementId=" + this.egdsElementId + ", errorMessage=" + this.errorMessage + ", instructions=" + this.instructions + ", max=" + this.max + ", min=" + this.min + ", placeholder=" + this.placeholder + ", readOnly=" + this.readOnly + ", stringLabelNullable=" + this.stringLabelNullable + ", step=" + this.step + ", validations=" + this.validations + ", value=" + this.value + ")";
    }
}
