package kotlin.reflect.jvm.internal.impl.resolve.sam;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNullableValues;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;

/* compiled from: SamConversionResolverImpl.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class SamConversionResolverImpl implements SamConversionResolver {

    /* renamed from: a */
    @NotNull
    public final Iterable<Object> f163382a;

    /* renamed from: b */
    @NotNull
    public final CacheWithNullableValues<ClassDescriptor, SimpleType> f163383b;

    public SamConversionResolverImpl(@NotNull StorageManager storageManager, @NotNull Iterable<? extends Object> samWithReceiverResolvers) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(samWithReceiverResolvers, "samWithReceiverResolvers");
        this.f163382a = samWithReceiverResolvers;
        this.f163383b = storageManager.mo129362h();
    }
}
