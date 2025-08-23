package com.google.android.libraries.places.internal;

import java.io.Closeable;
import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public interface zzazt extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    zzbac zza(SocketAddress socketAddress, zzazs zzazsVar, zzatj zzatjVar);

    ScheduledExecutorService zzb();
}
