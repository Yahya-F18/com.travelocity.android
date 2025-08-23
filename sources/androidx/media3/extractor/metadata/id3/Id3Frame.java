package androidx.media3.extractor.metadata.id3;

import androidx.media3.common.Metadata;

/* loaded from: classes12.dex */
public abstract class Id3Frame implements Metadata.Entry {

    /* renamed from: d */
    public final String f25099d;

    public Id3Frame(String str) {
        this.f25099d = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f25099d;
    }
}
