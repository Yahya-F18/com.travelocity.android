package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.FormNumberInputImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.FormPhoneNumberInputImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.FormSelectInputImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.FormTextInputImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.HorizontalContainer;
import com.expedia.bookings.apollographql.fragment.RadioButtonGroupImpl_ResponseAdapter;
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

/* compiled from: HorizontalContainerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/HorizontalContainerImpl_ResponseAdapter;", "", "<init>", "()V", "HorizontalContainer", "Element", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HorizontalContainerImpl_ResponseAdapter {

    @NotNull
    public static final HorizontalContainerImpl_ResponseAdapter INSTANCE = new HorizontalContainerImpl_ResponseAdapter();

    /* compiled from: HorizontalContainerImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/HorizontalContainerImpl_ResponseAdapter$Element;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/HorizontalContainer$Element;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/HorizontalContainer$Element;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/HorizontalContainer$Element;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Element implements InterfaceC46460a<HorizontalContainer.Element> {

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
        public HorizontalContainer.Element fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            FormTextInput formTextInputFromJson;
            FormNumberInput formNumberInputFromJson;
            FormPhoneNumberInput formPhoneNumberInputFromJson;
            RadioButtonGroup radioButtonGroupFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            FormSelectInput formSelectInputFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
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
            if (C46487n.m146445c(C46487n.m146453k("ProfileSelectField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                formSelectInputFromJson = FormSelectInputImpl_ResponseAdapter.FormSelectInput.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new HorizontalContainer.Element(strFromJson, formTextInputFromJson, formNumberInputFromJson, formPhoneNumberInputFromJson, radioButtonGroupFromJson, formSelectInputFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull HorizontalContainer.Element value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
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
            if (value.getFormSelectInput() != null) {
                FormSelectInputImpl_ResponseAdapter.FormSelectInput.INSTANCE.toJson(writer, customScalarAdapters, value.getFormSelectInput());
            }
        }
    }

    /* compiled from: HorizontalContainerImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/HorizontalContainerImpl_ResponseAdapter$HorizontalContainer;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/HorizontalContainer;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/HorizontalContainer;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/HorizontalContainer;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class HorizontalContainer implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.HorizontalContainer> {

        @NotNull
        public static final HorizontalContainer INSTANCE = new HorizontalContainer();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("elements", "errorMessage");

        private HorizontalContainer() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.HorizontalContainer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List listFromJson = null;
            String strFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    listFromJson = C46463b.m146337a(C46463b.m146339c(Element.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                }
            }
            if (listFromJson != null) {
                return new com.expedia.bookings.apollographql.fragment.HorizontalContainer(listFromJson, strFromJson);
            }
            C46471f.m146418a(reader, "elements");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.HorizontalContainer value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("elements");
            C46463b.m146337a(C46463b.m146339c(Element.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getElements());
            writer.mo193593r0("errorMessage");
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getErrorMessage());
        }
    }

    private HorizontalContainerImpl_ResponseAdapter() {
    }
}
