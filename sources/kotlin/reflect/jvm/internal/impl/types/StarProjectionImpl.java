package kotlin.reflect.jvm.internal.impl.types;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import ov3.C58437t;

/* compiled from: StarProjectionImpl.kt */
/* loaded from: classes11.dex */
public final class StarProjectionImpl extends TypeProjectionBase {

    /* renamed from: a */
    @NotNull
    public final TypeParameterDescriptor f163789a;

    /* renamed from: b */
    @NotNull
    public final Lazy f163790b;

    public StarProjectionImpl(@NotNull TypeParameterDescriptor typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        this.f163789a = typeParameter;
        this.f163790b = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C58437t(this));
    }

    /* renamed from: d */
    public static final KotlinType m129577d(StarProjectionImpl starProjectionImpl) {
        return StarProjectionImplKt.m129581b(starProjectionImpl.f163789a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeProjection
    @NotNull
    /* renamed from: a */
    public TypeProjection mo129574a(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeProjection
    /* renamed from: b */
    public boolean mo129575b() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeProjection
    @NotNull
    /* renamed from: c */
    public Variance mo129576c() {
        return Variance.f163861j;
    }

    /* renamed from: f */
    public final KotlinType m129579f() {
        return (KotlinType) this.f163790b.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeProjection
    @NotNull
    public KotlinType getType() {
        return m129579f();
    }
}
