package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PasswordStrengthInput.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0004(*$\u0019B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u0019\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0010R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u0010¨\u0006+"}, m122960d2 = {"Lo03/y7;", "Lma/m0;", "Lo03/y7$c;", "passwordInput", "Lo03/y7$d;", "progressBar", "Lo03/y7$b;", "includeValidationsList", "Lo03/y7$a;", "excludeValidationsList", "", "defaultAccessibilityMessage", "errorAccessibilityMessage", "<init>", "(Lo03/y7$c;Lo03/y7$d;Lo03/y7$b;Lo03/y7$a;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lo03/y7$c;", "e", "()Lo03/y7$c;", "Lo03/y7$d;", PhoneLaunchActivity.TAG, "()Lo03/y7$d;", "Lo03/y7$b;", "()Lo03/y7$b;", "g", "Lo03/y7$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lo03/y7$a;", "h", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "b", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.y7, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PasswordStrengthInput implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PasswordInput passwordInput;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProgressBar progressBar;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final IncludeValidationsList includeValidationsList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExcludeValidationsList excludeValidationsList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String defaultAccessibilityMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String errorAccessibilityMessage;

    /* compiled from: PasswordStrengthInput.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/y7$a;", "", "", "__typename", "Lo03/cb;", "validationsListItems", "<init>", "(Ljava/lang/String;Lo03/cb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/cb;", "()Lo03/cb;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.y7$a, reason: from toString */
    public static final /* data */ class ExcludeValidationsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ValidationsListItems validationsListItems;

        public ExcludeValidationsList(@NotNull String __typename, @NotNull ValidationsListItems validationsListItems) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(validationsListItems, "validationsListItems");
            this.__typename = __typename;
            this.validationsListItems = validationsListItems;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ValidationsListItems getValidationsListItems() {
            return this.validationsListItems;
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
            if (!(other instanceof ExcludeValidationsList)) {
                return false;
            }
            ExcludeValidationsList excludeValidationsList = (ExcludeValidationsList) other;
            return Intrinsics.m123810e(this.__typename, excludeValidationsList.__typename) && Intrinsics.m123810e(this.validationsListItems, excludeValidationsList.validationsListItems);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.validationsListItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExcludeValidationsList(__typename=" + this.__typename + ", validationsListItems=" + this.validationsListItems + ")";
        }
    }

    /* compiled from: PasswordStrengthInput.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/y7$b;", "", "", "__typename", "Lo03/cb;", "validationsListItems", "<init>", "(Ljava/lang/String;Lo03/cb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/cb;", "()Lo03/cb;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.y7$b, reason: from toString */
    public static final /* data */ class IncludeValidationsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ValidationsListItems validationsListItems;

        public IncludeValidationsList(@NotNull String __typename, @NotNull ValidationsListItems validationsListItems) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(validationsListItems, "validationsListItems");
            this.__typename = __typename;
            this.validationsListItems = validationsListItems;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ValidationsListItems getValidationsListItems() {
            return this.validationsListItems;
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
            if (!(other instanceof IncludeValidationsList)) {
                return false;
            }
            IncludeValidationsList includeValidationsList = (IncludeValidationsList) other;
            return Intrinsics.m123810e(this.__typename, includeValidationsList.__typename) && Intrinsics.m123810e(this.validationsListItems, includeValidationsList.validationsListItems);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.validationsListItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "IncludeValidationsList(__typename=" + this.__typename + ", validationsListItems=" + this.validationsListItems + ")";
        }
    }

    /* compiled from: PasswordStrengthInput.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/y7$c;", "", "", "__typename", "Lo03/v7;", "passwordInput", "<init>", "(Ljava/lang/String;Lo03/v7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/v7;", "()Lo03/v7;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.y7$c, reason: from toString */
    public static final /* data */ class PasswordInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final o03.PasswordInput passwordInput;

        public PasswordInput(@NotNull String __typename, @NotNull o03.PasswordInput passwordInput) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(passwordInput, "passwordInput");
            this.__typename = __typename;
            this.passwordInput = passwordInput;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final o03.PasswordInput getPasswordInput() {
            return this.passwordInput;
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
            if (!(other instanceof PasswordInput)) {
                return false;
            }
            PasswordInput passwordInput = (PasswordInput) other;
            return Intrinsics.m123810e(this.__typename, passwordInput.__typename) && Intrinsics.m123810e(this.passwordInput, passwordInput.passwordInput);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.passwordInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "PasswordInput(__typename=" + this.__typename + ", passwordInput=" + this.passwordInput + ")";
        }
    }

    /* compiled from: PasswordStrengthInput.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/y7$d;", "", "", "__typename", "Lo03/k8;", "progressBarField", "<init>", "(Ljava/lang/String;Lo03/k8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/k8;", "()Lo03/k8;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.y7$d, reason: from toString */
    public static final /* data */ class ProgressBar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProgressBarField progressBarField;

        public ProgressBar(@NotNull String __typename, @NotNull ProgressBarField progressBarField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(progressBarField, "progressBarField");
            this.__typename = __typename;
            this.progressBarField = progressBarField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProgressBarField getProgressBarField() {
            return this.progressBarField;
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
            if (!(other instanceof ProgressBar)) {
                return false;
            }
            ProgressBar progressBar = (ProgressBar) other;
            return Intrinsics.m123810e(this.__typename, progressBar.__typename) && Intrinsics.m123810e(this.progressBarField, progressBar.progressBarField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.progressBarField.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProgressBar(__typename=" + this.__typename + ", progressBarField=" + this.progressBarField + ")";
        }
    }

    public PasswordStrengthInput(@NotNull PasswordInput passwordInput, @NotNull ProgressBar progressBar, @NotNull IncludeValidationsList includeValidationsList, @NotNull ExcludeValidationsList excludeValidationsList, String str, String str2) {
        Intrinsics.checkNotNullParameter(passwordInput, "passwordInput");
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        Intrinsics.checkNotNullParameter(includeValidationsList, "includeValidationsList");
        Intrinsics.checkNotNullParameter(excludeValidationsList, "excludeValidationsList");
        this.passwordInput = passwordInput;
        this.progressBar = progressBar;
        this.includeValidationsList = includeValidationsList;
        this.excludeValidationsList = excludeValidationsList;
        this.defaultAccessibilityMessage = str;
        this.errorAccessibilityMessage = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getDefaultAccessibilityMessage() {
        return this.defaultAccessibilityMessage;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorAccessibilityMessage() {
        return this.errorAccessibilityMessage;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ExcludeValidationsList getExcludeValidationsList() {
        return this.excludeValidationsList;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final IncludeValidationsList getIncludeValidationsList() {
        return this.includeValidationsList;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final PasswordInput getPasswordInput() {
        return this.passwordInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PasswordStrengthInput)) {
            return false;
        }
        PasswordStrengthInput passwordStrengthInput = (PasswordStrengthInput) other;
        return Intrinsics.m123810e(this.passwordInput, passwordStrengthInput.passwordInput) && Intrinsics.m123810e(this.progressBar, passwordStrengthInput.progressBar) && Intrinsics.m123810e(this.includeValidationsList, passwordStrengthInput.includeValidationsList) && Intrinsics.m123810e(this.excludeValidationsList, passwordStrengthInput.excludeValidationsList) && Intrinsics.m123810e(this.defaultAccessibilityMessage, passwordStrengthInput.defaultAccessibilityMessage) && Intrinsics.m123810e(this.errorAccessibilityMessage, passwordStrengthInput.errorAccessibilityMessage);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }

    public int hashCode() {
        int iHashCode = ((((((this.passwordInput.hashCode() * 31) + this.progressBar.hashCode()) * 31) + this.includeValidationsList.hashCode()) * 31) + this.excludeValidationsList.hashCode()) * 31;
        String str = this.defaultAccessibilityMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorAccessibilityMessage;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PasswordStrengthInput(passwordInput=" + this.passwordInput + ", progressBar=" + this.progressBar + ", includeValidationsList=" + this.includeValidationsList + ", excludeValidationsList=" + this.excludeValidationsList + ", defaultAccessibilityMessage=" + this.defaultAccessibilityMessage + ", errorAccessibilityMessage=" + this.errorAccessibilityMessage + ")";
    }
}
