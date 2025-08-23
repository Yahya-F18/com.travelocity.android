package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = new C4503a();

    /* renamed from: e */
    public final byte[] f25080e;

    /* renamed from: androidx.media3.extractor.metadata.id3.BinaryFrame$a */
    public class C4503a implements Parcelable.Creator<BinaryFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BinaryFrame createFromParcel(Parcel parcel) {
            return new BinaryFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BinaryFrame[] newArray(int i14) {
            return new BinaryFrame[i14];
        }
    }

    public BinaryFrame(String str, byte[] bArr) {
        super(str);
        this.f25080e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && BinaryFrame.class == obj.getClass()) {
            BinaryFrame binaryFrame = (BinaryFrame) obj;
            if (this.f25099d.equals(binaryFrame.f25099d) && Arrays.equals(this.f25080e, binaryFrame.f25080e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f25099d.hashCode()) * 31) + Arrays.hashCode(this.f25080e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25099d);
        parcel.writeByteArray(this.f25080e);
    }

    public BinaryFrame(Parcel parcel) {
        super((String) C4197k0.m19260i(parcel.readString()));
        this.f25080e = (byte[]) C4197k0.m19260i(parcel.createByteArray());
    }
}
