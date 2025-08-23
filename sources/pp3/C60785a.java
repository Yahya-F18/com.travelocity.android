package pp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19445w;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import op3.C58185b;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: ArrayTypeAdapter.java */
/* renamed from: pp3.a */
/* loaded from: classes10.dex */
public final class C60785a<E> extends AbstractC19444v<Object> {

    /* renamed from: c */
    public static final InterfaceC19445w f241880c = new a();

    /* renamed from: a */
    public final Class<E> f241881a;

    /* renamed from: b */
    public final AbstractC19444v<E> f241882b;

    /* compiled from: ArrayTypeAdapter.java */
    /* renamed from: pp3.a$a */
    public class a implements InterfaceC19445w {
        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            Type type = c73923a.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeM182012g = C58185b.m182012g(type);
            return new C60785a(c19427e, c19427e.m53912r(C73923a.get(typeM182012g)), C58185b.m182016k(typeM182012g));
        }
    }

    public C60785a(C19427e c19427e, AbstractC19444v<E> abstractC19444v, Class<E> cls) {
        this.f241882b = new C60798n(c19427e, abstractC19444v, cls);
        this.f241881a = cls;
    }

    @Override // com.google.gson.AbstractC19444v
    public Object read(C76131a c76131a) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (c76131a.mo189855I() == EnumC76132b.NULL) {
            c76131a.mo189867y();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c76131a.mo189856a();
        while (c76131a.hasNext()) {
            arrayList.add(this.f241882b.read(c76131a));
        }
        c76131a.mo189858f();
        int size = arrayList.size();
        if (!this.f241881a.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f241881a, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.f241881a, size);
        for (int i14 = 0; i14 < size; i14++) {
            Array.set(objNewInstance, i14, arrayList.get(i14));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.AbstractC19444v
    public void write(C76133c c76133c, Object obj) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == null) {
            c76133c.mo189884x();
            return;
        }
        c76133c.mo189870c();
        int length = Array.getLength(obj);
        for (int i14 = 0; i14 < length; i14++) {
            this.f241882b.write(c76133c, Array.get(obj, i14));
        }
        c76133c.mo189873f();
    }
}
