package com.google.common.util.concurrent;

import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import nm3.AbstractC55519p0;
import nm3.C55537v0;
import nm3.C55540w0;

/* loaded from: classes10.dex */
public class CycleDetectingLockFactory {

    /* renamed from: a */
    public static final ConcurrentMap<Class<? extends Enum<?>>, Map<? extends Enum<?>, C19192c>> f63367a = new C55540w0().m173110l().m173107i();

    /* renamed from: b */
    public static final C19206n f63368b = new C19206n(CycleDetectingLockFactory.class);

    /* renamed from: c */
    public static final ThreadLocal<ArrayList<C19192c>> f63369c = new C19190a();

    public static final class PotentialDeadlockException extends C19191b {

        /* renamed from: f */
        public final C19191b f63370f;

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb4 = new StringBuilder(message);
            for (Throwable cause = this.f63370f; cause != null; cause = cause.getCause()) {
                sb4.append(", ");
                sb4.append(cause.getMessage());
            }
            return sb4.toString();
        }
    }

    /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$a */
    public class C19190a extends ThreadLocal<ArrayList<C19192c>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<C19192c> initialValue() {
            return C55537v0.m173081k(3);
        }
    }

    /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$b */
    public static class C19191b extends IllegalStateException {

        /* renamed from: d */
        public static final StackTraceElement[] f63371d = new StackTraceElement[0];

        /* renamed from: e */
        public static final AbstractC55519p0<String> f63372e = AbstractC55519p0.m172972F(CycleDetectingLockFactory.class.getName(), C19191b.class.getName(), C19192c.class.getName());
    }

    /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$c */
    public static class C19192c {
    }
}
