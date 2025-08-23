package sj3;

import ij3.AbstractC34821j;
import java.io.Closeable;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import kj3.AbstractC40607m;
import sj3.AbstractC68907c;

/* compiled from: DefaultBaseTypeLimitingValidator.java */
/* renamed from: sj3.a */
/* loaded from: classes10.dex */
public class C68905a extends AbstractC68907c implements Serializable {
    private static final long serialVersionUID = 1;

    /* compiled from: DefaultBaseTypeLimitingValidator.java */
    /* renamed from: sj3.a$a */
    public static final class a {

        /* renamed from: b */
        public static final a f276043b = new a();

        /* renamed from: a */
        public final Set<String> f276044a;

        public a() {
            HashSet hashSet = new HashSet();
            this.f276044a = hashSet;
            hashSet.add(Object.class.getName());
            hashSet.add(Closeable.class.getName());
            hashSet.add(Serializable.class.getName());
            hashSet.add(AutoCloseable.class.getName());
            hashSet.add(Cloneable.class.getName());
            hashSet.add("java.util.logging.Handler");
            hashSet.add("javax.naming.Referenceable");
            hashSet.add("javax.sql.DataSource");
        }

        /* renamed from: a */
        public boolean m215282a(Class<?> cls) {
            return this.f276044a.contains(cls.getName());
        }
    }

    @Override // sj3.AbstractC68907c
    /* renamed from: a */
    public AbstractC68907c.b mo215277a(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j) {
        return m215281e(abstractC40607m, abstractC34821j) ? AbstractC68907c.b.DENIED : AbstractC68907c.b.INDETERMINATE;
    }

    @Override // sj3.AbstractC68907c
    /* renamed from: b */
    public AbstractC68907c.b mo215278b(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, String str) {
        return AbstractC68907c.b.INDETERMINATE;
    }

    @Override // sj3.AbstractC68907c
    /* renamed from: c */
    public AbstractC68907c.b mo215279c(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC34821j abstractC34821j2) {
        return m215280d(abstractC40607m, abstractC34821j, abstractC34821j2) ? AbstractC68907c.b.ALLOWED : AbstractC68907c.b.DENIED;
    }

    /* renamed from: d */
    public boolean m215280d(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC34821j abstractC34821j2) {
        return true;
    }

    /* renamed from: e */
    public boolean m215281e(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j) {
        return a.f276043b.m215282a(abstractC34821j.m104054r());
    }
}
