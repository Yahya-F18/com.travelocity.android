package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInSerializerProtocol;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsResourceLoader;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectKotlinClassFinder.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ReflectKotlinClassFinder implements KotlinClassFinder {

    /* renamed from: a */
    @NotNull
    public final ClassLoader f161398a;

    /* renamed from: b */
    @NotNull
    public final BuiltInsResourceLoader f161399b;

    public ReflectKotlinClassFinder(@NotNull ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f161398a = classLoader;
        this.f161399b = new BuiltInsResourceLoader();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder
    /* renamed from: a */
    public KotlinClassFinder.Result mo125326a(@NotNull ClassId classId, @NotNull JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        return m125329d(ReflectKotlinClassFinderKt.m125331b(classId));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder
    /* renamed from: b */
    public KotlinClassFinder.Result mo125327b(@NotNull JavaClass javaClass, @NotNull JvmMetadataVersion jvmMetadataVersion) {
        String strM127853b;
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        FqName fqNameMo125410e = javaClass.mo125410e();
        if (fqNameMo125410e == null || (strM127853b = fqNameMo125410e.m127853b()) == null) {
            return null;
        }
        return m125329d(strM127853b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder
    /* renamed from: c */
    public InputStream mo125328c(@NotNull FqName packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        if (packageFqName.m127860i(StandardNames.f160734z)) {
            return this.f161399b.m129193a(BuiltInSerializerProtocol.f163587r.m129188r(packageFqName));
        }
        return null;
    }

    /* renamed from: d */
    public final KotlinClassFinder.Result m125329d(String str) {
        ReflectKotlinClass reflectKotlinClassM125325a;
        Class<?> clsM125318a = ReflectJavaClassFinderKt.m125318a(this.f161398a, str);
        if (clsM125318a == null || (reflectKotlinClassM125325a = ReflectKotlinClass.f161395c.m125325a(clsM125318a)) == null) {
            return null;
        }
        return new KotlinClassFinder.Result.KotlinClass(reflectKotlinClassM125325a, null, 2, null);
    }
}
