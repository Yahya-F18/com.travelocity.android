package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.google.android.gms.common.ConnectionResult;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class EnumEntrySyntheticClassDescriptor extends ClassDescriptorBase {

    /* renamed from: l */
    public final TypeConstructor f161200l;

    /* renamed from: m */
    public final MemberScope f161201m;

    /* renamed from: n */
    public final NotNullLazyValue<Set<Name>> f161202n;

    /* renamed from: o */
    public final Annotations f161203o;

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor$a */
    public class C41166a extends MemberScopeImpl {

        /* renamed from: b */
        public final MemoizedFunctionToNotNull<Name, Collection<? extends SimpleFunctionDescriptor>> f161204b;

        /* renamed from: c */
        public final MemoizedFunctionToNotNull<Name, Collection<? extends PropertyDescriptor>> f161205c;

        /* renamed from: d */
        public final NotNullLazyValue<Collection<DeclarationDescriptor>> f161206d;

        /* renamed from: e */
        public final /* synthetic */ EnumEntrySyntheticClassDescriptor f161207e;

        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor$a$a */
        public class a implements Function1<Name, Collection<? extends SimpleFunctionDescriptor>> {

            /* renamed from: d */
            public final /* synthetic */ EnumEntrySyntheticClassDescriptor f161208d;

            public a(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor) {
                this.f161208d = enumEntrySyntheticClassDescriptor;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends SimpleFunctionDescriptor> invoke(Name name) {
                return C41166a.this.m125100m(name);
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor$a$b */
        public class b implements Function1<Name, Collection<? extends PropertyDescriptor>> {

            /* renamed from: d */
            public final /* synthetic */ EnumEntrySyntheticClassDescriptor f161210d;

            public b(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor) {
                this.f161210d = enumEntrySyntheticClassDescriptor;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends PropertyDescriptor> invoke(Name name) {
                return C41166a.this.m125101n(name);
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor$a$c */
        public class c implements Function0<Collection<DeclarationDescriptor>> {

            /* renamed from: d */
            public final /* synthetic */ EnumEntrySyntheticClassDescriptor f161212d;

            public c(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor) {
                this.f161212d = enumEntrySyntheticClassDescriptor;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<DeclarationDescriptor> invoke() {
                return C41166a.this.m125099l();
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor$a$d */
        public class d extends NonReportingOverrideStrategy {

            /* renamed from: a */
            public final /* synthetic */ Set f161214a;

            public d(Set set) {
                this.f161214a = set;
            }

            /* renamed from: f */
            public static /* synthetic */ void m125107f(int i14) {
                Object[] objArr = new Object[3];
                if (i14 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i14 != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i14 == 1 || i14 == 2) {
                    objArr[2] = "conflict";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
            /* renamed from: a */
            public void mo125108a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
                if (callableMemberDescriptor == null) {
                    m125107f(0);
                }
                OverridingUtil.m128649K(callableMemberDescriptor, null);
                this.f161214a.add(callableMemberDescriptor);
            }

            @Override // kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
            /* renamed from: e */
            public void mo125109e(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull CallableMemberDescriptor callableMemberDescriptor2) {
                if (callableMemberDescriptor == null) {
                    m125107f(1);
                }
                if (callableMemberDescriptor2 == null) {
                    m125107f(2);
                }
            }
        }

        public C41166a(@NotNull EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor, StorageManager storageManager) {
            if (storageManager == null) {
                m125089h(0);
            }
            this.f161207e = enumEntrySyntheticClassDescriptor;
            this.f161204b = storageManager.mo129363i(new a(enumEntrySyntheticClassDescriptor));
            this.f161205c = storageManager.mo129363i(new b(enumEntrySyntheticClassDescriptor));
            this.f161206d = storageManager.mo129359e(new c(enumEntrySyntheticClassDescriptor));
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static /* synthetic */ void m125089h(int r13) {
            /*
                Method dump skipped, instructions count: 346
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor.C41166a.m125089h(int):void");
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: a */
        public Set<Name> mo125093a() {
            Set<Name> set = (Set) this.f161207e.f161202n.invoke();
            if (set == null) {
                m125089h(17);
            }
            return set;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: b */
        public Collection<? extends SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
            if (name == null) {
                m125089h(5);
            }
            if (lookupLocation == null) {
                m125089h(6);
            }
            Collection<? extends SimpleFunctionDescriptor> collectionInvoke = this.f161204b.invoke(name);
            if (collectionInvoke == null) {
                m125089h(7);
            }
            return collectionInvoke;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: c */
        public Collection<? extends PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
            if (name == null) {
                m125089h(1);
            }
            if (lookupLocation == null) {
                m125089h(2);
            }
            Collection<? extends PropertyDescriptor> collectionInvoke = this.f161205c.invoke(name);
            if (collectionInvoke == null) {
                m125089h(3);
            }
            return collectionInvoke;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: d */
        public Set<Name> mo125096d() {
            Set<Name> set = (Set) this.f161207e.f161202n.invoke();
            if (set == null) {
                m125089h(19);
            }
            return set;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: e */
        public Set<Name> mo125097e() {
            Set<Name> set = Collections.EMPTY_SET;
            if (set == null) {
                m125089h(18);
            }
            return set;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
        @NotNull
        /* renamed from: g */
        public Collection<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter descriptorKindFilter, @NotNull Function1<? super Name, Boolean> function1) {
            if (descriptorKindFilter == null) {
                m125089h(13);
            }
            if (function1 == null) {
                m125089h(14);
            }
            Collection<DeclarationDescriptor> collectionInvoke = this.f161206d.invoke();
            if (collectionInvoke == null) {
                m125089h(15);
            }
            return collectionInvoke;
        }

        @NotNull
        /* renamed from: l */
        public final Collection<DeclarationDescriptor> m125099l() {
            HashSet hashSet = new HashSet();
            for (Name name : (Set) this.f161207e.f161202n.invoke()) {
                NoLookupLocation noLookupLocation = NoLookupLocation.f161480s;
                hashSet.addAll(mo125094b(name, noLookupLocation));
                hashSet.addAll(mo125095c(name, noLookupLocation));
            }
            return hashSet;
        }

        @NotNull
        /* renamed from: m */
        public final Collection<? extends SimpleFunctionDescriptor> m125100m(@NotNull Name name) {
            if (name == null) {
                m125089h(8);
            }
            return m125103p(name, m125102o().mo125094b(name, NoLookupLocation.f161480s));
        }

        @NotNull
        /* renamed from: n */
        public final Collection<? extends PropertyDescriptor> m125101n(@NotNull Name name) {
            if (name == null) {
                m125089h(4);
            }
            return m125103p(name, m125102o().mo125095c(name, NoLookupLocation.f161480s));
        }

        @NotNull
        /* renamed from: o */
        public final MemberScope m125102o() {
            MemberScope memberScopeMo126073s = this.f161207e.mo124665o().mo125053f().iterator().next().mo126073s();
            if (memberScopeMo126073s == null) {
                m125089h(9);
            }
            return memberScopeMo126073s;
        }

        @NotNull
        /* renamed from: p */
        public final <D extends CallableMemberDescriptor> Collection<? extends D> m125103p(@NotNull Name name, @NotNull Collection<? extends D> collection) {
            if (name == null) {
                m125089h(10);
            }
            if (collection == null) {
                m125089h(11);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            OverridingUtil.f163284f.m128679v(name, collection, Collections.EMPTY_SET, this.f161207e, new d(linkedHashSet));
            return linkedHashSet;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumEntrySyntheticClassDescriptor(@NotNull StorageManager storageManager, @NotNull ClassDescriptor classDescriptor, @NotNull KotlinType kotlinType, @NotNull Name name, @NotNull NotNullLazyValue<Set<Name>> notNullLazyValue, @NotNull Annotations annotations, @NotNull SourceElement sourceElement) {
        super(storageManager, classDescriptor, name, sourceElement, false);
        if (storageManager == null) {
            m125086H0(6);
        }
        if (classDescriptor == null) {
            m125086H0(7);
        }
        if (kotlinType == null) {
            m125086H0(8);
        }
        if (name == null) {
            m125086H0(9);
        }
        if (notNullLazyValue == null) {
            m125086H0(10);
        }
        if (annotations == null) {
            m125086H0(11);
        }
        if (sourceElement == null) {
            m125086H0(12);
        }
        this.f161203o = annotations;
        this.f161200l = new ClassTypeConstructorImpl(this, Collections.EMPTY_LIST, Collections.singleton(kotlinType), storageManager);
        this.f161201m = new C41166a(this, storageManager);
        this.f161202n = notNullLazyValue;
    }

    /* renamed from: H0 */
    private static /* synthetic */ void m125086H0(int i14) {
        String str;
        int i15;
        switch (i14) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i14) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                i15 = 2;
                break;
            default:
                i15 = 3;
                break;
        }
        Object[] objArr = new Object[i15];
        switch (i14) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i14) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i14) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i14) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @NotNull
    /* renamed from: L0 */
    public static EnumEntrySyntheticClassDescriptor m125088L0(@NotNull StorageManager storageManager, @NotNull ClassDescriptor classDescriptor, @NotNull Name name, @NotNull NotNullLazyValue<Set<Name>> notNullLazyValue, @NotNull Annotations annotations, @NotNull SourceElement sourceElement) {
        if (storageManager == null) {
            m125086H0(0);
        }
        if (classDescriptor == null) {
            m125086H0(1);
        }
        if (name == null) {
            m125086H0(2);
        }
        if (notNullLazyValue == null) {
            m125086H0(3);
        }
        if (annotations == null) {
            m125086H0(4);
        }
        if (sourceElement == null) {
            m125086H0(5);
        }
        return new EnumEntrySyntheticClassDescriptor(storageManager, classDescriptor, classDescriptor.mo124825t(), name, notNullLazyValue, annotations, sourceElement);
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
    /* renamed from: X */
    public Collection<ClassDescriptor> mo124655X() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m125086H0(23);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        Annotations annotations = this.f161203o;
        if (annotations == null) {
            m125086H0(21);
        }
        return annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility descriptorVisibility = DescriptorVisibilities.f160985e;
        if (descriptorVisibility == null) {
            m125086H0(20);
        }
        return descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: h */
    public ClassKind mo124659h() {
        ClassKind classKind = ClassKind.f160973h;
        if (classKind == null) {
            m125086H0(18);
        }
        return classKind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: i0 */
    public ValueClassRepresentation<SimpleType> mo124661i0() {
        return null;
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
        Modality modality = Modality.f161004e;
        if (modality == null) {
            m125086H0(19);
        }
        return modality;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: n0 */
    public boolean mo124664n0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: o */
    public TypeConstructor mo124665o() {
        TypeConstructor typeConstructor = this.f161200l;
        if (typeConstructor == null) {
            m125086H0(17);
        }
        return typeConstructor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: p */
    public Collection<ClassConstructorDescriptor> mo124666p() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m125086H0(16);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: p0 */
    public boolean mo124667p0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    @NotNull
    /* renamed from: s0 */
    public MemberScope mo124668s0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m125086H0(13);
        }
        MemberScope memberScope = this.f161201m;
        if (memberScope == null) {
            m125086H0(14);
        }
        return memberScope;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: t0 */
    public boolean mo124669t0() {
        return false;
    }

    public String toString() {
        return "enum entry " + getName();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    @NotNull
    /* renamed from: u */
    public List<TypeParameterDescriptor> mo124670u() {
        List<TypeParameterDescriptor> list = Collections.EMPTY_LIST;
        if (list == null) {
            m125086H0(22);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: u0 */
    public MemberScope mo124671u0() {
        MemberScope.Empty empty = MemberScope.Empty.f163428b;
        if (empty == null) {
            m125086H0(15);
        }
        return empty;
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
        return false;
    }
}
