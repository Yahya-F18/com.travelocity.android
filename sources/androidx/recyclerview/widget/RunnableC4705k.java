package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import p308i3.C33558p;

/* compiled from: GapWorker.java */
/* renamed from: androidx.recyclerview.widget.k */
/* loaded from: classes12.dex */
public final class RunnableC4705k implements Runnable {

    /* renamed from: h */
    public static final ThreadLocal<RunnableC4705k> f25993h = new ThreadLocal<>();

    /* renamed from: i */
    public static Comparator<c> f25994i = new a();

    /* renamed from: e */
    public long f25996e;

    /* renamed from: f */
    public long f25997f;

    /* renamed from: d */
    public ArrayList<RecyclerView> f25995d = new ArrayList<>();

    /* renamed from: g */
    public ArrayList<c> f25998g = new ArrayList<>();

    /* compiled from: GapWorker.java */
    /* renamed from: androidx.recyclerview.widget.k$a */
    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f26006d;
            if ((recyclerView == null) != (cVar2.f26006d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z14 = cVar.f26003a;
            if (z14 != cVar2.f26003a) {
                return z14 ? -1 : 1;
            }
            int i14 = cVar2.f26004b - cVar.f26004b;
            if (i14 != 0) {
                return i14;
            }
            int i15 = cVar.f26005c - cVar2.f26005c;
            if (i15 != 0) {
                return i15;
            }
            return 0;
        }
    }

    /* compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    /* renamed from: androidx.recyclerview.widget.k$b */
    public static class b implements RecyclerView.AbstractC4678p.c {

        /* renamed from: a */
        public int f25999a;

        /* renamed from: b */
        public int f26000b;

        /* renamed from: c */
        public int[] f26001c;

        /* renamed from: d */
        public int f26002d;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p.c
        /* renamed from: a */
        public void mo22260a(int i14, int i15) {
            if (i14 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i15 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i16 = this.f26002d;
            int i17 = i16 * 2;
            int[] iArr = this.f26001c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f26001c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i17 >= iArr.length) {
                int[] iArr3 = new int[i16 * 4];
                this.f26001c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f26001c;
            iArr4[i17] = i14;
            iArr4[i17 + 1] = i15;
            this.f26002d++;
        }

        /* renamed from: b */
        public void m22557b() {
            int[] iArr = this.f26001c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f26002d = 0;
        }

        /* renamed from: c */
        public void m22558c(RecyclerView recyclerView, boolean z14) {
            this.f26002d = 0;
            int[] iArr = this.f26001c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC4678p abstractC4678p = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || abstractC4678p == null || !abstractC4678p.isItemPrefetchEnabled()) {
                return;
            }
            if (z14) {
                if (!recyclerView.mAdapterHelper.m22445p()) {
                    abstractC4678p.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                abstractC4678p.collectAdjacentPrefetchPositions(this.f25999a, this.f26000b, recyclerView.mState, this);
            }
            int i14 = this.f26002d;
            if (i14 > abstractC4678p.mPrefetchMaxCountObserved) {
                abstractC4678p.mPrefetchMaxCountObserved = i14;
                abstractC4678p.mPrefetchMaxObservedInInitialPrefetch = z14;
                recyclerView.mRecycler.m22296P();
            }
        }

        /* renamed from: d */
        public boolean m22559d(int i14) {
            if (this.f26001c != null) {
                int i15 = this.f26002d * 2;
                for (int i16 = 0; i16 < i15; i16 += 2) {
                    if (this.f26001c[i16] == i14) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: e */
        public void m22560e(int i14, int i15) {
            this.f25999a = i14;
            this.f26000b = i15;
        }
    }

    /* compiled from: GapWorker.java */
    /* renamed from: androidx.recyclerview.widget.k$c */
    public static class c {

        /* renamed from: a */
        public boolean f26003a;

        /* renamed from: b */
        public int f26004b;

        /* renamed from: c */
        public int f26005c;

        /* renamed from: d */
        public RecyclerView f26006d;

        /* renamed from: e */
        public int f26007e;

        /* renamed from: a */
        public void m22561a() {
            this.f26003a = false;
            this.f26004b = 0;
            this.f26005c = 0;
            this.f26006d = null;
            this.f26007e = 0;
        }
    }

    /* renamed from: e */
    public static boolean m22546e(RecyclerView recyclerView, int i14) {
        int iM22483j = recyclerView.mChildHelper.m22483j();
        for (int i15 = 0; i15 < iM22483j; i15++) {
            RecyclerView.AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.m22482i(i15));
            if (childViewHolderInt.mPosition == i14 && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m22547a(RecyclerView recyclerView) {
        if (RecyclerView.sDebugAssertionsEnabled && this.f25995d.contains(recyclerView)) {
            throw new IllegalStateException("RecyclerView already present in worker list!");
        }
        this.f25995d.add(recyclerView);
    }

    /* renamed from: b */
    public final void m22548b() {
        c cVar;
        int size = this.f25995d.size();
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            RecyclerView recyclerView = this.f25995d.get(i15);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.m22558c(recyclerView, false);
                i14 += recyclerView.mPrefetchRegistry.f26002d;
            }
        }
        this.f25998g.ensureCapacity(i14);
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            RecyclerView recyclerView2 = this.f25995d.get(i17);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.mPrefetchRegistry;
                int iAbs = Math.abs(bVar.f25999a) + Math.abs(bVar.f26000b);
                for (int i18 = 0; i18 < bVar.f26002d * 2; i18 += 2) {
                    if (i16 >= this.f25998g.size()) {
                        cVar = new c();
                        this.f25998g.add(cVar);
                    } else {
                        cVar = this.f25998g.get(i16);
                    }
                    int[] iArr = bVar.f26001c;
                    int i19 = iArr[i18 + 1];
                    cVar.f26003a = i19 <= iAbs;
                    cVar.f26004b = iAbs;
                    cVar.f26005c = i19;
                    cVar.f26006d = recyclerView2;
                    cVar.f26007e = iArr[i18];
                    i16++;
                }
            }
        }
        Collections.sort(this.f25998g, f25994i);
    }

    /* renamed from: c */
    public final void m22549c(c cVar, long j14) {
        RecyclerView.AbstractC4667e0 abstractC4667e0M22554i = m22554i(cVar.f26006d, cVar.f26007e, cVar.f26003a ? Long.MAX_VALUE : j14);
        if (abstractC4667e0M22554i == null || abstractC4667e0M22554i.mNestedRecyclerView == null || !abstractC4667e0M22554i.isBound() || abstractC4667e0M22554i.isInvalid()) {
            return;
        }
        m22553h(abstractC4667e0M22554i.mNestedRecyclerView.get(), j14);
    }

    /* renamed from: d */
    public final void m22550d(long j14) {
        for (int i14 = 0; i14 < this.f25998g.size(); i14++) {
            c cVar = this.f25998g.get(i14);
            if (cVar.f26006d == null) {
                return;
            }
            m22549c(cVar, j14);
            cVar.m22561a();
        }
    }

    /* renamed from: f */
    public void m22551f(RecyclerView recyclerView, int i14, int i15) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.f25995d.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f25996e == 0) {
                this.f25996e = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        recyclerView.mPrefetchRegistry.m22560e(i14, i15);
    }

