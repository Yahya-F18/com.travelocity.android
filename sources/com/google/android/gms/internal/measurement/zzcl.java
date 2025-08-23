package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public enum zzcl implements zzki {
    UNSPECIFIED_TYPE(0),
    RAW_FILE_IO_TYPE(1),
    MOBSTORE_TYPE(2),
    SQLITE_OPEN_HELPER_TYPE(3),
    LEVEL_DB_TYPE(5),
    ROOM_TYPE(6),
    SHARED_PREFS_TYPE(7),
    PROTO_DATA_STORE_TYPE(8),
    UNRECOGNIZED(-1);

    private final int zzk;

    zzcl(int i14) {
        this.zzk = i14;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sb4 = new StringBuilder("<");
        sb4.append(zzcl.class.getName());
        sb4.append('@');
        sb4.append(Integer.toHexString(System.identityHashCode(this)));
        if (this != UNRECOGNIZED) {
            sb4.append(" number=");
            sb4.append(zza());
        }
        sb4.append(" name=");
        sb4.append(name());
        sb4.append('>');
        return sb4.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzki
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzk;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
