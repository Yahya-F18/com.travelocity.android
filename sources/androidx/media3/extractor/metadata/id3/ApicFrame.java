package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C4171b;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new C4502a();

    /* renamed from: e */
    public final String f25076e;

    /* renamed from: f */
    public final String f25077f;

    /* renamed from: g */
    public final int f25078g;

    /* renamed from: h */
    public final byte[] f25079h;

    /* renamed from: androidx.media3.extractor.metadata.id3.ApicFrame$a */
    public class C4502a implements Parcelable.Creator<ApicFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApicFrame[] newArray(int i14) {
            return new ApicFrame[i14];
        }
    }

    public ApicFrame(String str, String str2, int i14, byte[] bArr) {
        super("APIC");
        this.f25076e = str;
        this.f25077f = str2;
        this.f25078g = i14;
        this.f25079h = bArr;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* renamed from: E0 */
    public void mo18846E0(C4171b.b bVar) {
        bVar.m19001I(this.f25079h, this.f25078g);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ApicFrame.class == obj.getClass()) {
            ApicFrame apicFrame = (ApicFrame) obj;
            if (this.f25078g == apicFrame.f25078g && C4197k0.m19242c(this.f25076e, apicFrame.f25076e) && C4197k0.m19242c(this.f25077f, apicFrame.f25077f) && Arrays.equals(this.f25079h, apicFrame.f25079h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i14 = (527 + this.f25078g) * 31;
        String str = this.f25076e;
        int iHashCode = (i14 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25077f;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f25079h);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f25099d + ": mimeType=" + this.f25076e + ", description=" + this.f25077f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25076e);
        parcel.writeString(this.f25077f);
        parcel.writeInt(this.f25078g);
        parcel.writeByteArray(this.f25079h);
    }

    public ApicFrame(Parcel parcel) {
        super("APIC");
        this.f25076e = (String) C4197k0.m19260i(parcel.readString());
        this.f25077f = parcel.readString();
        this.f25078g = parcel.readInt();
        this.f25079h = (byte[]) C4197k0.m19260i(parcel.createByteArray());
    }
}
