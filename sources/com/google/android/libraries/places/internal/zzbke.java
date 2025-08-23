package com.google.android.libraries.places.internal;

import com.google.common.p155io.BaseEncoding;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbke {
    private static final Logger zza = Logger.getLogger(zzbke.class.getName());
    private static final byte[] zzb = "-bin".getBytes(StandardCharsets.US_ASCII);

    private zzbke() {
    }

    public static byte[][] zza(zzawq zzawqVar) {
        int length;
        int i14;
        byte[][] bArrZzc = zzavi.zzc(zzawqVar);
        int i15 = 0;
        int i16 = 0;
        while (true) {
            length = bArrZzc.length;
            if (i15 >= length) {
                break;
            }
            byte[] bArr = bArrZzc[i15];
            byte[] bArr2 = bArrZzc[i15 + 1];
            if (zzc(bArr, zzb)) {
                i14 = i16 + 2;
                bArrZzc[i16] = bArr;
                bArrZzc[i16 + 1] = zzavi.zzb.m52228f(bArr2).getBytes(StandardCharsets.US_ASCII);
            } else {
                for (byte b14 : bArr2) {
                    if (b14 < 32 || b14 > 126) {
                        String str = new String(bArr, StandardCharsets.US_ASCII);
                        Logger logger = zza;
                        Level level = Level.WARNING;
                        String string = Arrays.toString(bArr2);
                        StringBuilder sb4 = new StringBuilder(str.length() + 21 + String.valueOf(string).length() + 34);
                        sb4.append("Metadata key=");
                        sb4.append(str);
                        sb4.append(", value=");
                        sb4.append(string);
                        sb4.append(" contains invalid ASCII characters");
                        logger.logp(level, "io.grpc.internal.TransportFrameUtil", "toHttp2Headers", sb4.toString());
                        break;
                    }
                }
                i14 = i16 + 2;
                bArrZzc[i16] = bArr;
                bArrZzc[i16 + 1] = bArr2;
            }
            i16 = i14;
            i15 += 2;
        }
        return i16 == length ? bArrZzc : (byte[][]) Arrays.copyOfRange(bArrZzc, 0, i16);
    }

    public static byte[][] zzb(byte[][] bArr) {
        int i14 = 0;
        while (i14 < bArr.length) {
            byte[] bArr2 = bArr[i14];
            int i15 = i14 + 1;
            byte[] bArr3 = bArr[i15];
            if (zzc(bArr2, zzb)) {
                for (byte b14 : bArr3) {
                    if (b14 == 44) {
                        ArrayList arrayList = new ArrayList(bArr.length + 10);
                        for (int i16 = 0; i16 < i14; i16++) {
                            arrayList.add(bArr[i16]);
                        }
                        while (i14 < bArr.length) {
                            byte[] bArr4 = bArr[i14];
                            byte[] bArr5 = bArr[i14 + 1];
                            if (zzc(bArr4, zzb)) {
                                int i17 = 0;
                                int i18 = 0;
                                while (true) {
                                    int length = bArr5.length;
                                    if (i17 <= length) {
                                        if (i17 == length || bArr5[i17] == 44) {
                                            byte[] bArrM52225c = BaseEncoding.m52223b().m52225c(new String(bArr5, i18, i17 - i18, StandardCharsets.US_ASCII));
                                            arrayList.add(bArr4);
                                            arrayList.add(bArrM52225c);
                                            i18 = i17 + 1;
                                        }
                                        i17++;
                                    }
                                }
                            } else {
                                arrayList.add(bArr4);
                                arrayList.add(bArr5);
                            }
                            i14 += 2;
                        }
                        return (byte[][]) arrayList.toArray(new byte[0][]);
                    }
                }
                bArr[i15] = BaseEncoding.m52223b().m52225c(new String(bArr3, StandardCharsets.US_ASCII));
            }
            i14 += 2;
        }
        return bArr;
    }

    private static boolean zzc(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i14 = length; i14 < bArr.length; i14++) {
            if (bArr[i14] != bArr2[i14 - length]) {
                return false;
            }
        }
        return true;
    }
}
