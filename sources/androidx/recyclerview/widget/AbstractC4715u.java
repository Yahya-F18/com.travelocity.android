package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: SimpleItemAnimator.java */
/* renamed from: androidx.recyclerview.widget.u */
/* loaded from: classes12.dex */
public abstract class AbstractC4715u extends RecyclerView.AbstractC4675m {
    private static final boolean DEBUG = false;
    private static final String TAG = "SimpleItemAnimator";
    boolean mSupportsChangeAnimations = true;

    @SuppressLint({"UnknownNullness"})
    public abstract boolean animateAdd(RecyclerView.AbstractC4667e0 abstractC4667e0);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public boolean animateAppearance(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, RecyclerView.AbstractC4675m.c cVar, @NonNull RecyclerView.AbstractC4675m.c cVar2) {
        int i14;
        int i15;
        return (cVar == null || ((i14 = cVar.f25749a) == (i15 = cVar2.f25749a) && cVar.f25750b == cVar2.f25750b)) ? animateAdd(abstractC4667e0) : animateMove(abstractC4667e0, i14, cVar.f25750b, i15, cVar2.f25750b);
    }

    @SuppressLint({"UnknownNullness"})
    public abstract boolean animateChange(RecyclerView.AbstractC4667e0 abstractC4667e0, RecyclerView.AbstractC4667e0 abstractC4667e02, int i14, int i15, int i16, int i17);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public boolean animateChange(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, @NonNull RecyclerView.AbstractC4667e0 abstractC4667e02, @NonNull RecyclerView.AbstractC4675m.c cVar, @NonNull RecyclerView.AbstractC4675m.c cVar2) {
        int i14;
        int i15;
        int i16 = cVar.f25749a;
        int i17 = cVar.f25750b;
        if (abstractC4667e02.shouldIgnore()) {
            int i18 = cVar.f25749a;
            i15 = cVar.f25750b;
            i14 = i18;
        } else {
            i14 = cVar2.f25749a;
            i15 = cVar2.f25750b;
        }
        return animateChange(abstractC4667e0, abstractC4667e02, i16, i17, i14, i15);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public boolean animateDisappearance(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, @NonNull RecyclerView.AbstractC4675m.c cVar, RecyclerView.AbstractC4675m.c cVar2) {
        int i14 = cVar.f25749a;
        int i15 = cVar.f25750b;
        View view = abstractC4667e0.itemView;
        int left = cVar2 == null ? view.getLeft() : cVar2.f25749a;
        int top = cVar2 == null ? view.getTop() : cVar2.f25750b;
        if (abstractC4667e0.isRemoved() || (i14 == left && i15 == top)) {
            return animateRemove(abstractC4667e0);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return animateMove(abstractC4667e0, i14, i15, left, top);
    }

    @SuppressLint({"UnknownNullness"})
    public abstract boolean animateMove(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14, int i15, int i16, int i17);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public boolean animatePersistence(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, @NonNull RecyclerView.AbstractC4675m.c cVar, @NonNull RecyclerView.AbstractC4675m.c cVar2) {
        int i14 = cVar.f25749a;
        int i15 = cVar2.f25749a;
        if (i14 != i15 || cVar.f25750b != cVar2.f25750b) {
            return animateMove(abstractC4667e0, i14, cVar.f25750b, i15, cVar2.f25750b);
        }
        dispatchMoveFinished(abstractC4667e0);
        return false;
    }

    @SuppressLint({"UnknownNullness"})
    public abstract boolean animateRemove(RecyclerView.AbstractC4667e0 abstractC4667e0);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public boolean canReuseUpdatedViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0) {
        return !this.mSupportsChangeAnimations || abstractC4667e0.isInvalid();
    }

    @SuppressLint({"UnknownNullness"})
    public final void dispatchAddFinished(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        onAddFinished(abstractC4667e0);
        dispatchAnimationFinished(abstractC4667e0);
    }

    @SuppressLint({"UnknownNullness"})
    public final void dispatchAddStarting(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        onAddStarting(abstractC4667e0);
    }

    @SuppressLint({"UnknownNullness"})
    public final void dispatchChangeFinished(RecyclerView.AbstractC4667e0 abstractC4667e0, boolean z14) {
        onChangeFinished(abstractC4667e0, z14);
        dispatchAnimationFinished(abstractC4667e0);
    }

    @SuppressLint({"UnknownNullness"})
    public final void dispatchChangeStarting(RecyclerView.AbstractC4667e0 abstractC4667e0, boolean z14) {
        onChangeStarting(abstractC4667e0, z14);
    }

    @SuppressLint({"UnknownNullness"})
    public final void dispatchMoveFinished(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        onMoveFinished(abstractC4667e0);
        dispatchAnimationFinished(abstractC4667e0);
    }

    @SuppressLint({"UnknownNullness"})
    public final void dispatchMoveStarting(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        onMoveStarting(abstractC4667e0);
    }

    @SuppressLint({"UnknownNullness"})
    public final void dispatchRemoveFinished(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        onRemoveFinished(abstractC4667e0);
        dispatchAnimationFinished(abstractC4667e0);
    }

    @SuppressLint({"UnknownNullness"})
    public final void dispatchRemoveStarting(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        onRemoveStarting(abstractC4667e0);
    }

    public boolean getSupportsChangeAnimations() {
        return this.mSupportsChangeAnimations;
    }

    public void setSupportsChangeAnimations(boolean z14) {
        this.mSupportsChangeAnimations = z14;
    }

    @SuppressLint({"UnknownNullness"})
    public void onAddFinished(RecyclerView.AbstractC4667e0 abstractC4667e0) {
    }

    @SuppressLint({"UnknownNullness"})
    public void onAddStarting(RecyclerView.AbstractC4667e0 abstractC4667e0) {
    }

    @SuppressLint({"UnknownNullness"})
    public void onMoveFinished(RecyclerView.AbstractC4667e0 abstractC4667e0) {
    }

    @SuppressLint({"UnknownNullness"})
    public void onMoveStarting(RecyclerView.AbstractC4667e0 abstractC4667e0) {
    }

    @SuppressLint({"UnknownNullness"})
    public void onRemoveFinished(RecyclerView.AbstractC4667e0 abstractC4667e0) {
    }

    @SuppressLint({"UnknownNullness"})
    public void onRemoveStarting(RecyclerView.AbstractC4667e0 abstractC4667e0) {
    }

    @SuppressLint({"UnknownNullness"})
    public void onChangeFinished(RecyclerView.AbstractC4667e0 abstractC4667e0, boolean z14) {
    }

    @SuppressLint({"UnknownNullness"})
    public void onChangeStarting(RecyclerView.AbstractC4667e0 abstractC4667e0, boolean z14) {
    }
}
