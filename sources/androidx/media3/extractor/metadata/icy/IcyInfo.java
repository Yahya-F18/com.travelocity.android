package androidx.media3.extractor.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C4171b;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new C4501a();

    /* renamed from: d */
    public final byte[] f25073d;

    /* renamed from: e */
    public final String f25074e;

    /* renamed from: f */
    public final String f25075f;

    /* renamed from: androidx.media3.extractor.metadata.icy.IcyInfo$a */
    public class C4501a implements Parcelable.Creator<IcyInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyInfo createFromParcel(Parcel parcel) {
            return new IcyInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyInfo[] newArray(int i14) {
            return new IcyInfo[i14];
        }
    }

    public IcyInfo(byte[] bArr, String str, String str2) {
        this.f25073d = bArr;
        this.f25074e = str;
        this.f25075f = str2;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* renamed from: E0 */
    public void mo18846E0(C4171b.b bVar) {
        String str = this.f25074e;
        if (str != null) {
            bVar.m19030l0(str);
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
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f25073d, ((IcyInfo) obj).f25073d);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f25073d);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f25074e, this.f25075f, Integer.valueOf(this.f25073d.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeByteArray(this.f25073d);
        parcel.writeString(this.f25074e);
        parcel.writeString(this.f25075f);
    }

    public IcyInfo(Parcel parcel) {
        this.f25073d = (byte[]) C4176a.m19074e(parcel.createByteArray());
        this.f25074e = parcel.readString();
        this.f25075f = parcel.readString();
    }
}
