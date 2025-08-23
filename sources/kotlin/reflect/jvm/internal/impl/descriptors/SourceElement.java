package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface SourceElement {

    /* renamed from: a */
    public static final SourceElement f161032a = new C41158a();

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.SourceElement$a */
    public static class C41158a implements SourceElement {
        /* renamed from: d */
        public static /* synthetic */ void m124966d(int i14) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
        @NotNull
        /* renamed from: b */
        public SourceFile mo124965b() {
            SourceFile sourceFile = SourceFile.f161033a;
            if (sourceFile == null) {
                m124966d(0);
            }
            return sourceFile;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    }

    @NotNull
    /* renamed from: b */
    SourceFile mo124965b();
}
