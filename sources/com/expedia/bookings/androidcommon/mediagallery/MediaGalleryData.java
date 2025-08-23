package com.expedia.bookings.androidcommon.mediagallery;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MediaGalleryData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u0006J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0006HÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0006R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryData;", "Landroid/os/Parcelable;", "images", "", "Lcom/expedia/bookings/androidcommon/mediagallery/MediaGalleryImage;", "startIndex", "", "prevButtonAccessibilityText", "", "nextButtonAccessibilityText", "<init>", "(Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "getImages", "()Ljava/util/List;", "setImages", "(Ljava/util/List;)V", "getStartIndex", "()I", "setStartIndex", "(I)V", "getPrevButtonAccessibilityText", "()Ljava/lang/String;", "getNextButtonAccessibilityText", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MediaGalleryData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<MediaGalleryData> CREATOR = new Creator();

    @NotNull
    private List<MediaGalleryImage> images;
    private final String nextButtonAccessibilityText;
    private final String prevButtonAccessibilityText;
    private int startIndex;

    /* compiled from: MediaGalleryData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<MediaGalleryData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MediaGalleryData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(MediaGalleryImage.CREATOR.createFromParcel(parcel));
            }
            return new MediaGalleryData(arrayList, parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MediaGalleryData[] newArray(int i14) {
            return new MediaGalleryData[i14];
        }
    }

    public MediaGalleryData(@NotNull List<MediaGalleryImage> images, int i14, String str, String str2) {
        Intrinsics.checkNotNullParameter(images, "images");
        this.images = images;
        this.startIndex = i14;
        this.prevButtonAccessibilityText = str;
        this.nextButtonAccessibilityText = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaGalleryData copy$default(MediaGalleryData mediaGalleryData, List list, int i14, String str, String str2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            list = mediaGalleryData.images;
        }
        if ((i15 & 2) != 0) {
            i14 = mediaGalleryData.startIndex;
        }
        if ((i15 & 4) != 0) {
            str = mediaGalleryData.prevButtonAccessibilityText;
        }
        if ((i15 & 8) != 0) {
            str2 = mediaGalleryData.nextButtonAccessibilityText;
        }
        return mediaGalleryData.copy(list, i14, str, str2);
    }

    @NotNull
    public final List<MediaGalleryImage> component1() {
        return this.images;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPrevButtonAccessibilityText() {
        return this.prevButtonAccessibilityText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getNextButtonAccessibilityText() {
        return this.nextButtonAccessibilityText;
    }

    @NotNull
    public final MediaGalleryData copy(@NotNull List<MediaGalleryImage> images, int startIndex, String prevButtonAccessibilityText, String nextButtonAccessibilityText) {
        Intrinsics.checkNotNullParameter(images, "images");
        return new MediaGalleryData(images, startIndex, prevButtonAccessibilityText, nextButtonAccessibilityText);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaGalleryData)) {
            return false;
        }
        MediaGalleryData mediaGalleryData = (MediaGalleryData) other;
        return Intrinsics.m123810e(this.images, mediaGalleryData.images) && this.startIndex == mediaGalleryData.startIndex && Intrinsics.m123810e(this.prevButtonAccessibilityText, mediaGalleryData.prevButtonAccessibilityText) && Intrinsics.m123810e(this.nextButtonAccessibilityText, mediaGalleryData.nextButtonAccessibilityText);
    }

    @NotNull
    public final List<MediaGalleryImage> getImages() {
        return this.images;
    }

    public final String getNextButtonAccessibilityText() {
        return this.nextButtonAccessibilityText;
    }

    public final String getPrevButtonAccessibilityText() {
        return this.prevButtonAccessibilityText;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public int hashCode() {
        int iHashCode = ((this.images.hashCode() * 31) + Integer.hashCode(this.startIndex)) * 31;
        String str = this.prevButtonAccessibilityText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.nextButtonAccessibilityText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setImages(@NotNull List<MediaGalleryImage> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.images = list;
    }

    public final void setStartIndex(int i14) {
        this.startIndex = i14;
    }

    @NotNull
    public String toString() {
        return "MediaGalleryData(images=" + this.images + ", startIndex=" + this.startIndex + ", prevButtonAccessibilityText=" + this.prevButtonAccessibilityText + ", nextButtonAccessibilityText=" + this.nextButtonAccessibilityText + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<MediaGalleryImage> list = this.images;
        dest.writeInt(list.size());
        Iterator<MediaGalleryImage> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.startIndex);
        dest.writeString(this.prevButtonAccessibilityText);
        dest.writeString(this.nextButtonAccessibilityText);
    }
}
