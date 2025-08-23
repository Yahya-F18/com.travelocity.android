package wj3;

import ij3.AbstractC34814c;
import ij3.AbstractC34825n;
import ij3.C34836y;
import ij3.EnumC34827p;
import java.util.Collections;
import java.util.List;
import pj3.AbstractC60351j;
import xj3.C83055i;

/* compiled from: BeanSerializerBuilder.java */
/* renamed from: wj3.e */
/* loaded from: classes10.dex */
public class C79577e {

    /* renamed from: i */
    public static final C79575c[] f328412i = new C79575c[0];

    /* renamed from: a */
    public final AbstractC34814c f328413a;

    /* renamed from: b */
    public C34836y f328414b;

    /* renamed from: c */
    public List<C79575c> f328415c = Collections.EMPTY_LIST;

    /* renamed from: d */
    public C79575c[] f328416d;

    /* renamed from: e */
    public C79573a f328417e;

    /* renamed from: f */
    public Object f328418f;

    /* renamed from: g */
    public AbstractC60351j f328419g;

    /* renamed from: h */
    public C83055i f328420h;

    public C79577e(AbstractC34814c abstractC34814c) {
        this.f328413a = abstractC34814c;
    }

    /* renamed from: a */
    public AbstractC34825n<?> m250822a() throws SecurityException {
        C79575c[] c79575cArr;
        if (this.f328419g != null && this.f328414b.m121989F(EnumC34827p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            this.f328419g.m188478i(this.f328414b.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        C79573a c79573a = this.f328417e;
        if (c79573a != null) {
            c79573a.m250755a(this.f328414b);
        }
        List<C79575c> list = this.f328415c;
        if (list == null || list.isEmpty()) {
            if (this.f328417e == null && this.f328420h == null) {
                return null;
            }
            c79575cArr = f328412i;
        } else {
            List<C79575c> list2 = this.f328415c;
            c79575cArr = (C79575c[]) list2.toArray(new C79575c[list2.size()]);
            if (this.f328414b.m121989F(EnumC34827p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                for (C79575c c79575c : c79575cArr) {
                    c79575c.m250803n(this.f328414b);
                }
            }
        }
        C79575c[] c79575cArr2 = this.f328416d;
        if (c79575cArr2 == null || c79575cArr2.length == this.f328415c.size()) {
            return new C79576d(this.f328413a.m103892z(), this, c79575cArr, this.f328416d);
        }
        throw new IllegalStateException(String.format("Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)", Integer.valueOf(this.f328415c.size()), Integer.valueOf(this.f328416d.length)));
    }

    /* renamed from: b */
    public C79576d m250823b() {
        return C79576d.m250816J(this.f328413a.m103892z(), this);
    }

    /* renamed from: c */
    public C79573a m250824c() {
        return this.f328417e;
    }

    /* renamed from: d */
    public AbstractC34814c m250825d() {
        return this.f328413a;
    }

    /* renamed from: e */
    public Object m250826e() {
        return this.f328418f;
    }

    /* renamed from: f */
    public C83055i m250827f() {
        return this.f328420h;
    }

    /* renamed from: g */
    public List<C79575c> m250828g() {
        return this.f328415c;
    }

    /* renamed from: h */
    public AbstractC60351j m250829h() {
        return this.f328419g;
    }

    /* renamed from: i */
    public void m250830i(C79573a c79573a) {
        this.f328417e = c79573a;
    }

    /* renamed from: j */
    public void m250831j(C34836y c34836y) {
        this.f328414b = c34836y;
    }

    /* renamed from: k */
    public void m250832k(Object obj) {
        this.f328418f = obj;
    }

    /* renamed from: l */
    public void m250833l(C79575c[] c79575cArr) {
        if (c79575cArr != null && c79575cArr.length != this.f328415c.size()) {
            throw new IllegalArgumentException(String.format("Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)", Integer.valueOf(c79575cArr.length), Integer.valueOf(this.f328415c.size())));
        }
        this.f328416d = c79575cArr;
    }

    /* renamed from: m */
    public void m250834m(C83055i c83055i) {
        this.f328420h = c83055i;
    }

    /* renamed from: n */
    public void m250835n(List<C79575c> list) {
        this.f328415c = list;
    }

    /* renamed from: o */
    public void m250836o(AbstractC60351j abstractC60351j) {
        if (this.f328419g == null) {
            this.f328419g = abstractC60351j;
            return;
        }
        throw new IllegalArgumentException("Multiple type ids specified with " + this.f328419g + " and " + abstractC60351j);
    }
}
