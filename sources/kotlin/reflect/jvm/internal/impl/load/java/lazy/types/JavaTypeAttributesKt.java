package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.collections.C41080w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaTypeAttributes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JavaTypeAttributesKt {
    @NotNull
    /* renamed from: a */
    public static final JavaTypeAttributes m126029a(@NotNull TypeUsage typeUsage, boolean z14, boolean z15, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.checkNotNullParameter(typeUsage, "<this>");
        return new JavaTypeAttributes(typeUsage, null, z15, z14, typeParameterDescriptor != null ? C41080w.m123628d(typeParameterDescriptor) : null, null, 34, null);
    }

    /* renamed from: b */
    public static /* synthetic */ JavaTypeAttributes m126030b(TypeUsage typeUsage, boolean z14, boolean z15, TypeParameterDescriptor typeParameterDescriptor, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = false;
        }
        if ((i14 & 4) != 0) {
            typeParameterDescriptor = null;
        }
        return m126029a(typeUsage, z14, z15, typeParameterDescriptor);
    }
}
