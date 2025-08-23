package ho3;

import com.google.android.gms.tasks.TaskCompletionSource;
import jo3.AbstractC37722d;

/* compiled from: GetAuthTokenListener.java */
/* renamed from: ho3.i */
/* loaded from: classes10.dex */
public class C32560i implements InterfaceC32564m {

    /* renamed from: a */
    public final C32565n f122377a;

    /* renamed from: b */
    public final TaskCompletionSource<AbstractC32562k> f122378b;

    public C32560i(C32565n c32565n, TaskCompletionSource<AbstractC32562k> taskCompletionSource) {
        this.f122377a = c32565n;
        this.f122378b = taskCompletionSource;
    }

    @Override // ho3.InterfaceC32564m
    /* renamed from: a */
    public boolean mo96409a(Exception exc) {
        this.f122378b.trySetException(exc);
        return true;
    }

    @Override // ho3.InterfaceC32564m
    /* renamed from: b */
    public boolean mo96410b(AbstractC37722d abstractC37722d) {
        if (!abstractC37722d.m112915k() || this.f122377a.m96422f(abstractC37722d)) {
            return false;
        }
        this.f122378b.setResult(AbstractC32562k.m96411a().mo96404b(abstractC37722d.mo112882b()).mo96406d(abstractC37722d.mo112883c()).mo96405c(abstractC37722d.mo112888h()).mo96403a());
        return true;
    }
}
