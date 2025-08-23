package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C41062e;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import qu3.C63206a;
import qu3.C63207b;

/* compiled from: JvmBuiltInClassDescriptorFactory.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JvmBuiltInClassDescriptorFactory implements ClassDescriptorFactory {

    /* renamed from: g */
    @NotNull
    public static final Name f160918g;

    /* renamed from: h */
    @NotNull
    public static final ClassId f160919h;

    /* renamed from: a */
    @NotNull
    public final ModuleDescriptor f160920a;

    /* renamed from: b */
    @NotNull
    public final Function1<ModuleDescriptor, DeclarationDescriptor> f160921b;

    /* renamed from: c */
    @NotNull
    public final NotNullLazyValue f160922c;

    /* renamed from: e */
    public static final /* synthetic */ KProperty<Object>[] f160916e = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(JvmBuiltInClassDescriptorFactory.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};

    /* renamed from: d */
    @NotNull
    public static final Companion f160915d = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final FqName f160917f = StandardNames.f160701A;

    /* compiled from: JvmBuiltInClassDescriptorFactory.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ClassId m124738a() {
            return JvmBuiltInClassDescriptorFactory.f160919h;
        }

        private Companion() {
        }
    }

    static {
        FqNameUnsafe fqNameUnsafe = StandardNames.FqNames.f160782d;
        Name nameM127871i = fqNameUnsafe.m127871i();
        Intrinsics.checkNotNullExpressionValue(nameM127871i, "shortName(...)");
        f160918g = nameM127871i;
        ClassId.Companion companion = ClassId.f162852d;
        FqName fqNameM127874l = fqNameUnsafe.m127874l();
        Intrinsics.checkNotNullExpressionValue(fqNameM127874l, "toSafe(...)");
        f160919h = companion.m127850c(fqNameM127874l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JvmBuiltInClassDescriptorFactory(@NotNull StorageManager storageManager, @NotNull ModuleDescriptor moduleDescriptor, @NotNull Function1<? super ModuleDescriptor, ? extends DeclarationDescriptor> computeContainingDeclaration) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(computeContainingDeclaration, "computeContainingDeclaration");
        this.f160920a = moduleDescriptor;
        this.f160921b = computeContainingDeclaration;
        this.f160922c = storageManager.mo129359e(new C63206a(this, storageManager));
    }

    /* renamed from: d */
    public static final BuiltInsPackageFragment m124732d(ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        List<PackageFragmentDescriptor> listMo124945N = module.mo124914O(f160917f).mo124945N();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo124945N) {
            if (obj instanceof BuiltInsPackageFragment) {
                arrayList.add(obj);
            }
        }
        return (BuiltInsPackageFragment) CollectionsKt.m123361v0(arrayList);
    }

    /* renamed from: h */
    public static final ClassDescriptorImpl m124736h(JvmBuiltInClassDescriptorFactory jvmBuiltInClassDescriptorFactory, StorageManager storageManager) {
        ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(jvmBuiltInClassDescriptorFactory.f160921b.invoke(jvmBuiltInClassDescriptorFactory.f160920a), f160918g, Modality.f161007h, ClassKind.f160971f, C41062e.m123518e(jvmBuiltInClassDescriptorFactory.f160920a.mo124917q().m124574i()), SourceElement.f161032a, false, storageManager);
        classDescriptorImpl.m125079K0(new CloneableClassScope(storageManager, classDescriptorImpl), C41081x.m123629e(), null);
        return classDescriptorImpl;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    /* renamed from: a */
    public boolean mo124637a(@NotNull FqName packageFqName, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.m123810e(name, f160918g) && Intrinsics.m123810e(packageFqName, f160917f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    /* renamed from: b */
    public ClassDescriptor mo124638b(@NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (Intrinsics.m123810e(classId, f160919h)) {
            return m124737i();
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory
    @NotNull
    /* renamed from: c */
    public Collection<ClassDescriptor> mo124639c(@NotNull FqName packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return Intrinsics.m123810e(packageFqName, f160917f) ? C41080w.m123628d(m124737i()) : C41081x.m123629e();
    }

    /* renamed from: i */
    public final ClassDescriptorImpl m124737i() {
        return (ClassDescriptorImpl) StorageKt.m129397a(this.f160922c, this, f160916e[0]);
    }

    public /* synthetic */ JvmBuiltInClassDescriptorFactory(StorageManager storageManager, ModuleDescriptor moduleDescriptor, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, moduleDescriptor, (i14 & 4) != 0 ? C63207b.f252057d : function1);
    }
}
