package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* compiled from: Utf8.java */
/* renamed from: com.google.protobuf.u1 */
/* loaded from: classes11.dex */
public final class C19520u1 {

    /* renamed from: a */
    public static final b f64664a;

    /* compiled from: Utf8.java */
    /* renamed from: com.google.protobuf.u1$a */
    public static class a {
        /* renamed from: h */
        public static void m54915h(byte b14, byte b15, byte b16, byte b17, char[] cArr, int i14) throws InvalidProtocolBufferException {
            if (m54920m(b15) || (((b14 << 28) + (b15 + 112)) >> 30) != 0 || m54920m(b16) || m54920m(b17)) {
                throw InvalidProtocolBufferException.m54136d();
            }
            int iM54925r = ((b14 & 7) << 18) | (m54925r(b15) << 12) | (m54925r(b16) << 6) | m54925r(b17);
            cArr[i14] = m54919l(iM54925r);
            cArr[i14 + 1] = m54924q(iM54925r);
        }

        /* renamed from: i */
        public static void m54916i(byte b14, char[] cArr, int i14) {
            cArr[i14] = (char) b14;
        }

        /* renamed from: j */
        public static void m54917j(byte b14, byte b15, byte b16, char[] cArr, int i14) throws InvalidProtocolBufferException {
            if (m54920m(b15) || ((b14 == -32 && b15 < -96) || ((b14 == -19 && b15 >= -96) || m54920m(b16)))) {
                throw InvalidProtocolBufferException.m54136d();
            }
            cArr[i14] = (char) (((b14 & 15) << 12) | (m54925r(b15) << 6) | m54925r(b16));
        }

        /* renamed from: k */
        public static void m54918k(byte b14, byte b15, char[] cArr, int i14) throws InvalidProtocolBufferException {
            if (b14 < -62 || m54920m(b15)) {
                throw InvalidProtocolBufferException.m54136d();
            }
            cArr[i14] = (char) (((b14 & 31) << 6) | m54925r(b15));
        }

