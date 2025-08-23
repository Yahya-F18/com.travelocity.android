package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import qm3.C62657g;

/* loaded from: classes.dex */
public final class Mp4TimestampData implements Metadata.Entry {
    public static final Parcelable.Creator<Mp4TimestampData> CREATOR = new C4216a();

    /* renamed from: d */
    public final long f23084d;

    /* renamed from: e */
    public final long f23085e;

    /* renamed from: f */
    public final long f23086f;

    /* renamed from: androidx.media3.container.Mp4TimestampData$a */
    public class C4216a implements Parcelable.Creator<Mp4TimestampData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mp4TimestampData createFromParcel(Parcel parcel) {
            return new Mp4TimestampData(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mp4TimestampData[] newArray(int i14) {
            return new Mp4TimestampData[i14];
        }
    }

    public /* synthetic */ Mp4TimestampData(Parcel parcel, C4216a c4216a) {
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
        if (!(obj instanceof Mp4TimestampData)) {
            return false;
        }
        Mp4TimestampData mp4TimestampData = (Mp4TimestampData) obj;
        return this.f23084d == mp4TimestampData.f23084d && this.f23085e == mp4TimestampData.f23085e && this.f23086f == mp4TimestampData.f23086f;
    }

    public int hashCode() {
        return ((((527 + C62657g.m194991a(this.f23084d)) * 31) + C62657g.m194991a(this.f23085e)) * 31) + C62657g.m194991a(this.f23086f);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f23084d + ", modification time=" + this.f23085e + ", timescale=" + this.f23086f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeLong(this.f23084d);
        parcel.writeLong(this.f23085e);
        parcel.writeLong(this.f23086f);
    }

    public Mp4TimestampData(long j14, long j15, long j16) {
        this.f23084d = j14;
        this.f23085e = j15;
        this.f23086f = j16;
    }

    public Mp4TimestampData(Parcel parcel) {
        this.f23084d = parcel.readLong();
        this.f23085e = parcel.readLong();
        this.f23086f = parcel.readLong();
    }
}
