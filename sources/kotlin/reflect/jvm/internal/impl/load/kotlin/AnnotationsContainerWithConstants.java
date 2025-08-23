package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* loaded from: classes11.dex */
public final class AnnotationsContainerWithConstants<A, C> extends AbstractBinaryClassAnnotationLoader.AnnotationsContainer<A> {

    /* renamed from: a */
    @NotNull
    public final Map<MemberSignature, List<A>> f161954a;

    /* renamed from: b */
    @NotNull
    public final Map<MemberSignature, C> f161955b;

    /* renamed from: c */
    @NotNull
    public final Map<MemberSignature, C> f161956c;

    /* JADX WARN: Multi-variable type inference failed */
    public AnnotationsContainerWithConstants(@NotNull Map<MemberSignature, ? extends List<? extends A>> memberAnnotations, @NotNull Map<MemberSignature, ? extends C> propertyConstants, @NotNull Map<MemberSignature, ? extends C> annotationParametersDefaultValues) {
        Intrinsics.checkNotNullParameter(memberAnnotations, "memberAnnotations");
        Intrinsics.checkNotNullParameter(propertyConstants, "propertyConstants");
        Intrinsics.checkNotNullParameter(annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.f161954a = memberAnnotations;
        this.f161955b = propertyConstants;
        this.f161956c = annotationParametersDefaultValues;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader.AnnotationsContainer
    @NotNull
    /* renamed from: a */
    public Map<MemberSignature, List<A>> mo126301a() {
        return this.f161954a;
    }

    @NotNull
    /* renamed from: b */
    public final Map<MemberSignature, C> m126306b() {
        return this.f161956c;
    }

    @NotNull
    /* renamed from: c */
    public final Map<MemberSignature, C> m126307c() {
        return this.f161955b;
    }
}
