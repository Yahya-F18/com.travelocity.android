package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

/* compiled from: context.kt */
/* loaded from: classes11.dex */
public final class LazyJavaResolverContext {

    /* renamed from: a */
    @NotNull
    public final JavaResolverComponents f161748a;

    /* renamed from: b */
    @NotNull
    public final TypeParameterResolver f161749b;

    /* renamed from: c */
    @NotNull
    public final Lazy<JavaTypeQualifiersByElementType> f161750c;

    /* renamed from: d */
    @NotNull
    public final Lazy f161751d;

    /* renamed from: e */
    @NotNull
    public final JavaTypeResolver f161752e;

    public LazyJavaResolverContext(@NotNull JavaResolverComponents components, @NotNull TypeParameterResolver typeParameterResolver, @NotNull Lazy<JavaTypeQualifiersByElementType> delegateForDefaultTypeQualifiers) {
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        Intrinsics.checkNotNullParameter(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f161748a = components;
        this.f161749b = typeParameterResolver;
        this.f161750c = delegateForDefaultTypeQualifiers;
        this.f161751d = delegateForDefaultTypeQualifiers;
        this.f161752e = new JavaTypeResolver(this, typeParameterResolver);
    }

    @NotNull
    /* renamed from: a */
    public final JavaResolverComponents m125787a() {
        return this.f161748a;
    }

    /* renamed from: b */
    public final JavaTypeQualifiersByElementType m125788b() {
        return (JavaTypeQualifiersByElementType) this.f161751d.getValue();
    }

    @NotNull
    /* renamed from: c */
    public final Lazy<JavaTypeQualifiersByElementType> m125789c() {
        return this.f161750c;
    }

    @NotNull
    /* renamed from: d */
    public final ModuleDescriptor m125790d() {
        return this.f161748a.m125764m();
    }

    @NotNull
    /* renamed from: e */
    public final StorageManager m125791e() {
        return this.f161748a.m125772u();
    }

    @NotNull
    /* renamed from: f */
    public final TypeParameterResolver m125792f() {
        return this.f161749b;
    }

    @NotNull
    /* renamed from: g */
    public final JavaTypeResolver m125793g() {
        return this.f161752e;
    }
}
