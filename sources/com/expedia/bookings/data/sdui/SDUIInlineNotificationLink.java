package com.expedia.bookings.data.sdui;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIInlineNotificationLink.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationLink;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "url", "refId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getUrl", "getRefId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIInlineNotificationLink {
    private final String refId;

    @NotNull
    private final String text;
    private final String url;

    public SDUIInlineNotificationLink(@NotNull String text, String str, String str2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.url = str;
        this.refId = str2;
    }

    public static /* synthetic */ SDUIInlineNotificationLink copy$default(SDUIInlineNotificationLink sDUIInlineNotificationLink, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIInlineNotificationLink.text;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUIInlineNotificationLink.url;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUIInlineNotificationLink.refId;
        }
        return sDUIInlineNotificationLink.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    @NotNull
    public final SDUIInlineNotificationLink copy(@NotNull String text, String url, String refId) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new SDUIInlineNotificationLink(text, url, refId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIInlineNotificationLink)) {
            return false;
        }
        SDUIInlineNotificationLink sDUIInlineNotificationLink = (SDUIInlineNotificationLink) other;
        return Intrinsics.m123810e(this.text, sDUIInlineNotificationLink.text) && Intrinsics.m123810e(this.url, sDUIInlineNotificationLink.url) && Intrinsics.m123810e(this.refId, sDUIInlineNotificationLink.refId);
    }

    public final String getRefId() {
        return this.refId;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.refId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIInlineNotificationLink(text=" + this.text + ", url=" + this.url + ", refId=" + this.refId + ")";
    }
}
