package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.C4697c;
import androidx.recyclerview.widget.C4698d;
import androidx.recyclerview.widget.C4702h;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.AbstractC4667e0;
import java.util.List;

/* compiled from: ListAdapter.java */
/* renamed from: androidx.recyclerview.widget.n */
/* loaded from: classes12.dex */
public abstract class AbstractC4708n<T, VH extends RecyclerView.AbstractC4667e0> extends RecyclerView.AbstractC4670h<VH> {
    final C4698d<T> mDiffer;
    private final C4698d.b<T> mListener;

    /* compiled from: ListAdapter.java */
    /* renamed from: androidx.recyclerview.widget.n$a */
    public class a implements C4698d.b<T> {
        public a() {
        }

        @Override // androidx.recyclerview.widget.C4698d.b
        /* renamed from: a */
        public void mo22472a(@NonNull List<T> list, @NonNull List<T> list2) {
            AbstractC4708n.this.onCurrentListChanged(list, list2);
        }
    }

    public AbstractC4708n(@NonNull C4702h.f<T> fVar) {
        a aVar = new a();
        this.mListener = aVar;
        C4698d<T> c4698d = new C4698d<>(new C4696b(this), new C4697c.a(fVar).m22464a());
        this.mDiffer = c4698d;
        c4698d.m22466a(aVar);
    }

    @NonNull
    public List<T> getCurrentList() {
        return this.mDiffer.m22467b();
    }

    public T getItem(int i14) {
        return this.mDiffer.m22467b().get(i14);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.mDiffer.m22467b().size();
    }

    public void submitList(List<T> list) {
        this.mDiffer.m22470e(list);
    }

    public void submitList(List<T> list, Runnable runnable) {
        this.mDiffer.m22471f(list, runnable);
    }

    public AbstractC4708n(@NonNull C4697c<T> c4697c) {
        a aVar = new a();
        this.mListener = aVar;
        C4698d<T> c4698d = new C4698d<>(new C4696b(this), c4697c);
        this.mDiffer = c4698d;
        c4698d.m22466a(aVar);
    }

    public void onCurrentListChanged(@NonNull List<T> list, @NonNull List<T> list2) {
    }
}
