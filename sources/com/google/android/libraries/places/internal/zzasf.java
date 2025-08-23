package com.google.android.libraries.places.internal;

import com.google.android.gms.auth.api.phone.IncomingCallRetriever;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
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
public final class zzasf {
    public static final zzasf zza;
    public static final zzasf zzb;
    public static final zzasf zzc;
    public static final zzasf zzd;
    public static final zzasf zze;
    public static final zzasf zzf;
    public static final zzasf zzg;
    public static final zzasf zzh;
    public static final zzasf zzi;
    public static final zzasf zzj;
    public static final zzasf zzk;
    public static final zzasf zzl;
    public static final zzasf zzm;
    public static final zzasf zzn;
    public static final zzasf zzo;
    public static final zzasf zzp;
    public static final zzasf zzq;
    public static final zzasf zzr;
    private static final /* synthetic */ zzasf[] zzt;
    private final zzasg zzs;

    static {
        zzasf zzasfVar = new zzasf("DOUBLE", 0, zzasg.DOUBLE, 1);
        zza = zzasfVar;
        zzasf zzasfVar2 = new zzasf("FLOAT", 1, zzasg.FLOAT, 5);
        zzb = zzasfVar2;
        zzasg zzasgVar = zzasg.LONG;
        zzasf zzasfVar3 = new zzasf("INT64", 2, zzasgVar, 0);
        zzc = zzasfVar3;
        zzasf zzasfVar4 = new zzasf("UINT64", 3, zzasgVar, 0);
        zzd = zzasfVar4;
        zzasg zzasgVar2 = zzasg.INT;
        zzasf zzasfVar5 = new zzasf("INT32", 4, zzasgVar2, 0);
        zze = zzasfVar5;
        zzasf zzasfVar6 = new zzasf("FIXED64", 5, zzasgVar, 1);
        zzf = zzasfVar6;
        zzasf zzasfVar7 = new zzasf("FIXED32", 6, zzasgVar2, 5);
        zzg = zzasfVar7;
        zzasf zzasfVar8 = new zzasf("BOOL", 7, zzasg.BOOLEAN, 0);
        zzh = zzasfVar8;
        zzasf zzasfVar9 = new zzasf("STRING", 8, zzasg.STRING, 2);
        zzi = zzasfVar9;
        zzasg zzasgVar3 = zzasg.MESSAGE;
        zzasf zzasfVar10 = new zzasf("GROUP", 9, zzasgVar3, 3);
        zzj = zzasfVar10;
        zzasf zzasfVar11 = new zzasf(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 10, zzasgVar3, 2);
        zzk = zzasfVar11;
        zzasf zzasfVar12 = new zzasf("BYTES", 11, zzasg.BYTE_STRING, 2);
        zzl = zzasfVar12;
        zzasf zzasfVar13 = new zzasf("UINT32", 12, zzasgVar2, 0);
        zzm = zzasfVar13;
        zzasf zzasfVar14 = new zzasf("ENUM", 13, zzasg.ENUM, 0);
        zzn = zzasfVar14;
        zzasf zzasfVar15 = new zzasf("SFIXED32", 14, zzasgVar2, 5);
        zzo = zzasfVar15;
        zzasf zzasfVar16 = new zzasf("SFIXED64", 15, zzasgVar, 1);
        zzp = zzasfVar16;
        zzasf zzasfVar17 = new zzasf("SINT32", 16, zzasgVar2, 0);
        zzq = zzasfVar17;
        zzasf zzasfVar18 = new zzasf("SINT64", 17, zzasgVar, 0);
        zzr = zzasfVar18;
        zzt = new zzasf[]{zzasfVar, zzasfVar2, zzasfVar3, zzasfVar4, zzasfVar5, zzasfVar6, zzasfVar7, zzasfVar8, zzasfVar9, zzasfVar10, zzasfVar11, zzasfVar12, zzasfVar13, zzasfVar14, zzasfVar15, zzasfVar16, zzasfVar17, zzasfVar18};
    }

    private zzasf(String str, int i14, zzasg zzasgVar, int i15) {
        this.zzs = zzasgVar;
    }

    public static zzasf[] values() {
        return (zzasf[]) zzt.clone();
    }

    public final zzasg zza() {
        return this.zzs;
    }
}
