package androidx.viewpager2.adapter;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import p423m3.C46023c1;

/* compiled from: FragmentViewHolder.java */
/* renamed from: androidx.viewpager2.adapter.b */
/* loaded from: classes12.dex */
public final class C4848b extends RecyclerView.AbstractC4667e0 {
    public C4848b(@NonNull FrameLayout frameLayout) {
        super(frameLayout);
    }

    @NonNull
    /* renamed from: a */
    public static C4848b m23181a(@NonNull ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(C46023c1.m145014k());
        frameLayout.setSaveEnabled(false);
        return new C4848b(frameLayout);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout m23182b() {
        return (FrameLayout) this.itemView;
    }
}
