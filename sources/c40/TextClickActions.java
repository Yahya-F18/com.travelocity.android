package c40;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardLink;
import ke.UITertiaryButton;
import ke.UiLinkAction;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextClickActions.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u001aB#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Lc40/f;", "Lma/m0;", "Lc40/f$a;", "action", "Lc40/f$b;", "clickActionType", "", "description", "<init>", "(Lc40/f$a;Lc40/f$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lc40/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc40/f$a;", "e", "Lc40/f$b;", "b", "()Lc40/f$b;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c40.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TextClickActions implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClickActionType clickActionType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String description;

    /* compiled from: TextClickActions.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc40/f$a;", "", "", "__typename", "Lke/s3;", "uiLinkAction", "<init>", "(Ljava/lang/String;Lke/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/s3;", "()Lke/s3;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c40.f$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiLinkAction uiLinkAction;

        public Action(@NotNull String __typename, @NotNull UiLinkAction uiLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
            this.__typename = __typename;
            this.uiLinkAction = uiLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiLinkAction getUiLinkAction() {
            return this.uiLinkAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.uiLinkAction, action.uiLinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiLinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", uiLinkAction=" + this.uiLinkAction + ")";
        }
    }

    /* compiled from: TextClickActions.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u001a\u0010$¨\u0006%"}, m122960d2 = {"Lc40/f$b;", "", "", "__typename", "Lge/x7;", "egdsStandardLink", "Lke/w3;", "uiPrimaryButton", "Lke/c4;", "uiSecondaryButton", "Lke/d3;", "uITertiaryButton", "<init>", "(Ljava/lang/String;Lge/x7;Lke/w3;Lke/c4;Lke/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lge/x7;", "()Lge/x7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/w3;", "()Lke/w3;", "d", "Lke/c4;", "()Lke/c4;", "Lke/d3;", "()Lke/d3;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c40.f$b, reason: from toString */
    public static final /* data */ class ClickActionType {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsStandardLink egdsStandardLink;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UiPrimaryButton uiPrimaryButton;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final UiSecondaryButton uiSecondaryButton;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final UITertiaryButton uITertiaryButton;

        public ClickActionType(@NotNull String __typename, EgdsStandardLink egdsStandardLink, UiPrimaryButton uiPrimaryButton, UiSecondaryButton uiSecondaryButton, UITertiaryButton uITertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsStandardLink = egdsStandardLink;
            this.uiPrimaryButton = uiPrimaryButton;
            this.uiSecondaryButton = uiSecondaryButton;
            this.uITertiaryButton = uITertiaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsStandardLink getEgdsStandardLink() {
            return this.egdsStandardLink;
        }

        /* renamed from: b, reason: from getter */
        public final UITertiaryButton getUITertiaryButton() {
            return this.uITertiaryButton;
        }

        /* renamed from: c, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
        }

        /* renamed from: d, reason: from getter */
        public final UiSecondaryButton getUiSecondaryButton() {
            return this.uiSecondaryButton;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickActionType)) {
                return false;
            }
            ClickActionType clickActionType = (ClickActionType) other;
            return Intrinsics.m123810e(this.__typename, clickActionType.__typename) && Intrinsics.m123810e(this.egdsStandardLink, clickActionType.egdsStandardLink) && Intrinsics.m123810e(this.uiPrimaryButton, clickActionType.uiPrimaryButton) && Intrinsics.m123810e(this.uiSecondaryButton, clickActionType.uiSecondaryButton) && Intrinsics.m123810e(this.uITertiaryButton, clickActionType.uITertiaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
            int iHashCode2 = (iHashCode + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31;
            UiPrimaryButton uiPrimaryButton = this.uiPrimaryButton;
            int iHashCode3 = (iHashCode2 + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode())) * 31;
            UiSecondaryButton uiSecondaryButton = this.uiSecondaryButton;
            int iHashCode4 = (iHashCode3 + (uiSecondaryButton == null ? 0 : uiSecondaryButton.hashCode())) * 31;
            UITertiaryButton uITertiaryButton = this.uITertiaryButton;
            return iHashCode4 + (uITertiaryButton != null ? uITertiaryButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ClickActionType(__typename=" + this.__typename + ", egdsStandardLink=" + this.egdsStandardLink + ", uiPrimaryButton=" + this.uiPrimaryButton + ", uiSecondaryButton=" + this.uiSecondaryButton + ", uITertiaryButton=" + this.uITertiaryButton + ")";
        }
    }

    public TextClickActions(Action action, @NotNull ClickActionType clickActionType, String str) {
        Intrinsics.checkNotNullParameter(clickActionType, "clickActionType");
        this.action = action;
        this.clickActionType = clickActionType;
        this.description = str;
    }

    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClickActionType getClickActionType() {
        return this.clickActionType;
    }

    /* renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextClickActions)) {
            return false;
        }
        TextClickActions textClickActions = (TextClickActions) other;
        return Intrinsics.m123810e(this.action, textClickActions.action) && Intrinsics.m123810e(this.clickActionType, textClickActions.clickActionType) && Intrinsics.m123810e(this.description, textClickActions.description);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (((action == null ? 0 : action.hashCode()) * 31) + this.clickActionType.hashCode()) * 31;
        String str = this.description;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TextClickActions(action=" + this.action + ", clickActionType=" + this.clickActionType + ", description=" + this.description + ")";
    }
}
