package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import jv3.C38304a;
import jv3.C38305b;
import jv3.C38306c;
import jv3.C38307d;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeRefinementSupport;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DescriptorUtils.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DescriptorUtilsKt {

    /* renamed from: a */
    @NotNull
    public static final Name f163352a;

    /* compiled from: DescriptorUtils.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt$a */
    public /* synthetic */ class C41287a extends FunctionReference implements Function1<ValueParameterDescriptor, Boolean> {

        /* renamed from: d */
        public static final C41287a f163353d = new C41287a();

        public C41287a() {
            super(1);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "declaresDefaultValue";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(ValueParameterDescriptor.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "declaresDefaultValue()Z";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ValueParameterDescriptor p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return Boolean.valueOf(p04.mo124988S());
        }
    }

    static {
        Name nameM127885m = Name.m127885m("value");
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        f163352a = nameM127885m;
    }

    /* renamed from: A */
    public static final Sequence m128869A(boolean z14, CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m123812g(callableMemberDescriptor);
        return m128896z(callableMemberDescriptor, z14);
    }

    /* renamed from: B */
    public static final ClassDescriptor m128870B(@NotNull ModuleDescriptor moduleDescriptor, @NotNull FqName topLevelClassFqName, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(topLevelClassFqName, "topLevelClassFqName");
        Intrinsics.checkNotNullParameter(location, "location");
        topLevelClassFqName.m127855d();
        FqName fqNameM127856e = topLevelClassFqName.m127856e();
        Intrinsics.checkNotNullExpressionValue(fqNameM127856e, "parent(...)");
        MemberScope memberScopeMo124947s = moduleDescriptor.mo124914O(fqNameM127856e).mo124947s();
        Name nameM127858g = topLevelClassFqName.m127858g();
        Intrinsics.checkNotNullExpressionValue(nameM127858g, "shortName(...)");
        ClassifierDescriptor classifierDescriptorMo125812f = memberScopeMo124947s.mo125812f(nameM127858g, location);
        if (classifierDescriptorMo125812f instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo125812f;
        }
        return null;
    }

    /* renamed from: a */
    public static final DeclarationDescriptor m128871a(DeclarationDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo124658b();
    }

    /* renamed from: f */
    public static final boolean m128876f(@NotNull ValueParameterDescriptor valueParameterDescriptor) {
        Intrinsics.checkNotNullParameter(valueParameterDescriptor, "<this>");
        Boolean boolM130034e = DFS.m130034e(C41062e.m123518e(valueParameterDescriptor), C38304a.f147997a, C41287a.f163353d);
        Intrinsics.checkNotNullExpressionValue(boolM130034e, "ifAny(...)");
        return boolM130034e.booleanValue();
    }

    /* renamed from: g */
    public static final Iterable m128877g(ValueParameterDescriptor valueParameterDescriptor) {
        Collection<ValueParameterDescriptor> collectionMo124812g = valueParameterDescriptor.mo124812g();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collectionMo124812g, 10));
        Iterator<T> it = collectionMo124812g.iterator();
        while (it.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it.next()).mo124810a());
        }
        return arrayList;
    }

    /* renamed from: h */
    public static final CallableMemberDescriptor m128878h(@NotNull CallableMemberDescriptor callableMemberDescriptor, boolean z14, @NotNull final Function1<? super CallableMemberDescriptor, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        return (CallableMemberDescriptor) DFS.m130031b(C41062e.m123518e(callableMemberDescriptor), new C38306c(z14), new DFS.AbstractNodeHandler<CallableMemberDescriptor, CallableMemberDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt$firstOverridden$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo128898c(CallableMemberDescriptor current) {
                Intrinsics.checkNotNullParameter(current, "current");
                if (objectRef.f160328d == null && predicate.invoke(current).booleanValue()) {
                    objectRef.f160328d = current;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public boolean mo124019b(CallableMemberDescriptor current) {
                Intrinsics.checkNotNullParameter(current, "current");
                return objectRef.f160328d == null;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public CallableMemberDescriptor mo124790a() {
                return objectRef.f160328d;
            }
        });
    }

    /* renamed from: i */
    public static /* synthetic */ CallableMemberDescriptor m128879i(CallableMemberDescriptor callableMemberDescriptor, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m128878h(callableMemberDescriptor, z14, function1);
    }

    /* renamed from: j */
    public static final Iterable m128880j(boolean z14, CallableMemberDescriptor callableMemberDescriptor) {
        Collection<? extends CallableMemberDescriptor> collectionMo124812g;
        if (z14) {
            callableMemberDescriptor = callableMemberDescriptor != null ? callableMemberDescriptor.mo124810a() : null;
        }
        return (callableMemberDescriptor == null || (collectionMo124812g = callableMemberDescriptor.mo124812g()) == null) ? C41063f.m123527n() : collectionMo124812g;
    }

    /* renamed from: k */
    public static final FqName m128881k(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        FqNameUnsafe fqNameUnsafeM128886p = m128886p(declarationDescriptor);
        if (!fqNameUnsafeM128886p.m127868f()) {
            fqNameUnsafeM128886p = null;
        }
        if (fqNameUnsafeM128886p != null) {
            return fqNameUnsafeM128886p.m127874l();
        }
        return null;
    }

    /* renamed from: l */
    public static final ClassDescriptor m128882l(@NotNull AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "<this>");
        ClassifierDescriptor classifierDescriptorMo124677c = annotationDescriptor.getType().mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo124677c;
        }
        return null;
    }

    @NotNull
    /* renamed from: m */
    public static final KotlinBuiltIns m128883m(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        return m128889s(declarationDescriptor).mo124917q();
    }

    /* renamed from: n */
    public static final ClassId m128884n(ClassifierDescriptor classifierDescriptor) {
        DeclarationDescriptor declarationDescriptorMo124658b;
        ClassId classIdM128884n;
        if (classifierDescriptor != null && (declarationDescriptorMo124658b = classifierDescriptor.mo124658b()) != null) {
            if (declarationDescriptorMo124658b instanceof PackageFragmentDescriptor) {
                FqName fqNameMo124932e = ((PackageFragmentDescriptor) declarationDescriptorMo124658b).mo124932e();
                Name name = classifierDescriptor.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return new ClassId(fqNameMo124932e, name);
            }
            if ((declarationDescriptorMo124658b instanceof ClassifierDescriptorWithTypeParameters) && (classIdM128884n = m128884n((ClassifierDescriptor) declarationDescriptorMo124658b)) != null) {
                Name name2 = classifierDescriptor.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                return classIdM128884n.m127841d(name2);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: o */
    public static final FqName m128885o(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        FqName fqNameM128610n = DescriptorUtils.m128610n(declarationDescriptor);
        Intrinsics.checkNotNullExpressionValue(fqNameM128610n, "getFqNameSafe(...)");
        return fqNameM128610n;
    }

    @NotNull
    /* renamed from: p */
    public static final FqNameUnsafe m128886p(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        FqNameUnsafe fqNameUnsafeM128609m = DescriptorUtils.m128609m(declarationDescriptor);
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafeM128609m, "getFqName(...)");
        return fqNameUnsafeM128609m;
    }

    /* renamed from: q */
    public static final InlineClassRepresentation<SimpleType> m128887q(ClassDescriptor classDescriptor) {
        ValueClassRepresentation<SimpleType> valueClassRepresentationMo124661i0 = classDescriptor != null ? classDescriptor.mo124661i0() : null;
        if (valueClassRepresentationMo124661i0 instanceof InlineClassRepresentation) {
            return (InlineClassRepresentation) valueClassRepresentationMo124661i0;
        }
        return null;
    }

    @NotNull
    /* renamed from: r */
    public static final KotlinTypeRefiner m128888r(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        kotlin.reflect.jvm.internal.impl.types.checker.Ref ref = (kotlin.reflect.jvm.internal.impl.types.checker.Ref) moduleDescriptor.mo124916V(KotlinTypeRefinerKt.m129820a());
        TypeRefinementSupport typeRefinementSupport = ref != null ? (TypeRefinementSupport) ref.m129851a() : null;
        return typeRefinementSupport instanceof TypeRefinementSupport.Enabled ? ((TypeRefinementSupport.Enabled) typeRefinementSupport).m129872b() : KotlinTypeRefiner.Default.f163877a;
    }

    @NotNull
    /* renamed from: s */
    public static final ModuleDescriptor m128889s(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        ModuleDescriptor moduleDescriptorM128603g = DescriptorUtils.m128603g(declarationDescriptor);
        Intrinsics.checkNotNullExpressionValue(moduleDescriptorM128603g, "getContainingModule(...)");
        return moduleDescriptorM128603g;
    }

    /* renamed from: t */
    public static final MultiFieldValueClassRepresentation<SimpleType> m128890t(ClassDescriptor classDescriptor) {
        ValueClassRepresentation<SimpleType> valueClassRepresentationMo124661i0 = classDescriptor != null ? classDescriptor.mo124661i0() : null;
        if (valueClassRepresentationMo124661i0 instanceof MultiFieldValueClassRepresentation) {
            return (MultiFieldValueClassRepresentation) valueClassRepresentationMo124661i0;
        }
        return null;
    }

    @NotNull
    /* renamed from: u */
    public static final Sequence<DeclarationDescriptor> m128891u(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        return SequencesKt___SequencesKt.m130135o(m128892v(declarationDescriptor), 1);
    }

    @NotNull
    /* renamed from: v */
    public static final Sequence<DeclarationDescriptor> m128892v(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        return SequencesKt__SequencesKt.m130115i(declarationDescriptor, C38305b.f147998d);
    }

    @NotNull
    /* renamed from: w */
    public static final CallableMemberDescriptor m128893w(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        if (!(callableMemberDescriptor instanceof PropertyAccessorDescriptor)) {
            return callableMemberDescriptor;
        }
        PropertyDescriptor propertyDescriptorMo124952j0 = ((PropertyAccessorDescriptor) callableMemberDescriptor).mo124952j0();
        Intrinsics.checkNotNullExpressionValue(propertyDescriptorMo124952j0, "getCorrespondingProperty(...)");
        return propertyDescriptorMo124952j0;
    }

    /* renamed from: x */
    public static final ClassDescriptor m128894x(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
        for (KotlinType kotlinType : classDescriptor.mo124825t().mo128792M0().mo125053f()) {
            if (!KotlinBuiltIns.m124520b0(kotlinType)) {
                ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
                if (DescriptorUtils.m128619w(classifierDescriptorMo124677c)) {
                    Intrinsics.m123813h(classifierDescriptorMo124677c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (ClassDescriptor) classifierDescriptorMo124677c;
                }
            }
        }
        return null;
    }

    /* renamed from: y */
    public static final boolean m128895y(@NotNull ModuleDescriptor moduleDescriptor) {
        TypeRefinementSupport typeRefinementSupport;
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        kotlin.reflect.jvm.internal.impl.types.checker.Ref ref = (kotlin.reflect.jvm.internal.impl.types.checker.Ref) moduleDescriptor.mo124916V(KotlinTypeRefinerKt.m129820a());
        return (ref == null || (typeRefinementSupport = (TypeRefinementSupport) ref.m129851a()) == null || !typeRefinementSupport.m129871a()) ? false : true;
    }

    @NotNull
    /* renamed from: z */
    public static final Sequence<CallableMemberDescriptor> m128896z(@NotNull CallableMemberDescriptor callableMemberDescriptor, boolean z14) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        if (z14) {
            callableMemberDescriptor = callableMemberDescriptor.mo124810a();
        }
        Sequence sequenceM130118l = SequencesKt__SequencesKt.m130118l(callableMemberDescriptor);
        Collection<? extends CallableMemberDescriptor> collectionMo124812g = callableMemberDescriptor.mo124812g();
        Intrinsics.checkNotNullExpressionValue(collectionMo124812g, "getOverriddenDescriptors(...)");
        return SequencesKt___SequencesKt.m130126F(sequenceM130118l, SequencesKt___SequencesKt.m130142v(CollectionsKt.m123333h0(collectionMo124812g), new C38307d(z14)));
    }
}
