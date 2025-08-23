package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCustomLinkForm.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001e\"&\u001c BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001c\u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b \u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b$\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b(\u0010\u0013¨\u00061"}, m122960d2 = {"Lkc/v9;", "Lma/m0;", "Lkc/v9$a;", "cancelButton", "", "Lkc/v9$b;", "customValidationRules", "Lkc/v9$c;", "includeDates", "Lkc/v9$d;", "pageHandle", "Lkc/v9$e;", "saveButton", "", "serviceFailureError", "title", "<init>", "(Lkc/v9$a;Ljava/util/List;Lkc/v9$c;Lkc/v9$d;Lkc/v9$e;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkc/v9$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/v9$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lkc/v9$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/v9$c;", "g", "Lkc/v9$d;", "()Lkc/v9$d;", "h", "Lkc/v9$e;", "()Lkc/v9$e;", "i", "Ljava/lang/String;", "j", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.v9, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesCustomLinkForm implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CancelButton cancelButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CustomValidationRule> customValidationRules;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final IncludeDates includeDates;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final PageHandle pageHandle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final SaveButton saveButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String serviceFailureError;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String title;

    /* compiled from: AffiliatesCustomLinkForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/v9$a;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.v9$a, reason: from toString */
    public static final /* data */ class CancelButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButton affiliatesButton;

        public CancelButton(@NotNull String __typename, @NotNull AffiliatesButton affiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButton, "affiliatesButton");
            this.__typename = __typename;
            this.affiliatesButton = affiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButton getAffiliatesButton() {
            return this.affiliatesButton;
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
            if (!(other instanceof CancelButton)) {
                return false;
            }
            CancelButton cancelButton = (CancelButton) other;
            return Intrinsics.m123810e(this.__typename, cancelButton.__typename) && Intrinsics.m123810e(this.affiliatesButton, cancelButton.affiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CancelButton(__typename=" + this.__typename + ", affiliatesButton=" + this.affiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesCustomLinkForm.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lkc/v9$b;", "", "", "errorMessage", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.v9$b, reason: from toString */
    public static final /* data */ class CustomValidationRule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String errorMessage;

        public CustomValidationRule(@NotNull String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomValidationRule) && Intrinsics.m123810e(this.errorMessage, ((CustomValidationRule) other).errorMessage);
        }

        public int hashCode() {
            return this.errorMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "CustomValidationRule(errorMessage=" + this.errorMessage + ")";
        }
    }

    /* compiled from: AffiliatesCustomLinkForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/v9$c;", "", "", "__typename", "Lkc/v3;", "affiliatesCheckbox", "<init>", "(Ljava/lang/String;Lkc/v3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/v3;", "()Lkc/v3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.v9$c, reason: from toString */
    public static final /* data */ class IncludeDates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCheckbox affiliatesCheckbox;

        public IncludeDates(@NotNull String __typename, @NotNull AffiliatesCheckbox affiliatesCheckbox) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCheckbox, "affiliatesCheckbox");
            this.__typename = __typename;
            this.affiliatesCheckbox = affiliatesCheckbox;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCheckbox getAffiliatesCheckbox() {
            return this.affiliatesCheckbox;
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
            if (!(other instanceof IncludeDates)) {
                return false;
            }
            IncludeDates includeDates = (IncludeDates) other;
            return Intrinsics.m123810e(this.__typename, includeDates.__typename) && Intrinsics.m123810e(this.affiliatesCheckbox, includeDates.affiliatesCheckbox);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCheckbox.hashCode();
        }

        @NotNull
        public String toString() {
            return "IncludeDates(__typename=" + this.__typename + ", affiliatesCheckbox=" + this.affiliatesCheckbox + ")";
        }
    }

    /* compiled from: AffiliatesCustomLinkForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/v9$d;", "", "", "__typename", "Lkc/vs;", "affiliatesTextInputField", "<init>", "(Ljava/lang/String;Lkc/vs;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/vs;", "()Lkc/vs;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.v9$d, reason: from toString */
    public static final /* data */ class PageHandle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTextInputField affiliatesTextInputField;

        public PageHandle(@NotNull String __typename, @NotNull AffiliatesTextInputField affiliatesTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTextInputField, "affiliatesTextInputField");
            this.__typename = __typename;
            this.affiliatesTextInputField = affiliatesTextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTextInputField getAffiliatesTextInputField() {
            return this.affiliatesTextInputField;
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
            if (!(other instanceof PageHandle)) {
                return false;
            }
            PageHandle pageHandle = (PageHandle) other;
            return Intrinsics.m123810e(this.__typename, pageHandle.__typename) && Intrinsics.m123810e(this.affiliatesTextInputField, pageHandle.affiliatesTextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "PageHandle(__typename=" + this.__typename + ", affiliatesTextInputField=" + this.affiliatesTextInputField + ")";
        }
    }

    /* compiled from: AffiliatesCustomLinkForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/v9$e;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.v9$e, reason: from toString */
    public static final /* data */ class SaveButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButton affiliatesButton;

        public SaveButton(@NotNull String __typename, @NotNull AffiliatesButton affiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButton, "affiliatesButton");
            this.__typename = __typename;
            this.affiliatesButton = affiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButton getAffiliatesButton() {
            return this.affiliatesButton;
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
            if (!(other instanceof SaveButton)) {
                return false;
            }
            SaveButton saveButton = (SaveButton) other;
            return Intrinsics.m123810e(this.__typename, saveButton.__typename) && Intrinsics.m123810e(this.affiliatesButton, saveButton.affiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaveButton(__typename=" + this.__typename + ", affiliatesButton=" + this.affiliatesButton + ")";
        }
    }

    public AffiliatesCustomLinkForm(@NotNull CancelButton cancelButton, @NotNull List<CustomValidationRule> customValidationRules, IncludeDates includeDates, @NotNull PageHandle pageHandle, @NotNull SaveButton saveButton, String str, String str2) {
        Intrinsics.checkNotNullParameter(cancelButton, "cancelButton");
        Intrinsics.checkNotNullParameter(customValidationRules, "customValidationRules");
        Intrinsics.checkNotNullParameter(pageHandle, "pageHandle");
        Intrinsics.checkNotNullParameter(saveButton, "saveButton");
        this.cancelButton = cancelButton;
        this.customValidationRules = customValidationRules;
        this.includeDates = includeDates;
        this.pageHandle = pageHandle;
        this.saveButton = saveButton;
        this.serviceFailureError = str;
        this.title = str2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CancelButton getCancelButton() {
        return this.cancelButton;
    }

    @NotNull
    /* renamed from: b */
    public final List<CustomValidationRule> m119606b() {
        return this.customValidationRules;
    }

    /* renamed from: c, reason: from getter */
    public final IncludeDates getIncludeDates() {
        return this.includeDates;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PageHandle getPageHandle() {
        return this.pageHandle;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SaveButton getSaveButton() {
        return this.saveButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCustomLinkForm)) {
            return false;
        }
        AffiliatesCustomLinkForm affiliatesCustomLinkForm = (AffiliatesCustomLinkForm) other;
        return Intrinsics.m123810e(this.cancelButton, affiliatesCustomLinkForm.cancelButton) && Intrinsics.m123810e(this.customValidationRules, affiliatesCustomLinkForm.customValidationRules) && Intrinsics.m123810e(this.includeDates, affiliatesCustomLinkForm.includeDates) && Intrinsics.m123810e(this.pageHandle, affiliatesCustomLinkForm.pageHandle) && Intrinsics.m123810e(this.saveButton, affiliatesCustomLinkForm.saveButton) && Intrinsics.m123810e(this.serviceFailureError, affiliatesCustomLinkForm.serviceFailureError) && Intrinsics.m123810e(this.title, affiliatesCustomLinkForm.title);
    }

    /* renamed from: f, reason: from getter */
    public final String getServiceFailureError() {
        return this.serviceFailureError;
    }

    /* renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.cancelButton.hashCode() * 31) + this.customValidationRules.hashCode()) * 31;
        IncludeDates includeDates = this.includeDates;
        int iHashCode2 = (((((iHashCode + (includeDates == null ? 0 : includeDates.hashCode())) * 31) + this.pageHandle.hashCode()) * 31) + this.saveButton.hashCode()) * 31;
        String str = this.serviceFailureError;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AffiliatesCustomLinkForm(cancelButton=" + this.cancelButton + ", customValidationRules=" + this.customValidationRules + ", includeDates=" + this.includeDates + ", pageHandle=" + this.pageHandle + ", saveButton=" + this.saveButton + ", serviceFailureError=" + this.serviceFailureError + ", title=" + this.title + ")";
    }
}
