package com.expedia.bookings.apollographql.fragment;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: HorizontalContainer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/HorizontalContainer;", "Lma/m0;", "", "Lcom/expedia/bookings/apollographql/fragment/HorizontalContainer$Element;", "elements", "", "errorMessage", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/HorizontalContainer;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getElements", "Ljava/lang/String;", "getErrorMessage", "Element", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HorizontalContainer implements InterfaceC46486m0 {

    @NotNull
    private final List<Element> elements;
    private final String errorMessage;

    /* compiled from: HorizontalContainer.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003JO\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/HorizontalContainer$Element;", "", "__typename", "", "formTextInput", "Lcom/expedia/bookings/apollographql/fragment/FormTextInput;", "formNumberInput", "Lcom/expedia/bookings/apollographql/fragment/FormNumberInput;", "formPhoneNumberInput", "Lcom/expedia/bookings/apollographql/fragment/FormPhoneNumberInput;", "radioButtonGroup", "Lcom/expedia/bookings/apollographql/fragment/RadioButtonGroup;", "formSelectInput", "Lcom/expedia/bookings/apollographql/fragment/FormSelectInput;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/FormTextInput;Lcom/expedia/bookings/apollographql/fragment/FormNumberInput;Lcom/expedia/bookings/apollographql/fragment/FormPhoneNumberInput;Lcom/expedia/bookings/apollographql/fragment/RadioButtonGroup;Lcom/expedia/bookings/apollographql/fragment/FormSelectInput;)V", "get__typename", "()Ljava/lang/String;", "getFormTextInput", "()Lcom/expedia/bookings/apollographql/fragment/FormTextInput;", "getFormNumberInput", "()Lcom/expedia/bookings/apollographql/fragment/FormNumberInput;", "getFormPhoneNumberInput", "()Lcom/expedia/bookings/apollographql/fragment/FormPhoneNumberInput;", "getRadioButtonGroup", "()Lcom/expedia/bookings/apollographql/fragment/RadioButtonGroup;", "getFormSelectInput", "()Lcom/expedia/bookings/apollographql/fragment/FormSelectInput;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Element {

        @NotNull
        private final String __typename;
        private final FormNumberInput formNumberInput;
        private final FormPhoneNumberInput formPhoneNumberInput;
        private final FormSelectInput formSelectInput;
        private final FormTextInput formTextInput;
        private final RadioButtonGroup radioButtonGroup;

        public Element(@NotNull String __typename, FormTextInput formTextInput, FormNumberInput formNumberInput, FormPhoneNumberInput formPhoneNumberInput, RadioButtonGroup radioButtonGroup, FormSelectInput formSelectInput) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.formTextInput = formTextInput;
            this.formNumberInput = formNumberInput;
            this.formPhoneNumberInput = formPhoneNumberInput;
            this.radioButtonGroup = radioButtonGroup;
            this.formSelectInput = formSelectInput;
        }

        public static /* synthetic */ Element copy$default(Element element, String str, FormTextInput formTextInput, FormNumberInput formNumberInput, FormPhoneNumberInput formPhoneNumberInput, RadioButtonGroup radioButtonGroup, FormSelectInput formSelectInput, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = element.__typename;
            }
            if ((i14 & 2) != 0) {
                formTextInput = element.formTextInput;
            }
            if ((i14 & 4) != 0) {
                formNumberInput = element.formNumberInput;
            }
            if ((i14 & 8) != 0) {
                formPhoneNumberInput = element.formPhoneNumberInput;
            }
            if ((i14 & 16) != 0) {
                radioButtonGroup = element.radioButtonGroup;
            }
            if ((i14 & 32) != 0) {
                formSelectInput = element.formSelectInput;
            }
            RadioButtonGroup radioButtonGroup2 = radioButtonGroup;
            FormSelectInput formSelectInput2 = formSelectInput;
            return element.copy(str, formTextInput, formNumberInput, formPhoneNumberInput, radioButtonGroup2, formSelectInput2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final FormTextInput getFormTextInput() {
            return this.formTextInput;
        }

        /* renamed from: component3, reason: from getter */
        public final FormNumberInput getFormNumberInput() {
            return this.formNumberInput;
        }

        /* renamed from: component4, reason: from getter */
        public final FormPhoneNumberInput getFormPhoneNumberInput() {
            return this.formPhoneNumberInput;
        }

        /* renamed from: component5, reason: from getter */
        public final RadioButtonGroup getRadioButtonGroup() {
            return this.radioButtonGroup;
        }

        /* renamed from: component6, reason: from getter */
        public final FormSelectInput getFormSelectInput() {
            return this.formSelectInput;
        }

        @NotNull
        public final Element copy(@NotNull String __typename, FormTextInput formTextInput, FormNumberInput formNumberInput, FormPhoneNumberInput formPhoneNumberInput, RadioButtonGroup radioButtonGroup, FormSelectInput formSelectInput) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Element(__typename, formTextInput, formNumberInput, formPhoneNumberInput, radioButtonGroup, formSelectInput);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.formTextInput, element.formTextInput) && Intrinsics.m123810e(this.formNumberInput, element.formNumberInput) && Intrinsics.m123810e(this.formPhoneNumberInput, element.formPhoneNumberInput) && Intrinsics.m123810e(this.radioButtonGroup, element.radioButtonGroup) && Intrinsics.m123810e(this.formSelectInput, element.formSelectInput);
        }

        public final FormNumberInput getFormNumberInput() {
            return this.formNumberInput;
        }

        public final FormPhoneNumberInput getFormPhoneNumberInput() {
            return this.formPhoneNumberInput;
        }

        public final FormSelectInput getFormSelectInput() {
            return this.formSelectInput;
        }

        public final FormTextInput getFormTextInput() {
            return this.formTextInput;
        }

        public final RadioButtonGroup getRadioButtonGroup() {
            return this.radioButtonGroup;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FormTextInput formTextInput = this.formTextInput;
            int iHashCode2 = (iHashCode + (formTextInput == null ? 0 : formTextInput.hashCode())) * 31;
            FormNumberInput formNumberInput = this.formNumberInput;
            int iHashCode3 = (iHashCode2 + (formNumberInput == null ? 0 : formNumberInput.hashCode())) * 31;
            FormPhoneNumberInput formPhoneNumberInput = this.formPhoneNumberInput;
            int iHashCode4 = (iHashCode3 + (formPhoneNumberInput == null ? 0 : formPhoneNumberInput.hashCode())) * 31;
            RadioButtonGroup radioButtonGroup = this.radioButtonGroup;
            int iHashCode5 = (iHashCode4 + (radioButtonGroup == null ? 0 : radioButtonGroup.hashCode())) * 31;
            FormSelectInput formSelectInput = this.formSelectInput;
            return iHashCode5 + (formSelectInput != null ? formSelectInput.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", formTextInput=" + this.formTextInput + ", formNumberInput=" + this.formNumberInput + ", formPhoneNumberInput=" + this.formPhoneNumberInput + ", radioButtonGroup=" + this.radioButtonGroup + ", formSelectInput=" + this.formSelectInput + ")";
        }
    }

    public HorizontalContainer(@NotNull List<Element> elements, String str) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.elements = elements;
        this.errorMessage = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HorizontalContainer copy$default(HorizontalContainer horizontalContainer, List list, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = horizontalContainer.elements;
        }
        if ((i14 & 2) != 0) {
            str = horizontalContainer.errorMessage;
        }
        return horizontalContainer.copy(list, str);
    }

    @NotNull
    public final List<Element> component1() {
        return this.elements;
    }

    /* renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final HorizontalContainer copy(@NotNull List<Element> elements, String errorMessage) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return new HorizontalContainer(elements, errorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HorizontalContainer)) {
            return false;
        }
        HorizontalContainer horizontalContainer = (HorizontalContainer) other;
        return Intrinsics.m123810e(this.elements, horizontalContainer.elements) && Intrinsics.m123810e(this.errorMessage, horizontalContainer.errorMessage);
    }

    @NotNull
    public final List<Element> getElements() {
        return this.elements;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        int iHashCode = this.elements.hashCode() * 31;
        String str = this.errorMessage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "HorizontalContainer(elements=" + this.elements + ", errorMessage=" + this.errorMessage + ")";
    }
}
