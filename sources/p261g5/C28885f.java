package p261g5;

import android.os.Bundle;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;

/* compiled from: RubySpan.java */
/* renamed from: g5.f */
/* loaded from: classes.dex */
public final class C28885f implements InterfaceC28884e {

    /* renamed from: c */
    public static final String f107159c = C4197k0.m19193E0(0);

    /* renamed from: d */
    public static final String f107160d = C4197k0.m19193E0(1);

    /* renamed from: a */
    public final String f107161a;

    /* renamed from: b */
    public final int f107162b;

    public C28885f(String str, int i14) {
        this.f107161a = str;
        this.f107162b = i14;
    }

    /* renamed from: a */
    public static C28885f m86039a(Bundle bundle) {
        return new C28885f((String) C4176a.m19074e(bundle.getString(f107159c)), bundle.getInt(f107160d));
    }

    /* renamed from: b */
    public Bundle m86040b() {
        Bundle bundle = new Bundle();
        bundle.putString(f107159c, this.f107161a);
        bundle.putInt(f107160d, this.f107162b);
        return bundle;
    }
}
