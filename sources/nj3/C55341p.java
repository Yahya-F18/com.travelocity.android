package nj3;

import ij3.AbstractC34822k;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: JdkDeserializers.java */
/* renamed from: nj3.p */
/* loaded from: classes10.dex */
public class C55341p {

    /* renamed from: a */
    public static final HashSet<String> f219120a = new HashSet<>();

    static {
        Class[] clsArr = {UUID.class, AtomicBoolean.class, AtomicInteger.class, AtomicLong.class, StackTraceElement.class, ByteBuffer.class, Void.class};
        for (int i14 = 0; i14 < 7; i14++) {
            f219120a.add(clsArr[i14].getName());
        }
        for (Class<?> cls : AbstractC55340o.m172317A0()) {
            f219120a.add(cls.getName());
        }
    }

    /* renamed from: a */
    public static AbstractC34822k<?> m172326a(Class<?> cls, String str) {
        if (!f219120a.contains(str)) {
            return null;
        }
        AbstractC55340o<?> abstractC55340oM172318z0 = AbstractC55340o.m172318z0(cls);
        if (abstractC55340oM172318z0 != null) {
            return abstractC55340oM172318z0;
        }
        if (cls == UUID.class) {
            return new C55337m0();
        }
        if (cls == StackTraceElement.class) {
            return new C55351z();
        }
        if (cls == AtomicBoolean.class) {
            return new C55314b();
        }
        if (cls == AtomicInteger.class) {
            return new C55316c();
        }
        if (cls == AtomicLong.class) {
            return new C55318d();
        }
        if (cls == ByteBuffer.class) {
            return new C55324g();
        }
        if (cls == Void.class) {
            return C55346u.f219144h;
        }
        return null;
    }
}
