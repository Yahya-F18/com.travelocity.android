package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new C4509a();

    /* renamed from: e */
    public final int f25103e;

    /* renamed from: f */
    public final int f25104f;

    /* renamed from: g */
    public final int f25105g;

    /* renamed from: h */
    public final int[] f25106h;

    /* renamed from: i */
    public final int[] f25107i;

    /* renamed from: androidx.media3.extractor.metadata.id3.MlltFrame$a */
    public class C4509a implements Parcelable.Creator<MlltFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MlltFrame[] newArray(int i14) {
            return new MlltFrame[i14];
        }
    }

    public MlltFrame(int i14, int i15, int i16, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f25103e = i14;
        this.f25104f = i15;
        this.f25105g = i16;
        this.f25106h = iArr;
        this.f25107i = iArr2;
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MlltFrame.class == obj.getClass()) {
            MlltFrame mlltFrame = (MlltFrame) obj;
            if (this.f25103e == mlltFrame.f25103e && this.f25104f == mlltFrame.f25104f && this.f25105g == mlltFrame.f25105g && Arrays.equals(this.f25106h, mlltFrame.f25106h) && Arrays.equals(this.f25107i, mlltFrame.f25107i)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f25103e) * 31) + this.f25104f) * 31) + this.f25105g) * 31) + Arrays.hashCode(this.f25106h)) * 31) + Arrays.hashCode(this.f25107i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(this.f25103e);
        parcel.writeInt(this.f25104f);
        parcel.writeInt(this.f25105g);
        parcel.writeIntArray(this.f25106h);
        parcel.writeIntArray(this.f25107i);
    }

    public MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f25103e = parcel.readInt();
        this.f25104f = parcel.readInt();
        this.f25105g = parcel.readInt();
        this.f25106h = (int[]) C4197k0.m19260i(parcel.createIntArray());
        this.f25107i = (int[]) C4197k0.m19260i(parcel.createIntArray());
    }
}
