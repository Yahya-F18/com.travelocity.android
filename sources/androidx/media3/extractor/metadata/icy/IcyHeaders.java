package androidx.media3.extractor.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C4171b;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;

/* loaded from: classes12.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new C4500a();

    /* renamed from: d */
    public final int f25067d;

    /* renamed from: e */
    public final String f25068e;

    /* renamed from: f */
    public final String f25069f;

    /* renamed from: g */
    public final String f25070g;

    /* renamed from: h */
    public final boolean f25071h;

    /* renamed from: i */
    public final int f25072i;

    /* renamed from: androidx.media3.extractor.metadata.icy.IcyHeaders$a */
    public class C4500a implements Parcelable.Creator<IcyHeaders> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyHeaders[] newArray(int i14) {
            return new IcyHeaders[i14];
        }
    }

    public IcyHeaders(int i14, String str, String str2, String str3, boolean z14, int i15) {
        C4176a.m19070a(i15 == -1 || i15 > 0);
        this.f25067d = i14;
        this.f25068e = str;
        this.f25069f = str2;
        this.f25070g = str3;
        this.f25071h = z14;
        this.f25072i = i15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.media3.extractor.metadata.icy.IcyHeaders m21602a(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r13) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.metadata.icy.IcyHeaders.m21602a(java.util.Map):androidx.media3.extractor.metadata.icy.IcyHeaders");
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* renamed from: E0 */
    public void mo18846E0(C4171b.b bVar) {
        String str = this.f25069f;
        if (str != null) {
            bVar.m19028j0(str);
        }
        String str2 = this.f25068e;
        if (str2 != null) {
            bVar.m19018Z(str2);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && IcyHeaders.class == obj.getClass()) {
            IcyHeaders icyHeaders = (IcyHeaders) obj;
            if (this.f25067d == icyHeaders.f25067d && C4197k0.m19242c(this.f25068e, icyHeaders.f25068e) && C4197k0.m19242c(this.f25069f, icyHeaders.f25069f) && C4197k0.m19242c(this.f25070g, icyHeaders.f25070g) && this.f25071h == icyHeaders.f25071h && this.f25072i == icyHeaders.f25072i) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i14 = (527 + this.f25067d) * 31;
        String str = this.f25068e;
        int iHashCode = (i14 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25069f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25070g;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f25071h ? 1 : 0)) * 31) + this.f25072i;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f25069f + "\", genre=\"" + this.f25068e + "\", bitrate=" + this.f25067d + ", metadataInterval=" + this.f25072i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(this.f25067d);
        parcel.writeString(this.f25068e);
        parcel.writeString(this.f25069f);
        parcel.writeString(this.f25070g);
        C4197k0.m19310y1(parcel, this.f25071h);
        parcel.writeInt(this.f25072i);
    }

    public IcyHeaders(Parcel parcel) {
        this.f25067d = parcel.readInt();
        this.f25068e = parcel.readString();
        this.f25069f = parcel.readString();
        this.f25070g = parcel.readString();
        this.f25071h = C4197k0.m19238a1(parcel);
        this.f25072i = parcel.readInt();
    }
}
