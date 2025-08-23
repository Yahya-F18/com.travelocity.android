package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.BasicSelectImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ErrorSummaryImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.HeadingImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.PrimaryButtonImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileFormBottomSheet;
import com.expedia.bookings.apollographql.fragment.SecondaryButtonImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.TextInputFieldImpl_ResponseAdapter;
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

/* compiled from: ProfileFormBottomSheetImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheetImpl_ResponseAdapter;", "", "<init>", "()V", "ProfileFormBottomSheet", "BottomSheetElement", "ImpressionAnalytics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileFormBottomSheetImpl_ResponseAdapter {

    @NotNull
    public static final ProfileFormBottomSheetImpl_ResponseAdapter INSTANCE = new ProfileFormBottomSheetImpl_ResponseAdapter();

    /* compiled from: ProfileFormBottomSheetImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheetImpl_ResponseAdapter$BottomSheetElement;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$BottomSheetElement;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$BottomSheetElement;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$BottomSheetElement;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class BottomSheetElement implements InterfaceC46460a<ProfileFormBottomSheet.BottomSheetElement> {

        @NotNull
        public static final BottomSheetElement INSTANCE = new BottomSheetElement();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private BottomSheetElement() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public ProfileFormBottomSheet.BottomSheetElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Heading headingFromJson;
            ErrorSummary errorSummaryFromJson;
            BasicSelect basicSelectFromJson;
            TextInputField textInputFieldFromJson;
            PrimaryButton primaryButtonFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            SecondaryButton secondaryButtonFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("EGDSHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                headingFromJson = HeadingImpl_ResponseAdapter.Heading.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                headingFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("EGDSErrorSummary"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                errorSummaryFromJson = ErrorSummaryImpl_ResponseAdapter.ErrorSummary.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                errorSummaryFromJson = null;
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
            if (C46487n.m146445c(C46487n.m146453k(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                primaryButtonFromJson = PrimaryButtonImpl_ResponseAdapter.PrimaryButton.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                primaryButtonFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("UISecondaryButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                secondaryButtonFromJson = SecondaryButtonImpl_ResponseAdapter.SecondaryButton.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new ProfileFormBottomSheet.BottomSheetElement(strFromJson, headingFromJson, errorSummaryFromJson, basicSelectFromJson, textInputFieldFromJson, primaryButtonFromJson, secondaryButtonFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileFormBottomSheet.BottomSheetElement value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getHeading() != null) {
                HeadingImpl_ResponseAdapter.Heading.INSTANCE.toJson(writer, customScalarAdapters, value.getHeading());
            }
            if (value.getErrorSummary() != null) {
                ErrorSummaryImpl_ResponseAdapter.ErrorSummary.INSTANCE.toJson(writer, customScalarAdapters, value.getErrorSummary());
            }
            if (value.getBasicSelect() != null) {
                BasicSelectImpl_ResponseAdapter.BasicSelect.INSTANCE.toJson(writer, customScalarAdapters, value.getBasicSelect());
            }
            if (value.getTextInputField() != null) {
                TextInputFieldImpl_ResponseAdapter.TextInputField.INSTANCE.toJson(writer, customScalarAdapters, value.getTextInputField());
            }
            if (value.getPrimaryButton() != null) {
                PrimaryButtonImpl_ResponseAdapter.PrimaryButton.INSTANCE.toJson(writer, customScalarAdapters, value.getPrimaryButton());
            }
            if (value.getSecondaryButton() != null) {
                SecondaryButtonImpl_ResponseAdapter.SecondaryButton.INSTANCE.toJson(writer, customScalarAdapters, value.getSecondaryButton());
            }
        }
    }

    /* compiled from: ProfileFormBottomSheetImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheetImpl_ResponseAdapter$ImpressionAnalytics;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$ImpressionAnalytics;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$ImpressionAnalytics;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$ImpressionAnalytics;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ImpressionAnalytics implements InterfaceC46460a<ProfileFormBottomSheet.ImpressionAnalytics> {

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
        public ProfileFormBottomSheet.ImpressionAnalytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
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
                return new ProfileFormBottomSheet.ImpressionAnalytics(strFromJson, strFromJson2);
            }
            C46471f.m146418a(reader, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileFormBottomSheet.ImpressionAnalytics value) throws IOException {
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

    /* compiled from: ProfileFormBottomSheetImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheetImpl_ResponseAdapter$ProfileFormBottomSheet;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ProfileFormBottomSheet implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.ProfileFormBottomSheet> {

        @NotNull
        public static final ProfileFormBottomSheet INSTANCE = new ProfileFormBottomSheet();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("bottomSheetElements", "impressionAnalytics");

        private ProfileFormBottomSheet() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.ProfileFormBottomSheet fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List listFromJson = null;
            ProfileFormBottomSheet.ImpressionAnalytics impressionAnalytics = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    listFromJson = C46463b.m146337a(C46463b.m146339c(BottomSheetElement.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    impressionAnalytics = (ProfileFormBottomSheet.ImpressionAnalytics) C46463b.m146338b(C46463b.m146340d(ImpressionAnalytics.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
                }
            }
            if (listFromJson != null) {
                return new com.expedia.bookings.apollographql.fragment.ProfileFormBottomSheet(listFromJson, impressionAnalytics);
            }
            C46471f.m146418a(reader, "bottomSheetElements");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.ProfileFormBottomSheet value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("bottomSheetElements");
            C46463b.m146337a(C46463b.m146339c(BottomSheetElement.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getBottomSheetElements());
            writer.mo193593r0("impressionAnalytics");
            C46463b.m146338b(C46463b.m146340d(ImpressionAnalytics.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        }
    }

    private ProfileFormBottomSheetImpl_ResponseAdapter() {
    }
}
