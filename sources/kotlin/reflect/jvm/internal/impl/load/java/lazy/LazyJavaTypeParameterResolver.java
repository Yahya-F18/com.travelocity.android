package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import yu3.C86129e;

/* compiled from: resolvers.kt */
/* loaded from: classes11.dex */
public final class LazyJavaTypeParameterResolver implements TypeParameterResolver {

    /* renamed from: a */
    @NotNull
    public final LazyJavaResolverContext f161753a;

    /* renamed from: b */
    @NotNull
    public final DeclarationDescriptor f161754b;

    /* renamed from: c */
    public final int f161755c;

    /* renamed from: d */
    @NotNull
    public final Map<JavaTypeParameter, Integer> f161756d;

    /* renamed from: e */
    @NotNull
    public final MemoizedFunctionToNullable<JavaTypeParameter, LazyJavaTypeParameterDescriptor> f161757e;

    public LazyJavaTypeParameterResolver(@NotNull LazyJavaResolverContext c14, @NotNull DeclarationDescriptor containingDeclaration, @NotNull JavaTypeParameterListOwner typeParameterOwner, int i14) {
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        this.f161753a = c14;
        this.f161754b = containingDeclaration;
        this.f161755c = i14;
        this.f161756d = CollectionsKt.m130026d(typeParameterOwner.getTypeParameters());
        this.f161757e = c14.m125791e().mo129357c(new C86129e(this));
    }

    /* renamed from: c */
    public static final LazyJavaTypeParameterDescriptor m125795c(LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver, JavaTypeParameter typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Integer num = lazyJavaTypeParameterResolver.f161756d.get(typeParameter);
        if (num == null) {
            return null;
        }
        return new LazyJavaTypeParameterDescriptor(ContextKt.m125749k(ContextKt.m125742d(lazyJavaTypeParameterResolver.f161753a, lazyJavaTypeParameterResolver), lazyJavaTypeParameterResolver.f161754b.getAnnotations()), typeParameter, lazyJavaTypeParameterResolver.f161755c + num.intValue(), lazyJavaTypeParameterResolver.f161754b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver
    /* renamed from: a */
    public TypeParameterDescriptor mo125796a(@NotNull JavaTypeParameter javaTypeParameter) {
        Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
        LazyJavaTypeParameterDescriptor lazyJavaTypeParameterDescriptorInvoke = this.f161757e.invoke(javaTypeParameter);
        return lazyJavaTypeParameterDescriptorInvoke != null ? lazyJavaTypeParameterDescriptorInvoke : this.f161753a.m125792f().mo125796a(javaTypeParameter);
    }
}
