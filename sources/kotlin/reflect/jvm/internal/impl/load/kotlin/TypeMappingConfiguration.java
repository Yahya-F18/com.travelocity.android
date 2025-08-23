package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: descriptorBasedTypeSignatureMapping.kt */
/* loaded from: classes11.dex */
public interface TypeMappingConfiguration<T> {
    /* renamed from: a */
    T mo126436a(@NotNull ClassDescriptor classDescriptor);

    /* renamed from: b */
    String mo126437b(@NotNull ClassDescriptor classDescriptor);

    /* renamed from: c */
    KotlinType mo126438c(@NotNull KotlinType kotlinType);

    /* renamed from: d */
    String mo126439d(@NotNull ClassDescriptor classDescriptor);

    /* renamed from: e */
    void mo126440e(@NotNull KotlinType kotlinType, @NotNull ClassDescriptor classDescriptor);

    @NotNull
    /* renamed from: f */
    KotlinType mo126441f(@NotNull Collection<KotlinType> collection);
}
