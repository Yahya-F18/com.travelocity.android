package ys3;

import pt3.C60986j;

/* compiled from: Exceptions.java */
/* renamed from: ys3.a */
/* loaded from: classes11.dex */
public final class C86095a {
    /* renamed from: a */
    public static RuntimeException m270325a(Throwable th4) {
        throw C60986j.m190459g(th4);
    }

    /* renamed from: b */
    public static void m270326b(Throwable th4) {
        if (th4 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th4);
        }
        if (th4 instanceof ThreadDeath) {
            throw ((ThreadDeath) th4);
        }
        if (th4 instanceof LinkageError) {
            throw ((LinkageError) th4);
        }
    }
}
