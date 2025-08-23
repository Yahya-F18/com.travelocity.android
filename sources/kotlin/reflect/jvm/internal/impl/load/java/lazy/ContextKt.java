package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import org.jetbrains.annotations.NotNull;
import yu3.C86125a;
import yu3.C86126b;

/* compiled from: context.kt */
/* loaded from: classes11.dex */
public final class ContextKt {
    /* renamed from: c */
    public static final LazyJavaResolverContext m125741c(LazyJavaResolverContext lazyJavaResolverContext, DeclarationDescriptor declarationDescriptor, JavaTypeParameterListOwner javaTypeParameterListOwner, int i14, Lazy<JavaTypeQualifiersByElementType> lazy) {
        return new LazyJavaResolverContext(lazyJavaResolverContext.m125787a(), javaTypeParameterListOwner != null ? new LazyJavaTypeParameterResolver(lazyJavaResolverContext, declarationDescriptor, javaTypeParameterListOwner, i14) : lazyJavaResolverContext.m125792f(), lazy);
    }

    @NotNull
    /* renamed from: d */
    public static final LazyJavaResolverContext m125742d(@NotNull LazyJavaResolverContext lazyJavaResolverContext, @NotNull TypeParameterResolver typeParameterResolver) {
        Intrinsics.checkNotNullParameter(lazyJavaResolverContext, "<this>");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        return new LazyJavaResolverContext(lazyJavaResolverContext.m125787a(), typeParameterResolver, lazyJavaResolverContext.m125789c());
    }

    @NotNull
    /* renamed from: e */
    public static final LazyJavaResolverContext m125743e(@NotNull LazyJavaResolverContext lazyJavaResolverContext, @NotNull ClassOrPackageFragmentDescriptor containingDeclaration, JavaTypeParameterListOwner javaTypeParameterListOwner, int i14) {
        Intrinsics.checkNotNullParameter(lazyJavaResolverContext, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        return m125741c(lazyJavaResolverContext, containingDeclaration, javaTypeParameterListOwner, i14, LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new C86125a(lazyJavaResolverContext, containingDeclaration)));
    }

    /* renamed from: f */
    public static /* synthetic */ LazyJavaResolverContext m125744f(LazyJavaResolverContext lazyJavaResolverContext, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor, JavaTypeParameterListOwner javaTypeParameterListOwner, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            javaTypeParameterListOwner = null;
        }
        if ((i15 & 4) != 0) {
            i14 = 0;
        }
        return m125743e(lazyJavaResolverContext, classOrPackageFragmentDescriptor, javaTypeParameterListOwner, i14);
    }

    /* renamed from: g */
    public static final JavaTypeQualifiersByElementType m125745g(LazyJavaResolverContext lazyJavaResolverContext, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor) {
        return m125748j(lazyJavaResolverContext, classOrPackageFragmentDescriptor.getAnnotations());
    }

    @NotNull
    /* renamed from: h */
    public static final LazyJavaResolverContext m125746h(@NotNull LazyJavaResolverContext lazyJavaResolverContext, @NotNull DeclarationDescriptor containingDeclaration, @NotNull JavaTypeParameterListOwner typeParameterOwner, int i14) {
        Intrinsics.checkNotNullParameter(lazyJavaResolverContext, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        return m125741c(lazyJavaResolverContext, containingDeclaration, typeParameterOwner, i14, lazyJavaResolverContext.m125789c());
    }

    /* renamed from: i */
    public static /* synthetic */ LazyJavaResolverContext m125747i(LazyJavaResolverContext lazyJavaResolverContext, DeclarationDescriptor declarationDescriptor, JavaTypeParameterListOwner javaTypeParameterListOwner, int i14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            i14 = 0;
        }
        return m125746h(lazyJavaResolverContext, declarationDescriptor, javaTypeParameterListOwner, i14);
    }

    /* renamed from: j */
    public static final JavaTypeQualifiersByElementType m125748j(@NotNull LazyJavaResolverContext lazyJavaResolverContext, @NotNull Annotations additionalAnnotations) {
        Intrinsics.checkNotNullParameter(lazyJavaResolverContext, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        return lazyJavaResolverContext.m125787a().m125752a().m125476d(lazyJavaResolverContext.m125788b(), additionalAnnotations);
    }

    @NotNull
    /* renamed from: k */
    public static final LazyJavaResolverContext m125749k(@NotNull LazyJavaResolverContext lazyJavaResolverContext, @NotNull Annotations additionalAnnotations) {
        Intrinsics.checkNotNullParameter(lazyJavaResolverContext, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? lazyJavaResolverContext : new LazyJavaResolverContext(lazyJavaResolverContext.m125787a(), lazyJavaResolverContext.m125792f(), LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new C86126b(lazyJavaResolverContext, additionalAnnotations)));
    }

    /* renamed from: l */
    public static final JavaTypeQualifiersByElementType m125750l(LazyJavaResolverContext lazyJavaResolverContext, Annotations annotations) {
        return m125748j(lazyJavaResolverContext, annotations);
    }

    @NotNull
    /* renamed from: m */
    public static final LazyJavaResolverContext m125751m(@NotNull LazyJavaResolverContext lazyJavaResolverContext, @NotNull JavaResolverComponents components) {
        Intrinsics.checkNotNullParameter(lazyJavaResolverContext, "<this>");
        Intrinsics.checkNotNullParameter(components, "components");
        return new LazyJavaResolverContext(components, lazyJavaResolverContext.m125792f(), lazyJavaResolverContext.m125789c());
    }
}
