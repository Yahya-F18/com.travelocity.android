package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;

/* loaded from: classes12.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new C4506a();

    /* renamed from: e */
    public final String f25092e;

    /* renamed from: f */
    public final String f25093f;

    /* renamed from: g */
    public final String f25094g;

    /* renamed from: androidx.media3.extractor.metadata.id3.CommentFrame$a */
    public class C4506a implements Parcelable.Creator<CommentFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommentFrame createFromParcel(Parcel parcel) {
            return new CommentFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommentFrame[] newArray(int i14) {
            return new CommentFrame[i14];
        }
    }

    public CommentFrame(String str, String str2, String str3) {
        super("COMM");
        this.f25092e = str;
        this.f25093f = str2;
        this.f25094g = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && CommentFrame.class == obj.getClass()) {
            CommentFrame commentFrame = (CommentFrame) obj;
            if (C4197k0.m19242c(this.f25093f, commentFrame.f25093f) && C4197k0.m19242c(this.f25092e, commentFrame.f25092e) && C4197k0.m19242c(this.f25094g, commentFrame.f25094g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f25092e;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25093f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25094g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f25099d + ": language=" + this.f25092e + ", description=" + this.f25093f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25099d);
        parcel.writeString(this.f25092e);
        parcel.writeString(this.f25094g);
    }

    public CommentFrame(Parcel parcel) {
        super("COMM");
        this.f25092e = (String) C4197k0.m19260i(parcel.readString());
        this.f25093f = (String) C4197k0.m19260i(parcel.readString());
        this.f25094g = (String) C4197k0.m19260i(parcel.readString());
    }
}
