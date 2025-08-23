package com.google.crypto.tink.shaded.protobuf;

import okio.Utf8;

/* compiled from: Utf8.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.q1 */
/* loaded from: classes10.dex */
public final class C19267q1 {

    /* renamed from: a */
    public static final b f63620a;

    /* compiled from: Utf8.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.q1$a */
    public static class a {
        /* renamed from: h */
        public static void m53038h(byte b14, byte b15, byte b16, byte b17, char[] cArr, int i14) throws InvalidProtocolBufferException {
            if (m53043m(b15) || (((b14 << 28) + (b15 + 112)) >> 30) != 0 || m53043m(b16) || m53043m(b17)) {
                throw InvalidProtocolBufferException.m52394c();
            }
            int iM53048r = ((b14 & 7) << 18) | (m53048r(b15) << 12) | (m53048r(b16) << 6) | m53048r(b17);
            cArr[i14] = m53042l(iM53048r);
            cArr[i14 + 1] = m53047q(iM53048r);
        }

        /* renamed from: i */
        public static void m53039i(byte b14, char[] cArr, int i14) {
            cArr[i14] = (char) b14;
        }

        /* renamed from: j */
        public static void m53040j(byte b14, byte b15, byte b16, char[] cArr, int i14) throws InvalidProtocolBufferException {
            if (m53043m(b15) || ((b14 == -32 && b15 < -96) || ((b14 == -19 && b15 >= -96) || m53043m(b16)))) {
                throw InvalidProtocolBufferException.m52394c();
            }
            cArr[i14] = (char) (((b14 & 15) << 12) | (m53048r(b15) << 6) | m53048r(b16));
        }

        /* renamed from: k */
        public static void m53041k(byte b14, byte b15, char[] cArr, int i14) throws InvalidProtocolBufferException {
            if (b14 < -62 || m53043m(b15)) {
                throw InvalidProtocolBufferException.m52394c();
            }
            cArr[i14] = (char) (((b14 & 31) << 6) | m53048r(b15));
        }

