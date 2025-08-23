package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaue {
    static final zzauf zza;

    static {
        zzauf zzaybVar;
        AtomicReference atomicReference = new AtomicReference();
        try {
            zzaybVar = (zzauf) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(zzauf.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e14) {
            atomicReference.set(e14);
            zzaybVar = new zzayb();
        } catch (Exception e15) {
            throw new RuntimeException("Storage override failed to initialize", e15);
        }
        zza = zzaybVar;
        Throwable th4 = (Throwable) atomicReference.get();
        if (th4 != null) {
            zzaug.zza.logp(Level.FINE, "io.grpc.Context$LazyStorage", "<clinit>", "Storage override doesn't exist. Using default", th4);
        }
    }
}
