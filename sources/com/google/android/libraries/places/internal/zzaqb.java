package com.google.android.libraries.places.internal;

import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.auth.api.phone.IncomingCallRetriever;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaqb {
    public static final zzaqb zza;
    public static final zzaqb zzb;
    public static final zzaqb zzc;
    public static final zzaqb zzd;
    public static final zzaqb zze;
    public static final zzaqb zzf;
    public static final zzaqb zzg;
    public static final zzaqb zzh;
    public static final zzaqb zzi;
    public static final zzaqb zzj;
    private static final /* synthetic */ zzaqb[] zzl;
    private final Class zzk;

    static {
        zzaqb zzaqbVar = new zzaqb("VOID", 0, Void.class, Void.class, null);
        zza = zzaqbVar;
        Class cls = Integer.TYPE;
        zzaqb zzaqbVar2 = new zzaqb("INT", 1, cls, Integer.class, 0);
        zzb = zzaqbVar2;
        zzaqb zzaqbVar3 = new zzaqb("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzaqbVar3;
        zzaqb zzaqbVar4 = new zzaqb("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzaqbVar4;
        zzaqb zzaqbVar5 = new zzaqb("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(MapConstants.DEFAULT_COORDINATE));
        zze = zzaqbVar5;
        zzaqb zzaqbVar6 = new zzaqb("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzaqbVar6;
        zzaqb zzaqbVar7 = new zzaqb("STRING", 6, String.class, String.class, "");
        zzg = zzaqbVar7;
        zzaqb zzaqbVar8 = new zzaqb("BYTE_STRING", 7, zzaok.class, zzaok.class, zzaok.zzb);
        zzh = zzaqbVar8;
        zzaqb zzaqbVar9 = new zzaqb("ENUM", 8, cls, Integer.class, null);
        zzi = zzaqbVar9;
        zzaqb zzaqbVar10 = new zzaqb(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 9, Object.class, Object.class, null);
        zzj = zzaqbVar10;
        zzl = new zzaqb[]{zzaqbVar, zzaqbVar2, zzaqbVar3, zzaqbVar4, zzaqbVar5, zzaqbVar6, zzaqbVar7, zzaqbVar8, zzaqbVar9, zzaqbVar10};
    }

    private zzaqb(String str, int i14, Class cls, Class cls2, Object obj) {
        this.zzk = cls2;
    }

    public static zzaqb[] values() {
        return (zzaqb[]) zzl.clone();
    }

    public final Class zza() {
        return this.zzk;
    }
}
