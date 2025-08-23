package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.EnumMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaTypeQualifiersByElementType.kt */
/* loaded from: classes11.dex */
public final class JavaTypeQualifiersByElementType {

    /* renamed from: a */
    @NotNull
    public final EnumMap<AnnotationQualifierApplicabilityType, JavaDefaultQualifiers> f161559a;

    public JavaTypeQualifiersByElementType(@NotNull EnumMap<AnnotationQualifierApplicabilityType, JavaDefaultQualifiers> defaultQualifiers) {
        Intrinsics.checkNotNullParameter(defaultQualifiers, "defaultQualifiers");
        this.f161559a = defaultQualifiers;
    }

    /* renamed from: a */
    public final JavaDefaultQualifiers m125585a(AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType) {
        return this.f161559a.get(annotationQualifierApplicabilityType);
    }

    @NotNull
    /* renamed from: b */
    public final EnumMap<AnnotationQualifierApplicabilityType, JavaDefaultQualifiers> m125586b() {
        return this.f161559a;
    }
}
