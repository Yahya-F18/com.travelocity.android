package ki;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSInputValidationFragment;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;

/* compiled from: EGDSNumberInputField.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001:\u0003%')B\u009f\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b#\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b(\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b*\u0010-R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b+\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010-R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b.\u00103R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b/\u00106R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b&\u00109R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b0\u0010<R\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b4\u0010?R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b@\u0010$\u001a\u0004\b7\u0010\u001bR\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010$\u001a\u0004\b:\u0010\u001b¨\u0006B"}, m122960d2 = {"Lki/a;", "Lma/m0;", "", "egdsElementId", "errorMessage", "instructions", PillElement.JSON_PROPERTY_LABEL, "", "max", "min", "placeholder", "step", "", "readOnly", "required", "Lki/a$a;", "leftIcon", "Lki/a$b;", "rightIcon", "", "Lki/a$c;", "validations", "value", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;ZLjava/lang/Boolean;Lki/a$a;Lki/a$b;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "Ljava/lang/Double;", "()Ljava/lang/Double;", "i", "j", "k", "l", "Z", "()Z", "m", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "n", "Lki/a$a;", "()Lki/a$a;", "o", "Lki/a$b;", "()Lki/a$b;", "p", "Ljava/util/List;", "()Ljava/util/List;", "q", "r", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ki.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EGDSNumberInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String instructions;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Double max;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Double min;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Double step;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Boolean required;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final LeftIcon leftIcon;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final RightIcon rightIcon;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final String value;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: EGDSNumberInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lki/a$a;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ki.a$a, reason: from toString */
    public static final /* data */ class LeftIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public LeftIcon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            if (!(other instanceof LeftIcon)) {
                return false;
            }
            LeftIcon leftIcon = (LeftIcon) other;
            return Intrinsics.m123810e(this.__typename, leftIcon.__typename) && Intrinsics.m123810e(this.iconFragment, leftIcon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeftIcon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: EGDSNumberInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lki/a$b;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ki.a$b, reason: from toString */
    public static final /* data */ class RightIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public RightIcon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            if (!(other instanceof RightIcon)) {
                return false;
            }
            RightIcon rightIcon = (RightIcon) other;
            return Intrinsics.m123810e(this.__typename, rightIcon.__typename) && Intrinsics.m123810e(this.iconFragment, rightIcon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "RightIcon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: EGDSNumberInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lki/a$c;", "", "", "__typename", "Ll10/o;", "eGDSInputValidationFragment", "<init>", "(Ljava/lang/String;Ll10/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/o;", "()Ll10/o;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ki.a$c, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSInputValidationFragment eGDSInputValidationFragment;

        public Validation(@NotNull String __typename, @NotNull EGDSInputValidationFragment eGDSInputValidationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSInputValidationFragment, "eGDSInputValidationFragment");
            this.__typename = __typename;
            this.eGDSInputValidationFragment = eGDSInputValidationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSInputValidationFragment getEGDSInputValidationFragment() {
            return this.eGDSInputValidationFragment;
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
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.eGDSInputValidationFragment, validation.eGDSInputValidationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSInputValidationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", eGDSInputValidationFragment=" + this.eGDSInputValidationFragment + ")";
        }
    }

    public EGDSNumberInputField(String str, String str2, String str3, String str4, Double d14, Double d15, String str5, Double d16, boolean z14, Boolean bool, LeftIcon leftIcon, RightIcon rightIcon, List<Validation> list, String str6, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.egdsElementId = str;
        this.errorMessage = str2;
        this.instructions = str3;
        this.label = str4;
        this.max = d14;
        this.min = d15;
        this.placeholder = str5;
        this.step = d16;
        this.readOnly = z14;
        this.required = bool;
        this.leftIcon = leftIcon;
        this.rightIcon = rightIcon;
        this.validations = list;
        this.value = str6;
        this.__typename = __typename;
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
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: e, reason: from getter */
    public final LeftIcon getLeftIcon() {
        return this.leftIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSNumberInputField)) {
            return false;
        }
        EGDSNumberInputField eGDSNumberInputField = (EGDSNumberInputField) other;
        return Intrinsics.m123810e(this.egdsElementId, eGDSNumberInputField.egdsElementId) && Intrinsics.m123810e(this.errorMessage, eGDSNumberInputField.errorMessage) && Intrinsics.m123810e(this.instructions, eGDSNumberInputField.instructions) && Intrinsics.m123810e(this.label, eGDSNumberInputField.label) && Intrinsics.m123810e(this.max, eGDSNumberInputField.max) && Intrinsics.m123810e(this.min, eGDSNumberInputField.min) && Intrinsics.m123810e(this.placeholder, eGDSNumberInputField.placeholder) && Intrinsics.m123810e(this.step, eGDSNumberInputField.step) && this.readOnly == eGDSNumberInputField.readOnly && Intrinsics.m123810e(this.required, eGDSNumberInputField.required) && Intrinsics.m123810e(this.leftIcon, eGDSNumberInputField.leftIcon) && Intrinsics.m123810e(this.rightIcon, eGDSNumberInputField.rightIcon) && Intrinsics.m123810e(this.validations, eGDSNumberInputField.validations) && Intrinsics.m123810e(this.value, eGDSNumberInputField.value) && Intrinsics.m123810e(this.__typename, eGDSNumberInputField.__typename);
    }

    /* renamed from: f, reason: from getter */
    public final Double getMax() {
        return this.max;
    }

    /* renamed from: g, reason: from getter */
    public final Double getMin() {
        return this.min;
    }

    /* renamed from: h, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public int hashCode() {
        String str = this.egdsElementId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.instructions;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.label;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d14 = this.max;
        int iHashCode5 = (iHashCode4 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.min;
        int iHashCode6 = (iHashCode5 + (d15 == null ? 0 : d15.hashCode())) * 31;
        String str5 = this.placeholder;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d16 = this.step;
        int iHashCode8 = (((iHashCode7 + (d16 == null ? 0 : d16.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31;
        Boolean bool = this.required;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        LeftIcon leftIcon = this.leftIcon;
        int iHashCode10 = (iHashCode9 + (leftIcon == null ? 0 : leftIcon.hashCode())) * 31;
        RightIcon rightIcon = this.rightIcon;
        int iHashCode11 = (iHashCode10 + (rightIcon == null ? 0 : rightIcon.hashCode())) * 31;
        List<Validation> list = this.validations;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.value;
        return ((iHashCode12 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* renamed from: j, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    /* renamed from: k, reason: from getter */
    public final RightIcon getRightIcon() {
        return this.rightIcon;
    }

    /* renamed from: l, reason: from getter */
    public final Double getStep() {
        return this.step;
    }

    /* renamed from: m */
    public final List<Validation> m121567m() {
        return this.validations;
    }

    /* renamed from: n, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "EGDSNumberInputField(egdsElementId=" + this.egdsElementId + ", errorMessage=" + this.errorMessage + ", instructions=" + this.instructions + ", label=" + this.label + ", max=" + this.max + ", min=" + this.min + ", placeholder=" + this.placeholder + ", step=" + this.step + ", readOnly=" + this.readOnly + ", required=" + this.required + ", leftIcon=" + this.leftIcon + ", rightIcon=" + this.rightIcon + ", validations=" + this.validations + ", value=" + this.value + ", __typename=" + this.__typename + ")";
    }
}
