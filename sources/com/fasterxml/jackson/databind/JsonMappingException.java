package com.fasterxml.jackson.databind;

import aj3.InterfaceC1154o;
import ak3.C1263h;
import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.C6656g;
import com.fasterxml.jackson.core.JacksonException;
import ij3.AbstractC34818g;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import okhttp3.HttpUrl;

/* loaded from: classes10.dex */
public class JsonMappingException extends DatabindException {
    private static final long serialVersionUID = 3;

    /* renamed from: e */
    public LinkedList<C18757a> f61056e;

    /* renamed from: f */
    public transient Closeable f61057f;

    public JsonMappingException(Closeable closeable, String str) {
        super(str);
        this.f61057f = closeable;
        if (closeable instanceof AbstractC6657h) {
            this.f61037d = ((AbstractC6657h) closeable).mo4141z0();
        }
    }

    /* renamed from: h */
    public static JsonMappingException m49473h(AbstractC6655f abstractC6655f, String str) {
        return new JsonMappingException(abstractC6655f, str, (Throwable) null);
    }

    /* renamed from: i */
    public static JsonMappingException m49474i(AbstractC6655f abstractC6655f, String str, Throwable th4) {
        return new JsonMappingException(abstractC6655f, str, th4);
    }

    /* renamed from: j */
    public static JsonMappingException m49475j(AbstractC6657h abstractC6657h, String str) {
        return new JsonMappingException(abstractC6657h, str);
    }

    /* renamed from: l */
    public static JsonMappingException m49476l(AbstractC6657h abstractC6657h, String str, Throwable th4) {
        return new JsonMappingException(abstractC6657h, str, th4);
    }

    /* renamed from: m */
    public static JsonMappingException m49477m(AbstractC34818g abstractC34818g, String str) {
        return new JsonMappingException(abstractC34818g.m103980Y(), str);
    }

