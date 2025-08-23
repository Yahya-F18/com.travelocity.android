package com.google.android.libraries.places.internal;

import java.nio.ByteBuffer;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazx implements zzazz {
    @Override // com.google.android.libraries.places.internal.zzbaa
    public final /* bridge */ /* synthetic */ int zza(zzbhm zzbhmVar, int i14, Object obj, int i15) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(byteBuffer.position() + i14);
        zzbhmVar.zzj(byteBuffer);
        byteBuffer.limit(iLimit);
        return 0;
    }
}
