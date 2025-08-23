package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C4171b;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4197k0;
import mm3.C52594c;

@Deprecated
/* loaded from: classes12.dex */
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new C4499a();

    /* renamed from: d */
    public final String f25065d;

    /* renamed from: e */
    public final String f25066e;

    /* renamed from: androidx.media3.extractor.metadata.flac.VorbisComment$a */
    public class C4499a implements Parcelable.Creator<VorbisComment> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VorbisComment createFromParcel(Parcel parcel) {
            return new VorbisComment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VorbisComment[] newArray(int i14) {
            return new VorbisComment[i14];
        }
    }

    public VorbisComment(String str, String str2) {
        this.f25065d = C52594c.m165222f(str);
        this.f25066e = str2;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* renamed from: E0 */
    public void mo18846E0(C4171b.b bVar) {
        String str = this.f25065d;
        str.getClass();
        switch (str) {
            case "ALBUM":
                bVar.m19006N(this.f25066e);
                break;
            case "TITLE":
                bVar.m19030l0(this.f25066e);
                break;
            case "DESCRIPTION":
                bVar.m19013U(this.f25066e);
                break;
            case "ALBUMARTIST":
                bVar.m19005M(this.f25066e);
                break;
            case "ARTIST":
                bVar.m19007O(this.f25066e);
                break;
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
        if (obj != null && getClass() == obj.getClass()) {
            VorbisComment vorbisComment = (VorbisComment) obj;
            if (this.f25065d.equals(vorbisComment.f25065d) && this.f25066e.equals(vorbisComment.f25066e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f25065d.hashCode()) * 31) + this.f25066e.hashCode();
    }

    public String toString() {
        return "VC: " + this.f25065d + "=" + this.f25066e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25065d);
        parcel.writeString(this.f25066e);
    }

    public VorbisComment(Parcel parcel) {
        this.f25065d = (String) C4197k0.m19260i(parcel.readString());
        this.f25066e = (String) C4197k0.m19260i(parcel.readString());
    }
}
