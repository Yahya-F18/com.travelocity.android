package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageViewDescriptorFactory.kt */
/* loaded from: classes11.dex */
public interface PackageViewDescriptorFactory {

    /* renamed from: a */
    @NotNull
    public static final Companion f161312a = Companion.f161313a;

    /* compiled from: PackageViewDescriptorFactory.kt */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f161313a = new Companion();

        /* renamed from: b */
        @NotNull
        public static final ModuleCapability<PackageViewDescriptorFactory> f161314b = new ModuleCapability<>("PackageViewDescriptorFactory");

        private Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final ModuleCapability<PackageViewDescriptorFactory> m125211a() {
            return f161314b;
        }
    }

    /* compiled from: PackageViewDescriptorFactory.kt */
    public static final class Default implements PackageViewDescriptorFactory {

        /* renamed from: b */
        @NotNull
        public static final Default f161315b = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageViewDescriptorFactory
        @NotNull
        /* renamed from: a */
        public PackageViewDescriptor mo125210a(@NotNull ModuleDescriptorImpl module, @NotNull FqName fqName, @NotNull StorageManager storageManager) {
            Intrinsics.checkNotNullParameter(module, "module");
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            return new LazyPackageViewDescriptorImpl(module, fqName, storageManager);
        }
    }

    @NotNull
    /* renamed from: a */
    PackageViewDescriptor mo125210a(@NotNull ModuleDescriptorImpl moduleDescriptorImpl, @NotNull FqName fqName, @NotNull StorageManager storageManager);
}
