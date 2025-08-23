package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.Collection;
import java.util.List;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import org.jetbrains.annotations.NotNull;

/* compiled from: CapturedTypeConstructor.kt */
/* loaded from: classes11.dex */
public final class CapturedTypeConstructorImpl implements CapturedTypeConstructor {

    /* renamed from: a */
    @NotNull
    public final TypeProjection f163316a;

    /* renamed from: b */
    public NewCapturedTypeConstructor f163317b;

    public CapturedTypeConstructorImpl(@NotNull TypeProjection projection) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.f163316a = projection;
        getProjection().mo129576c();
        Variance variance = Variance.f163859h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: c */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo124677c() {
        return (ClassifierDescriptor) m128796e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: d */
    public boolean mo124678d() {
        return false;
    }

    /* renamed from: e */
    public Void m128796e() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: f */
    public Collection<KotlinType> mo125053f() {
        KotlinType type = getProjection().mo129576c() == Variance.f163861j ? getProjection().getType() : mo125054q().m124556I();
        Intrinsics.m123812g(type);
        return C41062e.m123518e(type);
    }

    /* renamed from: g */
    public final NewCapturedTypeConstructor m128797g() {
        return this.f163317b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    public List<TypeParameterDescriptor> getParameters() {
        return C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor
    @NotNull
    public TypeProjection getProjection() {
        return this.f163316a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructorImpl mo125051a(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo129574a = getProjection().mo129574a(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(typeProjectionMo129574a, "refine(...)");
        return new CapturedTypeConstructorImpl(typeProjectionMo129574a);
    }

    /* renamed from: i */
    public final void m128799i(NewCapturedTypeConstructor newCapturedTypeConstructor) {
        this.f163317b = newCapturedTypeConstructor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: q */
    public KotlinBuiltIns mo125054q() {
        KotlinBuiltIns kotlinBuiltInsMo125054q = getProjection().getType().mo128792M0().mo125054q();
        Intrinsics.checkNotNullExpressionValue(kotlinBuiltInsMo125054q, "getBuiltIns(...)");
        return kotlinBuiltInsMo125054q;
    }

    @NotNull
    public String toString() {
        return "CapturedTypeConstructor(" + getProjection() + ')';
    }
}
