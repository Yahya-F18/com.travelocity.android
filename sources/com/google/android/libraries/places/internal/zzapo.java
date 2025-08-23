package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzapj;
import com.google.android.libraries.places.internal.zzapo;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzapo<MessageType extends zzapo<MessageType, BuilderType>, BuilderType extends zzapj<MessageType, BuilderType>> extends zzanx<MessageType, BuilderType> {
    public static final /* synthetic */ int zzd = 0;
    private static final Map zze = new ConcurrentHashMap();
    private int zzb = -1;
    protected zzarv zzc = zzarv.zza();

    public static zzapo zzbj(Class cls) throws ClassNotFoundException {
        Map map = zze;
        zzapo zzapoVar = (zzapo) map.get(cls);
        if (zzapoVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzapoVar = (zzapo) map.get(cls);
            } catch (ClassNotFoundException e14) {
                throw new IllegalStateException("Class initialization cannot fail.", e14);
            }
        }
        if (zzapoVar != null) {
            return zzapoVar;
        }
        zzapo zzapoVar2 = (zzapo) ((zzapo) zzasb.zzc(cls)).zzb(6, null, null);
        if (zzapoVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzapoVar2);
        return zzapoVar2;
    }

    public static void zzbk(Class cls, zzapo zzapoVar) {
        zzapoVar.zzbb();
        zze.put(cls, zzapoVar);
    }

    public static Object zzbl(zzaqu zzaquVar, String str, Object[] objArr) {
        return new zzarf(zzaquVar, str, objArr);
    }

    public static Object zzbm(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e14) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e14);
        } catch (InvocationTargetException e15) {
            Throwable cause = e15.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static zzapv zzbn() {
        return zzapp.zzd();
    }

    public static zzapv zzbo(zzapv zzapvVar) {
        int size = zzapvVar.size();
        return zzapvVar.zzg(size + size);
    }

    public static zzapw zzbp() {
        return zzaqj.zzd();
    }

    public static zzapx zzbq() {
        return zzare.zzd();
    }

    public static zzapx zzbr(zzapx zzapxVar) {
        int size = zzapxVar.size();
        return zzapxVar.zzg(size + size);
    }

    private final int zzc(zzarh zzarhVar) {
        return zzard.zza().zzb(getClass()).zze(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzd(zzapo zzapoVar, boolean z14) {
        byte bByteValue = ((Byte) zzapoVar.zzb(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzi = zzard.zza().zzb(zzapoVar.getClass()).zzi(zzapoVar);
        if (z14) {
            zzapoVar.zzb(2, true != zZzi ? null : zzapoVar, null);
        }
        return zZzi;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzard.zza().zzb(getClass()).zzb(this, (zzapo) obj);
    }

    public final int hashCode() {
        if (zzba()) {
            return zzbe();
        }
        int i14 = this.zza;
        if (i14 != 0) {
            return i14;
        }
        int iZzbe = zzbe();
        this.zza = iZzbe;
        return iZzbe;
    }

    public final String toString() {
        return zzaqw.zza(this, super.toString());
    }

    @Override // com.google.android.libraries.places.internal.zzanx
    public final int zzaY(zzarh zzarhVar) {
        if (zzba()) {
            int iZze = zzarhVar.zze(this);
            if (iZze >= 0) {
                return iZze;
            }
            StringBuilder sb4 = new StringBuilder(String.valueOf(iZze).length() + 42);
            sb4.append("serialized size must be non-negative, was ");
            sb4.append(iZze);
            throw new IllegalStateException(sb4.toString());
        }
        int i14 = this.zzb & Integer.MAX_VALUE;
        if (i14 != Integer.MAX_VALUE) {
            return i14;
        }
        int iZze2 = zzarhVar.zze(this);
        if (iZze2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZze2;
            return iZze2;
        }
        StringBuilder sb5 = new StringBuilder(String.valueOf(iZze2).length() + 42);
        sb5.append("serialized size must be non-negative, was ");
        sb5.append(iZze2);
        throw new IllegalStateException(sb5.toString());
    }

    public abstract Object zzb(int i14, Object obj, Object obj2);

    public final boolean zzba() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final void zzbb() {
        this.zzb &= Integer.MAX_VALUE;
    }

    @Override // com.google.android.libraries.places.internal.zzaqu
    public final zzarb zzbc() {
        return (zzarb) zzb(7, null, null);
    }

    public final zzapo zzbd() {
        return (zzapo) zzb(4, null, null);
    }

    public final int zzbe() {
        return zzard.zza().zzb(getClass()).zzc(this);
    }

    public final void zzbf() {
        zzard.zza().zzb(getClass()).zzh(this);
        zzbb();
    }

    public final zzapj zzbg() {
        return (zzapj) zzb(5, null, null);
    }

    public final void zzbh(int i14) {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.libraries.places.internal.zzaqu
    public final int zzbi() {
        if (zzba()) {
            int iZzc = zzc(null);
            if (iZzc >= 0) {
                return iZzc;
            }
            StringBuilder sb4 = new StringBuilder(String.valueOf(iZzc).length() + 42);
            sb4.append("serialized size must be non-negative, was ");
            sb4.append(iZzc);
            throw new IllegalStateException(sb4.toString());
        }
        int i14 = this.zzb & Integer.MAX_VALUE;
        if (i14 != Integer.MAX_VALUE) {
            return i14;
        }
        int iZzc2 = zzc(null);
        if (iZzc2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZzc2;
            return iZzc2;
        }
        StringBuilder sb5 = new StringBuilder(String.valueOf(iZzc2).length() + 42);
        sb5.append("serialized size must be non-negative, was ");
        sb5.append(iZzc2);
        throw new IllegalStateException(sb5.toString());
    }

    @Override // com.google.android.libraries.places.internal.zzaqu
    public final void zzbt(zzaot zzaotVar) throws IOException {
        zzard.zza().zzb(getClass()).zzf(this, zzaou.zza(zzaotVar));
    }

    @Override // com.google.android.libraries.places.internal.zzaqu
    public final /* synthetic */ zzaqt zzbu() {
        return (zzapj) zzb(5, null, null);
    }

    @Override // com.google.android.libraries.places.internal.zzaqv
    public final boolean zzbv() {
        return zzd(this, true);
    }

    @Override // com.google.android.libraries.places.internal.zzaqv
    public final /* synthetic */ zzaqu zzbw() {
        return (zzapo) zzb(6, null, null);
    }
}
