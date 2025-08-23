package androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import qm3.C62657g;

/* loaded from: classes12.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new C4513a();

    /* renamed from: d */
    public final long f25115d;

    /* renamed from: e */
    public final long f25116e;

    /* renamed from: f */
    public final long f25117f;

    /* renamed from: g */
    public final long f25118g;

    /* renamed from: h */
    public final long f25119h;

    /* renamed from: androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata$a */
    public class C4513a implements Parcelable.Creator<MotionPhotoMetadata> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata[] newArray(int i14) {
            return new MotionPhotoMetadata[i14];
        }
    }

    public /* synthetic */ MotionPhotoMetadata(Parcel parcel, C4513a c4513a) {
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
        if (obj != null && MotionPhotoMetadata.class == obj.getClass()) {
            MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
            if (this.f25115d == motionPhotoMetadata.f25115d && this.f25116e == motionPhotoMetadata.f25116e && this.f25117f == motionPhotoMetadata.f25117f && this.f25118g == motionPhotoMetadata.f25118g && this.f25119h == motionPhotoMetadata.f25119h) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + C62657g.m194991a(this.f25115d)) * 31) + C62657g.m194991a(this.f25116e)) * 31) + C62657g.m194991a(this.f25117f)) * 31) + C62657g.m194991a(this.f25118g)) * 31) + C62657g.m194991a(this.f25119h);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f25115d + ", photoSize=" + this.f25116e + ", photoPresentationTimestampUs=" + this.f25117f + ", videoStartPosition=" + this.f25118g + ", videoSize=" + this.f25119h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeLong(this.f25115d);
        parcel.writeLong(this.f25116e);
        parcel.writeLong(this.f25117f);
        parcel.writeLong(this.f25118g);
        parcel.writeLong(this.f25119h);
    }

    public MotionPhotoMetadata(long j14, long j15, long j16, long j17, long j18) {
        this.f25115d = j14;
        this.f25116e = j15;
        this.f25117f = j16;
        this.f25118g = j17;
        this.f25119h = j18;
    }

    public MotionPhotoMetadata(Parcel parcel) {
        this.f25115d = parcel.readLong();
        this.f25116e = parcel.readLong();
        this.f25117f = parcel.readLong();
        this.f25118g = parcel.readLong();
        this.f25119h = parcel.readLong();
    }
}
