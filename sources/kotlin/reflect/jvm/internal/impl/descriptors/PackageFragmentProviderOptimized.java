package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageFragmentProvider.kt */
/* loaded from: classes11.dex */
public interface PackageFragmentProviderOptimized extends PackageFragmentProvider {
    /* renamed from: b */
    void mo124939b(@NotNull FqName fqName, @NotNull Collection<PackageFragmentDescriptor> collection);

    /* renamed from: c */
    boolean mo124940c(@NotNull FqName fqName);
}
