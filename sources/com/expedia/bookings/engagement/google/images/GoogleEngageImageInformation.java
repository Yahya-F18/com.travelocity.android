package com.expedia.bookings.engagement.google.images;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageImageInformation.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageInformation;", "", "url", "", "size", "", OTUXParamsKeys.OT_UX_WIDTH, "", OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(Ljava/lang/String;JII)V", "getUrl", "()Ljava/lang/String;", "getSize", "()J", "getWidth", "()I", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GoogleEngageImageInformation {
    public static final int $stable = 0;
    private final int height;
    private final long size;

    @NotNull
    private final String url;
    private final int width;

    public GoogleEngageImageInformation(@NotNull String url, long j14, int i14, int i15) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.size = j14;
        this.width = i14;
        this.height = i15;
    }

    public static /* synthetic */ GoogleEngageImageInformation copy$default(GoogleEngageImageInformation googleEngageImageInformation, String str, long j14, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = googleEngageImageInformation.url;
        }
        if ((i16 & 2) != 0) {
            j14 = googleEngageImageInformation.size;
        }
        if ((i16 & 4) != 0) {
            i14 = googleEngageImageInformation.width;
        }
        if ((i16 & 8) != 0) {
            i15 = googleEngageImageInformation.height;
        }
        return googleEngageImageInformation.copy(str, j14, i14, i15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component2, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* renamed from: component3, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* renamed from: component4, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final GoogleEngageImageInformation copy(@NotNull String url, long size, int width, int height) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new GoogleEngageImageInformation(url, size, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoogleEngageImageInformation)) {
            return false;
        }
        GoogleEngageImageInformation googleEngageImageInformation = (GoogleEngageImageInformation) other;
        return Intrinsics.m123810e(this.url, googleEngageImageInformation.url) && this.size == googleEngageImageInformation.size && this.width == googleEngageImageInformation.width && this.height == googleEngageImageInformation.height;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getSize() {
        return this.size;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((this.url.hashCode() * 31) + Long.hashCode(this.size)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height);
    }

    @NotNull
    public String toString() {
        return "GoogleEngageImageInformation(url=" + this.url + ", size=" + this.size + ", width=" + this.width + ", height=" + this.height + ")";
    }
}
