package androidx.room;

import android.annotation.SuppressLint;
import java.util.concurrent.Callable;
import js3.AbstractC37965e;
import js3.InterfaceC37966f;
import js3.InterfaceC37968h;

/* compiled from: RxRoom.java */
@SuppressLint({"PrivateConstructorForUtilityClass"})
/* renamed from: androidx.room.e0 */
/* loaded from: classes12.dex */
public class C4731e0 {

    /* renamed from: a */
    public static final Object f26119a = new Object();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: RxRoom.java */
    /* renamed from: androidx.room.e0$a */
    public class a<T> implements InterfaceC37968h<T> {

        /* renamed from: a */
        public final /* synthetic */ Callable f26120a;

        public a(Callable callable) {
            this.f26120a = callable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // js3.InterfaceC37968h
        /* renamed from: a */
        public void mo22717a(InterfaceC37966f<T> interfaceC37966f) throws Exception {
            try {
                interfaceC37966f.onSuccess(this.f26120a.call());
            } catch (EmptyResultSetException e14) {
                interfaceC37966f.mo113805a(e14);
            }
        }
    }

    /* renamed from: a */
    public static <T> AbstractC37965e<T> m22716a(Callable<? extends T> callable) {
        return AbstractC37965e.m113800b(new a(callable));
    }
}
