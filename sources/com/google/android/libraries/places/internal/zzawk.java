package com.google.android.libraries.places.internal;

import java.nio.charset.StandardCharsets;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzawk extends zzawm {
    private final zzawl zzb;

    public /* synthetic */ zzawk(String str, boolean z14, zzawl zzawlVar, byte[] bArr) {
        super(str, false, zzawlVar, null);
        C52609q.m165292m(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        this.zzb = (zzawl) C52609q.m165297r(zzawlVar, "marshaller");
    }

    @Override // com.google.android.libraries.places.internal.zzawm
    public final byte[] zza(Object obj) {
        return ((String) C52609q.m165297r(this.zzb.zzb(obj), "null marshaller.toAsciiString()")).getBytes(StandardCharsets.US_ASCII);
    }

    @Override // com.google.android.libraries.places.internal.zzawm
    public final Object zzb(byte[] bArr) {
        return this.zzb.zza(new String(bArr, StandardCharsets.US_ASCII));
    }
}
