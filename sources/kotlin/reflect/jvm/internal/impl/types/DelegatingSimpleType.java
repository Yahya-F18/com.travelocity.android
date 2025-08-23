package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpecialTypes.kt */
/* loaded from: classes11.dex */
public abstract class DelegatingSimpleType extends SimpleType {
    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: K0 */
    public List<TypeProjection> mo128790K0() {
        return mo126122V0().mo128790K0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: L0 */
    public TypeAttributes mo128791L0() {
        return mo126122V0().mo128791L0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: M0 */
    public TypeConstructor mo128792M0() {
        return mo126122V0().mo128792M0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* renamed from: N0 */
    public boolean mo126119N0() {
        return mo126122V0().mo126119N0();
    }

    @NotNull
    /* renamed from: V0 */
    public abstract SimpleType mo126122V0();

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: W0 */
    public SimpleType mo129399W0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeMo129471a = kotlinTypeRefiner.mo129471a(mo126122V0());
        Intrinsics.m123813h(kotlinTypeMo129471a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return mo126123X0((SimpleType) kotlinTypeMo129471a);
    }

    @NotNull
    /* renamed from: X0 */
    public abstract DelegatingSimpleType mo126123X0(@NotNull SimpleType simpleType);

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: s */
    public MemberScope mo126073s() {
        return mo126122V0().mo126073s();
    }
}
