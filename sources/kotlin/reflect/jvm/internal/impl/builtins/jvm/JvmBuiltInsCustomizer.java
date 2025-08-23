package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilterKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;
import qu3.C63211f;
import qu3.C63212g;
import qu3.C63213h;
import qu3.C63214i;
import qu3.C63215j;
import qu3.C63216k;
import qu3.C63217l;
import qu3.C63218m;
import qu3.C63219n;

/* compiled from: JvmBuiltInsCustomizer.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JvmBuiltInsCustomizer implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter {

    /* renamed from: i */
    public static final /* synthetic */ KProperty<Object>[] f160935i = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(JvmBuiltInsCustomizer.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(JvmBuiltInsCustomizer.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(JvmBuiltInsCustomizer.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};

    /* renamed from: a */
    @NotNull
    public final ModuleDescriptor f160936a;

    /* renamed from: b */
    @NotNull
    public final JavaToKotlinClassMapper f160937b;

    /* renamed from: c */
    @NotNull
    public final NotNullLazyValue f160938c;

    /* renamed from: d */
    @NotNull
    public final KotlinType f160939d;

    /* renamed from: e */
    @NotNull
    public final NotNullLazyValue f160940e;

    /* renamed from: f */
    @NotNull
    public final CacheWithNotNullValues<FqName, ClassDescriptor> f160941f;

    /* renamed from: g */
    @NotNull
    public final NotNullLazyValue f160942g;

    /* renamed from: h */
    @NotNull
    public final MemoizedFunctionToNotNull<Pair<String, String>, Annotations> f160943h;

    /* compiled from: JvmBuiltInsCustomizer.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160944a;

        static {
            int[] iArr = new int[EnumC41142a.values().length];
            try {
                iArr[EnumC41142a.f160945d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC41142a.f160947f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC41142a.f160948g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC41142a.f160949h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC41142a.f160946e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f160944a = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: JvmBuiltInsCustomizer.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$a */
    public static final class EnumC41142a {

        /* renamed from: d */
        public static final EnumC41142a f160945d = new EnumC41142a("HIDDEN", 0);

        /* renamed from: e */
        public static final EnumC41142a f160946e = new EnumC41142a("VISIBLE", 1);

        /* renamed from: f */
        public static final EnumC41142a f160947f = new EnumC41142a("DEPRECATED_LIST_METHODS", 2);

        /* renamed from: g */
        public static final EnumC41142a f160948g = new EnumC41142a("NOT_CONSIDERED", 3);

        /* renamed from: h */
        public static final EnumC41142a f160949h = new EnumC41142a("DROP", 4);

        /* renamed from: i */
        public static final /* synthetic */ EnumC41142a[] f160950i;

        /* renamed from: j */
        public static final /* synthetic */ EnumEntries f160951j;

        static {
            EnumC41142a[] enumC41142aArrM124787a = m124787a();
            f160950i = enumC41142aArrM124787a;
            f160951j = EnumEntriesKt.m123683a(enumC41142aArrM124787a);
        }

        public EnumC41142a(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ EnumC41142a[] m124787a() {
            return new EnumC41142a[]{f160945d, f160946e, f160947f, f160948g, f160949h};
        }

        public static EnumC41142a valueOf(String str) {
            return (EnumC41142a) Enum.valueOf(EnumC41142a.class, str);
        }

        public static EnumC41142a[] values() {
            return (EnumC41142a[]) f160950i.clone();
        }
    }

    public JvmBuiltInsCustomizer(@NotNull ModuleDescriptor moduleDescriptor, @NotNull StorageManager storageManager, @NotNull Function0<JvmBuiltIns.Settings> settingsComputation) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(settingsComputation, "settingsComputation");
        this.f160936a = moduleDescriptor;
        this.f160937b = JavaToKotlinClassMapper.f160914a;
        this.f160938c = storageManager.mo129359e(settingsComputation);
        this.f160939d = m124782q(storageManager);
        this.f160940e = storageManager.mo129359e(new C63211f(this, storageManager));
        this.f160941f = storageManager.mo129358d();
        this.f160942g = storageManager.mo129359e(new C63212g(this));
        this.f160943h = storageManager.mo129363i(new C63213h(this));
    }

    /* renamed from: B */
    public static final Iterable m124752B(JvmBuiltInsCustomizer jvmBuiltInsCustomizer, ClassDescriptor classDescriptor) {
        Collection<KotlinType> collectionMo125053f = classDescriptor.mo124665o().mo125053f();
        Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionMo125053f.iterator();
        while (it.hasNext()) {
            ClassifierDescriptor classifierDescriptorMo124677c = ((KotlinType) it.next()).mo128792M0().mo124677c();
            LazyJavaClassDescriptor lazyJavaClassDescriptorM124786z = null;
            ClassifierDescriptor classifierDescriptorMo124810a = classifierDescriptorMo124677c != null ? classifierDescriptorMo124677c.mo124810a() : null;
            ClassDescriptor classDescriptor2 = classifierDescriptorMo124810a instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo124810a : null;
            if (classDescriptor2 != null && (lazyJavaClassDescriptorM124786z = jvmBuiltInsCustomizer.m124786z(classDescriptor2)) == null) {
                lazyJavaClassDescriptorM124786z = classDescriptor2;
            }
            if (lazyJavaClassDescriptorM124786z != null) {
                arrayList.add(lazyJavaClassDescriptorM124786z);
            }
        }
        return arrayList;
    }

    /* renamed from: F */
    public static final Iterable m124753F(CallableMemberDescriptor callableMemberDescriptor) {
        return callableMemberDescriptor.mo124810a().mo124812g();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Boolean m124754G(kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer r2, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r3) {
        /*
            kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind r0 = r3.mo124818h()
            kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind r1 = kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind.DECLARATION
            if (r0 != r1) goto L1d
            kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper r2 = r2.f160937b
            kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r3 = r3.mo124658b()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.Intrinsics.m123813h(r3, r0)
            kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor r3 = (kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor) r3
            boolean r2 = r2.m124728c(r3)
            if (r2 == 0) goto L1d
            r2 = 1
            goto L1e
        L1d:
            r2 = 0
        L1e:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer.m124754G(kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor):java.lang.Boolean");
    }

    /* renamed from: I */
    public static final Annotations m124755I(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        return Annotations.f161070o0.m125011a(C41062e.m123518e(AnnotationUtilKt.m125009c(jvmBuiltInsCustomizer.f160936a.mo124917q(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null)));
    }

    /* renamed from: o */
    public static final SimpleType m124765o(JvmBuiltInsCustomizer jvmBuiltInsCustomizer, StorageManager storageManager) {
        return FindClassInModuleKt.m124878d(jvmBuiltInsCustomizer.m124773D().m124750a(), JvmBuiltInClassDescriptorFactory.f160915d.m124738a(), new NotFoundClasses(storageManager, jvmBuiltInsCustomizer.m124773D().m124750a())).mo124825t();
    }

    /* renamed from: r */
    public static final KotlinType m124766r(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        SimpleType simpleTypeM124574i = jvmBuiltInsCustomizer.f160936a.mo124917q().m124574i();
        Intrinsics.checkNotNullExpressionValue(simpleTypeM124574i, "getAnyType(...)");
        return simpleTypeM124574i;
    }

    /* renamed from: s */
    public static final Annotations m124767s(JvmBuiltInsCustomizer jvmBuiltInsCustomizer, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String str = (String) pair.m122967a();
        String str2 = (String) pair.m122968b();
        return Annotations.f161070o0.m125011a(C41062e.m123518e(AnnotationUtilKt.m125008b(jvmBuiltInsCustomizer.f160936a.mo124917q(), '\'' + str + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + str2 + "()' stdlib extension instead", str2 + "()", "HIDDEN", false)));
    }

    /* renamed from: u */
    public static final ClassDescriptor m124768u(LazyJavaClassDescriptor lazyJavaClassDescriptor, ClassDescriptor classDescriptor) {
        JavaResolverCache EMPTY = JavaResolverCache.f161685a;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        return lazyJavaClassDescriptor.m125839P0(EMPTY, classDescriptor);
    }

    /* renamed from: w */
    public static final boolean m124769w(ConstructorDescriptor constructorDescriptor, TypeSubstitutor typeSubstitutor, ConstructorDescriptor constructorDescriptor2) {
        return OverridingUtil.m128671x(constructorDescriptor, constructorDescriptor2.mo124820c(typeSubstitutor)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
    }

    /* renamed from: x */
    public static final Collection m124770x(Name name, MemberScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo125094b(name, NoLookupLocation.f161468g);
    }

    /* renamed from: A */
    public final EnumC41142a m124771A(FunctionDescriptor functionDescriptor) {
        DeclarationDescriptor declarationDescriptorMo124658b = functionDescriptor.mo124658b();
        Intrinsics.m123813h(declarationDescriptorMo124658b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        final String strM126418c = MethodSignatureMappingKt.m126418c(functionDescriptor, false, false, 3, null);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object objM130031b = DFS.m130031b(C41062e.m123518e((ClassDescriptor) declarationDescriptorMo124658b), new C63219n(this), new DFS.AbstractNodeHandler<ClassDescriptor, EnumC41142a>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$getJdkMethodStatus$2
            /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$a] */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$a] */
            /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$a] */
            /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$a] */
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public boolean mo124019b(ClassDescriptor javaClassDescriptor) {
                Intrinsics.checkNotNullParameter(javaClassDescriptor, "javaClassDescriptor");
                String strM126415a = MethodSignatureBuildingUtilsKt.m126415a(SignatureBuildingComponents.f162030a, javaClassDescriptor, strM126418c);
                JvmBuiltInsSignatures jvmBuiltInsSignatures = JvmBuiltInsSignatures.f160957a;
                if (jvmBuiltInsSignatures.m124801f().contains(strM126415a)) {
                    objectRef.f160328d = JvmBuiltInsCustomizer.EnumC41142a.f160945d;
                } else if (jvmBuiltInsSignatures.m124804i().contains(strM126415a)) {
                    objectRef.f160328d = JvmBuiltInsCustomizer.EnumC41142a.f160946e;
                } else if (jvmBuiltInsSignatures.m124798c().contains(strM126415a)) {
                    objectRef.f160328d = JvmBuiltInsCustomizer.EnumC41142a.f160947f;
                } else if (jvmBuiltInsSignatures.m124799d().contains(strM126415a)) {
                    objectRef.f160328d = JvmBuiltInsCustomizer.EnumC41142a.f160949h;
                }
                return objectRef.f160328d == null;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public JvmBuiltInsCustomizer.EnumC41142a mo124790a() {
                JvmBuiltInsCustomizer.EnumC41142a enumC41142a = objectRef.f160328d;
                return enumC41142a == null ? JvmBuiltInsCustomizer.EnumC41142a.f160948g : enumC41142a;
            }
        });
        Intrinsics.checkNotNullExpressionValue(objM130031b, "dfs(...)");
        return (EnumC41142a) objM130031b;
    }

    /* renamed from: C */
    public final Annotations m124772C() {
        return (Annotations) StorageKt.m129397a(this.f160942g, this, f160935i[2]);
    }

    /* renamed from: D */
    public final JvmBuiltIns.Settings m124773D() {
        return (JvmBuiltIns.Settings) StorageKt.m129397a(this.f160938c, this, f160935i[0]);
    }

    /* renamed from: E */
    public final boolean m124774E(SimpleFunctionDescriptor simpleFunctionDescriptor, boolean z14) {
        DeclarationDescriptor declarationDescriptorMo124658b = simpleFunctionDescriptor.mo124658b();
        Intrinsics.m123813h(declarationDescriptorMo124658b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strM126418c = MethodSignatureMappingKt.m126418c(simpleFunctionDescriptor, false, false, 3, null);
        if (z14 ^ JvmBuiltInsSignatures.f160957a.m124802g().contains(MethodSignatureBuildingUtilsKt.m126415a(SignatureBuildingComponents.f162030a, (ClassDescriptor) declarationDescriptorMo124658b, strM126418c))) {
            return true;
        }
        Boolean boolM130034e = DFS.m130034e(C41062e.m123518e(simpleFunctionDescriptor), C63217l.f252071a, new C63218m(this));
        Intrinsics.checkNotNullExpressionValue(boolM130034e, "ifAny(...)");
        return boolM130034e.booleanValue();
    }

    /* renamed from: H */
    public final boolean m124775H(ConstructorDescriptor constructorDescriptor, ClassDescriptor classDescriptor) {
        if (constructorDescriptor.mo124814j().size() != 1) {
            return false;
        }
        List<ValueParameterDescriptor> listMo124814j = constructorDescriptor.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        ClassifierDescriptor classifierDescriptorMo124677c = ((ValueParameterDescriptor) CollectionsKt.m123324a1(listMo124814j)).getType().mo128792M0().mo124677c();
        return Intrinsics.m123810e(classifierDescriptorMo124677c != null ? DescriptorUtilsKt.m128886p(classifierDescriptorMo124677c) : null, DescriptorUtilsKt.m128886p(classDescriptor));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter
    /* renamed from: a */
    public boolean mo124776a(@NotNull ClassDescriptor classDescriptor, @NotNull SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        LazyJavaClassDescriptor lazyJavaClassDescriptorM124786z = m124786z(classDescriptor);
        if (lazyJavaClassDescriptorM124786z == null || !functionDescriptor.getAnnotations().mo30117V0(PlatformDependentDeclarationFilterKt.m125027a())) {
            return true;
        }
        if (!m124773D().m124751b()) {
            return false;
        }
        String strM126418c = MethodSignatureMappingKt.m126418c(functionDescriptor, false, false, 3, null);
        LazyJavaClassMemberScope lazyJavaClassMemberScopeM125843U0 = lazyJavaClassDescriptorM124786z.mo124822I();
        Name name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Collection<SimpleFunctionDescriptor> collectionMo125094b = lazyJavaClassMemberScopeM125843U0.mo125094b(name, NoLookupLocation.f161468g);
        if ((collectionMo125094b instanceof Collection) && collectionMo125094b.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionMo125094b.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(MethodSignatureMappingKt.m126418c((SimpleFunctionDescriptor) it.next(), false, false, 3, null), strM126418c)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    @NotNull
    /* renamed from: b */
    public Collection<ClassConstructorDescriptor> mo124777b(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (classDescriptor.mo124659h() != ClassKind.f160970e || !m124773D().m124751b()) {
            return C41063f.m123527n();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorM124786z = m124786z(classDescriptor);
        if (lazyJavaClassDescriptorM124786z == null) {
            return C41063f.m123527n();
        }
        ClassDescriptor classDescriptorM124725f = JavaToKotlinClassMapper.m124725f(this.f160937b, DescriptorUtilsKt.m128885o(lazyJavaClassDescriptorM124786z), FallbackBuiltIns.f160892h.m124704a(), null, 4, null);
        if (classDescriptorM124725f == null) {
            return C41063f.m123527n();
        }
        TypeSubstitutor typeSubstitutorM129666c = MappingUtilKt.m124807a(classDescriptorM124725f, lazyJavaClassDescriptorM124786z).m129666c();
        List<ClassConstructorDescriptor> listM125840R0 = lazyJavaClassDescriptorM124786z.mo124666p();
        ArrayList<ClassConstructorDescriptor> arrayList = new ArrayList();
        for (Object obj : listM125840R0) {
            ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) obj;
            if (classConstructorDescriptor.getVisibility().m124874d()) {
                Collection<ClassConstructorDescriptor> collectionMo124666p = classDescriptorM124725f.mo124666p();
                Intrinsics.checkNotNullExpressionValue(collectionMo124666p, "getConstructors(...)");
                Collection<ClassConstructorDescriptor> collection = collectionMo124666p;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    for (ClassConstructorDescriptor classConstructorDescriptor2 : collection) {
                        Intrinsics.m123812g(classConstructorDescriptor2);
                        if (m124769w(classConstructorDescriptor2, typeSubstitutorM129666c, classConstructorDescriptor)) {
                            break;
                        }
                    }
                }
                if (!m124775H(classConstructorDescriptor, classDescriptor) && !KotlinBuiltIns.m124532k0(classConstructorDescriptor) && !JvmBuiltInsSignatures.f160957a.m124800e().contains(MethodSignatureBuildingUtilsKt.m126415a(SignatureBuildingComponents.f162030a, lazyJavaClassDescriptorM124786z, MethodSignatureMappingKt.m126418c(classConstructorDescriptor, false, false, 3, null)))) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (ClassConstructorDescriptor classConstructorDescriptor3 : arrayList) {
            FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> copyBuilderMo124884n = classConstructorDescriptor3.mo124884n();
            copyBuilderMo124884n.mo124902r(classDescriptor);
            copyBuilderMo124884n.mo124892h(classDescriptor.mo124825t());
            copyBuilderMo124884n.mo124891g();
            copyBuilderMo124884n.mo124887c(typeSubstitutorM129666c.m129686j());
            if (!JvmBuiltInsSignatures.f160957a.m124803h().contains(MethodSignatureBuildingUtilsKt.m126415a(SignatureBuildingComponents.f162030a, lazyJavaClassDescriptorM124786z, MethodSignatureMappingKt.m126418c(classConstructorDescriptor3, false, false, 3, null)))) {
                copyBuilderMo124884n.mo124896l(m124772C());
            }
            FunctionDescriptor functionDescriptorBuild = copyBuilderMo124884n.build();
            Intrinsics.m123813h(functionDescriptorBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((ClassConstructorDescriptor) functionDescriptorBuild);
        }
        return arrayList2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    @NotNull
    /* renamed from: c */
    public Collection<KotlinType> mo124778c(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        FqNameUnsafe fqNameUnsafeM128886p = DescriptorUtilsKt.m128886p(classDescriptor);
        JvmBuiltInsSignatures jvmBuiltInsSignatures = JvmBuiltInsSignatures.f160957a;
        return jvmBuiltInsSignatures.m124805j(fqNameUnsafeM128886p) ? C41063f.m123530q(m124784v(), this.f160939d) : jvmBuiltInsSignatures.m124806k(fqNameUnsafeM128886p) ? C41062e.m123518e(this.f160939d) : C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    @NotNull
    /* renamed from: d */
    public Collection<SimpleFunctionDescriptor> mo124779d(@NotNull Name name, @NotNull ClassDescriptor classDescriptor) {
        Annotations annotationsInvoke;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (Intrinsics.m123810e(name, CloneableClassScope.f160890e.m124701a()) && (classDescriptor instanceof DeserializedClassDescriptor) && KotlinBuiltIns.m124524d0(classDescriptor)) {
            DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor) classDescriptor;
            List<ProtoBuf.Function> listM126667D0 = deserializedClassDescriptor.m129225e1().m126667D0();
            Intrinsics.checkNotNullExpressionValue(listM126667D0, "getFunctionList(...)");
            List<ProtoBuf.Function> list = listM126667D0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.m123810e(NameResolverUtilKt.m129141b(deserializedClassDescriptor.m129224d1().m129095g(), ((ProtoBuf.Function) it.next()).m126951Z()), CloneableClassScope.f160890e.m124701a())) {
                        return C41063f.m123527n();
                    }
                }
            }
            return C41062e.m123518e(m124781p(deserializedClassDescriptor, (SimpleFunctionDescriptor) CollectionsKt.m123323Z0(m124784v().mo126073s().mo125094b(name, NoLookupLocation.f161468g))));
        }
        if (!m124773D().m124751b()) {
            return C41063f.m123527n();
        }
        Collection<SimpleFunctionDescriptor> collectionM124783t = m124783t(classDescriptor, new C63215j(name));
        ArrayList arrayList = new ArrayList();
        for (SimpleFunctionDescriptor simpleFunctionDescriptor : collectionM124783t) {
            DeclarationDescriptor declarationDescriptorMo124658b = simpleFunctionDescriptor.mo124658b();
            Intrinsics.m123813h(declarationDescriptorMo124658b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            FunctionDescriptor functionDescriptorMo124820c = simpleFunctionDescriptor.mo124820c(MappingUtilKt.m124807a((ClassDescriptor) declarationDescriptorMo124658b, classDescriptor).m129666c());
            Intrinsics.m123813h(functionDescriptorMo124820c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilderMo124884n = ((SimpleFunctionDescriptor) functionDescriptorMo124820c).mo124884n();
            copyBuilderMo124884n.mo124902r(classDescriptor);
            copyBuilderMo124884n.mo124885a(classDescriptor.mo124823W());
            copyBuilderMo124884n.mo124891g();
            int i14 = WhenMappings.f160944a[m124771A(simpleFunctionDescriptor).ordinal()];
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = null;
            if (i14 != 1) {
                if (i14 == 2) {
                    Name name2 = simpleFunctionDescriptor.getName();
                    if (Intrinsics.m123810e(name2, JvmBuiltInsCustomizerKt.f160954a)) {
                        annotationsInvoke = this.f160943h.invoke(TuplesKt.m122991a(simpleFunctionDescriptor.getName().m127888b(), "first"));
                    } else {
                        if (!Intrinsics.m123810e(name2, JvmBuiltInsCustomizerKt.f160955b)) {
                            throw new IllegalStateException(("Unexpected name: " + simpleFunctionDescriptor.getName()).toString());
                        }
                        annotationsInvoke = this.f160943h.invoke(TuplesKt.m122991a(simpleFunctionDescriptor.getName().m127888b(), "last"));
                    }
                    copyBuilderMo124884n.mo124896l(annotationsInvoke);
                } else if (i14 == 3) {
                    copyBuilderMo124884n.mo124896l(m124772C());
                } else if (i14 != 4) {
                    if (i14 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Unit unit = Unit.f159932a;
                }
                FunctionDescriptor functionDescriptorBuild = copyBuilderMo124884n.build();
                Intrinsics.m123812g(functionDescriptorBuild);
                simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) functionDescriptorBuild;
            } else if (!ModalityUtilsKt.m124912a(classDescriptor)) {
                copyBuilderMo124884n.mo124899o();
                FunctionDescriptor functionDescriptorBuild2 = copyBuilderMo124884n.build();
                Intrinsics.m123812g(functionDescriptorBuild2);
                simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) functionDescriptorBuild2;
            }
            if (simpleFunctionDescriptor2 != null) {
                arrayList.add(simpleFunctionDescriptor2);
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public final SimpleFunctionDescriptor m124781p(DeserializedClassDescriptor deserializedClassDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor) {
        FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilderMo124884n = simpleFunctionDescriptor.mo124884n();
        copyBuilderMo124884n.mo124902r(deserializedClassDescriptor);
        copyBuilderMo124884n.mo124900p(DescriptorVisibilities.f160985e);
        copyBuilderMo124884n.mo124892h(deserializedClassDescriptor.mo124825t());
        copyBuilderMo124884n.mo124885a(deserializedClassDescriptor.mo124823W());
        FunctionDescriptor functionDescriptorBuild = copyBuilderMo124884n.build();
        Intrinsics.m123812g(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    /* renamed from: q */
    public final KotlinType m124782q(StorageManager storageManager) {
        final ModuleDescriptor moduleDescriptor = this.f160936a;
        final FqName fqName = new FqName("java.io");
        ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(new PackageFragmentDescriptorImpl(moduleDescriptor, fqName) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$createMockJavaIoSerializableType$mockJavaIoPackageFragment$1
            @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
            /* renamed from: J0, reason: merged with bridge method [inline-methods] */
            public MemberScope.Empty mo124789s() {
                return MemberScope.Empty.f163428b;
            }
        }, Name.m127885m("Serializable"), Modality.f161007h, ClassKind.f160971f, C41062e.m123518e(new LazyWrappedType(storageManager, new C63214i(this))), SourceElement.f161032a, false, storageManager);
        classDescriptorImpl.m125079K0(MemberScope.Empty.f163428b, C41081x.m123629e(), null);
        SimpleType simpleTypeMo124825t = classDescriptorImpl.mo124825t();
        Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
        return simpleTypeMo124825t;
    }

    /* renamed from: t */
    public final Collection<SimpleFunctionDescriptor> m124783t(ClassDescriptor classDescriptor, Function1<? super MemberScope, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        LazyJavaClassDescriptor lazyJavaClassDescriptorM124786z = m124786z(classDescriptor);
        if (lazyJavaClassDescriptorM124786z == null) {
            return C41063f.m123527n();
        }
        Collection<ClassDescriptor> collectionM124731g = this.f160937b.m124731g(DescriptorUtilsKt.m128885o(lazyJavaClassDescriptorM124786z), FallbackBuiltIns.f160892h.m124704a());
        ClassDescriptor classDescriptor2 = (ClassDescriptor) CollectionsKt.m123305H0(collectionM124731g);
        if (classDescriptor2 == null) {
            return C41063f.m123527n();
        }
        SmartSet.Companion companion = SmartSet.f164189f;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collectionM124731g, 10));
        Iterator<T> it = collectionM124731g.iterator();
        while (it.hasNext()) {
            arrayList.add(DescriptorUtilsKt.m128885o((ClassDescriptor) it.next()));
        }
        SmartSet smartSetM130067b = companion.m130067b(arrayList);
        boolean zM124728c = this.f160937b.m124728c(classDescriptor);
        MemberScope memberScopeMo124822I = this.f160941f.mo129348a(DescriptorUtilsKt.m128885o(lazyJavaClassDescriptorM124786z), new C63216k(lazyJavaClassDescriptorM124786z, classDescriptor2)).mo124822I();
        Intrinsics.checkNotNullExpressionValue(memberScopeMo124822I, "getUnsubstitutedMemberScope(...)");
        Collection<? extends SimpleFunctionDescriptor> collectionInvoke = function1.invoke(memberScopeMo124822I);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionInvoke) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) obj;
            if (simpleFunctionDescriptor.mo124818h() == CallableMemberDescriptor.Kind.DECLARATION && simpleFunctionDescriptor.getVisibility().m124874d() && !KotlinBuiltIns.m124532k0(simpleFunctionDescriptor)) {
                Collection<? extends FunctionDescriptor> collectionMo124812g = simpleFunctionDescriptor.mo124812g();
                Intrinsics.checkNotNullExpressionValue(collectionMo124812g, "getOverriddenDescriptors(...)");
                Collection<? extends FunctionDescriptor> collection = collectionMo124812g;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator<T> it4 = collection.iterator();
                    while (it4.hasNext()) {
                        DeclarationDescriptor declarationDescriptorMo124658b = ((FunctionDescriptor) it4.next()).mo124658b();
                        Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
                        if (smartSetM130067b.contains(DescriptorUtilsKt.m128885o(declarationDescriptorMo124658b))) {
                            break;
                        }
                    }
                }
                if (!m124774E(simpleFunctionDescriptor, zM124728c)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: v */
    public final SimpleType m124784v() {
        return (SimpleType) StorageKt.m129397a(this.f160940e, this, f160935i[1]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    @NotNull
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public Set<Name> mo124780e(@NotNull ClassDescriptor classDescriptor) {
        LazyJavaClassMemberScope lazyJavaClassMemberScopeM125843U0;
        Set<Name> setMo125093a;
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (!m124773D().m124751b()) {
            return C41081x.m123629e();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorM124786z = m124786z(classDescriptor);
        return (lazyJavaClassDescriptorM124786z == null || (lazyJavaClassMemberScopeM125843U0 = lazyJavaClassDescriptorM124786z.mo124822I()) == null || (setMo125093a = lazyJavaClassMemberScopeM125843U0.mo125093a()) == null) ? C41081x.m123629e() : setMo125093a;
    }

    /* renamed from: z */
    public final LazyJavaClassDescriptor m124786z(ClassDescriptor classDescriptor) {
        ClassId classIdM124718n;
        FqName fqNameM127839a;
        if (KotlinBuiltIns.m124518a0(classDescriptor) || !KotlinBuiltIns.m124511B0(classDescriptor)) {
            return null;
        }
        FqNameUnsafe fqNameUnsafeM128886p = DescriptorUtilsKt.m128886p(classDescriptor);
        if (fqNameUnsafeM128886p.m127868f() && (classIdM124718n = JavaToKotlinClassMap.f160894a.m124718n(fqNameUnsafeM128886p)) != null && (fqNameM127839a = classIdM124718n.m127839a()) != null) {
            ClassDescriptor classDescriptorM124850d = DescriptorUtilKt.m124850d(m124773D().m124750a(), fqNameM127839a, NoLookupLocation.f161468g);
            if (classDescriptorM124850d instanceof LazyJavaClassDescriptor) {
                return (LazyJavaClassDescriptor) classDescriptorM124850d;
            }
        }
        return null;
    }
}