        /* renamed from: l */
        public static char m54919l(int i14) {
            return (char) ((i14 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        }

        /* renamed from: m */
        public static boolean m54920m(byte b14) {
            return b14 > -65;
        }

        /* renamed from: n */
        public static boolean m54921n(byte b14) {
            return b14 >= 0;
        }

        /* renamed from: o */
        public static boolean m54922o(byte b14) {
            return b14 < -16;
        }

        /* renamed from: p */
        public static boolean m54923p(byte b14) {
            return b14 < -32;
        }

        /* renamed from: q */
        public static char m54924q(int i14) {
            return (char) ((i14 & 1023) + Utf8.LOG_SURROGATE_HEADER);
        }

        /* renamed from: r */
        public static int m54925r(byte b14) {
            return b14 & Utf8.REPLACEMENT_BYTE;
        }
    }

    /* compiled from: Utf8.java */
    /* renamed from: com.google.protobuf.u1$b */
    public static abstract class b {
        /* renamed from: j */
        public static int m54926j(ByteBuffer byteBuffer, int i14, int i15) {
            int iM54897l = i14 + C19520u1.m54897l(byteBuffer, i14, i15);
            while (iM54897l < i15) {
                int i16 = iM54897l + 1;
                byte b14 = byteBuffer.get(iM54897l);
                if (b14 >= 0) {
                    iM54897l = i16;
                } else if (b14 < -32) {
                    if (i16 >= i15) {
                        return b14;
                    }
                    if (b14 < -62 || byteBuffer.get(i16) > -65) {
                        return -1;
                    }
                    iM54897l += 2;
                } else {
                    if (b14 >= -16) {
                        if (i16 >= i15 - 2) {
                            return C19520u1.m54901p(byteBuffer, b14, i16, i15 - i16);
                        }
                        int i17 = iM54897l + 2;
                        byte b15 = byteBuffer.get(i16);
                        if (b15 <= -65 && (((b14 << 28) + (b15 + 112)) >> 30) == 0) {
                            int i18 = iM54897l + 3;
                            if (byteBuffer.get(i17) <= -65) {
                                iM54897l += 4;
                                if (byteBuffer.get(i18) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i16 >= i15 - 1) {
                        return C19520u1.m54901p(byteBuffer, b14, i16, i15 - i16);
                    }
                    int i19 = iM54897l + 2;
                    byte b16 = byteBuffer.get(i16);
                    if (b16 > -65 || ((b14 == -32 && b16 < -96) || ((b14 == -19 && b16 >= -96) || byteBuffer.get(i19) > -65))) {
                        return -1;
                    }
                    iM54897l += 3;
                }
            }
            return 0;
        }

        /* renamed from: a */
        public final String m54927a(ByteBuffer byteBuffer, int i14, int i15) throws InvalidProtocolBufferException {
            if (byteBuffer.hasArray()) {
                return mo54928b(byteBuffer.array(), byteBuffer.arrayOffset() + i14, i15);
            }
            return byteBuffer.isDirect() ? mo54930d(byteBuffer, i14, i15) : m54929c(byteBuffer, i14, i15);
        }

        /* renamed from: b */
        public abstract String mo54928b(byte[] bArr, int i14, int i15) throws InvalidProtocolBufferException;

        /* renamed from: c */
        public final String m54929c(ByteBuffer byteBuffer, int i14, int i15) throws InvalidProtocolBufferException {
            if ((i14 | i15 | ((byteBuffer.limit() - i14) - i15)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i14), Integer.valueOf(i15)));
            }
            int i16 = i14 + i15;
            char[] cArr = new char[i15];
            int i17 = 0;
            while (i14 < i16) {
                byte b14 = byteBuffer.get(i14);
                if (!a.m54921n(b14)) {
                    break;
                }
                i14++;
                a.m54916i(b14, cArr, i17);
                i17++;
            }
            int i18 = i17;
            while (i14 < i16) {
                int i19 = i14 + 1;
                byte b15 = byteBuffer.get(i14);
                if (a.m54921n(b15)) {
                    int i24 = i18 + 1;
                    a.m54916i(b15, cArr, i18);
                    int i25 = i19;
                    while (i25 < i16) {
                        byte b16 = byteBuffer.get(i25);
                        if (!a.m54921n(b16)) {
                            break;
                        }
                        i25++;
                        a.m54916i(b16, cArr, i24);
                        i24++;
                    }
                    i18 = i24;
                    i14 = i25;
                } else if (a.m54923p(b15)) {
                    if (i19 >= i16) {
                        throw InvalidProtocolBufferException.m54136d();
                    }
                    i14 += 2;
                    a.m54918k(b15, byteBuffer.get(i19), cArr, i18);
                    i18++;
                } else if (a.m54922o(b15)) {
                    if (i19 >= i16 - 1) {
                        throw InvalidProtocolBufferException.m54136d();
                    }
                    int i26 = i14 + 2;
                    i14 += 3;
                    a.m54917j(b15, byteBuffer.get(i19), byteBuffer.get(i26), cArr, i18);
                    i18++;
                } else {
                    if (i19 >= i16 - 2) {
                        throw InvalidProtocolBufferException.m54136d();
                    }
                    byte b17 = byteBuffer.get(i19);
                    int i27 = i14 + 3;
                    byte b18 = byteBuffer.get(i14 + 2);
                    i14 += 4;
                    a.m54915h(b15, b17, b18, byteBuffer.get(i27), cArr, i18);
                    i18 += 2;
                }
            }
            return new String(cArr, 0, i18);
        }

        /* renamed from: d */
        public abstract String mo54930d(ByteBuffer byteBuffer, int i14, int i15) throws InvalidProtocolBufferException;

        /* renamed from: e */
        public abstract int mo54931e(CharSequence charSequence, byte[] bArr, int i14, int i15);

        /* renamed from: f */
        public final boolean m54932f(ByteBuffer byteBuffer, int i14, int i15) {
            return m54934h(0, byteBuffer, i14, i15) == 0;
        }

        /* renamed from: g */
        public final boolean m54933g(byte[] bArr, int i14, int i15) {
            return mo54935i(0, bArr, i14, i15) == 0;
        }

        /* renamed from: h */
        public final int m54934h(int i14, ByteBuffer byteBuffer, int i15, int i16) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? mo54937l(i14, byteBuffer, i15, i16) : m54936k(i14, byteBuffer, i15, i16);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return mo54935i(i14, byteBuffer.array(), i15 + iArrayOffset, iArrayOffset + i16);
        }

        /* renamed from: i */
        public abstract int mo54935i(int i14, byte[] bArr, int i15, int i16);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r7.get(r8) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r7.get(r8) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r7.get(r6) > (-65)) goto L53;
         */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int m54936k(int r6, java.nio.ByteBuffer r7, int r8, int r9) {
            /*
                r5 = this;
                if (r6 == 0) goto L92
                if (r8 < r9) goto L5
                return r6
            L5:
                byte r5 = (byte) r6
                r0 = -32
                r1 = -1
                r2 = -65
                if (r5 >= r0) goto L1e
                r6 = -62
                if (r5 < r6) goto L1d
                int r5 = r8 + 1
                byte r6 = r7.get(r8)
                if (r6 <= r2) goto L1a
                goto L1d
            L1a:
                r8 = r5
                goto L92
            L1d:
                return r1
            L1e:
                r3 = -16
                if (r5 >= r3) goto L4f
                int r6 = r6 >> 8
                int r6 = ~r6
                byte r6 = (byte) r6
                if (r6 != 0) goto L38
                int r6 = r8 + 1
                byte r8 = r7.get(r8)
                if (r6 < r9) goto L35
                int r5 = com.google.protobuf.C19520u1.m54886a(r5, r8)
                return r5
            L35:
                r4 = r8
                r8 = r6
                r6 = r4
            L38:
                if (r6 > r2) goto L4e
                r3 = -96
                if (r5 != r0) goto L40
                if (r6 < r3) goto L4e
            L40:
                r0 = -19
                if (r5 != r0) goto L46
                if (r6 >= r3) goto L4e
            L46:
                int r5 = r8 + 1
                byte r6 = r7.get(r8)
                if (r6 <= r2) goto L1a
            L4e:
                return r1
            L4f:
                int r0 = r6 >> 8
                int r0 = ~r0
                byte r0 = (byte) r0
                if (r0 != 0) goto L64
                int r6 = r8 + 1
                byte r0 = r7.get(r8)
                if (r6 < r9) goto L62
                int r5 = com.google.protobuf.C19520u1.m54886a(r5, r0)
                return r5
            L62:
                r8 = 0
                goto L6a
            L64:
                int r6 = r6 >> 16
                byte r6 = (byte) r6
                r4 = r8
                r8 = r6
                r6 = r4
            L6a:
                if (r8 != 0) goto L7c
                int r8 = r6 + 1
                byte r6 = r7.get(r6)
                if (r8 < r9) goto L79
                int r5 = com.google.protobuf.C19520u1.m54887b(r5, r0, r6)
                return r5
            L79:
                r4 = r8
                r8 = r6
                r6 = r4
            L7c:
                if (r0 > r2) goto L91
                int r5 = r5 << 28
                int r0 = r0 + 112
                int r5 = r5 + r0
                int r5 = r5 >> 30
                if (r5 != 0) goto L91
                if (r8 > r2) goto L91
                int r8 = r6 + 1
                byte r5 = r7.get(r6)
                if (r5 <= r2) goto L92
            L91:
                return r1
            L92:
                int r5 = m54926j(r7, r8, r9)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19520u1.b.m54936k(int, java.nio.ByteBuffer, int, int):int");
        }

        /* renamed from: l */
        public abstract int mo54937l(int i14, ByteBuffer byteBuffer, int i15, int i16);
    }

    /* compiled from: Utf8.java */
    /* renamed from: com.google.protobuf.u1$c */
    public static final class c extends b {
        /* renamed from: m */
        public static int m54938m(byte[] bArr, int i14, int i15) {
            while (i14 < i15 && bArr[i14] >= 0) {
                i14++;
            }
            if (i14 >= i15) {
                return 0;
            }
            return m54939n(bArr, i14, i15);
        }

        /* renamed from: n */
        public static int m54939n(byte[] bArr, int i14, int i15) {
            while (i14 < i15) {
                int i16 = i14 + 1;
                byte b14 = bArr[i14];
                if (b14 < 0) {
                    if (b14 < -32) {
                        if (i16 >= i15) {
                            return b14;
                        }
                        if (b14 >= -62) {
                            i14 += 2;
                            if (bArr[i16] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b14 >= -16) {
                        if (i16 >= i15 - 2) {
                            return C19520u1.m54902q(bArr, i16, i15);
                        }
                        int i17 = i14 + 2;
                        byte b15 = bArr[i16];
                        if (b15 <= -65 && (((b14 << 28) + (b15 + 112)) >> 30) == 0) {
                            int i18 = i14 + 3;
                            if (bArr[i17] <= -65) {
                                i14 += 4;
                                if (bArr[i18] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i16 >= i15 - 1) {
                        return C19520u1.m54902q(bArr, i16, i15);
                    }
                    int i19 = i14 + 2;
                    byte b16 = bArr[i16];
                    if (b16 <= -65 && ((b14 != -32 || b16 >= -96) && (b14 != -19 || b16 < -96))) {
                        i14 += 3;
                        if (bArr[i19] > -65) {
                        }
                    }
                    return -1;
                }
                i14 = i16;
            }
            return 0;
        }

        @Override // com.google.protobuf.C19520u1.b
        /* renamed from: b */
        public String mo54928b(byte[] bArr, int i14, int i15) throws InvalidProtocolBufferException {
            if ((i14 | i15 | ((bArr.length - i14) - i15)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i14), Integer.valueOf(i15)));
            }
            int i16 = i14 + i15;
            char[] cArr = new char[i15];
            int i17 = 0;
            while (i14 < i16) {
                byte b14 = bArr[i14];
                if (!a.m54921n(b14)) {
                    break;
                }
                i14++;
                a.m54916i(b14, cArr, i17);
                i17++;
            }
            int i18 = i17;
            while (i14 < i16) {
                int i19 = i14 + 1;
                byte b15 = bArr[i14];
                if (a.m54921n(b15)) {
                    int i24 = i18 + 1;
                    a.m54916i(b15, cArr, i18);
                    int i25 = i19;
                    while (i25 < i16) {
                        byte b16 = bArr[i25];
                        if (!a.m54921n(b16)) {
                            break;
                        }
                        i25++;
                        a.m54916i(b16, cArr, i24);
                        i24++;
                    }
                    i18 = i24;
                    i14 = i25;
                } else if (a.m54923p(b15)) {
                    if (i19 >= i16) {
                        throw InvalidProtocolBufferException.m54136d();
                    }
                    i14 += 2;
                    a.m54918k(b15, bArr[i19], cArr, i18);
                    i18++;
                } else if (a.m54922o(b15)) {
                    if (i19 >= i16 - 1) {
                        throw InvalidProtocolBufferException.m54136d();
                    }
                    int i26 = i14 + 2;
                    i14 += 3;
                    a.m54917j(b15, bArr[i19], bArr[i26], cArr, i18);
                    i18++;
                } else {
                    if (i19 >= i16 - 2) {
                        throw InvalidProtocolBufferException.m54136d();
                    }
                    byte b17 = bArr[i19];
                    int i27 = i14 + 3;
                    byte b18 = bArr[i14 + 2];
                    i14 += 4;
                    a.m54915h(b15, b17, b18, bArr[i27], cArr, i18);
                    i18 += 2;
                }
            }
            return new String(cArr, 0, i18);
        }

        @Override // com.google.protobuf.C19520u1.b
        /* renamed from: d */
        public String mo54930d(ByteBuffer byteBuffer, int i14, int i15) throws InvalidProtocolBufferException {
            return m54929c(byteBuffer, i14, i15);
        }

        @Override // com.google.protobuf.C19520u1.b
        /* renamed from: e */
        public int mo54931e(CharSequence charSequence, byte[] bArr, int i14, int i15) {
            int i16;
            int i17;
            char cCharAt;
            int length = charSequence.length();
            int i18 = i15 + i14;
            int i19 = 0;
            while (i19 < length && (i17 = i19 + i14) < i18 && (cCharAt = charSequence.charAt(i19)) < 128) {
                bArr[i17] = (byte) cCharAt;
                i19++;
            }
            if (i19 == length) {
                return i14 + length;
            }
            int i24 = i14 + i19;
            while (i19 < length) {
                char cCharAt2 = charSequence.charAt(i19);
                if (cCharAt2 < 128 && i24 < i18) {
                    bArr[i24] = (byte) cCharAt2;
                    i24++;
                } else if (cCharAt2 < 2048 && i24 <= i18 - 2) {
                    int i25 = i24 + 1;
                    bArr[i24] = (byte) ((cCharAt2 >>> 6) | 960);
                    i24 += 2;
                    bArr[i25] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i24 > i18 - 3) {
                        if (i24 > i18 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i16 = i19 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i16)))) {
                                throw new d(i19, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i24);
                        }
                        int i26 = i19 + 1;
                        if (i26 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i26);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i24] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i24 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i27 = i24 + 3;
                                bArr[i24 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i24 += 4;
                                bArr[i27] = (byte) ((codePoint & 63) | 128);
                                i19 = i26;
                            } else {
                                i19 = i26;
                            }
                        }
                        throw new d(i19 - 1, length);
                    }
                    bArr[i24] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i28 = i24 + 2;
                    bArr[i24 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i24 += 3;
                    bArr[i28] = (byte) ((cCharAt2 & '?') | 128);
                }
                i19++;
            }
            return i24;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r7[r8] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r7[r8] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r7[r6] > (-65)) goto L53;
         */
        @Override // com.google.protobuf.C19520u1.b
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int mo54935i(int r6, byte[] r7, int r8, int r9) {
            /*
                r5 = this;
                if (r6 == 0) goto L86
                if (r8 < r9) goto L5
                return r6
            L5:
                byte r5 = (byte) r6
                r0 = -32
                r1 = -1
                r2 = -65
                if (r5 >= r0) goto L1c
                r6 = -62
                if (r5 < r6) goto L1b
                int r5 = r8 + 1
                r6 = r7[r8]
                if (r6 <= r2) goto L18
                goto L1b
            L18:
                r8 = r5
                goto L86
            L1b:
                return r1
            L1c:
                r3 = -16
                if (r5 >= r3) goto L49
                int r6 = r6 >> 8
                int r6 = ~r6
                byte r6 = (byte) r6
                if (r6 != 0) goto L34
                int r6 = r8 + 1
                r8 = r7[r8]
                if (r6 < r9) goto L31
                int r5 = com.google.protobuf.C19520u1.m54886a(r5, r8)
                return r5
            L31:
                r4 = r8
                r8 = r6
                r6 = r4
            L34:
                if (r6 > r2) goto L48
                r3 = -96
                if (r5 != r0) goto L3c
                if (r6 < r3) goto L48
            L3c:
                r0 = -19
                if (r5 != r0) goto L42
                if (r6 >= r3) goto L48
            L42:
                int r5 = r8 + 1
                r6 = r7[r8]
                if (r6 <= r2) goto L18
            L48:
                return r1
            L49:
                int r0 = r6 >> 8
                int r0 = ~r0
                byte r0 = (byte) r0
                if (r0 != 0) goto L5c
                int r6 = r8 + 1
                r0 = r7[r8]
                if (r6 < r9) goto L5a
                int r5 = com.google.protobuf.C19520u1.m54886a(r5, r0)
                return r5
            L5a:
                r8 = 0
                goto L62
            L5c:
                int r6 = r6 >> 16
                byte r6 = (byte) r6
                r4 = r8
                r8 = r6
                r6 = r4
            L62:
                if (r8 != 0) goto L72
                int r8 = r6 + 1
                r6 = r7[r6]
                if (r8 < r9) goto L6f
                int r5 = com.google.protobuf.C19520u1.m54887b(r5, r0, r6)
                return r5
            L6f:
                r4 = r8
                r8 = r6
                r6 = r4
            L72:
                if (r0 > r2) goto L85
                int r5 = r5 << 28
                int r0 = r0 + 112
                int r5 = r5 + r0
                int r5 = r5 >> 30
                if (r5 != 0) goto L85
                if (r8 > r2) goto L85
                int r8 = r6 + 1
                r5 = r7[r6]
                if (r5 <= r2) goto L86
            L85:
                return r1
            L86:
                int r5 = m54938m(r7, r8, r9)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19520u1.c.mo54935i(int, byte[], int, int):int");
        }

        @Override // com.google.protobuf.C19520u1.b
        /* renamed from: l */
        public int mo54937l(int i14, ByteBuffer byteBuffer, int i15, int i16) {
            return m54936k(i14, byteBuffer, i15, i16);
        }
    }

