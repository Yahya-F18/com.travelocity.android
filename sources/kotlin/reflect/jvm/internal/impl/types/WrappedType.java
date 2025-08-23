package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinType.kt */
/* loaded from: classes11.dex */
public abstract class WrappedType extends KotlinType {
    public WrappedType() {
        super(null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: K0 */
    public List<TypeProjection> mo128790K0() {
        return mo129557Q0().mo128790K0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: L0 */
    public TypeAttributes mo128791L0() {
        return mo129557Q0().mo128791L0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: M0 */
    public TypeConstructor mo128792M0() {
        return mo129557Q0().mo128792M0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* renamed from: N0 */
    public boolean mo126119N0() {
        return mo129557Q0().mo126119N0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: P0 */
    public final UnwrappedType mo129532P0() {
        KotlinType kotlinTypeMo129557Q0 = mo129557Q0();
        while (kotlinTypeMo129557Q0 instanceof WrappedType) {
            kotlinTypeMo129557Q0 = ((WrappedType) kotlinTypeMo129557Q0).mo129557Q0();
        }
        Intrinsics.m123813h(kotlinTypeMo129557Q0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (UnwrappedType) kotlinTypeMo129557Q0;
    }

    @NotNull
    /* renamed from: Q0 */
    public abstract KotlinType mo129557Q0();

    /* renamed from: R0 */
    public boolean mo129558R0() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: s */
    public MemberScope mo126073s() {
        return mo129557Q0().mo126073s();
    }

    @NotNull
    public String toString() {
        return mo129558R0() ? mo129557Q0().toString() : "<Not computed yet>";
    }
}
