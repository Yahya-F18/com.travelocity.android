package com.expedia.bookings.apollographql.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileActions.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JJ\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0017¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileActions;", "Lma/m0;", "", "__typename", "Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;", "passportFormAction", "Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "accountFormSubmitAction", "Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction;", "profileExitFlowAPIAction", "Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAndSignOutAPIAction;", "profileExitFlowAndSignOutAPIAction", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction;Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAndSignOutAPIAction;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;", "component3", "()Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "component4", "()Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction;", "component5", "()Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAndSignOutAPIAction;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction;Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAndSignOutAPIAction;)Lcom/expedia/bookings/apollographql/fragment/ProfileActions;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "get__typename", "Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;", "getPassportFormAction", "Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "getAccountFormSubmitAction", "Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAPIAction;", "getProfileExitFlowAPIAction", "Lcom/expedia/bookings/apollographql/fragment/ProfileExitFlowAndSignOutAPIAction;", "getProfileExitFlowAndSignOutAPIAction", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileActions implements InterfaceC46486m0 {

    @NotNull
    private final String __typename;
    private final AccountFormSubmitAction accountFormSubmitAction;
    private final PassportFormAction passportFormAction;
    private final ProfileExitFlowAPIAction profileExitFlowAPIAction;
    private final ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction;

    public ProfileActions(@NotNull String __typename, PassportFormAction passportFormAction, AccountFormSubmitAction accountFormSubmitAction, ProfileExitFlowAPIAction profileExitFlowAPIAction, ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.passportFormAction = passportFormAction;
        this.accountFormSubmitAction = accountFormSubmitAction;
        this.profileExitFlowAPIAction = profileExitFlowAPIAction;
        this.profileExitFlowAndSignOutAPIAction = profileExitFlowAndSignOutAPIAction;
    }

    public static /* synthetic */ ProfileActions copy$default(ProfileActions profileActions, String str, PassportFormAction passportFormAction, AccountFormSubmitAction accountFormSubmitAction, ProfileExitFlowAPIAction profileExitFlowAPIAction, ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = profileActions.__typename;
        }
        if ((i14 & 2) != 0) {
            passportFormAction = profileActions.passportFormAction;
        }
        if ((i14 & 4) != 0) {
            accountFormSubmitAction = profileActions.accountFormSubmitAction;
        }
        if ((i14 & 8) != 0) {
            profileExitFlowAPIAction = profileActions.profileExitFlowAPIAction;
        }
        if ((i14 & 16) != 0) {
            profileExitFlowAndSignOutAPIAction = profileActions.profileExitFlowAndSignOutAPIAction;
        }
        ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction2 = profileExitFlowAndSignOutAPIAction;
        AccountFormSubmitAction accountFormSubmitAction2 = accountFormSubmitAction;
        return profileActions.copy(str, passportFormAction, accountFormSubmitAction2, profileExitFlowAPIAction, profileExitFlowAndSignOutAPIAction2);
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
    public final ProfileActions copy(@NotNull String __typename, PassportFormAction passportFormAction, AccountFormSubmitAction accountFormSubmitAction, ProfileExitFlowAPIAction profileExitFlowAPIAction, ProfileExitFlowAndSignOutAPIAction profileExitFlowAndSignOutAPIAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new ProfileActions(__typename, passportFormAction, accountFormSubmitAction, profileExitFlowAPIAction, profileExitFlowAndSignOutAPIAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileActions)) {
            return false;
        }
        ProfileActions profileActions = (ProfileActions) other;
        return Intrinsics.m123810e(this.__typename, profileActions.__typename) && Intrinsics.m123810e(this.passportFormAction, profileActions.passportFormAction) && Intrinsics.m123810e(this.accountFormSubmitAction, profileActions.accountFormSubmitAction) && Intrinsics.m123810e(this.profileExitFlowAPIAction, profileActions.profileExitFlowAPIAction) && Intrinsics.m123810e(this.profileExitFlowAndSignOutAPIAction, profileActions.profileExitFlowAndSignOutAPIAction);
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
        return "ProfileActions(__typename=" + this.__typename + ", passportFormAction=" + this.passportFormAction + ", accountFormSubmitAction=" + this.accountFormSubmitAction + ", profileExitFlowAPIAction=" + this.profileExitFlowAPIAction + ", profileExitFlowAndSignOutAPIAction=" + this.profileExitFlowAndSignOutAPIAction + ")";
    }
}
