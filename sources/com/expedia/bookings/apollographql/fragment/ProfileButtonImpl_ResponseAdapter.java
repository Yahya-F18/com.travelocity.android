package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.AccountFormSubmitActionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.PassportFormActionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.PrimaryButtonImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileButton;
import com.expedia.bookings.apollographql.fragment.ProfileExitFlowAPIActionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileExitFlowAndSignOutAPIActionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.SecondaryButtonImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.TertiaryButtonImpl_ResponseAdapter;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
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

/* compiled from: ProfileButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileButtonImpl_ResponseAdapter;", "", "<init>", "()V", "ProfileButton", "Button", "Action", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileButtonImpl_ResponseAdapter {

    @NotNull
    public static final ProfileButtonImpl_ResponseAdapter INSTANCE = new ProfileButtonImpl_ResponseAdapter();

    /* compiled from: ProfileButtonImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileButtonImpl_ResponseAdapter$Action;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Action;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Action;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Action;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Action implements InterfaceC46460a<ProfileButton.Action> {

        @NotNull
        public static final Action INSTANCE = new Action();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Action() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public ProfileButton.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            PassportFormAction passportFormActionFromJson;
            AccountFormSubmitAction accountFormSubmitActionFromJson;
            ProfileExitFlowAPIAction profileExitFlowAPIActionFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIActionFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfilePassportFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                passportFormActionFromJson = PassportFormActionImpl_ResponseAdapter.PassportFormAction.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                passportFormActionFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileAccountFormSubmitAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                accountFormSubmitActionFromJson = AccountFormSubmitActionImpl_ResponseAdapter.AccountFormSubmitAction.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                accountFormSubmitActionFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileExitFlowAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                profileExitFlowAPIActionFromJson = ProfileExitFlowAPIActionImpl_ResponseAdapter.ProfileExitFlowAPIAction.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                profileExitFlowAPIActionFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileExitFlowAndSignOutAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                profileExitFlowAndSignOutAPIActionFromJson = ProfileExitFlowAndSignOutAPIActionImpl_ResponseAdapter.ProfileExitFlowAndSignOutAPIAction.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new ProfileButton.Action(strFromJson, passportFormActionFromJson, accountFormSubmitActionFromJson, profileExitFlowAPIActionFromJson, profileExitFlowAndSignOutAPIActionFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileButton.Action value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getPassportFormAction() != null) {
                PassportFormActionImpl_ResponseAdapter.PassportFormAction.INSTANCE.toJson(writer, customScalarAdapters, value.getPassportFormAction());
            }
            if (value.getAccountFormSubmitAction() != null) {
                AccountFormSubmitActionImpl_ResponseAdapter.AccountFormSubmitAction.INSTANCE.toJson(writer, customScalarAdapters, value.getAccountFormSubmitAction());
            }
            if (value.getProfileExitFlowAPIAction() != null) {
                ProfileExitFlowAPIActionImpl_ResponseAdapter.ProfileExitFlowAPIAction.INSTANCE.toJson(writer, customScalarAdapters, value.getProfileExitFlowAPIAction());
            }
            if (value.getProfileExitFlowAndSignOutAPIAction() != null) {
                ProfileExitFlowAndSignOutAPIActionImpl_ResponseAdapter.ProfileExitFlowAndSignOutAPIAction.INSTANCE.toJson(writer, customScalarAdapters, value.getProfileExitFlowAndSignOutAPIAction());
            }
        }
    }

    /* compiled from: ProfileButtonImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileButtonImpl_ResponseAdapter$Button;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Button;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Button;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Button;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Button implements InterfaceC46460a<ProfileButton.Button> {

        @NotNull
        public static final Button INSTANCE = new Button();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Button() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public ProfileButton.Button fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            PrimaryButton primaryButtonFromJson;
            SecondaryButton secondaryButtonFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            TertiaryButton tertiaryButtonFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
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
            } else {
                secondaryButtonFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                tertiaryButtonFromJson = TertiaryButtonImpl_ResponseAdapter.TertiaryButton.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new ProfileButton.Button(strFromJson, primaryButtonFromJson, secondaryButtonFromJson, tertiaryButtonFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileButton.Button value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getPrimaryButton() != null) {
                PrimaryButtonImpl_ResponseAdapter.PrimaryButton.INSTANCE.toJson(writer, customScalarAdapters, value.getPrimaryButton());
            }
            if (value.getSecondaryButton() != null) {
                SecondaryButtonImpl_ResponseAdapter.SecondaryButton.INSTANCE.toJson(writer, customScalarAdapters, value.getSecondaryButton());
            }
            if (value.getTertiaryButton() != null) {
                TertiaryButtonImpl_ResponseAdapter.TertiaryButton.INSTANCE.toJson(writer, customScalarAdapters, value.getTertiaryButton());
            }
        }
    }

    /* compiled from: ProfileButtonImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileButtonImpl_ResponseAdapter$ProfileButton;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfileButton;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfileButton;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfileButton;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ProfileButton implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.ProfileButton> {

        @NotNull
        public static final ProfileButton INSTANCE = new ProfileButton();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "button", "action");

        private ProfileButton() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.ProfileButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            ProfileButton.Button button = null;
            ProfileButton.Action action = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    button = (ProfileButton.Button) C46463b.m146339c(Button.INSTANCE, true).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 2) {
                        break;
                    }
                    action = (ProfileButton.Action) C46463b.m146339c(Action.INSTANCE, true).fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "__typename");
                throw new KotlinNothingValueException();
            }
            if (button == null) {
                C46471f.m146418a(reader, "button");
                throw new KotlinNothingValueException();
            }
            if (action != null) {
                return new com.expedia.bookings.apollographql.fragment.ProfileButton(strFromJson, button, action);
            }
            C46471f.m146418a(reader, "action");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.ProfileButton value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            writer.mo193593r0("button");
            C46463b.m146339c(Button.INSTANCE, true).toJson(writer, customScalarAdapters, value.getButton());
            writer.mo193593r0("action");
            C46463b.m146339c(Action.INSTANCE, true).toJson(writer, customScalarAdapters, value.getAction());
        }
    }

    private ProfileButtonImpl_ResponseAdapter() {
    }
}
