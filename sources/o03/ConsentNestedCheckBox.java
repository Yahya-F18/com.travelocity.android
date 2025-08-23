package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConsentNestedCheckBox.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001b\u001f\"B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 ¨\u0006#"}, m122960d2 = {"Lo03/w;", "Lma/m0;", "", "__typename", "Lo03/w$a;", "selectAllCheckbox", "", "Lo03/w$b;", "subCheckboxes", "Lo03/w$c;", "validationRules", "<init>", "(Ljava/lang/String;Lo03/w$a;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lo03/w$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lo03/w$a;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "b", "()Ljava/util/List;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.w, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ConsentNestedCheckBox implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectAllCheckbox selectAllCheckbox;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SubCheckbox> subCheckboxes;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<ValidationRule> validationRules;

    /* compiled from: ConsentNestedCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/w$a;", "", "", "__typename", "Lo03/i;", "checkBox", "<init>", "(Ljava/lang/String;Lo03/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/i;", "()Lo03/i;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.w$a, reason: from toString */
    public static final /* data */ class SelectAllCheckbox {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CheckBox checkBox;

        public SelectAllCheckbox(@NotNull String __typename, @NotNull CheckBox checkBox) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(checkBox, "checkBox");
            this.__typename = __typename;
            this.checkBox = checkBox;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CheckBox getCheckBox() {
            return this.checkBox;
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
            if (!(other instanceof SelectAllCheckbox)) {
                return false;
            }
            SelectAllCheckbox selectAllCheckbox = (SelectAllCheckbox) other;
            return Intrinsics.m123810e(this.__typename, selectAllCheckbox.__typename) && Intrinsics.m123810e(this.checkBox, selectAllCheckbox.checkBox);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.checkBox.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectAllCheckbox(__typename=" + this.__typename + ", checkBox=" + this.checkBox + ")";
        }
    }

    /* compiled from: ConsentNestedCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/w$b;", "", "", "__typename", "Lo03/i;", "checkBox", "<init>", "(Ljava/lang/String;Lo03/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/i;", "()Lo03/i;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.w$b, reason: from toString */
    public static final /* data */ class SubCheckbox {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CheckBox checkBox;

        public SubCheckbox(@NotNull String __typename, @NotNull CheckBox checkBox) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(checkBox, "checkBox");
            this.__typename = __typename;
            this.checkBox = checkBox;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CheckBox getCheckBox() {
            return this.checkBox;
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
            if (!(other instanceof SubCheckbox)) {
                return false;
            }
            SubCheckbox subCheckbox = (SubCheckbox) other;
            return Intrinsics.m123810e(this.__typename, subCheckbox.__typename) && Intrinsics.m123810e(this.checkBox, subCheckbox.checkBox);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.checkBox.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubCheckbox(__typename=" + this.__typename + ", checkBox=" + this.checkBox + ")";
        }
    }

    /* compiled from: ConsentNestedCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/w$c;", "", "", "__typename", "Lo03/r8;", "requiredInputValidation", "<init>", "(Ljava/lang/String;Lo03/r8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/r8;", "()Lo03/r8;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.w$c, reason: from toString */
    public static final /* data */ class ValidationRule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final RequiredInputValidation requiredInputValidation;

        public ValidationRule(@NotNull String __typename, RequiredInputValidation requiredInputValidation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.requiredInputValidation = requiredInputValidation;
        }

        /* renamed from: a, reason: from getter */
        public final RequiredInputValidation getRequiredInputValidation() {
            return this.requiredInputValidation;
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
            if (!(other instanceof ValidationRule)) {
                return false;
            }
            ValidationRule validationRule = (ValidationRule) other;
            return Intrinsics.m123810e(this.__typename, validationRule.__typename) && Intrinsics.m123810e(this.requiredInputValidation, validationRule.requiredInputValidation);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            RequiredInputValidation requiredInputValidation = this.requiredInputValidation;
            return iHashCode + (requiredInputValidation == null ? 0 : requiredInputValidation.hashCode());
        }

        @NotNull
        public String toString() {
            return "ValidationRule(__typename=" + this.__typename + ", requiredInputValidation=" + this.requiredInputValidation + ")";
        }
    }

    public ConsentNestedCheckBox(@NotNull String __typename, @NotNull SelectAllCheckbox selectAllCheckbox, @NotNull List<SubCheckbox> subCheckboxes, List<ValidationRule> list) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(selectAllCheckbox, "selectAllCheckbox");
        Intrinsics.checkNotNullParameter(subCheckboxes, "subCheckboxes");
        this.__typename = __typename;
        this.selectAllCheckbox = selectAllCheckbox;
        this.subCheckboxes = subCheckboxes;
        this.validationRules = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SelectAllCheckbox getSelectAllCheckbox() {
        return this.selectAllCheckbox;
    }

    @NotNull
    /* renamed from: b */
    public final List<SubCheckbox> m177014b() {
        return this.subCheckboxes;
    }

    /* renamed from: c */
    public final List<ValidationRule> m177015c() {
        return this.validationRules;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentNestedCheckBox)) {
            return false;
        }
        ConsentNestedCheckBox consentNestedCheckBox = (ConsentNestedCheckBox) other;
        return Intrinsics.m123810e(this.__typename, consentNestedCheckBox.__typename) && Intrinsics.m123810e(this.selectAllCheckbox, consentNestedCheckBox.selectAllCheckbox) && Intrinsics.m123810e(this.subCheckboxes, consentNestedCheckBox.subCheckboxes) && Intrinsics.m123810e(this.validationRules, consentNestedCheckBox.validationRules);
    }

    public int hashCode() {
        int iHashCode = ((((this.__typename.hashCode() * 31) + this.selectAllCheckbox.hashCode()) * 31) + this.subCheckboxes.hashCode()) * 31;
        List<ValidationRule> list = this.validationRules;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "ConsentNestedCheckBox(__typename=" + this.__typename + ", selectAllCheckbox=" + this.selectAllCheckbox + ", subCheckboxes=" + this.subCheckboxes + ", validationRules=" + this.validationRules + ")";
    }
}
