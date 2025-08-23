package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import ru3.C66055b;

/* compiled from: findClassInModule.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class FindClassInModuleKt {
    /* renamed from: b */
    public static final ClassDescriptor m124876b(@NotNull ModuleDescriptor moduleDescriptor, @NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        ClassifierDescriptor classifierDescriptorM124877c = m124877c(moduleDescriptor, classId);
        if (classifierDescriptorM124877c instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorM124877c;
        }
        return null;
    }

    /* renamed from: c */
    public static final ClassifierDescriptor m124877c(@NotNull ModuleDescriptor moduleDescriptor, @NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        ModuleDescriptor moduleDescriptorM128787a = ResolutionAnchorProviderKt.m128787a(moduleDescriptor);
        if (moduleDescriptorM128787a == null) {
            PackageViewDescriptor packageViewDescriptorMo124914O = moduleDescriptor.mo124914O(classId.m127843f());
            List<Name> listM127857f = classId.m127844g().m127857f();
            Intrinsics.checkNotNullExpressionValue(listM127857f, "pathSegments(...)");
            MemberScope memberScopeMo124947s = packageViewDescriptorMo124914O.mo124947s();
            Object objV0 = CollectionsKt.m123361v0(listM127857f);
            Intrinsics.checkNotNullExpressionValue(objV0, "first(...)");
            ClassifierDescriptor classifierDescriptorMo125812f = memberScopeMo124947s.mo125812f((Name) objV0, NoLookupLocation.f161482u);
            if (classifierDescriptorMo125812f == null) {
                return null;
            }
            for (Name name : listM127857f.subList(1, listM127857f.size())) {
                if (!(classifierDescriptorMo125812f instanceof ClassDescriptor)) {
                    return null;
                }
                MemberScope memberScopeMo124821H = ((ClassDescriptor) classifierDescriptorMo125812f).mo124821H();
                Intrinsics.m123812g(name);
                ClassifierDescriptor classifierDescriptorMo125812f2 = memberScopeMo124821H.mo125812f(name, NoLookupLocation.f161482u);
                classifierDescriptorMo125812f = classifierDescriptorMo125812f2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo125812f2 : null;
                if (classifierDescriptorMo125812f == null) {
                    return null;
                }
            }
            return classifierDescriptorMo125812f;
        }
        PackageViewDescriptor packageViewDescriptorMo124914O2 = moduleDescriptorM128787a.mo124914O(classId.m127843f());
        List<Name> listM127857f2 = classId.m127844g().m127857f();
        Intrinsics.checkNotNullExpressionValue(listM127857f2, "pathSegments(...)");
        MemberScope memberScopeMo124947s2 = packageViewDescriptorMo124914O2.mo124947s();
        Object objV02 = CollectionsKt.m123361v0(listM127857f2);
        Intrinsics.checkNotNullExpressionValue(objV02, "first(...)");
        ClassifierDescriptor classifierDescriptorMo125812f3 = memberScopeMo124947s2.mo125812f((Name) objV02, NoLookupLocation.f161482u);
        if (classifierDescriptorMo125812f3 == null) {
            classifierDescriptorMo125812f3 = null;
            break;
        }
        for (Name name2 : listM127857f2.subList(1, listM127857f2.size())) {
            if (classifierDescriptorMo125812f3 instanceof ClassDescriptor) {
                MemberScope memberScopeMo124821H2 = ((ClassDescriptor) classifierDescriptorMo125812f3).mo124821H();
                Intrinsics.m123812g(name2);
                ClassifierDescriptor classifierDescriptorMo125812f4 = memberScopeMo124821H2.mo125812f(name2, NoLookupLocation.f161482u);
                classifierDescriptorMo125812f3 = classifierDescriptorMo125812f4 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo125812f4 : null;
                if (classifierDescriptorMo125812f3 != null) {
                }
            }
            classifierDescriptorMo125812f3 = null;
        }
        if (classifierDescriptorMo125812f3 != null) {
            return classifierDescriptorMo125812f3;
        }
        PackageViewDescriptor packageViewDescriptorMo124914O3 = moduleDescriptor.mo124914O(classId.m127843f());
        List<Name> listM127857f3 = classId.m127844g().m127857f();
        Intrinsics.checkNotNullExpressionValue(listM127857f3, "pathSegments(...)");
        MemberScope memberScopeMo124947s3 = packageViewDescriptorMo124914O3.mo124947s();
        Object objV03 = CollectionsKt.m123361v0(listM127857f3);
        Intrinsics.checkNotNullExpressionValue(objV03, "first(...)");
        ClassifierDescriptor classifierDescriptorMo125812f5 = memberScopeMo124947s3.mo125812f((Name) objV03, NoLookupLocation.f161482u);
        if (classifierDescriptorMo125812f5 == null) {
            return null;
        }
        for (Name name3 : listM127857f3.subList(1, listM127857f3.size())) {
            if (!(classifierDescriptorMo125812f5 instanceof ClassDescriptor)) {
                return null;
            }
            MemberScope memberScopeMo124821H3 = ((ClassDescriptor) classifierDescriptorMo125812f5).mo124821H();
            Intrinsics.m123812g(name3);
            ClassifierDescriptor classifierDescriptorMo125812f6 = memberScopeMo124821H3.mo125812f(name3, NoLookupLocation.f161482u);
            classifierDescriptorMo125812f5 = classifierDescriptorMo125812f6 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo125812f6 : null;
            if (classifierDescriptorMo125812f5 == null) {
                return null;
            }
        }
        return classifierDescriptorMo125812f5;
    }

    @NotNull
    /* renamed from: d */
    public static final ClassDescriptor m124878d(@NotNull ModuleDescriptor moduleDescriptor, @NotNull ClassId classId, @NotNull NotFoundClasses notFoundClasses) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        ClassDescriptor classDescriptorM124876b = m124876b(moduleDescriptor, classId);
        return classDescriptorM124876b != null ? classDescriptorM124876b : notFoundClasses.m124926d(classId, SequencesKt___SequencesKt.m130130J(SequencesKt___SequencesKt.m130121A(SequencesKt__SequencesKt.m130115i(classId, new PropertyReference1() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt.a
            @Override // kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassId) obj).m127842e();
            }

            @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
            public String getName() {
                return "outerClassId";
            }

            @Override // kotlin.jvm.internal.CallableReference
            public KDeclarationContainer getOwner() {
                return Reflection.m123839c(ClassId.class);
            }

            @Override // kotlin.jvm.internal.CallableReference
            public String getSignature() {
                return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
            }
        }), C66055b.f265284d)));
    }

    /* renamed from: e */
    public static final int m124879e(ClassId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    /* renamed from: f */
    public static final TypeAliasDescriptor m124880f(@NotNull ModuleDescriptor moduleDescriptor, @NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        ClassifierDescriptor classifierDescriptorM124877c = m124877c(moduleDescriptor, classId);
        if (classifierDescriptorM124877c instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorM124877c;
        }
        return null;
    }
}
