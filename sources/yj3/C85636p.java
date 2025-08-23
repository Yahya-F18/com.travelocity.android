package yj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.net.InetAddress;
import sj3.AbstractC68912h;
import wj3.InterfaceC79581i;

/* compiled from: InetAddressSerializer.java */
/* renamed from: yj3.p */
/* loaded from: classes10.dex */
public class C85636p extends AbstractC85623i0<InetAddress> implements InterfaceC79581i {

    /* renamed from: f */
    public final boolean f353214f;

    public C85636p() {
        this(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34825n<?> mo74321a(ij3.AbstractC34812a0 r2, ij3.InterfaceC34815d r3) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r1 = this;
            java.lang.Class r0 = r1.mo104078c()
            aj3.k$d r2 = r1.m268990q(r2, r3, r0)
            if (r2 == 0) goto L1a
            aj3.k$c r2 = r2.m3661i()
            boolean r3 = r2.m3651a()
            if (r3 != 0) goto L18
            aj3.k$c r3 = aj3.InterfaceC1146k.c.ARRAY
            if (r2 != r3) goto L1a
        L18:
            r2 = 1
            goto L1b
        L1a:
            r2 = 0
        L1b:
            boolean r3 = r1.f353214f
            if (r2 == r3) goto L24
            yj3.p r1 = new yj3.p
            r1.<init>(r2)
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yj3.C85636p.mo74321a(ij3.a0, ij3.d):ij3.n");
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo74322f(InetAddress inetAddress, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        String strTrim;
        if (this.f353214f) {
            strTrim = inetAddress.getHostAddress();
        } else {
            strTrim = inetAddress.toString().trim();
            int iIndexOf = strTrim.indexOf(47);
            if (iIndexOf >= 0) {
                strTrim = iIndexOf == 0 ? strTrim.substring(1) : strTrim.substring(0, iIndexOf);
            }
        }
        abstractC6655f.mo4094s1(strTrim);
    }

    @Override // yj3.AbstractC85623i0, ij3.AbstractC34825n
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo74331g(InetAddress inetAddress, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215324f(inetAddress, InetAddress.class, EnumC6659j.VALUE_STRING));
        mo74322f(inetAddress, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    public C85636p(boolean z14) {
        super(InetAddress.class);
        this.f353214f = z14;
    }
}
