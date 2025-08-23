package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new C4214a();

    /* renamed from: d */
    public final String f23078d;

    /* renamed from: e */
    public final byte[] f23079e;

    /* renamed from: f */
    public final int f23080f;

    /* renamed from: g */
    public final int f23081g;

    /* renamed from: androidx.media3.container.MdtaMetadataEntry$a */
    public class C4214a implements Parcelable.Creator<MdtaMetadataEntry> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry[] newArray(int i14) {
            return new MdtaMetadataEntry[i14];
        }
    }

    public /* synthetic */ MdtaMetadataEntry(Parcel parcel, C4214a c4214a) {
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
        if (obj != null && MdtaMetadataEntry.class == obj.getClass()) {
            MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
            if (this.f23078d.equals(mdtaMetadataEntry.f23078d) && Arrays.equals(this.f23079e, mdtaMetadataEntry.f23079e) && this.f23080f == mdtaMetadataEntry.f23080f && this.f23081g == mdtaMetadataEntry.f23081g) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f23078d.hashCode()) * 31) + Arrays.hashCode(this.f23079e)) * 31) + this.f23080f) * 31) + this.f23081g;
    }

    public String toString() {
        int i14 = this.f23081g;
        return "mdta: key=" + this.f23078d + ", value=" + (i14 != 1 ? i14 != 23 ? i14 != 67 ? C4197k0.m19292s1(this.f23079e) : String.valueOf(C4197k0.m19295t1(this.f23079e)) : String.valueOf(C4197k0.m19289r1(this.f23079e)) : C4197k0.m19198H(this.f23079e));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f23078d);
        parcel.writeByteArray(this.f23079e);
        parcel.writeInt(this.f23080f);
        parcel.writeInt(this.f23081g);
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i14, int i15) {
        this.f23078d = str;
        this.f23079e = bArr;
        this.f23080f = i14;
        this.f23081g = i15;
    }

    public MdtaMetadataEntry(Parcel parcel) {
        this.f23078d = (String) C4197k0.m19260i(parcel.readString());
        this.f23079e = (byte[]) C4197k0.m19260i(parcel.createByteArray());
        this.f23080f = parcel.readInt();
        this.f23081g = parcel.readInt();
    }
}
