package yj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import sj3.AbstractC68912h;

/* compiled from: InetSocketAddressSerializer.java */
/* renamed from: yj3.q */
/* loaded from: classes10.dex */
public class C85638q extends AbstractC85623i0<InetSocketAddress> {
    public C85638q() {
        super(InetSocketAddress.class);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo74322f(InetSocketAddress inetSocketAddress, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        String strSubstring;
        InetAddress address = inetSocketAddress.getAddress();
        String hostName = address == null ? inetSocketAddress.getHostName() : address.toString().trim();
        int iIndexOf = hostName.indexOf(47);
        if (iIndexOf >= 0) {
            if (iIndexOf == 0) {
                if (address instanceof Inet6Address) {
                    strSubstring = "[" + hostName.substring(1) + "]";
                } else {
                    strSubstring = hostName.substring(1);
                }
                hostName = strSubstring;
            } else {
                hostName = hostName.substring(0, iIndexOf);
            }
        }
        abstractC6655f.mo4094s1(hostName + ":" + inetSocketAddress.getPort());
    }

    @Override // yj3.AbstractC85623i0, ij3.AbstractC34825n
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo74331g(InetSocketAddress inetSocketAddress, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215324f(inetSocketAddress, InetSocketAddress.class, EnumC6659j.VALUE_STRING));
        mo74322f(inetSocketAddress, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }
}
