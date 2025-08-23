package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.bookings.apollographql.type.ActionDetailsType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessagingActionData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ2\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\nR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u0012\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001d\u0010\nR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u001f\u0012\u0004\b!\u0010\u001c\u001a\u0004\b \u0010\r¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData;", "Lma/m0;", "", "linkUrl", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData$ActionDetails;", "actionDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData$ActionDetails;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData$ActionDetails;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData$ActionDetails;)Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLinkUrl", "getLinkUrl$annotations", "()V", "getText", "getText$annotations", "Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData$ActionDetails;", "getActionDetails", "getActionDetails$annotations", "ActionDetails", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MessagingActionData implements InterfaceC46486m0 {
    private final ActionDetails actionDetails;

    @NotNull
    private final String linkUrl;
    private final String text;

    public MessagingActionData(@NotNull String linkUrl, String str, ActionDetails actionDetails) {
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        this.linkUrl = linkUrl;
        this.text = str;
        this.actionDetails = actionDetails;
    }

    public static /* synthetic */ MessagingActionData copy$default(MessagingActionData messagingActionData, String str, String str2, ActionDetails actionDetails, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = messagingActionData.linkUrl;
        }
        if ((i14 & 2) != 0) {
            str2 = messagingActionData.text;
        }
        if ((i14 & 4) != 0) {
            actionDetails = messagingActionData.actionDetails;
        }
        return messagingActionData.copy(str, str2, actionDetails);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final ActionDetails getActionDetails() {
        return this.actionDetails;
    }

    @NotNull
    public final MessagingActionData copy(@NotNull String linkUrl, String text, ActionDetails actionDetails) {
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        return new MessagingActionData(linkUrl, text, actionDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagingActionData)) {
            return false;
        }
        MessagingActionData messagingActionData = (MessagingActionData) other;
        return Intrinsics.m123810e(this.linkUrl, messagingActionData.linkUrl) && Intrinsics.m123810e(this.text, messagingActionData.text) && Intrinsics.m123810e(this.actionDetails, messagingActionData.actionDetails);
    }

    public final ActionDetails getActionDetails() {
        return this.actionDetails;
    }

    @NotNull
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.linkUrl.hashCode() * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ActionDetails actionDetails = this.actionDetails;
        return iHashCode2 + (actionDetails != null ? actionDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagingActionData(linkUrl=" + this.linkUrl + ", text=" + this.text + ", actionDetails=" + this.actionDetails + ")";
    }

    /* compiled from: MessagingActionData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData$ActionDetails;", "", "name", "Lcom/expedia/bookings/apollographql/type/ActionDetailsType;", "<init>", "(Lcom/expedia/bookings/apollographql/type/ActionDetailsType;)V", "getName$annotations", "()V", "getName", "()Lcom/expedia/bookings/apollographql/type/ActionDetailsType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionDetails {

        @NotNull
        private final ActionDetailsType name;

        public ActionDetails(@NotNull ActionDetailsType name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public static /* synthetic */ ActionDetails copy$default(ActionDetails actionDetails, ActionDetailsType actionDetailsType, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                actionDetailsType = actionDetails.name;
            }
            return actionDetails.copy(actionDetailsType);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ActionDetailsType getName() {
            return this.name;
        }

        @NotNull
        public final ActionDetails copy(@NotNull ActionDetailsType name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new ActionDetails(name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionDetails) && this.name == ((ActionDetails) other).name;
        }

        @NotNull
        public final ActionDetailsType getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionDetails(name=" + this.name + ")";
        }

        @Deprecated
        public static /* synthetic */ void getName$annotations() {
        }
    }

    @Deprecated
    public static /* synthetic */ void getActionDetails$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getLinkUrl$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getText$annotations() {
    }
}
