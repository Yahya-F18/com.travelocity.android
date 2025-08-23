package com.expedia.android.maps.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.android.maps.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapPolygon.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMapPolygon;", "Landroid/os/Parcelable;", "Polygon", "MultiPolygon", "Lcom/expedia/android/maps/api/EGMapPolygon$MultiPolygon;", "Lcom/expedia/android/maps/api/EGMapPolygon$Polygon;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGMapPolygon extends Parcelable {

    /* compiled from: EGMapPolygon.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMapPolygon$MultiPolygon;", "Lcom/expedia/android/maps/api/EGMapPolygon;", "polygons", "", "Lcom/expedia/android/maps/api/EGMapPolygon$Polygon;", "<init>", "(Ljava/util/List;)V", "getPolygons", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class MultiPolygon implements EGMapPolygon {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<MultiPolygon> CREATOR = new Creator();

        @NotNull
        private final List<Polygon> polygons;

        /* compiled from: EGMapPolygon.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Creator implements Parcelable.Creator<MultiPolygon> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MultiPolygon createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i14 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i14);
                for (int i15 = 0; i15 != i14; i15++) {
                    arrayList.add(Polygon.CREATOR.createFromParcel(parcel));
                }
                return new MultiPolygon(arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MultiPolygon[] newArray(int i14) {
                return new MultiPolygon[i14];
            }
        }

        public MultiPolygon(@NotNull List<Polygon> polygons) {
            Intrinsics.checkNotNullParameter(polygons, "polygons");
            this.polygons = polygons;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MultiPolygon copy$default(MultiPolygon multiPolygon, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = multiPolygon.polygons;
            }
            return multiPolygon.copy(list);
        }

        @NotNull
        public final List<Polygon> component1() {
            return this.polygons;
        }

        @NotNull
        public final MultiPolygon copy(@NotNull List<Polygon> polygons) {
            Intrinsics.checkNotNullParameter(polygons, "polygons");
            return new MultiPolygon(polygons);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MultiPolygon) && Intrinsics.m123810e(this.polygons, ((MultiPolygon) other).polygons);
        }

        @NotNull
        public final List<Polygon> getPolygons() {
            return this.polygons;
        }

        public int hashCode() {
            return this.polygons.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiPolygon(polygons=" + this.polygons + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            List<Polygon> list = this.polygons;
            dest.writeInt(list.size());
            Iterator<Polygon> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
    }

    /* compiled from: EGMapPolygon.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMapPolygon$Polygon;", "Lcom/expedia/android/maps/api/EGMapPolygon;", "points", "", "Lcom/expedia/android/maps/api/EGLatLng;", "<init>", "(Ljava/util/List;)V", "getPoints", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Polygon implements EGMapPolygon {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<Polygon> CREATOR = new Creator();

        @NotNull
        private final List<List<EGLatLng>> points;

        /* compiled from: EGMapPolygon.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Creator implements Parcelable.Creator<Polygon> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Polygon createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i14 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i14);
                for (int i15 = 0; i15 != i14; i15++) {
                    int i16 = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i16);
                    for (int i17 = 0; i17 != i16; i17++) {
                        arrayList2.add(EGLatLng.CREATOR.createFromParcel(parcel));
                    }
                    arrayList.add(arrayList2);
                }
                return new Polygon(arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Polygon[] newArray(int i14) {
                return new Polygon[i14];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Polygon(@NotNull List<? extends List<EGLatLng>> points) {
            Intrinsics.checkNotNullParameter(points, "points");
            this.points = points;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Polygon copy$default(Polygon polygon, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = polygon.points;
            }
            return polygon.copy(list);
        }

        @NotNull
        public final List<List<EGLatLng>> component1() {
            return this.points;
        }

        @NotNull
        public final Polygon copy(@NotNull List<? extends List<EGLatLng>> points) {
            Intrinsics.checkNotNullParameter(points, "points");
            return new Polygon(points);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Polygon) && Intrinsics.m123810e(this.points, ((Polygon) other).points);
        }

        @NotNull
        public final List<List<EGLatLng>> getPoints() {
            return this.points;
        }

        public int hashCode() {
            return this.points.hashCode();
        }

        @NotNull
        public String toString() {
            return "Polygon(points=" + this.points + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            List<List<EGLatLng>> list = this.points;
            dest.writeInt(list.size());
            for (List<EGLatLng> list2 : list) {
                dest.writeInt(list2.size());
                Iterator<EGLatLng> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(dest, flags);
                }
            }
        }
    }
}
