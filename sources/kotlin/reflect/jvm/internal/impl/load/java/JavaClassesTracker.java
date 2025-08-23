package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaClassesTracker.kt */
/* loaded from: classes11.dex */
public interface JavaClassesTracker {

    /* compiled from: JavaClassesTracker.kt */
    public static final class Default implements JavaClassesTracker {

        /* renamed from: a */
        @NotNull
        public static final Default f161526a = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker
        /* renamed from: a */
        public void mo125543a(@NotNull JavaClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        }
    }

    /* renamed from: a */
    void mo125543a(@NotNull JavaClassDescriptor javaClassDescriptor);
}
