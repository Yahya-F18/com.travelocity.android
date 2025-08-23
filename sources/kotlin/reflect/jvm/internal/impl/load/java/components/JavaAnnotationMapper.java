package kotlin.reflect.jvm.internal.impl.load.java.components;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaAnnotationMapper.kt */
/* loaded from: classes11.dex */
public final class JavaAnnotationMapper {

    /* renamed from: a */
    @NotNull
    public static final JavaAnnotationMapper f161674a = new JavaAnnotationMapper();

    /* renamed from: b */
    @NotNull
    public static final Name f161675b;

    /* renamed from: c */
    @NotNull
    public static final Name f161676c;

    /* renamed from: d */
    @NotNull
    public static final Name f161677d;

    /* renamed from: e */
    @NotNull
    public static final Map<FqName, FqName> f161678e;

    static {
        Name nameM127885m = Name.m127885m(GrowthMobileProviderImpl.MESSAGE);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        f161675b = nameM127885m;
        Name nameM127885m2 = Name.m127885m("allowedTargets");
        Intrinsics.checkNotNullExpressionValue(nameM127885m2, "identifier(...)");
        f161676c = nameM127885m2;
        Name nameM127885m3 = Name.m127885m("value");
        Intrinsics.checkNotNullExpressionValue(nameM127885m3, "identifier(...)");
        f161677d = nameM127885m3;
        f161678e = C41077t.m123594n(TuplesKt.m122991a(StandardNames.FqNames.f160749H, JvmAnnotationNames.f161573d), TuplesKt.m122991a(StandardNames.FqNames.f160757L, JvmAnnotationNames.f161575f), TuplesKt.m122991a(StandardNames.FqNames.f160765P, JvmAnnotationNames.f161578i));
    }

    private JavaAnnotationMapper() {
    }

    /* renamed from: f */
    public static /* synthetic */ AnnotationDescriptor m125688f(JavaAnnotationMapper javaAnnotationMapper, JavaAnnotation javaAnnotation, LazyJavaResolverContext lazyJavaResolverContext, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return javaAnnotationMapper.m125693e(javaAnnotation, lazyJavaResolverContext, z14);
    }

    /* renamed from: a */
    public final AnnotationDescriptor m125689a(@NotNull FqName kotlinName, @NotNull JavaAnnotationOwner annotationOwner, @NotNull LazyJavaResolverContext c14) {
        JavaAnnotation javaAnnotationMo125382c;
        Intrinsics.checkNotNullParameter(kotlinName, "kotlinName");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        Intrinsics.checkNotNullParameter(c14, "c");
        if (Intrinsics.m123810e(kotlinName, StandardNames.FqNames.f160824y)) {
            FqName DEPRECATED_ANNOTATION = JvmAnnotationNames.f161577h;
            Intrinsics.checkNotNullExpressionValue(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            JavaAnnotation javaAnnotationMo125382c2 = annotationOwner.mo125382c(DEPRECATED_ANNOTATION);
            if (javaAnnotationMo125382c2 != null || annotationOwner.mo125389v()) {
                return new JavaDeprecatedAnnotationDescriptor(javaAnnotationMo125382c2, c14);
            }
        }
        FqName fqName = f161678e.get(kotlinName);
        if (fqName == null || (javaAnnotationMo125382c = annotationOwner.mo125382c(fqName)) == null) {
            return null;
        }
        return m125688f(f161674a, javaAnnotationMo125382c, c14, false, 4, null);
    }

    @NotNull
    /* renamed from: b */
    public final Name m125690b() {
        return f161675b;
    }

    @NotNull
    /* renamed from: c */
    public final Name m125691c() {
        return f161677d;
    }

    @NotNull
    /* renamed from: d */
    public final Name m125692d() {
        return f161676c;
    }

    /* renamed from: e */
    public final AnnotationDescriptor m125693e(@NotNull JavaAnnotation annotation, @NotNull LazyJavaResolverContext c14, boolean z14) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(c14, "c");
        ClassId classIdMo125377a = annotation.mo125377a();
        ClassId.Companion companion = ClassId.f162852d;
        FqName TARGET_ANNOTATION = JvmAnnotationNames.f161573d;
        Intrinsics.checkNotNullExpressionValue(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (Intrinsics.m123810e(classIdMo125377a, companion.m127850c(TARGET_ANNOTATION))) {
            return new JavaTargetAnnotationDescriptor(annotation, c14);
        }
        FqName RETENTION_ANNOTATION = JvmAnnotationNames.f161575f;
        Intrinsics.checkNotNullExpressionValue(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (Intrinsics.m123810e(classIdMo125377a, companion.m127850c(RETENTION_ANNOTATION))) {
            return new JavaRetentionAnnotationDescriptor(annotation, c14);
        }
        FqName DOCUMENTED_ANNOTATION = JvmAnnotationNames.f161578i;
        Intrinsics.checkNotNullExpressionValue(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (Intrinsics.m123810e(classIdMo125377a, companion.m127850c(DOCUMENTED_ANNOTATION))) {
            return new JavaAnnotationDescriptor(c14, annotation, StandardNames.FqNames.f160765P);
        }
        FqName DEPRECATED_ANNOTATION = JvmAnnotationNames.f161577h;
        Intrinsics.checkNotNullExpressionValue(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (Intrinsics.m123810e(classIdMo125377a, companion.m127850c(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new LazyJavaAnnotationDescriptor(c14, annotation, z14);
    }
}
