package ls3;

/* compiled from: Exceptions.java */
/* renamed from: ls3.a */
/* loaded from: classes11.dex */
public final class C45148a {
    /* renamed from: a */
    public static void m142528a(Throwable th4) {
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