    /* renamed from: g */
    public void m22552g(long j14) {
        m22548b();
        m22550d(j14);
    }

    /* renamed from: h */
    public final void m22553h(RecyclerView recyclerView, long j14) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.m22483j() != 0) {
            recyclerView.removeAndRecycleViews();
        }
        b bVar = recyclerView.mPrefetchRegistry;
        bVar.m22558c(recyclerView, true);
        if (bVar.f26002d != 0) {
            try {
                C33558p.m99682a("RV Nested Prefetch");
                recyclerView.mState.m22203f(recyclerView.mAdapter);
                for (int i14 = 0; i14 < bVar.f26002d * 2; i14 += 2) {
                    m22554i(recyclerView, bVar.f26001c[i14], j14);
                }
            } finally {
                C33558p.m99683b();
            }
        }
    }

    /* renamed from: i */
    public final RecyclerView.AbstractC4667e0 m22554i(RecyclerView recyclerView, int i14, long j14) {
        if (m22546e(recyclerView, i14)) {
            return null;
        }
        RecyclerView.C4685w c4685w = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.AbstractC4667e0 abstractC4667e0M22294N = c4685w.m22294N(i14, false, j14);
            if (abstractC4667e0M22294N != null) {
                if (!abstractC4667e0M22294N.isBound() || abstractC4667e0M22294N.isInvalid()) {
                    c4685w.m22299a(abstractC4667e0M22294N, false);
                } else {
                    c4685w.m22287G(abstractC4667e0M22294N.itemView);
                }
            }
            recyclerView.onExitLayoutOrScroll(false);
            return abstractC4667e0M22294N;
        } catch (Throwable th4) {
            recyclerView.onExitLayoutOrScroll(false);
            throw th4;
        }
    }

    /* renamed from: j */
    public void m22555j(RecyclerView recyclerView) {
        boolean zRemove = this.f25995d.remove(recyclerView);
        if (RecyclerView.sDebugAssertionsEnabled && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C33558p.m99682a("RV Prefetch");
            if (!this.f25995d.isEmpty()) {
                int size = this.f25995d.size();
                long jMax = 0;
                for (int i14 = 0; i14 < size; i14++) {
                    RecyclerView recyclerView = this.f25995d.get(i14);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m22552g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f25997f);
                }
            }
        } finally {
            this.f25996e = 0L;
            C33558p.m99683b();
        }
    }
}
