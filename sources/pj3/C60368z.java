package pj3;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* compiled from: MemberKey.java */
/* renamed from: pj3.z */
/* loaded from: classes10.dex */
public final class C60368z {

    /* renamed from: c */
    public static final Class<?>[] f240091c = new Class[0];

    /* renamed from: a */
    public final String f240092a;

    /* renamed from: b */
    public final Class<?>[] f240093b;

    public C60368z(Method method) {
        this(method.getName(), method.getParameterTypes());
    }

    /* renamed from: a */
    public int m188600a() {
        return this.f240093b.length;
    }

    /* renamed from: b */
    public String m188601b() {
        return this.f240092a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C60368z.class) {
            return false;
        }
        C60368z c60368z = (C60368z) obj;
        if (!this.f240092a.equals(c60368z.f240092a)) {
            return false;
        }
        Class<?>[] clsArr = c60368z.f240093b;
        int length = this.f240093b.length;
        if (clsArr.length != length) {
            return false;
        }
        for (int i14 = 0; i14 < length; i14++) {
            if (clsArr[i14] != this.f240093b[i14]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.f240092a.hashCode() + this.f240093b.length;
    }

    public String toString() {
        return this.f240092a + "(" + this.f240093b.length + "-args)";
    }

    public C60368z(Constructor<?> constructor) {
        this("", constructor.getParameterTypes());
    }

    public C60368z(String str, Class<?>[] clsArr) {
        this.f240092a = str;
        this.f240093b = clsArr == null ? f240091c : clsArr;
    }
}
