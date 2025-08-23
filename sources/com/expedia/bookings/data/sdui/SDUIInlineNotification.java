package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIInlineNotification.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "", "body", "", "containerLink", "containerRefId", "bottomLink", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationLink;", "bottomSecondaryLink", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationLink;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationLink;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getContainerLink", "getContainerRefId", "getBottomLink", "()Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationLink;", "getBottomSecondaryLink", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIInlineNotification {

    @NotNull
    private final String body;
    private final SDUIInlineNotificationLink bottomLink;
    private final SDUIInlineNotificationLink bottomSecondaryLink;
    private final String containerLink;
    private final String containerRefId;
    private final String title;

    public SDUIInlineNotification(@NotNull String body, String str, String str2, SDUIInlineNotificationLink sDUIInlineNotificationLink, SDUIInlineNotificationLink sDUIInlineNotificationLink2, String str3) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.body = body;
        this.containerLink = str;
        this.containerRefId = str2;
        this.bottomLink = sDUIInlineNotificationLink;
        this.bottomSecondaryLink = sDUIInlineNotificationLink2;
        this.title = str3;
    }

    public static /* synthetic */ SDUIInlineNotification copy$default(SDUIInlineNotification sDUIInlineNotification, String str, String str2, String str3, SDUIInlineNotificationLink sDUIInlineNotificationLink, SDUIInlineNotificationLink sDUIInlineNotificationLink2, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIInlineNotification.body;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUIInlineNotification.containerLink;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUIInlineNotification.containerRefId;
        }
        if ((i14 & 8) != 0) {
            sDUIInlineNotificationLink = sDUIInlineNotification.bottomLink;
        }
        if ((i14 & 16) != 0) {
            sDUIInlineNotificationLink2 = sDUIInlineNotification.bottomSecondaryLink;
        }
        if ((i14 & 32) != 0) {
            str4 = sDUIInlineNotification.title;
        }
        SDUIInlineNotificationLink sDUIInlineNotificationLink3 = sDUIInlineNotificationLink2;
        String str5 = str4;
        return sDUIInlineNotification.copy(str, str2, str3, sDUIInlineNotificationLink, sDUIInlineNotificationLink3, str5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* renamed from: component2, reason: from getter */
    public final String getContainerLink() {
        return this.containerLink;
    }

    /* renamed from: component3, reason: from getter */
    public final String getContainerRefId() {
        return this.containerRefId;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIInlineNotificationLink getBottomLink() {
        return this.bottomLink;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUIInlineNotificationLink getBottomSecondaryLink() {
        return this.bottomSecondaryLink;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final SDUIInlineNotification copy(@NotNull String body, String containerLink, String containerRefId, SDUIInlineNotificationLink bottomLink, SDUIInlineNotificationLink bottomSecondaryLink, String title) {
        Intrinsics.checkNotNullParameter(body, "body");
        return new SDUIInlineNotification(body, containerLink, containerRefId, bottomLink, bottomSecondaryLink, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIInlineNotification)) {
            return false;
        }
        SDUIInlineNotification sDUIInlineNotification = (SDUIInlineNotification) other;
        return Intrinsics.m123810e(this.body, sDUIInlineNotification.body) && Intrinsics.m123810e(this.containerLink, sDUIInlineNotification.containerLink) && Intrinsics.m123810e(this.containerRefId, sDUIInlineNotification.containerRefId) && Intrinsics.m123810e(this.bottomLink, sDUIInlineNotification.bottomLink) && Intrinsics.m123810e(this.bottomSecondaryLink, sDUIInlineNotification.bottomSecondaryLink) && Intrinsics.m123810e(this.title, sDUIInlineNotification.title);
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    public final SDUIInlineNotificationLink getBottomLink() {
        return this.bottomLink;
    }

    public final SDUIInlineNotificationLink getBottomSecondaryLink() {
        return this.bottomSecondaryLink;
    }

    public final String getContainerLink() {
        return this.containerLink;
    }

    public final String getContainerRefId() {
        return this.containerRefId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.body.hashCode() * 31;
        String str = this.containerLink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.containerRefId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SDUIInlineNotificationLink sDUIInlineNotificationLink = this.bottomLink;
        int iHashCode4 = (iHashCode3 + (sDUIInlineNotificationLink == null ? 0 : sDUIInlineNotificationLink.hashCode())) * 31;
        SDUIInlineNotificationLink sDUIInlineNotificationLink2 = this.bottomSecondaryLink;
        int iHashCode5 = (iHashCode4 + (sDUIInlineNotificationLink2 == null ? 0 : sDUIInlineNotificationLink2.hashCode())) * 31;
        String str3 = this.title;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIInlineNotification(body=" + this.body + ", containerLink=" + this.containerLink + ", containerRefId=" + this.containerRefId + ", bottomLink=" + this.bottomLink + ", bottomSecondaryLink=" + this.bottomSecondaryLink + ", title=" + this.title + ")";
    }
}
