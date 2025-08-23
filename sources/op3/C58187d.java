package op3;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19424b;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19423a;
import com.google.gson.InterfaceC19445w;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import np3.InterfaceC55849a;
import np3.InterfaceC55852d;
import np3.InterfaceC55853e;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;

/* compiled from: Excluder.java */
/* renamed from: op3.d */
/* loaded from: classes10.dex */
public final class C58187d implements InterfaceC19445w, Cloneable {

    /* renamed from: j */
    public static final C58187d f231454j = new C58187d();

    /* renamed from: d */
    public double f231455d = -1.0d;

    /* renamed from: e */
    public int f231456e = ModuleDescriptor.MODULE_VERSION;

    /* renamed from: f */
    public boolean f231457f = true;

    /* renamed from: g */
    public boolean f231458g;

    /* renamed from: h */
    public List<InterfaceC19423a> f231459h;

    /* renamed from: i */
    public List<InterfaceC19423a> f231460i;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Excluder.java */
    /* renamed from: op3.d$a */
    public class a<T> extends AbstractC19444v<T> {

        /* renamed from: a */
        public AbstractC19444v<T> f231461a;

        /* renamed from: b */
        public final /* synthetic */ boolean f231462b;

        /* renamed from: c */
        public final /* synthetic */ boolean f231463c;

        /* renamed from: d */
        public final /* synthetic */ C19427e f231464d;

        /* renamed from: e */
        public final /* synthetic */ C73923a f231465e;

        public a(boolean z14, boolean z15, C19427e c19427e, C73923a c73923a) {
            this.f231462b = z14;
            this.f231463c = z15;
            this.f231464d = c19427e;
            this.f231465e = c73923a;
        }

        /* renamed from: a */
        public final AbstractC19444v<T> m182046a() {
            AbstractC19444v<T> abstractC19444v = this.f231461a;
            if (abstractC19444v != null) {
                return abstractC19444v;
            }
            AbstractC19444v<T> abstractC19444vM53913s = this.f231464d.m53913s(C58187d.this, this.f231465e);
            this.f231461a = abstractC19444vM53913s;
            return abstractC19444vM53913s;
        }

        @Override // com.google.gson.AbstractC19444v
        public T read(C76131a c76131a) throws IOException {
            if (!this.f231462b) {
                return m182046a().read(c76131a);
            }
            c76131a.skipValue();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c c76133c, T t14) throws IOException {
            if (this.f231463c) {
                c76133c.mo189884x();
            } else {
                m182046a().write(c76133c, t14);
            }
        }
    }

    public C58187d() {
        List<InterfaceC19423a> list = Collections.EMPTY_LIST;
        this.f231459h = list;
        this.f231460i = list;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C58187d clone() {
        try {
            return (C58187d) super.clone();
        } catch (CloneNotSupportedException e14) {
            throw new AssertionError(e14);
        }
    }

    /* renamed from: c */
    public boolean m182035c(Class<?> cls, boolean z14) {
        return m182036d(cls) || m182037e(cls, z14);
    }

    @Override // com.google.gson.InterfaceC19445w
    public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
        Class<? super T> rawType = c73923a.getRawType();
        boolean zM182036d = m182036d(rawType);
        boolean z14 = zM182036d || m182037e(rawType, true);
        boolean z15 = zM182036d || m182037e(rawType, false);
        if (z14 || z15) {
            return new a(z15, z14, c19427e, c73923a);
        }
        return null;
    }

    /* renamed from: d */
    public final boolean m182036d(Class<?> cls) {
        if (this.f231455d != -1.0d && !m182044l((InterfaceC55852d) cls.getAnnotation(InterfaceC55852d.class), (InterfaceC55853e) cls.getAnnotation(InterfaceC55853e.class))) {
            return true;
        }
        if (this.f231457f || !m182040h(cls)) {
            return m182039g(cls);
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m182037e(Class<?> cls, boolean z14) {
        Iterator<InterfaceC19423a> it = (z14 ? this.f231459h : this.f231460i).iterator();
        while (it.hasNext()) {
            if (it.next().shouldSkipClass(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m182038f(Field field, boolean z14) {
        InterfaceC55849a interfaceC55849a;
        if ((this.f231456e & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f231455d != -1.0d && !m182044l((InterfaceC55852d) field.getAnnotation(InterfaceC55852d.class), (InterfaceC55853e) field.getAnnotation(InterfaceC55853e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f231458g && ((interfaceC55849a = (InterfaceC55849a) field.getAnnotation(InterfaceC55849a.class)) == null || (!z14 ? interfaceC55849a.deserialize() : interfaceC55849a.serialize()))) {
            return true;
        }
        if ((!this.f231457f && m182040h(field.getType())) || m182039g(field.getType())) {
            return true;
        }
        List<InterfaceC19423a> list = z14 ? this.f231459h : this.f231460i;
        if (list.isEmpty()) {
            return false;
        }
        C19424b c19424b = new C19424b(field);
        Iterator<InterfaceC19423a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().shouldSkipField(c19424b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m182039g(Class<?> cls) {
        if (Enum.class.isAssignableFrom(cls) || m182041i(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    /* renamed from: h */
    public final boolean m182040h(Class<?> cls) {
        return cls.isMemberClass() && !m182041i(cls);
    }

    /* renamed from: i */
    public final boolean m182041i(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    /* renamed from: j */
    public final boolean m182042j(InterfaceC55852d interfaceC55852d) {
        if (interfaceC55852d != null) {
            return this.f231455d >= interfaceC55852d.value();
        }
        return true;
    }

    /* renamed from: k */
    public final boolean m182043k(InterfaceC55853e interfaceC55853e) {
        if (interfaceC55853e != null) {
            return this.f231455d < interfaceC55853e.value();
        }
        return true;
    }

    /* renamed from: l */
    public final boolean m182044l(InterfaceC55852d interfaceC55852d, InterfaceC55853e interfaceC55853e) {
        return m182042j(interfaceC55852d) && m182043k(interfaceC55853e);
    }

    /* renamed from: m */
    public C58187d m182045m(InterfaceC19423a interfaceC19423a, boolean z14, boolean z15) {
        C58187d c58187dClone = clone();
        if (z14) {
            ArrayList arrayList = new ArrayList(this.f231459h);
            c58187dClone.f231459h = arrayList;
            arrayList.add(interfaceC19423a);
        }
        if (z15) {
            ArrayList arrayList2 = new ArrayList(this.f231460i);
            c58187dClone.f231460i = arrayList2;
            arrayList2.add(interfaceC19423a);
        }
        return c58187dClone;
    }
}
