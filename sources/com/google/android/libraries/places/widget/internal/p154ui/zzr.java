package com.google.android.libraries.places.widget.internal.p154ui;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.C18815R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.internal.zzkp;
import p005a3.C0149a;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzr extends RecyclerView.AbstractC4667e0 {
    private final TextView zza;
    private final TextView zzb;
    private AutocompletePrediction zzc;
    private boolean zzd;

    public zzr(final zzq zzqVar, View view) {
        super(view);
        this.zza = (TextView) view.findViewById(C18815R.id.places_autocomplete_prediction_primary_text);
        this.zzb = (TextView) view.findViewById(C18815R.id.places_autocomplete_prediction_secondary_text);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.ui.zzs
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                this.zza.zzc(zzqVar, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzc(zzq zzqVar, View view) {
        AutocompletePrediction autocompletePrediction = this.zzc;
        if (autocompletePrediction == null) {
            return;
        }
        try {
            zzqVar.zza(autocompletePrediction, getAdapterPosition());
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public final void zza(AutocompletePrediction autocompletePrediction, boolean z14) {
        this.zzc = autocompletePrediction;
        this.zzd = z14;
        this.zza.setText(autocompletePrediction.getPrimaryText(new ForegroundColorSpan(C0149a.getColor(this.itemView.getContext(), C18815R.color.places_autocomplete_prediction_primary_text_highlight))));
        TextView textView = this.zzb;
        SpannableString secondaryText = autocompletePrediction.getSecondaryText(null);
        textView.setText(secondaryText);
        if (secondaryText.length() == 0) {
            this.zzb.setVisibility(8);
            this.zza.setGravity(16);
        } else {
            this.zzb.setVisibility(0);
            this.zza.setGravity(80);
        }
    }

    public final boolean zzb() {
        return this.zzd;
    }
}
