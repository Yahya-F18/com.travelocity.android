package p597s6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import p037b6.InterfaceC6086n0;

/* compiled from: TrackEncryptionBox.java */
/* renamed from: s6.q */
/* loaded from: classes12.dex */
public final class C67947q {

    /* renamed from: a */
    public final boolean f271716a;

    /* renamed from: b */
    public final String f271717b;

    /* renamed from: c */
    public final InterfaceC6086n0.a f271718c;

    /* renamed from: d */
    public final int f271719d;

    /* renamed from: e */
    public final byte[] f271720e;

    public C67947q(boolean z14, String str, int i14, byte[] bArr, int i15, int i16, byte[] bArr2) {
        C4176a.m19070a((bArr2 == null) ^ (i14 == 0));
        this.f271716a = z14;
        this.f271717b = str;
        this.f271719d = i14;
        this.f271720e = bArr2;
        this.f271718c = new InterfaceC6086n0.a(m213365a(str), bArr, i15, i16);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public static int m213365a(String str) {
        if (str == null) {
            return 1;
        }
        char c14 = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    c14 = 0;
                    break;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    c14 = 1;
                    break;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    c14 = 2;
                    break;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    c14 = 3;
                    break;
                }
                break;
        }
        switch (c14) {
            case 0:
            case 1:
                return 2;
            default:
                C4203p.m19342h("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
