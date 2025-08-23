package vj3;

import bj3.AbstractC6658i;
import bj3.EnumC6659j;
import ij3.AbstractC34823l;
import java.util.Iterator;
import java.util.Map;

/* compiled from: NodeCursor.java */
/* renamed from: vj3.o */
/* loaded from: classes10.dex */
public abstract class AbstractC77877o extends AbstractC6658i {

    /* renamed from: c */
    public final AbstractC77877o f319020c;

    /* renamed from: d */
    public String f319021d;

    /* renamed from: e */
    public Object f319022e;

    /* compiled from: NodeCursor.java */
    /* renamed from: vj3.o$a */
    public static final class a extends AbstractC77877o {

        /* renamed from: f */
        public Iterator<AbstractC34823l> f319023f;

        /* renamed from: g */
        public AbstractC34823l f319024g;

        public a(AbstractC34823l abstractC34823l, AbstractC77877o abstractC77877o) {
            super(1, abstractC77877o);
            this.f319023f = abstractC34823l.mo104072t();
        }

        @Override // bj3.AbstractC6658i
        /* renamed from: e */
        public /* bridge */ /* synthetic */ AbstractC6658i mo4162e() {
            return super.m244839l();
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: k */
        public AbstractC34823l mo244838k() {
            return this.f319024g;
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: m */
        public EnumC6659j mo244840m() {
            if (!this.f319023f.hasNext()) {
                this.f319024g = null;
                return EnumC6659j.END_ARRAY;
            }
            this.f34976b++;
            AbstractC34823l next = this.f319023f.next();
            this.f319024g = next;
            return next.mo28983i();
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: n */
        public AbstractC77877o mo244841n() {
            return new a(this.f319024g, this);
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: o */
        public AbstractC77877o mo244842o() {
            return new b(this.f319024g, this);
        }
    }

    /* compiled from: NodeCursor.java */
    /* renamed from: vj3.o$b */
    public static final class b extends AbstractC77877o {

        /* renamed from: f */
        public Iterator<Map.Entry<String, AbstractC34823l>> f319025f;

        /* renamed from: g */
        public Map.Entry<String, AbstractC34823l> f319026g;

        /* renamed from: h */
        public boolean f319027h;

        public b(AbstractC34823l abstractC34823l, AbstractC77877o abstractC77877o) {
            super(2, abstractC77877o);
            this.f319025f = ((C77881s) abstractC34823l).m244847G();
            this.f319027h = true;
        }

        @Override // bj3.AbstractC6658i
        /* renamed from: e */
        public /* bridge */ /* synthetic */ AbstractC6658i mo4162e() {
            return super.m244839l();
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: k */
        public AbstractC34823l mo244838k() {
            Map.Entry<String, AbstractC34823l> entry = this.f319026g;
            if (entry == null) {
                return null;
            }
            return entry.getValue();
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: m */
        public EnumC6659j mo244840m() {
            if (!this.f319027h) {
                this.f319027h = true;
                return this.f319026g.getValue().mo28983i();
            }
            if (!this.f319025f.hasNext()) {
                this.f319021d = null;
                this.f319026g = null;
                return EnumC6659j.END_OBJECT;
            }
            this.f34976b++;
            this.f319027h = false;
            Map.Entry<String, AbstractC34823l> next = this.f319025f.next();
            this.f319026g = next;
            this.f319021d = next != null ? next.getKey() : null;
            return EnumC6659j.FIELD_NAME;
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: n */
        public AbstractC77877o mo244841n() {
            return new a(mo244838k(), this);
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: o */
        public AbstractC77877o mo244842o() {
            return new b(mo244838k(), this);
        }
    }

    /* compiled from: NodeCursor.java */
    /* renamed from: vj3.o$c */
    public static final class c extends AbstractC77877o {

        /* renamed from: f */
        public AbstractC34823l f319028f;

        /* renamed from: g */
        public boolean f319029g;

        public c(AbstractC34823l abstractC34823l, AbstractC77877o abstractC77877o) {
            super(0, abstractC77877o);
            this.f319029g = false;
            this.f319028f = abstractC34823l;
        }

        @Override // bj3.AbstractC6658i
        /* renamed from: e */
        public /* bridge */ /* synthetic */ AbstractC6658i mo4162e() {
            return super.m244839l();
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: k */
        public AbstractC34823l mo244838k() {
            if (this.f319029g) {
                return this.f319028f;
            }
            return null;
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: m */
        public EnumC6659j mo244840m() {
            if (this.f319029g) {
                this.f319028f = null;
                return null;
            }
            this.f34976b++;
            this.f319029g = true;
            return this.f319028f.mo28983i();
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: n */
        public AbstractC77877o mo244841n() {
            return new a(this.f319028f, this);
        }

        @Override // vj3.AbstractC77877o
        /* renamed from: o */
        public AbstractC77877o mo244842o() {
            return new b(this.f319028f, this);
        }
    }

    public AbstractC77877o(int i14, AbstractC77877o abstractC77877o) {
        this.f34975a = i14;
        this.f34976b = -1;
        this.f319020c = abstractC77877o;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: b */
    public final String mo4160b() {
        return this.f319021d;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: c */
    public Object mo4161c() {
        return this.f319022e;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: i */
    public void mo4163i(Object obj) {
        this.f319022e = obj;
    }

    /* renamed from: k */
    public abstract AbstractC34823l mo244838k();

    /* renamed from: l */
    public final AbstractC77877o m244839l() {
        return this.f319020c;
    }

    /* renamed from: m */
    public abstract EnumC6659j mo244840m();

    /* renamed from: n */
    public abstract AbstractC77877o mo244841n();

    /* renamed from: o */
    public abstract AbstractC77877o mo244842o();
}
