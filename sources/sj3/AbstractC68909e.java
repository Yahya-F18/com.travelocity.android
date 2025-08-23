package sj3;

import aj3.InterfaceC1135e0;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.InterfaceC34815d;
import java.io.IOException;

/* compiled from: TypeDeserializer.java */
/* renamed from: sj3.e */
/* loaded from: classes10.dex */
public abstract class AbstractC68909e {

    /* compiled from: TypeDeserializer.java */
    /* renamed from: sj3.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f276052a;

        static {
            int[] iArr = new int[EnumC6659j.values().length];
            f276052a = iArr;
            try {
                iArr[EnumC6659j.VALUE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f276052a[EnumC6659j.VALUE_NUMBER_INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f276052a[EnumC6659j.VALUE_NUMBER_FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f276052a[EnumC6659j.VALUE_TRUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f276052a[EnumC6659j.VALUE_FALSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static Object m215292a(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j) throws IOException {
        return m215293b(abstractC6657h, abstractC34818g, abstractC34821j.m104054r());
    }

    /* renamed from: b */
    public static Object m215293b(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Class<?> cls) throws IOException {
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g == null) {
            return null;
        }
        int i14 = a.f276052a[enumC6659jMo28929g.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                if (i14 != 3) {
                    if (i14 != 4) {
                        if (i14 == 5 && cls.isAssignableFrom(Boolean.class)) {
                            return Boolean.FALSE;
                        }
                    } else if (cls.isAssignableFrom(Boolean.class)) {
                        return Boolean.TRUE;
                    }
                } else if (cls.isAssignableFrom(Double.class)) {
                    return Double.valueOf(abstractC6657h.mo4106J());
                }
            } else if (cls.isAssignableFrom(Integer.class)) {
                return Integer.valueOf(abstractC6657h.mo4111Y());
            }
        } else if (cls.isAssignableFrom(String.class)) {
            return abstractC6657h.mo4132q0();
        }
        return null;
    }

    /* renamed from: c */
    public abstract Object mo215294c(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException;

    /* renamed from: d */
    public abstract Object mo215295d(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException;

    /* renamed from: e */
    public abstract Object mo215296e(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException;

    /* renamed from: f */
    public abstract Object mo215297f(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException;

    /* renamed from: g */
    public abstract AbstractC68909e mo215298g(InterfaceC34815d interfaceC34815d);

    /* renamed from: h */
    public abstract Class<?> mo215299h();

    /* renamed from: i */
    public abstract String mo215300i();

    /* renamed from: j */
    public abstract InterfaceC68910f mo215301j();

    /* renamed from: l */
    public abstract InterfaceC1135e0.a mo215302l();

    /* renamed from: m */
    public boolean mo215303m() {
        return mo215299h() != null;
    }
}
