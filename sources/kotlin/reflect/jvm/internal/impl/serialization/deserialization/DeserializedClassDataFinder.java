package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeserializedClassDataFinder.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DeserializedClassDataFinder implements ClassDataFinder {

    /* renamed from: a */
    @NotNull
    public final PackageFragmentProvider f163529a;

    public DeserializedClassDataFinder(@NotNull PackageFragmentProvider packageFragmentProvider) {
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        this.f163529a = packageFragmentProvider;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder
    /* renamed from: a */
    public ClassData mo126359a(@NotNull ClassId classId) {
        ClassData classDataMo126359a;
        Intrinsics.checkNotNullParameter(classId, "classId");
        for (PackageFragmentDescriptor packageFragmentDescriptor : PackageFragmentProviderKt.m124943c(this.f163529a, classId.m127843f())) {
            if ((packageFragmentDescriptor instanceof DeserializedPackageFragment) && (classDataMo126359a = ((DeserializedPackageFragment) packageFragmentDescriptor).mo129100J0().mo126359a(classId)) != null) {
                return classDataMo126359a;
            }
        }
        return null;
    }
}
