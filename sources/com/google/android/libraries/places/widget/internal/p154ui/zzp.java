package com.google.android.libraries.places.widget.internal.p154ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC4708n;
import com.google.android.libraries.places.C18815R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.internal.zzkp;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzp extends AbstractC4708n {
    private final zzq zza;
    private int zzb;
    private boolean zzc;

    public zzp(zzq zzqVar) {
        super(new zzo(null));
        this.zzc = true;
        this.zza = zzqVar;
    }

    @Override // androidx.recyclerview.widget.AbstractC4708n
    public final void submitList(List list) {
        try {
            int size = 0;
            this.zzc = (this.zzb != 0 || list == null || list.isEmpty()) ? false : true;
            if (list != null) {
                size = list.size();
            }
            this.zzb = size;
            super.submitList(list);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzr onCreateViewHolder(ViewGroup viewGroup, int i14) {
        try {
            return new zzr(this.zza, LayoutInflater.from(viewGroup.getContext()).inflate(C18815R.layout.places_autocomplete_prediction, viewGroup, false));
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(zzr zzrVar, int i14) {
        try {
            zzrVar.zza((AutocompletePrediction) getItem(i14), this.zzc);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }
}
