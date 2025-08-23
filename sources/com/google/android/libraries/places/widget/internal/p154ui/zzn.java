package com.google.android.libraries.places.widget.internal.p154ui;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.C4701g;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.C18815R;
import com.google.android.libraries.places.internal.zzkp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p631u4.C74757b;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzn extends C4701g {
    private final List zza = new ArrayList();
    private final List zzb = new ArrayList();
    private final List zzc = new ArrayList();
    private final int zzd;

    public zzn(Resources resources) {
        this.zzd = resources.getDimensionPixelSize(C18815R.dimen.places_autocomplete_vertical_dropdown);
    }

    private final void zzd(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        List list = this.zzc;
        View view = abstractC4667e0.itemView;
        list.add(abstractC4667e0);
        long moveDuration = getMoveDuration() + (abstractC4667e0.getLayoutPosition() * 67);
        view.setTranslationY(-this.zzd);
        view.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.cancel();
        viewPropertyAnimatorAnimate.translationY(0.0f).alpha(1.0f).setDuration(133L).setInterpolator(new C74757b()).setStartDelay(moveDuration);
        viewPropertyAnimatorAnimate.setListener(new zzm(this, view, abstractC4667e0, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final void zza() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzf(View view) {
        view.setAlpha(1.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.C4701g, androidx.recyclerview.widget.AbstractC4715u
    public final boolean animateAdd(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        try {
            endAnimation(abstractC4667e0);
            abstractC4667e0.itemView.setAlpha(0.0f);
            if (((zzr) abstractC4667e0).zzb()) {
                this.zza.add(abstractC4667e0);
                return true;
            }
            this.zzb.add(abstractC4667e0);
            return true;
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // androidx.recyclerview.widget.C4701g, androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public final void endAnimation(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        try {
            super.endAnimation(abstractC4667e0);
            if (this.zza.remove(abstractC4667e0)) {
                zzf(abstractC4667e0.itemView);
                dispatchAddFinished(abstractC4667e0);
            }
            zza();
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // androidx.recyclerview.widget.C4701g, androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public final void endAnimations() {
        try {
            int size = this.zza.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                RecyclerView.AbstractC4667e0 abstractC4667e0 = (RecyclerView.AbstractC4667e0) this.zza.get(size);
                zzf(abstractC4667e0.itemView);
                dispatchAddFinished(abstractC4667e0);
                this.zza.remove(size);
            }
            List list = this.zzc;
            int size2 = list.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    super.endAnimations();
                    return;
                }
                ((RecyclerView.AbstractC4667e0) list.get(size2)).itemView.animate().cancel();
            }
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // androidx.recyclerview.widget.C4701g, androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public final boolean isRunning() {
        try {
            if (!super.isRunning() && this.zzb.isEmpty() && this.zza.isEmpty()) {
                return !this.zzc.isEmpty();
            }
            return true;
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // androidx.recyclerview.widget.C4701g, androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public final void runPendingAnimations() {
        try {
            Iterator it = this.zzb.iterator();
            while (it.hasNext()) {
                super.animateAdd((RecyclerView.AbstractC4667e0) it.next());
            }
            this.zzb.clear();
            super.runPendingAnimations();
            if (this.zza.isEmpty()) {
                return;
            }
            ArrayList<RecyclerView.AbstractC4667e0> arrayList = new ArrayList(this.zza);
            this.zza.clear();
            for (RecyclerView.AbstractC4667e0 abstractC4667e0 : arrayList) {
                View view = abstractC4667e0.itemView;
                this.zzc.add(abstractC4667e0);
                long moveDuration = getMoveDuration() + (abstractC4667e0.getLayoutPosition() * 67);
                view.setTranslationY(-this.zzd);
                view.setAlpha(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                viewPropertyAnimatorAnimate.cancel();
                viewPropertyAnimatorAnimate.translationY(0.0f).alpha(1.0f).setDuration(133L).setInterpolator(new C74757b()).setStartDelay(moveDuration);
                viewPropertyAnimatorAnimate.setListener(new zzm(this, view, abstractC4667e0, viewPropertyAnimatorAnimate)).start();
            }
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public final /* synthetic */ List zzc() {
        return this.zzc;
    }
}
