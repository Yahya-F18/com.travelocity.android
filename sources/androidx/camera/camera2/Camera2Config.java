package androidx.camera.camera2;

import androidx.annotation.NonNull;
import p558r.C63491c;
import p590s.InterfaceC66915b;
import p590s.InterfaceC66916c;
import p590s.InterfaceC66924k;

/* loaded from: classes.dex */
public final class Camera2Config {

    public static final class DefaultProvider {
        @NonNull
        public C63491c getCameraXConfig() {
            return Camera2Config.m5939a();
        }
    }

    @NonNull
    /* renamed from: a */
    public static C63491c m5939a() {
        InterfaceC66916c interfaceC66916c = new InterfaceC66916c() { // from class: q.a
        };
        InterfaceC66915b interfaceC66915b = new InterfaceC66915b() { // from class: q.b
        };
        return new C63491c.a().m197660c(interfaceC66916c).m197661d(interfaceC66915b).m197664g(new InterfaceC66924k() { // from class: q.c
        }).m197658a();
    }
}
