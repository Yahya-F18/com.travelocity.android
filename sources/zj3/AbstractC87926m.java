package zj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.InterfaceC34824m;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import sj3.AbstractC68912h;

/* compiled from: TypeBase.java */
/* renamed from: zj3.m */
/* loaded from: classes10.dex */
public abstract class AbstractC87926m extends AbstractC34821j implements InterfaceC34824m {

    /* renamed from: m */
    public static final C87927n f363896m = C87927n.m276570i();

    /* renamed from: n */
    public static final AbstractC34821j[] f363897n = new AbstractC34821j[0];
    private static final long serialVersionUID = 1;

    /* renamed from: i */
    public final AbstractC34821j f363898i;

    /* renamed from: j */
    public final AbstractC34821j[] f363899j;

    /* renamed from: k */
    public final C87927n f363900k;

    /* renamed from: l */
    public volatile transient String f363901l;

    public AbstractC87926m(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, int i14, Object obj, Object obj2, boolean z14) {
        super(cls, i14, obj, obj2, z14);
        this.f363900k = c87927n == null ? f363896m : c87927n;
        this.f363898i = abstractC34821j;
        this.f363899j = abstractC34821jArr;
    }

    /* renamed from: Z */
    public static StringBuilder m276561Z(Class<?> cls, StringBuilder sb4, boolean z14) {
        if (!cls.isPrimitive()) {
            sb4.append('L');
            String name = cls.getName();
            int length = name.length();
            for (int i14 = 0; i14 < length; i14++) {
                char cCharAt = name.charAt(i14);
                if (cCharAt == '.') {
                    cCharAt = '/';
                }
                sb4.append(cCharAt);
            }
            if (z14) {
                sb4.append(';');
            }
            return sb4;
        }
        if (cls == Boolean.TYPE) {
            sb4.append('Z');
            return sb4;
        }
        if (cls == Byte.TYPE) {
            sb4.append('B');
            return sb4;
        }
        if (cls == Short.TYPE) {
            sb4.append('S');
            return sb4;
        }
        if (cls == Character.TYPE) {
            sb4.append('C');
            return sb4;
        }
        if (cls == Integer.TYPE) {
            sb4.append('I');
            return sb4;
        }
        if (cls == Long.TYPE) {
            sb4.append('J');
            return sb4;
        }
        if (cls == Float.TYPE) {
            sb4.append('F');
            return sb4;
        }
        if (cls == Double.TYPE) {
            sb4.append('D');
            return sb4;
        }
        if (cls == Void.TYPE) {
            sb4.append('V');
            return sb4;
        }
        throw new IllegalStateException("Unrecognized primitive type: " + cls.getName());
    }

    /* renamed from: a0 */
    public boolean m276562a0(int i14) {
        return this.f132415d.getTypeParameters().length == i14;
    }

    /* renamed from: b0 */
    public String mo276518b0() {
        return this.f132415d.getName();
    }

    @Override // com.fasterxml.jackson.core.type.AbstractC18754a
    /* renamed from: c */
    public String mo49470c() {
        String str = this.f363901l;
        return str == null ? mo276518b0() : str;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: d */
    public AbstractC34821j mo104043d(int i14) {
        return this.f363900k.m276573l(i14);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: e */
    public int mo104044e() {
        return this.f363900k.m276577p();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: g */
    public final AbstractC34821j mo104046g(Class<?> cls) {
        AbstractC34821j abstractC34821jMo104046g;
        AbstractC34821j[] abstractC34821jArr;
        if (cls == this.f132415d) {
            return this;
        }
        if (cls.isInterface() && (abstractC34821jArr = this.f363899j) != null) {
            int length = abstractC34821jArr.length;
            for (int i14 = 0; i14 < length; i14++) {
                AbstractC34821j abstractC34821jMo104046g2 = this.f363899j[i14].mo104046g(cls);
                if (abstractC34821jMo104046g2 != null) {
                    return abstractC34821jMo104046g2;
                }
            }
        }
        AbstractC34821j abstractC34821j = this.f363898i;
        if (abstractC34821j == null || (abstractC34821jMo104046g = abstractC34821j.mo104046g(cls)) == null) {
            return null;
        }
        return abstractC34821jMo104046g;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: h */
    public C87927n mo104047h() {
        return this.f363900k;
    }

    @Override // ij3.InterfaceC34824m
    /* renamed from: j */
    public void mo3994j(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756c = new C18756c(this, EnumC6659j.VALUE_STRING);
        abstractC68912h.mo215325g(abstractC6655f, c18756c);
        mo3995l(abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756c);
    }

    @Override // ij3.InterfaceC34824m
    /* renamed from: l */
    public void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4094s1(mo49470c());
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: p */
    public List<AbstractC34821j> mo104052p() {
        AbstractC34821j[] abstractC34821jArr = this.f363899j;
        if (abstractC34821jArr == null) {
            return Collections.EMPTY_LIST;
        }
        int length = abstractC34821jArr.length;
        return length != 0 ? length != 1 ? Arrays.asList(abstractC34821jArr) : Collections.singletonList(abstractC34821jArr[0]) : Collections.EMPTY_LIST;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: t */
    public AbstractC34821j mo104056t() {
        return this.f363898i;
    }
}
