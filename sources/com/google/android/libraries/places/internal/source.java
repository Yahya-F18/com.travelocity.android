package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0012\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lokio/InputStreamSource;", "Lokio/Source;", "input", "Ljava/io/InputStream;", "timeout", "Lokio/Timeout;", "<init>", "(Ljava/io/InputStream;Lokio/Timeout;)V", "read", "", "sink", "Lokio/Buffer;", "byteCount", "close", "", "toString", "", "third_party.java_src.okio_okio-jvm"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.google.android.libraries.places.internal.zzbpa, reason: from toString */
/* loaded from: classes10.dex */
final class source implements zzbpl {

    @NotNull
    private final InputStream zza;

    @NotNull
    private final zzbpn zzb;

    public source(@NotNull InputStream input, @NotNull zzbpn timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.zza = input;
        this.zzb = timeout;
    }

    @Override // com.google.android.libraries.places.internal.zzbpl, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @NotNull
    public final String toString() {
        InputStream inputStream = this.zza;
        StringBuilder sb4 = new StringBuilder(String.valueOf(inputStream).length() + 8);
        sb4.append("source(");
        sb4.append(inputStream);
        sb4.append(")");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbpl
    public final long zza(@NotNull zzbov sink, long j14) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            this.zzb.zzb();
            zzbpg zzbpgVarZzE = sink.zzE(1);
            int i14 = this.zza.read(zzbpgVarZzE.zza, zzbpgVarZzE.zzc, (int) Math.min(j14, 8192 - zzbpgVarZzE.zzc));
            if (i14 != -1) {
                zzbpgVarZzE.zzc += i14;
                long j15 = i14;
                sink.zzd(sink.getZzb() + j15);
                return j15;
            }
            if (zzbpgVarZzE.zzb != zzbpgVarZzE.zzc) {
                return -1L;
            }
            sink.zza = zzbpgVarZzE.zzb();
            zzbph.zzb(zzbpgVarZzE);
            return -1L;
        } catch (AssertionError e14) {
            if (zzbpc.zza(e14)) {
                throw new IOException(e14);
            }
            throw e14;
        }
    }
}
