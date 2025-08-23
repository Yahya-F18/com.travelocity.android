package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new C4505a();

    /* renamed from: e */
    public final String f25087e;

    /* renamed from: f */
    public final boolean f25088f;

    /* renamed from: g */
    public final boolean f25089g;

    /* renamed from: h */
    public final String[] f25090h;

    /* renamed from: i */
    public final Id3Frame[] f25091i;

    /* renamed from: androidx.media3.extractor.metadata.id3.ChapterTocFrame$a */
    public class C4505a implements Parcelable.Creator<ChapterTocFrame> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame[] newArray(int i14) {
            return new ChapterTocFrame[i14];
        }
    }

    public ChapterTocFrame(String str, boolean z14, boolean z15, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.f25087e = str;
        this.f25088f = z14;
        this.f25089g = z15;
        this.f25090h = strArr;
        this.f25091i = id3FrameArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ChapterTocFrame.class == obj.getClass()) {
            ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
            if (this.f25088f == chapterTocFrame.f25088f && this.f25089g == chapterTocFrame.f25089g && C4197k0.m19242c(this.f25087e, chapterTocFrame.f25087e) && Arrays.equals(this.f25090h, chapterTocFrame.f25090h) && Arrays.equals(this.f25091i, chapterTocFrame.f25091i)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i14 = (((527 + (this.f25088f ? 1 : 0)) * 31) + (this.f25089g ? 1 : 0)) * 31;
        String str = this.f25087e;
        return i14 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f25087e);
        parcel.writeByte(this.f25088f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25089g ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f25090h);
        parcel.writeInt(this.f25091i.length);
        for (Id3Frame id3Frame : this.f25091i) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        this.f25087e = (String) C4197k0.m19260i(parcel.readString());
        this.f25088f = parcel.readByte() != 0;
        this.f25089g = parcel.readByte() != 0;
        this.f25090h = (String[]) C4197k0.m19260i(parcel.createStringArray());
        int i14 = parcel.readInt();
        this.f25091i = new Id3Frame[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            this.f25091i[i15] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
