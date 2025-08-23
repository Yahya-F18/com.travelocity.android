package com.expedia.bookings.launch.trip;

import com.expedia.android.design.component.UDSStatusBadge;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripLaunchViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/launch/trip/BadgeData;", "", "status", "Lcom/expedia/android/design/component/UDSStatusBadge$Status;", TextNodeElement.JSON_PROPERTY_TEXT, "", "contentDescription", "<init>", "(Lcom/expedia/android/design/component/UDSStatusBadge$Status;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Lcom/expedia/android/design/component/UDSStatusBadge$Status;", "getText", "()Ljava/lang/String;", "getContentDescription", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BadgeData {
    public static final int $stable = 0;

    @NotNull
    private final String contentDescription;

    @NotNull
    private final UDSStatusBadge.Status status;

    @NotNull
    private final String text;

    public BadgeData(@NotNull UDSStatusBadge.Status status, @NotNull String text, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.status = status;
        this.text = text;
        this.contentDescription = contentDescription;
    }

    public static /* synthetic */ BadgeData copy$default(BadgeData badgeData, UDSStatusBadge.Status status, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            status = badgeData.status;
        }
        if ((i14 & 2) != 0) {
            str = badgeData.text;
        }
        if ((i14 & 4) != 0) {
            str2 = badgeData.contentDescription;
        }
        return badgeData.copy(status, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UDSStatusBadge.Status getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final BadgeData copy(@NotNull UDSStatusBadge.Status status, @NotNull String text, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new BadgeData(status, text, contentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeData)) {
            return false;
        }
        BadgeData badgeData = (BadgeData) other;
        return this.status == badgeData.status && Intrinsics.m123810e(this.text, badgeData.text) && Intrinsics.m123810e(this.contentDescription, badgeData.contentDescription);
    }

    @NotNull
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final UDSStatusBadge.Status getStatus() {
        return this.status;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((this.status.hashCode() * 31) + this.text.hashCode()) * 31) + this.contentDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "BadgeData(status=" + this.status + ", text=" + this.text + ", contentDescription=" + this.contentDescription + ")";
    }
}
