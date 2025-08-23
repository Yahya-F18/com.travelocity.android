package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinType.kt */
/* loaded from: classes11.dex */
public abstract class FlexibleType extends UnwrappedType implements FlexibleTypeMarker {

    /* renamed from: e */
    @NotNull
    public final SimpleType f163763e;

    /* renamed from: f */
    @NotNull
    public final SimpleType f163764f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexibleType(@NotNull SimpleType lowerBound, @NotNull SimpleType upperBound) {
        super(null);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        this.f163763e = lowerBound;
        this.f163764f = upperBound;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: K0 */
    public List<TypeProjection> mo128790K0() {
        return mo126068T0().mo128790K0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: L0 */
    public TypeAttributes mo128791L0() {
        return mo126068T0().mo128791L0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: M0 */
    public TypeConstructor mo128792M0() {
        return mo126068T0().mo128792M0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* renamed from: N0 */
    public boolean mo126119N0() {
        return mo126068T0().mo126119N0();
    }

    @NotNull
    /* renamed from: T0 */
    public abstract SimpleType mo126068T0();

    @NotNull
    /* renamed from: U0 */
    public final SimpleType m129505U0() {
        return this.f163763e;
    }

    @NotNull
    /* renamed from: V0 */
    public final SimpleType m129506V0() {
        return this.f163764f;
    }

    @NotNull
    /* renamed from: W0 */
    public abstract String mo126069W0(@NotNull DescriptorRenderer descriptorRenderer, @NotNull DescriptorRendererOptions descriptorRendererOptions);

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    @NotNull
    /* renamed from: s */
    public MemberScope mo126073s() {
        return mo126068T0().mo126073s();
    }

    @NotNull
    public String toString() {
        return DescriptorRenderer.f163162k.mo128294W(this);
    }
}
