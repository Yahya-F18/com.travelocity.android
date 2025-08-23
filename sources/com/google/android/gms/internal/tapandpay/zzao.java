package com.google.android.gms.internal.tapandpay;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.NoSuchElementException;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
/* loaded from: classes10.dex */
abstract class zzao extends zzbb {
    private final int zza;
    private int zzb;

    public zzao(int i14, int i15) {
        zzam.zzb(i15, i14, LocalStatePropertyMutation.JSON_PROPERTY_INDEX);
        this.zza = i14;
        this.zzb = i15;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.zzb < this.zza;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.zzb > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i14 = this.zzb;
        this.zzb = i14 + 1;
        return zza(i14);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.zzb;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i14 = this.zzb - 1;
        this.zzb = i14;
        return zza(i14);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.zzb - 1;
    }

    public abstract Object zza(int i14);
}
