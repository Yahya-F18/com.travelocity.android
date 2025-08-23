package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectJavaAnnotationOwner.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ReflectJavaAnnotationOwnerKt {
    /* renamed from: a */
    public static final ReflectJavaAnnotation m125383a(@NotNull Annotation[] annotationArr, @NotNull FqName fqName) {
        Annotation annotation;
        Intrinsics.checkNotNullParameter(annotationArr, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        int length = annotationArr.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                annotation = null;
                break;
            }
            annotation = annotationArr[i14];
            if (Intrinsics.m123810e(ReflectClassUtilKt.m125366e(JvmClassMappingKt.m123762b(JvmClassMappingKt.m123761a(annotation))).m127839a(), fqName)) {
                break;
            }
            i14++;
        }
        if (annotation != null) {
            return new ReflectJavaAnnotation(annotation);
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final List<ReflectJavaAnnotation> m125384b(@NotNull Annotation[] annotationArr) {
        Intrinsics.checkNotNullParameter(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new ReflectJavaAnnotation(annotation));
        }
        return arrayList;
    }
}
