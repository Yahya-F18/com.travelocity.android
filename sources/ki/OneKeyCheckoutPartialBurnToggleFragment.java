package ki;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyCheckoutPartialBurnToggleFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001c \"BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001e\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b!\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b#\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b&\u0010-¨\u0006."}, m122960d2 = {"Lki/l;", "Lma/m0;", "", "checked", "", "checkedAccessibilityLabel", "checkedDescription", "Lki/l$a;", "checkedTitle", "Lki/l$b;", "inputField", "uncheckedAccessibilityLabel", "uncheckedDescription", "Lki/l$c;", "uncheckedTitle", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lki/l$a;Lki/l$b;Ljava/lang/String;Ljava/lang/String;Lki/l$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lki/l$a;", "()Lki/l$a;", "h", "Lki/l$b;", "()Lki/l$b;", "i", "j", "k", "Lki/l$c;", "()Lki/l$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ki.l, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class OneKeyCheckoutPartialBurnToggleFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean checked;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String checkedAccessibilityLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String checkedDescription;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final CheckedTitle checkedTitle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final InputField inputField;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String uncheckedAccessibilityLabel;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String uncheckedDescription;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final UncheckedTitle uncheckedTitle;

    /* compiled from: OneKeyCheckoutPartialBurnToggleFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lki/l$a;", "", "", "__typename", "Lki/f;", "eGDSSpannableText", "<init>", "(Ljava/lang/String;Lki/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lki/f;", "()Lki/f;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ki.l$a, reason: from toString */
    public static final /* data */ class CheckedTitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSpannableText eGDSSpannableText;

        public CheckedTitle(@NotNull String __typename, @NotNull EGDSSpannableText eGDSSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSpannableText, "eGDSSpannableText");
            this.__typename = __typename;
            this.eGDSSpannableText = eGDSSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSpannableText getEGDSSpannableText() {
            return this.eGDSSpannableText;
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
            if (!(other instanceof CheckedTitle)) {
                return false;
            }
            CheckedTitle checkedTitle = (CheckedTitle) other;
            return Intrinsics.m123810e(this.__typename, checkedTitle.__typename) && Intrinsics.m123810e(this.eGDSSpannableText, checkedTitle.eGDSSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckedTitle(__typename=" + this.__typename + ", eGDSSpannableText=" + this.eGDSSpannableText + ")";
        }
    }

    /* compiled from: OneKeyCheckoutPartialBurnToggleFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lki/l$b;", "", "", "__typename", "Lki/a;", "eGDSNumberInputField", "<init>", "(Ljava/lang/String;Lki/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lki/a;", "()Lki/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ki.l$b, reason: from toString */
    public static final /* data */ class InputField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSNumberInputField eGDSNumberInputField;

        public InputField(@NotNull String __typename, @NotNull EGDSNumberInputField eGDSNumberInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSNumberInputField, "eGDSNumberInputField");
            this.__typename = __typename;
            this.eGDSNumberInputField = eGDSNumberInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSNumberInputField getEGDSNumberInputField() {
            return this.eGDSNumberInputField;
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
            if (!(other instanceof InputField)) {
                return false;
            }
            InputField inputField = (InputField) other;
            return Intrinsics.m123810e(this.__typename, inputField.__typename) && Intrinsics.m123810e(this.eGDSNumberInputField, inputField.eGDSNumberInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSNumberInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "InputField(__typename=" + this.__typename + ", eGDSNumberInputField=" + this.eGDSNumberInputField + ")";
        }
    }

    /* compiled from: OneKeyCheckoutPartialBurnToggleFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lki/l$c;", "", "", "__typename", "Lki/f;", "eGDSSpannableText", "<init>", "(Ljava/lang/String;Lki/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lki/f;", "()Lki/f;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ki.l$c, reason: from toString */
    public static final /* data */ class UncheckedTitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSpannableText eGDSSpannableText;

        public UncheckedTitle(@NotNull String __typename, @NotNull EGDSSpannableText eGDSSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSpannableText, "eGDSSpannableText");
            this.__typename = __typename;
            this.eGDSSpannableText = eGDSSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSpannableText getEGDSSpannableText() {
            return this.eGDSSpannableText;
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
            if (!(other instanceof UncheckedTitle)) {
                return false;
            }
            UncheckedTitle uncheckedTitle = (UncheckedTitle) other;
            return Intrinsics.m123810e(this.__typename, uncheckedTitle.__typename) && Intrinsics.m123810e(this.eGDSSpannableText, uncheckedTitle.eGDSSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "UncheckedTitle(__typename=" + this.__typename + ", eGDSSpannableText=" + this.eGDSSpannableText + ")";
        }
    }

    public OneKeyCheckoutPartialBurnToggleFragment(boolean z14, String str, String str2, @NotNull CheckedTitle checkedTitle, InputField inputField, String str3, String str4, @NotNull UncheckedTitle uncheckedTitle) {
        Intrinsics.checkNotNullParameter(checkedTitle, "checkedTitle");
        Intrinsics.checkNotNullParameter(uncheckedTitle, "uncheckedTitle");
        this.checked = z14;
        this.checkedAccessibilityLabel = str;
        this.checkedDescription = str2;
        this.checkedTitle = checkedTitle;
        this.inputField = inputField;
        this.uncheckedAccessibilityLabel = str3;
        this.uncheckedDescription = str4;
        this.uncheckedTitle = uncheckedTitle;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* renamed from: b, reason: from getter */
    public final String getCheckedAccessibilityLabel() {
        return this.checkedAccessibilityLabel;
    }

    /* renamed from: c, reason: from getter */
    public final String getCheckedDescription() {
        return this.checkedDescription;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final CheckedTitle getCheckedTitle() {
        return this.checkedTitle;
    }

    /* renamed from: e, reason: from getter */
    public final InputField getInputField() {
        return this.inputField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyCheckoutPartialBurnToggleFragment)) {
            return false;
        }
        OneKeyCheckoutPartialBurnToggleFragment oneKeyCheckoutPartialBurnToggleFragment = (OneKeyCheckoutPartialBurnToggleFragment) other;
        return this.checked == oneKeyCheckoutPartialBurnToggleFragment.checked && Intrinsics.m123810e(this.checkedAccessibilityLabel, oneKeyCheckoutPartialBurnToggleFragment.checkedAccessibilityLabel) && Intrinsics.m123810e(this.checkedDescription, oneKeyCheckoutPartialBurnToggleFragment.checkedDescription) && Intrinsics.m123810e(this.checkedTitle, oneKeyCheckoutPartialBurnToggleFragment.checkedTitle) && Intrinsics.m123810e(this.inputField, oneKeyCheckoutPartialBurnToggleFragment.inputField) && Intrinsics.m123810e(this.uncheckedAccessibilityLabel, oneKeyCheckoutPartialBurnToggleFragment.uncheckedAccessibilityLabel) && Intrinsics.m123810e(this.uncheckedDescription, oneKeyCheckoutPartialBurnToggleFragment.uncheckedDescription) && Intrinsics.m123810e(this.uncheckedTitle, oneKeyCheckoutPartialBurnToggleFragment.uncheckedTitle);
    }

    /* renamed from: f, reason: from getter */
    public final String getUncheckedAccessibilityLabel() {
        return this.uncheckedAccessibilityLabel;
    }

    /* renamed from: g, reason: from getter */
    public final String getUncheckedDescription() {
        return this.uncheckedDescription;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final UncheckedTitle getUncheckedTitle() {
        return this.uncheckedTitle;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.checked) * 31;
        String str = this.checkedAccessibilityLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.checkedDescription;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.checkedTitle.hashCode()) * 31;
        InputField inputField = this.inputField;
        int iHashCode4 = (iHashCode3 + (inputField == null ? 0 : inputField.hashCode())) * 31;
        String str3 = this.uncheckedAccessibilityLabel;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.uncheckedDescription;
        return ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.uncheckedTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OneKeyCheckoutPartialBurnToggleFragment(checked=" + this.checked + ", checkedAccessibilityLabel=" + this.checkedAccessibilityLabel + ", checkedDescription=" + this.checkedDescription + ", checkedTitle=" + this.checkedTitle + ", inputField=" + this.inputField + ", uncheckedAccessibilityLabel=" + this.uncheckedAccessibilityLabel + ", uncheckedDescription=" + this.uncheckedDescription + ", uncheckedTitle=" + this.uncheckedTitle + ")";
    }
}
