package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C4171b;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.util.Arrays;
import mm3.C52597e;
import p200e5.C24025v;

/* loaded from: classes12.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new C4498a();

    /* renamed from: d */
    public final int f25057d;

    /* renamed from: e */
    public final String f25058e;

    /* renamed from: f */
    public final String f25059f;

    /* renamed from: g */
    public final int f25060g;

    /* renamed from: h */
    public final int f25061h;

    /* renamed from: i */
    public final int f25062i;

    /* renamed from: j */
    public final int f25063j;

    /* renamed from: k */
    public final byte[] f25064k;

    /* renamed from: androidx.media3.extractor.metadata.flac.PictureFrame$a */
    public class C4498a implements Parcelable.Creator<PictureFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PictureFrame[] newArray(int i14) {
            return new PictureFrame[i14];
        }
    }

    public PictureFrame(int i14, String str, String str2, int i15, int i16, int i17, int i18, byte[] bArr) {
        this.f25057d = i14;
        this.f25058e = str;
        this.f25059f = str2;
        this.f25060g = i15;
        this.f25061h = i16;
        this.f25062i = i17;
        this.f25063j = i18;
        this.f25064k = bArr;
    }

    /* renamed from: a */
    public static PictureFrame m21597a(C4212y c4212y) {
        int iM19420q = c4212y.m19420q();
        String strM70767s = C24025v.m70767s(c4212y.m19386F(c4212y.m19420q(), C52597e.f210588a));
        String strM19385E = c4212y.m19385E(c4212y.m19420q());
        int iM19420q2 = c4212y.m19420q();
        int iM19420q3 = c4212y.m19420q();
        int iM19420q4 = c4212y.m19420q();
        int iM19420q5 = c4212y.m19420q();
        int iM19420q6 = c4212y.m19420q();
        byte[] bArr = new byte[iM19420q6];
        c4212y.m19415l(bArr, 0, iM19420q6);
        return new PictureFrame(iM19420q, strM70767s, strM19385E, iM19420q2, iM19420q3, iM19420q4, iM19420q5, bArr);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* renamed from: E0 */
    public void mo18846E0(C4171b.b bVar) {
        bVar.m19001I(this.f25064k, this.f25057d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PictureFrame.class == obj.getClass()) {
            PictureFrame pictureFrame = (PictureFrame) obj;
            if (this.f25057d == pictureFrame.f25057d && this.f25058e.equals(pictureFrame.f25058e) && this.f25059f.equals(pictureFrame.f25059f) && this.f25060g == pictureFrame.f25060g && this.f25061h == pictureFrame.f25061h && this.f25062i == pictureFrame.f25062i && this.f25063j == pictureFrame.f25063j && Arrays.equals(this.f25064k, pictureFrame.f25064k)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f25057d) * 31) + this.f25058e.hashCode()) * 31) + this.f25059f.hashCode()) * 31) + this.f25060g) * 31) + this.f25061h) * 31) + this.f25062i) * 31) + this.f25063j) * 31) + Arrays.hashCode(this.f25064k);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f25058e + ", description=" + this.f25059f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(this.f25057d);
        parcel.writeString(this.f25058e);
        parcel.writeString(this.f25059f);
        parcel.writeInt(this.f25060g);
        parcel.writeInt(this.f25061h);
        parcel.writeInt(this.f25062i);
        parcel.writeInt(this.f25063j);
        parcel.writeByteArray(this.f25064k);
    }

    public PictureFrame(Parcel parcel) {
        this.f25057d = parcel.readInt();
        this.f25058e = (String) C4197k0.m19260i(parcel.readString());
        this.f25059f = (String) C4197k0.m19260i(parcel.readString());
        this.f25060g = parcel.readInt();
        this.f25061h = parcel.readInt();
        this.f25062i = parcel.readInt();
        this.f25063j = parcel.readInt();
        this.f25064k = (byte[]) C4197k0.m19260i(parcel.createByteArray());
    }
}
