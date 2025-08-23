package com.google.android.play.core.appupdate.internal;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.d */
/* loaded from: classes10.dex */
public final class C19133d implements InterfaceC19135f {

    /* renamed from: c */
    public static final Object f63265c = new Object();

    /* renamed from: a */
    public volatile InterfaceC19135f f63266a;

    /* renamed from: b */
    public volatile Object f63267b = f63265c;

    public C19133d(InterfaceC19135f interfaceC19135f) {
        this.f63266a = interfaceC19135f;
    }

    /* renamed from: a */
    public static InterfaceC19135f m52167a(InterfaceC19135f interfaceC19135f) {
        interfaceC19135f.getClass();
        return interfaceC19135f instanceof C19133d ? interfaceC19135f : new C19133d(interfaceC19135f);
    }

    @Override // com.google.android.play.core.appupdate.internal.InterfaceC19135f
    public final Object zza() {
        Object objZza;
        Object obj = this.f63267b;
        Object obj2 = f63265c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.f63267b;
                if (objZza == obj2) {
                    objZza = this.f63266a.zza();
                    Object obj3 = this.f63267b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.f63267b = objZza;
                    this.f63266a = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return objZza;
    }
}
