package p037b6;

import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.nio.ByteBuffer;
import okio.Utf8;
import org.msgpack.core.MessagePack;

/* compiled from: Ac3Util.java */
/* renamed from: b6.b */
/* loaded from: classes12.dex */
public final class C6061b {

    /* renamed from: a */
    public static final int[] f31714a = {1, 2, 3, 6};

    /* renamed from: b */
    public static final int[] f31715b = {48000, 44100, 32000};

    /* renamed from: c */
    public static final int[] f31716c = {24000, 22050, 16000};

    /* renamed from: d */
    public static final int[] f31717d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e */
    public static final int[] f31718e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: f */
    public static final int[] f31719f = {69, 87, 104, 121, 139, 174, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* compiled from: Ac3Util.java */
    /* renamed from: b6.b$b */
    public static final class b {

        /* renamed from: a */
        public final String f31720a;

        /* renamed from: b */
        public final int f31721b;

        /* renamed from: c */
        public final int f31722c;

        /* renamed from: d */
        public final int f31723d;

        /* renamed from: e */
        public final int f31724e;

        /* renamed from: f */
        public final int f31725f;

        /* renamed from: g */
        public final int f31726g;

        public b(String str, int i14, int i15, int i16, int i17, int i18, int i19) {
            this.f31720a = str;
            this.f31721b = i14;
            this.f31723d = i15;
            this.f31722c = i16;
            this.f31724e = i17;
            this.f31725f = i18;
            this.f31726g = i19;
        }
    }

    /* renamed from: a */
    public static int m26890a(int i14, int i15, int i16) {
        return (i14 * i15) / (i16 * 32);
    }

    /* renamed from: b */
    public static int m26891b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i14 = iPosition; i14 <= iLimit; i14++) {
            if ((C4197k0.m19212O(byteBuffer, i14 + 4) & (-2)) == -126718022) {
                return i14 - iPosition;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public static int m26892c(int i14, int i15) {
        int i16 = i15 / 2;
        if (i14 < 0) {
            return -1;
        }
        int[] iArr = f31715b;
        if (i14 >= iArr.length || i15 < 0) {
            return -1;
        }
        int[] iArr2 = f31719f;
        if (i16 >= iArr2.length) {
            return -1;
        }
        int i17 = iArr[i14];
        if (i17 == 44100) {
            return (iArr2[i16] + (i15 % 2)) * 2;
        }
        int i18 = f31718e[i16];
        return i17 == 32000 ? i18 * 6 : i18 * 4;
    }

    /* renamed from: d */
    public static C4165a m26893d(C4212y c4212y, String str, String str2, DrmInitData drmInitData) {
        C4211x c4211x = new C4211x();
        c4211x.m19374m(c4212y);
        int i14 = f31715b[c4211x.m19369h(2)];
        c4211x.m19379r(8);
        int i15 = f31717d[c4211x.m19369h(3)];
        if (c4211x.m19369h(1) != 0) {
            i15++;
        }
        int i16 = f31718e[c4211x.m19369h(5)] * 1000;
        c4211x.m19364c();
        c4212y.m19401U(c4211x.m19365d());
        return new C4165a.b().m18919W(str).m18931i0("audio/ac3").m18907K(i15).m18932j0(i14).m18913Q(drmInitData).m18922Z(str2).m18906J(i16).m18926d0(i16).m18904H();
    }

    /* renamed from: e */
    public static int m26894e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f31714a[((byteBuffer.get(byteBuffer.position() + 4) & MessagePack.Code.NIL) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* renamed from: f */
    public static b m26895f(C4211x c4211x) {
        int iM26892c;
        int i14;
        int i15;
        int i16;
        String str;
        int i17;
        int i18;
        int i19;
        int i24;
        int i25;
        int i26;
        int iM19366e = c4211x.m19366e();
        c4211x.m19379r(40);
        boolean z14 = c4211x.m19369h(5) > 10;
        c4211x.m19377p(iM19366e);
        int i27 = -1;
        if (z14) {
            c4211x.m19379r(16);
            int iM19369h = c4211x.m19369h(2);
            if (iM19369h == 0) {
                i27 = 0;
            } else if (iM19369h == 1) {
                i27 = 1;
            } else if (iM19369h == 2) {
                i27 = 2;
            }
            c4211x.m19379r(3);
            iM26892c = (c4211x.m19369h(11) + 1) * 2;
            int iM19369h2 = c4211x.m19369h(2);
            if (iM19369h2 == 3) {
                i14 = f31716c[c4211x.m19369h(2)];
                i18 = 3;
                i19 = 6;
            } else {
                int iM19369h3 = c4211x.m19369h(2);
                int i28 = f31714a[iM19369h3];
                i18 = iM19369h3;
                i14 = f31715b[iM19369h2];
                i19 = i28;
            }
            i16 = i19 * 256;
            int iM26890a = m26890a(iM26892c, i14, i19);
            int iM19369h4 = c4211x.m19369h(3);
            boolean zM19368g = c4211x.m19368g();
            i15 = f31717d[iM19369h4] + (zM19368g ? 1 : 0);
            c4211x.m19379r(10);
            if (c4211x.m19368g()) {
                c4211x.m19379r(8);
            }
            if (iM19369h4 == 0) {
                c4211x.m19379r(5);
                if (c4211x.m19368g()) {
                    c4211x.m19379r(8);
                }
            }
            if (i27 == 1 && c4211x.m19368g()) {
                c4211x.m19379r(16);
            }
            if (c4211x.m19368g()) {
                if (iM19369h4 > 2) {
                    c4211x.m19379r(2);
                }
                if ((iM19369h4 & 1) == 0 || iM19369h4 <= 2) {
                    i25 = 6;
                } else {
                    i25 = 6;
                    c4211x.m19379r(6);
                }
                if ((iM19369h4 & 4) != 0) {
                    c4211x.m19379r(i25);
                }
                if (zM19368g && c4211x.m19368g()) {
                    c4211x.m19379r(5);
                }
                if (i27 == 0) {
                    if (c4211x.m19368g()) {
                        i26 = 6;
                        c4211x.m19379r(6);
                    } else {
                        i26 = 6;
                    }
                    if (iM19369h4 == 0 && c4211x.m19368g()) {
                        c4211x.m19379r(i26);
                    }
                    if (c4211x.m19368g()) {
                        c4211x.m19379r(i26);
                    }
                    int iM19369h5 = c4211x.m19369h(2);
                    if (iM19369h5 == 1) {
                        c4211x.m19379r(5);
                    } else if (iM19369h5 == 2) {
                        c4211x.m19379r(12);
                    } else if (iM19369h5 == 3) {
                        int iM19369h6 = c4211x.m19369h(5);
                        if (c4211x.m19368g()) {
                            c4211x.m19379r(5);
                            if (c4211x.m19368g()) {
                                c4211x.m19379r(4);
                            }
                            if (c4211x.m19368g()) {
                                c4211x.m19379r(4);
                            }
                            if (c4211x.m19368g()) {
                                c4211x.m19379r(4);
                            }
                            if (c4211x.m19368g()) {
                                c4211x.m19379r(4);
                            }
                            if (c4211x.m19368g()) {
                                c4211x.m19379r(4);
                            }
                            if (c4211x.m19368g()) {
                                c4211x.m19379r(4);
                            }
                            if (c4211x.m19368g()) {
                                c4211x.m19379r(4);
                            }
                            if (c4211x.m19368g()) {
                                if (c4211x.m19368g()) {
                                    c4211x.m19379r(4);
                                }
                                if (c4211x.m19368g()) {
                                    c4211x.m19379r(4);
                                }
                            }
                        }
                        if (c4211x.m19368g()) {
                            c4211x.m19379r(5);
                            if (c4211x.m19368g()) {
                                c4211x.m19379r(7);
                                if (c4211x.m19368g()) {
                                    c4211x.m19379r(8);
                                }
                            }
                        }
                        c4211x.m19379r((iM19369h6 + 2) * 8);
                        c4211x.m19364c();
                    }
                    if (iM19369h4 < 2) {
                        if (c4211x.m19368g()) {
                            c4211x.m19379r(14);
                        }
                        if (iM19369h4 == 0 && c4211x.m19368g()) {
                            c4211x.m19379r(14);
                        }
                    }
                    if (c4211x.m19368g()) {
                        if (i18 == 0) {
                            c4211x.m19379r(5);
                        } else {
                            for (int i29 = 0; i29 < i19; i29++) {
                                if (c4211x.m19368g()) {
                                    c4211x.m19379r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (c4211x.m19368g()) {
                c4211x.m19379r(5);
                if (iM19369h4 == 2) {
                    c4211x.m19379r(4);
                }
                if (iM19369h4 >= 6) {
                    c4211x.m19379r(2);
                }
                if (c4211x.m19368g()) {
                    c4211x.m19379r(8);
                }
                if (iM19369h4 == 0 && c4211x.m19368g()) {
                    c4211x.m19379r(8);
                }
                if (iM19369h2 < 3) {
                    c4211x.m19378q();
                }
            }
            if (i27 == 0 && i18 != 3) {
                c4211x.m19378q();
            }
            if (i27 == 2 && (i18 == 3 || c4211x.m19368g())) {
                i24 = 6;
                c4211x.m19379r(6);
            } else {
                i24 = 6;
            }
            str = (c4211x.m19368g() && c4211x.m19369h(i24) == 1 && c4211x.m19369h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i17 = iM26890a;
        } else {
            c4211x.m19379r(32);
            int iM19369h7 = c4211x.m19369h(2);
            String str2 = iM19369h7 == 3 ? null : "audio/ac3";
            int iM19369h8 = c4211x.m19369h(6);
            int i34 = f31718e[iM19369h8 / 2] * 1000;
            iM26892c = m26892c(iM19369h7, iM19369h8);
            c4211x.m19379r(8);
            int iM19369h9 = c4211x.m19369h(3);
            if ((iM19369h9 & 1) != 0 && iM19369h9 != 1) {
                c4211x.m19379r(2);
            }
            if ((iM19369h9 & 4) != 0) {
                c4211x.m19379r(2);
            }
            if (iM19369h9 == 2) {
                c4211x.m19379r(2);
            }
            int[] iArr = f31715b;
            i14 = iM19369h7 < iArr.length ? iArr[iM19369h7] : -1;
            i15 = f31717d[iM19369h9] + (c4211x.m19368g() ? 1 : 0);
            i16 = 1536;
            str = str2;
            i17 = i34;
        }
        return new b(str, i27, i15, i14, iM26892c, i16, i17);
    }

    /* renamed from: g */
    public static int m26896g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b14 = bArr[4];
        return m26892c((b14 & MessagePack.Code.NIL) >> 6, b14 & Utf8.REPLACEMENT_BYTE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.media3.common.C4165a m26897h(androidx.media3.common.util.C4212y r7, java.lang.String r8, java.lang.String r9, androidx.media3.common.DrmInitData r10) {
        /*
            androidx.media3.common.util.x r0 = new androidx.media3.common.util.x
            r0.<init>()
            r0.m19374m(r7)
            r1 = 13
            int r1 = r0.m19369h(r1)
            int r1 = r1 * 1000
            r2 = 3
            r0.m19379r(r2)
            r3 = 2
            int r3 = r0.m19369h(r3)
            int[] r4 = p037b6.C6061b.f31715b
            r3 = r4[r3]
            r4 = 10
            r0.m19379r(r4)
            int[] r4 = p037b6.C6061b.f31717d
            int r5 = r0.m19369h(r2)
            r4 = r4[r5]
            r5 = 1
            int r6 = r0.m19369h(r5)
            if (r6 == 0) goto L33
            int r4 = r4 + 1
        L33:
            r0.m19379r(r2)
            r2 = 4
            int r2 = r0.m19369h(r2)
            r0.m19379r(r5)
            if (r2 <= 0) goto L4f
            r2 = 6
            r0.m19379r(r2)
            int r2 = r0.m19369h(r5)
            if (r2 == 0) goto L4c
            int r4 = r4 + 2
        L4c:
            r0.m19379r(r5)
        L4f:
            int r2 = r0.m19363b()
            r6 = 7
            if (r2 <= r6) goto L62
            r0.m19379r(r6)
            int r2 = r0.m19369h(r5)
            if (r2 == 0) goto L62
            java.lang.String r2 = "audio/eac3-joc"
            goto L64
        L62:
            java.lang.String r2 = "audio/eac3"
        L64:
            r0.m19364c()
            int r0 = r0.m19365d()
            r7.m19401U(r0)
            androidx.media3.common.a$b r7 = new androidx.media3.common.a$b
            r7.<init>()
            androidx.media3.common.a$b r7 = r7.m18919W(r8)
            androidx.media3.common.a$b r7 = r7.m18931i0(r2)
            androidx.media3.common.a$b r7 = r7.m18907K(r4)
            androidx.media3.common.a$b r7 = r7.m18932j0(r3)
            androidx.media3.common.a$b r7 = r7.m18913Q(r10)
            androidx.media3.common.a$b r7 = r7.m18922Z(r9)
            androidx.media3.common.a$b r7 = r7.m18926d0(r1)
            androidx.media3.common.a r7 = r7.m18904H()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p037b6.C6061b.m26897h(androidx.media3.common.util.y, java.lang.String, java.lang.String, androidx.media3.common.DrmInitData):androidx.media3.common.a");
    }

    /* renamed from: i */
    public static int m26898i(ByteBuffer byteBuffer, int i14) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i14) + ((byteBuffer.get((byteBuffer.position() + i14) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* renamed from: j */
    public static int m26899j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b14 = bArr[7];
            if ((b14 & 254) == 186) {
                return 40 << ((bArr[(b14 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
