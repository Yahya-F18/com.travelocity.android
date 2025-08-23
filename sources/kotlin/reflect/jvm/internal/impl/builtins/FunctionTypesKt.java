package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKindExtractor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: functionTypes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class FunctionTypesKt {
    /* renamed from: a */
    public static final int m124488a(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        AnnotationDescriptor annotationDescriptorMo30119c = kotlinType.getAnnotations().mo30119c(StandardNames.FqNames.f160741D);
        if (annotationDescriptorMo30119c == null) {
            return 0;
        }
        ConstantValue constantValue = (ConstantValue) C41077t.m123591k(annotationDescriptorMo30119c.mo30113a(), StandardNames.f160725q);
        Intrinsics.m123813h(constantValue, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((IntValue) constantValue).mo128819b().intValue();
    }

    @JvmOverloads
    @NotNull
    /* renamed from: b */
    public static final SimpleType m124489b(@NotNull KotlinBuiltIns builtIns, @NotNull Annotations annotations, KotlinType kotlinType, @NotNull List<? extends KotlinType> contextReceiverTypes, @NotNull List<? extends KotlinType> parameterTypes, List<Name> list, @NotNull KotlinType returnType, boolean z14) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        List<TypeProjection> listM124494g = m124494g(kotlinType, contextReceiverTypes, parameterTypes, list, returnType, builtIns);
        ClassDescriptor classDescriptorM124493f = m124493f(builtIns, parameterTypes.size() + contextReceiverTypes.size() + (kotlinType == null ? 0 : 1), z14);
        if (kotlinType != null) {
            annotations = m124508u(annotations, builtIns);
        }
        if (!contextReceiverTypes.isEmpty()) {
            annotations = m124507t(annotations, builtIns, contextReceiverTypes.size());
        }
        return KotlinTypeFactory.m129538h(TypeAttributesKt.m129620b(annotations), classDescriptorM124493f, listM124494g);
    }

    /* renamed from: d */
    public static final Name m124491d(@NotNull KotlinType kotlinType) {
        String strMo128819b;
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        AnnotationDescriptor annotationDescriptorMo30119c = kotlinType.getAnnotations().mo30119c(StandardNames.FqNames.f160743E);
        if (annotationDescriptorMo30119c == null) {
            return null;
        }
        Object objB1 = CollectionsKt.m123325b1(annotationDescriptorMo30119c.mo30113a().values());
        StringValue stringValue = objB1 instanceof StringValue ? (StringValue) objB1 : null;
        if (stringValue != null && (strMo128819b = stringValue.mo128819b()) != null) {
            if (!Name.m127886q(strMo128819b)) {
                strMo128819b = null;
            }
            if (strMo128819b != null) {
                return Name.m127885m(strMo128819b);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: e */
    public static final List<KotlinType> m124492e(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        m124503p(kotlinType);
        int iM124488a = m124488a(kotlinType);
        if (iM124488a == 0) {
            return C41063f.m123527n();
        }
        List<TypeProjection> listSubList = kotlinType.mo128790K0().subList(0, iM124488a);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: f */
    public static final ClassDescriptor m124493f(@NotNull KotlinBuiltIns builtIns, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        ClassDescriptor classDescriptorM124568X = z14 ? builtIns.m124568X(i14) : builtIns.m124549C(i14);
        Intrinsics.m123812g(classDescriptorM124568X);
        return classDescriptorM124568X;
    }

    @NotNull
    /* renamed from: g */
    public static final List<TypeProjection> m124494g(KotlinType kotlinType, @NotNull List<? extends KotlinType> contextReceiverTypes, @NotNull List<? extends KotlinType> parameterTypes, List<Name> list, @NotNull KotlinType returnType, @NotNull KotlinBuiltIns builtIns) {
        Name name;
        KotlinBuiltIns kotlinBuiltIns;
        Intrinsics.checkNotNullParameter(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        int i14 = 0;
        ArrayList arrayList = new ArrayList(parameterTypes.size() + contextReceiverTypes.size() + (kotlinType != null ? 1 : 0) + 1);
        List<? extends KotlinType> list2 = contextReceiverTypes;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(TypeUtilsKt.m129931d((KotlinType) it.next()));
        }
        arrayList.addAll(arrayList2);
        kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(arrayList, kotlinType != null ? TypeUtilsKt.m129931d(kotlinType) : null);
        for (Object obj : parameterTypes) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            KotlinType kotlinTypeM129924C = (KotlinType) obj;
            if (list == null || (name = list.get(i14)) == null || name.m127891p()) {
                name = null;
            }
            if (name != null) {
                FqName fqName = StandardNames.FqNames.f160743E;
                Name name2 = StandardNames.f160721m;
                String strM127888b = name.m127888b();
                Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
                Map mapM123584f = C41076s.m123584f(TuplesKt.m122991a(name2, new StringValue(strM127888b)));
                kotlinBuiltIns = builtIns;
                kotlinTypeM129924C = TypeUtilsKt.m129924C(kotlinTypeM129924C, Annotations.f161070o0.m125011a(CollectionsKt.m123318U0(kotlinTypeM129924C.getAnnotations(), new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName, mapM123584f, false, 8, null))));
            } else {
                kotlinBuiltIns = builtIns;
            }
            arrayList.add(TypeUtilsKt.m129931d(kotlinTypeM129924C));
            i14 = i15;
            builtIns = kotlinBuiltIns;
        }
        arrayList.add(TypeUtilsKt.m129931d(returnType));
        return arrayList;
    }

    /* renamed from: h */
    public static final FunctionTypeKind m124495h(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        if ((declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.m124511B0(declarationDescriptor)) {
            return m124496i(DescriptorUtilsKt.m128886p(declarationDescriptor));
        }
        return null;
    }

    /* renamed from: i */
    public static final FunctionTypeKind m124496i(FqNameUnsafe fqNameUnsafe) {
        if (!fqNameUnsafe.m127868f() || fqNameUnsafe.m127867e()) {
            return null;
        }
        FunctionTypeKindExtractor functionTypeKindExtractorM124696a = FunctionTypeKindExtractor.f160884c.m124696a();
        FqName fqNameM127856e = fqNameUnsafe.m127874l().m127856e();
        Intrinsics.checkNotNullExpressionValue(fqNameM127856e, "parent(...)");
        String strM127888b = fqNameUnsafe.m127871i().m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        return functionTypeKindExtractorM124696a.m124693b(fqNameM127856e, strM127888b);
    }

    /* renamed from: j */
    public static final FunctionTypeKind m124497j(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c != null) {
            return m124495h(classifierDescriptorMo124677c);
        }
        return null;
    }

    /* renamed from: k */
    public static final KotlinType m124498k(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        m124503p(kotlinType);
        if (!m124506s(kotlinType)) {
            return null;
        }
        return kotlinType.mo128790K0().get(m124488a(kotlinType)).getType();
    }

    @NotNull
    /* renamed from: l */
    public static final KotlinType m124499l(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        m124503p(kotlinType);
        KotlinType type = ((TypeProjection) CollectionsKt.m123304G0(kotlinType.mo128790K0())).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    @NotNull
    /* renamed from: m */
    public static final List<TypeProjection> m124500m(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        m124503p(kotlinType);
        return kotlinType.mo128790K0().subList(m124488a(kotlinType) + (m124501n(kotlinType) ? 1 : 0), r0.size() - 1);
    }

    /* renamed from: n */
    public static final boolean m124501n(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return m124503p(kotlinType) && m124506s(kotlinType);
    }

    /* renamed from: o */
    public static final boolean m124502o(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        FunctionTypeKind functionTypeKindM124495h = m124495h(declarationDescriptor);
        return Intrinsics.m123810e(functionTypeKindM124495h, FunctionTypeKind.Function.f160880e) || Intrinsics.m123810e(functionTypeKindM124495h, FunctionTypeKind.SuspendFunction.f160883e);
    }

    /* renamed from: p */
    public static final boolean m124503p(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        return classifierDescriptorMo124677c != null && m124502o(classifierDescriptorMo124677c);
    }

    /* renamed from: q */
    public static final boolean m124504q(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return Intrinsics.m123810e(m124497j(kotlinType), FunctionTypeKind.Function.f160880e);
    }

    /* renamed from: r */
    public static final boolean m124505r(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return Intrinsics.m123810e(m124497j(kotlinType), FunctionTypeKind.SuspendFunction.f160883e);
    }

    /* renamed from: s */
    public static final boolean m124506s(KotlinType kotlinType) {
        return kotlinType.getAnnotations().mo30119c(StandardNames.FqNames.f160739C) != null;
    }

    @NotNull
    /* renamed from: t */
    public static final Annotations m124507t(@NotNull Annotations annotations, @NotNull KotlinBuiltIns builtIns, int i14) {
        Intrinsics.checkNotNullParameter(annotations, "<this>");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        FqName fqName = StandardNames.FqNames.f160741D;
        return annotations.mo30117V0(fqName) ? annotations : Annotations.f161070o0.m125011a(CollectionsKt.m123318U0(annotations, new BuiltInAnnotationDescriptor(builtIns, fqName, C41076s.m123584f(TuplesKt.m122991a(StandardNames.f160725q, new IntValue(i14))), false, 8, null)));
    }

    @NotNull
    /* renamed from: u */
    public static final Annotations m124508u(@NotNull Annotations annotations, @NotNull KotlinBuiltIns builtIns) {
        Intrinsics.checkNotNullParameter(annotations, "<this>");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        FqName fqName = StandardNames.FqNames.f160739C;
        return annotations.mo30117V0(fqName) ? annotations : Annotations.f161070o0.m125011a(CollectionsKt.m123318U0(annotations, new BuiltInAnnotationDescriptor(builtIns, fqName, C41077t.m123590j(), false, 8, null)));
    }
}
