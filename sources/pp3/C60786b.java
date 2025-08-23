package pp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19445w;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import op3.C58185b;
import op3.C58186c;
import op3.InterfaceC58192i;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: CollectionTypeAdapterFactory.java */
/* renamed from: pp3.b */
/* loaded from: classes10.dex */
public final class C60786b implements InterfaceC19445w {

    /* renamed from: d */
    public final C58186c f241883d;

    /* compiled from: CollectionTypeAdapterFactory.java */
    /* renamed from: pp3.b$a */
    public static final class a<E> extends AbstractC19444v<Collection<E>> {

        /* renamed from: a */
        public final AbstractC19444v<E> f241884a;

        /* renamed from: b */
        public final InterfaceC58192i<? extends Collection<E>> f241885b;

        public a(C19427e c19427e, Type type, AbstractC19444v<E> abstractC19444v, InterfaceC58192i<? extends Collection<E>> interfaceC58192i) {
            this.f241884a = new C60798n(c19427e, abstractC19444v, type);
            this.f241885b = interfaceC58192i;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<E> read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            Collection<E> collectionMo182033a = this.f241885b.mo182033a();
            c76131a.mo189856a();
            while (c76131a.hasNext()) {
                collectionMo182033a.add(this.f241884a.read(c76131a));
            }
            c76131a.mo189858f();
            return collectionMo182033a;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Collection<E> collection) throws IOException {
            if (collection == null) {
                c76133c.mo189884x();
                return;
            }
            c76133c.mo189870c();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f241884a.write(c76133c, it.next());
            }
            c76133c.mo189873f();
        }
    }

    public C60786b(C58186c c58186c) {
        this.f241883d = c58186c;
    }

    @Override // com.google.gson.InterfaceC19445w
    public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
        Type type = c73923a.getType();
        Class<? super T> rawType = c73923a.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type typeM182013h = C58185b.m182013h(type, rawType);
        return new a(c19427e, typeM182013h, c19427e.m53912r(C73923a.get(typeM182013h)), this.f241883d.m182031b(c73923a));
    }
}
