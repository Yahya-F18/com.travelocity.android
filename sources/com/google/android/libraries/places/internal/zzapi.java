package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzapi implements zzaqs {
    private static final zzapi zza = new zzapi();

    private zzapi() {
    }

    public static zzapi zza() {
        return zza;
    }

    @Override // com.google.android.libraries.places.internal.zzaqs
    public final boolean zzb(Class cls) {
        return zzapo.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.libraries.places.internal.zzaqs
    public final zzaqr zzc(Class cls) {
        if (!zzapo.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (zzaqr) zzapo.zzbj(cls.asSubclass(zzapo.class)).zzb(3, null, null);
        } catch (Exception e14) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e14);
        }
    }
}
