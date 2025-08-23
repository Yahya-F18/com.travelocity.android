package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScope;
import kotlin.reflect.jvm.internal.impl.types.error.ThrowingScope;
import org.jetbrains.annotations.NotNull;
import ov3.C58434q;
import ov3.C58435r;
import ov3.C58436s;

/* compiled from: KotlinTypeFactory.kt */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.a */
/* loaded from: classes11.dex */
public final class C41327a extends SimpleType {

    /* renamed from: e */
    @NotNull
    public final TypeConstructor f163868e;

    /* renamed from: f */
    @NotNull
    public final List<TypeProjection> f163869f;

    /* renamed from: g */
    public final boolean f163870g;

    /* renamed from: h */
    @NotNull
    public final MemberScope f163871h;

    /* renamed from: i */
    @NotNull
    public final Function1<KotlinTypeRefiner, SimpleType> f163872i;

    /* JADX WARN: Multi-variable type inference failed */
    public C41327a(@NotNull TypeConstructor constructor, @NotNull List<? extends TypeProjection> arguments, boolean z14, @NotNull MemberScope memberScope, @NotNull Function1<? super KotlinTypeRefiner, ? extends SimpleType> refinedTypeFactory) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(refinedTypeFactory, "refinedTypeFactory");
        this.f163868e = constructor;
        this.f163869f = arguments;
        this.f163870g = z14;
        this.f163871h = memberScope;
        this.f163872i = refinedTypeFactory;
        if (!(mo126073s() instanceof ErrorScope) || (mo126073s() instanceof ThrowingScope)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + mo126073s() + '\n' + mo128792M0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: K0 */
    public List<TypeProjection> mo128790K0() {
        return this.f163869f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: L0 */
    public TypeAttributes mo128791L0() {
        return TypeAttributes.f163804e.m129618j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: M0 */
    public TypeConstructor mo128792M0() {
        return this.f163868e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* renamed from: N0 */
    public boolean mo126119N0() {
        return this.f163870g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: T0 */
    public SimpleType mo126120T0(boolean z14) {
        return z14 == mo126119N0() ? this : z14 ? new C58435r(this) : new C58434q(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: U0 */
    public SimpleType mo126067S0(@NotNull TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new C58436s(this, newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public SimpleType mo129399W0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        SimpleType simpleTypeInvoke = this.f163872i.invoke(kotlinTypeRefiner);
        return simpleTypeInvoke == null ? this : simpleTypeInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: s */
    public MemberScope mo126073s() {
        return this.f163871h;
    }
}
