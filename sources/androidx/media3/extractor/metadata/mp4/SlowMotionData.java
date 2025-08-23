package androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.extractor.metadata.mp4.SlowMotionData;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import mm3.C52605m;
import nm3.AbstractC55475b0;

/* loaded from: classes12.dex */
public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new C4515a();

    /* renamed from: d */
    public final List<Segment> f25120d;

    public static final class Segment implements Parcelable {

        /* renamed from: d */
        public final long f25122d;

        /* renamed from: e */
        public final long f25123e;

        /* renamed from: f */
        public final int f25124f;

        /* renamed from: g */
        public static final Comparator<Segment> f25121g = new Comparator() { // from class: o6.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                SlowMotionData.Segment segment = (SlowMotionData.Segment) obj;
                SlowMotionData.Segment segment2 = (SlowMotionData.Segment) obj2;
                return AbstractC55475b0.m172742k().mo172744e(segment.f25122d, segment2.f25122d).mo172744e(segment.f25123e, segment2.f25123e).mo172743d(segment.f25124f, segment2.f25124f).mo172749j();
            }
        };
        public static final Parcelable.Creator<Segment> CREATOR = new C4514a();

        /* renamed from: androidx.media3.extractor.metadata.mp4.SlowMotionData$Segment$a */
        public class C4514a implements Parcelable.Creator<Segment> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Segment createFromParcel(Parcel parcel) {
                return new Segment(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Segment[] newArray(int i14) {
                return new Segment[i14];
            }
        }

        public Segment(long j14, long j15, int i14) {
            C4176a.m19070a(j14 < j15);
            this.f25122d = j14;
            this.f25123e = j15;
            this.f25124f = i14;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && Segment.class == obj.getClass()) {
                Segment segment = (Segment) obj;
                if (this.f25122d == segment.f25122d && this.f25123e == segment.f25123e && this.f25124f == segment.f25124f) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return C52605m.m165272b(Long.valueOf(this.f25122d), Long.valueOf(this.f25123e), Integer.valueOf(this.f25124f));
        }

        public String toString() {
            return C4197k0.m19196G("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f25122d), Long.valueOf(this.f25123e), Integer.valueOf(this.f25124f));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeLong(this.f25122d);
            parcel.writeLong(this.f25123e);
            parcel.writeInt(this.f25124f);
        }
    }

    /* renamed from: androidx.media3.extractor.metadata.mp4.SlowMotionData$a */
    public class C4515a implements Parcelable.Creator<SlowMotionData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SlowMotionData createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, Segment.class.getClassLoader());
            return new SlowMotionData(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SlowMotionData[] newArray(int i14) {
            return new SlowMotionData[i14];
        }
    }

    public SlowMotionData(List<Segment> list) {
        this.f25120d = list;
        C4176a.m19070a(!m21632a(list));
    }

    /* renamed from: a */
    public static boolean m21632a(List<Segment> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j14 = list.get(0).f25123e;
        for (int i14 = 1; i14 < list.size(); i14++) {
            if (list.get(i14).f25122d < j14) {
                return true;
            }
            j14 = list.get(i14).f25123e;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SlowMotionData.class != obj.getClass()) {
            return false;
        }
        return this.f25120d.equals(((SlowMotionData) obj).f25120d);
    }

    public int hashCode() {
        return this.f25120d.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f25120d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeList(this.f25120d);
    }
}
