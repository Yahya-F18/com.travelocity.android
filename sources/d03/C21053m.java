package d03;

import android.content.SharedPreferences;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;
import z03.InterfaceC86436a;

/* compiled from: UniversalLoginModule_ProvidesStorageRepositoryFactory.java */
/* renamed from: d03.m */
/* loaded from: classes15.dex */
public final class C21053m implements InterfaceC86007c<InterfaceC86436a> {

    /* renamed from: a */
    public final C21044d f72737a;

    /* renamed from: b */
    public final InterfaceC83974a<SharedPreferences> f72738b;

    public C21053m(C21044d c21044d, InterfaceC83974a<SharedPreferences> interfaceC83974a) {
        this.f72737a = c21044d;
        this.f72738b = interfaceC83974a;
    }

    /* renamed from: a */
    public static C21053m m61851a(C21044d c21044d, InterfaceC83974a<SharedPreferences> interfaceC83974a) {
        return new C21053m(c21044d, interfaceC83974a);
    }

    /* renamed from: c */
    public static InterfaceC86436a m61852c(C21044d c21044d, SharedPreferences sharedPreferences) {
        return (InterfaceC86436a) C86010f.m270122e(c21044d.m61829i(sharedPreferences));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC86436a get() {
        return m61852c(this.f72737a, this.f72738b.get());
    }
}
