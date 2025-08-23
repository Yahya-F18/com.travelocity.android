package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class LazySubstitutingClassDescriptor extends ModuleAwareClassDescriptor {

    /* renamed from: e */
    public final ModuleAwareClassDescriptor f161278e;

    /* renamed from: f */
    public final TypeSubstitutor f161279f;

    /* renamed from: g */
    public TypeSubstitutor f161280g;

    /* renamed from: h */
    public List<TypeParameterDescriptor> f161281h;

    /* renamed from: i */
    public List<TypeParameterDescriptor> f161282i;

    /* renamed from: j */
    public TypeConstructor f161283j;

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazySubstitutingClassDescriptor$a */
    public class C41169a implements Function1<TypeParameterDescriptor, Boolean> {
        public C41169a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(TypeParameterDescriptor typeParameterDescriptor) {
            return Boolean.valueOf(!typeParameterDescriptor.mo124971F());
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazySubstitutingClassDescriptor$b */
    public class C41170b implements Function1<SimpleType, SimpleType> {
        public C41170b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleType invoke(SimpleType simpleType) {
            return LazySubstitutingClassDescriptor.this.m125179M0(simpleType);
        }
    }

    public LazySubstitutingClassDescriptor(ModuleAwareClassDescriptor moduleAwareClassDescriptor, TypeSubstitutor typeSubstitutor) {
        this.f161278e = moduleAwareClassDescriptor;
        this.f161279f = typeSubstitutor;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void m125175H0(int r15) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazySubstitutingClassDescriptor.m125175H0(int):void");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: A */
    public ClassConstructorDescriptor mo124646A() {
        return this.f161278e.mo124646A();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: H */
    public MemberScope mo124821H() {
        MemberScope memberScopeMo124821H = this.f161278e.mo124821H();
        if (memberScopeMo124821H == null) {
            m125175H0(28);
        }
        return memberScopeMo124821H;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: I */
    public MemberScope mo124822I() {
        MemberScope memberScopeMo124668s0 = mo124668s0(DescriptorUtilsKt.m128888r(DescriptorUtils.m128603g(this.f161278e)));
        if (memberScopeMo124668s0 == null) {
            m125175H0(12);
        }
        return memberScopeMo124668s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: I0 */
    public boolean mo124647I0() {
        return this.f161278e.mo124647I0();
    }

    /* renamed from: K0 */
    public final TypeSubstitutor m125177K0() {
        if (this.f161280g == null) {
            if (this.f161279f.m129687k()) {
                this.f161280g = this.f161279f;
            } else {
                List<TypeParameterDescriptor> parameters = this.f161278e.mo124665o().getParameters();
                this.f161281h = new ArrayList(parameters.size());
                this.f161280g = DescriptorSubstitutor.m129494b(parameters, this.f161279f.m129686j(), this, this.f161281h);
                this.f161282i = CollectionsKt.m123353r0(this.f161281h, new C41169a());
            }
        }
        return this.f161280g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    @NotNull
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo124820c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m125175H0(23);
        }
        return typeSubstitutor.m129687k() ? this : new LazySubstitutingClassDescriptor(this, TypeSubstitutor.m129682h(typeSubstitutor.m129686j(), m125177K0().m129686j()));
    }

    /* renamed from: M0 */
    public final SimpleType m125179M0(SimpleType simpleType) {
        return (simpleType == null || this.f161279f.m129687k()) ? simpleType : (SimpleType) m125177K0().m129690p(simpleType, Variance.f163859h);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: W */
    public ReceiverParameterDescriptor mo124823W() {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: X */
    public Collection<ClassDescriptor> mo124655X() {
        Collection<ClassDescriptor> collectionMo124655X = this.f161278e.mo124655X();
        if (collectionMo124655X == null) {
            m125175H0(31);
        }
        return collectionMo124655X;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d14) {
        return declarationDescriptorVisitor.mo124834a(this, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: b */
    public DeclarationDescriptor mo124658b() {
        DeclarationDescriptor declarationDescriptorMo124658b = this.f161278e.mo124658b();
        if (declarationDescriptorMo124658b == null) {
            m125175H0(22);
        }
        return declarationDescriptorMo124658b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        Annotations annotations = this.f161278e.getAnnotations();
        if (annotations == null) {
            m125175H0(19);
        }
        return annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    @NotNull
    public Name getName() {
        Name name = this.f161278e.getName();
        if (name == null) {
            m125175H0(20);
        }
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility visibility = this.f161278e.getVisibility();
        if (visibility == null) {
            m125175H0(27);
        }
        return visibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: h */
    public ClassKind mo124659h() {
        ClassKind classKindMo124659h = this.f161278e.mo124659h();
        if (classKindMo124659h == null) {
            m125175H0(25);
        }
        return classKindMo124659h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    @NotNull
    /* renamed from: i */
    public SourceElement mo124660i() {
        SourceElement sourceElement = SourceElement.f161032a;
        if (sourceElement == null) {
            m125175H0(29);
        }
        return sourceElement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: i0 */
    public ValueClassRepresentation<SimpleType> mo124661i0() {
        ValueClassRepresentation<SimpleType> valueClassRepresentationMo124661i0 = this.f161278e.mo124661i0();
        if (valueClassRepresentationMo124661i0 == null) {
            return null;
        }
        return valueClassRepresentationMo124661i0.m124985b(new C41170b());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return this.f161278e.isExternal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return this.f161278e.isInline();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: k0 */
    public boolean mo124662k0() {
        return this.f161278e.mo124662k0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    @NotNull
    /* renamed from: l */
    public Modality mo124663l() {
        Modality modalityMo124663l = this.f161278e.mo124663l();
        if (modalityMo124663l == null) {
            m125175H0(26);
        }
        return modalityMo124663l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: l0 */
    public List<ReceiverParameterDescriptor> mo124824l0() {
        List<ReceiverParameterDescriptor> list = Collections.EMPTY_LIST;
        if (list == null) {
            m125175H0(17);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: n0 */
    public boolean mo124664n0() {
        return this.f161278e.mo124664n0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: o */
    public TypeConstructor mo124665o() {
        TypeConstructor typeConstructorMo124665o = this.f161278e.mo124665o();
        if (this.f161279f.m129687k()) {
            if (typeConstructorMo124665o == null) {
                m125175H0(0);
            }
            return typeConstructorMo124665o;
        }
        if (this.f161283j == null) {
            TypeSubstitutor typeSubstitutorM125177K0 = m125177K0();
            Collection<KotlinType> collectionMo125053f = typeConstructorMo124665o.mo125053f();
            ArrayList arrayList = new ArrayList(collectionMo125053f.size());
            Iterator<KotlinType> it = collectionMo125053f.iterator();
            while (it.hasNext()) {
                arrayList.add(typeSubstitutorM125177K0.m129690p(it.next(), Variance.f163859h));
            }
            this.f161283j = new ClassTypeConstructorImpl(this, this.f161281h, arrayList, LockBasedStorageManager.f163697e);
        }
        TypeConstructor typeConstructor = this.f161283j;
        if (typeConstructor == null) {
            m125175H0(1);
        }
        return typeConstructor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: p */
    public Collection<ClassConstructorDescriptor> mo124666p() {
        Collection<ClassConstructorDescriptor> collectionMo124666p = this.f161278e.mo124666p();
        ArrayList arrayList = new ArrayList(collectionMo124666p.size());
        for (ClassConstructorDescriptor classConstructorDescriptor : collectionMo124666p) {
            arrayList.add(((ClassConstructorDescriptor) classConstructorDescriptor.mo124884n().mo124893i(classConstructorDescriptor.mo125214K0()).mo124901q(classConstructorDescriptor.mo124663l()).mo124900p(classConstructorDescriptor.getVisibility()).mo124903s(classConstructorDescriptor.mo124818h()).mo124894j(false).build()).mo124820c(m125177K0()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: p0 */
    public boolean mo124667p0() {
        return this.f161278e.mo124667p0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    @NotNull
    /* renamed from: r0 */
    public MemberScope mo125030r0(@NotNull TypeSubstitution typeSubstitution, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution == null) {
            m125175H0(5);
        }
        if (kotlinTypeRefiner == null) {
            m125175H0(6);
        }
        MemberScope memberScopeMo125030r0 = this.f161278e.mo125030r0(typeSubstitution, kotlinTypeRefiner);
        if (!this.f161279f.m129687k()) {
            return new SubstitutingScope(memberScopeMo125030r0, m125177K0());
        }
        if (memberScopeMo125030r0 == null) {
            m125175H0(7);
        }
        return memberScopeMo125030r0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    @NotNull
    /* renamed from: s0 */
    public MemberScope mo124668s0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m125175H0(13);
        }
        MemberScope memberScopeMo124668s0 = this.f161278e.mo124668s0(kotlinTypeRefiner);
        if (!this.f161279f.m129687k()) {
            return new SubstitutingScope(memberScopeMo124668s0, m125177K0());
        }
        if (memberScopeMo124668s0 == null) {
            m125175H0(14);
        }
        return memberScopeMo124668s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: t */
    public SimpleType mo124825t() {
        SimpleType simpleTypeM129545o = KotlinTypeFactory.m129545o(DefaultTypeAttributeTranslator.f163750a.mo129483a(getAnnotations(), null, null), mo124665o(), TypeUtils.m129705g(mo124665o().getParameters()), false, mo124822I());
        if (simpleTypeM129545o == null) {
            m125175H0(16);
        }
        return simpleTypeM129545o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: t0 */
    public boolean mo124669t0() {
        return this.f161278e.mo124669t0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    @NotNull
    /* renamed from: u */
    public List<TypeParameterDescriptor> mo124670u() {
        m125177K0();
        List<TypeParameterDescriptor> list = this.f161282i;
        if (list == null) {
            m125175H0(30);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: u0 */
    public MemberScope mo124671u0() {
        MemberScope memberScopeMo124671u0 = this.f161278e.mo124671u0();
        if (memberScopeMo124671u0 == null) {
            m125175H0(15);
        }
        return memberScopeMo124671u0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: v */
    public boolean mo124672v() {
        return this.f161278e.mo124672v();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: v0 */
    public ClassDescriptor mo124673v0() {
        return this.f161278e.mo124673v0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* renamed from: y */
    public boolean mo124674y() {
        return this.f161278e.mo124674y();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: y0 */
    public MemberScope mo124826y0(@NotNull TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            m125175H0(10);
        }
        MemberScope memberScopeMo125030r0 = mo125030r0(typeSubstitution, DescriptorUtilsKt.m128888r(DescriptorUtils.m128603g(this)));
        if (memberScopeMo125030r0 == null) {
            m125175H0(11);
        }
        return memberScopeMo125030r0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    public ClassDescriptor mo125214K0() {
        ClassDescriptor classDescriptorMo124810a = this.f161278e.mo125214K0();
        if (classDescriptorMo124810a == null) {
            m125175H0(21);
        }
        return classDescriptorMo124810a;
    }
}
