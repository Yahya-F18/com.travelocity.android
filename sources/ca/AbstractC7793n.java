package ca;

import java.util.Arrays;
import java.util.List;
import p341ja.C36308a;

/* compiled from: BaseAnimatableValue.java */
/* renamed from: ca.n */
/* loaded from: classes12.dex */
public abstract class AbstractC7793n<V, O> implements InterfaceC7792m<V, O> {

    /* renamed from: a */
    public final List<C36308a<V>> f39953a;

    public AbstractC7793n(List<C36308a<V>> list) {
        this.f39953a = list;
    }

    @Override // ca.InterfaceC7792m
    /* renamed from: h */
    public boolean mo32147h() {
        return this.f39953a.isEmpty() || (this.f39953a.size() == 1 && this.f39953a.get(0).m108592i());
    }

    @Override // ca.InterfaceC7792m
    /* renamed from: j */
    public List<C36308a<V>> mo32149j() {
        return this.f39953a;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        if (!this.f39953a.isEmpty()) {
            sb4.append("values=");
            sb4.append(Arrays.toString(this.f39953a.toArray()));
        }
        return sb4.toString();
    }
}
