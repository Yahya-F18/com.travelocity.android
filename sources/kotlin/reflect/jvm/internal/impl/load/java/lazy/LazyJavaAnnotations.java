package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationMapper;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import yu3.C86127c;

/* compiled from: LazyJavaAnnotations.kt */
/* loaded from: classes11.dex */
public final class LazyJavaAnnotations implements Annotations {

    /* renamed from: d */
    @NotNull
    public final LazyJavaResolverContext f161742d;

    /* renamed from: e */
    @NotNull
    public final JavaAnnotationOwner f161743e;

    /* renamed from: f */
    public final boolean f161744f;

    /* renamed from: g */
    @NotNull
    public final MemoizedFunctionToNullable<JavaAnnotation, AnnotationDescriptor> f161745g;

    public LazyJavaAnnotations(@NotNull LazyJavaResolverContext c14, @NotNull JavaAnnotationOwner annotationOwner, boolean z14) {
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        this.f161742d = c14;
        this.f161743e = annotationOwner;
        this.f161744f = z14;
        this.f161745g = c14.m125787a().m125772u().mo129357c(new C86127c(this));
    }

    /* renamed from: j */
    public static final AnnotationDescriptor m125781j(LazyJavaAnnotations lazyJavaAnnotations, JavaAnnotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        return JavaAnnotationMapper.f161674a.m125693e(annotation, lazyJavaAnnotations.f161742d, lazyJavaAnnotations.f161744f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* renamed from: V0 */
    public boolean mo30117V0(@NotNull FqName fqName) {
        return Annotations.DefaultImpls.m125015b(this, fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* renamed from: c */
    public AnnotationDescriptor mo30119c(@NotNull FqName fqName) {
        AnnotationDescriptor annotationDescriptorInvoke;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        JavaAnnotation javaAnnotationMo125382c = this.f161743e.mo125382c(fqName);
        return (javaAnnotationMo125382c == null || (annotationDescriptorInvoke = this.f161745g.invoke(javaAnnotationMo125382c)) == null) ? JavaAnnotationMapper.f161674a.m125689a(fqName, this.f161743e, this.f161742d) : annotationDescriptorInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        return this.f161743e.getAnnotations().isEmpty() && !this.f161743e.mo125389v();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt___SequencesKt.m130140t(SequencesKt___SequencesKt.m130125E(SequencesKt___SequencesKt.m130121A(CollectionsKt.m123333h0(this.f161743e.getAnnotations()), this.f161745g), JavaAnnotationMapper.f161674a.m125689a(StandardNames.FqNames.f160824y, this.f161743e, this.f161742d))).iterator();
    }

    public /* synthetic */ LazyJavaAnnotations(LazyJavaResolverContext lazyJavaResolverContext, JavaAnnotationOwner javaAnnotationOwner, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, javaAnnotationOwner, (i14 & 4) != 0 ? false : z14);
    }
}
