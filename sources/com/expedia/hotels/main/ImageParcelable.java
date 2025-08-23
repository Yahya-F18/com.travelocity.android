package com.expedia.hotels.main;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelImageParcelable.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/hotels/main/ImageParcelable;", "Landroid/os/Parcelable;", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Lke/c2;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lke/c2;", "copy", "(Lke/c2;)Lcom/expedia/hotels/main/ImageParcelable;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lke/c2;", "getImage", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ImageParcelable implements Parcelable {

    @NotNull
    private final Image image;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<ImageParcelable> CREATOR = new Creator();

    /* compiled from: HotelImageParcelable.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/main/ImageParcelable$Companion;", "", "<init>", "()V", "", "Lke/c2;", "imageList", "Ljava/util/ArrayList;", "Lcom/expedia/hotels/main/ImageParcelable;", "Lkotlin/collections/ArrayList;", "mapFromListImage", "(Ljava/util/List;)Ljava/util/ArrayList;", "mapFromListImageParcelable", "(Ljava/util/ArrayList;)Ljava/util/List;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ArrayList<ImageParcelable> mapFromListImage(@NotNull List<Image> imageList) {
            Intrinsics.checkNotNullParameter(imageList, "imageList");
            List<Image> list = imageList;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new ImageParcelable((Image) it.next()));
            }
            return new ArrayList<>(arrayList);
        }

        public final List<Image> mapFromListImageParcelable(ArrayList<ImageParcelable> imageList) {
            if (imageList == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(C41064g.m123540y(imageList, 10));
            for (ImageParcelable imageParcelable : imageList) {
                arrayList.add(new Image(imageParcelable.getImage().m120540d(), imageParcelable.getImage().m120541e(), imageParcelable.getImage().m120543g(), imageParcelable.getImage().getThumbnailClickAnalytics()));
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    /* compiled from: HotelImageParcelable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<ImageParcelable> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageParcelable createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageParcelable(ImageParceler.INSTANCE.create(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageParcelable[] newArray(int i14) {
            return new ImageParcelable[i14];
        }
    }

    public ImageParcelable(@NotNull Image image) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.image = image;
    }

    public static /* synthetic */ ImageParcelable copy$default(ImageParcelable imageParcelable, Image image, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            image = imageParcelable.image;
        }
        return imageParcelable.copy(image);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    @NotNull
    public final ImageParcelable copy(@NotNull Image image) {
        Intrinsics.checkNotNullParameter(image, "image");
        return new ImageParcelable(image);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ImageParcelable) && Intrinsics.m123810e(this.image, ((ImageParcelable) other).image);
    }

    @NotNull
    public final Image getImage() {
        return this.image;
    }

    public int hashCode() {
        return this.image.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageParcelable(image=" + this.image + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ImageParceler.INSTANCE.write(this.image, dest, flags);
    }
}
