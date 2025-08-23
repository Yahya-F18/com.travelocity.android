package androidx.media3.exoplayer.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.common.Metadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class HlsTrackMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<HlsTrackMetadataEntry> CREATOR = new C4354a();

    /* renamed from: d */
    public final String f23966d;

    /* renamed from: e */
    public final String f23967e;

    /* renamed from: f */
    public final List<VariantInfo> f23968f;

    /* renamed from: androidx.media3.exoplayer.hls.HlsTrackMetadataEntry$a */
    public class C4354a implements Parcelable.Creator<HlsTrackMetadataEntry> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HlsTrackMetadataEntry createFromParcel(Parcel parcel) {
            return new HlsTrackMetadataEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HlsTrackMetadataEntry[] newArray(int i14) {
            return new HlsTrackMetadataEntry[i14];
        }
    }

    public HlsTrackMetadataEntry(String str, String str2, List<VariantInfo> list) {
        this.f23966d = str;
        this.f23967e = str2;
        this.f23968f = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && HlsTrackMetadataEntry.class == obj.getClass()) {
            HlsTrackMetadataEntry hlsTrackMetadataEntry = (HlsTrackMetadataEntry) obj;
            if (TextUtils.equals(this.f23966d, hlsTrackMetadataEntry.f23966d) && TextUtils.equals(this.f23967e, hlsTrackMetadataEntry.f23967e) && this.f23968f.equals(hlsTrackMetadataEntry.f23968f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f23966d;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f23967e;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f23968f.hashCode();
    }

    public String toString() {
        String str;
        StringBuilder sb4 = new StringBuilder();
        sb4.append("HlsTrackMetadataEntry");
        if (this.f23966d != null) {
            str = " [" + this.f23966d + ", " + this.f23967e + "]";
        } else {
            str = "";
        }
        sb4.append(str);
        return sb4.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f23966d);
        parcel.writeString(this.f23967e);
        int size = this.f23968f.size();
        parcel.writeInt(size);
        for (int i15 = 0; i15 < size; i15++) {
            parcel.writeParcelable(this.f23968f.get(i15), 0);
        }
    }

    public HlsTrackMetadataEntry(Parcel parcel) {
        this.f23966d = parcel.readString();
        this.f23967e = parcel.readString();
        int i14 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add((VariantInfo) parcel.readParcelable(VariantInfo.class.getClassLoader()));
        }
        this.f23968f = Collections.unmodifiableList(arrayList);
    }

    public static final class VariantInfo implements Parcelable {
        public static final Parcelable.Creator<VariantInfo> CREATOR = new C4353a();

        /* renamed from: d */
        public final int f23969d;

        /* renamed from: e */
        public final int f23970e;

        /* renamed from: f */
        public final String f23971f;

        /* renamed from: g */
        public final String f23972g;

        /* renamed from: h */
        public final String f23973h;

        /* renamed from: i */
        public final String f23974i;

        /* renamed from: androidx.media3.exoplayer.hls.HlsTrackMetadataEntry$VariantInfo$a */
        public class C4353a implements Parcelable.Creator<VariantInfo> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public VariantInfo createFromParcel(Parcel parcel) {
                return new VariantInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public VariantInfo[] newArray(int i14) {
                return new VariantInfo[i14];
            }
        }

        public VariantInfo(int i14, int i15, String str, String str2, String str3, String str4) {
            this.f23969d = i14;
            this.f23970e = i15;
            this.f23971f = str;
            this.f23972g = str2;
            this.f23973h = str3;
            this.f23974i = str4;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && VariantInfo.class == obj.getClass()) {
                VariantInfo variantInfo = (VariantInfo) obj;
                if (this.f23969d == variantInfo.f23969d && this.f23970e == variantInfo.f23970e && TextUtils.equals(this.f23971f, variantInfo.f23971f) && TextUtils.equals(this.f23972g, variantInfo.f23972g) && TextUtils.equals(this.f23973h, variantInfo.f23973h) && TextUtils.equals(this.f23974i, variantInfo.f23974i)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i14 = ((this.f23969d * 31) + this.f23970e) * 31;
            String str = this.f23971f;
            int iHashCode = (i14 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f23972g;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f23973h;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f23974i;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeInt(this.f23969d);
            parcel.writeInt(this.f23970e);
            parcel.writeString(this.f23971f);
            parcel.writeString(this.f23972g);
            parcel.writeString(this.f23973h);
            parcel.writeString(this.f23974i);
        }

        public VariantInfo(Parcel parcel) {
            this.f23969d = parcel.readInt();
            this.f23970e = parcel.readInt();
            this.f23971f = parcel.readString();
            this.f23972g = parcel.readString();
            this.f23973h = parcel.readString();
            this.f23974i = parcel.readString();
        }
    }
}
