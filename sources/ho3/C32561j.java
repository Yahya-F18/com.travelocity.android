package ho3;

import com.google.android.gms.tasks.TaskCompletionSource;
import jo3.AbstractC37722d;

/* compiled from: GetIdListener.java */
/* renamed from: ho3.j */
/* loaded from: classes10.dex */
public class C32561j implements InterfaceC32564m {

    /* renamed from: a */
    public final TaskCompletionSource<String> f122379a;

    public C32561j(TaskCompletionSource<String> taskCompletionSource) {
        this.f122379a = taskCompletionSource;
    }

    @Override // ho3.InterfaceC32564m
    /* renamed from: a */
    public boolean mo96409a(Exception exc) {
        return false;
    }

    @Override // ho3.InterfaceC32564m
    /* renamed from: b */
    public boolean mo96410b(AbstractC37722d abstractC37722d) {
        if (!abstractC37722d.m112916l() && !abstractC37722d.m112915k() && !abstractC37722d.m112913i()) {
            return false;
        }
        this.f122379a.trySetResult(abstractC37722d.mo112884d());
        return true;
    }
}
