package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaClassDataFinder.kt */
/* loaded from: classes11.dex */
public final class JavaClassDataFinder implements ClassDataFinder {

    /* renamed from: a */
    @NotNull
    public final KotlinClassFinder f161992a;

    /* renamed from: b */
    @NotNull
    public final DeserializedDescriptorResolver f161993b;

    public JavaClassDataFinder(@NotNull KotlinClassFinder kotlinClassFinder, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver) {
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f161992a = kotlinClassFinder;
        this.f161993b = deserializedDescriptorResolver;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder
    /* renamed from: a */
    public ClassData mo126359a(@NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        KotlinJvmBinaryClass kotlinJvmBinaryClassM126407b = KotlinClassFinderKt.m126407b(this.f161992a, classId, DeserializationHelpersKt.m130040a(this.f161993b.m126347f().m129066g()));
        if (kotlinJvmBinaryClassM126407b == null) {
            return null;
        }
        Intrinsics.m123810e(kotlinJvmBinaryClassM126407b.mo125319a(), classId);
        return this.f161993b.m126353l(kotlinJvmBinaryClassM126407b);
    }
}
