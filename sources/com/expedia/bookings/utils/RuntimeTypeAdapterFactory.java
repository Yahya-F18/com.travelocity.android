package com.expedia.bookings.utils;

import com.google.gson.AbstractC19433k;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import op3.C58196m;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;

/* loaded from: classes5.dex */
public final class RuntimeTypeAdapterFactory<T> implements InterfaceC19445w {
    private final Class<?> baseType;
    private final boolean maintainType;
    private final String typeFieldName;
    private final Map<String, Class<?>> labelToSubtype = new LinkedHashMap();
    private final Map<Class<?>, String> subtypeToLabel = new LinkedHashMap();

    private RuntimeTypeAdapterFactory(Class<?> cls, String str, boolean z14) {
        if (str == null || cls == null) {
            throw null;
        }
        this.baseType = cls;
        this.typeFieldName = str;
        this.maintainType = z14;
    }

    /* renamed from: of */
    public static <T> RuntimeTypeAdapterFactory<T> m41894of(Class<T> cls, String str, boolean z14) {
        return new RuntimeTypeAdapterFactory<>(cls, str, z14);
    }

    @Override // com.google.gson.InterfaceC19445w
    public <R> AbstractC19444v<R> create(C19427e c19427e, C73923a<R> c73923a) {
        if (c73923a.getRawType() != this.baseType) {
            return null;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, Class<?>> entry : this.labelToSubtype.entrySet()) {
            AbstractC19444v<T> abstractC19444vM53913s = c19427e.m53913s(this, C73923a.get((Class) entry.getValue()));
            linkedHashMap.put(entry.getKey(), abstractC19444vM53913s);
            linkedHashMap2.put(entry.getValue(), abstractC19444vM53913s);
        }
        return new AbstractC19444v<R>() { // from class: com.expedia.bookings.utils.RuntimeTypeAdapterFactory.1
            @Override // com.google.gson.AbstractC19444v
            public R read(C76131a c76131a) throws JsonParseException, IOException {
                AbstractC19433k abstractC19433kM182076a = C58196m.m182076a(c76131a);
                AbstractC19433k abstractC19433kM53965D = RuntimeTypeAdapterFactory.this.maintainType ? abstractC19433kM182076a.m53956k().m53965D(RuntimeTypeAdapterFactory.this.typeFieldName) : abstractC19433kM182076a.m53956k().m53971K(RuntimeTypeAdapterFactory.this.typeFieldName);
                if (abstractC19433kM53965D == null) {
                    return null;
                }
                AbstractC19444v abstractC19444v = (AbstractC19444v) linkedHashMap.get(abstractC19433kM53965D.mo53949o());
                if (abstractC19444v == null) {
                    return null;
                }
                return (R) abstractC19444v.fromJsonTree(abstractC19433kM182076a);
            }

            @Override // com.google.gson.AbstractC19444v
            public void write(C76133c c76133c, R r14) throws IOException {
                Class<?> cls = r14.getClass();
                String str = (String) RuntimeTypeAdapterFactory.this.subtypeToLabel.get(cls);
                AbstractC19444v abstractC19444v = (AbstractC19444v) linkedHashMap2.get(cls);
                if (abstractC19444v == null) {
                    throw new JsonParseException("cannot serialize " + cls.getName() + "; did you forget to register a subtype?");
                }
                C19435m c19435mM53956k = abstractC19444v.toJsonTree(r14).m53956k();
                if (RuntimeTypeAdapterFactory.this.maintainType) {
                    C58196m.m182077b(c19435mM53956k, c76133c);
                    return;
                }
                C19435m c19435m = new C19435m();
                if (c19435mM53956k.m53969H(RuntimeTypeAdapterFactory.this.typeFieldName)) {
                    throw new JsonParseException("cannot serialize " + cls.getName() + " because it already defines a field named " + RuntimeTypeAdapterFactory.this.typeFieldName);
                }
                c19435m.m53972u(RuntimeTypeAdapterFactory.this.typeFieldName, new C19437o(str));
                for (Map.Entry<String, AbstractC19433k> entry2 : c19435mM53956k.m53964C()) {
                    c19435m.m53972u(entry2.getKey(), entry2.getValue());
                }
                C58196m.m182077b(c19435m, c76133c);
            }
        }.nullSafe();
    }

    public RuntimeTypeAdapterFactory<T> registerSubtype(Class<? extends T> cls, String str) {
        if (cls == null || str == null) {
            throw null;
        }
        if (this.subtypeToLabel.containsKey(cls) || this.labelToSubtype.containsKey(str)) {
            throw new IllegalArgumentException("types and labels must be unique");
        }
        this.labelToSubtype.put(str, cls);
        this.subtypeToLabel.put(cls, str);
        return this;
    }

    /* renamed from: of */
    public static <T> RuntimeTypeAdapterFactory<T> m41893of(Class<T> cls, String str) {
        return new RuntimeTypeAdapterFactory<>(cls, str, false);
    }

    /* renamed from: of */
    public static <T> RuntimeTypeAdapterFactory<T> m41892of(Class<T> cls) {
        return new RuntimeTypeAdapterFactory<>(cls, "type", false);
    }

    public RuntimeTypeAdapterFactory<T> registerSubtype(Class<? extends T> cls) {
        return registerSubtype(cls, cls.getSimpleName());
    }
}
