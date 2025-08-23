package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public abstract class AbstractClassDescriptor extends ModuleAwareClassDescriptor {

    /* renamed from: e */
    public final Name f161156e;

    /* renamed from: f */
    public final NotNullLazyValue<SimpleType> f161157f;

    /* renamed from: g */
    public final NotNullLazyValue<MemberScope> f161158g;

    /* renamed from: h */
    public final NotNullLazyValue<ReceiverParameterDescriptor> f161159h;

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor$a */
    public class C41160a implements Function0<SimpleType> {

        /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor$a$a */
        public class a implements Function1<KotlinTypeRefiner, SimpleType> {
            public a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SimpleType invoke(KotlinTypeRefiner kotlinTypeRefiner) {
                ClassifierDescriptor classifierDescriptorMo129816f = kotlinTypeRefiner.mo129816f(AbstractClassDescriptor.this);
                return classifierDescriptorMo129816f == null ? AbstractClassDescriptor.this.f161157f.invoke() : classifierDescriptorMo129816f instanceof TypeAliasDescriptor ? KotlinTypeFactory.m129535c((TypeAliasDescriptor) classifierDescriptorMo129816f, TypeUtils.m129705g(classifierDescriptorMo129816f.mo124665o().getParameters())) : classifierDescriptorMo129816f instanceof ModuleAwareClassDescriptor ? TypeUtils.m129720v(classifierDescriptorMo129816f.mo124665o().mo125051a(kotlinTypeRefiner), ((ModuleAwareClassDescriptor) classifierDescriptorMo129816f).mo124668s0(kotlinTypeRefiner), this) : classifierDescriptorMo129816f.mo124825t();
            }
        }

        public C41160a() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleType invoke() {
            AbstractClassDescriptor abstractClassDescriptor = AbstractClassDescriptor.this;
            return TypeUtils.m129719u(abstractClassDescriptor, abstractClassDescriptor.mo124822I(), new a());
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor$b */
    public class C41161b implements Function0<MemberScope> {
        public C41161b() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MemberScope invoke() {
            return new InnerClassesScopeWrapper(AbstractClassDescriptor.this.mo124822I());
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor$c */
    public class C41162c implements Function0<ReceiverParameterDescriptor> {
        public C41162c() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReceiverParameterDescriptor invoke() {
            return new LazyClassReceiverParameterDescriptor(AbstractClassDescriptor.this);
        }
    }

    public AbstractClassDescriptor(@NotNull StorageManager storageManager, @NotNull Name name) {
        if (storageManager == null) {
            m125028H0(0);
        }
        if (name == null) {
            m125028H0(1);
        }
        this.f161156e = name;
        this.f161157f = storageManager.mo129359e(new C41160a());
        this.f161158g = storageManager.mo129359e(new C41161b());
        this.f161159h = storageManager.mo129359e(new C41162c());
    }

    /* renamed from: H0 */
    private static /* synthetic */ void m125028H0(int i14) {
        String str = (i14 == 2 || i14 == 3 || i14 == 4 || i14 == 5 || i14 == 6 || i14 == 9 || i14 == 12 || i14 == 14 || i14 == 16 || i14 == 17 || i14 == 19 || i14 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 2 || i14 == 3 || i14 == 4 || i14 == 5 || i14 == 6 || i14 == 9 || i14 == 12 || i14 == 14 || i14 == 16 || i14 == 17 || i14 == 19 || i14 == 20) ? 2 : 3];
        switch (i14) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i14 == 2) {
            objArr[1] = "getName";
        } else if (i14 == 3) {
            objArr[1] = "getOriginal";
        } else if (i14 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i14 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i14 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i14 == 9 || i14 == 12 || i14 == 14 || i14 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i14 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i14 == 19) {
            objArr[1] = "substitute";
        } else if (i14 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i14) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i14 != 2 && i14 != 3 && i14 != 4 && i14 != 5 && i14 != 6 && i14 != 9 && i14 != 12 && i14 != 14 && i14 != 16 && i14 != 17 && i14 != 19 && i14 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: H */
    public MemberScope mo124821H() {
        MemberScope memberScopeInvoke = this.f161158g.invoke();
        if (memberScopeInvoke == null) {
            m125028H0(4);
        }
        return memberScopeInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: I */
    public MemberScope mo124822I() {
        MemberScope memberScopeMo124668s0 = mo124668s0(DescriptorUtilsKt.m128888r(DescriptorUtils.m128603g(this)));
        if (memberScopeMo124668s0 == null) {
            m125028H0(17);
        }
        return memberScopeMo124668s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    @NotNull
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo124820c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m125028H0(18);
        }
        return typeSubstitutor.m129687k() ? this : new LazySubstitutingClassDescriptor(this, typeSubstitutor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: W */
    public ReceiverParameterDescriptor mo124823W() {
        ReceiverParameterDescriptor receiverParameterDescriptorInvoke = this.f161159h.invoke();
        if (receiverParameterDescriptorInvoke == null) {
            m125028H0(5);
        }
        return receiverParameterDescriptorInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d14) {
        return declarationDescriptorVisitor.mo124834a(this, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    public ClassDescriptor mo124810a() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    @NotNull
    public Name getName() {
        Name name = this.f161156e;
        if (name == null) {
            m125028H0(2);
        }
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: l0 */
    public List<ReceiverParameterDescriptor> mo124824l0() {
        List<ReceiverParameterDescriptor> list = Collections.EMPTY_LIST;
        if (list == null) {
            m125028H0(6);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    @NotNull
    /* renamed from: r0 */
    public MemberScope mo125030r0(@NotNull TypeSubstitution typeSubstitution, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution == null) {
            m125028H0(10);
        }
        if (kotlinTypeRefiner == null) {
            m125028H0(11);
        }
        if (!typeSubstitution.mo126055f()) {
            return new SubstitutingScope(mo124668s0(kotlinTypeRefiner), TypeSubstitutor.m129681g(typeSubstitution));
        }
        MemberScope memberScopeMo124668s0 = mo124668s0(kotlinTypeRefiner);
        if (memberScopeMo124668s0 == null) {
            m125028H0(12);
        }
        return memberScopeMo124668s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: t */
    public SimpleType mo124825t() {
        SimpleType simpleTypeInvoke = this.f161157f.invoke();
        if (simpleTypeInvoke == null) {
            m125028H0(20);
        }
        return simpleTypeInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: y0 */
    public MemberScope mo124826y0(@NotNull TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            m125028H0(15);
        }
        MemberScope memberScopeMo125030r0 = mo125030r0(typeSubstitution, DescriptorUtilsKt.m128888r(DescriptorUtils.m128603g(this)));
        if (memberScopeMo125030r0 == null) {
            m125028H0(16);
        }
        return memberScopeMo125030r0;
    }
}
