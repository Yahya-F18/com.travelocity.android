package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p200e5.C24011i;
import p200e5.C24025v;

/* loaded from: classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new C4161a();

    /* renamed from: d */
    public final SchemeData[] f22688d;

    /* renamed from: e */
    public int f22689e;

    /* renamed from: f */
    public final String f22690f;

    /* renamed from: g */
    public final int f22691g;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new C4160a();

        /* renamed from: d */
        public int f22692d;

        /* renamed from: e */
        public final UUID f22693e;

        /* renamed from: f */
        public final String f22694f;

        /* renamed from: g */
        public final String f22695g;

        /* renamed from: h */
        public final byte[] f22696h;

        /* renamed from: androidx.media3.common.DrmInitData$SchemeData$a */
        public class C4160a implements Parcelable.Creator<SchemeData> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SchemeData[] newArray(int i14) {
                return new SchemeData[i14];
            }
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        /* renamed from: a */
        public SchemeData m18834a(byte[] bArr) {
            return new SchemeData(this.f22693e, this.f22694f, this.f22695g, bArr);
        }

        /* renamed from: b */
        public boolean m18835b() {
            return this.f22696h != null;
        }

        /* renamed from: c */
        public boolean m18836c(UUID uuid) {
            return C24011i.f84491a.equals(this.f22693e) || uuid.equals(this.f22693e);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return C4197k0.m19242c(this.f22694f, schemeData.f22694f) && C4197k0.m19242c(this.f22695g, schemeData.f22695g) && C4197k0.m19242c(this.f22693e, schemeData.f22693e) && Arrays.equals(this.f22696h, schemeData.f22696h);
        }

        public int hashCode() {
            if (this.f22692d == 0) {
                int iHashCode = this.f22693e.hashCode() * 31;
                String str = this.f22694f;
                this.f22692d = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f22695g.hashCode()) * 31) + Arrays.hashCode(this.f22696h);
            }
            return this.f22692d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeLong(this.f22693e.getMostSignificantBits());
            parcel.writeLong(this.f22693e.getLeastSignificantBits());
            parcel.writeString(this.f22694f);
            parcel.writeString(this.f22695g);
            parcel.writeByteArray(this.f22696h);
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            this.f22693e = (UUID) C4176a.m19074e(uuid);
            this.f22694f = str;
            this.f22695g = C24025v.m70767s((String) C4176a.m19074e(str2));
            this.f22696h = bArr;
        }

        public SchemeData(Parcel parcel) {
            this.f22693e = new UUID(parcel.readLong(), parcel.readLong());
            this.f22694f = parcel.readString();
            this.f22695g = (String) C4197k0.m19260i(parcel.readString());
            this.f22696h = parcel.createByteArray();
        }
    }

    /* renamed from: androidx.media3.common.DrmInitData$a */
    public class C4161a implements Parcelable.Creator<DrmInitData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DrmInitData[] newArray(int i14) {
            return new DrmInitData[i14];
        }
    }

    public DrmInitData(List<SchemeData> list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    /* renamed from: b */
    public static boolean m18828b(ArrayList<SchemeData> arrayList, int i14, UUID uuid) {
        for (int i15 = 0; i15 < i14; i15++) {
            if (arrayList.get(i15).f22693e.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static DrmInitData m18829d(DrmInitData drmInitData, DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f22690f;
            for (SchemeData schemeData : drmInitData.f22688d) {
                if (schemeData.m18835b()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f22690f;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f22688d) {
                if (schemeData2.m18835b() && !m18828b(arrayList, size, schemeData2.f22693e)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = C24011i.f84491a;
        return uuid.equals(schemeData.f22693e) ? uuid.equals(schemeData2.f22693e) ? 0 : 1 : schemeData.f22693e.compareTo(schemeData2.f22693e);
    }

    /* renamed from: c */
    public DrmInitData m18831c(String str) {
        return C4197k0.m19242c(this.f22690f, str) ? this : new DrmInitData(str, false, this.f22688d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public SchemeData m18832e(int i14) {
        return this.f22688d[i14];
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DrmInitData.class == obj.getClass()) {
            DrmInitData drmInitData = (DrmInitData) obj;
            if (C4197k0.m19242c(this.f22690f, drmInitData.f22690f) && Arrays.equals(this.f22688d, drmInitData.f22688d)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public DrmInitData m18833f(DrmInitData drmInitData) {
        String str;
        String str2 = this.f22690f;
        C4176a.m19076g(str2 == null || (str = drmInitData.f22690f) == null || TextUtils.equals(str2, str));
        String str3 = this.f22690f;
        if (str3 == null) {
            str3 = drmInitData.f22690f;
        }
        return new DrmInitData(str3, (SchemeData[]) C4197k0.m19227V0(this.f22688d, drmInitData.f22688d));
    }

    public int hashCode() {
        if (this.f22689e == 0) {
            String str = this.f22690f;
            this.f22689e = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f22688d);
        }
        return this.f22689e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f22690f);
        parcel.writeTypedArray(this.f22688d, 0);
    }

    public DrmInitData(String str, List<SchemeData> list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    public DrmInitData(String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    public DrmInitData(String str, boolean z14, SchemeData... schemeDataArr) {
        this.f22690f = str;
        schemeDataArr = z14 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f22688d = schemeDataArr;
        this.f22691g = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    public DrmInitData(Parcel parcel) {
        this.f22690f = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) C4197k0.m19260i((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f22688d = schemeDataArr;
        this.f22691g = schemeDataArr.length;
    }
}
