package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.utils.Constants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TertiaryButton.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0001%B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J>\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0011¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TertiaryButton;", "Lma/m0;", "", "primary", "", "disabled", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/expedia/bookings/apollographql/fragment/TertiaryButton$Action;", "action", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lcom/expedia/bookings/apollographql/fragment/TertiaryButton$Action;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "()Lcom/expedia/bookings/apollographql/fragment/TertiaryButton$Action;", "copy", "(Ljava/lang/String;ZLjava/lang/String;Lcom/expedia/bookings/apollographql/fragment/TertiaryButton$Action;)Lcom/expedia/bookings/apollographql/fragment/TertiaryButton;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Z", "getDisabled", "getAccessibility", "Lcom/expedia/bookings/apollographql/fragment/TertiaryButton$Action;", "getAction", "getAction$annotations", "()V", "Action", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TertiaryButton implements InterfaceC46486m0 {
    private final String accessibility;
    private final Action action;
    private final boolean disabled;
    private final String primary;

    /* compiled from: TertiaryButton.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TertiaryButton$Action;", "", "__typename", "", "formSubmitAction", "Lcom/expedia/bookings/apollographql/fragment/FormSubmitAction;", "linkAction", "Lcom/expedia/bookings/apollographql/fragment/LinkAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/FormSubmitAction;Lcom/expedia/bookings/apollographql/fragment/LinkAction;)V", "get__typename", "()Ljava/lang/String;", "getFormSubmitAction", "()Lcom/expedia/bookings/apollographql/fragment/FormSubmitAction;", "getLinkAction", "()Lcom/expedia/bookings/apollographql/fragment/LinkAction;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Action {

        @NotNull
        private final String __typename;
        private final FormSubmitAction formSubmitAction;
        private final LinkAction linkAction;

        public Action(@NotNull String __typename, FormSubmitAction formSubmitAction, LinkAction linkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.formSubmitAction = formSubmitAction;
            this.linkAction = linkAction;
        }

        public static /* synthetic */ Action copy$default(Action action, String str, FormSubmitAction formSubmitAction, LinkAction linkAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = action.__typename;
            }
            if ((i14 & 2) != 0) {
                formSubmitAction = action.formSubmitAction;
            }
            if ((i14 & 4) != 0) {
                linkAction = action.linkAction;
            }
            return action.copy(str, formSubmitAction, linkAction);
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

        @NotNull
        public final Action copy(@NotNull String __typename, FormSubmitAction formSubmitAction, LinkAction linkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Action(__typename, formSubmitAction, linkAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.formSubmitAction, action.formSubmitAction) && Intrinsics.m123810e(this.linkAction, action.linkAction);
        }

        public final FormSubmitAction getFormSubmitAction() {
            return this.formSubmitAction;
        }

        public final LinkAction getLinkAction() {
            return this.linkAction;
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
            return iHashCode2 + (linkAction != null ? linkAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", formSubmitAction=" + this.formSubmitAction + ", linkAction=" + this.linkAction + ")";
        }
    }

    public TertiaryButton(String str, boolean z14, String str2, Action action) {
        this.primary = str;
        this.disabled = z14;
        this.accessibility = str2;
        this.action = action;
    }

    public static /* synthetic */ TertiaryButton copy$default(TertiaryButton tertiaryButton, String str, boolean z14, String str2, Action action, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tertiaryButton.primary;
        }
        if ((i14 & 2) != 0) {
            z14 = tertiaryButton.disabled;
        }
        if ((i14 & 4) != 0) {
            str2 = tertiaryButton.accessibility;
        }
        if ((i14 & 8) != 0) {
            action = tertiaryButton.action;
        }
        return tertiaryButton.copy(str, z14, str2, action);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: component4, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final TertiaryButton copy(String primary, boolean disabled, String accessibility, Action action) {
        return new TertiaryButton(primary, disabled, accessibility, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TertiaryButton)) {
            return false;
        }
        TertiaryButton tertiaryButton = (TertiaryButton) other;
        return Intrinsics.m123810e(this.primary, tertiaryButton.primary) && this.disabled == tertiaryButton.disabled && Intrinsics.m123810e(this.accessibility, tertiaryButton.accessibility) && Intrinsics.m123810e(this.action, tertiaryButton.action);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final Action getAction() {
        return this.action;
    }

    public final boolean getDisabled() {
        return this.disabled;
    }

    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31;
        String str2 = this.accessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Action action = this.action;
        return iHashCode2 + (action != null ? action.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TertiaryButton(primary=" + this.primary + ", disabled=" + this.disabled + ", accessibility=" + this.accessibility + ", action=" + this.action + ")";
    }

    @Deprecated
    public static /* synthetic */ void getAction$annotations() {
    }
}
