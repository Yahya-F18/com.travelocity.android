package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyJavaTypeParameterDescriptor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class LazyJavaTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {

    /* renamed from: n */
    @NotNull
    public final LazyJavaResolverContext f161853n;

    /* renamed from: o */
    @NotNull
    public final JavaTypeParameter f161854o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaTypeParameterDescriptor(@NotNull LazyJavaResolverContext c14, @NotNull JavaTypeParameter javaTypeParameter, int i14, @NotNull DeclarationDescriptor containingDeclaration) {
        super(c14.m125791e(), containingDeclaration, new LazyJavaAnnotations(c14, javaTypeParameter, false, 4, null), javaTypeParameter.getName(), Variance.f163859h, false, i14, SourceElement.f161032a, c14.m125787a().m125773v());
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        this.f161853n = c14;
        this.f161854o = javaTypeParameter;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    @NotNull
    /* renamed from: J0 */
    public List<KotlinType> mo125056J0(@NotNull List<? extends KotlinType> bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return this.f161853n.m125787a().m125769r().m126228r(this, bounds, this.f161853n);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    /* renamed from: K0 */
    public void mo125057K0(@NotNull KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    @NotNull
    /* renamed from: L0 */
    public List<KotlinType> mo125058L0() {
        return m126015M0();
    }

    /* renamed from: M0 */
    public final List<KotlinType> m126015M0() {
        Collection<JavaClassifierType> upperBounds = this.f161854o.getUpperBounds();
        if (upperBounds.isEmpty()) {
            SimpleType simpleTypeM124574i = this.f161853n.m125790d().mo124917q().m124574i();
            Intrinsics.checkNotNullExpressionValue(simpleTypeM124574i, "getAnyType(...)");
            SimpleType simpleTypeM124556I = this.f161853n.m125790d().mo124917q().m124556I();
            Intrinsics.checkNotNullExpressionValue(simpleTypeM124556I, "getNullableAnyType(...)");
            return C41062e.m123518e(KotlinTypeFactory.m129536e(simpleTypeM124574i, simpleTypeM124556I));
        }
        Collection<JavaClassifierType> collection = upperBounds;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            LazyJavaTypeParameterDescriptor lazyJavaTypeParameterDescriptor = this;
            arrayList.add(this.f161853n.m125793g().m126047p((JavaClassifierType) it.next(), JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, false, false, lazyJavaTypeParameterDescriptor, 3, null)));
            this = lazyJavaTypeParameterDescriptor;
        }
        return arrayList;
    }
}
