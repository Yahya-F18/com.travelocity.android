package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new C4507a();

    /* renamed from: e */
    public final String f25095e;

    /* renamed from: f */
    public final String f25096f;

    /* renamed from: g */
    public final String f25097g;

    /* renamed from: h */
    public final byte[] f25098h;

    /* renamed from: androidx.media3.extractor.metadata.id3.GeobFrame$a */
    public class C4507a implements Parcelable.Creator<GeobFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GeobFrame[] newArray(int i14) {
            return new GeobFrame[i14];
        }
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f25095e = str;
        this.f25096f = str2;
        this.f25097g = str3;
        this.f25098h = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && GeobFrame.class == obj.getClass()) {
            GeobFrame geobFrame = (GeobFrame) obj;
            if (C4197k0.m19242c(this.f25095e, geobFrame.f25095e) && C4197k0.m19242c(this.f25096f, geobFrame.f25096f) && C4197k0.m19242c(this.f25097g, geobFrame.f25097g) && Arrays.equals(this.f25098h, geobFrame.f25098h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f25095e;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25096f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25097g;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f25098h);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f25099d + ": mimeType=" + this.f25095e + ", filename=" + this.f25096f + ", description=" + this.f25097g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25095e);
        parcel.writeString(this.f25096f);
        parcel.writeString(this.f25097g);
        parcel.writeByteArray(this.f25098h);
    }

    public GeobFrame(Parcel parcel) {
        super("GEOB");
        this.f25095e = (String) C4197k0.m19260i(parcel.readString());
        this.f25096f = (String) C4197k0.m19260i(parcel.readString());
        this.f25097g = (String) C4197k0.m19260i(parcel.readString());
        this.f25098h = (byte[]) C4197k0.m19260i(parcel.createByteArray());
    }
}
