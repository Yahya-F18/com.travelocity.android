package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.AbstractC4020m0;
import androidx.view.AbstractC4126q;
import java.util.ArrayList;
import java.util.Map;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new C3955a();

    /* renamed from: d */
    public final int[] f21960d;

    /* renamed from: e */
    public final ArrayList<String> f21961e;

    /* renamed from: f */
    public final int[] f21962f;

    /* renamed from: g */
    public final int[] f21963g;

    /* renamed from: h */
    public final int f21964h;

    /* renamed from: i */
    public final String f21965i;

    /* renamed from: j */
    public final int f21966j;

    /* renamed from: k */
    public final int f21967k;

    /* renamed from: l */
    public final CharSequence f21968l;

    /* renamed from: m */
    public final int f21969m;

    /* renamed from: n */
    public final CharSequence f21970n;

    /* renamed from: o */
    public final ArrayList<String> f21971o;

    /* renamed from: p */
    public final ArrayList<String> f21972p;

    /* renamed from: q */
    public final boolean f21973q;

    /* renamed from: androidx.fragment.app.BackStackRecordState$a */
    public class C3955a implements Parcelable.Creator<BackStackRecordState> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i14) {
            return new BackStackRecordState[i14];
        }
    }

    public BackStackRecordState(C3995a c3995a) {
        int size = c3995a.f22227c.size();
        this.f21960d = new int[size * 6];
        if (!c3995a.f22233i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f21961e = new ArrayList<>(size);
        this.f21962f = new int[size];
        this.f21963g = new int[size];
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            AbstractC4020m0.a aVar = c3995a.f22227c.get(i15);
            int i16 = i14 + 1;
            this.f21960d[i14] = aVar.f22244a;
            ArrayList<String> arrayList = this.f21961e;
            Fragment fragment = aVar.f22245b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f21960d;
            iArr[i16] = aVar.f22246c ? 1 : 0;
            iArr[i14 + 2] = aVar.f22247d;
            iArr[i14 + 3] = aVar.f22248e;
            int i17 = i14 + 5;
            iArr[i14 + 4] = aVar.f22249f;
            i14 += 6;
            iArr[i17] = aVar.f22250g;
            this.f21962f[i15] = aVar.f22251h.ordinal();
            this.f21963g[i15] = aVar.f22252i.ordinal();
        }
        this.f21964h = c3995a.f22232h;
        this.f21965i = c3995a.f22235k;
        this.f21966j = c3995a.f22125v;
        this.f21967k = c3995a.f22236l;
        this.f21968l = c3995a.f22237m;
        this.f21969m = c3995a.f22238n;
        this.f21970n = c3995a.f22239o;
        this.f21971o = c3995a.f22240p;
        this.f21972p = c3995a.f22241q;
        this.f21973q = c3995a.f22242r;
    }

    /* renamed from: a */
    public final void m18030a(@NonNull C3995a c3995a) {
        int i14 = 0;
        int i15 = 0;
        while (true) {
            boolean z14 = true;
            if (i14 >= this.f21960d.length) {
                c3995a.f22232h = this.f21964h;
                c3995a.f22235k = this.f21965i;
                c3995a.f22233i = true;
                c3995a.f22236l = this.f21967k;
                c3995a.f22237m = this.f21968l;
                c3995a.f22238n = this.f21969m;
                c3995a.f22239o = this.f21970n;
                c3995a.f22240p = this.f21971o;
                c3995a.f22241q = this.f21972p;
                c3995a.f22242r = this.f21973q;
                return;
            }
            AbstractC4020m0.a aVar = new AbstractC4020m0.a();
            int i16 = i14 + 1;
            aVar.f22244a = this.f21960d[i14];
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Instantiate " + c3995a + " op #" + i15 + " base fragment #" + this.f21960d[i16]);
            }
            aVar.f22251h = AbstractC4126q.b.values()[this.f21962f[i15]];
            aVar.f22252i = AbstractC4126q.b.values()[this.f21963g[i15]];
            int[] iArr = this.f21960d;
            int i17 = i14 + 2;
            if (iArr[i16] == 0) {
                z14 = false;
            }
            aVar.f22246c = z14;
            int i18 = iArr[i17];
            aVar.f22247d = i18;
            int i19 = iArr[i14 + 3];
            aVar.f22248e = i19;
            int i24 = i14 + 5;
            int i25 = iArr[i14 + 4];
            aVar.f22249f = i25;
            i14 += 6;
            int i26 = iArr[i24];
            aVar.f22250g = i26;
            c3995a.f22228d = i18;
            c3995a.f22229e = i19;
            c3995a.f22230f = i25;
            c3995a.f22231g = i26;
            c3995a.m18383f(aVar);
            i15++;
        }
    }

    @NonNull
    /* renamed from: b */
    public C3995a m18031b(@NonNull FragmentManager fragmentManager) {
        C3995a c3995a = new C3995a(fragmentManager);
        m18030a(c3995a);
        c3995a.f22125v = this.f21966j;
        for (int i14 = 0; i14 < this.f21961e.size(); i14++) {
            String str = this.f21961e.get(i14);
            if (str != null) {
                c3995a.f22227c.get(i14).f22245b = fragmentManager.m18166k0(str);
            }
        }
        c3995a.m18239A(1);
        return c3995a;
    }

    @NonNull
    /* renamed from: c */
    public C3995a m18032c(@NonNull FragmentManager fragmentManager, @NonNull Map<String, Fragment> map) {
        C3995a c3995a = new C3995a(fragmentManager);
        m18030a(c3995a);
        for (int i14 = 0; i14 < this.f21961e.size(); i14++) {
            String str = this.f21961e.get(i14);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.f21965i + " failed due to missing saved state for Fragment (" + str + ")");
                }
                c3995a.f22227c.get(i14).f22245b = fragment;
            }
        }
        return c3995a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeIntArray(this.f21960d);
        parcel.writeStringList(this.f21961e);
        parcel.writeIntArray(this.f21962f);
        parcel.writeIntArray(this.f21963g);
        parcel.writeInt(this.f21964h);
        parcel.writeString(this.f21965i);
        parcel.writeInt(this.f21966j);
        parcel.writeInt(this.f21967k);
        TextUtils.writeToParcel(this.f21968l, parcel, 0);
        parcel.writeInt(this.f21969m);
        TextUtils.writeToParcel(this.f21970n, parcel, 0);
        parcel.writeStringList(this.f21971o);
        parcel.writeStringList(this.f21972p);
        parcel.writeInt(this.f21973q ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.f21960d = parcel.createIntArray();
        this.f21961e = parcel.createStringArrayList();
        this.f21962f = parcel.createIntArray();
        this.f21963g = parcel.createIntArray();
        this.f21964h = parcel.readInt();
        this.f21965i = parcel.readString();
        this.f21966j = parcel.readInt();
        this.f21967k = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f21968l = (CharSequence) creator.createFromParcel(parcel);
        this.f21969m = parcel.readInt();
        this.f21970n = (CharSequence) creator.createFromParcel(parcel);
        this.f21971o = parcel.createStringArrayList();
        this.f21972p = parcel.createStringArrayList();
        this.f21973q = parcel.readInt() != 0;
    }
}
