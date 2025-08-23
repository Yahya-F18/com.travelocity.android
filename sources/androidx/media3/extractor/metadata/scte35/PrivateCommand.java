package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;

/* loaded from: classes12.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new C4517a();

    /* renamed from: d */
    public final long f25127d;

    /* renamed from: e */
    public final long f25128e;

    /* renamed from: f */
    public final byte[] f25129f;

    /* renamed from: androidx.media3.extractor.metadata.scte35.PrivateCommand$a */
    public class C4517a implements Parcelable.Creator<PrivateCommand> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrivateCommand[] newArray(int i14) {
            return new PrivateCommand[i14];
        }
    }

    public /* synthetic */ PrivateCommand(Parcel parcel, C4517a c4517a) {
        this(parcel);
    }

    /* renamed from: a */
    public static PrivateCommand m21640a(C4212y c4212y, int i14, long j14) {
        long jM19390J = c4212y.m19390J();
        int i15 = i14 - 4;
        byte[] bArr = new byte[i15];
        c4212y.m19415l(bArr, 0, i15);
        return new PrivateCommand(jM19390J, bArr, j14);
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f25127d + ", identifier= " + this.f25128e + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeLong(this.f25127d);
        parcel.writeLong(this.f25128e);
        parcel.writeByteArray(this.f25129f);
    }

    public PrivateCommand(long j14, byte[] bArr, long j15) {
        this.f25127d = j15;
        this.f25128e = j14;
        this.f25129f = bArr;
    }

    public PrivateCommand(Parcel parcel) {
        this.f25127d = parcel.readLong();
        this.f25128e = parcel.readLong();
        this.f25129f = (byte[]) C4197k0.m19260i(parcel.createByteArray());
    }
}
