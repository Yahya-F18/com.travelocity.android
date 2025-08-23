package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;

/* loaded from: classes12.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new C4512a();

    /* renamed from: e */
    public final String f25113e;

    /* renamed from: f */
    public final String f25114f;

    /* renamed from: androidx.media3.extractor.metadata.id3.UrlLinkFrame$a */
    public class C4512a implements Parcelable.Creator<UrlLinkFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UrlLinkFrame createFromParcel(Parcel parcel) {
            return new UrlLinkFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UrlLinkFrame[] newArray(int i14) {
            return new UrlLinkFrame[i14];
        }
    }

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.f25113e = str2;
        this.f25114f = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && UrlLinkFrame.class == obj.getClass()) {
            UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
            if (this.f25099d.equals(urlLinkFrame.f25099d) && C4197k0.m19242c(this.f25113e, urlLinkFrame.f25113e) && C4197k0.m19242c(this.f25114f, urlLinkFrame.f25114f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f25099d.hashCode()) * 31;
        String str = this.f25113e;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25114f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f25099d + ": url=" + this.f25114f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25099d);
        parcel.writeString(this.f25113e);
        parcel.writeString(this.f25114f);
    }

    public UrlLinkFrame(Parcel parcel) {
        super((String) C4197k0.m19260i(parcel.readString()));
        this.f25113e = parcel.readString();
        this.f25114f = (String) C4197k0.m19260i(parcel.readString());
    }
}
