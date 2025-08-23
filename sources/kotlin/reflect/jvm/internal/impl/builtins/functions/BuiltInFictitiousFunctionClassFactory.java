package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionInterfacePackageFragment;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKindExtractor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: BuiltInFictitiousFunctionClassFactory.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class BuiltInFictitiousFunctionClassFactory implements ClassDescriptorFactory {

    /* renamed from: a */
    @NotNull
    public final StorageManager f160853a;

    /* renamed from: b */
    @NotNull
    public final ModuleDescriptor f160854b;

    public BuiltInFictitiousFunctionClassFactory(@NotNull StorageManager storageManager, @NotNull ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.f160853a = storageManager;
        this.f160854b = module;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    /* renamed from: a */
    public boolean mo124637a(@NotNull FqName packageFqName, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        String strM127888b = name.m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        return (C41405k.m130413P(strM127888b, "Function", false, 2, null) || C41405k.m130413P(strM127888b, "KFunction", false, 2, null) || C41405k.m130413P(strM127888b, "SuspendFunction", false, 2, null) || C41405k.m130413P(strM127888b, "KSuspendFunction", false, 2, null)) && FunctionTypeKindExtractor.f160884c.m124696a().m124694c(packageFqName, strM127888b) != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    /* renamed from: b */
    public ClassDescriptor mo124638b(@NotNull ClassId classId) {
        FqName fqNameM127843f;
        FunctionTypeKindExtractor.KindWithArity kindWithArityM124694c;
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (classId.m127846i() || classId.m127847j()) {
            return null;
        }
        String strM127853b = classId.m127844g().m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        if (!StringsKt.m130301U(strM127853b, "Function", false, 2, null) || (kindWithArityM124694c = FunctionTypeKindExtractor.f160884c.m124696a().m124694c((fqNameM127843f = classId.m127843f()), strM127853b)) == null) {
            return null;
        }
        FunctionTypeKind functionTypeKindM124697a = kindWithArityM124694c.m124697a();
        int iM124698b = kindWithArityM124694c.m124698b();
        List<PackageFragmentDescriptor> listMo124945N = this.f160854b.mo124914O(fqNameM127843f).mo124945N();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo124945N) {
            if (obj instanceof BuiltInsPackageFragment) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof FunctionInterfacePackageFragment) {
                arrayList2.add(obj2);
            }
        }
        PackageFragmentDescriptor packageFragmentDescriptor = (FunctionInterfacePackageFragment) CollectionsKt.firstOrNull(arrayList2);
        if (packageFragmentDescriptor == null) {
            packageFragmentDescriptor = (BuiltInsPackageFragment) CollectionsKt.m123361v0(arrayList);
        }
        return new FunctionClassDescriptor(this.f160853a, packageFragmentDescriptor, functionTypeKindM124697a, iM124698b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    @NotNull
    /* renamed from: c */
    public Collection<ClassDescriptor> mo124639c(@NotNull FqName packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return C41081x.m123629e();
    }
}
