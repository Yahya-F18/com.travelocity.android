package d03;

import android.content.Context;
import android.content.SharedPreferences;
import h03.InterfaceC31154a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: UniversalLoginModule_ProvidesSharedPreferencesFactory.java */
/* renamed from: d03.j */
/* loaded from: classes15.dex */
public final class C21050j implements InterfaceC86007c<SharedPreferences> {

    /* renamed from: a */
    public final C21044d f72730a;

    /* renamed from: b */
    public final InterfaceC83974a<Context> f72731b;

    /* renamed from: c */
    public final InterfaceC83974a<InterfaceC31154a> f72732c;

    public C21050j(C21044d c21044d, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<InterfaceC31154a> interfaceC83974a2) {
        this.f72730a = c21044d;
        this.f72731b = interfaceC83974a;
        this.f72732c = interfaceC83974a2;
    }

    /* renamed from: a */
    public static C21050j m61842a(C21044d c21044d, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<InterfaceC31154a> interfaceC83974a2) {
        return new C21050j(c21044d, interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: c */
    public static SharedPreferences m61843c(C21044d c21044d, Context context, InterfaceC31154a interfaceC31154a) {
        return (SharedPreferences) C86010f.m270122e(c21044d.m61826f(context, interfaceC31154a));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SharedPreferences get() {
        return m61843c(this.f72730a, this.f72731b.get(), this.f72732c.get());
    }
}
