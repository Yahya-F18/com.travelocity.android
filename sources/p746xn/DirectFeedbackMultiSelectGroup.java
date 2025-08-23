package p746xn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsCheckBox;
import ge.EgdsPill;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.sg0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DirectFeedbackMultiSelectGroup.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0010)BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\\\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b!\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b%\u0010\u0013¨\u0006*"}, m122960d2 = {"Lxn/a;", "Lma/m0;", "", "groupName", "", "Lxn/a$a;", "multiSelectOptions", "Lxn/a$b;", "multiSelectOptionsAsPills", "Lmd0/sg0;", "multiSelectStyle", "", "required", "selected", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lmd0/sg0;Ljava/lang/Boolean;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lmd0/sg0;Ljava/lang/Boolean;Ljava/lang/String;)Lxn/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "g", "Lmd0/sg0;", "()Lmd0/sg0;", "h", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "i", "b", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xn.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DirectFeedbackMultiSelectGroup implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String groupName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<MultiSelectOption> multiSelectOptions;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<MultiSelectOptionsAsPill> multiSelectOptionsAsPills;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final sg0 multiSelectStyle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Boolean required;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String selected;

    /* compiled from: DirectFeedbackMultiSelectGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxn/a$a;", "", "", "__typename", "Lge/g2;", "egdsCheckBox", "<init>", "(Ljava/lang/String;Lge/g2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g2;", "()Lge/g2;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn.a$a, reason: from toString */
    public static final /* data */ class MultiSelectOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCheckBox egdsCheckBox;

        public MultiSelectOption(@NotNull String __typename, @NotNull EgdsCheckBox egdsCheckBox) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCheckBox, "egdsCheckBox");
            this.__typename = __typename;
            this.egdsCheckBox = egdsCheckBox;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCheckBox getEgdsCheckBox() {
            return this.egdsCheckBox;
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
            if (!(other instanceof MultiSelectOption)) {
                return false;
            }
            MultiSelectOption multiSelectOption = (MultiSelectOption) other;
            return Intrinsics.m123810e(this.__typename, multiSelectOption.__typename) && Intrinsics.m123810e(this.egdsCheckBox, multiSelectOption.egdsCheckBox);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCheckBox.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiSelectOption(__typename=" + this.__typename + ", egdsCheckBox=" + this.egdsCheckBox + ")";
        }
    }

    /* compiled from: DirectFeedbackMultiSelectGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxn/a$b;", "", "", "__typename", "Lge/k6;", "egdsPill", "<init>", "(Ljava/lang/String;Lge/k6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/k6;", "()Lge/k6;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn.a$b, reason: from toString */
    public static final /* data */ class MultiSelectOptionsAsPill {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPill egdsPill;

        public MultiSelectOptionsAsPill(@NotNull String __typename, @NotNull EgdsPill egdsPill) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPill, "egdsPill");
            this.__typename = __typename;
            this.egdsPill = egdsPill;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPill getEgdsPill() {
            return this.egdsPill;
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
            if (!(other instanceof MultiSelectOptionsAsPill)) {
                return false;
            }
            MultiSelectOptionsAsPill multiSelectOptionsAsPill = (MultiSelectOptionsAsPill) other;
            return Intrinsics.m123810e(this.__typename, multiSelectOptionsAsPill.__typename) && Intrinsics.m123810e(this.egdsPill, multiSelectOptionsAsPill.egdsPill);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsPill.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiSelectOptionsAsPill(__typename=" + this.__typename + ", egdsPill=" + this.egdsPill + ")";
        }
    }

    public DirectFeedbackMultiSelectGroup(@NotNull String groupName, @NotNull List<MultiSelectOption> multiSelectOptions, @NotNull List<MultiSelectOptionsAsPill> multiSelectOptionsAsPills, @NotNull sg0 multiSelectStyle, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(multiSelectOptions, "multiSelectOptions");
        Intrinsics.checkNotNullParameter(multiSelectOptionsAsPills, "multiSelectOptionsAsPills");
        Intrinsics.checkNotNullParameter(multiSelectStyle, "multiSelectStyle");
        this.groupName = groupName;
        this.multiSelectOptions = multiSelectOptions;
        this.multiSelectOptionsAsPills = multiSelectOptionsAsPills;
        this.multiSelectStyle = multiSelectStyle;
        this.required = bool;
        this.selected = str;
    }

    /* renamed from: b */
    public static /* synthetic */ DirectFeedbackMultiSelectGroup m262981b(DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup, String str, List list, List list2, sg0 sg0Var, Boolean bool, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = directFeedbackMultiSelectGroup.groupName;
        }
        if ((i14 & 2) != 0) {
            list = directFeedbackMultiSelectGroup.multiSelectOptions;
        }
        if ((i14 & 4) != 0) {
            list2 = directFeedbackMultiSelectGroup.multiSelectOptionsAsPills;
        }
        if ((i14 & 8) != 0) {
            sg0Var = directFeedbackMultiSelectGroup.multiSelectStyle;
        }
        if ((i14 & 16) != 0) {
            bool = directFeedbackMultiSelectGroup.required;
        }
        if ((i14 & 32) != 0) {
            str2 = directFeedbackMultiSelectGroup.selected;
        }
        Boolean bool2 = bool;
        String str3 = str2;
        return directFeedbackMultiSelectGroup.m262982a(str, list, list2, sg0Var, bool2, str3);
    }

    @NotNull
    /* renamed from: a */
    public final DirectFeedbackMultiSelectGroup m262982a(@NotNull String groupName, @NotNull List<MultiSelectOption> multiSelectOptions, @NotNull List<MultiSelectOptionsAsPill> multiSelectOptionsAsPills, @NotNull sg0 multiSelectStyle, Boolean required, String selected) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(multiSelectOptions, "multiSelectOptions");
        Intrinsics.checkNotNullParameter(multiSelectOptionsAsPills, "multiSelectOptionsAsPills");
        Intrinsics.checkNotNullParameter(multiSelectStyle, "multiSelectStyle");
        return new DirectFeedbackMultiSelectGroup(groupName, multiSelectOptions, multiSelectOptionsAsPills, multiSelectStyle, required, selected);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    @NotNull
    /* renamed from: d */
    public final List<MultiSelectOption> m262984d() {
        return this.multiSelectOptions;
    }

    @NotNull
    /* renamed from: e */
    public final List<MultiSelectOptionsAsPill> m262985e() {
        return this.multiSelectOptionsAsPills;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectFeedbackMultiSelectGroup)) {
            return false;
        }
        DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup = (DirectFeedbackMultiSelectGroup) other;
        return Intrinsics.m123810e(this.groupName, directFeedbackMultiSelectGroup.groupName) && Intrinsics.m123810e(this.multiSelectOptions, directFeedbackMultiSelectGroup.multiSelectOptions) && Intrinsics.m123810e(this.multiSelectOptionsAsPills, directFeedbackMultiSelectGroup.multiSelectOptionsAsPills) && this.multiSelectStyle == directFeedbackMultiSelectGroup.multiSelectStyle && Intrinsics.m123810e(this.required, directFeedbackMultiSelectGroup.required) && Intrinsics.m123810e(this.selected, directFeedbackMultiSelectGroup.selected);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final sg0 getMultiSelectStyle() {
        return this.multiSelectStyle;
    }

    /* renamed from: g, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    /* renamed from: h, reason: from getter */
    public final String getSelected() {
        return this.selected;
    }

    public int hashCode() {
        int iHashCode = ((((((this.groupName.hashCode() * 31) + this.multiSelectOptions.hashCode()) * 31) + this.multiSelectOptionsAsPills.hashCode()) * 31) + this.multiSelectStyle.hashCode()) * 31;
        Boolean bool = this.required;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.selected;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DirectFeedbackMultiSelectGroup(groupName=" + this.groupName + ", multiSelectOptions=" + this.multiSelectOptions + ", multiSelectOptionsAsPills=" + this.multiSelectOptionsAsPills + ", multiSelectStyle=" + this.multiSelectStyle + ", required=" + this.required + ", selected=" + this.selected + ")";
    }
}
