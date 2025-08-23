package com.expedia.bookings.androidcommon.banner;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoVidDataItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J@\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/CoVidDataItem;", "", "title", "", "description", "revealReferrerId", "ctaLink", "", "Lcom/expedia/bookings/androidcommon/banner/CoVidLink;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/expedia/bookings/androidcommon/banner/CoVidLink;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getRevealReferrerId", "getCtaLink", "()[Lcom/expedia/bookings/androidcommon/banner/CoVidLink;", "[Lcom/expedia/bookings/androidcommon/banner/CoVidLink;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/expedia/bookings/androidcommon/banner/CoVidLink;)Lcom/expedia/bookings/androidcommon/banner/CoVidDataItem;", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CoVidDataItem {
    public static final int $stable = 8;

    @NotNull
    private final CoVidLink[] ctaLink;

    @NotNull
    private final String description;
    private final String revealReferrerId;
    private final String title;

    public CoVidDataItem(String str, @NotNull String description, String str2, @NotNull CoVidLink[] ctaLink) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ctaLink, "ctaLink");
        this.title = str;
        this.description = description;
        this.revealReferrerId = str2;
        this.ctaLink = ctaLink;
    }

    public static /* synthetic */ CoVidDataItem copy$default(CoVidDataItem coVidDataItem, String str, String str2, String str3, CoVidLink[] coVidLinkArr, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = coVidDataItem.title;
        }
        if ((i14 & 2) != 0) {
            str2 = coVidDataItem.description;
        }
        if ((i14 & 4) != 0) {
            str3 = coVidDataItem.revealReferrerId;
        }
        if ((i14 & 8) != 0) {
            coVidLinkArr = coVidDataItem.ctaLink;
        }
        return coVidDataItem.copy(str, str2, str3, coVidLinkArr);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRevealReferrerId() {
        return this.revealReferrerId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final CoVidLink[] getCtaLink() {
        return this.ctaLink;
    }

    @NotNull
    public final CoVidDataItem copy(String title, @NotNull String description, String revealReferrerId, @NotNull CoVidLink[] ctaLink) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ctaLink, "ctaLink");
        return new CoVidDataItem(title, description, revealReferrerId, ctaLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoVidDataItem)) {
            return false;
        }
        CoVidDataItem coVidDataItem = (CoVidDataItem) other;
        return Intrinsics.m123810e(this.title, coVidDataItem.title) && Intrinsics.m123810e(this.description, coVidDataItem.description) && Intrinsics.m123810e(this.revealReferrerId, coVidDataItem.revealReferrerId) && Intrinsics.m123810e(this.ctaLink, coVidDataItem.ctaLink);
    }

    @NotNull
    public final CoVidLink[] getCtaLink() {
        return this.ctaLink;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final String getRevealReferrerId() {
        return this.revealReferrerId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.description.hashCode()) * 31;
        String str2 = this.revealReferrerId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.ctaLink);
    }

    @NotNull
    public String toString() {
        return "CoVidDataItem(title=" + this.title + ", description=" + this.description + ", revealReferrerId=" + this.revealReferrerId + ", ctaLink=" + Arrays.toString(this.ctaLink) + ")";
    }
}
