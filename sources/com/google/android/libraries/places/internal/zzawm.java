package com.google.android.libraries.places.internal;

import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzawm {
    public static final /* synthetic */ int zza = 0;
    private static final BitSet zzb;
    private final String zzc;
    private final String zzd;
    private final byte[] zze;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c14 = '0'; c14 <= '9'; c14 = (char) (c14 + 1)) {
            bitSet.set(c14);
        }
        for (char c15 = 'a'; c15 <= 'z'; c15 = (char) (c15 + 1)) {
            bitSet.set(c15);
        }
        zzb = bitSet;
    }

    public /* synthetic */ zzawm(String str, boolean z14, Object obj, byte[] bArr) {
        String str2 = (String) C52609q.m165297r(str, "name");
        this.zzc = str2;
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        C52609q.m165297r(lowerCase, "name");
        C52609q.m165284e(!lowerCase.isEmpty(), "token must have at least 1 tchar");
        if (lowerCase.equals("connection")) {
            zzawl zzawlVar = zzawq.zza;
            zzawq.zzc.logp(Level.WARNING, "io.grpc.Metadata$Key", "validateName", "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        int i14 = 0;
        while (i14 < lowerCase.length()) {
            char cCharAt = lowerCase.charAt(i14);
            if (!z14 || cCharAt != ':') {
                C52609q.m165286g(zzb.get(cCharAt), "Invalid character '%s' in key name '%s'", cCharAt, lowerCase);
            } else if (i14 == 0) {
                i14 = 0;
            } else {
                cCharAt = ':';
                C52609q.m165286g(zzb.get(cCharAt), "Invalid character '%s' in key name '%s'", cCharAt, lowerCase);
            }
            i14++;
        }
        this.zzd = lowerCase;
        this.zze = lowerCase.getBytes(StandardCharsets.US_ASCII);
    }

    public static zzawm zzc(String str, zzawl zzawlVar) {
        return new zzawk(str, false, zzawlVar, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.zzd.equals(((zzawm) obj).zzd);
    }

    public final int hashCode() {
        return this.zzd.hashCode();
    }

    public final String toString() {
        String str = this.zzd;
        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 12);
        sb4.append("Key{name='");
        sb4.append(str);
        sb4.append("'}");
        return sb4.toString();
    }

    public abstract byte[] zza(Object obj);

    public abstract Object zzb(byte[] bArr);

    public final String zzd() {
        return this.zzd;
    }

    public final byte[] zze() {
        return this.zze;
    }
}
