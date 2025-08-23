package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import ru3.C66056c;
import ru3.C66057d;

/* compiled from: NotFoundClasses.kt */
/* loaded from: classes11.dex */
public final class NotFoundClasses {

    /* renamed from: a */
    @NotNull
    public final StorageManager f161013a;

    /* renamed from: b */
    @NotNull
    public final ModuleDescriptor f161014b;

    /* renamed from: c */
    @NotNull
    public final MemoizedFunctionToNotNull<FqName, PackageFragmentDescriptor> f161015c;

    /* renamed from: d */
    @NotNull
    public final MemoizedFunctionToNotNull<C41157a, ClassDescriptor> f161016d;

    /* compiled from: NotFoundClasses.kt */
    @SourceDebugExtension
    public static final class MockClassDescriptor extends ClassDescriptorBase {

        /* renamed from: l */
        public final boolean f161017l;

        /* renamed from: m */
        @NotNull
        public final List<TypeParameterDescriptor> f161018m;

        /* renamed from: n */
        @NotNull
        public final ClassTypeConstructorImpl f161019n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MockClassDescriptor(@NotNull StorageManager storageManager, @NotNull DeclarationDescriptor container, @NotNull Name name, boolean z14, int i14) {
            super(storageManager, container, name, SourceElement.f161032a, false);
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(name, "name");
            this.f161017l = z14;
            IntRange intRangeM123966D = C41123b.m123966D(0, i14);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
            Iterator<Integer> it = intRangeM123966D.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                Annotations annotationsM125012b = Annotations.f161070o0.m125012b();
                Variance variance = Variance.f163859h;
                StringBuilder sb4 = new StringBuilder();
                sb4.append('T');
                sb4.append(iNextInt);
                arrayList.add(TypeParameterDescriptorImpl.m125292R0(this, annotationsM125012b, false, variance, Name.m127885m(sb4.toString()), iNextInt, storageManager));
            }
            this.f161018m = arrayList;
            this.f161019n = new ClassTypeConstructorImpl(this, TypeParameterUtilsKt.m124981g(this), C41080w.m123628d(DescriptorUtilsKt.m128889s(this).mo124917q().m124574i()), storageManager);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* renamed from: A */
        public ClassConstructorDescriptor mo124646A() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* renamed from: I0 */
        public boolean mo124647I0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        @NotNull
        /* renamed from: K0, reason: merged with bridge method [inline-methods] */
        public MemberScope.Empty mo124671u0() {
            return MemberScope.Empty.f163428b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
        @NotNull
        /* renamed from: L0, reason: merged with bridge method [inline-methods] */
        public ClassTypeConstructorImpl mo124665o() {
            return this.f161019n;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
        @NotNull
        /* renamed from: M0, reason: merged with bridge method [inline-methods] */
        public MemberScope.Empty mo124668s0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            return MemberScope.Empty.f163428b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        @NotNull
        /* renamed from: X */
        public Collection<ClassDescriptor> mo124655X() {
            return C41063f.m123527n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
        @NotNull
        public Annotations getAnnotations() {
            return Annotations.f161070o0.m125012b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
        @NotNull
        public DescriptorVisibility getVisibility() {
            DescriptorVisibility PUBLIC = DescriptorVisibilities.f160985e;
            Intrinsics.checkNotNullExpressionValue(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        @NotNull
        /* renamed from: h */
        public ClassKind mo124659h() {
            return ClassKind.f160970e;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* renamed from: i0 */
        public ValueClassRepresentation<SimpleType> mo124661i0() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        public boolean isExternal() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        public boolean isInline() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        /* renamed from: k0 */
        public boolean mo124662k0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        @NotNull
        /* renamed from: l */
        public Modality mo124663l() {
            return Modality.f161004e;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* renamed from: n0 */
        public boolean mo124664n0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        @NotNull
        /* renamed from: p */
        public Collection<ClassConstructorDescriptor> mo124666p() {
            return C41081x.m123629e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* renamed from: p0 */
        public boolean mo124667p0() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
        /* renamed from: t0 */
        public boolean mo124669t0() {
            return false;
        }

        @NotNull
        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
        @NotNull
        /* renamed from: u */
        public List<TypeParameterDescriptor> mo124670u() {
            return this.f161018m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* renamed from: v */
        public boolean mo124672v() {
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
        /* renamed from: v0 */
        public ClassDescriptor mo124673v0() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
        /* renamed from: y */
        public boolean mo124674y() {
            return this.f161017l;
        }
    }

    /* compiled from: NotFoundClasses.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses$a */
    public static final class C41157a {

        /* renamed from: a */
        @NotNull
        public final ClassId f161020a;

        /* renamed from: b */
        @NotNull
        public final List<Integer> f161021b;

        public C41157a(@NotNull ClassId classId, @NotNull List<Integer> typeParametersCount) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            Intrinsics.checkNotNullParameter(typeParametersCount, "typeParametersCount");
            this.f161020a = classId;
            this.f161021b = typeParametersCount;
        }

        @NotNull
        /* renamed from: a */
        public final ClassId m124930a() {
            return this.f161020a;
        }

        @NotNull
        /* renamed from: b */
        public final List<Integer> m124931b() {
            return this.f161021b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C41157a)) {
                return false;
            }
            C41157a c41157a = (C41157a) obj;
            return Intrinsics.m123810e(this.f161020a, c41157a.f161020a) && Intrinsics.m123810e(this.f161021b, c41157a.f161021b);
        }

        public int hashCode() {
            return (this.f161020a.hashCode() * 31) + this.f161021b.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClassRequest(classId=" + this.f161020a + ", typeParametersCount=" + this.f161021b + ')';
        }
    }

    public NotFoundClasses(@NotNull StorageManager storageManager, @NotNull ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.f161013a = storageManager;
        this.f161014b = module;
        this.f161015c = storageManager.mo129363i(new C66056c(this));
        this.f161016d = storageManager.mo129363i(new C66057d(this));
    }

    /* renamed from: c */
    public static final ClassDescriptor m124924c(NotFoundClasses notFoundClasses, C41157a c41157a) {
        PackageFragmentDescriptor packageFragmentDescriptorInvoke;
        Intrinsics.checkNotNullParameter(c41157a, "<destruct>");
        ClassId classIdM124930a = c41157a.m124930a();
        List<Integer> listM124931b = c41157a.m124931b();
        if (classIdM124930a.m127846i()) {
            throw new UnsupportedOperationException("Unresolved local class: " + classIdM124930a);
        }
        ClassId classIdM127842e = classIdM124930a.m127842e();
        if (classIdM127842e == null || (packageFragmentDescriptorInvoke = notFoundClasses.m124926d(classIdM127842e, CollectionsKt.m123343m0(listM124931b, 1))) == null) {
            packageFragmentDescriptorInvoke = notFoundClasses.f161015c.invoke(classIdM124930a.m127843f());
        }
        DeclarationDescriptor declarationDescriptor = packageFragmentDescriptorInvoke;
        boolean zM127847j = classIdM124930a.m127847j();
        StorageManager storageManager = notFoundClasses.f161013a;
        Name nameM127845h = classIdM124930a.m127845h();
        Integer num = (Integer) CollectionsKt.firstOrNull(listM124931b);
        return new MockClassDescriptor(storageManager, declarationDescriptor, nameM127845h, zM127847j, num != null ? num.intValue() : 0);
    }

    /* renamed from: e */
    public static final PackageFragmentDescriptor m124925e(NotFoundClasses notFoundClasses, FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return new EmptyPackageFragmentDescriptor(notFoundClasses.f161014b, fqName);
    }

    @NotNull
    /* renamed from: d */
    public final ClassDescriptor m124926d(@NotNull ClassId classId, @NotNull List<Integer> typeParametersCount) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(typeParametersCount, "typeParametersCount");
        return this.f161016d.invoke(new C41157a(classId, typeParametersCount));
    }
}
