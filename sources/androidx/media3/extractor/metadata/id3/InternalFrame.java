package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;

/* loaded from: classes12.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new C4508a();

    /* renamed from: e */
    public final String f25100e;

    /* renamed from: f */
    public final String f25101f;

    /* renamed from: g */
    public final String f25102g;

    /* renamed from: androidx.media3.extractor.metadata.id3.InternalFrame$a */
    public class C4508a implements Parcelable.Creator<InternalFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InternalFrame[] newArray(int i14) {
            return new InternalFrame[i14];
        }
    }

    public InternalFrame(String str, String str2, String str3) {
        super("----");
        this.f25100e = str;
        this.f25101f = str2;
        this.f25102g = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && InternalFrame.class == obj.getClass()) {
            InternalFrame internalFrame = (InternalFrame) obj;
            if (C4197k0.m19242c(this.f25101f, internalFrame.f25101f) && C4197k0.m19242c(this.f25100e, internalFrame.f25100e) && C4197k0.m19242c(this.f25102g, internalFrame.f25102g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f25100e;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25101f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25102g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f25099d + ": domain=" + this.f25100e + ", description=" + this.f25101f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25099d);
        parcel.writeString(this.f25100e);
        parcel.writeString(this.f25102g);
    }

    public InternalFrame(Parcel parcel) {
        super("----");
        this.f25100e = (String) C4197k0.m19260i(parcel.readString());
        this.f25101f = (String) C4197k0.m19260i(parcel.readString());
        this.f25102g = (String) C4197k0.m19260i(parcel.readString());
    }
}
