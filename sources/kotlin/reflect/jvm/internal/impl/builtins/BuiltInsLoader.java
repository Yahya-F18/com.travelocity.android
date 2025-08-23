package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ServiceLoader;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import pu3.C61060a;

/* compiled from: BuiltInsLoader.kt */
/* loaded from: classes11.dex */
public interface BuiltInsLoader {

    /* renamed from: a */
    @NotNull
    public static final Companion f160650a = Companion.f160651a;

    /* compiled from: BuiltInsLoader.kt */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f160651a = new Companion();

        /* renamed from: b */
        @NotNull
        public static final Lazy<BuiltInsLoader> f160652b = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, C61060a.f242897d);

        private Companion() {
        }

        /* renamed from: a */
        public static final BuiltInsLoader m124478a() {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(BuiltInsLoader.class, BuiltInsLoader.class.getClassLoader());
            Intrinsics.m123812g(serviceLoaderLoad);
            BuiltInsLoader builtInsLoader = (BuiltInsLoader) CollectionsKt.m123363w0(serviceLoaderLoad);
            if (builtInsLoader != null) {
                return builtInsLoader;
            }
            throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
        }

        @NotNull
        /* renamed from: c */
        public final BuiltInsLoader m124480c() {
            return f160652b.getValue();
        }
    }

    @NotNull
    /* renamed from: a */
    PackageFragmentProvider mo124477a(@NotNull StorageManager storageManager, @NotNull ModuleDescriptor moduleDescriptor, @NotNull Iterable<? extends ClassDescriptorFactory> iterable, @NotNull PlatformDependentDeclarationFilter platformDependentDeclarationFilter, @NotNull AdditionalClassPartsProvider additionalClassPartsProvider, boolean z14);
}
