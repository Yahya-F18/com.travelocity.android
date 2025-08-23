package androidx.view;

import androidx.annotation.NonNull;
import androidx.view.AbstractC4126q;
import androidx.view.C4084d;
import java.lang.reflect.InvocationTargetException;

/* compiled from: ReflectiveGenericLifecycleObserver.java */
@Deprecated
/* renamed from: androidx.lifecycle.o0 */
/* loaded from: classes.dex */
public class C4122o0 implements InterfaceC4139u {

    /* renamed from: d */
    public final Object f22578d;

    /* renamed from: e */
    public final C4084d.a f22579e;

    public C4122o0(Object obj) {
        this.f22578d = obj;
        this.f22579e = C4084d.f22462c.m18648c(obj.getClass());
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f22579e.m18652a(interfaceC4149x, aVar, this.f22578d);
    }
}
