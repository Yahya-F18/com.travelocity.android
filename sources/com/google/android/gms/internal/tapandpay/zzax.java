package com.google.android.gms.internal.tapandpay;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
/* loaded from: classes10.dex */
final class zzax extends zzat {
    static final zzat zza = new zzax(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public zzax(Object[] objArr, int i14) {
        this.zzb = objArr;
        this.zzc = i14;
    }

    @Override // java.util.List
    public final Object get(int i14) {
        zzam.zza(i14, this.zzc, LocalStatePropertyMutation.JSON_PROPERTY_INDEX);
        Object obj = this.zzb[i14];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzat, com.google.android.gms.internal.tapandpay.zzaq
    public final int zza(Object[] objArr, int i14) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzaq
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzaq
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.tapandpay.zzaq
    public final Object[] zze() {
        return this.zzb;
    }
}
