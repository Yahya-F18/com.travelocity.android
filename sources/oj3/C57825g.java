package oj3;

import ak3.C1263h;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34825n;
import ij3.C34817f;
import ij3.C34836y;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import lj3.InterfaceC44143p;
import wj3.InterfaceC79590r;
import yj3.C85626k;

/* compiled from: OptionalHandlerFactory.java */
/* renamed from: oj3.g */
/* loaded from: classes10.dex */
public class C57825g implements Serializable {

    /* renamed from: f */
    public static final Class<?> f229959f;

    /* renamed from: g */
    public static final Class<?> f229960g;

    /* renamed from: h */
    public static final AbstractC57819a f229961h;

    /* renamed from: i */
    public static final C57825g f229962i;
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final Map<String, String> f229963d;

    /* renamed from: e */
    public final Map<String, Object> f229964e;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:13:0x0007
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static {
        /*
            r0 = 0
            java.lang.Class<org.w3c.dom.Node> r1 = org.w3c.dom.Node.class
            java.lang.Class<org.w3c.dom.Document> r2 = org.w3c.dom.Document.class
            goto L8
        L6:
            r1 = r0
        L7:
            r2 = r0
        L8:
            oj3.C57825g.f229959f = r1
            oj3.C57825g.f229960g = r2
            oj3.a r0 = oj3.AbstractC57819a.m180897c()     // Catch: java.lang.Throwable -> L10
        L10:
            oj3.C57825g.f229961h = r0
            oj3.g r0 = new oj3.g
            r0.<init>()
            oj3.C57825g.f229962i = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oj3.C57825g.<clinit>():void");
    }

    public C57825g() {
        HashMap map = new HashMap();
        this.f229963d = map;
        map.put("java.sql.Date", "com.fasterxml.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer");
        map.put("java.sql.Timestamp", "com.fasterxml.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer");
        HashMap map2 = new HashMap();
        this.f229964e = map2;
        map2.put("java.sql.Timestamp", C85626k.f353207i);
        map2.put("java.sql.Date", "com.fasterxml.jackson.databind.ser.std.SqlDateSerializer");
        map2.put("java.sql.Time", "com.fasterxml.jackson.databind.ser.std.SqlTimeSerializer");
        map2.put("java.sql.Blob", "com.fasterxml.jackson.databind.ext.SqlBlobSerializer");
        map2.put("javax.sql.rowset.serial.SerialBlob", "com.fasterxml.jackson.databind.ext.SqlBlobSerializer");
    }

    /* renamed from: a */
    public final boolean m180907a(Class<?> cls, Class<?> cls2) {
        return cls2 != null && cls2.isAssignableFrom(cls);
    }

    /* renamed from: b */
    public AbstractC34822k<?> m180908b(AbstractC34821j abstractC34821j, C34817f c34817f, AbstractC34814c abstractC34814c) throws JsonMappingException {
        Object objM180912f;
        AbstractC34822k<?> abstractC34822kMo180898a;
        Class<?> clsM104054r = abstractC34821j.m104054r();
        AbstractC57819a abstractC57819a = f229961h;
        if (abstractC57819a != null && (abstractC34822kMo180898a = abstractC57819a.mo180898a(clsM104054r)) != null) {
            return abstractC34822kMo180898a;
        }
        if (m180907a(clsM104054r, f229959f)) {
            return (AbstractC34822k) m180912f("com.fasterxml.jackson.databind.ext.DOMDeserializer$NodeDeserializer", abstractC34821j);
        }
        if (m180907a(clsM104054r, f229960g)) {
            return (AbstractC34822k) m180912f("com.fasterxml.jackson.databind.ext.DOMDeserializer$DocumentDeserializer", abstractC34821j);
        }
        String name = clsM104054r.getName();
        String str = this.f229963d.get(name);
        if (str != null) {
            return (AbstractC34822k) m180912f(str, abstractC34821j);
        }
        if ((name.startsWith("javax.xml.") || m180910d(clsM104054r, "javax.xml.")) && (objM180912f = m180912f("com.fasterxml.jackson.databind.ext.CoreXMLDeserializers", abstractC34821j)) != null) {
            return ((InterfaceC44143p) objM180912f).mo138917h(abstractC34821j, c34817f, abstractC34814c);
        }
        return null;
    }

    /* renamed from: c */
    public AbstractC34825n<?> m180909c(C34836y c34836y, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) {
        Object objM180912f;
        AbstractC34825n<?> abstractC34825nMo180899b;
        Class<?> clsM104054r = abstractC34821j.m104054r();
        if (m180907a(clsM104054r, f229959f)) {
            return (AbstractC34825n) m180912f("com.fasterxml.jackson.databind.ext.DOMSerializer", abstractC34821j);
        }
        AbstractC57819a abstractC57819a = f229961h;
        if (abstractC57819a != null && (abstractC34825nMo180899b = abstractC57819a.mo180899b(clsM104054r)) != null) {
            return abstractC34825nMo180899b;
        }
        String name = clsM104054r.getName();
        Object obj = this.f229964e.get(name);
        if (obj != null) {
            return obj instanceof AbstractC34825n ? (AbstractC34825n) obj : (AbstractC34825n) m180912f((String) obj, abstractC34821j);
        }
        if ((name.startsWith("javax.xml.") || m180910d(clsM104054r, "javax.xml.")) && (objM180912f = m180912f("com.fasterxml.jackson.databind.ext.CoreXMLSerializers", abstractC34821j)) != null) {
            return ((InterfaceC79590r) objM180912f).mo237496d(c34836y, abstractC34821j, abstractC34814c);
        }
        return null;
    }

    /* renamed from: d */
    public final boolean m180910d(Class<?> cls, String str) {
        for (Class<? super Object> superclass = cls.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            if (superclass.getName().startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final Object m180911e(Class<?> cls, AbstractC34821j abstractC34821j) {
        try {
            return C1263h.m3902l(cls, false);
        } catch (Throwable th4) {
            throw new IllegalStateException("Failed to create instance of `" + cls.getName() + "` for handling values of type " + C1263h.m3860G(abstractC34821j) + ", problem: (" + th4.getClass().getName() + ") " + th4.getMessage());
        }
    }

    /* renamed from: f */
    public final Object m180912f(String str, AbstractC34821j abstractC34821j) {
        try {
            return m180911e(Class.forName(str), abstractC34821j);
        } catch (Throwable th4) {
            throw new IllegalStateException("Failed to find class `" + str + "` for handling values of type " + C1263h.m3860G(abstractC34821j) + ", problem: (" + th4.getClass().getName() + ") " + th4.getMessage());
        }
    }
}
