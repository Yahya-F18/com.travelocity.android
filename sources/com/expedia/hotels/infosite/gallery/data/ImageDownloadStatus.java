package com.expedia.hotels.infosite.gallery.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageDownloadStatus.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/data/ImageDownloadStatus;", "", "succeeded", "", "downloadTimeInSec", "", "<init>", "(ZLjava/lang/String;)V", "getSucceeded", "()Z", "getDownloadTimeInSec", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ImageDownloadStatus {
    public static final int $stable = 0;
    private final String downloadTimeInSec;
    private final boolean succeeded;

    public ImageDownloadStatus(boolean z14, String str) {
        this.succeeded = z14;
        this.downloadTimeInSec = str;
    }

    public static /* synthetic */ ImageDownloadStatus copy$default(ImageDownloadStatus imageDownloadStatus, boolean z14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = imageDownloadStatus.succeeded;
        }
        if ((i14 & 2) != 0) {
            str = imageDownloadStatus.downloadTimeInSec;
        }
        return imageDownloadStatus.copy(z14, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSucceeded() {
        return this.succeeded;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDownloadTimeInSec() {
        return this.downloadTimeInSec;
    }

    @NotNull
    public final ImageDownloadStatus copy(boolean succeeded, String downloadTimeInSec) {
        return new ImageDownloadStatus(succeeded, downloadTimeInSec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageDownloadStatus)) {
            return false;
        }
        ImageDownloadStatus imageDownloadStatus = (ImageDownloadStatus) other;
        return this.succeeded == imageDownloadStatus.succeeded && Intrinsics.m123810e(this.downloadTimeInSec, imageDownloadStatus.downloadTimeInSec);
    }

    public final String getDownloadTimeInSec() {
        return this.downloadTimeInSec;
    }

    public final boolean getSucceeded() {
        return this.succeeded;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.succeeded) * 31;
        String str = this.downloadTimeInSec;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ImageDownloadStatus(succeeded=" + this.succeeded + ", downloadTimeInSec=" + this.downloadTimeInSec + ")";
    }
}
