package pp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import pp3.C60795k;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;

/* compiled from: TypeAdapterRuntimeTypeWrapper.java */
/* renamed from: pp3.n */
/* loaded from: classes10.dex */
public final class C60798n<T> extends AbstractC19444v<T> {

    /* renamed from: a */
    public final C19427e f241959a;

    /* renamed from: b */
    public final AbstractC19444v<T> f241960b;

    /* renamed from: c */
    public final Type f241961c;

    public C60798n(C19427e c19427e, AbstractC19444v<T> abstractC19444v, Type type) {
        this.f241959a = c19427e;
        this.f241960b = abstractC19444v;
        this.f241961c = type;
    }

    /* renamed from: a */
    public static Type m189915a(Type type, Object obj) {
        return obj != null ? ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type : type;
    }

    /* renamed from: b */
    public static boolean m189916b(AbstractC19444v<?> abstractC19444v) {
        AbstractC19444v<?> abstractC19444vMo53931a;
        while ((abstractC19444v instanceof AbstractC60796l) && (abstractC19444vMo53931a = ((AbstractC60796l) abstractC19444v).mo53931a()) != abstractC19444v) {
            abstractC19444v = abstractC19444vMo53931a;
        }
        return abstractC19444v instanceof C60795k.b;
    }

    @Override // com.google.gson.AbstractC19444v
    public T read(C76131a c76131a) throws IOException {
        return this.f241960b.read(c76131a);
    }

    @Override // com.google.gson.AbstractC19444v
    public void write(C76133c c76133c, T t14) throws IOException {
        AbstractC19444v<T> abstractC19444vM53912r = this.f241960b;
        Type typeM189915a = m189915a(this.f241961c, t14);
        if (typeM189915a != this.f241961c) {
            abstractC19444vM53912r = this.f241959a.m53912r(C73923a.get(typeM189915a));
            if ((abstractC19444vM53912r instanceof C60795k.b) && !m189916b(this.f241960b)) {
                abstractC19444vM53912r = this.f241960b;
            }
        }
        abstractC19444vM53912r.write(c76133c, t14);
    }
}
