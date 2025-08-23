package com.google.android.libraries.places.internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zza' uses external variables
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
public final class zzbcy {
    public static final zzbcy zza;
    public static final zzbcy zzb;
    public static final zzbcy zzc;
    public static final zzbcy zzd;
    public static final zzbcy zze;
    public static final zzbcy zzf;
    public static final zzbcy zzg;
    public static final zzbcy zzh;
    public static final zzbcy zzi;
    public static final zzbcy zzj;
    public static final zzbcy zzk;
    public static final zzbcy zzl;
    public static final zzbcy zzm;
    public static final zzbcy zzn;
    private static final zzbcy[] zzo;
    private static final /* synthetic */ zzbcy[] zzr;
    private final int zzp;
    private final zzaxs zzq;

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.checkArrayForEach(LoopRegionVisitor.java:230)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.checkForIndexedLoop(LoopRegionVisitor.java:144)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.processLoopRegion(LoopRegionVisitor.java:81)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.enterRegion(LoopRegionVisitor.java:65)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:55)
        */
    static {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbcy.<clinit>():void");
    }

    private zzbcy(String str, int i14, int i15, zzaxs zzaxsVar) {
        this.zzp = i15;
        String strConcat = "HTTP/2 error code: ".concat(String.valueOf(name()));
        if (zzaxsVar.zzh() != null) {
            String strZzh = zzaxsVar.zzh();
            StringBuilder sb4 = new StringBuilder(strConcat.length() + 2 + String.valueOf(strZzh).length() + 1);
            sb4.append(strConcat);
            sb4.append(" (");
            sb4.append(strZzh);
            sb4.append(")");
            strConcat = sb4.toString();
        }
        this.zzq = zzaxsVar.zze(strConcat);
    }

    public static zzbcy[] values() {
        return (zzbcy[]) zzr.clone();
    }

    public static zzaxs zza(long j14) {
        zzbcy[] zzbcyVarArr = zzo;
        zzbcy zzbcyVar = null;
        if (j14 < zzbcyVarArr.length && j14 >= 0) {
            zzbcyVar = zzbcyVarArr[(int) j14];
        }
        if (zzbcyVar != null) {
            return zzbcyVar.zzq;
        }
        zzaxs zzaxsVarZza = zzaxs.zza(zzc.zzq.zzg().zza());
        StringBuilder sb4 = new StringBuilder(String.valueOf(j14).length() + 32);
        sb4.append("Unrecognized HTTP/2 error code: ");
        sb4.append(j14);
        return zzaxsVarZza.zze(sb4.toString());
    }
}
