package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.C4197k0;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;

/* loaded from: classes.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new C4164a();

    /* renamed from: g */
    public static final String f22715g = C4197k0.m19193E0(0);

    /* renamed from: h */
    public static final String f22716h = C4197k0.m19193E0(1);

    /* renamed from: i */
    public static final String f22717i = C4197k0.m19193E0(2);

    /* renamed from: d */
    public final int f22718d;

    /* renamed from: e */
    public final int f22719e;

    /* renamed from: f */
    public final int f22720f;

    /* renamed from: androidx.media3.common.StreamKey$a */
    public class C4164a implements Parcelable.Creator<StreamKey> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int i14) {
            return new StreamKey[i14];
        }
    }

    public StreamKey(Parcel parcel) {
        this.f22718d = parcel.readInt();
        this.f22719e = parcel.readInt();
        this.f22720f = parcel.readInt();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i14 = this.f22718d - streamKey.f22718d;
        return (i14 == 0 && (i14 = this.f22719e - streamKey.f22719e) == 0) ? this.f22720f - streamKey.f22720f : i14;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StreamKey.class == obj.getClass()) {
            StreamKey streamKey = (StreamKey) obj;
            if (this.f22718d == streamKey.f22718d && this.f22719e == streamKey.f22719e && this.f22720f == streamKey.f22720f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f22718d * 31) + this.f22719e) * 31) + this.f22720f;
    }

    public String toString() {
        return this.f22718d + TypeaheadConstants.DOT_VALUE + this.f22719e + TypeaheadConstants.DOT_VALUE + this.f22720f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(this.f22718d);
        parcel.writeInt(this.f22719e);
        parcel.writeInt(this.f22720f);
    }
}
