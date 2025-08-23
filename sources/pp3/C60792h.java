package pp3;

import com.google.gson.AbstractC19433k;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.C19437o;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import op3.AbstractC58189f;
import op3.C58185b;
import op3.C58186c;
import op3.C58196m;
import op3.InterfaceC58192i;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: MapTypeAdapterFactory.java */
/* renamed from: pp3.h */
/* loaded from: classes10.dex */
public final class C60792h implements InterfaceC19445w {

    /* renamed from: d */
    public final C58186c f241905d;

    /* renamed from: e */
    public final boolean f241906e;

    /* compiled from: MapTypeAdapterFactory.java */
    /* renamed from: pp3.h$a */
    public final class a<K, V> extends AbstractC19444v<Map<K, V>> {

        /* renamed from: a */
        public final AbstractC19444v<K> f241907a;

        /* renamed from: b */
        public final AbstractC19444v<V> f241908b;

        /* renamed from: c */
        public final InterfaceC58192i<? extends Map<K, V>> f241909c;

        public a(C19427e c19427e, Type type, AbstractC19444v<K> abstractC19444v, Type type2, AbstractC19444v<V> abstractC19444v2, InterfaceC58192i<? extends Map<K, V>> interfaceC58192i) {
            this.f241907a = new C60798n(c19427e, abstractC19444v, type);
            this.f241908b = new C60798n(c19427e, abstractC19444v2, type2);
            this.f241909c = interfaceC58192i;
        }

        /* renamed from: a */
        public final String m189886a(AbstractC19433k abstractC19433k) {
            if (!abstractC19433k.m53961t()) {
                if (abstractC19433k.m53959q()) {
                    return "null";
                }
                throw new AssertionError();
            }
            C19437o c19437oM53957l = abstractC19433k.m53957l();
            if (c19437oM53957l.m53984y()) {
                return String.valueOf(c19437oM53957l.mo53948n());
            }
            if (c19437oM53957l.m53983v()) {
                return Boolean.toString(c19437oM53957l.mo53945b());
            }
            if (c19437oM53957l.m53981A()) {
                return c19437oM53957l.mo53949o();
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<K, V> read(C76131a c76131a) throws IOException {
            EnumC76132b enumC76132bMo189855I = c76131a.mo189855I();
            if (enumC76132bMo189855I == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            Map<K, V> mapMo182033a = this.f241909c.mo182033a();
            if (enumC76132bMo189855I != EnumC76132b.BEGIN_ARRAY) {
                c76131a.mo189857b();
                while (c76131a.hasNext()) {
                    AbstractC58189f.f231468a.mo182052a(c76131a);
                    K k14 = this.f241907a.read(c76131a);
                    if (mapMo182033a.put(k14, this.f241908b.read(c76131a)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + k14);
                    }
                }
                c76131a.mo189859g();
                return mapMo182033a;
            }
            c76131a.mo189856a();
            while (c76131a.hasNext()) {
                c76131a.mo189856a();
                K k15 = this.f241907a.read(c76131a);
                if (mapMo182033a.put(k15, this.f241908b.read(c76131a)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + k15);
                }
                c76131a.mo189858f();
            }
            c76131a.mo189858f();
            return mapMo182033a;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Map<K, V> map) throws IOException {
            if (map == null) {
                c76133c.mo189884x();
                return;
            }
            if (!C60792h.this.f241906e) {
                c76133c.mo189872d();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c76133c.mo189881s(String.valueOf(entry.getKey()));
                    this.f241908b.write(c76133c, entry.getValue());
                }
                c76133c.mo189874g();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i14 = 0;
            boolean z14 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                AbstractC19433k jsonTree = this.f241907a.toJsonTree(entry2.getKey());
                arrayList.add(jsonTree);
                arrayList2.add(entry2.getValue());
                z14 |= jsonTree.m53958p() || jsonTree.m53960s();
            }
            if (!z14) {
                c76133c.mo189872d();
                int size = arrayList.size();
                while (i14 < size) {
                    c76133c.mo189881s(m189886a((AbstractC19433k) arrayList.get(i14)));
                    this.f241908b.write(c76133c, arrayList2.get(i14));
                    i14++;
                }
                c76133c.mo189874g();
                return;
            }
            c76133c.mo189870c();
            int size2 = arrayList.size();
            while (i14 < size2) {
                c76133c.mo189870c();
                C58196m.m182077b((AbstractC19433k) arrayList.get(i14), c76133c);
                this.f241908b.write(c76133c, arrayList2.get(i14));
                c76133c.mo189873f();
                i14++;
            }
            c76133c.mo189873f();
        }
    }

    public C60792h(C58186c c58186c, boolean z14) {
        this.f241905d = c58186c;
        this.f241906e = z14;
    }

    /* renamed from: a */
    public final AbstractC19444v<?> m189885a(C19427e c19427e, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? C60799o.f241991f : c19427e.m53912r(C73923a.get(type));
    }

    @Override // com.google.gson.InterfaceC19445w
    public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) throws NoSuchMethodException, SecurityException {
        Type type = c73923a.getType();
        Class<? super T> rawType = c73923a.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type[] typeArrM182015j = C58185b.m182015j(type, rawType);
        return new a(c19427e, typeArrM182015j[0], m189885a(c19427e, typeArrM182015j[0]), typeArrM182015j[1], c19427e.m53912r(C73923a.get(typeArrM182015j[1])), this.f241905d.m182031b(c73923a));
    }
}
