package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import tu3.C74182a;
import tu3.C74183b;
import tu3.C74184c;

/* compiled from: AbstractTypeAliasDescriptor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class AbstractTypeAliasDescriptor extends DeclarationDescriptorNonRootImpl implements TypeAliasDescriptor {

    /* renamed from: m */
    public static final /* synthetic */ KProperty<Object>[] f161164m = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(AbstractTypeAliasDescriptor.class), "constructors", "getConstructors()Ljava/util/Collection;"))};

    /* renamed from: h */
    @NotNull
    public final StorageManager f161165h;

    /* renamed from: i */
    @NotNull
    public final DescriptorVisibility f161166i;

    /* renamed from: j */
    @NotNull
    public final NotNullLazyValue f161167j;

    /* renamed from: k */
    public List<? extends TypeParameterDescriptor> f161168k;

    /* renamed from: l */
    @NotNull
    public final AbstractTypeAliasDescriptor$typeConstructor$1 f161169l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$typeConstructor$1] */
    public AbstractTypeAliasDescriptor(@NotNull StorageManager storageManager, @NotNull DeclarationDescriptor containingDeclaration, @NotNull Annotations annotations, @NotNull Name name, @NotNull SourceElement sourceElement, @NotNull DescriptorVisibility visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        Intrinsics.checkNotNullParameter(visibilityImpl, "visibilityImpl");
        this.f161165h = storageManager;
        this.f161166i = visibilityImpl;
        this.f161167j = storageManager.mo129359e(new C74182a(this));
        this.f161169l = new TypeConstructor() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$typeConstructor$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* renamed from: a */
            public TypeConstructor mo125051a(KotlinTypeRefiner kotlinTypeRefiner) {
                Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* renamed from: d */
            public boolean mo124678d() {
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public TypeAliasDescriptor mo124677c() {
                return this.f161170a;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* renamed from: f */
            public Collection<KotlinType> mo125053f() {
                Collection<KotlinType> collectionMo125053f = mo124677c().mo124968B0().mo128792M0().mo125053f();
                Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
                return collectionMo125053f;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            public List<TypeParameterDescriptor> getParameters() {
                return this.f161170a.mo125048R0();
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* renamed from: q */
            public KotlinBuiltIns mo125054q() {
                return DescriptorUtilsKt.m128883m(mo124677c());
            }

            public String toString() {
                return "[typealias " + mo124677c().getName().m127888b() + ']';
            }
        };
    }

    /* renamed from: N0 */
    public static final SimpleType m125041N0(AbstractTypeAliasDescriptor abstractTypeAliasDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
        ClassifierDescriptor classifierDescriptorMo129816f = kotlinTypeRefiner.mo129816f(abstractTypeAliasDescriptor);
        if (classifierDescriptorMo129816f != null) {
            return classifierDescriptorMo129816f.mo124825t();
        }
        return null;
    }

    /* renamed from: O0 */
    public static final Collection m125042O0(AbstractTypeAliasDescriptor abstractTypeAliasDescriptor) {
        return abstractTypeAliasDescriptor.m125047Q0();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: T0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Boolean m125043T0(kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor r1, kotlin.reflect.jvm.internal.impl.types.UnwrappedType r2) {
        /*
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            boolean r0 = kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt.m129553a(r2)
            if (r0 != 0) goto L23
            kotlin.reflect.jvm.internal.impl.types.TypeConstructor r2 = r2.mo128792M0()
            kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor r2 = r2.mo124677c()
            boolean r0 = r2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
            if (r0 == 0) goto L23
            kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor r2 = (kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor) r2
            kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r2 = r2.mo124658b()
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r1)
            if (r1 != 0) goto L23
            r1 = 1
            goto L24
        L23:
            r1 = 0
        L24:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor.m125043T0(kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor, kotlin.reflect.jvm.internal.impl.types.UnwrappedType):java.lang.Boolean");
    }

    @NotNull
    /* renamed from: M0 */
    public final SimpleType m125045M0() {
        MemberScope memberScopeMo124822I;
        ClassDescriptor classDescriptorMo124970m = mo124970m();
        if (classDescriptorMo124970m == null || (memberScopeMo124822I = classDescriptorMo124970m.mo124822I()) == null) {
            memberScopeMo124822I = MemberScope.Empty.f163428b;
        }
        SimpleType simpleTypeM129719u = TypeUtils.m129719u(this, memberScopeMo124822I, new C74184c(this));
        Intrinsics.checkNotNullExpressionValue(simpleTypeM129719u, "makeUnsubstitutedType(...)");
        return simpleTypeM129719u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo124810a() {
        DeclarationDescriptorWithSource declarationDescriptorWithSourceMo124810a = super.mo124810a();
        Intrinsics.m123813h(declarationDescriptorWithSourceMo124810a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (TypeAliasDescriptor) declarationDescriptorWithSourceMo124810a;
    }

    @NotNull
    /* renamed from: Q0 */
    public final Collection<TypeAliasConstructorDescriptor> m125047Q0() {
        ClassDescriptor classDescriptorMo124970m = mo124970m();
        if (classDescriptorMo124970m == null) {
            return C41063f.m123527n();
        }
        Collection<ClassConstructorDescriptor> collectionMo124666p = classDescriptorMo124970m.mo124666p();
        Intrinsics.checkNotNullExpressionValue(collectionMo124666p, "getConstructors(...)");
        ArrayList arrayList = new ArrayList();
        for (ClassConstructorDescriptor classConstructorDescriptor : collectionMo124666p) {
            TypeAliasConstructorDescriptorImpl.Companion companion = TypeAliasConstructorDescriptorImpl.f161365L;
            StorageManager storageManager = this.f161165h;
            Intrinsics.m123812g(classConstructorDescriptor);
            TypeAliasConstructorDescriptor typeAliasConstructorDescriptorM125288b = companion.m125288b(storageManager, this, classConstructorDescriptor);
            if (typeAliasConstructorDescriptorM125288b != null) {
                arrayList.add(typeAliasConstructorDescriptorM125288b);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: R0 */
    public abstract List<TypeParameterDescriptor> mo125048R0();

    /* renamed from: S0 */
    public final void m125049S0(@NotNull List<? extends TypeParameterDescriptor> declaredTypeParameters) {
        Intrinsics.checkNotNullParameter(declaredTypeParameters, "declaredTypeParameters");
        this.f161168k = declaredTypeParameters;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(@NotNull DeclarationDescriptorVisitor<R, D> visitor, D d14) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return visitor.mo124840i(this, d14);
    }

    @NotNull
    /* renamed from: f0 */
    public final StorageManager m125050f0() {
        return this.f161165h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    public DescriptorVisibility getVisibility() {
        return this.f161166i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: k0 */
    public boolean mo124662k0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: o */
    public TypeConstructor mo124665o() {
        return this.f161169l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: t0 */
    public boolean mo124669t0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl
    @NotNull
    public String toString() {
        return "typealias " + getName().m127888b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    @NotNull
    /* renamed from: u */
    public List<TypeParameterDescriptor> mo124670u() {
        List list = this.f161168k;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w("declaredTypeParametersImpl");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* renamed from: y */
    public boolean mo124674y() {
        return TypeUtils.m129701c(mo124968B0(), new C74183b(this));
    }
}
