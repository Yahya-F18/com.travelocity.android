package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.type.ProfileButtonLayout;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileActionDialogAPIComponent.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u00041234BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ^\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0012J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0012R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0014R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b*\u0010\u0014R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0017R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u0010\u001b¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent;", "Lma/m0;", "", "heading", "", "Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$DialogContent;", "dialogContent", "Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$ActionButton;", "actionButtons", "Lcom/expedia/bookings/apollographql/type/ProfileButtonLayout;", "actionButtonLayout", "", "disableBackground", "Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$ImpressionAnalytics;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/apollographql/type/ProfileButtonLayout;ZLcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$ImpressionAnalytics;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "()Lcom/expedia/bookings/apollographql/type/ProfileButtonLayout;", "component5", "()Z", "component6", "()Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$ImpressionAnalytics;", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/apollographql/type/ProfileButtonLayout;ZLcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$ImpressionAnalytics;)Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeading", "Ljava/util/List;", "getDialogContent", "getActionButtons", "Lcom/expedia/bookings/apollographql/type/ProfileButtonLayout;", "getActionButtonLayout", "Z", "getDisableBackground", "Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$ImpressionAnalytics;", "getImpressionAnalytics", "DialogContent", "ActionButton", "ImpressionAnalytics", "OnEGDSPlainText", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileActionDialogAPIComponent implements InterfaceC46486m0 {

    @NotNull
    private final ProfileButtonLayout actionButtonLayout;

    @NotNull
    private final List<ActionButton> actionButtons;
    private final List<DialogContent> dialogContent;
    private final boolean disableBackground;
    private final String heading;
    private final ImpressionAnalytics impressionAnalytics;

    /* compiled from: ProfileActionDialogAPIComponent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$ActionButton;", "", "__typename", "", "profileButton", "Lcom/expedia/bookings/apollographql/fragment/ProfileButton;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileButton;)V", "get__typename", "()Ljava/lang/String;", "getProfileButton", "()Lcom/expedia/bookings/apollographql/fragment/ProfileButton;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionButton {

        @NotNull
        private final String __typename;

        @NotNull
        private final ProfileButton profileButton;

        public ActionButton(@NotNull String __typename, @NotNull ProfileButton profileButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileButton, "profileButton");
            this.__typename = __typename;
            this.profileButton = profileButton;
        }

        public static /* synthetic */ ActionButton copy$default(ActionButton actionButton, String str, ProfileButton profileButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionButton.__typename;
            }
            if ((i14 & 2) != 0) {
                profileButton = actionButton.profileButton;
            }
            return actionButton.copy(str, profileButton);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ProfileButton getProfileButton() {
            return this.profileButton;
        }

        @NotNull
        public final ActionButton copy(@NotNull String __typename, @NotNull ProfileButton profileButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileButton, "profileButton");
            return new ActionButton(__typename, profileButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionButton)) {
                return false;
            }
            ActionButton actionButton = (ActionButton) other;
            return Intrinsics.m123810e(this.__typename, actionButton.__typename) && Intrinsics.m123810e(this.profileButton, actionButton.profileButton);
        }

        @NotNull
        public final ProfileButton getProfileButton() {
            return this.profileButton;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.profileButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionButton(__typename=" + this.__typename + ", profileButton=" + this.profileButton + ")";
        }
    }

    /* compiled from: ProfileActionDialogAPIComponent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$DialogContent;", "", "__typename", "", "onEGDSPlainText", "Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$OnEGDSPlainText;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$OnEGDSPlainText;)V", "get__typename", "()Ljava/lang/String;", "getOnEGDSPlainText", "()Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$OnEGDSPlainText;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DialogContent {

        @NotNull
        private final String __typename;
        private final OnEGDSPlainText onEGDSPlainText;

        public DialogContent(@NotNull String __typename, OnEGDSPlainText onEGDSPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSPlainText = onEGDSPlainText;
        }

        public static /* synthetic */ DialogContent copy$default(DialogContent dialogContent, String str, OnEGDSPlainText onEGDSPlainText, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = dialogContent.__typename;
            }
            if ((i14 & 2) != 0) {
                onEGDSPlainText = dialogContent.onEGDSPlainText;
            }
            return dialogContent.copy(str, onEGDSPlainText);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final OnEGDSPlainText getOnEGDSPlainText() {
            return this.onEGDSPlainText;
        }

        @NotNull
        public final DialogContent copy(@NotNull String __typename, OnEGDSPlainText onEGDSPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new DialogContent(__typename, onEGDSPlainText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DialogContent)) {
                return false;
            }
            DialogContent dialogContent = (DialogContent) other;
            return Intrinsics.m123810e(this.__typename, dialogContent.__typename) && Intrinsics.m123810e(this.onEGDSPlainText, dialogContent.onEGDSPlainText);
        }

        public final OnEGDSPlainText getOnEGDSPlainText() {
            return this.onEGDSPlainText;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSPlainText onEGDSPlainText = this.onEGDSPlainText;
            return iHashCode + (onEGDSPlainText == null ? 0 : onEGDSPlainText.hashCode());
        }

        @NotNull
        public String toString() {
            return "DialogContent(__typename=" + this.__typename + ", onEGDSPlainText=" + this.onEGDSPlainText + ")";
        }
    }

    /* compiled from: ProfileActionDialogAPIComponent.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$ImpressionAnalytics;", "", "event", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEvent", "()Ljava/lang/String;", "getReferrerId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ImpressionAnalytics {

        @NotNull
        private final String event;

        @NotNull
        private final String referrerId;

        public ImpressionAnalytics(@NotNull String event, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.event = event;
            this.referrerId = referrerId;
        }

        public static /* synthetic */ ImpressionAnalytics copy$default(ImpressionAnalytics impressionAnalytics, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = impressionAnalytics.event;
            }
            if ((i14 & 2) != 0) {
                str2 = impressionAnalytics.referrerId;
            }
            return impressionAnalytics.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        @NotNull
        public final ImpressionAnalytics copy(@NotNull String event, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            return new ImpressionAnalytics(event, referrerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.event, impressionAnalytics.event) && Intrinsics.m123810e(this.referrerId, impressionAnalytics.referrerId);
        }

        @NotNull
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        public final String getReferrerId() {
            return this.referrerId;
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(event=" + this.event + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: ProfileActionDialogAPIComponent.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileActionDialogAPIComponent$OnEGDSPlainText;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OnEGDSPlainText {

        @NotNull
        private final String text;

        public OnEGDSPlainText(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public static /* synthetic */ OnEGDSPlainText copy$default(OnEGDSPlainText onEGDSPlainText, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = onEGDSPlainText.text;
            }
            return onEGDSPlainText.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final OnEGDSPlainText copy(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new OnEGDSPlainText(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnEGDSPlainText) && Intrinsics.m123810e(this.text, ((OnEGDSPlainText) other).text);
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSPlainText(text=" + this.text + ")";
        }
    }

    public ProfileActionDialogAPIComponent(String str, List<DialogContent> list, @NotNull List<ActionButton> actionButtons, @NotNull ProfileButtonLayout actionButtonLayout, boolean z14, ImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(actionButtons, "actionButtons");
        Intrinsics.checkNotNullParameter(actionButtonLayout, "actionButtonLayout");
        this.heading = str;
        this.dialogContent = list;
        this.actionButtons = actionButtons;
        this.actionButtonLayout = actionButtonLayout;
        this.disableBackground = z14;
        this.impressionAnalytics = impressionAnalytics;
    }

    public static /* synthetic */ ProfileActionDialogAPIComponent copy$default(ProfileActionDialogAPIComponent profileActionDialogAPIComponent, String str, List list, List list2, ProfileButtonLayout profileButtonLayout, boolean z14, ImpressionAnalytics impressionAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = profileActionDialogAPIComponent.heading;
        }
        if ((i14 & 2) != 0) {
            list = profileActionDialogAPIComponent.dialogContent;
        }
        if ((i14 & 4) != 0) {
            list2 = profileActionDialogAPIComponent.actionButtons;
        }
        if ((i14 & 8) != 0) {
            profileButtonLayout = profileActionDialogAPIComponent.actionButtonLayout;
        }
        if ((i14 & 16) != 0) {
            z14 = profileActionDialogAPIComponent.disableBackground;
        }
        if ((i14 & 32) != 0) {
            impressionAnalytics = profileActionDialogAPIComponent.impressionAnalytics;
        }
        boolean z15 = z14;
        ImpressionAnalytics impressionAnalytics2 = impressionAnalytics;
        return profileActionDialogAPIComponent.copy(str, list, list2, profileButtonLayout, z15, impressionAnalytics2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public final List<DialogContent> component2() {
        return this.dialogContent;
    }

    @NotNull
    public final List<ActionButton> component3() {
        return this.actionButtons;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final ProfileButtonLayout getActionButtonLayout() {
        return this.actionButtonLayout;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getDisableBackground() {
        return this.disableBackground;
    }

    /* renamed from: component6, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final ProfileActionDialogAPIComponent copy(String heading, List<DialogContent> dialogContent, @NotNull List<ActionButton> actionButtons, @NotNull ProfileButtonLayout actionButtonLayout, boolean disableBackground, ImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(actionButtons, "actionButtons");
        Intrinsics.checkNotNullParameter(actionButtonLayout, "actionButtonLayout");
        return new ProfileActionDialogAPIComponent(heading, dialogContent, actionButtons, actionButtonLayout, disableBackground, impressionAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileActionDialogAPIComponent)) {
            return false;
        }
        ProfileActionDialogAPIComponent profileActionDialogAPIComponent = (ProfileActionDialogAPIComponent) other;
        return Intrinsics.m123810e(this.heading, profileActionDialogAPIComponent.heading) && Intrinsics.m123810e(this.dialogContent, profileActionDialogAPIComponent.dialogContent) && Intrinsics.m123810e(this.actionButtons, profileActionDialogAPIComponent.actionButtons) && this.actionButtonLayout == profileActionDialogAPIComponent.actionButtonLayout && this.disableBackground == profileActionDialogAPIComponent.disableBackground && Intrinsics.m123810e(this.impressionAnalytics, profileActionDialogAPIComponent.impressionAnalytics);
    }

    @NotNull
    public final ProfileButtonLayout getActionButtonLayout() {
        return this.actionButtonLayout;
    }

    @NotNull
    public final List<ActionButton> getActionButtons() {
        return this.actionButtons;
    }

    public final List<DialogContent> getDialogContent() {
        return this.dialogContent;
    }

    public final boolean getDisableBackground() {
        return this.disableBackground;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<DialogContent> list = this.dialogContent;
        int iHashCode2 = (((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.actionButtons.hashCode()) * 31) + this.actionButtonLayout.hashCode()) * 31) + Boolean.hashCode(this.disableBackground)) * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        return iHashCode2 + (impressionAnalytics != null ? impressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProfileActionDialogAPIComponent(heading=" + this.heading + ", dialogContent=" + this.dialogContent + ", actionButtons=" + this.actionButtons + ", actionButtonLayout=" + this.actionButtonLayout + ", disableBackground=" + this.disableBackground + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
