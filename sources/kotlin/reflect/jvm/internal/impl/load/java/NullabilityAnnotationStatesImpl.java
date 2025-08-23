package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import org.jetbrains.annotations.NotNull;
import wu3.C80957h;

/* compiled from: JavaNullabilityAnnotationSettings.kt */
/* loaded from: classes11.dex */
public final class NullabilityAnnotationStatesImpl<T> implements NullabilityAnnotationStates<T> {

    /* renamed from: b */
    @NotNull
    public final Map<FqName, T> f161621b;

    /* renamed from: c */
    @NotNull
    public final LockBasedStorageManager f161622c;

    /* renamed from: d */
    @NotNull
    public final MemoizedFunctionToNullable<FqName, T> f161623d;

    /* JADX WARN: Multi-variable type inference failed */
    public NullabilityAnnotationStatesImpl(@NotNull Map<FqName, ? extends T> states) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.f161621b = states;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Java nullability annotation states");
        this.f161622c = lockBasedStorageManager;
        MemoizedFunctionToNullable<FqName, T> memoizedFunctionToNullableMo129357c = lockBasedStorageManager.mo129357c(new C80957h(this));
        Intrinsics.checkNotNullExpressionValue(memoizedFunctionToNullableMo129357c, "createMemoizedFunctionWithNullableValues(...)");
        this.f161623d = memoizedFunctionToNullableMo129357c;
    }

    /* renamed from: c */
    public static final Object m125618c(NullabilityAnnotationStatesImpl nullabilityAnnotationStatesImpl, FqName fqName) {
        Intrinsics.m123812g(fqName);
        return FqNamesUtilKt.m127876a(fqName, nullabilityAnnotationStatesImpl.f161621b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.NullabilityAnnotationStates
    /* renamed from: a */
    public T mo125615a(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this.f161623d.invoke(fqName);
    }
}
