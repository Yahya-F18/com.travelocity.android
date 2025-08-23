package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p423m3.C46023c1;

/* compiled from: DefaultItemAnimator.java */
/* renamed from: androidx.recyclerview.widget.g */
/* loaded from: classes12.dex */
public class C4701g extends AbstractC4715u {
    private static final boolean DEBUG = false;
    private static TimeInterpolator sDefaultInterpolator;
    private ArrayList<RecyclerView.AbstractC4667e0> mPendingRemovals = new ArrayList<>();
    private ArrayList<RecyclerView.AbstractC4667e0> mPendingAdditions = new ArrayList<>();
    private ArrayList<j> mPendingMoves = new ArrayList<>();
    private ArrayList<i> mPendingChanges = new ArrayList<>();
    ArrayList<ArrayList<RecyclerView.AbstractC4667e0>> mAdditionsList = new ArrayList<>();
    ArrayList<ArrayList<j>> mMovesList = new ArrayList<>();
    ArrayList<ArrayList<i>> mChangesList = new ArrayList<>();
    ArrayList<RecyclerView.AbstractC4667e0> mAddAnimations = new ArrayList<>();
    ArrayList<RecyclerView.AbstractC4667e0> mMoveAnimations = new ArrayList<>();
    ArrayList<RecyclerView.AbstractC4667e0> mRemoveAnimations = new ArrayList<>();
    ArrayList<RecyclerView.AbstractC4667e0> mChangeAnimations = new ArrayList<>();

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.g$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ ArrayList f25893d;

        public a(ArrayList arrayList) {
            this.f25893d = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f25893d.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                C4701g.this.animateMoveImpl(jVar.f25927a, jVar.f25928b, jVar.f25929c, jVar.f25930d, jVar.f25931e);
            }
            this.f25893d.clear();
            C4701g.this.mMovesList.remove(this.f25893d);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.g$b */
    public class b implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ ArrayList f25895d;

