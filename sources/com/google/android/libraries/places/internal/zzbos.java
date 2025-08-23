package com.google.android.libraries.places.internal;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, m122960d2 = {"okio/AsyncTimeout$sink$1", "Lokio/Sink;", "write", "", "source", "Lokio/Buffer;", "byteCount", "", "flush", "close", "timeout", "Lokio/AsyncTimeout;", "toString", "", "third_party.java_src.okio_okio-jvm"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes10.dex */
public final class zzbos implements zzbpj {
    final /* synthetic */ zzbpj zza;

    public zzbos(zzbou zzbouVar, zzbpj zzbpjVar) {
        this.zza = zzbpjVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpj, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.zza.close();
            Unit unit = Unit.f159932a;
        } catch (IOException e14) {
            throw e14;
        } finally {
            zzbou.zza();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbpj, java.io.Flushable
    public final void flush() {
        try {
            this.zza.flush();
            Unit unit = Unit.f159932a;
        } catch (IOException e14) {
            throw e14;
        } finally {
            zzbou.zza();
        }
    }

    public final String toString() {
        zzbpj zzbpjVar = this.zza;
        StringBuilder sb4 = new StringBuilder(zzbpjVar.toString().length() + 19);
        sb4.append("AsyncTimeout.sink(");
        sb4.append(zzbpjVar);
        sb4.append(")");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzbpj
    public final void zzc(zzbov source, long j14) {
        Intrinsics.checkNotNullParameter(source, "source");
        zzbor.zza(source.getZzb(), 0L, j14);
        while (true) {
            long j15 = 0;
            if (j14 <= 0) {
                return;
            }
            zzbpg zzbpgVar = source.zza;
            Intrinsics.m123812g(zzbpgVar);
            while (true) {
                if (j15 >= 65536) {
                    break;
                }
                j15 += zzbpgVar.zzc - zzbpgVar.zzb;
                if (j15 >= j14) {
                    j15 = j14;
                    break;
                } else {
                    zzbpgVar = zzbpgVar.zzf;
                    Intrinsics.m123812g(zzbpgVar);
                }
            }
            try {
                try {
                    this.zza.zzc(source, j15);
                    Unit unit = Unit.f159932a;
                    zzbou.zza();
                    j14 -= j15;
                } catch (IOException e14) {
                    zzbou.zza();
                    throw e14;
                }
            } catch (Throwable th4) {
                zzbou.zza();
                throw th4;
            }
        }
    }
}
