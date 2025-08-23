package sj3;

import aj3.InterfaceC1135e0;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import hj3.C32273q;
import ij3.InterfaceC34815d;
import java.io.IOException;

/* compiled from: TypeSerializer.java */
/* renamed from: sj3.h */
/* loaded from: classes10.dex */
public abstract class AbstractC68912h {

    /* compiled from: TypeSerializer.java */
    /* renamed from: sj3.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f276053a;

        static {
            int[] iArr = new int[InterfaceC1135e0.a.values().length];
            f276053a = iArr;
            try {
                iArr[InterfaceC1135e0.a.EXISTING_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f276053a[InterfaceC1135e0.a.EXTERNAL_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f276053a[InterfaceC1135e0.a.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f276053a[InterfaceC1135e0.a.WRAPPER_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f276053a[InterfaceC1135e0.a.WRAPPER_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public abstract AbstractC68912h mo215319a(InterfaceC34815d interfaceC34815d);

    /* renamed from: b */
    public abstract String mo215320b();

    /* renamed from: c */
    public abstract InterfaceC1135e0.a mo215321c();

    /* renamed from: d */
    public C18756c m215322d(Object obj, EnumC6659j enumC6659j) {
        C18756c c18756c = new C18756c(obj, enumC6659j);
        int i14 = a.f276053a[mo215321c().ordinal()];
        if (i14 == 1) {
            c18756c.f61047e = C18756c.a.PAYLOAD_PROPERTY;
            c18756c.f61046d = mo215320b();
            return c18756c;
        }
        if (i14 == 2) {
            c18756c.f61047e = C18756c.a.PARENT_PROPERTY;
            c18756c.f61046d = mo215320b();
            return c18756c;
        }
        if (i14 == 3) {
            c18756c.f61047e = C18756c.a.METADATA_PROPERTY;
            c18756c.f61046d = mo215320b();
            return c18756c;
        }
        if (i14 == 4) {
            c18756c.f61047e = C18756c.a.WRAPPER_ARRAY;
            return c18756c;
        }
        if (i14 != 5) {
            C32273q.m95602c();
            return c18756c;
        }
        c18756c.f61047e = C18756c.a.WRAPPER_OBJECT;
        return c18756c;
    }

    /* renamed from: e */
    public C18756c m215323e(Object obj, EnumC6659j enumC6659j, Object obj2) {
        C18756c c18756cM215322d = m215322d(obj, enumC6659j);
        c18756cM215322d.f61045c = obj2;
        return c18756cM215322d;
    }

    /* renamed from: f */
    public C18756c m215324f(Object obj, Class<?> cls, EnumC6659j enumC6659j) {
        C18756c c18756cM215322d = m215322d(obj, enumC6659j);
        c18756cM215322d.f61044b = cls;
        return c18756cM215322d;
    }

    /* renamed from: g */
    public abstract C18756c mo215325g(AbstractC6655f abstractC6655f, C18756c c18756c) throws IOException;

    /* renamed from: h */
    public abstract C18756c mo215326h(AbstractC6655f abstractC6655f, C18756c c18756c) throws IOException;
}
