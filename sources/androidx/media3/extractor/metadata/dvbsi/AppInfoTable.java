package androidx.media3.extractor.metadata.dvbsi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;

/* loaded from: classes12.dex */
public final class AppInfoTable implements Metadata.Entry {
    public static final Parcelable.Creator<AppInfoTable> CREATOR = new C4496a();

    /* renamed from: d */
    public final int f25047d;

    /* renamed from: e */
    public final String f25048e;

    /* renamed from: androidx.media3.extractor.metadata.dvbsi.AppInfoTable$a */
    public class C4496a implements Parcelable.Creator<AppInfoTable> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppInfoTable createFromParcel(Parcel parcel) {
            return new AppInfoTable(parcel.readInt(), (String) C4176a.m19074e(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppInfoTable[] newArray(int i14) {
            return new AppInfoTable[i14];
        }
    }

    public AppInfoTable(int i14, String str) {
        this.f25047d = i14;
        this.f25048e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "Ait(controlCode=" + this.f25047d + ",url=" + this.f25048e + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25048e);
        parcel.writeInt(this.f25047d);
    }
}
