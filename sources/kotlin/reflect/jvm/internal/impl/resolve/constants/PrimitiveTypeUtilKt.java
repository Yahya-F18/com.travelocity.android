package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Collection;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimitiveTypeUtil.kt */
/* loaded from: classes11.dex */
public final class PrimitiveTypeUtilKt {
    @NotNull
    /* renamed from: a */
    public static final Collection<KotlinType> m128858a(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        return C41063f.m123530q(moduleDescriptor.mo124917q().m124550D(), moduleDescriptor.mo124917q().m124553F(), moduleDescriptor.mo124917q().m124585t(), moduleDescriptor.mo124917q().m124564T());
    }
}
