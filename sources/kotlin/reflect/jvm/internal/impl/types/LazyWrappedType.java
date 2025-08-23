package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import ov3.C58433p;

/* compiled from: SpecialTypes.kt */
/* loaded from: classes11.dex */
public final class LazyWrappedType extends WrappedType {

    /* renamed from: e */
    @NotNull
    public final StorageManager f163783e;

    /* renamed from: f */
    @NotNull
    public final Function0<KotlinType> f163784f;

    /* renamed from: g */
    @NotNull
    public final NotNullLazyValue<KotlinType> f163785g;

    /* JADX WARN: Multi-variable type inference failed */
    public LazyWrappedType(@NotNull StorageManager storageManager, @NotNull Function0<? extends KotlinType> computation) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(computation, "computation");
        this.f163783e = storageManager;
        this.f163784f = computation;
        this.f163785g = storageManager.mo129359e(computation);
    }

    /* renamed from: U0 */
    public static final KotlinType m129556U0(KotlinTypeRefiner kotlinTypeRefiner, LazyWrappedType lazyWrappedType) {
        return kotlinTypeRefiner.mo129471a(lazyWrappedType.f163784f.invoke());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.WrappedType
    @NotNull
    /* renamed from: Q0 */
    public KotlinType mo129557Q0() {
        return this.f163785g.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.WrappedType
    /* renamed from: R0 */
    public boolean mo129558R0() {
        return this.f163785g.m129395c();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public LazyWrappedType mo129399W0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new LazyWrappedType(this.f163783e, new C58433p(kotlinTypeRefiner, this));
    }
}