    /* compiled from: Utf8.java */
    /* renamed from: com.google.protobuf.u1$d */
    public static class d extends IllegalArgumentException {
        public d(int i14, int i15) {
            super("Unpaired surrogate at index " + i14 + " of " + i15);
        }
    }

    /* compiled from: Utf8.java */
    /* renamed from: com.google.protobuf.u1$e */
    public static final class e extends b {
        /* renamed from: m */
        public static boolean m54940m() {
            return C19517t1.m54814I() && C19517t1.m54815J();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /* renamed from: n */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int m54941n(long r10, int r12) {
            /*
                int r0 = m54943p(r10, r12)
                long r1 = (long) r0
                long r10 = r10 + r1
                int r12 = r12 - r0
            L7:
                r0 = 0
                r1 = r0
            L9:
                r2 = 1
                if (r12 <= 0) goto L1a
                long r4 = r10 + r2
                byte r1 = com.google.protobuf.C19517t1.m54852w(r10)
                if (r1 < 0) goto L19
                int r12 = r12 + (-1)
                r10 = r4
                goto L9
            L19:
                r10 = r4
            L1a:
                if (r12 != 0) goto L1d
                return r0
            L1d:
                int r0 = r12 + (-1)
                r4 = -32
                r5 = -1
                r6 = -65
                if (r1 >= r4) goto L3a
                if (r0 != 0) goto L29
                return r1
            L29:
                int r12 = r12 + (-2)
                r0 = -62
                if (r1 < r0) goto L39
                long r2 = r2 + r10
                byte r10 = com.google.protobuf.C19517t1.m54852w(r10)
                if (r10 <= r6) goto L37
                goto L39
            L37:
                r10 = r2
                goto L7
            L39:
                return r5
            L3a:
                r7 = -16
                r8 = 2
                if (r1 >= r7) goto L65
                r7 = 2
                if (r0 >= r7) goto L48
                int r10 = m54945r(r10, r1, r0)
                return r10
            L48:
                int r12 = r12 + (-3)
                long r2 = r2 + r10
                byte r0 = com.google.protobuf.C19517t1.m54852w(r10)
                if (r0 > r6) goto L64
                r7 = -96
                if (r1 != r4) goto L57
                if (r0 < r7) goto L64
            L57:
                r4 = -19
                if (r1 != r4) goto L5d
                if (r0 >= r7) goto L64
            L5d:
                long r10 = r10 + r8
                byte r0 = com.google.protobuf.C19517t1.m54852w(r2)
                if (r0 <= r6) goto L7
            L64:
                return r5
            L65:
                r4 = 3
                if (r0 >= r4) goto L6d
                int r10 = m54945r(r10, r1, r0)
                return r10
            L6d:
                int r12 = r12 + (-4)
                long r2 = r2 + r10
                byte r0 = com.google.protobuf.C19517t1.m54852w(r10)
                if (r0 > r6) goto L8f
                int r1 = r1 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8f
                long r8 = r8 + r10
                byte r0 = com.google.protobuf.C19517t1.m54852w(r2)
                if (r0 > r6) goto L8f
                r0 = 3
                long r10 = r10 + r0
                byte r0 = com.google.protobuf.C19517t1.m54852w(r8)
                if (r0 <= r6) goto L7
            L8f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19520u1.e.m54941n(long, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /* renamed from: o */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int m54942o(byte[] r10, long r11, int r13) {
            /*
                int r0 = m54944q(r10, r11, r13)
                int r13 = r13 - r0
                long r0 = (long) r0
                long r11 = r11 + r0
            L7:
                r0 = 0
                r1 = r0
            L9:
                r2 = 1
                if (r13 <= 0) goto L1a
                long r4 = r11 + r2
                byte r1 = com.google.protobuf.C19517t1.m54853x(r10, r11)
                if (r1 < 0) goto L19
                int r13 = r13 + (-1)
                r11 = r4
                goto L9
            L19:
                r11 = r4
            L1a:
                if (r13 != 0) goto L1d
                return r0
            L1d:
                int r0 = r13 + (-1)
                r4 = -32
                r5 = -1
                r6 = -65
                if (r1 >= r4) goto L3a
                if (r0 != 0) goto L29
                return r1
            L29:
                int r13 = r13 + (-2)
                r0 = -62
                if (r1 < r0) goto L39
                long r2 = r2 + r11
                byte r11 = com.google.protobuf.C19517t1.m54853x(r10, r11)
                if (r11 <= r6) goto L37
                goto L39
            L37:
                r11 = r2
                goto L7
            L39:
                return r5
            L3a:
                r7 = -16
                r8 = 2
                if (r1 >= r7) goto L65
                r7 = 2
                if (r0 >= r7) goto L48
                int r10 = m54946s(r10, r1, r11, r0)
                return r10
            L48:
                int r13 = r13 + (-3)
                long r2 = r2 + r11
                byte r0 = com.google.protobuf.C19517t1.m54853x(r10, r11)
                if (r0 > r6) goto L64
                r7 = -96
                if (r1 != r4) goto L57
                if (r0 < r7) goto L64
            L57:
                r4 = -19
                if (r1 != r4) goto L5d
                if (r0 >= r7) goto L64
            L5d:
                long r11 = r11 + r8
                byte r0 = com.google.protobuf.C19517t1.m54853x(r10, r2)
                if (r0 <= r6) goto L7
            L64:
                return r5
            L65:
                r4 = 3
                if (r0 >= r4) goto L6d
                int r10 = m54946s(r10, r1, r11, r0)
                return r10
            L6d:
                int r13 = r13 + (-4)
                long r2 = r2 + r11
                byte r0 = com.google.protobuf.C19517t1.m54853x(r10, r11)
                if (r0 > r6) goto L8f
                int r1 = r1 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8f
                long r8 = r8 + r11
                byte r0 = com.google.protobuf.C19517t1.m54853x(r10, r2)
                if (r0 > r6) goto L8f
                r0 = 3
                long r11 = r11 + r0
                byte r0 = com.google.protobuf.C19517t1.m54853x(r10, r8)
                if (r0 <= r6) goto L7
            L8f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19520u1.e.m54942o(byte[], long, int):int");
        }

        /* renamed from: p */
        public static int m54943p(long j14, int i14) {
            if (i14 < 16) {
                return 0;
            }
            int i15 = (int) ((-j14) & 7);
            int i16 = i15;
            while (i16 > 0) {
                long j15 = 1 + j14;
                if (C19517t1.m54852w(j14) < 0) {
                    return i15 - i16;
                }
                i16--;
                j14 = j15;
            }
            int i17 = i14 - i15;
            while (i17 >= 8 && (C19517t1.m54809D(j14) & (-9187201950435737472L)) == 0) {
                j14 += 8;
                i17 -= 8;
            }
            return i14 - i17;
        }

        /* renamed from: q */
        public static int m54944q(byte[] bArr, long j14, int i14) {
            int i15 = 0;
            if (i14 < 16) {
                return 0;
            }
            int i16 = 8 - (((int) j14) & 7);
            while (i15 < i16) {
                long j15 = 1 + j14;
                if (C19517t1.m54853x(bArr, j14) < 0) {
                    return i15;
                }
                i15++;
                j14 = j15;
            }
            while (true) {
                int i17 = i15 + 8;
                if (i17 > i14 || (C19517t1.m54810E(bArr, C19517t1.f64579h + j14) & (-9187201950435737472L)) != 0) {
                    break;
                }
                j14 += 8;
                i15 = i17;
            }
            while (i15 < i14) {
                long j16 = j14 + 1;
                if (C19517t1.m54853x(bArr, j14) < 0) {
                    return i15;
                }
                i15++;
                j14 = j16;
            }
            return i14;
        }

        /* renamed from: r */
        public static int m54945r(long j14, int i14, int i15) {
            if (i15 == 0) {
                return C19520u1.m54898m(i14);
            }
            if (i15 == 1) {
                return C19520u1.m54899n(i14, C19517t1.m54852w(j14));
            }
            if (i15 == 2) {
                return C19520u1.m54900o(i14, C19517t1.m54852w(j14), C19517t1.m54852w(j14 + 1));
            }
            throw new AssertionError();
        }

        /* renamed from: s */
        public static int m54946s(byte[] bArr, int i14, long j14, int i15) {
            if (i15 == 0) {
                return C19520u1.m54898m(i14);
            }
            if (i15 == 1) {
                return C19520u1.m54899n(i14, C19517t1.m54853x(bArr, j14));
            }
            if (i15 == 2) {
                return C19520u1.m54900o(i14, C19517t1.m54853x(bArr, j14), C19517t1.m54853x(bArr, j14 + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.protobuf.C19520u1.b
        /* renamed from: b */
        public String mo54928b(byte[] bArr, int i14, int i15) throws InvalidProtocolBufferException {
            Charset charset = C19531z.f64754b;
            String str = new String(bArr, i14, i15, charset);
            if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i14, i15 + i14))) {
                throw InvalidProtocolBufferException.m54136d();
            }
            return str;
        }

        @Override // com.google.protobuf.C19520u1.b
        /* renamed from: d */
        public String mo54930d(ByteBuffer byteBuffer, int i14, int i15) throws InvalidProtocolBufferException {
            if ((i14 | i15 | ((byteBuffer.limit() - i14) - i15)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i14), Integer.valueOf(i15)));
            }
            long jM54840k = C19517t1.m54840k(byteBuffer) + i14;
            long j14 = i15 + jM54840k;
            char[] cArr = new char[i15];
            int i16 = 0;
            while (jM54840k < j14) {
                byte bM54852w = C19517t1.m54852w(jM54840k);
                if (!a.m54921n(bM54852w)) {
                    break;
                }
                jM54840k++;
                a.m54916i(bM54852w, cArr, i16);
                i16++;
            }
            int i17 = i16;
            while (jM54840k < j14) {
                long j15 = jM54840k + 1;
                byte bM54852w2 = C19517t1.m54852w(jM54840k);
                if (a.m54921n(bM54852w2)) {
                    int i18 = i17 + 1;
                    a.m54916i(bM54852w2, cArr, i17);
                    long j16 = j15;
                    while (j16 < j14) {
                        byte bM54852w3 = C19517t1.m54852w(j16);
                        if (!a.m54921n(bM54852w3)) {
                            break;
                        }
                        j16++;
                        a.m54916i(bM54852w3, cArr, i18);
                        i18++;
                    }
                    i17 = i18;
                    jM54840k = j16;
                } else if (a.m54923p(bM54852w2)) {
                    if (j15 >= j14) {
                        throw InvalidProtocolBufferException.m54136d();
                    }
                    jM54840k += 2;
                    a.m54918k(bM54852w2, C19517t1.m54852w(j15), cArr, i17);
                    i17++;
                } else if (a.m54922o(bM54852w2)) {
                    if (j15 >= j14 - 1) {
                        throw InvalidProtocolBufferException.m54136d();
                    }
                    long j17 = 2 + jM54840k;
                    jM54840k += 3;
                    a.m54917j(bM54852w2, C19517t1.m54852w(j15), C19517t1.m54852w(j17), cArr, i17);
                    i17++;
                } else {
                    if (j15 >= j14 - 2) {
                        throw InvalidProtocolBufferException.m54136d();
                    }
                    byte bM54852w4 = C19517t1.m54852w(j15);
                    long j18 = jM54840k + 3;
                    byte bM54852w5 = C19517t1.m54852w(2 + jM54840k);
                    jM54840k += 4;
                    a.m54915h(bM54852w2, bM54852w4, bM54852w5, C19517t1.m54852w(j18), cArr, i17);
                    i17 += 2;
                }
            }
            return new String(cArr, 0, i17);
        }

        @Override // com.google.protobuf.C19520u1.b
        /* renamed from: e */
        public int mo54931e(CharSequence charSequence, byte[] bArr, int i14, int i15) {
            long j14;
            long j15;
            long j16;
            int i16;
            char cCharAt;
            long j17 = i14;
            long j18 = i15 + j17;
            int length = charSequence.length();
            if (length > i15 || bArr.length - i15 < i14) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i14 + i15));
            }
            int i17 = 0;
            while (true) {
                j14 = 1;
                if (i17 >= length || (cCharAt = charSequence.charAt(i17)) >= 128) {
                    break;
                }
                C19517t1.m54820O(bArr, j17, (byte) cCharAt);
                i17++;
                j17 = 1 + j17;
            }
            if (i17 == length) {
                return (int) j17;
            }
            while (i17 < length) {
                char cCharAt2 = charSequence.charAt(i17);
                if (cCharAt2 < 128 && j17 < j18) {
                    C19517t1.m54820O(bArr, j17, (byte) cCharAt2);
                    j16 = j18;
                    j15 = j14;
                    j17 += j14;
                } else if (cCharAt2 >= 2048 || j17 > j18 - 2) {
                    j15 = j14;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j17 > j18 - 3) {
                        j16 = j18;
                        if (j17 > j16 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i16 = i17 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i16)))) {
                                throw new d(i17, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j17);
                        }
                        int i18 = i17 + 1;
                        if (i18 != length) {
                            char cCharAt3 = charSequence.charAt(i18);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                C19517t1.m54820O(bArr, j17, (byte) ((codePoint >>> 18) | 240));
                                C19517t1.m54820O(bArr, j17 + j15, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j19 = j17 + 3;
                                C19517t1.m54820O(bArr, j17 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j17 += 4;
                                C19517t1.m54820O(bArr, j19, (byte) ((codePoint & 63) | 128));
                                i17 = i18;
                            } else {
                                i17 = i18;
                            }
                        }
                        throw new d(i17 - 1, length);
                    }
                    C19517t1.m54820O(bArr, j17, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j24 = j17 + 2;
                    j16 = j18;
                    C19517t1.m54820O(bArr, j17 + j15, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j17 += 3;
                    C19517t1.m54820O(bArr, j24, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j15 = j14;
                    long j25 = j17 + j15;
                    C19517t1.m54820O(bArr, j17, (byte) ((cCharAt2 >>> 6) | 960));
                    j17 += 2;
                    C19517t1.m54820O(bArr, j25, (byte) ((cCharAt2 & '?') | 128));
                    j16 = j18;
                }
                i17++;
                j14 = j15;
                j18 = j16;
            }
            return (int) j17;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (com.google.protobuf.C19517t1.m54853x(r11, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.protobuf.C19517t1.m54853x(r11, r0) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.C19520u1.b
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int mo54935i(int r10, byte[] r11, int r12, int r13) {
            /*
                Method dump skipped, instructions count: 197
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19520u1.e.mo54935i(int, byte[], int, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
        
            if (com.google.protobuf.C19517t1.m54852w(r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00a8, code lost:
        
            if (com.google.protobuf.C19517t1.m54852w(r0) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.C19520u1.b
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int mo54937l(int r9, java.nio.ByteBuffer r10, int r11, int r12) {
            /*
                Method dump skipped, instructions count: 210
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19520u1.e.mo54937l(int, java.nio.ByteBuffer, int, int):int");
        }
    }

    static {
        f64664a = (!e.m54940m() || C19467d.m54181c()) ? new c() : new e();
    }

    /* renamed from: g */
    public static String m54892g(ByteBuffer byteBuffer, int i14, int i15) throws InvalidProtocolBufferException {
        return f64664a.m54927a(byteBuffer, i14, i15);
    }

    /* renamed from: h */
    public static String m54893h(byte[] bArr, int i14, int i15) throws InvalidProtocolBufferException {
        return f64664a.mo54928b(bArr, i14, i15);
    }

    /* renamed from: i */
    public static int m54894i(CharSequence charSequence, byte[] bArr, int i14, int i15) {
        return f64664a.mo54931e(charSequence, bArr, i14, i15);
    }

    /* renamed from: j */
    public static int m54895j(CharSequence charSequence) {
        int length = charSequence.length();
        int i14 = 0;
        while (i14 < length && charSequence.charAt(i14) < 128) {
            i14++;
        }
        int iM54896k = length;
        while (true) {
            if (i14 < length) {
                char cCharAt = charSequence.charAt(i14);
                if (cCharAt >= 2048) {
                    iM54896k += m54896k(charSequence, i14);
                    break;
                }
                iM54896k += (127 - cCharAt) >>> 31;
                i14++;
            } else {
                break;
            }
        }
        if (iM54896k >= length) {
            return iM54896k;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (iM54896k + 4294967296L));
    }

    /* renamed from: k */
    public static int m54896k(CharSequence charSequence, int i14) {
        int length = charSequence.length();
        int i15 = 0;
        while (i14 < length) {
            char cCharAt = charSequence.charAt(i14);
            if (cCharAt < 2048) {
                i15 += (127 - cCharAt) >>> 31;
            } else {
                i15 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i14) < 65536) {
                        throw new d(i14, length);
                    }
                    i14++;
                }
            }
            i14++;
        }
        return i15;
    }

    /* renamed from: l */
    public static int m54897l(ByteBuffer byteBuffer, int i14, int i15) {
        int i16 = i15 - 7;
        int i17 = i14;
        while (i17 < i16 && (byteBuffer.getLong(i17) & (-9187201950435737472L)) == 0) {
            i17 += 8;
        }
        return i17 - i14;
    }

    /* renamed from: m */
    public static int m54898m(int i14) {
        if (i14 > -12) {
            return -1;
        }
        return i14;
    }

    /* renamed from: n */
    public static int m54899n(int i14, int i15) {
        if (i14 > -12 || i15 > -65) {
            return -1;
        }
        return i14 ^ (i15 << 8);
    }

    /* renamed from: o */
    public static int m54900o(int i14, int i15, int i16) {
        if (i14 > -12 || i15 > -65 || i16 > -65) {
            return -1;
        }
        return (i14 ^ (i15 << 8)) ^ (i16 << 16);
    }

    /* renamed from: p */
    public static int m54901p(ByteBuffer byteBuffer, int i14, int i15, int i16) {
        if (i16 == 0) {
            return m54898m(i14);
        }
        if (i16 == 1) {
            return m54899n(i14, byteBuffer.get(i15));
        }
        if (i16 == 2) {
            return m54900o(i14, byteBuffer.get(i15), byteBuffer.get(i15 + 1));
        }
        throw new AssertionError();
    }

    /* renamed from: q */
    public static int m54902q(byte[] bArr, int i14, int i15) {
        byte b14 = bArr[i14 - 1];
        int i16 = i15 - i14;
        if (i16 == 0) {
            return m54898m(b14);
        }
        if (i16 == 1) {
            return m54899n(b14, bArr[i14]);
        }
        if (i16 == 2) {
            return m54900o(b14, bArr[i14], bArr[i14 + 1]);
        }
        throw new AssertionError();
    }

    /* renamed from: r */
    public static boolean m54903r(ByteBuffer byteBuffer) {
        return f64664a.m54932f(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    /* renamed from: s */
    public static boolean m54904s(byte[] bArr) {
        return f64664a.m54933g(bArr, 0, bArr.length);
    }

    /* renamed from: t */
    public static boolean m54905t(byte[] bArr, int i14, int i15) {
        return f64664a.m54933g(bArr, i14, i15);
    }

    /* renamed from: u */
    public static int m54906u(int i14, ByteBuffer byteBuffer, int i15, int i16) {
        return f64664a.m54934h(i14, byteBuffer, i15, i16);
    }

    /* renamed from: v */
    public static int m54907v(int i14, byte[] bArr, int i15, int i16) {
        return f64664a.mo54935i(i14, bArr, i15, i16);
    }
}
