package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClassDescriptorFactory.kt */
/* loaded from: classes11.dex */
public interface ClassDescriptorFactory {
    /* renamed from: a */
    boolean mo124637a(@NotNull FqName fqName, @NotNull Name name);

    /* renamed from: b */
    ClassDescriptor mo124638b(@NotNull ClassId classId);

    @NotNull
    /* renamed from: c */
    Collection<ClassDescriptor> mo124639c(@NotNull FqName fqName);
}
