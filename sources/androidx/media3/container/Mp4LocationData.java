package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import qm3.C62653c;

/* loaded from: classes.dex */
public final class Mp4LocationData implements Metadata.Entry {
    public static final Parcelable.Creator<Mp4LocationData> CREATOR = new C4215a();

    /* renamed from: d */
    public final float f23082d;

    /* renamed from: e */
    public final float f23083e;

    /* renamed from: androidx.media3.container.Mp4LocationData$a */
    public class C4215a implements Parcelable.Creator<Mp4LocationData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mp4LocationData createFromParcel(Parcel parcel) {
            return new Mp4LocationData(parcel, (C4215a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mp4LocationData[] newArray(int i14) {
            return new Mp4LocationData[i14];
        }
    }

    public /* synthetic */ Mp4LocationData(Parcel parcel, C4215a c4215a) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Mp4LocationData.class == obj.getClass()) {
            Mp4LocationData mp4LocationData = (Mp4LocationData) obj;
            if (this.f23082d == mp4LocationData.f23082d && this.f23083e == mp4LocationData.f23083e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + C62653c.m194976a(this.f23082d)) * 31) + C62653c.m194976a(this.f23083e);
    }

    public String toString() {
        return "xyz: latitude=" + this.f23082d + ", longitude=" + this.f23083e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeFloat(this.f23082d);
        parcel.writeFloat(this.f23083e);
    }

    public Mp4LocationData(float f14, float f15) {
        C4176a.m19071b(f14 >= -90.0f && f14 <= 90.0f && f15 >= -180.0f && f15 <= 180.0f, "Invalid latitude or longitude");
        this.f23082d = f14;
        this.f23083e = f15;
    }

    public Mp4LocationData(Parcel parcel) {
        this.f23082d = parcel.readFloat();
        this.f23083e = parcel.readFloat();
    }
}
