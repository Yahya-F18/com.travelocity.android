package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lokio/OutputStreamSink;", "Lokio/Sink;", "out", "Ljava/io/OutputStream;", "timeout", "Lokio/Timeout;", "<init>", "(Ljava/io/OutputStream;Lokio/Timeout;)V", "write", "", "source", "Lokio/Buffer;", "byteCount", "", "flush", "close", "toString", "", "third_party.java_src.okio_okio-jvm"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.google.android.libraries.places.internal.zzbpd, reason: from toString */
/* loaded from: classes10.dex */
final class sink implements zzbpj {

    @NotNull
    private final OutputStream zza;

    @NotNull
    private final zzbpn zzb;

    public sink(@NotNull OutputStream out, @NotNull zzbpn timeout) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.zza = out;
        this.zzb = timeout;
    }

    @Override // com.google.android.libraries.places.internal.zzbpj, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @Override // com.google.android.libraries.places.internal.zzbpj, java.io.Flushable
    public final void flush() throws IOException {
        this.zza.flush();
    }

    @NotNull
    public final String toString() {
        OutputStream outputStream = this.zza;
        StringBuilder sb4 = new StringBuilder(String.valueOf(outputStream).length() + 6);
        sb4.append("sink(");
        sb4.append(outputStream);
        sb4.append(")");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbpj
    public final void zzc(@NotNull zzbov source, long j14) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        zzbor.zza(source.getZzb(), 0L, j14);
        while (j14 > 0) {
            this.zzb.zzb();
            zzbpg zzbpgVar = source.zza;
            Intrinsics.m123812g(zzbpgVar);
            int iMin = (int) Math.min(j14, zzbpgVar.zzc - zzbpgVar.zzb);
            this.zza.write(zzbpgVar.zza, zzbpgVar.zzb, iMin);
            zzbpgVar.zzb += iMin;
            long j15 = iMin;
            source.zzd(source.getZzb() - j15);
            j14 -= j15;
            if (zzbpgVar.zzb == zzbpgVar.zzc) {
                source.zza = zzbpgVar.zzb();
                zzbph.zzb(zzbpgVar);
            }
        }
    }
}
