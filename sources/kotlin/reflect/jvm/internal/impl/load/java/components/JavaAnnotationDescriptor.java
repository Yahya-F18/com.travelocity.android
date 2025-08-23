package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.Map;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import xu3.C84016a;

/* compiled from: JavaAnnotationMapper.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public class JavaAnnotationDescriptor implements PossiblyExternalAnnotationDescriptor {

    /* renamed from: f */
    public static final /* synthetic */ KProperty<Object>[] f161668f = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(JavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};

    /* renamed from: a */
    @NotNull
    public final FqName f161669a;

    /* renamed from: b */
    @NotNull
    public final SourceElement f161670b;

    /* renamed from: c */
    @NotNull
    public final NotNullLazyValue f161671c;

    /* renamed from: d */
    public final JavaAnnotationArgument f161672d;

    /* renamed from: e */
    public final boolean f161673e;

    public JavaAnnotationDescriptor(@NotNull LazyJavaResolverContext c14, JavaAnnotation javaAnnotation, @NotNull FqName fqName) {
        SourceElement NO_SOURCE;
        Collection<JavaAnnotationArgument> arguments;
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f161669a = fqName;
        if (javaAnnotation == null || (NO_SOURCE = c14.m125787a().m125771t().mo125339a(javaAnnotation)) == null) {
            NO_SOURCE = SourceElement.f161032a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        }
        this.f161670b = NO_SOURCE;
        this.f161671c = c14.m125791e().mo129359e(new C84016a(c14, this));
        this.f161672d = (javaAnnotation == null || (arguments = javaAnnotation.getArguments()) == null) ? null : (JavaAnnotationArgument) CollectionsKt.m123363w0(arguments);
        boolean z14 = false;
        if (javaAnnotation != null && javaAnnotation.mo125378b()) {
            z14 = true;
        }
        this.f161673e = z14;
    }

    /* renamed from: g */
    public static final SimpleType m125684g(LazyJavaResolverContext lazyJavaResolverContext, JavaAnnotationDescriptor javaAnnotationDescriptor) {
        SimpleType simpleTypeMo124825t = lazyJavaResolverContext.m125790d().mo124917q().m124580o(javaAnnotationDescriptor.mo30115e()).mo124825t();
        Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
        return simpleTypeMo124825t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    /* renamed from: a */
    public Map<Name, ConstantValue<?>> mo30113a() {
        return C41077t.m123590j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor
    /* renamed from: b */
    public boolean mo125685b() {
        return this.f161673e;
    }

    /* renamed from: d */
    public final JavaAnnotationArgument m125686d() {
        return this.f161672d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    /* renamed from: e */
    public FqName mo30115e() {
        return this.f161669a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public SimpleType getType() {
        return (SimpleType) StorageKt.m129397a(this.f161671c, this, f161668f[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    /* renamed from: i */
    public SourceElement mo30116i() {
        return this.f161670b;
    }
}
