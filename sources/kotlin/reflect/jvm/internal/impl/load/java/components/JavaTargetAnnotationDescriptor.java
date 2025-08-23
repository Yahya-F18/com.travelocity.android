package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import org.jetbrains.annotations.NotNull;
import xu3.C84020e;

/* compiled from: JavaAnnotationMapper.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JavaTargetAnnotationDescriptor extends JavaAnnotationDescriptor {

    /* renamed from: h */
    public static final /* synthetic */ KProperty<Object>[] f161688h = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(JavaTargetAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* renamed from: g */
    @NotNull
    public final NotNullLazyValue f161689g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaTargetAnnotationDescriptor(@NotNull JavaAnnotation annotation, @NotNull LazyJavaResolverContext c14) {
        super(c14, annotation, StandardNames.FqNames.f160749H);
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(c14, "c");
        this.f161689g = c14.m125791e().mo129359e(new C84020e(this));
    }

    /* renamed from: j */
    public static final Map m125711j(JavaTargetAnnotationDescriptor javaTargetAnnotationDescriptor) {
        JavaAnnotationArgument javaAnnotationArgumentM125686d = javaTargetAnnotationDescriptor.m125686d();
        ConstantValue<?> constantValueM125698d = javaAnnotationArgumentM125686d instanceof JavaArrayAnnotationArgument ? JavaAnnotationTargetMapper.f161679a.m125698d(((JavaArrayAnnotationArgument) javaTargetAnnotationDescriptor.m125686d()).mo125385b()) : javaAnnotationArgumentM125686d instanceof JavaEnumValueAnnotationArgument ? JavaAnnotationTargetMapper.f161679a.m125698d(C41062e.m123518e(javaTargetAnnotationDescriptor.m125686d())) : null;
        Map mapM123584f = constantValueM125698d != null ? C41076s.m123584f(TuplesKt.m122991a(JavaAnnotationMapper.f161674a.m125692d(), constantValueM125698d)) : null;
        return mapM123584f == null ? C41077t.m123590j() : mapM123584f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    /* renamed from: a */
    public Map<Name, ConstantValue<Object>> mo30113a() {
        return (Map) StorageKt.m129397a(this.f161689g, this, f161688h[0]);
    }
}
