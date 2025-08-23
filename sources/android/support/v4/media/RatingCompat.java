package android.support.v4.media;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C1468a();

    /* renamed from: d */
    public final int f7184d;

    /* renamed from: e */
    public final float f7185e;

    /* renamed from: android.support.v4.media.RatingCompat$a */
    public class C1468a implements Parcelable.Creator<RatingCompat> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RatingCompat[] newArray(int i14) {
            return new RatingCompat[i14];
        }
    }

    public RatingCompat(int i14, float f14) {
        this.f7184d = i14;
        this.f7185e = f14;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f7184d;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Rating:style=");
        sb4.append(this.f7184d);
        sb4.append(" rating=");
        float f14 = this.f7185e;
        sb4.append(f14 < 0.0f ? "unrated" : String.valueOf(f14));
        return sb4.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(this.f7184d);
        parcel.writeFloat(this.f7185e);
    }
}
