package com.expedia.bookings.apollographql.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileButton.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002!\"B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileButton;", "Lma/m0;", "", "__typename", "Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Button;", "button", "Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Action;", "action", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Button;Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Action;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Button;", "component3", "()Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Action;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Button;Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Action;)Lcom/expedia/bookings/apollographql/fragment/ProfileButton;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "get__typename", "Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Button;", "getButton", "Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Action;", "getAction", "Button", "Action", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileButton implements InterfaceC46486m0 {

    @NotNull
    private final String __typename;

    @NotNull
    private final Action action;

    @NotNull
    private final Button button;

    /* compiled from: ProfileButton.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Action;", "", "__typename", "", "passportFormAction", "Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;", "accountFormSubmitAction", "Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "profileExitFlowAPIAction", "Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction;", "profileExitFlowAndSignOutAPIAction", "Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAndSignOutAPIAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction;Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAndSignOutAPIAction;)V", "get__typename", "()Ljava/lang/String;", "getPassportFormAction", "()Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;", "getAccountFormSubmitAction", "()Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "getProfileExitFlowAPIAction", "()Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction;", "getProfileExitFlowAndSignOutAPIAction", "()Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAndSignOutAPIAction;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Action {

        @NotNull
        private final String __typename;
        private final AccountFormSubmitAction accountFormSubmitAction;
        private final PassportFormAction passportFormAction;
        private final ProfileExitFlowAPIAction profileExitFlowAPIAction;
        private final ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction;

        public Action(@NotNull String __typename, PassportFormAction passportFormAction, AccountFormSubmitAction accountFormSubmitAction, ProfileExitFlowAPIAction profileExitFlowAPIAction, ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.passportFormAction = passportFormAction;
            this.accountFormSubmitAction = accountFormSubmitAction;
            this.profileExitFlowAPIAction = profileExitFlowAPIAction;
            this.profileExitFlowAndSignOutAPIAction = profileExitFlowAndSignOutAPIAction;
        }

        public static /* synthetic */ Action copy$default(Action action, String str, PassportFormAction passportFormAction, AccountFormSubmitAction accountFormSubmitAction, ProfileExitFlowAPIAction profileExitFlowAPIAction, ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = action.__typename;
            }
            if ((i14 & 2) != 0) {
                passportFormAction = action.passportFormAction;
            }
            if ((i14 & 4) != 0) {
                accountFormSubmitAction = action.accountFormSubmitAction;
            }
            if ((i14 & 8) != 0) {
                profileExitFlowAPIAction = action.profileExitFlowAPIAction;
            }
            if ((i14 & 16) != 0) {
                profileExitFlowAndSignOutAPIAction = action.profileExitFlowAndSignOutAPIAction;
            }
            ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction2 = profileExitFlowAndSignOutAPIAction;
            AccountFormSubmitAction accountFormSubmitAction2 = accountFormSubmitAction;
            return action.copy(str, passportFormAction, accountFormSubmitAction2, profileExitFlowAPIAction, profileExitFlowAndSignOutAPIAction2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final PassportFormAction getPassportFormAction() {
            return this.passportFormAction;
        }

        /* renamed from: component3, reason: from getter */
        public final AccountFormSubmitAction getAccountFormSubmitAction() {
            return this.accountFormSubmitAction;
        }

        /* renamed from: component4, reason: from getter */
        public final ProfileExitFlowAPIAction getProfileExitFlowAPIAction() {
            return this.profileExitFlowAPIAction;
        }

        /* renamed from: component5, reason: from getter */
        public final ProfileExitFlowAndSignOutAPIAction getProfileExitFlowAndSignOutAPIAction() {
            return this.profileExitFlowAndSignOutAPIAction;
        }

        @NotNull
        public final Action copy(@NotNull String __typename, PassportFormAction passportFormAction, AccountFormSubmitAction accountFormSubmitAction, ProfileExitFlowAPIAction profileExitFlowAPIAction, ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Action(__typename, passportFormAction, accountFormSubmitAction, profileExitFlowAPIAction, profileExitFlowAndSignOutAPIAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.passportFormAction, action.passportFormAction) && Intrinsics.m123810e(this.accountFormSubmitAction, action.accountFormSubmitAction) && Intrinsics.m123810e(this.profileExitFlowAPIAction, action.profileExitFlowAPIAction) && Intrinsics.m123810e(this.profileExitFlowAndSignOutAPIAction, action.profileExitFlowAndSignOutAPIAction);
        }

        public final AccountFormSubmitAction getAccountFormSubmitAction() {
            return this.accountFormSubmitAction;
        }

        public final PassportFormAction getPassportFormAction() {
            return this.passportFormAction;
        }

        public final ProfileExitFlowAPIAction getProfileExitFlowAPIAction() {
            return this.profileExitFlowAPIAction;
        }

        public final ProfileExitFlowAndSignOutAPIAction getProfileExitFlowAndSignOutAPIAction() {
            return this.profileExitFlowAndSignOutAPIAction;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PassportFormAction passportFormAction = this.passportFormAction;
            int iHashCode2 = (iHashCode + (passportFormAction == null ? 0 : passportFormAction.hashCode())) * 31;
            AccountFormSubmitAction accountFormSubmitAction = this.accountFormSubmitAction;
            int iHashCode3 = (iHashCode2 + (accountFormSubmitAction == null ? 0 : accountFormSubmitAction.hashCode())) * 31;
            ProfileExitFlowAPIAction profileExitFlowAPIAction = this.profileExitFlowAPIAction;
            int iHashCode4 = (iHashCode3 + (profileExitFlowAPIAction == null ? 0 : profileExitFlowAPIAction.hashCode())) * 31;
            ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction = this.profileExitFlowAndSignOutAPIAction;
            return iHashCode4 + (profileExitFlowAndSignOutAPIAction != null ? profileExitFlowAndSignOutAPIAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", passportFormAction=" + this.passportFormAction + ", accountFormSubmitAction=" + this.accountFormSubmitAction + ", profileExitFlowAPIAction=" + this.profileExitFlowAPIAction + ", profileExitFlowAndSignOutAPIAction=" + this.profileExitFlowAndSignOutAPIAction + ")";
        }
    }

    /* compiled from: ProfileButton.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileButton$Button;", "", "__typename", "", "primaryButton", "Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;", "secondaryButton", "Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;", "tertiaryButton", "Lcom/expedia/bookings/apollographql/fragment/TertiaryButton;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;Lcom/expedia/bookings/apollographql/fragment/TertiaryButton;)V", "get__typename", "()Ljava/lang/String;", "getPrimaryButton", "()Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;", "getSecondaryButton", "()Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;", "getTertiaryButton", "()Lcom/expedia/bookings/apollographql/fragment/TertiaryButton;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Button {

        @NotNull
        private final String __typename;
        private final PrimaryButton primaryButton;
        private final SecondaryButton secondaryButton;
        private final TertiaryButton tertiaryButton;

        public Button(@NotNull String __typename, PrimaryButton primaryButton, SecondaryButton secondaryButton, TertiaryButton tertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.primaryButton = primaryButton;
            this.secondaryButton = secondaryButton;
            this.tertiaryButton = tertiaryButton;
        }

        public static /* synthetic */ Button copy$default(Button button, String str, PrimaryButton primaryButton, SecondaryButton secondaryButton, TertiaryButton tertiaryButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = button.__typename;
            }
            if ((i14 & 2) != 0) {
                primaryButton = button.primaryButton;
            }
            if ((i14 & 4) != 0) {
                secondaryButton = button.secondaryButton;
            }
            if ((i14 & 8) != 0) {
                tertiaryButton = button.tertiaryButton;
            }
            return button.copy(str, primaryButton, secondaryButton, tertiaryButton);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final PrimaryButton getPrimaryButton() {
            return this.primaryButton;
        }

        /* renamed from: component3, reason: from getter */
        public final SecondaryButton getSecondaryButton() {
            return this.secondaryButton;
        }

        /* renamed from: component4, reason: from getter */
        public final TertiaryButton getTertiaryButton() {
            return this.tertiaryButton;
        }

        @NotNull
        public final Button copy(@NotNull String __typename, PrimaryButton primaryButton, SecondaryButton secondaryButton, TertiaryButton tertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Button(__typename, primaryButton, secondaryButton, tertiaryButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.primaryButton, button.primaryButton) && Intrinsics.m123810e(this.secondaryButton, button.secondaryButton) && Intrinsics.m123810e(this.tertiaryButton, button.tertiaryButton);
        }

        public final PrimaryButton getPrimaryButton() {
            return this.primaryButton;
        }

        public final SecondaryButton getSecondaryButton() {
            return this.secondaryButton;
        }

        public final TertiaryButton getTertiaryButton() {
            return this.tertiaryButton;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PrimaryButton primaryButton = this.primaryButton;
            int iHashCode2 = (iHashCode + (primaryButton == null ? 0 : primaryButton.hashCode())) * 31;
            SecondaryButton secondaryButton = this.secondaryButton;
            int iHashCode3 = (iHashCode2 + (secondaryButton == null ? 0 : secondaryButton.hashCode())) * 31;
            TertiaryButton tertiaryButton = this.tertiaryButton;
            return iHashCode3 + (tertiaryButton != null ? tertiaryButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", primaryButton=" + this.primaryButton + ", secondaryButton=" + this.secondaryButton + ", tertiaryButton=" + this.tertiaryButton + ")";
        }
    }

    public ProfileButton(@NotNull String __typename, @NotNull Button button, @NotNull Action action) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(action, "action");
        this.__typename = __typename;
        this.button = button;
        this.action = action;
    }

    public static /* synthetic */ ProfileButton copy$default(ProfileButton profileButton, String str, Button button, Action action, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = profileButton.__typename;
        }
        if ((i14 & 2) != 0) {
            button = profileButton.button;
        }
        if ((i14 & 4) != 0) {
            action = profileButton.action;
        }
        return profileButton.copy(str, button, action);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final ProfileButton copy(@NotNull String __typename, @NotNull Button button, @NotNull Action action) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(action, "action");
        return new ProfileButton(__typename, button, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileButton)) {
            return false;
        }
        ProfileButton profileButton = (ProfileButton) other;
        return Intrinsics.m123810e(this.__typename, profileButton.__typename) && Intrinsics.m123810e(this.button, profileButton.button) && Intrinsics.m123810e(this.action, profileButton.action);
    }

    @NotNull
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        return (((this.__typename.hashCode() * 31) + this.button.hashCode()) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileButton(__typename=" + this.__typename + ", button=" + this.button + ", action=" + this.action + ")";
    }
}
