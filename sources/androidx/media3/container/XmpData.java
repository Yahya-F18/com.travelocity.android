package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class XmpData implements Metadata.Entry {
    public static final Parcelable.Creator<XmpData> CREATOR = new C4218a();

    /* renamed from: d */
    public final byte[] f23087d;

    /* renamed from: androidx.media3.container.XmpData$a */
    public class C4218a implements Parcelable.Creator<XmpData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public XmpData createFromParcel(Parcel parcel) {
            return new XmpData(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public XmpData[] newArray(int i14) {
            return new XmpData[i14];
        }
    }

    public /* synthetic */ XmpData(Parcel parcel, C4218a c4218a) {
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
        if (obj == null || XmpData.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f23087d, ((XmpData) obj).f23087d);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f23087d);
    }

    public String toString() {
        return "XMP: " + C4197k0.m19292s1(this.f23087d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeByteArray(this.f23087d);
    }

    public XmpData(Parcel parcel) {
        this.f23087d = (byte[]) C4197k0.m19260i(parcel.createByteArray());
    }
}
