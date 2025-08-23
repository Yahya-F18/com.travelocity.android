package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import org.jetbrains.annotations.NotNull;

/* compiled from: resolvers.kt */
/* loaded from: classes11.dex */
public interface TypeParameterResolver {

    /* compiled from: resolvers.kt */
    public static final class EMPTY implements TypeParameterResolver {

        /* renamed from: a */
        @NotNull
        public static final EMPTY f161759a = new EMPTY();

        private EMPTY() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver
        /* renamed from: a */
        public TypeParameterDescriptor mo125796a(@NotNull JavaTypeParameter javaTypeParameter) {
            Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
            return null;
        }
    }

    /* renamed from: a */
    TypeParameterDescriptor mo125796a(@NotNull JavaTypeParameter javaTypeParameter);
}
