package mj3;

import java.io.IOException;
import java.util.Map;
import lj3.AbstractC44148u;
import lj3.C44147t;

/* compiled from: PropertyValue.java */
/* renamed from: mj3.x */
/* loaded from: classes10.dex */
public abstract class AbstractC52372x {

    /* renamed from: a */
    public final AbstractC52372x f209729a;

    /* renamed from: b */
    public final Object f209730b;

    /* compiled from: PropertyValue.java */
    /* renamed from: mj3.x$a */
    public static final class a extends AbstractC52372x {

        /* renamed from: c */
        public final C44147t f209731c;

        /* renamed from: d */
        public final String f209732d;

        public a(AbstractC52372x abstractC52372x, Object obj, C44147t c44147t, String str) {
            super(abstractC52372x, obj);
            this.f209731c = c44147t;
            this.f209732d = str;
        }

        @Override // mj3.AbstractC52372x
        /* renamed from: a */
        public void mo164724a(Object obj) throws IOException {
            this.f209731c.m138928i(obj, this.f209732d, this.f209730b);
        }
    }

    /* compiled from: PropertyValue.java */
    /* renamed from: mj3.x$b */
    public static final class b extends AbstractC52372x {

        /* renamed from: c */
        public final Object f209733c;

        public b(AbstractC52372x abstractC52372x, Object obj, Object obj2) {
            super(abstractC52372x, obj);
            this.f209733c = obj2;
        }

        @Override // mj3.AbstractC52372x
        /* renamed from: a */
        public void mo164724a(Object obj) throws IOException {
            ((Map) obj).put(this.f209733c, this.f209730b);
        }
    }

    /* compiled from: PropertyValue.java */
    /* renamed from: mj3.x$c */
    public static final class c extends AbstractC52372x {

        /* renamed from: c */
        public final AbstractC44148u f209734c;

        public c(AbstractC52372x abstractC52372x, Object obj, AbstractC44148u abstractC44148u) {
            super(abstractC52372x, obj);
            this.f209734c = abstractC44148u;
        }

        @Override // mj3.AbstractC52372x
        /* renamed from: a */
        public void mo164724a(Object obj) throws IOException {
            this.f209734c.mo138862E(obj, this.f209730b);
        }
    }

    public AbstractC52372x(AbstractC52372x abstractC52372x, Object obj) {
        this.f209729a = abstractC52372x;
        this.f209730b = obj;
    }

    /* renamed from: a */
    public abstract void mo164724a(Object obj) throws IOException;
}
