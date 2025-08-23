package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.BasicSelectImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.FormNumberInputImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.FormPhoneNumberInputImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.FormSection;
import com.expedia.bookings.apollographql.fragment.FormSelectInputImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.FormTextInputImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.HorizontalContainerImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileBulletedListAPIImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileLinkImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.RadioButtonGroupImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.SlimCardImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.TextInputFieldImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.type.EGDSHeadingStyle;
import com.expedia.bookings.apollographql.type.adapter.EGDSHeadingStyle_ResponseAdapter;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FormSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormSectionImpl_ResponseAdapter;", "", "<init>", "()V", "FormSection", "SectionHeading", "RequiredText", "Element", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FormSectionImpl_ResponseAdapter {

    @NotNull
    public static final FormSectionImpl_ResponseAdapter INSTANCE = new FormSectionImpl_ResponseAdapter();

    /* compiled from: FormSectionImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormSectionImpl_ResponseAdapter$Element;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/FormSection$Element;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/FormSection$Element;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/FormSection$Element;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Element implements InterfaceC46460a<FormSection.Element> {

        @NotNull
        public static final Element INSTANCE = new Element();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Element() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public FormSection.Element fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            HorizontalContainer horizontalContainerFromJson;
            FormTextInput formTextInputFromJson;
            FormNumberInput formNumberInputFromJson;
            FormPhoneNumberInput formPhoneNumberInputFromJson;
            RadioButtonGroup radioButtonGroupFromJson;
            BasicSelect basicSelectFromJson;
            TextInputField textInputFieldFromJson;
            FormSelectInput formSelectInputFromJson;
            SlimCard slimCardFromJson;
            ProfileLink profileLinkFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            ProfileBulletedListAPI profileBulletedListAPIFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileFormHorizontalContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                horizontalContainerFromJson = HorizontalContainerImpl_ResponseAdapter.HorizontalContainer.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                horizontalContainerFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileTextField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                formTextInputFromJson = FormTextInputImpl_ResponseAdapter.FormTextInput.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                formTextInputFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileNumberField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                formNumberInputFromJson = FormNumberInputImpl_ResponseAdapter.FormNumberInput.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                formNumberInputFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfilePhoneNumberField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                formPhoneNumberInputFromJson = FormPhoneNumberInputImpl_ResponseAdapter.FormPhoneNumberInput.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                formPhoneNumberInputFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileRadioButtonGroup"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                radioButtonGroupFromJson = RadioButtonGroupImpl_ResponseAdapter.RadioButtonGroup.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                radioButtonGroupFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("EGDSBasicSelect"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                basicSelectFromJson = BasicSelectImpl_ResponseAdapter.BasicSelect.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                basicSelectFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("EGDSTextInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                textInputFieldFromJson = TextInputFieldImpl_ResponseAdapter.TextInputField.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                textInputFieldFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileSelectField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                formSelectInputFromJson = FormSelectInputImpl_ResponseAdapter.FormSelectInput.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                formSelectInputFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileSlimCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                slimCardFromJson = SlimCardImpl_ResponseAdapter.SlimCard.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                slimCardFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileAccountLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                profileLinkFromJson = ProfileLinkImpl_ResponseAdapter.ProfileLink.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                profileLinkFromJson = null;
            }
            HorizontalContainer horizontalContainer = horizontalContainerFromJson;
            if (C46487n.m146445c(C46487n.m146453k("ProfileBulletedList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                profileBulletedListAPIFromJson = ProfileBulletedListAPIImpl_ResponseAdapter.ProfileBulletedListAPI.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new FormSection.Element(strFromJson, horizontalContainer, formTextInputFromJson, formNumberInputFromJson, formPhoneNumberInputFromJson, radioButtonGroupFromJson, basicSelectFromJson, textInputFieldFromJson, formSelectInputFromJson, slimCardFromJson, profileLinkFromJson, profileBulletedListAPIFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FormSection.Element value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getHorizontalContainer() != null) {
                HorizontalContainerImpl_ResponseAdapter.HorizontalContainer.INSTANCE.toJson(writer, customScalarAdapters, value.getHorizontalContainer());
            }
            if (value.getFormTextInput() != null) {
                FormTextInputImpl_ResponseAdapter.FormTextInput.INSTANCE.toJson(writer, customScalarAdapters, value.getFormTextInput());
            }
            if (value.getFormNumberInput() != null) {
                FormNumberInputImpl_ResponseAdapter.FormNumberInput.INSTANCE.toJson(writer, customScalarAdapters, value.getFormNumberInput());
            }
            if (value.getFormPhoneNumberInput() != null) {
                FormPhoneNumberInputImpl_ResponseAdapter.FormPhoneNumberInput.INSTANCE.toJson(writer, customScalarAdapters, value.getFormPhoneNumberInput());
            }
            if (value.getRadioButtonGroup() != null) {
                RadioButtonGroupImpl_ResponseAdapter.RadioButtonGroup.INSTANCE.toJson(writer, customScalarAdapters, value.getRadioButtonGroup());
            }
            if (value.getBasicSelect() != null) {
                BasicSelectImpl_ResponseAdapter.BasicSelect.INSTANCE.toJson(writer, customScalarAdapters, value.getBasicSelect());
            }
            if (value.getTextInputField() != null) {
                TextInputFieldImpl_ResponseAdapter.TextInputField.INSTANCE.toJson(writer, customScalarAdapters, value.getTextInputField());
            }
            if (value.getFormSelectInput() != null) {
                FormSelectInputImpl_ResponseAdapter.FormSelectInput.INSTANCE.toJson(writer, customScalarAdapters, value.getFormSelectInput());
            }
            if (value.getSlimCard() != null) {
                SlimCardImpl_ResponseAdapter.SlimCard.INSTANCE.toJson(writer, customScalarAdapters, value.getSlimCard());
            }
            if (value.getProfileLink() != null) {
                ProfileLinkImpl_ResponseAdapter.ProfileLink.INSTANCE.toJson(writer, customScalarAdapters, value.getProfileLink());
            }
            if (value.getProfileBulletedListAPI() != null) {
                ProfileBulletedListAPIImpl_ResponseAdapter.ProfileBulletedListAPI.INSTANCE.toJson(writer, customScalarAdapters, value.getProfileBulletedListAPI());
            }
        }
    }

    /* compiled from: FormSectionImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormSectionImpl_ResponseAdapter$FormSection;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/FormSection;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/FormSection;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/FormSection;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FormSection implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.FormSection> {

        @NotNull
        public static final FormSection INSTANCE = new FormSection();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("sectionHeading", "subheading", "requiredText", "elements");

        private FormSection() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.FormSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            FormSection.SectionHeading sectionHeading = null;
            String strFromJson = null;
            FormSection.RequiredText requiredText = null;
            List listFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    sectionHeading = (FormSection.SectionHeading) C46463b.m146340d(SectionHeading.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    requiredText = (FormSection.RequiredText) C46463b.m146338b(C46463b.m146340d(RequiredText.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 3) {
                        break;
                    }
                    listFromJson = C46463b.m146337a(C46463b.m146339c(Element.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                }
            }
            if (sectionHeading == null) {
                C46471f.m146418a(reader, "sectionHeading");
                throw new KotlinNothingValueException();
            }
            if (listFromJson != null) {
                return new com.expedia.bookings.apollographql.fragment.FormSection(sectionHeading, strFromJson, requiredText, listFromJson);
            }
            C46471f.m146418a(reader, "elements");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.FormSection value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("sectionHeading");
            C46463b.m146340d(SectionHeading.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getSectionHeading());
            writer.mo193593r0("subheading");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSubheading());
            writer.mo193593r0("requiredText");
            C46463b.m146338b(C46463b.m146340d(RequiredText.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getRequiredText());
            writer.mo193593r0("elements");
            C46463b.m146337a(C46463b.m146339c(Element.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getElements());
        }
    }

    /* compiled from: FormSectionImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormSectionImpl_ResponseAdapter$RequiredText;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/FormSection$RequiredText;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/FormSection$RequiredText;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/FormSection$RequiredText;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RequiredText implements InterfaceC46460a<FormSection.RequiredText> {

        @NotNull
        public static final RequiredText INSTANCE = new RequiredText();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q(TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY);

        private RequiredText() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public FormSection.RequiredText fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson != null) {
                return new FormSection.RequiredText(strFromJson, strFromJson2);
            }
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FormSection.RequiredText value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
            writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        }
    }

    /* compiled from: FormSectionImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormSectionImpl_ResponseAdapter$SectionHeading;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/FormSection$SectionHeading;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/FormSection$SectionHeading;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/FormSection$SectionHeading;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SectionHeading implements InterfaceC46460a<FormSection.SectionHeading> {

        @NotNull
        public static final SectionHeading INSTANCE = new SectionHeading();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("headingType", TextNodeElement.JSON_PROPERTY_TEXT);

        private SectionHeading() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public FormSection.SectionHeading fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            EGDSHeadingStyle eGDSHeadingStyle = null;
            String strFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    eGDSHeadingStyle = (EGDSHeadingStyle) C46463b.m146338b(EGDSHeadingStyle_ResponseAdapter.INSTANCE).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson != null) {
                return new FormSection.SectionHeading(eGDSHeadingStyle, strFromJson);
            }
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FormSection.SectionHeading value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("headingType");
            C46463b.m146338b(EGDSHeadingStyle_ResponseAdapter.INSTANCE).toJson(writer, customScalarAdapters, value.getHeadingType());
            writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        }
    }

    private FormSectionImpl_ResponseAdapter() {
    }
}
