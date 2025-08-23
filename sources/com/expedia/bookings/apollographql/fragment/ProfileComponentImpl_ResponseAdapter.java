package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.EgdsSectionContainerImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.EgdsToastImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.EmptyStateImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ErrorSummaryImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.FormSectionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.HorizontalContainerImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.PrimaryButtonImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileComponent;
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

/* compiled from: ProfileComponentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileComponentImpl_ResponseAdapter;", "", "<init>", "()V", "ProfileComponent", "Element", "ImpressionAnalytics", "Toast", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileComponentImpl_ResponseAdapter {

    @NotNull
    public static final ProfileComponentImpl_ResponseAdapter INSTANCE = new ProfileComponentImpl_ResponseAdapter();

    /* compiled from: ProfileComponentImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileComponentImpl_ResponseAdapter$Element;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileComponent$Element;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileComponent$Element;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileComponent$Element;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Element implements InterfaceC46460a<ProfileComponent.Element> {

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
        public ProfileComponent.Element fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            EgdsSectionContainer egdsSectionContainerFromJson;
            EmptyState emptyStateFromJson;
            HorizontalContainer horizontalContainerFromJson;
            FormSection formSectionFromJson;
            ErrorSummary errorSummaryFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PrimaryButton primaryButtonFromJson = null;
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
            if (C46487n.m146445c(C46487n.m146453k("UIEmptyState"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                emptyStateFromJson = EmptyStateImpl_ResponseAdapter.EmptyState.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                emptyStateFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileFormHorizontalContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                horizontalContainerFromJson = HorizontalContainerImpl_ResponseAdapter.HorizontalContainer.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                horizontalContainerFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileFormSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                formSectionFromJson = FormSectionImpl_ResponseAdapter.FormSection.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                formSectionFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("EGDSErrorSummary"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                errorSummaryFromJson = ErrorSummaryImpl_ResponseAdapter.ErrorSummary.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                errorSummaryFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                primaryButtonFromJson = PrimaryButtonImpl_ResponseAdapter.PrimaryButton.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new ProfileComponent.Element(strFromJson, egdsSectionContainerFromJson, emptyStateFromJson, horizontalContainerFromJson, formSectionFromJson, errorSummaryFromJson, primaryButtonFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileComponent.Element value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getEgdsSectionContainer() != null) {
                EgdsSectionContainerImpl_ResponseAdapter.EgdsSectionContainer.INSTANCE.toJson(writer, customScalarAdapters, value.getEgdsSectionContainer());
            }
            if (value.getEmptyState() != null) {
                EmptyStateImpl_ResponseAdapter.EmptyState.INSTANCE.toJson(writer, customScalarAdapters, value.getEmptyState());
            }
            if (value.getHorizontalContainer() != null) {
                HorizontalContainerImpl_ResponseAdapter.HorizontalContainer.INSTANCE.toJson(writer, customScalarAdapters, value.getHorizontalContainer());
            }
            if (value.getFormSection() != null) {
                FormSectionImpl_ResponseAdapter.FormSection.INSTANCE.toJson(writer, customScalarAdapters, value.getFormSection());
            }
            if (value.getErrorSummary() != null) {
                ErrorSummaryImpl_ResponseAdapter.ErrorSummary.INSTANCE.toJson(writer, customScalarAdapters, value.getErrorSummary());
            }
            if (value.getPrimaryButton() != null) {
                PrimaryButtonImpl_ResponseAdapter.PrimaryButton.INSTANCE.toJson(writer, customScalarAdapters, value.getPrimaryButton());
            }
        }
    }

    /* compiled from: ProfileComponentImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileComponentImpl_ResponseAdapter$ImpressionAnalytics;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileComponent$ImpressionAnalytics;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileComponent$ImpressionAnalytics;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileComponent$ImpressionAnalytics;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ImpressionAnalytics implements InterfaceC46460a<ProfileComponent.ImpressionAnalytics> {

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
        public ProfileComponent.ImpressionAnalytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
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
                return new ProfileComponent.ImpressionAnalytics(strFromJson, strFromJson2);
            }
            C46471f.m146418a(reader, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileComponent.ImpressionAnalytics value) throws IOException {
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

    /* compiled from: ProfileComponentImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileComponentImpl_ResponseAdapter$ProfileComponent;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileComponent;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileComponent;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileComponent;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ProfileComponent implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.ProfileComponent> {

        @NotNull
        public static final ProfileComponent INSTANCE = new ProfileComponent();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("elements", "impressionAnalytics", "toast");

        private ProfileComponent() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.ProfileComponent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List listFromJson = null;
            ProfileComponent.ImpressionAnalytics impressionAnalytics = null;
            ProfileComponent.Toast toast = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    listFromJson = C46463b.m146337a(C46463b.m146339c(Element.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    impressionAnalytics = (ProfileComponent.ImpressionAnalytics) C46463b.m146338b(C46463b.m146340d(ImpressionAnalytics.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 2) {
                        break;
                    }
                    toast = (ProfileComponent.Toast) C46463b.m146338b(C46463b.m146339c(Toast.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                }
            }
            if (listFromJson != null) {
                return new com.expedia.bookings.apollographql.fragment.ProfileComponent(listFromJson, impressionAnalytics, toast);
            }
            C46471f.m146418a(reader, "elements");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.ProfileComponent value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("elements");
            C46463b.m146337a(C46463b.m146339c(Element.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getElements());
            writer.mo193593r0("impressionAnalytics");
            C46463b.m146338b(C46463b.m146340d(ImpressionAnalytics.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
            writer.mo193593r0("toast");
            C46463b.m146338b(C46463b.m146339c(Toast.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getToast());
        }
    }

    /* compiled from: ProfileComponentImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileComponentImpl_ResponseAdapter$Toast;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileComponent$Toast;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileComponent$Toast;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileComponent$Toast;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Toast implements InterfaceC46460a<ProfileComponent.Toast> {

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
        public ProfileComponent.Toast fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            EgdsToast egdsToastFromJson = EgdsToastImpl_ResponseAdapter.EgdsToast.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new ProfileComponent.Toast(strFromJson, egdsToastFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileComponent.Toast value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            EgdsToastImpl_ResponseAdapter.EgdsToast.INSTANCE.toJson(writer, customScalarAdapters, value.getEgdsToast());
        }
    }

    private ProfileComponentImpl_ResponseAdapter() {
    }
}
