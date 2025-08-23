package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationFormModule.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001d#Be\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b\"\u0010\u0013R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b$\u0010!R\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b(\u0010'¨\u0006,"}, m122960d2 = {"Lre/pl;", "Lma/m0;", "", "description", "", "Lre/pl$a;", "inputFields", "heading", "", "isRequired", "moduleId", "parentId", "title", "Lre/pl$b;", "visibilityConditions", "visible", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "b", "g", "Z", "i", "()Z", "h", "j", "k", "l", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.pl, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardApplicationFormModule implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InputField> inputFields;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isRequired;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String moduleId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String parentId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<VisibilityCondition> visibilityConditions;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean visible;

    /* compiled from: CreditCardApplicationFormModule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/pl$a;", "", "", "__typename", "Lre/vl;", "creditCardApplicationFormModuleInput", "<init>", "(Ljava/lang/String;Lre/vl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/vl;", "()Lre/vl;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.pl$a, reason: from toString */
    public static final /* data */ class InputField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardApplicationFormModuleInput creditCardApplicationFormModuleInput;

        public InputField(@NotNull String __typename, @NotNull CreditCardApplicationFormModuleInput creditCardApplicationFormModuleInput) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardApplicationFormModuleInput, "creditCardApplicationFormModuleInput");
            this.__typename = __typename;
            this.creditCardApplicationFormModuleInput = creditCardApplicationFormModuleInput;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationFormModuleInput getCreditCardApplicationFormModuleInput() {
            return this.creditCardApplicationFormModuleInput;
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
            return Intrinsics.m123810e(this.__typename, inputField.__typename) && Intrinsics.m123810e(this.creditCardApplicationFormModuleInput, inputField.creditCardApplicationFormModuleInput);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardApplicationFormModuleInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "InputField(__typename=" + this.__typename + ", creditCardApplicationFormModuleInput=" + this.creditCardApplicationFormModuleInput + ")";
        }
    }

    /* compiled from: CreditCardApplicationFormModule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/pl$b;", "", "", "__typename", "Lre/uq;", "creditCardVisibleConditions", "<init>", "(Ljava/lang/String;Lre/uq;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/uq;", "()Lre/uq;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.pl$b, reason: from toString */
    public static final /* data */ class VisibilityCondition {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardVisibleConditions creditCardVisibleConditions;

        public VisibilityCondition(@NotNull String __typename, @NotNull CreditCardVisibleConditions creditCardVisibleConditions) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardVisibleConditions, "creditCardVisibleConditions");
            this.__typename = __typename;
            this.creditCardVisibleConditions = creditCardVisibleConditions;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardVisibleConditions getCreditCardVisibleConditions() {
            return this.creditCardVisibleConditions;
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
            if (!(other instanceof VisibilityCondition)) {
                return false;
            }
            VisibilityCondition visibilityCondition = (VisibilityCondition) other;
            return Intrinsics.m123810e(this.__typename, visibilityCondition.__typename) && Intrinsics.m123810e(this.creditCardVisibleConditions, visibilityCondition.creditCardVisibleConditions);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardVisibleConditions.hashCode();
        }

        @NotNull
        public String toString() {
            return "VisibilityCondition(__typename=" + this.__typename + ", creditCardVisibleConditions=" + this.creditCardVisibleConditions + ")";
        }
    }

    public CreditCardApplicationFormModule(String str, @NotNull List<InputField> inputFields, String str2, boolean z14, @NotNull String moduleId, String str3, String str4, List<VisibilityCondition> list, boolean z15) {
        Intrinsics.checkNotNullParameter(inputFields, "inputFields");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        this.description = str;
        this.inputFields = inputFields;
        this.heading = str2;
        this.isRequired = z14;
        this.moduleId = moduleId;
        this.parentId = str3;
        this.title = str4;
        this.visibilityConditions = list;
        this.visible = z15;
    }

    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: c */
    public final List<InputField> m202350c() {
        return this.inputFields;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getModuleId() {
        return this.moduleId;
    }

    /* renamed from: e, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationFormModule)) {
            return false;
        }
        CreditCardApplicationFormModule creditCardApplicationFormModule = (CreditCardApplicationFormModule) other;
        return Intrinsics.m123810e(this.description, creditCardApplicationFormModule.description) && Intrinsics.m123810e(this.inputFields, creditCardApplicationFormModule.inputFields) && Intrinsics.m123810e(this.heading, creditCardApplicationFormModule.heading) && this.isRequired == creditCardApplicationFormModule.isRequired && Intrinsics.m123810e(this.moduleId, creditCardApplicationFormModule.moduleId) && Intrinsics.m123810e(this.parentId, creditCardApplicationFormModule.parentId) && Intrinsics.m123810e(this.title, creditCardApplicationFormModule.title) && Intrinsics.m123810e(this.visibilityConditions, creditCardApplicationFormModule.visibilityConditions) && this.visible == creditCardApplicationFormModule.visible;
    }

    /* renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: g */
    public final List<VisibilityCondition> m202354g() {
        return this.visibilityConditions;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.inputFields.hashCode()) * 31;
        String str2 = this.heading;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isRequired)) * 31) + this.moduleId.hashCode()) * 31;
        String str3 = this.parentId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<VisibilityCondition> list = this.visibilityConditions;
        return ((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.visible);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationFormModule(description=" + this.description + ", inputFields=" + this.inputFields + ", heading=" + this.heading + ", isRequired=" + this.isRequired + ", moduleId=" + this.moduleId + ", parentId=" + this.parentId + ", title=" + this.title + ", visibilityConditions=" + this.visibilityConditions + ", visible=" + this.visible + ")";
    }
}
