package mj3;

import bj3.C6656g;
import ij3.AbstractC34818g;
import ij3.C34817f;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lj3.AbstractC44150w;
import nj3.C55342q;

/* compiled from: JDKValueInstantiators.java */
/* renamed from: mj3.k */
/* loaded from: classes10.dex */
public abstract class AbstractC52359k {

    /* compiled from: JDKValueInstantiators.java */
    /* renamed from: mj3.k$a */
    public static class a extends AbstractC44150w.a implements Serializable {

        /* renamed from: e */
        public static final a f209694e = new a();
        private static final long serialVersionUID = 2;

        public a() {
            super((Class<?>) ArrayList.class);
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: j */
        public boolean mo138968j() {
            return true;
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: m */
        public boolean mo138970m() {
            return true;
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: y */
        public Object mo138982y(AbstractC34818g abstractC34818g) throws IOException {
            return new ArrayList();
        }
    }

    /* compiled from: JDKValueInstantiators.java */
    /* renamed from: mj3.k$b */
    public static class b extends AbstractC44150w.a implements Serializable {
        private static final long serialVersionUID = 2;

        /* renamed from: e */
        public final Object f209695e;

        public b(Object obj) {
            super(obj.getClass());
            this.f209695e = obj;
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: j */
        public boolean mo138968j() {
            return true;
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: m */
        public boolean mo138970m() {
            return true;
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: y */
        public Object mo138982y(AbstractC34818g abstractC34818g) throws IOException {
            return this.f209695e;
        }
    }

    /* compiled from: JDKValueInstantiators.java */
    /* renamed from: mj3.k$c */
    public static class c extends AbstractC44150w.a implements Serializable {

        /* renamed from: e */
        public static final c f209696e = new c();
        private static final long serialVersionUID = 2;

        public c() {
            super((Class<?>) HashMap.class);
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: j */
        public boolean mo138968j() {
            return true;
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: m */
        public boolean mo138970m() {
            return true;
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: y */
        public Object mo138982y(AbstractC34818g abstractC34818g) throws IOException {
            return new HashMap();
        }
    }

    /* compiled from: JDKValueInstantiators.java */
    /* renamed from: mj3.k$d */
    public static class d extends AbstractC44150w.a implements Serializable {

        /* renamed from: e */
        public static final d f209697e = new d();
        private static final long serialVersionUID = 2;

        public d() {
            super((Class<?>) LinkedHashMap.class);
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: j */
        public boolean mo138968j() {
            return true;
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: m */
        public boolean mo138970m() {
            return true;
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: y */
        public Object mo138982y(AbstractC34818g abstractC34818g) throws IOException {
            return new LinkedHashMap();
        }
    }

    /* renamed from: a */
    public static AbstractC44150w m164691a(C34817f c34817f, Class<?> cls) {
        if (cls == C6656g.class) {
            return new C55342q();
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (cls == ArrayList.class) {
                return a.f209694e;
            }
            Set set = Collections.EMPTY_SET;
            if (set.getClass() == cls) {
                return new b(set);
            }
            List list = Collections.EMPTY_LIST;
            if (list.getClass() == cls) {
                return new b(list);
            }
            return null;
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (cls == LinkedHashMap.class) {
            return d.f209697e;
        }
        if (cls == HashMap.class) {
            return c.f209696e;
        }
        Map map = Collections.EMPTY_MAP;
        if (map.getClass() == cls) {
            return new b(map);
        }
        return null;
    }
}
