package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.BasicSelectImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.EgdsCheckBoxGroupAPIImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.EgdsSectionContainerImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.EgdsToastImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.EmptyStateImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ErrorSummaryImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.FormSectionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.HeadingImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.MessagingCardImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ParagraphImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.PrimaryButtonImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileButtonImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileFormVerticalComponent;
import com.expedia.bookings.apollographql.fragment.SlimCardImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.TypeaheadInputFieldImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.type.ProfileButtonLayout;
import com.expedia.bookings.apollographql.type.adapter.ProfileButtonLayout_ResponseAdapter;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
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

/* compiled from: ProfileFormVerticalComponentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponentImpl_ResponseAdapter;", "", "<init>", "()V", "ProfileFormVerticalComponent", "Element", "ImpressionAnalytics", "Toast", "AnchoredButton", "AnchoredButton1", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileFormVerticalComponentImpl_ResponseAdapter {

    @NotNull
    public static final ProfileFormVerticalComponentImpl_ResponseAdapter INSTANCE = new ProfileFormVerticalComponentImpl_ResponseAdapter();

    /* compiled from: ProfileFormVerticalComponentImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponentImpl_ResponseAdapter$AnchoredButton;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AnchoredButton implements InterfaceC46460a<ProfileFormVerticalComponent.AnchoredButton> {

        @NotNull
        public static final AnchoredButton INSTANCE = new AnchoredButton();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private AnchoredButton() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public ProfileFormVerticalComponent.AnchoredButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            ProfileButton profileButtonFromJson = ProfileButtonImpl_ResponseAdapter.ProfileButton.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new ProfileFormVerticalComponent.AnchoredButton(strFromJson, profileButtonFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileFormVerticalComponent.AnchoredButton value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            ProfileButtonImpl_ResponseAdapter.ProfileButton.INSTANCE.toJson(writer, customScalarAdapters, value.getProfileButton());
        }
    }

    /* compiled from: ProfileFormVerticalComponentImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponentImpl_ResponseAdapter$AnchoredButton1;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton1;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton1;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AnchoredButton1 implements InterfaceC46460a<ProfileFormVerticalComponent.AnchoredButton1> {

        @NotNull
        public static final AnchoredButton1 INSTANCE = new AnchoredButton1();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private AnchoredButton1() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public ProfileFormVerticalComponent.AnchoredButton1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            ProfileButton profileButtonFromJson = ProfileButtonImpl_ResponseAdapter.ProfileButton.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new ProfileFormVerticalComponent.AnchoredButton1(strFromJson, profileButtonFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileFormVerticalComponent.AnchoredButton1 value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            ProfileButtonImpl_ResponseAdapter.ProfileButton.INSTANCE.toJson(writer, customScalarAdapters, value.getProfileButton());
        }
    }

    /* compiled from: ProfileFormVerticalComponentImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponentImpl_ResponseAdapter$Element;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Element;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Element;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Element;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Element implements InterfaceC46460a<ProfileFormVerticalComponent.Element> {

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
        public ProfileFormVerticalComponent.Element fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            EgdsSectionContainer egdsSectionContainerFromJson;
            PrimaryButton primaryButtonFromJson;
            EmptyState emptyStateFromJson;
            ErrorSummary errorSummaryFromJson;
            Paragraph paragraphFromJson;
            BasicSelect basicSelectFromJson;
            TypeaheadInputField typeaheadInputFieldFromJson;
            SlimCard slimCardFromJson;
            FormSection formSectionFromJson;
            Heading headingFromJson;
            MessagingCard messagingCardFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            EgdsCheckBoxGroupAPI egdsCheckBoxGroupAPIFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileEGDSSectionContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                egdsSectionContainerFromJson = EgdsSectionContainerImpl_ResponseAdapter.EgdsSectionContainer.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                egdsSectionContainerFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                primaryButtonFromJson = PrimaryButtonImpl_ResponseAdapter.PrimaryButton.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                primaryButtonFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("UIEmptyState"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                emptyStateFromJson = EmptyStateImpl_ResponseAdapter.EmptyState.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                emptyStateFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("EGDSErrorSummary"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                errorSummaryFromJson = ErrorSummaryImpl_ResponseAdapter.ErrorSummary.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                errorSummaryFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("EGDSParagraph"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                paragraphFromJson = ParagraphImpl_ResponseAdapter.Paragraph.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                paragraphFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("EGDSBasicSelect"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                basicSelectFromJson = BasicSelectImpl_ResponseAdapter.BasicSelect.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                basicSelectFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("EGDSTypeaheadInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                typeaheadInputFieldFromJson = TypeaheadInputFieldImpl_ResponseAdapter.TypeaheadInputField.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                typeaheadInputFieldFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileSlimCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                slimCardFromJson = SlimCardImpl_ResponseAdapter.SlimCard.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                slimCardFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileFormSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                formSectionFromJson = FormSectionImpl_ResponseAdapter.FormSection.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                formSectionFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("EGDSHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                headingFromJson = HeadingImpl_ResponseAdapter.Heading.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                headingFromJson = null;
            }
            EgdsSectionContainer egdsSectionContainer = egdsSectionContainerFromJson;
            if (C46487n.m146445c(C46487n.m146453k("UIMessagingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                messagingCardFromJson = MessagingCardImpl_ResponseAdapter.MessagingCard.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                messagingCardFromJson = null;
            }
            PrimaryButton primaryButton = primaryButtonFromJson;
            if (C46487n.m146445c(C46487n.m146453k("EGDSCheckBoxGroup"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                egdsCheckBoxGroupAPIFromJson = EgdsCheckBoxGroupAPIImpl_ResponseAdapter.EgdsCheckBoxGroupAPI.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new ProfileFormVerticalComponent.Element(strFromJson, egdsSectionContainer, primaryButton, emptyStateFromJson, errorSummaryFromJson, paragraphFromJson, basicSelectFromJson, typeaheadInputFieldFromJson, slimCardFromJson, formSectionFromJson, headingFromJson, messagingCardFromJson, egdsCheckBoxGroupAPIFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileFormVerticalComponent.Element value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getEgdsSectionContainer() != null) {
                EgdsSectionContainerImpl_ResponseAdapter.EgdsSectionContainer.INSTANCE.toJson(writer, customScalarAdapters, value.getEgdsSectionContainer());
            }
            if (value.getPrimaryButton() != null) {
                PrimaryButtonImpl_ResponseAdapter.PrimaryButton.INSTANCE.toJson(writer, customScalarAdapters, value.getPrimaryButton());
            }
            if (value.getEmptyState() != null) {
                EmptyStateImpl_ResponseAdapter.EmptyState.INSTANCE.toJson(writer, customScalarAdapters, value.getEmptyState());
            }
            if (value.getErrorSummary() != null) {
                ErrorSummaryImpl_ResponseAdapter.ErrorSummary.INSTANCE.toJson(writer, customScalarAdapters, value.getErrorSummary());
            }
            if (value.getParagraph() != null) {
                ParagraphImpl_ResponseAdapter.Paragraph.INSTANCE.toJson(writer, customScalarAdapters, value.getParagraph());
            }
            if (value.getBasicSelect() != null) {
                BasicSelectImpl_ResponseAdapter.BasicSelect.INSTANCE.toJson(writer, customScalarAdapters, value.getBasicSelect());
            }
            if (value.getTypeaheadInputField() != null) {
                TypeaheadInputFieldImpl_ResponseAdapter.TypeaheadInputField.INSTANCE.toJson(writer, customScalarAdapters, value.getTypeaheadInputField());
            }
            if (value.getSlimCard() != null) {
                SlimCardImpl_ResponseAdapter.SlimCard.INSTANCE.toJson(writer, customScalarAdapters, value.getSlimCard());
            }
            if (value.getFormSection() != null) {
                FormSectionImpl_ResponseAdapter.FormSection.INSTANCE.toJson(writer, customScalarAdapters, value.getFormSection());
            }
            if (value.getHeading() != null) {
                HeadingImpl_ResponseAdapter.Heading.INSTANCE.toJson(writer, customScalarAdapters, value.getHeading());
            }
            if (value.getMessagingCard() != null) {
                MessagingCardImpl_ResponseAdapter.MessagingCard.INSTANCE.toJson(writer, customScalarAdapters, value.getMessagingCard());
            }
            if (value.getEgdsCheckBoxGroupAPI() != null) {
                EgdsCheckBoxGroupAPIImpl_ResponseAdapter.EgdsCheckBoxGroupAPI.INSTANCE.toJson(writer, customScalarAdapters, value.getEgdsCheckBoxGroupAPI());
            }
        }
    }

    /* compiled from: ProfileFormVerticalComponentImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponentImpl_ResponseAdapter$ImpressionAnalytics;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$ImpressionAnalytics;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$ImpressionAnalytics;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$ImpressionAnalytics;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ImpressionAnalytics implements InterfaceC46460a<ProfileFormVerticalComponent.ImpressionAnalytics> {

        @NotNull
        public static final ImpressionAnalytics INSTANCE = new ImpressionAnalytics();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("event", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID);

        private ImpressionAnalytics() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public ProfileFormVerticalComponent.ImpressionAnalytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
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
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "event");
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 != null) {
                return new ProfileFormVerticalComponent.ImpressionAnalytics(strFromJson, strFromJson2);
            }
            C46471f.m146418a(reader, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileFormVerticalComponent.ImpressionAnalytics value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("event");
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getEvent());
            writer.mo193593r0(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID);
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getReferrerId());
        }
    }

    /* compiled from: ProfileFormVerticalComponentImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponentImpl_ResponseAdapter$ProfileFormVerticalComponent;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ProfileFormVerticalComponent implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.ProfileFormVerticalComponent> {

        @NotNull
        public static final ProfileFormVerticalComponent INSTANCE = new ProfileFormVerticalComponent();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("elements", "impressionAnalytics", "toast", "anchoredButtons", "anchoredButton", "anchoredButtonsLayout");

        private ProfileFormVerticalComponent() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.ProfileFormVerticalComponent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List listFromJson = null;
            ProfileFormVerticalComponent.ImpressionAnalytics impressionAnalytics = null;
            ProfileFormVerticalComponent.Toast toast = null;
            List list = null;
            ProfileFormVerticalComponent.AnchoredButton1 anchoredButton1 = null;
            ProfileButtonLayout profileButtonLayout = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    listFromJson = C46463b.m146337a(C46463b.m146339c(Element.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    impressionAnalytics = (ProfileFormVerticalComponent.ImpressionAnalytics) C46463b.m146338b(C46463b.m146340d(ImpressionAnalytics.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    toast = (ProfileFormVerticalComponent.Toast) C46463b.m146338b(C46463b.m146339c(Toast.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 3) {
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(AnchoredButton.INSTANCE, true))).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 4) {
                    anchoredButton1 = (ProfileFormVerticalComponent.AnchoredButton1) C46463b.m146338b(C46463b.m146339c(AnchoredButton1.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 5) {
                        break;
                    }
                    profileButtonLayout = (ProfileButtonLayout) C46463b.m146338b(ProfileButtonLayout_ResponseAdapter.INSTANCE).fromJson(reader, customScalarAdapters);
                }
            }
            if (listFromJson != null) {
                return new com.expedia.bookings.apollographql.fragment.ProfileFormVerticalComponent(listFromJson, impressionAnalytics, toast, list, anchoredButton1, profileButtonLayout);
            }
            C46471f.m146418a(reader, "elements");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.ProfileFormVerticalComponent value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("elements");
            C46463b.m146337a(C46463b.m146339c(Element.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getElements());
            writer.mo193593r0("impressionAnalytics");
            C46463b.m146338b(C46463b.m146340d(ImpressionAnalytics.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
            writer.mo193593r0("toast");
            C46463b.m146338b(C46463b.m146339c(Toast.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getToast());
            writer.mo193593r0("anchoredButtons");
            C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(AnchoredButton.INSTANCE, true))).toJson(writer, customScalarAdapters, value.getAnchoredButtons());
            writer.mo193593r0("anchoredButton");
            C46463b.m146338b(C46463b.m146339c(AnchoredButton1.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getAnchoredButton());
            writer.mo193593r0("anchoredButtonsLayout");
            C46463b.m146338b(ProfileButtonLayout_ResponseAdapter.INSTANCE).toJson(writer, customScalarAdapters, value.getAnchoredButtonsLayout());
        }
    }

    /* compiled from: ProfileFormVerticalComponentImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponentImpl_ResponseAdapter$Toast;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Toast;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Toast;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Toast;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Toast implements InterfaceC46460a<ProfileFormVerticalComponent.Toast> {

        @NotNull
        public static final Toast INSTANCE = new Toast();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Toast() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public ProfileFormVerticalComponent.Toast fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            EgdsToast egdsToastFromJson = EgdsToastImpl_ResponseAdapter.EgdsToast.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new ProfileFormVerticalComponent.Toast(strFromJson, egdsToastFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileFormVerticalComponent.Toast value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            EgdsToastImpl_ResponseAdapter.EgdsToast.INSTANCE.toJson(writer, customScalarAdapters, value.getEgdsToast());
        }
    }

    private ProfileFormVerticalComponentImpl_ResponseAdapter() {
    }
}
