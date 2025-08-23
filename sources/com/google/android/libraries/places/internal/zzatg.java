package com.google.android.libraries.places.internal;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import mm3.C52603k;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzatg {
    public static final zzatg zza;
    private final zzauj zzb;
    private final Executor zzc;
    private final Object[][] zzd;
    private final List zze;
    private final Boolean zzf;
    private final Integer zzg;
    private final Integer zzh;

    static {
        zzate zzateVar = new zzate();
        zzateVar.zzc = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        zzateVar.zzd = Collections.EMPTY_LIST;
        zza = new zzatg(zzateVar, null);
    }

    public /* synthetic */ zzatg(zzate zzateVar, byte[] bArr) {
        this.zzb = zzateVar.zza;
        this.zzc = zzateVar.zzb;
        this.zzd = zzateVar.zzc;
        this.zze = zzateVar.zzd;
        this.zzf = zzateVar.zze;
        this.zzg = zzateVar.zzf;
        this.zzh = zzateVar.zzg;
    }

    private static zzate zzp(zzatg zzatgVar) {
        zzate zzateVar = new zzate();
        zzateVar.zza = zzatgVar.zzb;
        zzateVar.zzb = zzatgVar.zzc;
        zzateVar.zzc = zzatgVar.zzd;
        zzateVar.zzd = zzatgVar.zze;
        zzateVar.zze = zzatgVar.zzf;
        zzateVar.zzf = zzatgVar.zzg;
        zzateVar.zzg = zzatgVar.zzh;
        return zzateVar;
    }

    public final String toString() {
        C52603k.b bVarM165261d = C52603k.m165256c(this).m165261d("deadline", this.zzb).m165261d("authority", null).m165261d("callCredentials", null);
        Executor executor = this.zzc;
        return bVarM165261d.m165261d("executor", executor != null ? executor.getClass() : null).m165261d("compressorName", null).m165261d("customOptions", Arrays.deepToString(this.zzd)).m165262e("waitForReady", zzk()).m165261d("maxInboundMessageSize", this.zzg).m165261d("maxOutboundMessageSize", this.zzh).m165261d("onReadyThreshold", null).m165261d("streamTracerFactories", this.zze).toString();
    }

    public final zzatg zza(zzauj zzaujVar) {
        zzate zzateVarZzp = zzp(this);
        zzateVarZzp.zza = zzaujVar;
        return new zzatg(zzateVarZzp, null);
    }

    public final zzauj zzb() {
        return this.zzb;
    }

    public final zzatg zzc() {
        zzate zzateVarZzp = zzp(this);
        zzateVarZzp.zze = Boolean.TRUE;
        return new zzatg(zzateVarZzp, null);
    }

    public final zzatg zzd() {
        zzate zzateVarZzp = zzp(this);
        zzateVarZzp.zze = Boolean.FALSE;
        return new zzatg(zzateVarZzp, null);
    }

    public final zzatg zze(Executor executor) {
        zzate zzateVarZzp = zzp(this);
        zzateVarZzp.zzb = executor;
        return new zzatg(zzateVarZzp, null);
    }

    public final zzatg zzf(zzatp zzatpVar) {
        ArrayList arrayList = new ArrayList(this.zze.size() + 1);
        arrayList.addAll(this.zze);
        arrayList.add(zzatpVar);
        zzate zzateVarZzp = zzp(this);
        zzateVarZzp.zzd = Collections.unmodifiableList(arrayList);
        return new zzatg(zzateVarZzp, null);
    }

    public final List zzg() {
        return this.zze;
    }

    public final zzatg zzh(zzatf zzatfVar, Object obj) {
        C52609q.m165297r(zzatfVar, Element.JSON_PROPERTY_KEY);
        C52609q.m165297r(obj, "value");
        zzate zzateVarZzp = zzp(this);
        int i14 = 0;
        while (true) {
            Object[][] objArr = this.zzd;
            if (i14 >= objArr.length) {
                i14 = -1;
                break;
            }
            if (zzatfVar.equals(objArr[i14][0])) {
                break;
            }
            i14++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, this.zzd.length + (i14 == -1 ? 1 : 0), 2);
        zzateVarZzp.zzc = objArr2;
        Object[][] objArr3 = this.zzd;
        System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
        if (i14 == -1) {
            zzateVarZzp.zzc[this.zzd.length] = new Object[]{zzatfVar, obj};
        } else {
            zzateVarZzp.zzc[i14] = new Object[]{zzatfVar, obj};
        }
        return new zzatg(zzateVarZzp, null);
    }

    public final Object zzi(zzatf zzatfVar) {
        C52609q.m165297r(zzatfVar, Element.JSON_PROPERTY_KEY);
        int i14 = 0;
        while (true) {
            Object[][] objArr = this.zzd;
            if (i14 >= objArr.length) {
                return null;
            }
            if (zzatfVar.equals(objArr[i14][0])) {
                return this.zzd[i14][1];
            }
            i14++;
        }
    }

    public final Executor zzj() {
        return this.zzc;
    }

    public final boolean zzk() {
        return Boolean.TRUE.equals(this.zzf);
    }

    public final zzatg zzl(int i14) {
        C52609q.m165287h(i14 >= 0, "invalid maxsize %s", i14);
        zzate zzateVarZzp = zzp(this);
        zzateVarZzp.zzf = Integer.valueOf(i14);
        return new zzatg(zzateVarZzp, null);
    }

    public final zzatg zzm(int i14) {
        C52609q.m165287h(i14 >= 0, "invalid maxsize %s", i14);
        zzate zzateVarZzp = zzp(this);
        zzateVarZzp.zzg = Integer.valueOf(i14);
        return new zzatg(zzateVarZzp, null);
    }

    public final Integer zzn() {
        return this.zzg;
    }

    public final Integer zzo() {
        return this.zzh;
    }
}
