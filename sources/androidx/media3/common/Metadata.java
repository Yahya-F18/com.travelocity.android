package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C4171b;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;
import java.util.List;
import qm3.C62657g;

/* loaded from: classes.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new C4162a();

    /* renamed from: d */
    public final Entry[] f22700d;

    /* renamed from: e */
    public final long f22701e;

    /* renamed from: androidx.media3.common.Metadata$a */
    public class C4162a implements Parcelable.Creator<Metadata> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Metadata[] newArray(int i14) {
            return new Metadata[i14];
        }
    }

    public Metadata(Entry... entryArr) {
        this(-9223372036854775807L, entryArr);
    }

    /* renamed from: a */
    public Metadata m18841a(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata(this.f22701e, (Entry[]) C4197k0.m19227V0(this.f22700d, entryArr));
    }

    /* renamed from: b */
    public Metadata m18842b(Metadata metadata) {
        return metadata == null ? this : m18841a(metadata.f22700d);
    }

    /* renamed from: c */
    public Metadata m18843c(long j14) {
        return this.f22701e == j14 ? this : new Metadata(j14, this.f22700d);
    }

    /* renamed from: d */
    public Entry m18844d(int i14) {
        return this.f22700d[i14];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public int m18845e() {
        return this.f22700d.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Metadata.class == obj.getClass()) {
            Metadata metadata = (Metadata) obj;
            if (Arrays.equals(this.f22700d, metadata.f22700d) && this.f22701e == metadata.f22701e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f22700d) * 31) + C62657g.m194991a(this.f22701e);
    }

    public String toString() {
        String str;
        StringBuilder sb4 = new StringBuilder();
        sb4.append("entries=");
        sb4.append(Arrays.toString(this.f22700d));
        if (this.f22701e == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f22701e;
        }
        sb4.append(str);
        return sb4.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(this.f22700d.length);
        for (Entry entry : this.f22700d) {
            parcel.writeParcelable(entry, 0);
        }
        parcel.writeLong(this.f22701e);
    }

    public Metadata(long j14, Entry... entryArr) {
        this.f22701e = j14;
        this.f22700d = entryArr;
    }

    public Metadata(List<? extends Entry> list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(long j14, List<? extends Entry> list) {
        this(j14, (Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(Parcel parcel) {
        this.f22700d = new Entry[parcel.readInt()];
        int i14 = 0;
        while (true) {
            Entry[] entryArr = this.f22700d;
            if (i14 < entryArr.length) {
                entryArr[i14] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
                i14++;
            } else {
                this.f22701e = parcel.readLong();
                return;
            }
        }
    }

    public interface Entry extends Parcelable {
        /* renamed from: J */
        default byte[] mo18847J() {
            return null;
        }

        /* renamed from: Z */
        default C4165a mo18848Z() {
            return null;
        }

        /* renamed from: E0 */
        default void mo18846E0(C4171b.b bVar) {
        }
    }
}
