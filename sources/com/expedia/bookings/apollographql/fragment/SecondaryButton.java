package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.utils.Constants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SecondaryButton.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\r¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;", "Lma/m0;", "", "primary", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/expedia/bookings/apollographql/fragment/SecondaryButton$Action;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/SecondaryButton$Action;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/apollographql/fragment/SecondaryButton$Action;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/SecondaryButton$Action;)Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "getAccessibility", "Lcom/expedia/bookings/apollographql/fragment/SecondaryButton$Action;", "getAction", "getAction$annotations", "()V", "Action", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SecondaryButton implements InterfaceC46486m0 {
    private final String accessibility;
    private final Action action;
    private final String primary;

    /* compiled from: SecondaryButton.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/SecondaryButton$Action;", "", "__typename", "", "formSubmitAction", "Lcom/expedia/bookings/apollographql/fragment/FormSubmitAction;", "rewardProgramAction", "Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;", "accountFormSubmitAction", "Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/FormSubmitAction;Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;)V", "get__typename", "()Ljava/lang/String;", "getFormSubmitAction", "()Lcom/expedia/bookings/apollographql/fragment/FormSubmitAction;", "getRewardProgramAction", "()Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;", "getAccountFormSubmitAction", "()Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Action {

        @NotNull
        private final String __typename;
        private final AccountFormSubmitAction accountFormSubmitAction;
        private final FormSubmitAction formSubmitAction;
        private final RewardProgramAction rewardProgramAction;

        public Action(@NotNull String __typename, FormSubmitAction formSubmitAction, RewardProgramAction rewardProgramAction, AccountFormSubmitAction accountFormSubmitAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.formSubmitAction = formSubmitAction;
            this.rewardProgramAction = rewardProgramAction;
            this.accountFormSubmitAction = accountFormSubmitAction;
        }

        public static /* synthetic */ Action copy$default(Action action, String str, FormSubmitAction formSubmitAction, RewardProgramAction rewardProgramAction, AccountFormSubmitAction accountFormSubmitAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = action.__typename;
            }
            if ((i14 & 2) != 0) {
                formSubmitAction = action.formSubmitAction;
            }
            if ((i14 & 4) != 0) {
                rewardProgramAction = action.rewardProgramAction;
            }
            if ((i14 & 8) != 0) {
                accountFormSubmitAction = action.accountFormSubmitAction;
            }
            return action.copy(str, formSubmitAction, rewardProgramAction, accountFormSubmitAction);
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
        public final RewardProgramAction getRewardProgramAction() {
            return this.rewardProgramAction;
        }

        /* renamed from: component4, reason: from getter */
        public final AccountFormSubmitAction getAccountFormSubmitAction() {
            return this.accountFormSubmitAction;
        }

        @NotNull
        public final Action copy(@NotNull String __typename, FormSubmitAction formSubmitAction, RewardProgramAction rewardProgramAction, AccountFormSubmitAction accountFormSubmitAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Action(__typename, formSubmitAction, rewardProgramAction, accountFormSubmitAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.formSubmitAction, action.formSubmitAction) && Intrinsics.m123810e(this.rewardProgramAction, action.rewardProgramAction) && Intrinsics.m123810e(this.accountFormSubmitAction, action.accountFormSubmitAction);
        }

        public final AccountFormSubmitAction getAccountFormSubmitAction() {
            return this.accountFormSubmitAction;
        }

        public final FormSubmitAction getFormSubmitAction() {
            return this.formSubmitAction;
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
            RewardProgramAction rewardProgramAction = this.rewardProgramAction;
            int iHashCode3 = (iHashCode2 + (rewardProgramAction == null ? 0 : rewardProgramAction.hashCode())) * 31;
            AccountFormSubmitAction accountFormSubmitAction = this.accountFormSubmitAction;
            return iHashCode3 + (accountFormSubmitAction != null ? accountFormSubmitAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", formSubmitAction=" + this.formSubmitAction + ", rewardProgramAction=" + this.rewardProgramAction + ", accountFormSubmitAction=" + this.accountFormSubmitAction + ")";
        }
    }

    public SecondaryButton(String str, String str2, Action action) {
        this.primary = str;
        this.accessibility = str2;
        this.action = action;
    }

    public static /* synthetic */ SecondaryButton copy$default(SecondaryButton secondaryButton, String str, String str2, Action action, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = secondaryButton.primary;
        }
        if ((i14 & 2) != 0) {
            str2 = secondaryButton.accessibility;
        }
        if ((i14 & 4) != 0) {
            action = secondaryButton.action;
        }
        return secondaryButton.copy(str, str2, action);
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
    public final SecondaryButton copy(String primary, String accessibility, Action action) {
        return new SecondaryButton(primary, accessibility, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecondaryButton)) {
            return false;
        }
        SecondaryButton secondaryButton = (SecondaryButton) other;
        return Intrinsics.m123810e(this.primary, secondaryButton.primary) && Intrinsics.m123810e(this.accessibility, secondaryButton.accessibility) && Intrinsics.m123810e(this.action, secondaryButton.action);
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
        return "SecondaryButton(primary=" + this.primary + ", accessibility=" + this.accessibility + ", action=" + this.action + ")";
    }

    @Deprecated
    public static /* synthetic */ void getAction$annotations() {
    }
}