        public b(ArrayList arrayList) {
            this.f25895d = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f25895d.iterator();
            while (it.hasNext()) {
                C4701g.this.animateChangeImpl((i) it.next());
            }
            this.f25895d.clear();
            C4701g.this.mChangesList.remove(this.f25895d);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.g$c */
    public class c implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ ArrayList f25897d;

        public c(ArrayList arrayList) {
            this.f25897d = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f25897d.iterator();
            while (it.hasNext()) {
                C4701g.this.animateAddImpl((RecyclerView.AbstractC4667e0) it.next());
            }
            this.f25897d.clear();
            C4701g.this.mAdditionsList.remove(this.f25897d);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.g$d */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ RecyclerView.AbstractC4667e0 f25899d;

        /* renamed from: e */
        public final /* synthetic */ ViewPropertyAnimator f25900e;

        /* renamed from: f */
        public final /* synthetic */ View f25901f;

        public d(RecyclerView.AbstractC4667e0 abstractC4667e0, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f25899d = abstractC4667e0;
            this.f25900e = viewPropertyAnimator;
            this.f25901f = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25900e.setListener(null);
            this.f25901f.setAlpha(1.0f);
            C4701g.this.dispatchRemoveFinished(this.f25899d);
            C4701g.this.mRemoveAnimations.remove(this.f25899d);
            C4701g.this.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4701g.this.dispatchRemoveStarting(this.f25899d);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.g$e */
    public class e extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ RecyclerView.AbstractC4667e0 f25903d;

        /* renamed from: e */
        public final /* synthetic */ View f25904e;

        /* renamed from: f */
        public final /* synthetic */ ViewPropertyAnimator f25905f;

        public e(RecyclerView.AbstractC4667e0 abstractC4667e0, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f25903d = abstractC4667e0;
            this.f25904e = view;
            this.f25905f = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f25904e.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25905f.setListener(null);
            C4701g.this.dispatchAddFinished(this.f25903d);
            C4701g.this.mAddAnimations.remove(this.f25903d);
            C4701g.this.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4701g.this.dispatchAddStarting(this.f25903d);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.g$f */
    public class f extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ RecyclerView.AbstractC4667e0 f25907d;

        /* renamed from: e */
        public final /* synthetic */ int f25908e;

        /* renamed from: f */
        public final /* synthetic */ View f25909f;

        /* renamed from: g */
        public final /* synthetic */ int f25910g;

        /* renamed from: h */
        public final /* synthetic */ ViewPropertyAnimator f25911h;

        public f(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14, View view, int i15, ViewPropertyAnimator viewPropertyAnimator) {
            this.f25907d = abstractC4667e0;
            this.f25908e = i14;
            this.f25909f = view;
            this.f25910g = i15;
            this.f25911h = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f25908e != 0) {
                this.f25909f.setTranslationX(0.0f);
            }
            if (this.f25910g != 0) {
                this.f25909f.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25911h.setListener(null);
            C4701g.this.dispatchMoveFinished(this.f25907d);
            C4701g.this.mMoveAnimations.remove(this.f25907d);
            C4701g.this.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4701g.this.dispatchMoveStarting(this.f25907d);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.g$g */
    public class g extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ i f25913d;

        /* renamed from: e */
        public final /* synthetic */ ViewPropertyAnimator f25914e;

        /* renamed from: f */
        public final /* synthetic */ View f25915f;

        public g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f25913d = iVar;
            this.f25914e = viewPropertyAnimator;
            this.f25915f = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25914e.setListener(null);
            this.f25915f.setAlpha(1.0f);
            this.f25915f.setTranslationX(0.0f);
            this.f25915f.setTranslationY(0.0f);
            C4701g.this.dispatchChangeFinished(this.f25913d.f25921a, true);
            C4701g.this.mChangeAnimations.remove(this.f25913d.f25921a);
            C4701g.this.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4701g.this.dispatchChangeStarting(this.f25913d.f25921a, true);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.g$h */
    public class h extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ i f25917d;

        /* renamed from: e */
        public final /* synthetic */ ViewPropertyAnimator f25918e;

        /* renamed from: f */
        public final /* synthetic */ View f25919f;

        public h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f25917d = iVar;
            this.f25918e = viewPropertyAnimator;
            this.f25919f = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25918e.setListener(null);
            this.f25919f.setAlpha(1.0f);
            this.f25919f.setTranslationX(0.0f);
            this.f25919f.setTranslationY(0.0f);
            C4701g.this.dispatchChangeFinished(this.f25917d.f25922b, false);
            C4701g.this.mChangeAnimations.remove(this.f25917d.f25922b);
            C4701g.this.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4701g.this.dispatchChangeStarting(this.f25917d.f25922b, false);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.g$j */
    public static class j {

        /* renamed from: a */
        public RecyclerView.AbstractC4667e0 f25927a;

        /* renamed from: b */
        public int f25928b;

        /* renamed from: c */
        public int f25929c;

        /* renamed from: d */
        public int f25930d;

        /* renamed from: e */
        public int f25931e;

        public j(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14, int i15, int i16, int i17) {
            this.f25927a = abstractC4667e0;
            this.f25928b = i14;
            this.f25929c = i15;
            this.f25930d = i16;
            this.f25931e = i17;
        }
    }

    private void animateRemoveImpl(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        View view = abstractC4667e0.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mRemoveAnimations.add(abstractC4667e0);
        viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new d(abstractC4667e0, viewPropertyAnimatorAnimate, view)).start();
    }

    private void endChangeAnimation(List<i> list, RecyclerView.AbstractC4667e0 abstractC4667e0) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (endChangeAnimationIfNecessary(iVar, abstractC4667e0) && iVar.f25921a == null && iVar.f25922b == null) {
                list.remove(iVar);
            }
        }
    }

    private void endChangeAnimationIfNecessary(i iVar) {
        RecyclerView.AbstractC4667e0 abstractC4667e0 = iVar.f25921a;
        if (abstractC4667e0 != null) {
            endChangeAnimationIfNecessary(iVar, abstractC4667e0);
        }
        RecyclerView.AbstractC4667e0 abstractC4667e02 = iVar.f25922b;
        if (abstractC4667e02 != null) {
            endChangeAnimationIfNecessary(iVar, abstractC4667e02);
        }
    }

    private void resetAnimation(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        if (sDefaultInterpolator == null) {
            sDefaultInterpolator = new ValueAnimator().getInterpolator();
        }
        abstractC4667e0.itemView.animate().setInterpolator(sDefaultInterpolator);
        endAnimation(abstractC4667e0);
    }

    @Override // androidx.recyclerview.widget.AbstractC4715u
    @SuppressLint({"UnknownNullness"})
    public boolean animateAdd(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        resetAnimation(abstractC4667e0);
        abstractC4667e0.itemView.setAlpha(0.0f);
        this.mPendingAdditions.add(abstractC4667e0);
        return true;
    }

    public void animateAddImpl(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        View view = abstractC4667e0.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mAddAnimations.add(abstractC4667e0);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(getAddDuration()).setListener(new e(abstractC4667e0, view, viewPropertyAnimatorAnimate)).start();
    }

    @Override // androidx.recyclerview.widget.AbstractC4715u
    @SuppressLint({"UnknownNullness"})
    public boolean animateChange(RecyclerView.AbstractC4667e0 abstractC4667e0, RecyclerView.AbstractC4667e0 abstractC4667e02, int i14, int i15, int i16, int i17) {
        if (abstractC4667e0 == abstractC4667e02) {
            return animateMove(abstractC4667e0, i14, i15, i16, i17);
        }
        float translationX = abstractC4667e0.itemView.getTranslationX();
        float translationY = abstractC4667e0.itemView.getTranslationY();
        float alpha = abstractC4667e0.itemView.getAlpha();
        resetAnimation(abstractC4667e0);
        int i18 = (int) ((i16 - i14) - translationX);
        int i19 = (int) ((i17 - i15) - translationY);
        abstractC4667e0.itemView.setTranslationX(translationX);
        abstractC4667e0.itemView.setTranslationY(translationY);
        abstractC4667e0.itemView.setAlpha(alpha);
        if (abstractC4667e02 != null) {
            resetAnimation(abstractC4667e02);
            abstractC4667e02.itemView.setTranslationX(-i18);
            abstractC4667e02.itemView.setTranslationY(-i19);
            abstractC4667e02.itemView.setAlpha(0.0f);
        }
        this.mPendingChanges.add(new i(abstractC4667e0, abstractC4667e02, i14, i15, i16, i17));
        return true;
    }

    public void animateChangeImpl(i iVar) {
        RecyclerView.AbstractC4667e0 abstractC4667e0 = iVar.f25921a;
        View view = abstractC4667e0 == null ? null : abstractC4667e0.itemView;
        RecyclerView.AbstractC4667e0 abstractC4667e02 = iVar.f25922b;
        View view2 = abstractC4667e02 != null ? abstractC4667e02.itemView : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(getChangeDuration());
            this.mChangeAnimations.add(iVar.f25921a);
            duration.translationX(iVar.f25925e - iVar.f25923c);
            duration.translationY(iVar.f25926f - iVar.f25924d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.mChangeAnimations.add(iVar.f25922b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(getChangeDuration()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC4715u
    @SuppressLint({"UnknownNullness"})
    public boolean animateMove(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14, int i15, int i16, int i17) {
        View view = abstractC4667e0.itemView;
        int translationX = i14 + ((int) view.getTranslationX());
        int translationY = i15 + ((int) abstractC4667e0.itemView.getTranslationY());
        resetAnimation(abstractC4667e0);
        int i18 = i16 - translationX;
        int i19 = i17 - translationY;
        if (i18 == 0 && i19 == 0) {
            dispatchMoveFinished(abstractC4667e0);
            return false;
        }
        if (i18 != 0) {
            view.setTranslationX(-i18);
        }
        if (i19 != 0) {
            view.setTranslationY(-i19);
        }
        this.mPendingMoves.add(new j(abstractC4667e0, translationX, translationY, i16, i17));
        return true;
    }

    public void animateMoveImpl(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14, int i15, int i16, int i17) {
        View view = abstractC4667e0.itemView;
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        if (i18 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i19 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mMoveAnimations.add(abstractC4667e0);
        viewPropertyAnimatorAnimate.setDuration(getMoveDuration()).setListener(new f(abstractC4667e0, i18, view, i19, viewPropertyAnimatorAnimate)).start();
    }

    @Override // androidx.recyclerview.widget.AbstractC4715u
    @SuppressLint({"UnknownNullness"})
    public boolean animateRemove(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        resetAnimation(abstractC4667e0);
        this.mPendingRemovals.add(abstractC4667e0);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public boolean canReuseUpdatedViewHolder(@NonNull RecyclerView.AbstractC4667e0 abstractC4667e0, @NonNull List<Object> list) {
        return !list.isEmpty() || super.canReuseUpdatedViewHolder(abstractC4667e0, list);
    }

    public void cancelAll(List<RecyclerView.AbstractC4667e0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    public void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    @SuppressLint({"UnknownNullness"})
    public void endAnimation(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        View view = abstractC4667e0.itemView;
        view.animate().cancel();
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.mPendingMoves.get(size).f25927a == abstractC4667e0) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(abstractC4667e0);
                this.mPendingMoves.remove(size);
            }
        }
        endChangeAnimation(this.mPendingChanges, abstractC4667e0);
        if (this.mPendingRemovals.remove(abstractC4667e0)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(abstractC4667e0);
        }
        if (this.mPendingAdditions.remove(abstractC4667e0)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(abstractC4667e0);
        }
        for (int size2 = this.mChangesList.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.mChangesList.get(size2);
            endChangeAnimation(arrayList, abstractC4667e0);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size2);
            }
        }
        for (int size3 = this.mMovesList.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.mMovesList.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).f25927a == abstractC4667e0) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(abstractC4667e0);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.mMovesList.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.mAdditionsList.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC4667e0> arrayList3 = this.mAdditionsList.get(size5);
            if (arrayList3.remove(abstractC4667e0)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(abstractC4667e0);
                if (arrayList3.isEmpty()) {
                    this.mAdditionsList.remove(size5);
                }
            }
        }
        this.mRemoveAnimations.remove(abstractC4667e0);
        this.mAddAnimations.remove(abstractC4667e0);
        this.mChangeAnimations.remove(abstractC4667e0);
        this.mMoveAnimations.remove(abstractC4667e0);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public void endAnimations() {
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.mPendingMoves.get(size);
            View view = jVar.f25927a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(jVar.f25927a);
            this.mPendingMoves.remove(size);
        }
        for (int size2 = this.mPendingRemovals.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished(this.mPendingRemovals.get(size2));
            this.mPendingRemovals.remove(size2);
        }
        int size3 = this.mPendingAdditions.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC4667e0 abstractC4667e0 = this.mPendingAdditions.get(size3);
            abstractC4667e0.itemView.setAlpha(1.0f);
            dispatchAddFinished(abstractC4667e0);
            this.mPendingAdditions.remove(size3);
        }
        for (int size4 = this.mPendingChanges.size() - 1; size4 >= 0; size4--) {
            endChangeAnimationIfNecessary(this.mPendingChanges.get(size4));
        }
        this.mPendingChanges.clear();
        if (isRunning()) {
            for (int size5 = this.mMovesList.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.mMovesList.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f25927a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(jVar2.f25927a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.mMovesList.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.mAdditionsList.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC4667e0> arrayList2 = this.mAdditionsList.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC4667e0 abstractC4667e02 = arrayList2.get(size8);
                    abstractC4667e02.itemView.setAlpha(1.0f);
                    dispatchAddFinished(abstractC4667e02);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.mAdditionsList.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.mChangesList.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.mChangesList.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    endChangeAnimationIfNecessary(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.mChangesList.remove(arrayList3);
                    }
                }
            }
            cancelAll(this.mRemoveAnimations);
            cancelAll(this.mMoveAnimations);
            cancelAll(this.mAddAnimations);
            cancelAll(this.mChangeAnimations);
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public boolean isRunning() {
        return (this.mPendingAdditions.isEmpty() && this.mPendingChanges.isEmpty() && this.mPendingMoves.isEmpty() && this.mPendingRemovals.isEmpty() && this.mMoveAnimations.isEmpty() && this.mRemoveAnimations.isEmpty() && this.mAddAnimations.isEmpty() && this.mChangeAnimations.isEmpty() && this.mMovesList.isEmpty() && this.mAdditionsList.isEmpty() && this.mChangesList.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m
    public void runPendingAnimations() {
        boolean zIsEmpty = this.mPendingRemovals.isEmpty();
        boolean zIsEmpty2 = this.mPendingMoves.isEmpty();
        boolean zIsEmpty3 = this.mPendingChanges.isEmpty();
        boolean zIsEmpty4 = this.mPendingAdditions.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.AbstractC4667e0> it = this.mPendingRemovals.iterator();
        while (it.hasNext()) {
            animateRemoveImpl(it.next());
        }
        this.mPendingRemovals.clear();
        if (!zIsEmpty2) {
            ArrayList<j> arrayList = new ArrayList<>();
            arrayList.addAll(this.mPendingMoves);
            this.mMovesList.add(arrayList);
            this.mPendingMoves.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                C46023c1.m145007g0(arrayList.get(0).f25927a.itemView, aVar, getRemoveDuration());
            }
        }
        if (!zIsEmpty3) {
            ArrayList<i> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.mPendingChanges);
            this.mChangesList.add(arrayList2);
            this.mPendingChanges.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                C46023c1.m145007g0(arrayList2.get(0).f25921a.itemView, bVar, getRemoveDuration());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.AbstractC4667e0> arrayList3 = new ArrayList<>();
        arrayList3.addAll(this.mPendingAdditions);
        this.mAdditionsList.add(arrayList3);
        this.mPendingAdditions.clear();
        c cVar = new c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            C46023c1.m145007g0(arrayList3.get(0).itemView, cVar, (!zIsEmpty ? getRemoveDuration() : 0L) + Math.max(!zIsEmpty2 ? getMoveDuration() : 0L, zIsEmpty3 ? 0L : getChangeDuration()));
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: androidx.recyclerview.widget.g$i */
    public static class i {

        /* renamed from: a */
        public RecyclerView.AbstractC4667e0 f25921a;

        /* renamed from: b */
        public RecyclerView.AbstractC4667e0 f25922b;

        /* renamed from: c */
        public int f25923c;

        /* renamed from: d */
        public int f25924d;

        /* renamed from: e */
        public int f25925e;

        /* renamed from: f */
        public int f25926f;

        public i(RecyclerView.AbstractC4667e0 abstractC4667e0, RecyclerView.AbstractC4667e0 abstractC4667e02) {
            this.f25921a = abstractC4667e0;
            this.f25922b = abstractC4667e02;
        }

        @SuppressLint({"UnknownNullness"})
        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f25921a + ", newHolder=" + this.f25922b + ", fromX=" + this.f25923c + ", fromY=" + this.f25924d + ", toX=" + this.f25925e + ", toY=" + this.f25926f + '}';
        }

        public i(RecyclerView.AbstractC4667e0 abstractC4667e0, RecyclerView.AbstractC4667e0 abstractC4667e02, int i14, int i15, int i16, int i17) {
            this(abstractC4667e0, abstractC4667e02);
            this.f25923c = i14;
            this.f25924d = i15;
            this.f25925e = i16;
            this.f25926f = i17;
        }
    }

    private boolean endChangeAnimationIfNecessary(i iVar, RecyclerView.AbstractC4667e0 abstractC4667e0) {
        boolean z14 = false;
        if (iVar.f25922b == abstractC4667e0) {
            iVar.f25922b = null;
        } else {
            if (iVar.f25921a != abstractC4667e0) {
                return false;
            }
            iVar.f25921a = null;
            z14 = true;
        }
        abstractC4667e0.itemView.setAlpha(1.0f);
        abstractC4667e0.itemView.setTranslationX(0.0f);
        abstractC4667e0.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(abstractC4667e0, z14);
        return true;
    }
}
