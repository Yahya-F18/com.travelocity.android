package mj3;

import aj3.AbstractC1147k0;
import aj3.InterfaceC1155o0;
import bj3.C6656g;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: ReadableObjectId.java */
/* renamed from: mj3.z */
/* loaded from: classes10.dex */
public class C52374z {

    /* renamed from: a */
    public Object f209744a;

    /* renamed from: b */
    public final AbstractC1147k0.a f209745b;

    /* renamed from: c */
    public LinkedList<a> f209746c;

    /* renamed from: d */
    public InterfaceC1155o0 f209747d;

    public C52374z(AbstractC1147k0.a aVar) {
        this.f209745b = aVar;
    }

    /* renamed from: a */
    public void m164734a(a aVar) {
        if (this.f209746c == null) {
            this.f209746c = new LinkedList<>();
        }
        this.f209746c.add(aVar);
    }

    /* renamed from: b */
    public void m164735b(Object obj) throws IOException {
        this.f209747d.mo3681d(this.f209745b, obj);
        this.f209744a = obj;
        Object obj2 = this.f209745b.f5924f;
        LinkedList<a> linkedList = this.f209746c;
        if (linkedList != null) {
            Iterator<a> it = linkedList.iterator();
            this.f209746c = null;
            while (it.hasNext()) {
                it.next().mo138762c(obj2, obj);
            }
        }
    }

    /* renamed from: c */
    public AbstractC1147k0.a m164736c() {
        return this.f209745b;
    }

    /* renamed from: d */
    public boolean m164737d() {
        LinkedList<a> linkedList = this.f209746c;
        return (linkedList == null || linkedList.isEmpty()) ? false : true;
    }

    /* renamed from: e */
    public Iterator<a> m164738e() {
        LinkedList<a> linkedList = this.f209746c;
        return linkedList == null ? Collections.EMPTY_LIST.iterator() : linkedList.iterator();
    }

    /* renamed from: f */
    public Object m164739f() {
        Object objMo3680c = this.f209747d.mo3680c(this.f209745b);
        this.f209744a = objMo3680c;
        return objMo3680c;
    }

    /* renamed from: g */
    public void m164740g(InterfaceC1155o0 interfaceC1155o0) {
        this.f209747d = interfaceC1155o0;
    }

    /* renamed from: h */
    public boolean m164741h(AbstractC34818g abstractC34818g) {
        return false;
    }

    public String toString() {
        return String.valueOf(this.f209745b);
    }

    /* compiled from: ReadableObjectId.java */
    /* renamed from: mj3.z$a */
    public static abstract class a {

        /* renamed from: a */
        public final UnresolvedForwardReference f209748a;

        /* renamed from: b */
        public final Class<?> f209749b;

        public a(UnresolvedForwardReference unresolvedForwardReference, Class<?> cls) {
            this.f209748a = unresolvedForwardReference;
            this.f209749b = cls;
        }

        /* renamed from: a */
        public Class<?> m164742a() {
            return this.f209749b;
        }

        /* renamed from: b */
        public C6656g m164743b() {
            return this.f209748a.mo49461a();
        }

        /* renamed from: c */
        public abstract void mo138762c(Object obj, Object obj2) throws IOException;

        /* renamed from: d */
        public boolean m164744d(Object obj) {
            return obj.equals(this.f209748a.m49490w());
        }

        public a(UnresolvedForwardReference unresolvedForwardReference, AbstractC34821j abstractC34821j) {
            this.f209748a = unresolvedForwardReference;
            this.f209749b = abstractC34821j.m104054r();
        }
    }
}
