package nr3;

import xr3.InterfaceC83892a;
import xr3.InterfaceC83893b;

/* compiled from: EntryPoints.java */
/* renamed from: nr3.a */
/* loaded from: classes11.dex */
public final class C55922a {
    /* renamed from: a */
    public static <T> T m174487a(Object obj, Class<T> cls) {
        if (obj instanceof InterfaceC83892a) {
            return cls.cast(obj);
        }
        if (obj instanceof InterfaceC83893b) {
            return (T) m174487a(((InterfaceC83893b) obj).generatedComponent(), cls);
        }
        throw new IllegalStateException(String.format("Given component holder %s does not implement %s or %s", obj.getClass(), InterfaceC83892a.class, InterfaceC83893b.class));
    }
}
