package com.quantummetric.instrument.internal;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.quantummetric.instrument.internal.by */
/* loaded from: classes11.dex */
public final class C19957by extends C19958bz {

    /* renamed from: p */
    public int f67069p;

    /* renamed from: q */
    public int f67070q;

    /* renamed from: r */
    public int f67071r;

    /* renamed from: s */
    public Set<Integer> f67072s;

    public C19957by(View view) {
        super(view);
        this.f67072s = new HashSet();
    }

    @Override // com.quantummetric.instrument.internal.C19958bz
    /* renamed from: a */
    public final void mo56563a(int i14, int i15) {
        int childAdapterPosition;
        if (!this.f67078v || this.f67082z) {
            try {
                if (C20029j.m57328a(this.f67122E.get())) {
                    RecyclerView recyclerView = (RecyclerView) this.f67122E.get();
                    if (recyclerView.getAdapter() != null) {
                        this.f67069p = recyclerView.getAdapter().getItemCount();
                    }
                    if (recyclerView.getChildCount() > 1) {
                        RecyclerView.AbstractC4678p layoutManager = recyclerView.getLayoutManager();
                        if (layoutManager instanceof LinearLayoutManager) {
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                            this.f67070q = linearLayoutManager.findFirstVisibleItemPosition();
                            childAdapterPosition = linearLayoutManager.findLastVisibleItemPosition();
                        } else {
                            View childAt = recyclerView.getChildAt(0);
                            View childAt2 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                            if (childAt != null && childAt2 != null) {
                                this.f67070q = recyclerView.getChildAdapterPosition(childAt);
                                childAdapterPosition = recyclerView.getChildAdapterPosition(childAt2);
                            }
                        }
                        this.f67071r = childAdapterPosition;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        if (!this.f67078v && (i14 != 0 || i15 != 0)) {
            this.f67078v = true;
            this.f67072s.clear();
        }
        super.mo56563a(i14, i15);
    }
}
