package ge;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ie.EgdsInputValidation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsTextAreaInputField.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001:\u0003')+B\u0095\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b!\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b%\u0010/R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b*\u00102R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b(\u00102R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b,\u0010\u001aR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b-\u00107R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b0\u0010$R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b3\u0010:R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b;\u0010&\u001a\u0004\b5\u0010\u001aR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b4\u0010>¨\u0006?"}, m122960d2 = {"Lge/f9;", "Lma/m0;", "", "isDisabled", "", "egdsElementId", "errorMessage", "instructions", PillElement.JSON_PROPERTY_LABEL, "Lge/f9$a;", "leftIcon", "", "minRows", "maxRows", "placeholder", "readOnly", "required", "Lge/f9$b;", "rightIcon", "value", "", "Lge/f9$c;", "validations", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lge/f9$a;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Boolean;Lge/f9$b;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/Boolean;", "n", "()Ljava/lang/Boolean;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "i", "Lge/f9$a;", "()Lge/f9$a;", "j", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "k", "l", "m", "Z", "()Z", "o", "Lge/f9$b;", "()Lge/f9$b;", "p", "q", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.f9, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsTextAreaInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean isDisabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String instructions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final LeftIcon leftIcon;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer minRows;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Integer maxRows;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Boolean required;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final RightIcon rightIcon;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final String value;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* compiled from: EgdsTextAreaInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/f9$a;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.f9$a, reason: from toString */
    public static final /* data */ class LeftIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public LeftIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            return Intrinsics.m123810e(this.__typename, leftIcon.__typename) && Intrinsics.m123810e(this.icon, leftIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeftIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: EgdsTextAreaInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/f9$b;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.f9$b, reason: from toString */
    public static final /* data */ class RightIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public RightIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            return Intrinsics.m123810e(this.__typename, rightIcon.__typename) && Intrinsics.m123810e(this.icon, rightIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "RightIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: EgdsTextAreaInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/f9$c;", "", "", "__typename", "Lie/g;", "egdsInputValidation", "<init>", "(Ljava/lang/String;Lie/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/g;", "()Lie/g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.f9$c, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsInputValidation egdsInputValidation;

        public Validation(@NotNull String __typename, @NotNull EgdsInputValidation egdsInputValidation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsInputValidation, "egdsInputValidation");
            this.__typename = __typename;
            this.egdsInputValidation = egdsInputValidation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsInputValidation getEgdsInputValidation() {
            return this.egdsInputValidation;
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
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.egdsInputValidation, validation.egdsInputValidation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsInputValidation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", egdsInputValidation=" + this.egdsInputValidation + ")";
        }
    }

    public EgdsTextAreaInputField(Boolean bool, String str, String str2, String str3, @NotNull String label, LeftIcon leftIcon, Integer num, Integer num2, String str4, boolean z14, Boolean bool2, RightIcon rightIcon, String str5, List<Validation> list) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.isDisabled = bool;
        this.egdsElementId = str;
        this.errorMessage = str2;
        this.instructions = str3;
        this.label = label;
        this.leftIcon = leftIcon;
        this.minRows = num;
        this.maxRows = num2;
        this.placeholder = str4;
        this.readOnly = z14;
        this.required = bool2;
        this.rightIcon = rightIcon;
        this.value = str5;
        this.validations = list;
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

    @NotNull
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
        if (!(other instanceof EgdsTextAreaInputField)) {
            return false;
        }
        EgdsTextAreaInputField egdsTextAreaInputField = (EgdsTextAreaInputField) other;
        return Intrinsics.m123810e(this.isDisabled, egdsTextAreaInputField.isDisabled) && Intrinsics.m123810e(this.egdsElementId, egdsTextAreaInputField.egdsElementId) && Intrinsics.m123810e(this.errorMessage, egdsTextAreaInputField.errorMessage) && Intrinsics.m123810e(this.instructions, egdsTextAreaInputField.instructions) && Intrinsics.m123810e(this.label, egdsTextAreaInputField.label) && Intrinsics.m123810e(this.leftIcon, egdsTextAreaInputField.leftIcon) && Intrinsics.m123810e(this.minRows, egdsTextAreaInputField.minRows) && Intrinsics.m123810e(this.maxRows, egdsTextAreaInputField.maxRows) && Intrinsics.m123810e(this.placeholder, egdsTextAreaInputField.placeholder) && this.readOnly == egdsTextAreaInputField.readOnly && Intrinsics.m123810e(this.required, egdsTextAreaInputField.required) && Intrinsics.m123810e(this.rightIcon, egdsTextAreaInputField.rightIcon) && Intrinsics.m123810e(this.value, egdsTextAreaInputField.value) && Intrinsics.m123810e(this.validations, egdsTextAreaInputField.validations);
    }

    /* renamed from: f, reason: from getter */
    public final Integer getMaxRows() {
        return this.maxRows;
    }

    /* renamed from: g, reason: from getter */
    public final Integer getMinRows() {
        return this.minRows;
    }

    /* renamed from: h, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public int hashCode() {
        Boolean bool = this.isDisabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.egdsElementId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.instructions;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.label.hashCode()) * 31;
        LeftIcon leftIcon = this.leftIcon;
        int iHashCode5 = (iHashCode4 + (leftIcon == null ? 0 : leftIcon.hashCode())) * 31;
        Integer num = this.minRows;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxRows;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.placeholder;
        int iHashCode8 = (((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31;
        Boolean bool2 = this.required;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        RightIcon rightIcon = this.rightIcon;
        int iHashCode10 = (iHashCode9 + (rightIcon == null ? 0 : rightIcon.hashCode())) * 31;
        String str5 = this.value;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<Validation> list = this.validations;
        return iHashCode11 + (list != null ? list.hashCode() : 0);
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

    /* renamed from: l */
    public final List<Validation> m87594l() {
        return this.validations;
    }

    /* renamed from: m, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: n, reason: from getter */
    public final Boolean getIsDisabled() {
        return this.isDisabled;
    }

    @NotNull
    public String toString() {
        return "EgdsTextAreaInputField(isDisabled=" + this.isDisabled + ", egdsElementId=" + this.egdsElementId + ", errorMessage=" + this.errorMessage + ", instructions=" + this.instructions + ", label=" + this.label + ", leftIcon=" + this.leftIcon + ", minRows=" + this.minRows + ", maxRows=" + this.maxRows + ", placeholder=" + this.placeholder + ", readOnly=" + this.readOnly + ", required=" + this.required + ", rightIcon=" + this.rightIcon + ", value=" + this.value + ", validations=" + this.validations + ")";
    }
}
