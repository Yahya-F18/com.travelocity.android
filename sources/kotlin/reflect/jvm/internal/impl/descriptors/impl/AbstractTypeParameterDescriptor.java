package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public abstract class AbstractTypeParameterDescriptor extends DeclarationDescriptorNonRootImpl implements TypeParameterDescriptor {

    /* renamed from: h */
    public final Variance f161171h;

    /* renamed from: i */
    public final boolean f161172i;

    /* renamed from: j */
    public final int f161173j;

    /* renamed from: k */
    public final NotNullLazyValue<TypeConstructor> f161174k;

    /* renamed from: l */
    public final NotNullLazyValue<SimpleType> f161175l;

    /* renamed from: m */
    public final StorageManager f161176m;

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor$a */
    public class C41163a implements Function0<TypeConstructor> {

        /* renamed from: d */
        public final /* synthetic */ StorageManager f161177d;

        /* renamed from: e */
        public final /* synthetic */ SupertypeLoopChecker f161178e;

        public C41163a(StorageManager storageManager, SupertypeLoopChecker supertypeLoopChecker) {
            this.f161177d = storageManager;
            this.f161178e = supertypeLoopChecker;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TypeConstructor invoke() {
            return new C41165c(AbstractTypeParameterDescriptor.this, this.f161177d, this.f161178e);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor$b */
    public class C41164b implements Function0<SimpleType> {

        /* renamed from: d */
        public final /* synthetic */ Name f161180d;

        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor$b$a */
        public class a implements Function0<MemberScope> {
            public a() {
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MemberScope invoke() {
                return TypeIntersectionScope.m128998m("Scope for type parameter " + C41164b.this.f161180d.m127888b(), AbstractTypeParameterDescriptor.this.getUpperBounds());
            }
        }

        public C41164b(Name name) {
            this.f161180d = name;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleType invoke() {
            return KotlinTypeFactory.m129545o(TypeAttributes.f163804e.m129618j(), AbstractTypeParameterDescriptor.this.mo124665o(), Collections.EMPTY_LIST, false, new LazyScopeAdapter(new a()));
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor$c */
    public class C41165c extends AbstractTypeConstructor {

        /* renamed from: d */
        public final SupertypeLoopChecker f161183d;

        /* renamed from: e */
        public final /* synthetic */ AbstractTypeParameterDescriptor f161184e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41165c(@NotNull AbstractTypeParameterDescriptor abstractTypeParameterDescriptor, StorageManager storageManager, SupertypeLoopChecker supertypeLoopChecker) {
            super(storageManager);
            if (storageManager == null) {
                m125062H(0);
            }
            this.f161184e = abstractTypeParameterDescriptor;
            this.f161183d = supertypeLoopChecker;
        }

        /* renamed from: H */
        public static /* synthetic */ void m125062H(int i14) {
            String str = (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4 || i14 == 5 || i14 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4 || i14 == 5 || i14 == 8) ? 2 : 3];
            switch (i14) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i14 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i14 == 2) {
                objArr[1] = "getParameters";
            } else if (i14 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i14 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i14 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i14 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i14) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i14 != 1 && i14 != 2 && i14 != 3 && i14 != 4 && i14 != 5 && i14 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        /* renamed from: c */
        public ClassifierDescriptor mo124677c() {
            AbstractTypeParameterDescriptor abstractTypeParameterDescriptor = this.f161184e;
            if (abstractTypeParameterDescriptor == null) {
                m125062H(3);
            }
            return abstractTypeParameterDescriptor;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* renamed from: d */
        public boolean mo124678d() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        public List<TypeParameterDescriptor> getParameters() {
            List<TypeParameterDescriptor> list = Collections.EMPTY_LIST;
            if (list == null) {
                m125062H(2);
            }
            return list;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor
        /* renamed from: h */
        public boolean mo125063h(@NotNull ClassifierDescriptor classifierDescriptor) {
            if (classifierDescriptor == null) {
                m125062H(9);
            }
            return (classifierDescriptor instanceof TypeParameterDescriptor) && DescriptorEquivalenceForOverrides.f163268a.m128562m(this.f161184e, (TypeParameterDescriptor) classifierDescriptor, true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        /* renamed from: q */
        public KotlinBuiltIns mo125054q() {
            KotlinBuiltIns kotlinBuiltInsM128883m = DescriptorUtilsKt.m128883m(this.f161184e);
            if (kotlinBuiltInsM128883m == null) {
                m125062H(4);
            }
            return kotlinBuiltInsM128883m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: r */
        public Collection<KotlinType> mo124679r() {
            List<KotlinType> listMo125058L0 = this.f161184e.mo125058L0();
            if (listMo125058L0 == null) {
                m125062H(1);
            }
            return listMo125058L0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        /* renamed from: s */
        public KotlinType mo125064s() {
            return ErrorUtils.m129899d(ErrorTypeKind.f164032x, new String[0]);
        }

        public String toString() {
            return this.f161184e.getName().toString();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: v */
        public SupertypeLoopChecker mo124680v() {
            SupertypeLoopChecker supertypeLoopChecker = this.f161183d;
            if (supertypeLoopChecker == null) {
                m125062H(5);
            }
            return supertypeLoopChecker;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: x */
        public List<KotlinType> mo125065x(@NotNull List<KotlinType> list) {
            if (list == null) {
                m125062H(7);
            }
            List<KotlinType> listMo125056J0 = this.f161184e.mo125056J0(list);
            if (listMo125056J0 == null) {
                m125062H(8);
            }
            return listMo125056J0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        /* renamed from: z */
        public void mo125066z(@NotNull KotlinType kotlinType) {
            if (kotlinType == null) {
                m125062H(6);
            }
            this.f161184e.mo125057K0(kotlinType);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractTypeParameterDescriptor(@NotNull StorageManager storageManager, @NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, @NotNull Name name, @NotNull Variance variance, boolean z14, int i14, @NotNull SourceElement sourceElement, @NotNull SupertypeLoopChecker supertypeLoopChecker) {
        super(declarationDescriptor, annotations, name, sourceElement);
        if (storageManager == null) {
            m125055r0(0);
        }
        if (declarationDescriptor == null) {
            m125055r0(1);
        }
        if (annotations == null) {
            m125055r0(2);
        }
        if (name == null) {
            m125055r0(3);
        }
        if (variance == null) {
            m125055r0(4);
        }
        if (sourceElement == null) {
            m125055r0(5);
        }
        if (supertypeLoopChecker == null) {
            m125055r0(6);
        }
        this.f161171h = variance;
        this.f161172i = z14;
        this.f161173j = i14;
        this.f161174k = storageManager.mo129359e(new C41163a(storageManager, supertypeLoopChecker));
        this.f161175l = storageManager.mo129359e(new C41164b(name));
        this.f161176m = storageManager;
    }

    /* renamed from: r0 */
    private static /* synthetic */ void m125055r0(int i14) {
        String str;
        int i15;
        switch (i14) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i14) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i15 = 2;
                break;
            case 12:
            default:
                i15 = 3;
                break;
        }
        Object[] objArr = new Object[i15];
        switch (i14) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i14) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i14) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i14) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    /* renamed from: F */
    public boolean mo124971F() {
        return false;
    }

    @NotNull
    /* renamed from: J0 */
    public List<KotlinType> mo125056J0(@NotNull List<KotlinType> list) {
        if (list == null) {
            m125055r0(12);
        }
        if (list == null) {
            m125055r0(13);
        }
        return list;
    }

    /* renamed from: K0 */
    public abstract void mo125057K0(@NotNull KotlinType kotlinType);

    @NotNull
    /* renamed from: L0 */
    public abstract List<KotlinType> mo125058L0();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d14) {
        return declarationDescriptorVisitor.mo124839h(this, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    @NotNull
    /* renamed from: f0 */
    public StorageManager mo124972f0() {
        StorageManager storageManager = this.f161176m;
        if (storageManager == null) {
            m125055r0(14);
        }
        return storageManager;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    public int getIndex() {
        return this.f161173j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    @NotNull
    public List<KotlinType> getUpperBounds() {
        List<KotlinType> listMo125053f = ((C41165c) mo124665o()).mo125053f();
        if (listMo125053f == null) {
            m125055r0(8);
        }
        return listMo125053f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    @NotNull
    /* renamed from: k */
    public Variance mo124973k() {
        Variance variance = this.f161171h;
        if (variance == null) {
            m125055r0(7);
        }
        return variance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: o */
    public final TypeConstructor mo124665o() {
        TypeConstructor typeConstructorInvoke = this.f161174k.invoke();
        if (typeConstructorInvoke == null) {
            m125055r0(9);
        }
        return typeConstructorInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: t */
    public SimpleType mo124825t() {
        SimpleType simpleTypeInvoke = this.f161175l.invoke();
        if (simpleTypeInvoke == null) {
            m125055r0(10);
        }
        return simpleTypeInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
    /* renamed from: x */
    public boolean mo124974x() {
        return this.f161172i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TypeParameterDescriptor mo125214K0() {
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) super.mo125214K0();
        if (typeParameterDescriptor == null) {
            m125055r0(11);
        }
        return typeParameterDescriptor;
    }
}
