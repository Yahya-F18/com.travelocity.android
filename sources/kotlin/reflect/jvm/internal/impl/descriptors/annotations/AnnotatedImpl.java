package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class AnnotatedImpl implements Annotated {

    /* renamed from: d */
    public final Annotations f161049d;

    public AnnotatedImpl(@NotNull Annotations annotations) {
        if (annotations == null) {
            m125002r0(0);
        }
        this.f161049d = annotations;
    }

    /* renamed from: r0 */
    private static /* synthetic */ void m125002r0(int i14) {
        String str = i14 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i14 != 1 ? 3 : 2];
        if (i14 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i14 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i14 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i14 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        Annotations annotations = this.f161049d;
        if (annotations == null) {
            m125002r0(1);
        }
        return annotations;
    }
}
