package ej3;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Objects;

/* compiled from: ContentReference.java */
/* renamed from: ej3.d */
/* loaded from: classes9.dex */
public class C24963d implements Serializable {

    /* renamed from: h */
    public static final C24963d f89794h = new C24963d(false, null);
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final transient Object f89795d;

    /* renamed from: e */
    public final int f89796e;

    /* renamed from: f */
    public final int f89797f;

    /* renamed from: g */
    public final boolean f89798g;

    public C24963d(boolean z14, Object obj) {
        this(z14, obj, -1, -1);
    }

    /* renamed from: i */
    public static C24963d m74144i(boolean z14, Object obj) {
        return new C24963d(z14, obj);
    }

    /* renamed from: p */
    public static C24963d m74145p(Object obj) {
        return m74146q(false, obj);
    }

    /* renamed from: q */
    public static C24963d m74146q(boolean z14, Object obj) {
        return obj instanceof C24963d ? (C24963d) obj : new C24963d(z14, obj);
    }

    /* renamed from: r */
    public static C24963d m74147r() {
        return f89794h;
    }

    /* renamed from: a */
    public int m74148a(StringBuilder sb4, String str) {
        sb4.append('\"');
        int length = str.length();
        for (int i14 = 0; i14 < length; i14++) {
            char cCharAt = str.charAt(i14);
            if (!Character.isISOControl(cCharAt) || !m74149b(sb4, cCharAt)) {
                sb4.append(cCharAt);
            }
        }
        sb4.append('\"');
        return str.length();
    }

    /* renamed from: b */
    public boolean m74149b(StringBuilder sb4, int i14) {
        if (i14 == 13 || i14 == 10) {
            return false;
        }
        sb4.append('\\');
        sb4.append('u');
        sb4.append(C24961b.m74142l((i14 >> 12) & 15));
        sb4.append(C24961b.m74142l((i14 >> 8) & 15));
        sb4.append(C24961b.m74142l((i14 >> 4) & 15));
        sb4.append(C24961b.m74142l(i14 & 15));
        return true;
    }

    /* renamed from: c */
    public String m74150c(CharSequence charSequence, int[] iArr, int i14) {
        m74153f(iArr, charSequence.length());
        int i15 = iArr[0];
        return charSequence.subSequence(i15, Math.min(iArr[1], i14) + i15).toString();
    }

    /* renamed from: d */
    public String m74151d(byte[] bArr, int[] iArr, int i14) {
        m74153f(iArr, bArr.length);
        return new String(bArr, iArr[0], Math.min(iArr[1], i14), Charset.forName("UTF-8"));
    }

    /* renamed from: e */
    public String m74152e(char[] cArr, int[] iArr, int i14) {
        m74153f(iArr, cArr.length);
        return new String(cArr, iArr[0], Math.min(iArr[1], i14));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C24963d)) {
            return false;
        }
        C24963d c24963d = (C24963d) obj;
        if (this.f89796e != c24963d.f89796e || this.f89797f != c24963d.f89797f) {
            return false;
        }
        Object obj2 = c24963d.f89795d;
        Object obj3 = this.f89795d;
        if (obj3 == null) {
            return obj2 == null;
        }
        if (obj2 == null) {
            return false;
        }
        return ((obj3 instanceof File) || (obj3 instanceof URL) || (obj3 instanceof URI)) ? obj3.equals(obj2) : obj3 == obj2;
    }

    /* renamed from: f */
    public void m74153f(int[] iArr, int i14) {
        int i15 = iArr[0];
        if (i15 < 0) {
            i15 = 0;
        } else if (i15 >= i14) {
            i15 = i14;
        }
        iArr[0] = i15;
        int i16 = iArr[1];
        int i17 = i14 - i15;
        if (i16 < 0 || i16 > i17) {
            iArr[1] = i17;
        }
    }

    /* renamed from: g */
    public StringBuilder m74154g(StringBuilder sb4) {
        String strM74151d;
        Object objM74158m = m74158m();
        if (objM74158m == null) {
            sb4.append("UNKNOWN");
            return sb4;
        }
        Class<?> cls = objM74158m instanceof Class ? (Class) objM74158m : objM74158m.getClass();
        String name = cls.getName();
        if (name.startsWith("java.")) {
            name = cls.getSimpleName();
        } else if (objM74158m instanceof byte[]) {
            name = "byte[]";
        } else if (objM74158m instanceof char[]) {
            name = "char[]";
        }
        sb4.append('(');
        sb4.append(name);
        sb4.append(')');
        if (m74159n()) {
            int iM74160o = m74160o();
            int[] iArr = {m74157l(), m74156j()};
            String str = " chars";
            if (objM74158m instanceof CharSequence) {
                strM74151d = m74150c((CharSequence) objM74158m, iArr, iM74160o);
            } else if (objM74158m instanceof char[]) {
                strM74151d = m74152e((char[]) objM74158m, iArr, iM74160o);
            } else if (objM74158m instanceof byte[]) {
                strM74151d = m74151d((byte[]) objM74158m, iArr, iM74160o);
                str = " bytes";
            } else {
                strM74151d = null;
            }
            if (strM74151d != null) {
                m74148a(sb4, strM74151d);
                if (iArr[1] > iM74160o) {
                    sb4.append("[truncated ");
                    sb4.append(iArr[1] - iM74160o);
                    sb4.append(str);
                    sb4.append(']');
                    return sb4;
                }
            }
        } else if (objM74158m instanceof byte[]) {
            int iM74156j = m74156j();
            if (iM74156j < 0) {
                iM74156j = ((byte[]) objM74158m).length;
            }
            sb4.append('[');
            sb4.append(iM74156j);
            sb4.append(" bytes]");
        }
        return sb4;
    }

    /* renamed from: h */
    public String m74155h() {
        return m74154g(new StringBuilder(200)).toString();
    }

    public int hashCode() {
        return Objects.hashCode(this.f89795d);
    }

    /* renamed from: j */
    public int m74156j() {
        return this.f89797f;
    }

    /* renamed from: l */
    public int m74157l() {
        return this.f89796e;
    }

    /* renamed from: m */
    public Object m74158m() {
        return this.f89795d;
    }

    /* renamed from: n */
    public boolean m74159n() {
        return this.f89798g;
    }

    /* renamed from: o */
    public int m74160o() {
        return TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY;
    }

    public Object readResolve() {
        return f89794h;
    }

    public C24963d(boolean z14, Object obj, int i14, int i15) {
        this.f89798g = z14;
        this.f89795d = obj;
        this.f89796e = i14;
        this.f89797f = i15;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
    }
}
