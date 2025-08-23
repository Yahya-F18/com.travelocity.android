package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: AdapterListUpdateCallback.java */
/* renamed from: androidx.recyclerview.widget.b */
/* loaded from: classes12.dex */
public final class C4696b implements InterfaceC4709o {

    /* renamed from: a */
    @NonNull
    public final RecyclerView.AbstractC4670h f25855a;

    public C4696b(@NonNull RecyclerView.AbstractC4670h abstractC4670h) {
        this.f25855a = abstractC4670h;
    }

    @Override // androidx.recyclerview.widget.InterfaceC4709o
    /* renamed from: a */
    public void mo22457a(int i14, int i15) {
        this.f25855a.notifyItemRangeInserted(i14, i15);
    }

    @Override // androidx.recyclerview.widget.InterfaceC4709o
    /* renamed from: b */
    public void mo22458b(int i14, int i15) {
        this.f25855a.notifyItemRangeRemoved(i14, i15);
    }

    @Override // androidx.recyclerview.widget.InterfaceC4709o
    @SuppressLint({"UnknownNullness"})
    /* renamed from: c */
    public void mo22459c(int i14, int i15, Object obj) {
        this.f25855a.notifyItemRangeChanged(i14, i15, obj);
    }

    @Override // androidx.recyclerview.widget.InterfaceC4709o
    /* renamed from: d */
    public void mo22460d(int i14, int i15) {
        this.f25855a.notifyItemMoved(i14, i15);
    }
}
