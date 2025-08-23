package p037b6;

import android.net.Uri;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4185e0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import nm3.AbstractC55507l0;
import p055c6.C7563b;
import p170d6.C21280b;
import p200e5.C24020q;
import p201e6.C24124a;
import p202e7.C24254a0;
import p202e7.C24255b;
import p202e7.C24261e;
import p202e7.C24267h;
import p202e7.C24268h0;
import p202e7.C24271j;
import p231f6.C26428d;
import p232f7.C26477b;
import p262g6.C28907b;
import p263g7.C29049a;
import p280h6.C31413a;
import p311i6.C33694a;
import p529q6.C62006e;
import p565r6.C63714f;
import p597s6.C67937g;
import p597s6.C67941k;
import p612t6.C71831d;
import p633u6.C74864a;
import p664v6.C77299h;
import p664v6.C77310s;
import p664v6.InterfaceC77309r;

/* compiled from: DefaultExtractorsFactory.java */
/* renamed from: b6.l */
/* loaded from: classes12.dex */
public final class C6081l implements InterfaceC6098v {

    /* renamed from: r */
    public static final int[] f31829r = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20};

    /* renamed from: s */
    public static final a f31830s = new a(new a.InterfaceC89314a() { // from class: b6.j
        @Override // p037b6.C6081l.a.InterfaceC89314a
        /* renamed from: a */
        public final Constructor mo26994a() {
            return C6081l.m26997j();
        }
    });

    /* renamed from: t */
    public static final a f31831t = new a(new a.InterfaceC89314a() { // from class: b6.k
        @Override // p037b6.C6081l.a.InterfaceC89314a
        /* renamed from: a */
        public final Constructor mo26994a() {
            return C6081l.m26998k();
        }
    });

    /* renamed from: b */
    public boolean f31832b;

    /* renamed from: c */
    public boolean f31833c;

    /* renamed from: d */
    public int f31834d;

    /* renamed from: e */
    public int f31835e;

    /* renamed from: f */
    public int f31836f;

    /* renamed from: g */
    public int f31837g;

    /* renamed from: h */
    public int f31838h;

    /* renamed from: i */
    public int f31839i;

    /* renamed from: j */
    public int f31840j;

    /* renamed from: l */
    public int f31842l;

    /* renamed from: m */
    public AbstractC55507l0<C4165a> f31843m;

    /* renamed from: o */
    public boolean f31845o;

    /* renamed from: q */
    public int f31847q;

    /* renamed from: k */
    public int f31841k = 1;

    /* renamed from: n */
    public int f31844n = 112800;

    /* renamed from: p */
    public InterfaceC77309r.a f31846p = new C77299h();

    /* compiled from: DefaultExtractorsFactory.java */
    /* renamed from: b6.l$a */
    public static final class a {

        /* renamed from: a */
        public final InterfaceC89314a f31848a;

        /* renamed from: b */
        public final AtomicBoolean f31849b = new AtomicBoolean(false);

        /* renamed from: c */
        public Constructor<? extends InterfaceC6091q> f31850c;

        /* compiled from: DefaultExtractorsFactory.java */
        /* renamed from: b6.l$a$a, reason: collision with other inner class name */
        public interface InterfaceC89314a {
            /* renamed from: a */
            Constructor<? extends InterfaceC6091q> mo26994a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC89314a interfaceC89314a) {
            this.f31848a = interfaceC89314a;
        }

        /* renamed from: a */
        public InterfaceC6091q m27007a(Object... objArr) {
            Constructor<? extends InterfaceC6091q> constructorM27008b = m27008b();
            if (constructorM27008b == null) {
                return null;
            }
            try {
                return constructorM27008b.newInstance(objArr);
            } catch (Exception e14) {
                throw new IllegalStateException("Unexpected error creating extractor", e14);
            }
        }

        /* renamed from: b */
        public final Constructor<? extends InterfaceC6091q> m27008b() {
            synchronized (this.f31849b) {
                if (this.f31849b.get()) {
                    return this.f31850c;
                }
                try {
                    return this.f31848a.mo26994a();
                } catch (ClassNotFoundException unused) {
                    this.f31849b.set(true);
                    return this.f31850c;
                } catch (Exception e14) {
                    throw new RuntimeException("Error instantiating extension", e14);
                }
            }
        }
    }

    /* renamed from: j */
    public static Constructor<? extends InterfaceC6091q> m26997j() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC6091q.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* renamed from: k */
    public static Constructor<? extends InterfaceC6091q> m26998k() throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC6091q.class).getConstructor(null);
    }

    @Override // p037b6.InterfaceC6098v
    /* renamed from: c */
    public synchronized InterfaceC6091q[] mo27001c(Uri uri, Map<String, List<String>> map) {
        InterfaceC6091q[] interfaceC6091qArr;
        try {
            int[] iArr = f31829r;
            ArrayList arrayList = new ArrayList(iArr.length);
            int iM70674b = C24020q.m70674b(map);
            if (iM70674b != -1) {
                m27003h(iM70674b, arrayList);
            }
            int iM70675c = C24020q.m70675c(uri);
            if (iM70675c != -1 && iM70675c != iM70674b) {
                m27003h(iM70675c, arrayList);
            }
            for (int i14 : iArr) {
                if (i14 != iM70674b && i14 != iM70675c) {
                    m27003h(i14, arrayList);
                }
            }
            interfaceC6091qArr = new InterfaceC6091q[arrayList.size()];
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                InterfaceC6091q c77310s = arrayList.get(i15);
                if (this.f31845o && !(c77310s.mo27036d() instanceof C67937g) && !(c77310s.mo27036d() instanceof C67941k) && !(c77310s.mo27036d() instanceof C24268h0) && !(c77310s.mo27036d() instanceof C21280b) && !(c77310s.mo27036d() instanceof C62006e)) {
                    c77310s = new C77310s(c77310s, this.f31846p);
                }
                interfaceC6091qArr[i15] = c77310s;
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return interfaceC6091qArr;
    }

    @Override // p037b6.InterfaceC6098v
    /* renamed from: d */
    public synchronized InterfaceC6091q[] mo27002d() {
        return mo27001c(Uri.EMPTY, new HashMap());
    }

    /* renamed from: h */
    public final void m27003h(int i14, List<InterfaceC6091q> list) {
        switch (i14) {
            case 0:
                list.add(new C24255b());
                break;
            case 1:
                list.add(new C24261e());
                break;
            case 2:
                list.add(new C24267h(this.f31834d | (this.f31832b ? 1 : 0) | (this.f31833c ? 2 : 0)));
                break;
            case 3:
                list.add(new C7563b(this.f31835e | (this.f31832b ? 1 : 0) | (this.f31833c ? 2 : 0)));
                break;
            case 4:
                InterfaceC6091q interfaceC6091qM27007a = f31830s.m27007a(Integer.valueOf(this.f31836f));
                if (interfaceC6091qM27007a == null) {
                    list.add(new C26428d(this.f31836f));
                    break;
                } else {
                    list.add(interfaceC6091qM27007a);
                    break;
                }
            case 5:
                list.add(new C28907b());
                break;
            case 6:
                list.add(new C62006e(this.f31846p, this.f31837g | (this.f31845o ? 0 : 2)));
                break;
            case 7:
                list.add(new C63714f(this.f31840j | (this.f31832b ? 1 : 0) | (this.f31833c ? 2 : 0)));
                break;
            case 8:
                list.add(new C67937g(this.f31846p, this.f31839i | (this.f31845o ? 0 : 32)));
                list.add(new C67941k(this.f31846p, this.f31838h | (this.f31845o ? 0 : 16)));
                break;
            case 9:
                list.add(new C71831d());
                break;
            case 10:
                list.add(new C24254a0());
                break;
            case 11:
                if (this.f31843m == null) {
                    this.f31843m = AbstractC55507l0.m172888A();
                }
                list.add(new C24268h0(this.f31841k, !this.f31845o ? 1 : 0, this.f31846p, new C4185e0(0L), new C24271j(this.f31842l, this.f31843m), this.f31844n));
                break;
            case 12:
                list.add(new C26477b());
                break;
            case 14:
                list.add(new C33694a(this.f31847q));
                break;
            case 15:
                InterfaceC6091q interfaceC6091qM27007a2 = f31831t.m27007a(new Object[0]);
                if (interfaceC6091qM27007a2 != null) {
                    list.add(interfaceC6091qM27007a2);
                    break;
                }
                break;
            case 16:
                list.add(new C21280b(!this.f31845o ? 1 : 0, this.f31846p));
                break;
            case 17:
                list.add(new C74864a());
                break;
            case 18:
                list.add(new C29049a());
                break;
            case 19:
                list.add(new C24124a());
                break;
            case 20:
                int i15 = this.f31838h;
                if ((i15 & 2) == 0 && (i15 & 4) == 0) {
                    list.add(new C31413a());
                    break;
                }
                break;
        }
    }

    @Override // p037b6.InterfaceC6098v
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public synchronized C6081l mo27000b(boolean z14) {
        this.f31845o = z14;
        return this;
    }

    /* renamed from: l */
    public synchronized C6081l m27005l(int i14) {
        this.f31847q = i14;
        return this;
    }

    @Override // p037b6.InterfaceC6098v
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public synchronized C6081l mo26999a(InterfaceC77309r.a aVar) {
        this.f31846p = aVar;
        return this;
    }
}
