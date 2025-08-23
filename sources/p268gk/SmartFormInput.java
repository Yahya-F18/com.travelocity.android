package p268gk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.EgdsInputValidation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormInput.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001c#&B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$¨\u0006'"}, m122960d2 = {"Lgk/b0;", "Lma/m0;", "", "__typename", "Lgk/b0$b;", "inputComponent", "", "isVisible", "", "Lgk/b0$c;", "validations", "Lgk/b0$a;", "actions", "<init>", "(Ljava/lang/String;Lgk/b0$b;ZLjava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lgk/b0$b;", "b", "()Lgk/b0$b;", PhoneLaunchActivity.TAG, "Z", "()Z", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gk.b0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SmartFormInput implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final InputComponent inputComponent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isVisible;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Action> actions;

    /* compiled from: SmartFormInput.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lgk/b0$a;", "", "", "__typename", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gk.b0$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Action(@NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Action) && Intrinsics.m123810e(this.__typename, ((Action) other).__typename);
        }

        public int hashCode() {
            return this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ")";
        }
    }

    /* compiled from: SmartFormInput.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b\u001b\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b\u001e\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\"\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b*\u0010.¨\u0006/"}, m122960d2 = {"Lgk/b0$b;", "", "", "__typename", "Lgk/u1;", "smartFormSelectInput", "Lgk/m2;", "smartFormTextInput", "Lgk/m;", "smartFormCheckboxGroupInput", "Lgk/n0;", "smartFormPhoneNumberInput", "Lgk/i1;", "smartFormRadioGroupInput", "Lgk/t2;", "smartFormTypeaheadInput", "<init>", "(Ljava/lang/String;Lgk/u1;Lgk/m2;Lgk/m;Lgk/n0;Lgk/i1;Lgk/t2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lgk/u1;", "d", "()Lgk/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgk/m2;", "e", "()Lgk/m2;", "Lgk/m;", "()Lgk/m;", "Lgk/n0;", "()Lgk/n0;", PhoneLaunchActivity.TAG, "Lgk/i1;", "()Lgk/i1;", "Lgk/t2;", "()Lgk/t2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gk.b0$b, reason: from toString */
    public static final /* data */ class InputComponent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SmartFormSelectInput smartFormSelectInput;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SmartFormTextInput smartFormTextInput;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SmartFormCheckboxGroupInput smartFormCheckboxGroupInput;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final SmartFormPhoneNumberInput smartFormPhoneNumberInput;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final SmartFormRadioGroupInput smartFormRadioGroupInput;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final SmartFormTypeaheadInput smartFormTypeaheadInput;

        public InputComponent(@NotNull String __typename, SmartFormSelectInput smartFormSelectInput, SmartFormTextInput smartFormTextInput, SmartFormCheckboxGroupInput smartFormCheckboxGroupInput, SmartFormPhoneNumberInput smartFormPhoneNumberInput, SmartFormRadioGroupInput smartFormRadioGroupInput, SmartFormTypeaheadInput smartFormTypeaheadInput) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.smartFormSelectInput = smartFormSelectInput;
            this.smartFormTextInput = smartFormTextInput;
            this.smartFormCheckboxGroupInput = smartFormCheckboxGroupInput;
            this.smartFormPhoneNumberInput = smartFormPhoneNumberInput;
            this.smartFormRadioGroupInput = smartFormRadioGroupInput;
            this.smartFormTypeaheadInput = smartFormTypeaheadInput;
        }

        /* renamed from: a, reason: from getter */
        public final SmartFormCheckboxGroupInput getSmartFormCheckboxGroupInput() {
            return this.smartFormCheckboxGroupInput;
        }

        /* renamed from: b, reason: from getter */
        public final SmartFormPhoneNumberInput getSmartFormPhoneNumberInput() {
            return this.smartFormPhoneNumberInput;
        }

        /* renamed from: c, reason: from getter */
        public final SmartFormRadioGroupInput getSmartFormRadioGroupInput() {
            return this.smartFormRadioGroupInput;
        }

        /* renamed from: d, reason: from getter */
        public final SmartFormSelectInput getSmartFormSelectInput() {
            return this.smartFormSelectInput;
        }

        /* renamed from: e, reason: from getter */
        public final SmartFormTextInput getSmartFormTextInput() {
            return this.smartFormTextInput;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InputComponent)) {
                return false;
            }
            InputComponent inputComponent = (InputComponent) other;
            return Intrinsics.m123810e(this.__typename, inputComponent.__typename) && Intrinsics.m123810e(this.smartFormSelectInput, inputComponent.smartFormSelectInput) && Intrinsics.m123810e(this.smartFormTextInput, inputComponent.smartFormTextInput) && Intrinsics.m123810e(this.smartFormCheckboxGroupInput, inputComponent.smartFormCheckboxGroupInput) && Intrinsics.m123810e(this.smartFormPhoneNumberInput, inputComponent.smartFormPhoneNumberInput) && Intrinsics.m123810e(this.smartFormRadioGroupInput, inputComponent.smartFormRadioGroupInput) && Intrinsics.m123810e(this.smartFormTypeaheadInput, inputComponent.smartFormTypeaheadInput);
        }

        /* renamed from: f, reason: from getter */
        public final SmartFormTypeaheadInput getSmartFormTypeaheadInput() {
            return this.smartFormTypeaheadInput;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SmartFormSelectInput smartFormSelectInput = this.smartFormSelectInput;
            int iHashCode2 = (iHashCode + (smartFormSelectInput == null ? 0 : smartFormSelectInput.hashCode())) * 31;
            SmartFormTextInput smartFormTextInput = this.smartFormTextInput;
            int iHashCode3 = (iHashCode2 + (smartFormTextInput == null ? 0 : smartFormTextInput.hashCode())) * 31;
            SmartFormCheckboxGroupInput smartFormCheckboxGroupInput = this.smartFormCheckboxGroupInput;
            int iHashCode4 = (iHashCode3 + (smartFormCheckboxGroupInput == null ? 0 : smartFormCheckboxGroupInput.hashCode())) * 31;
            SmartFormPhoneNumberInput smartFormPhoneNumberInput = this.smartFormPhoneNumberInput;
            int iHashCode5 = (iHashCode4 + (smartFormPhoneNumberInput == null ? 0 : smartFormPhoneNumberInput.hashCode())) * 31;
            SmartFormRadioGroupInput smartFormRadioGroupInput = this.smartFormRadioGroupInput;
            int iHashCode6 = (iHashCode5 + (smartFormRadioGroupInput == null ? 0 : smartFormRadioGroupInput.hashCode())) * 31;
            SmartFormTypeaheadInput smartFormTypeaheadInput = this.smartFormTypeaheadInput;
            return iHashCode6 + (smartFormTypeaheadInput != null ? smartFormTypeaheadInput.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InputComponent(__typename=" + this.__typename + ", smartFormSelectInput=" + this.smartFormSelectInput + ", smartFormTextInput=" + this.smartFormTextInput + ", smartFormCheckboxGroupInput=" + this.smartFormCheckboxGroupInput + ", smartFormPhoneNumberInput=" + this.smartFormPhoneNumberInput + ", smartFormRadioGroupInput=" + this.smartFormRadioGroupInput + ", smartFormTypeaheadInput=" + this.smartFormTypeaheadInput + ")";
        }
    }

    /* compiled from: SmartFormInput.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgk/b0$c;", "", "", "__typename", "Lie/g;", "egdsInputValidation", "<init>", "(Ljava/lang/String;Lie/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/g;", "()Lie/g;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gk.b0$c, reason: from toString */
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

    public SmartFormInput(@NotNull String __typename, @NotNull InputComponent inputComponent, boolean z14, List<Validation> list, List<Action> list2) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(inputComponent, "inputComponent");
        this.__typename = __typename;
        this.inputComponent = inputComponent;
        this.isVisible = z14;
        this.validations = list;
        this.actions = list2;
    }

    /* renamed from: a */
    public final List<Action> m90228a() {
        return this.actions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InputComponent getInputComponent() {
        return this.inputComponent;
    }

    /* renamed from: c */
    public final List<Validation> m90230c() {
        return this.validations;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormInput)) {
            return false;
        }
        SmartFormInput smartFormInput = (SmartFormInput) other;
        return Intrinsics.m123810e(this.__typename, smartFormInput.__typename) && Intrinsics.m123810e(this.inputComponent, smartFormInput.inputComponent) && this.isVisible == smartFormInput.isVisible && Intrinsics.m123810e(this.validations, smartFormInput.validations) && Intrinsics.m123810e(this.actions, smartFormInput.actions);
    }

    public int hashCode() {
        int iHashCode = ((((this.__typename.hashCode() * 31) + this.inputComponent.hashCode()) * 31) + Boolean.hashCode(this.isVisible)) * 31;
        List<Validation> list = this.validations;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Action> list2 = this.actions;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SmartFormInput(__typename=" + this.__typename + ", inputComponent=" + this.inputComponent + ", isVisible=" + this.isVisible + ", validations=" + this.validations + ", actions=" + this.actions + ")";
    }
}
