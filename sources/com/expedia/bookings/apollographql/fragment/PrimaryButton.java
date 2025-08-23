package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.utils.Constants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryButton.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\r¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;", "Lma/m0;", "", "primary", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/expedia/bookings/apollographql/fragment/PrimaryButton$Action;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PrimaryButton$Action;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/apollographql/fragment/PrimaryButton$Action;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PrimaryButton$Action;)Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "getAccessibility", "Lcom/expedia/bookings/apollographql/fragment/PrimaryButton$Action;", "getAction", "getAction$annotations", "()V", "Action", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PrimaryButton implements InterfaceC46486m0 {
    private final String accessibility;
    private final Action action;
    private final String primary;

    /* compiled from: PrimaryButton.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003JO\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PrimaryButton$Action;", "", "__typename", "", "formSubmitAction", "Lcom/expedia/bookings/apollographql/fragment/FormSubmitAction;", "linkAction", "Lcom/expedia/bookings/apollographql/fragment/LinkAction;", "reloadAction", "Lcom/expedia/bookings/apollographql/fragment/ReloadAction;", "accountFormSubmitAction", "Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "rewardProgramAction", "Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/FormSubmitAction;Lcom/expedia/bookings/apollographql/fragment/LinkAction;Lcom/expedia/bookings/apollographql/fragment/ReloadAction;Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;)V", "get__typename", "()Ljava/lang/String;", "getFormSubmitAction", "()Lcom/expedia/bookings/apollographql/fragment/FormSubmitAction;", "getLinkAction", "()Lcom/expedia/bookings/apollographql/fragment/LinkAction;", "getReloadAction", "()Lcom/expedia/bookings/apollographql/fragment/ReloadAction;", "getAccountFormSubmitAction", "()Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "getRewardProgramAction", "()Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Action {

        @NotNull
        private final String __typename;
        private final AccountFormSubmitAction accountFormSubmitAction;
        private final FormSubmitAction formSubmitAction;
        private final LinkAction linkAction;
        private final ReloadAction reloadAction;
        private final RewardProgramAction rewardProgramAction;

        public Action(@NotNull String __typename, FormSubmitAction formSubmitAction, LinkAction linkAction, ReloadAction reloadAction, AccountFormSubmitAction accountFormSubmitAction, RewardProgramAction rewardProgramAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.formSubmitAction = formSubmitAction;
            this.linkAction = linkAction;
            this.reloadAction = reloadAction;
            this.accountFormSubmitAction = accountFormSubmitAction;
            this.rewardProgramAction = rewardProgramAction;
        }

        public static /* synthetic */ Action copy$default(Action action, String str, FormSubmitAction formSubmitAction, LinkAction linkAction, ReloadAction reloadAction, AccountFormSubmitAction accountFormSubmitAction, RewardProgramAction rewardProgramAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = action.__typename;
            }
            if ((i14 & 2) != 0) {
                formSubmitAction = action.formSubmitAction;
            }
            if ((i14 & 4) != 0) {
                linkAction = action.linkAction;
            }
            if ((i14 & 8) != 0) {
                reloadAction = action.reloadAction;
            }
            if ((i14 & 16) != 0) {
                accountFormSubmitAction = action.accountFormSubmitAction;
            }
            if ((i14 & 32) != 0) {
                rewardProgramAction = action.rewardProgramAction;
            }
            AccountFormSubmitAction accountFormSubmitAction2 = accountFormSubmitAction;
            RewardProgramAction rewardProgramAction2 = rewardProgramAction;
            return action.copy(str, formSubmitAction, linkAction, reloadAction, accountFormSubmitAction2, rewardProgramAction2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final FormSubmitAction getFormSubmitAction() {
            return this.formSubmitAction;
        }

        /* renamed from: component3, reason: from getter */
        public final LinkAction getLinkAction() {
            return this.linkAction;
        }

        /* renamed from: component4, reason: from getter */
        public final ReloadAction getReloadAction() {
            return this.reloadAction;
        }

        /* renamed from: component5, reason: from getter */
        public final AccountFormSubmitAction getAccountFormSubmitAction() {
            return this.accountFormSubmitAction;
        }

        /* renamed from: component6, reason: from getter */
        public final RewardProgramAction getRewardProgramAction() {
            return this.rewardProgramAction;
        }

        @NotNull
        public final Action copy(@NotNull String __typename, FormSubmitAction formSubmitAction, LinkAction linkAction, ReloadAction reloadAction, AccountFormSubmitAction accountFormSubmitAction, RewardProgramAction rewardProgramAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Action(__typename, formSubmitAction, linkAction, reloadAction, accountFormSubmitAction, rewardProgramAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.formSubmitAction, action.formSubmitAction) && Intrinsics.m123810e(this.linkAction, action.linkAction) && Intrinsics.m123810e(this.reloadAction, action.reloadAction) && Intrinsics.m123810e(this.accountFormSubmitAction, action.accountFormSubmitAction) && Intrinsics.m123810e(this.rewardProgramAction, action.rewardProgramAction);
        }

        public final AccountFormSubmitAction getAccountFormSubmitAction() {
            return this.accountFormSubmitAction;
        }

        public final FormSubmitAction getFormSubmitAction() {
            return this.formSubmitAction;
        }

        public final LinkAction getLinkAction() {
            return this.linkAction;
        }

        public final ReloadAction getReloadAction() {
            return this.reloadAction;
        }

        public final RewardProgramAction getRewardProgramAction() {
            return this.rewardProgramAction;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FormSubmitAction formSubmitAction = this.formSubmitAction;
            int iHashCode2 = (iHashCode + (formSubmitAction == null ? 0 : formSubmitAction.hashCode())) * 31;
            LinkAction linkAction = this.linkAction;
            int iHashCode3 = (iHashCode2 + (linkAction == null ? 0 : linkAction.hashCode())) * 31;
            ReloadAction reloadAction = this.reloadAction;
            int iHashCode4 = (iHashCode3 + (reloadAction == null ? 0 : reloadAction.hashCode())) * 31;
            AccountFormSubmitAction accountFormSubmitAction = this.accountFormSubmitAction;
            int iHashCode5 = (iHashCode4 + (accountFormSubmitAction == null ? 0 : accountFormSubmitAction.hashCode())) * 31;
            RewardProgramAction rewardProgramAction = this.rewardProgramAction;
            return iHashCode5 + (rewardProgramAction != null ? rewardProgramAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", formSubmitAction=" + this.formSubmitAction + ", linkAction=" + this.linkAction + ", reloadAction=" + this.reloadAction + ", accountFormSubmitAction=" + this.accountFormSubmitAction + ", rewardProgramAction=" + this.rewardProgramAction + ")";
        }
    }

    public PrimaryButton(String str, String str2, Action action) {
        this.primary = str;
        this.accessibility = str2;
        this.action = action;
    }

    public static /* synthetic */ PrimaryButton copy$default(PrimaryButton primaryButton, String str, String str2, Action action, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = primaryButton.primary;
        }
        if ((i14 & 2) != 0) {
            str2 = primaryButton.accessibility;
        }
        if ((i14 & 4) != 0) {
            action = primaryButton.action;
        }
        return primaryButton.copy(str, str2, action);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: component3, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final PrimaryButton copy(String primary, String accessibility, Action action) {
        return new PrimaryButton(primary, accessibility, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryButton)) {
            return false;
        }
        PrimaryButton primaryButton = (PrimaryButton) other;
        return Intrinsics.m123810e(this.primary, primaryButton.primary) && Intrinsics.m123810e(this.accessibility, primaryButton.accessibility) && Intrinsics.m123810e(this.action, primaryButton.action);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final Action getAction() {
        return this.action;
    }

    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Action action = this.action;
        return iHashCode2 + (action != null ? action.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PrimaryButton(primary=" + this.primary + ", accessibility=" + this.accessibility + ", action=" + this.action + ")";
    }

    @Deprecated
    public static /* synthetic */ void getAction$annotations() {
    }
}
