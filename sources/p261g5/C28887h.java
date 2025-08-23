package p261g5;

import android.os.Bundle;
import androidx.media3.common.util.C4197k0;

/* compiled from: TextEmphasisSpan.java */
/* renamed from: g5.h */
/* loaded from: classes.dex */
public final class C28887h implements InterfaceC28884e {

    /* renamed from: d */
    public static final String f107163d = C4197k0.m19193E0(0);

    /* renamed from: e */
    public static final String f107164e = C4197k0.m19193E0(1);

    /* renamed from: f */
    public static final String f107165f = C4197k0.m19193E0(2);

    /* renamed from: a */
    public int f107166a;

    /* renamed from: b */
    public int f107167b;

    /* renamed from: c */
    public final int f107168c;

    public C28887h(int i14, int i15, int i16) {
        this.f107166a = i14;
        this.f107167b = i15;
        this.f107168c = i16;
    }

    /* renamed from: a */
    public static C28887h m86042a(Bundle bundle) {
        return new C28887h(bundle.getInt(f107163d), bundle.getInt(f107164e), bundle.getInt(f107165f));
    }

    /* renamed from: b */
    public Bundle m86043b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f107163d, this.f107166a);
        bundle.putInt(f107164e, this.f107167b);
        bundle.putInt(f107165f, this.f107168c);
        return bundle;
    }
}
