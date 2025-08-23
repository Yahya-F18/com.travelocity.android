package or3;

import android.content.ComponentCallbacks2;
import android.content.Context;
import java.lang.annotation.Annotation;
import nr3.C55922a;
import rr3.C65912a;
import xr3.C83895d;
import xr3.InterfaceC83893b;
import xr3.InterfaceC83894c;
import xr3.InterfaceC83896e;

/* compiled from: EarlyEntryPoints.java */
/* renamed from: or3.c */
/* loaded from: classes11.dex */
public final class C58287c {
    /* renamed from: a */
    public static <T> T m182402a(Context context, Class<T> cls) {
        ComponentCallbacks2 componentCallbacks2M206905a = C65912a.m206905a(context);
        C83895d.m264097d(componentCallbacks2M206905a instanceof InterfaceC83894c, "Expected application to implement GeneratedComponentManagerHolder. Check that you're passing in an application context that uses Hilt. Application class found: %s", componentCallbacks2M206905a.getClass());
        InterfaceC83893b<?> interfaceC83893bComponentManager = ((InterfaceC83894c) componentCallbacks2M206905a).componentManager();
        if (!(interfaceC83893bComponentManager instanceof InterfaceC83896e)) {
            return (T) C55922a.m174487a(componentCallbacks2M206905a, cls);
        }
        C83895d.m264097d(m182403b(cls, InterfaceC58286b.class), "%s should be called with EntryPoints.get() rather than EarlyEntryPoints.get()", cls.getCanonicalName());
        return cls.cast(((InterfaceC83896e) interfaceC83893bComponentManager).m264098l());
    }

    /* renamed from: b */
    public static boolean m182403b(Class<?> cls, Class<? extends Annotation> cls2) {
        for (Annotation annotation : cls.getAnnotations()) {
            if (annotation.annotationType().equals(cls2)) {
                return true;
            }
        }
        return false;
    }
}
