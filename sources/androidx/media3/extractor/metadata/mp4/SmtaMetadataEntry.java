package androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import qm3.C62653c;

/* loaded from: classes12.dex */
public final class SmtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<SmtaMetadataEntry> CREATOR = new C4516a();

    /* renamed from: d */
    public final float f25125d;

    /* renamed from: e */
    public final int f25126e;

    /* renamed from: androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry$a */
    public class C4516a implements Parcelable.Creator<SmtaMetadataEntry> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SmtaMetadataEntry createFromParcel(Parcel parcel) {
            return new SmtaMetadataEntry(parcel, (C4516a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmtaMetadataEntry[] newArray(int i14) {
            return new SmtaMetadataEntry[i14];
        }
    }

    public /* synthetic */ SmtaMetadataEntry(Parcel parcel, C4516a c4516a) {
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
        if (obj != null && SmtaMetadataEntry.class == obj.getClass()) {
            SmtaMetadataEntry smtaMetadataEntry = (SmtaMetadataEntry) obj;
            if (this.f25125d == smtaMetadataEntry.f25125d && this.f25126e == smtaMetadataEntry.f25126e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + C62653c.m194976a(this.f25125d)) * 31) + this.f25126e;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f25125d + ", svcTemporalLayerCount=" + this.f25126e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeFloat(this.f25125d);
        parcel.writeInt(this.f25126e);
    }

    public SmtaMetadataEntry(float f14, int i14) {
        this.f25125d = f14;
        this.f25126e = i14;
    }

    public SmtaMetadataEntry(Parcel parcel) {
        this.f25125d = parcel.readFloat();
        this.f25126e = parcel.readInt();
    }
}
