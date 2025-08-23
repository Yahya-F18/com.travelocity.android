package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = new C4510a();

    /* renamed from: e */
    public final String f25108e;

    /* renamed from: f */
    public final byte[] f25109f;

    /* renamed from: androidx.media3.extractor.metadata.id3.PrivFrame$a */
    public class C4510a implements Parcelable.Creator<PrivFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PrivFrame createFromParcel(Parcel parcel) {
            return new PrivFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrivFrame[] newArray(int i14) {
            return new PrivFrame[i14];
        }
    }

    public PrivFrame(String str, byte[] bArr) {
        super("PRIV");
        this.f25108e = str;
        this.f25109f = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PrivFrame.class == obj.getClass()) {
            PrivFrame privFrame = (PrivFrame) obj;
            if (C4197k0.m19242c(this.f25108e, privFrame.f25108e) && Arrays.equals(this.f25109f, privFrame.f25109f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f25108e;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f25109f);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f25099d + ": owner=" + this.f25108e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25108e);
        parcel.writeByteArray(this.f25109f);
    }

    public PrivFrame(Parcel parcel) {
        super("PRIV");
        this.f25108e = (String) C4197k0.m19260i(parcel.readString());
        this.f25109f = (byte[]) C4197k0.m19260i(parcel.createByteArray());
    }
}
