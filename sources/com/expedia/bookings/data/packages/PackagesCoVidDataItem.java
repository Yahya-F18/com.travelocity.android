package com.expedia.bookings.data.packages;

import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCoVidDataItem.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackagesCoVidDataItem;", "", "title", "", NotificationMessage.NOTIF_KEY_SUB_TITLE, "dismissButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getDismissButtonText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PackagesCoVidDataItem {

    @NotNull
    private final String dismissButtonText;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public PackagesCoVidDataItem(@NotNull String title, @NotNull String subtitle, @NotNull String dismissButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(dismissButtonText, "dismissButtonText");
        this.title = title;
        this.subtitle = subtitle;
        this.dismissButtonText = dismissButtonText;
    }

    public static /* synthetic */ PackagesCoVidDataItem copy$default(PackagesCoVidDataItem packagesCoVidDataItem, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packagesCoVidDataItem.title;
        }
        if ((i14 & 2) != 0) {
            str2 = packagesCoVidDataItem.subtitle;
        }
        if ((i14 & 4) != 0) {
            str3 = packagesCoVidDataItem.dismissButtonText;
        }
        return packagesCoVidDataItem.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDismissButtonText() {
        return this.dismissButtonText;
    }

    @NotNull
    public final PackagesCoVidDataItem copy(@NotNull String title, @NotNull String subtitle, @NotNull String dismissButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(dismissButtonText, "dismissButtonText");
        return new PackagesCoVidDataItem(title, subtitle, dismissButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesCoVidDataItem)) {
            return false;
        }
        PackagesCoVidDataItem packagesCoVidDataItem = (PackagesCoVidDataItem) other;
        return Intrinsics.m123810e(this.title, packagesCoVidDataItem.title) && Intrinsics.m123810e(this.subtitle, packagesCoVidDataItem.subtitle) && Intrinsics.m123810e(this.dismissButtonText, packagesCoVidDataItem.dismissButtonText);
    }

    @NotNull
    public final String getDismissButtonText() {
        return this.dismissButtonText;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.dismissButtonText.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackagesCoVidDataItem(title=" + this.title + ", subtitle=" + this.subtitle + ", dismissButtonText=" + this.dismissButtonText + ")";
    }
}
