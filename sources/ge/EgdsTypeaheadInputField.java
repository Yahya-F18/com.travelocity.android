package ge;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ie.EgdsInputValidation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.qr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsTypeaheadInputField.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001e Bc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001c\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b\u001f\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b!\u0010\u0014R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001d\u001a\u0004\b&\u0010\u0014R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b#\u00100¨\u00061"}, m122960d2 = {"Lge/rb;", "Lma/m0;", "", "instructions", PillElement.JSON_PROPERTY_LABEL, "placeholder", "Lmd0/qr0;", "renderType", "", "isRequired", "Lge/rb$a;", "typeaheadInfo", "typeaheadPlaceholder", "value", "", "Lge/rb$b;", "validations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/qr0;Ljava/lang/Boolean;Lge/rb$a;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/qr0;", "()Lmd0/qr0;", "h", "Ljava/lang/Boolean;", "i", "()Ljava/lang/Boolean;", "Lge/rb$a;", "()Lge/rb$a;", "j", "k", "l", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.rb, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsTypeaheadInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String instructions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final qr0 renderType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Boolean isRequired;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final TypeaheadInfo typeaheadInfo;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String typeaheadPlaceholder;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String value;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* compiled from: EgdsTypeaheadInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/rb$a;", "", "", "__typename", "Lie/v0;", "typeaheadInfo", "<init>", "(Ljava/lang/String;Lie/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/v0;", "()Lie/v0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.rb$a, reason: from toString */
    public static final /* data */ class TypeaheadInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ie.TypeaheadInfo typeaheadInfo;

        public TypeaheadInfo(@NotNull String __typename, @NotNull ie.TypeaheadInfo typeaheadInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(typeaheadInfo, "typeaheadInfo");
            this.__typename = __typename;
            this.typeaheadInfo = typeaheadInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ie.TypeaheadInfo getTypeaheadInfo() {
            return this.typeaheadInfo;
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
            if (!(other instanceof TypeaheadInfo)) {
                return false;
            }
            TypeaheadInfo typeaheadInfo = (TypeaheadInfo) other;
            return Intrinsics.m123810e(this.__typename, typeaheadInfo.__typename) && Intrinsics.m123810e(this.typeaheadInfo, typeaheadInfo.typeaheadInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.typeaheadInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "TypeaheadInfo(__typename=" + this.__typename + ", typeaheadInfo=" + this.typeaheadInfo + ")";
        }
    }

    /* compiled from: EgdsTypeaheadInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/rb$b;", "", "", "__typename", "Lie/g;", "egdsInputValidation", "<init>", "(Ljava/lang/String;Lie/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/g;", "()Lie/g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.rb$b, reason: from toString */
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

    public EgdsTypeaheadInputField(String str, @NotNull String label, String str2, qr0 qr0Var, Boolean bool, @NotNull TypeaheadInfo typeaheadInfo, String str3, String str4, List<Validation> list) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(typeaheadInfo, "typeaheadInfo");
        this.instructions = str;
        this.label = label;
        this.placeholder = str2;
        this.renderType = qr0Var;
        this.isRequired = bool;
        this.typeaheadInfo = typeaheadInfo;
        this.typeaheadPlaceholder = str3;
        this.value = str4;
        this.validations = list;
    }

    /* renamed from: a, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: c, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: d, reason: from getter */
    public final qr0 getRenderType() {
        return this.renderType;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TypeaheadInfo getTypeaheadInfo() {
        return this.typeaheadInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsTypeaheadInputField)) {
            return false;
        }
        EgdsTypeaheadInputField egdsTypeaheadInputField = (EgdsTypeaheadInputField) other;
        return Intrinsics.m123810e(this.instructions, egdsTypeaheadInputField.instructions) && Intrinsics.m123810e(this.label, egdsTypeaheadInputField.label) && Intrinsics.m123810e(this.placeholder, egdsTypeaheadInputField.placeholder) && this.renderType == egdsTypeaheadInputField.renderType && Intrinsics.m123810e(this.isRequired, egdsTypeaheadInputField.isRequired) && Intrinsics.m123810e(this.typeaheadInfo, egdsTypeaheadInputField.typeaheadInfo) && Intrinsics.m123810e(this.typeaheadPlaceholder, egdsTypeaheadInputField.typeaheadPlaceholder) && Intrinsics.m123810e(this.value, egdsTypeaheadInputField.value) && Intrinsics.m123810e(this.validations, egdsTypeaheadInputField.validations);
    }

    /* renamed from: f, reason: from getter */
    public final String getTypeaheadPlaceholder() {
        return this.typeaheadPlaceholder;
    }

    /* renamed from: g */
    public final List<Validation> m88181g() {
        return this.validations;
    }

    /* renamed from: h, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.instructions;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.label.hashCode()) * 31;
        String str2 = this.placeholder;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        qr0 qr0Var = this.renderType;
        int iHashCode3 = (iHashCode2 + (qr0Var == null ? 0 : qr0Var.hashCode())) * 31;
        Boolean bool = this.isRequired;
        int iHashCode4 = (((iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31) + this.typeaheadInfo.hashCode()) * 31;
        String str3 = this.typeaheadPlaceholder;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.value;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<Validation> list = this.validations;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final Boolean getIsRequired() {
        return this.isRequired;
    }

    @NotNull
    public String toString() {
        return "EgdsTypeaheadInputField(instructions=" + this.instructions + ", label=" + this.label + ", placeholder=" + this.placeholder + ", renderType=" + this.renderType + ", isRequired=" + this.isRequired + ", typeaheadInfo=" + this.typeaheadInfo + ", typeaheadPlaceholder=" + this.typeaheadPlaceholder + ", value=" + this.value + ", validations=" + this.validations + ")";
    }
}
