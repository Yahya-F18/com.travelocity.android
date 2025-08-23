package p233f8;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.C1737a;
import androidx.versionedparcelable.VersionedParcel;
import java.lang.reflect.Method;

/* compiled from: VersionedParcelParcel.java */
/* renamed from: f8.b */
/* loaded from: classes12.dex */
public class C26512b extends VersionedParcel {

    /* renamed from: d */
    public final SparseIntArray f96776d;

    /* renamed from: e */
    public final Parcel f96777e;

    /* renamed from: f */
    public final int f96778f;

    /* renamed from: g */
    public final int f96779g;

    /* renamed from: h */
    public final String f96780h;

    /* renamed from: i */
    public int f96781i;

    /* renamed from: j */
    public int f96782j;

    /* renamed from: k */
    public int f96783k;

    public C26512b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C1737a(), new C1737a(), new C1737a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: A */
    public void mo23115A(byte[] bArr) {
        if (bArr == null) {
            this.f96777e.writeInt(-1);
        } else {
            this.f96777e.writeInt(bArr.length);
            this.f96777e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: C */
    public void mo23117C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f96777e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: E */
    public void mo23119E(int i14) {
        this.f96777e.writeInt(i14);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: G */
    public void mo23121G(Parcelable parcelable) {
        this.f96777e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: I */
    public void mo23123I(String str) {
        this.f96777e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo23129a() {
        int i14 = this.f96781i;
        if (i14 >= 0) {
            int i15 = this.f96776d.get(i14);
            int iDataPosition = this.f96777e.dataPosition();
            this.f96777e.setDataPosition(i15);
            this.f96777e.writeInt(iDataPosition - i15);
            this.f96777e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public VersionedParcel mo23130b() {
        Parcel parcel = this.f96777e;
        int iDataPosition = parcel.dataPosition();
        int i14 = this.f96782j;
        if (i14 == this.f96778f) {
            i14 = this.f96779g;
        }
        return new C26512b(parcel, iDataPosition, i14, this.f96780h + "  ", this.f26633a, this.f26634b, this.f26635c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public boolean mo23135g() {
        return this.f96777e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: i */
    public byte[] mo23137i() {
        int i14 = this.f96777e.readInt();
        if (i14 < 0) {
            return null;
        }
        byte[] bArr = new byte[i14];
        this.f96777e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: k */
    public CharSequence mo23139k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f96777e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: m */
    public boolean mo23141m(int i14) {
        while (this.f96782j < this.f96779g) {
            int i15 = this.f96783k;
            if (i15 == i14) {
                return true;
            }
            if (String.valueOf(i15).compareTo(String.valueOf(i14)) > 0) {
                return false;
            }
            this.f96777e.setDataPosition(this.f96782j);
            int i16 = this.f96777e.readInt();
            this.f96783k = this.f96777e.readInt();
            this.f96782j += i16;
        }
        return this.f96783k == i14;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: o */
    public int mo23143o() {
        return this.f96777e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: q */
    public <T extends Parcelable> T mo23145q() {
        return (T) this.f96777e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: s */
    public String mo23147s() {
        return this.f96777e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: w */
    public void mo23151w(int i14) {
        mo23129a();
        this.f96781i = i14;
        this.f96776d.put(i14, this.f96777e.dataPosition());
        mo23119E(0);
        mo23119E(i14);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: y */
    public void mo23153y(boolean z14) {
        this.f96777e.writeInt(z14 ? 1 : 0);
    }

    public C26512b(Parcel parcel, int i14, int i15, String str, C1737a<String, Method> c1737a, C1737a<String, Method> c1737a2, C1737a<String, Class> c1737a3) {
        super(c1737a, c1737a2, c1737a3);
        this.f96776d = new SparseIntArray();
        this.f96781i = -1;
        this.f96783k = -1;
        this.f96777e = parcel;
        this.f96778f = i14;
        this.f96779g = i15;
        this.f96782j = i14;
        this.f96780h = str;
    }
}