        /* renamed from: l */
        public static char m53042l(int i14) {
            return (char) ((i14 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        }

        /* renamed from: m */
        public static boolean m53043m(byte b14) {
            return b14 > -65;
        }

        /* renamed from: n */
        public static boolean m53044n(byte b14) {
            return b14 >= 0;
        }

        /* renamed from: o */
        public static boolean m53045o(byte b14) {
            return b14 < -16;
        }

        /* renamed from: p */
        public static boolean m53046p(byte b14) {
            return b14 < -32;
        }

        /* renamed from: q */
        public static char m53047q(int i14) {
            return (char) ((i14 & 1023) + Utf8.LOG_SURROGATE_HEADER);
        }

        /* renamed from: r */
        public static int m53048r(byte b14) {
            return b14 & Utf8.REPLACEMENT_BYTE;
        }
    }

    /* compiled from: Utf8.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.q1$b */
    public static abstract class b {
        /* renamed from: a */
        public abstract String mo53049a(byte[] bArr, int i14, int i15) throws InvalidProtocolBufferException;

        /* renamed from: b */
        public abstract int mo53050b(CharSequence charSequence, byte[] bArr, int i14, int i15);

        /* renamed from: c */
        public final boolean m53051c(byte[] bArr, int i14, int i15) {
            return mo53052d(0, bArr, i14, i15) == 0;
        }

        /* renamed from: d */
        public abstract int mo53052d(int i14, byte[] bArr, int i15, int i16);
    }

    /* compiled from: Utf8.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.q1$c */
    public static final class c extends b {
        /* renamed from: e */
        public static int m53053e(byte[] bArr, int i14, int i15) {
            while (i14 < i15 && bArr[i14] >= 0) {
                i14++;
            }
            if (i14 >= i15) {
                return 0;
            }
            return m53054f(bArr, i14, i15);
        }

        /* renamed from: f */
        public static int m53054f(byte[] bArr, int i14, int i15) {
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
                            return C19267q1.m53028l(bArr, i16, i15);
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
                        return C19267q1.m53028l(bArr, i16, i15);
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

        @Override // com.google.crypto.tink.shaded.protobuf.C19267q1.b
        /* renamed from: a */
        public String mo53049a(byte[] bArr, int i14, int i15) throws InvalidProtocolBufferException {
            if ((i14 | i15 | ((bArr.length - i14) - i15)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i14), Integer.valueOf(i15)));
            }
            int i16 = i14 + i15;
            char[] cArr = new char[i15];
            int i17 = 0;
            while (i14 < i16) {
                byte b14 = bArr[i14];
                if (!a.m53044n(b14)) {
                    break;
                }
                i14++;
                a.m53039i(b14, cArr, i17);
                i17++;
            }
            int i18 = i17;
            while (i14 < i16) {
                int i19 = i14 + 1;
                byte b15 = bArr[i14];
                if (a.m53044n(b15)) {
                    int i24 = i18 + 1;
                    a.m53039i(b15, cArr, i18);
                    int i25 = i19;
                    while (i25 < i16) {
                        byte b16 = bArr[i25];
                        if (!a.m53044n(b16)) {
                            break;
                        }
                        i25++;
                        a.m53039i(b16, cArr, i24);
                        i24++;
                    }
                    i18 = i24;
                    i14 = i25;
                } else if (a.m53046p(b15)) {
                    if (i19 >= i16) {
                        throw InvalidProtocolBufferException.m52394c();
                    }
                    i14 += 2;
                    a.m53041k(b15, bArr[i19], cArr, i18);
                    i18++;
                } else if (a.m53045o(b15)) {
                    if (i19 >= i16 - 1) {
                        throw InvalidProtocolBufferException.m52394c();
                    }
                    int i26 = i14 + 2;
                    i14 += 3;
                    a.m53040j(b15, bArr[i19], bArr[i26], cArr, i18);
                    i18++;
                } else {
                    if (i19 >= i16 - 2) {
                        throw InvalidProtocolBufferException.m52394c();
                    }
                    byte b17 = bArr[i19];
                    int i27 = i14 + 3;
                    byte b18 = bArr[i14 + 2];
                    i14 += 4;
                    a.m53038h(b15, b17, b18, bArr[i27], cArr, i18);
                    i18 += 2;
                }
            }
            return new String(cArr, 0, i18);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19267q1.b
        /* renamed from: b */
        public int mo53050b(CharSequence charSequence, byte[] bArr, int i14, int i15) {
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
        @Override // com.google.crypto.tink.shaded.protobuf.C19267q1.b
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int mo53052d(int r6, byte[] r7, int r8, int r9) {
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
                int r5 = com.google.crypto.tink.shaded.protobuf.C19267q1.m53017a(r5, r8)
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
                int r5 = com.google.crypto.tink.shaded.protobuf.C19267q1.m53017a(r5, r0)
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
                int r5 = com.google.crypto.tink.shaded.protobuf.C19267q1.m53018b(r5, r0, r6)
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
                int r5 = m53053e(r7, r8, r9)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19267q1.c.mo53052d(int, byte[], int, int):int");
        }
    }

    /* compiled from: Utf8.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.q1$d */
    public static class d extends IllegalArgumentException {
        public d(int i14, int i15) {
            super("Unpaired surrogate at index " + i14 + " of " + i15);
        }
    }

    /* compiled from: Utf8.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.q1$e */
    public static final class e extends b {
        /* renamed from: e */
        public static boolean m53055e() {
            return C19264p1.m52947C() && C19264p1.m52948D();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /* renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int m53056f(byte[] r10, long r11, int r13) {
            /*
                int r0 = m53057g(r10, r11, r13)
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
                byte r1 = com.google.crypto.tink.shaded.protobuf.C19264p1.m52980s(r10, r11)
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
                byte r11 = com.google.crypto.tink.shaded.protobuf.C19264p1.m52980s(r10, r11)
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
                int r10 = m53058h(r10, r1, r11, r0)
                return r10
            L48:
                int r13 = r13 + (-3)
                long r2 = r2 + r11
                byte r0 = com.google.crypto.tink.shaded.protobuf.C19264p1.m52980s(r10, r11)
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
                byte r0 = com.google.crypto.tink.shaded.protobuf.C19264p1.m52980s(r10, r2)
                if (r0 <= r6) goto L7
            L64:
                return r5
            L65:
                r4 = 3
                if (r0 >= r4) goto L6d
                int r10 = m53058h(r10, r1, r11, r0)
                return r10
            L6d:
                int r13 = r13 + (-4)
                long r2 = r2 + r11
                byte r0 = com.google.crypto.tink.shaded.protobuf.C19264p1.m52980s(r10, r11)
                if (r0 > r6) goto L8f
                int r1 = r1 << 28
                int r0 = r0 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L8f
                long r8 = r8 + r11
                byte r0 = com.google.crypto.tink.shaded.protobuf.C19264p1.m52980s(r10, r2)
                if (r0 > r6) goto L8f
                r0 = 3
                long r11 = r11 + r0
                byte r0 = com.google.crypto.tink.shaded.protobuf.C19264p1.m52980s(r10, r8)
                if (r0 <= r6) goto L7
            L8f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19267q1.e.m53056f(byte[], long, int):int");
        }

        /* renamed from: g */
        public static int m53057g(byte[] bArr, long j14, int i14) {
            int i15 = 0;
            if (i14 < 16) {
                return 0;
            }
            while (i15 < i14) {
                long j15 = 1 + j14;
                if (C19264p1.m52980s(bArr, j14) < 0) {
                    return i15;
                }
                i15++;
                j14 = j15;
            }
            return i14;
        }

        /* renamed from: h */
        public static int m53058h(byte[] bArr, int i14, long j14, int i15) {
            if (i15 == 0) {
                return C19267q1.m53025i(i14);
            }
            if (i15 == 1) {
                return C19267q1.m53026j(i14, C19264p1.m52980s(bArr, j14));
            }
            if (i15 == 2) {
                return C19267q1.m53027k(i14, C19264p1.m52980s(bArr, j14), C19264p1.m52980s(bArr, j14 + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19267q1.b
        /* renamed from: a */
        public String mo53049a(byte[] bArr, int i14, int i15) throws InvalidProtocolBufferException {
            if ((i14 | i15 | ((bArr.length - i14) - i15)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i14), Integer.valueOf(i15)));
            }
            int i16 = i14 + i15;
            char[] cArr = new char[i15];
            int i17 = 0;
            while (i14 < i16) {
                byte bM52980s = C19264p1.m52980s(bArr, i14);
                if (!a.m53044n(bM52980s)) {
                    break;
                }
                i14++;
                a.m53039i(bM52980s, cArr, i17);
                i17++;
            }
            int i18 = i17;
            while (i14 < i16) {
                int i19 = i14 + 1;
                byte bM52980s2 = C19264p1.m52980s(bArr, i14);
                if (a.m53044n(bM52980s2)) {
                    int i24 = i18 + 1;
                    a.m53039i(bM52980s2, cArr, i18);
                    while (i19 < i16) {
                        byte bM52980s3 = C19264p1.m52980s(bArr, i19);
                        if (!a.m53044n(bM52980s3)) {
                            break;
                        }
                        i19++;
                        a.m53039i(bM52980s3, cArr, i24);
                        i24++;
                    }
                    i18 = i24;
                    i14 = i19;
                } else if (a.m53046p(bM52980s2)) {
                    if (i19 >= i16) {
                        throw InvalidProtocolBufferException.m52394c();
                    }
                    i14 += 2;
                    a.m53041k(bM52980s2, C19264p1.m52980s(bArr, i19), cArr, i18);
                    i18++;
                } else if (a.m53045o(bM52980s2)) {
                    if (i19 >= i16 - 1) {
                        throw InvalidProtocolBufferException.m52394c();
                    }
                    int i25 = i14 + 2;
                    i14 += 3;
                    a.m53040j(bM52980s2, C19264p1.m52980s(bArr, i19), C19264p1.m52980s(bArr, i25), cArr, i18);
                    i18++;
                } else {
                    if (i19 >= i16 - 2) {
                        throw InvalidProtocolBufferException.m52394c();
                    }
                    byte bM52980s4 = C19264p1.m52980s(bArr, i19);
                    int i26 = i14 + 3;
                    byte bM52980s5 = C19264p1.m52980s(bArr, i14 + 2);
                    i14 += 4;
                    a.m53038h(bM52980s2, bM52980s4, bM52980s5, C19264p1.m52980s(bArr, i26), cArr, i18);
                    i18 += 2;
                }
            }
            return new String(cArr, 0, i18);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19267q1.b
        /* renamed from: b */
        public int mo53050b(CharSequence charSequence, byte[] bArr, int i14, int i15) {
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
                C19264p1.m52952H(bArr, j17, (byte) cCharAt);
                i17++;
                j17 = 1 + j17;
            }
            if (i17 == length) {
                return (int) j17;
            }
            while (i17 < length) {
                char cCharAt2 = charSequence.charAt(i17);
                if (cCharAt2 < 128 && j17 < j18) {
                    C19264p1.m52952H(bArr, j17, (byte) cCharAt2);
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
                                C19264p1.m52952H(bArr, j17, (byte) ((codePoint >>> 18) | 240));
                                C19264p1.m52952H(bArr, j17 + j15, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j19 = j17 + 3;
                                C19264p1.m52952H(bArr, j17 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j17 += 4;
                                C19264p1.m52952H(bArr, j19, (byte) ((codePoint & 63) | 128));
                                i17 = i18;
                            } else {
                                i17 = i18;
                            }
                        }
                        throw new d(i17 - 1, length);
                    }
                    C19264p1.m52952H(bArr, j17, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j24 = j17 + 2;
                    j16 = j18;
                    C19264p1.m52952H(bArr, j17 + j15, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j17 += 3;
                    C19264p1.m52952H(bArr, j24, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j15 = j14;
                    long j25 = j17 + j15;
                    C19264p1.m52952H(bArr, j17, (byte) ((cCharAt2 >>> 6) | 960));
                    j17 += 2;
                    C19264p1.m52952H(bArr, j25, (byte) ((cCharAt2 & '?') | 128));
                    j16 = j18;
                }
                i17++;
                j14 = j15;
                j18 = j16;
            }
            return (int) j17;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.C19264p1.m52980s(r11, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.C19264p1.m52980s(r11, r0) > (-65)) goto L59;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.C19267q1.b
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int mo53052d(int r10, byte[] r11, int r12, int r13) {
            /*
                Method dump skipped, instructions count: 197
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19267q1.e.mo53052d(int, byte[], int, int):int");
        }
    }

    static {
        f63620a = (!e.m53055e() || C19226d.m52447c()) ? new c() : new e();
    }

    /* renamed from: e */
    public static String m53021e(byte[] bArr, int i14, int i15) throws InvalidProtocolBufferException {
        return f63620a.mo53049a(bArr, i14, i15);
    }

    /* renamed from: f */
    public static int m53022f(CharSequence charSequence, byte[] bArr, int i14, int i15) {
        return f63620a.mo53050b(charSequence, bArr, i14, i15);
    }

    /* renamed from: g */
    public static int m53023g(CharSequence charSequence) {
        int length = charSequence.length();
        int i14 = 0;
        while (i14 < length && charSequence.charAt(i14) < 128) {
            i14++;
        }
        int iM53024h = length;
        while (true) {
            if (i14 < length) {
                char cCharAt = charSequence.charAt(i14);
                if (cCharAt >= 2048) {
                    iM53024h += m53024h(charSequence, i14);
                    break;
                }
                iM53024h += (127 - cCharAt) >>> 31;
                i14++;
            } else {
                break;
            }
        }
        if (iM53024h >= length) {
            return iM53024h;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (iM53024h + 4294967296L));
    }

    /* renamed from: h */
    public static int m53024h(CharSequence charSequence, int i14) {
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

    /* renamed from: i */
    public static int m53025i(int i14) {
        if (i14 > -12) {
            return -1;
        }
        return i14;
    }

    /* renamed from: j */
    public static int m53026j(int i14, int i15) {
        if (i14 > -12 || i15 > -65) {
            return -1;
        }
        return i14 ^ (i15 << 8);
    }

    /* renamed from: k */
    public static int m53027k(int i14, int i15, int i16) {
        if (i14 > -12 || i15 > -65 || i16 > -65) {
            return -1;
        }
        return (i14 ^ (i15 << 8)) ^ (i16 << 16);
    }

    /* renamed from: l */
    public static int m53028l(byte[] bArr, int i14, int i15) {
        byte b14 = bArr[i14 - 1];
        int i16 = i15 - i14;
        if (i16 == 0) {
            return m53025i(b14);
        }
        if (i16 == 1) {
            return m53026j(b14, bArr[i14]);
        }
        if (i16 == 2) {
            return m53027k(b14, bArr[i14], bArr[i14 + 1]);
        }
        throw new AssertionError();
    }

    /* renamed from: m */
    public static boolean m53029m(byte[] bArr) {
        return f63620a.m53051c(bArr, 0, bArr.length);
    }

    /* renamed from: n */
    public static boolean m53030n(byte[] bArr, int i14, int i15) {
        return f63620a.m53051c(bArr, i14, i15);
    }
}
