package gm3;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.m */
/* loaded from: classes10.dex */
public final class C30380m extends AbstractRunnableC30377j {

    /* renamed from: e */
    public final /* synthetic */ AbstractRunnableC30377j f113650e;

    /* renamed from: f */
    public final /* synthetic */ C30387t f113651f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C30380m(C30387t c30387t, TaskCompletionSource taskCompletionSource, AbstractRunnableC30377j abstractRunnableC30377j) {
        super(taskCompletionSource);
        this.f113651f = c30387t;
        this.f113650e = abstractRunnableC30377j;
    }

    @Override // gm3.AbstractRunnableC30377j
    /* renamed from: a */
    public final void mo52214a() {
        C30387t.m90754m(this.f113651f, this.f113650e);
    }
}
