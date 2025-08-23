package p037b6;

import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: ExtractorUtil.java */
/* renamed from: b6.t */
/* loaded from: classes12.dex */
public final class C6096t {
    /* renamed from: a */
    public static void m27053a(boolean z14, String str) throws ParserException {
        if (!z14) {
            throw ParserException.m18851a(str, null);
        }
    }

    /* renamed from: b */
    public static boolean m27054b(InterfaceC6093r interfaceC6093r, byte[] bArr, int i14, int i15, boolean z14) throws IOException {
        try {
            return interfaceC6093r.mo26884i(bArr, i14, i15, z14);
        } catch (EOFException e14) {
            if (z14) {
                return false;
            }
            throw e14;
        }
    }

    /* renamed from: c */
    public static int m27055c(InterfaceC6093r interfaceC6093r, byte[] bArr, int i14, int i15) throws IOException {
        int i16 = 0;
        while (i16 < i15) {
            int iMo26882f = interfaceC6093r.mo26882f(bArr, i14 + i16, i15 - i16);
            if (iMo26882f == -1) {
                break;
            }
            i16 += iMo26882f;
        }
        return i16;
    }

    /* renamed from: d */
    public static boolean m27056d(InterfaceC6093r interfaceC6093r, byte[] bArr, int i14, int i15) throws IOException {
        try {
            interfaceC6093r.readFully(bArr, i14, i15);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m27057e(InterfaceC6093r interfaceC6093r, int i14) throws IOException {
        try {
            interfaceC6093r.mo26888m(i14);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
