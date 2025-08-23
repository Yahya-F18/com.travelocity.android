package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C1478a();

    /* renamed from: d */
    public int f7213d;

    /* renamed from: e */
    public int f7214e;

    /* renamed from: f */
    public int f7215f;

    /* renamed from: g */
    public int f7216g;

    /* renamed from: h */
    public int f7217h;

    /* renamed from: android.support.v4.media.session.ParcelableVolumeInfo$a */
    public class C1478a implements Parcelable.Creator<ParcelableVolumeInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i14) {
            return new ParcelableVolumeInfo[i14];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f7213d = parcel.readInt();
        this.f7215f = parcel.readInt();
        this.f7216g = parcel.readInt();
        this.f7217h = parcel.readInt();
        this.f7214e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(this.f7213d);
        parcel.writeInt(this.f7215f);
        parcel.writeInt(this.f7216g);
        parcel.writeInt(this.f7217h);
        parcel.writeInt(this.f7214e);
    }
}
