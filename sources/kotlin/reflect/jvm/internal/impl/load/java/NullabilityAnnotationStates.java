package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.C41077t;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaNullabilityAnnotationSettings.kt */
/* loaded from: classes11.dex */
public interface NullabilityAnnotationStates<T> {

    /* renamed from: a */
    @NotNull
    public static final Companion f161618a = Companion.f161619a;

    /* compiled from: JavaNullabilityAnnotationSettings.kt */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f161619a = new Companion();

        /* renamed from: b */
        @NotNull
        public static final NullabilityAnnotationStates f161620b = new NullabilityAnnotationStatesImpl(C41077t.m123590j());

        private Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final NullabilityAnnotationStates m125616a() {
            return f161620b;
        }
    }

    /* renamed from: a */
    T mo125615a(@NotNull FqName fqName);
}
