package fr3;

import cr3.EnumC20577t;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: StatusLine.java */
/* renamed from: fr3.p */
/* loaded from: classes11.dex */
public final class C27937p {

    /* renamed from: a */
    public final EnumC20577t f103468a;

    /* renamed from: b */
    public final int f103469b;

    /* renamed from: c */
    public final String f103470c;

    public C27937p(EnumC20577t enumC20577t, int i14, String str) {
        this.f103468a = enumC20577t;
        this.f103469b = i14;
        this.f103470c = str;
    }

    /* renamed from: a */
    public static C27937p m83235a(String str) throws NumberFormatException, IOException {
        EnumC20577t enumC20577t;
        int i14;
        String strSubstring;
        if (str.startsWith("HTTP/1.")) {
            i14 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                enumC20577t = EnumC20577t.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                enumC20577t = EnumC20577t.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            enumC20577t = EnumC20577t.HTTP_1_0;
            i14 = 4;
        }
        int i15 = i14 + 3;
        if (str.length() < i15) {
            throw new ProtocolException("Unexpected status line: " + str);
        }
        try {
            int i16 = Integer.parseInt(str.substring(i14, i15));
            if (str.length() <= i15) {
                strSubstring = "";
            } else {
                if (str.charAt(i15) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                strSubstring = str.substring(i14 + 4);
            }
            return new C27937p(enumC20577t, i16, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f103468a == EnumC20577t.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb4.append(' ');
        sb4.append(this.f103469b);
        if (this.f103470c != null) {
            sb4.append(' ');
            sb4.append(this.f103470c);
        }
        return sb4.toString();
    }
}
