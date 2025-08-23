package p608t2;

import java.util.ArrayList;
import java.util.Collections;
import p608t2.C71366e;
import p629u2.InterfaceC74668e;
import p660v2.C77131e;
import p660v2.C77136j;

/* compiled from: HelperReference.java */
/* renamed from: t2.c */
/* loaded from: classes.dex */
public class C71364c extends C71362a implements InterfaceC74668e {

    /* renamed from: j0 */
    public final C71366e f285953j0;

    /* renamed from: k0 */
    public final C71366e.e f285954k0;

    /* renamed from: l0 */
    public ArrayList<Object> f285955l0;

    /* renamed from: m0 */
    public C77136j f285956m0;

    public C71364c(C71366e c71366e, C71366e.e eVar) {
        super(c71366e);
        this.f285955l0 = new ArrayList<>();
        this.f285953j0 = c71366e;
        this.f285954k0 = eVar;
    }

    @Override // p608t2.C71362a, p608t2.InterfaceC71365d
    /* renamed from: a */
    public C77131e mo223168a() {
        return mo223230r0();
    }

    /* renamed from: q0 */
    public C71364c m223229q0(Object... objArr) {
        Collections.addAll(this.f285955l0, objArr);
        return this;
    }

    /* renamed from: r0 */
    public C77136j mo223230r0() {
        return this.f285956m0;
    }

    @Override // p608t2.C71362a, p608t2.InterfaceC71365d
    public void apply() {
    }
}