    /* renamed from: n */
    public static JsonMappingException m49478n(IOException iOException) {
        return new JsonMappingException(null, String.format("Unexpected IOException (of type %s): %s", iOException.getClass().getName(), C1263h.m3908o(iOException)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.fasterxml.jackson.databind.JsonMappingException m49479r(java.lang.Throwable r3, com.fasterxml.jackson.databind.JsonMappingException.C18757a r4) {
        /*
            boolean r0 = r3 instanceof com.fasterxml.jackson.databind.JsonMappingException
            if (r0 == 0) goto L7
            com.fasterxml.jackson.databind.JsonMappingException r3 = (com.fasterxml.jackson.databind.JsonMappingException) r3
            goto L4a
        L7:
            java.lang.String r0 = ak3.C1263h.m3908o(r3)
            if (r0 == 0) goto L13
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L31
        L13:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "(was "
            r0.append(r1)
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L31:
            boolean r1 = r3 instanceof com.fasterxml.jackson.core.JacksonException
            if (r1 == 0) goto L43
            r1 = r3
            com.fasterxml.jackson.core.JacksonException r1 = (com.fasterxml.jackson.core.JacksonException) r1
            java.lang.Object r1 = r1.mo49463c()
            boolean r2 = r1 instanceof java.io.Closeable
            if (r2 == 0) goto L43
            java.io.Closeable r1 = (java.io.Closeable) r1
            goto L44
        L43:
            r1 = 0
        L44:
            com.fasterxml.jackson.databind.JsonMappingException r2 = new com.fasterxml.jackson.databind.JsonMappingException
            r2.<init>(r1, r0, r3)
            r3 = r2
        L4a:
            r3.m49485p(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.JsonMappingException.m49479r(java.lang.Throwable, com.fasterxml.jackson.databind.JsonMappingException$a):com.fasterxml.jackson.databind.JsonMappingException");
    }

    /* renamed from: s */
    public static JsonMappingException m49480s(Throwable th4, Object obj, int i14) {
        return m49479r(th4, new C18757a(obj, i14));
    }

    /* renamed from: t */
    public static JsonMappingException m49481t(Throwable th4, Object obj, String str) {
        return m49479r(th4, new C18757a(obj, str));
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    @InterfaceC1154o
    /* renamed from: c */
    public Object mo49463c() {
        return this.f61057f;
    }

    @Override // com.fasterxml.jackson.databind.DatabindException
    /* renamed from: e */
    public void mo49472e(Object obj, String str) {
        m49485p(new C18757a(obj, str));
    }

    /* renamed from: f */
    public void m49482f(StringBuilder sb4) {
        LinkedList<C18757a> linkedList = this.f61056e;
        if (linkedList == null) {
            return;
        }
        Iterator<C18757a> it = linkedList.iterator();
        while (it.hasNext()) {
            sb4.append(it.next().toString());
            if (it.hasNext()) {
                sb4.append("->");
            }
        }
    }

    /* renamed from: g */
    public String m49483g() {
        String message = super.getMessage();
        if (this.f61056e == null) {
            return message;
        }
        StringBuilder sb4 = message == null ? new StringBuilder() : new StringBuilder(message);
        sb4.append(" (through reference chain: ");
        StringBuilder sbM49484o = m49484o(sb4);
        sbM49484o.append(')');
        return sbM49484o.toString();
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return m49483g();
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        return m49483g();
    }

    /* renamed from: o */
    public StringBuilder m49484o(StringBuilder sb4) {
        m49482f(sb4);
        return sb4;
    }

    /* renamed from: p */
    public void m49485p(C18757a c18757a) {
        if (this.f61056e == null) {
            this.f61056e = new LinkedList<>();
        }
        if (this.f61056e.size() < 1000) {
            this.f61056e.addFirst(c18757a);
        }
    }

    /* renamed from: q */
    public JsonMappingException m49486q(Throwable th4) {
        initCause(th4);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }

    /* renamed from: com.fasterxml.jackson.databind.JsonMappingException$a */
    public static class C18757a implements Serializable {
        private static final long serialVersionUID = 2;

        /* renamed from: d */
        public transient Object f61058d;

        /* renamed from: e */
        public String f61059e;

        /* renamed from: f */
        public int f61060f;

        /* renamed from: g */
        public String f61061g;

        public C18757a() {
            this.f61060f = -1;
        }

        /* renamed from: a */
        public String m49487a() {
            if (this.f61061g == null) {
                StringBuilder sb4 = new StringBuilder();
                Object obj = this.f61058d;
                if (obj != null) {
                    Class<?> componentType = obj instanceof Class ? (Class) obj : obj.getClass();
                    int i14 = 0;
                    while (componentType.isArray()) {
                        componentType = componentType.getComponentType();
                        i14++;
                    }
                    sb4.append(componentType.getName());
                    while (true) {
                        i14--;
                        if (i14 < 0) {
                            break;
                        }
                        sb4.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                    }
                } else {
                    sb4.append("UNKNOWN");
                }
                sb4.append('[');
                if (this.f61059e != null) {
                    sb4.append('\"');
                    sb4.append(this.f61059e);
                    sb4.append('\"');
                } else {
                    int i15 = this.f61060f;
                    if (i15 >= 0) {
                        sb4.append(i15);
                    } else {
                        sb4.append('?');
                    }
                }
                sb4.append(']');
                this.f61061g = sb4.toString();
            }
            return this.f61061g;
        }

        public String toString() {
            return m49487a();
        }

        public Object writeReplace() {
            m49487a();
            return this;
        }

        public C18757a(Object obj, String str) {
            this.f61060f = -1;
            this.f61058d = obj;
            if (str != null) {
                this.f61059e = str;
                return;
            }
            throw new NullPointerException("Cannot pass null fieldName");
        }

        public C18757a(Object obj, int i14) {
            this.f61058d = obj;
            this.f61060f = i14;
        }
    }

    public JsonMappingException(Closeable closeable, String str, Throwable th4) {
        super(str, th4);
        this.f61057f = closeable;
        if (th4 instanceof JacksonException) {
            this.f61037d = ((JacksonException) th4).mo49461a();
        } else if (closeable instanceof AbstractC6657h) {
            this.f61037d = ((AbstractC6657h) closeable).mo4141z0();
        }
    }

    public JsonMappingException(Closeable closeable, String str, C6656g c6656g) {
        super(str, c6656g);
        this.f61057f = closeable;
    }
}
