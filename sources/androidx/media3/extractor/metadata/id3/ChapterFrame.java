package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new C4504a();

    /* renamed from: e */
    public final String f25081e;

    /* renamed from: f */
    public final int f25082f;

    /* renamed from: g */
    public final int f25083g;

    /* renamed from: h */
    public final long f25084h;

    /* renamed from: i */
    public final long f25085i;

    /* renamed from: j */
    public final Id3Frame[] f25086j;

    /* renamed from: androidx.media3.extractor.metadata.id3.ChapterFrame$a */
    public class C4504a implements Parcelable.Creator<ChapterFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterFrame[] newArray(int i14) {
            return new ChapterFrame[i14];
        }
    }

    public ChapterFrame(String str, int i14, int i15, long j14, long j15, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.f25081e = str;
        this.f25082f = i14;
        this.f25083g = i15;
        this.f25084h = j14;
        this.f25085i = j15;
        this.f25086j = id3FrameArr;
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ChapterFrame.class == obj.getClass()) {
            ChapterFrame chapterFrame = (ChapterFrame) obj;
            if (this.f25082f == chapterFrame.f25082f && this.f25083g == chapterFrame.f25083g && this.f25084h == chapterFrame.f25084h && this.f25085i == chapterFrame.f25085i && C4197k0.m19242c(this.f25081e, chapterFrame.f25081e) && Arrays.equals(this.f25086j, chapterFrame.f25086j)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i14 = (((((((527 + this.f25082f) * 31) + this.f25083g) * 31) + ((int) this.f25084h)) * 31) + ((int) this.f25085i)) * 31;
        String str = this.f25081e;
        return i14 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25081e);
        parcel.writeInt(this.f25082f);
        parcel.writeInt(this.f25083g);
        parcel.writeLong(this.f25084h);
        parcel.writeLong(this.f25085i);
        parcel.writeInt(this.f25086j.length);
        for (Id3Frame id3Frame : this.f25086j) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterFrame(Parcel parcel) {
        super("CHAP");
        this.f25081e = (String) C4197k0.m19260i(parcel.readString());
        this.f25082f = parcel.readInt();
        this.f25083g = parcel.readInt();
        this.f25084h = parcel.readLong();
        this.f25085i = parcel.readLong();
        int i14 = parcel.readInt();
        this.f25086j = new Id3Frame[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            this.f25086j[i15] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
