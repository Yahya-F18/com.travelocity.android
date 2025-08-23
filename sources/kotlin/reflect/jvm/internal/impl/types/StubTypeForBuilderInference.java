package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.model.StubTypeMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: StubTypes.kt */
/* loaded from: classes11.dex */
public final class StubTypeForBuilderInference extends AbstractStubType implements StubTypeMarker {

    /* renamed from: i */
    @NotNull
    public final TypeConstructor f163792i;

    /* renamed from: j */
    @NotNull
    public final MemberScope f163793j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StubTypeForBuilderInference(@NotNull NewTypeVariableConstructor originalTypeVariable, boolean z14, @NotNull TypeConstructor constructor) {
        super(originalTypeVariable, z14);
        Intrinsics.checkNotNullParameter(originalTypeVariable, "originalTypeVariable");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        this.f163792i = constructor;
        this.f163793j = originalTypeVariable.mo125054q().m124574i().mo126073s();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: M0 */
    public TypeConstructor mo128792M0() {
        return this.f163792i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractStubType
    @NotNull
    /* renamed from: W0 */
    public AbstractStubType mo129416W0(boolean z14) {
        return new StubTypeForBuilderInference(m129415V0(), z14, mo128792M0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractStubType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: s */
    public MemberScope mo126073s() {
        return this.f163793j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Stub (BI): ");
        sb4.append(m129415V0());
        sb4.append(mo126119N0() ? "?" : "");
        return sb4.toString();
    }
}
