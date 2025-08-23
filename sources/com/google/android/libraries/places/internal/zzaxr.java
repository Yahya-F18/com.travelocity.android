package com.google.android.libraries.places.internal;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaxr implements zzawp {
    private static final byte[] zza = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    private zzaxr() {
        throw null;
    }

    private static boolean zzc(byte b14) {
        return b14 < 32 || b14 >= 126 || b14 == 37;
    }

    @Override // com.google.android.libraries.places.internal.zzawp
    public final /* bridge */ /* synthetic */ byte[] zza(Object obj) {
        byte[] bytes = ((String) obj).getBytes(StandardCharsets.UTF_8);
        int i14 = 0;
        while (true) {
            int length = bytes.length;
            if (i14 >= length) {
                return bytes;
            }
            if (zzc(bytes[i14])) {
                byte[] bArr = new byte[((length - i14) * 3) + i14];
                if (i14 != 0) {
                    System.arraycopy(bytes, 0, bArr, 0, i14);
                }
                int i15 = i14;
                while (i14 < bytes.length) {
                    int i16 = i15 + 1;
                    byte b14 = bytes[i14];
                    if (zzc(b14)) {
                        bArr[i15] = 37;
                        byte[] bArr2 = zza;
                        bArr[i16] = bArr2[(b14 >> 4) & 15];
                        bArr[i15 + 2] = bArr2[b14 & 15];
                        i15 += 3;
                    } else {
                        bArr[i15] = b14;
                        i15 = i16;
                    }
                    i14++;
                }
                return Arrays.copyOf(bArr, i15);
            }
            i14++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzawp
    public final /* bridge */ /* synthetic */ Object zzb(byte[] bArr) {
        int length;
        int i14 = 0;
        while (true) {
            length = bArr.length;
            if (i14 >= length) {
                return new String(bArr, 0);
            }
            byte b14 = bArr[i14];
            if (b14 < 32 || b14 >= 126 || (b14 == 37 && i14 + 2 < length)) {
                break;
            }
            i14++;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        int i15 = 0;
        while (true) {
            int length2 = bArr.length;
            if (i15 >= length2) {
                return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), StandardCharsets.UTF_8);
            }
            int i16 = i15 + 1;
            if (bArr[i15] == 37 && i15 + 2 < length2) {
                try {
                    byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i16, 2, StandardCharsets.US_ASCII), 16));
                    i15 += 3;
                } catch (NumberFormatException unused) {
                }
            }
            byteBufferAllocate.put(bArr[i15]);
            i15 = i16;
        }
    }

    public /* synthetic */ zzaxr(byte[] bArr) {
    }
}
