package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import bv3.C7095s0;
import bv3.C7097t0;
import bv3.C7099u0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: signatureEnhancement.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class SignatureEnhancement {

    /* renamed from: a */
    @NotNull
    public final JavaTypeEnhancement f161916a;

    public SignatureEnhancement(@NotNull JavaTypeEnhancement typeEnhancement) {
        Intrinsics.checkNotNullParameter(typeEnhancement, "typeEnhancement");
        this.f161916a = typeEnhancement;
    }

    /* renamed from: g */
    public static final Boolean m126215g(UnwrappedType unwrappedType) {
        ClassifierDescriptor classifierDescriptorMo124677c = unwrappedType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c == null) {
            return Boolean.FALSE;
        }
        Name name = classifierDescriptorMo124677c.getName();
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f160894a;
        return Boolean.valueOf(Intrinsics.m123810e(name, javaToKotlinClassMap.m124712h().m127858g()) && Intrinsics.m123810e(DescriptorUtilsKt.m128881k(classifierDescriptorMo124677c), javaToKotlinClassMap.m124712h()));
    }

    /* renamed from: j */
    public static /* synthetic */ KotlinType m126216j(SignatureEnhancement signatureEnhancement, C7099u0 c7099u0, KotlinType kotlinType, List list, TypeEnhancementInfo typeEnhancementInfo, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            typeEnhancementInfo = null;
        }
        TypeEnhancementInfo typeEnhancementInfo2 = typeEnhancementInfo;
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        return signatureEnhancement.m126223h(c7099u0, kotlinType, list, typeEnhancementInfo2, z14);
    }

    /* renamed from: k */
    public static /* synthetic */ KotlinType m126217k(SignatureEnhancement signatureEnhancement, CallableMemberDescriptor callableMemberDescriptor, Annotated annotated, boolean z14, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, TypeEnhancementInfo typeEnhancementInfo, boolean z15, Function1 function1, int i14, Object obj) {
        return signatureEnhancement.m126224i(callableMemberDescriptor, annotated, z14, lazyJavaResolverContext, annotationQualifierApplicabilityType, typeEnhancementInfo, (i14 & 32) != 0 ? false : z15, function1);
    }

    /* renamed from: m */
    public static final KotlinType m126218m(CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        KotlinType returnType = it.getReturnType();
        Intrinsics.m123812g(returnType);
        return returnType;
    }

    /* renamed from: n */
    public static final KotlinType m126219n(CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0 = it.mo124813h0();
        Intrinsics.m123812g(receiverParameterDescriptorMo124813h0);
        KotlinType type = receiverParameterDescriptorMo124813h0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    /* renamed from: o */
    public static final KotlinType m126220o(ValueParameterDescriptor valueParameterDescriptor, CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        KotlinType type = it.mo124814j().get(valueParameterDescriptor.getIndex()).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    /* renamed from: s */
    public static final boolean m126221s(UnwrappedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof RawType;
    }

    /* renamed from: f */
    public final boolean m126222f(KotlinType kotlinType) {
        return TypeUtils.m129701c(kotlinType, C7097t0.f36960d);
    }

    /* renamed from: h */
    public final KotlinType m126223h(C7099u0 c7099u0, KotlinType kotlinType, List<? extends KotlinType> list, TypeEnhancementInfo typeEnhancementInfo, boolean z14) {
        return this.f161916a.m126100a(kotlinType, c7099u0.m126087d(kotlinType, list, typeEnhancementInfo, z14), c7099u0.mo30141z());
    }

    /* renamed from: i */
    public final KotlinType m126224i(CallableMemberDescriptor callableMemberDescriptor, Annotated annotated, boolean z14, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, TypeEnhancementInfo typeEnhancementInfo, boolean z15, Function1<? super CallableMemberDescriptor, ? extends KotlinType> function1) {
        C7099u0 c7099u0 = new C7099u0(annotated, z14, lazyJavaResolverContext, annotationQualifierApplicabilityType, false, 16, null);
        KotlinType kotlinTypeInvoke = function1.invoke(callableMemberDescriptor);
        Collection<? extends CallableMemberDescriptor> collectionMo124812g = callableMemberDescriptor.mo124812g();
        Intrinsics.checkNotNullExpressionValue(collectionMo124812g, "getOverriddenDescriptors(...)");
        Collection<? extends CallableMemberDescriptor> collection = collectionMo124812g;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collection, 10));
        for (CallableMemberDescriptor callableMemberDescriptor2 : collection) {
            Intrinsics.m123812g(callableMemberDescriptor2);
            arrayList.add(function1.invoke(callableMemberDescriptor2));
        }
        return m126223h(c7099u0, kotlinTypeInvoke, arrayList, typeEnhancementInfo, z15);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0221, code lost:
    
        if (r0 == null) goto L133;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <D extends kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor> D m126225l(D r18, kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext r19) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.m126225l(kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext):kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: p */
    public final <D extends CallableMemberDescriptor> Collection<D> m126226p(@NotNull LazyJavaResolverContext c14, @NotNull Collection<? extends D> platformSignatures) {
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(platformSignatures, "platformSignatures");
        Collection<? extends D> collection = platformSignatures;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(m126225l((CallableMemberDescriptor) it.next(), c14));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: q */
    public final KotlinType m126227q(@NotNull KotlinType type, @NotNull LazyJavaResolverContext context) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        KotlinType kotlinTypeM126216j = m126216j(this, new C7099u0(null, false, context, AnnotationQualifierApplicabilityType.f161503h, true), type, C41063f.m123527n(), null, false, 12, null);
        return kotlinTypeM126216j == null ? type : kotlinTypeM126216j;
    }

    @NotNull
    /* renamed from: r */
    public final List<KotlinType> m126228r(@NotNull TypeParameterDescriptor typeParameter, @NotNull List<? extends KotlinType> bounds, @NotNull LazyJavaResolverContext context) {
        KotlinType kotlinType;
        KotlinType kotlinTypeM126216j;
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(context, "context");
        List<? extends KotlinType> list = bounds;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (KotlinType kotlinType2 : list) {
            if (TypeUtilsKt.m129932e(kotlinType2, C7095s0.f36957d)) {
                kotlinType = kotlinType2;
            } else {
                kotlinType = kotlinType2;
                kotlinTypeM126216j = m126216j(this, new C7099u0(typeParameter, false, context, AnnotationQualifierApplicabilityType.f161504i, false, 16, null), kotlinType, C41063f.m123527n(), null, false, 12, null);
                if (kotlinTypeM126216j == null) {
                }
                arrayList.add(kotlinTypeM126216j);
            }
            kotlinTypeM126216j = kotlinType;
            arrayList.add(kotlinTypeM126216j);
        }
        return arrayList;
    }

    /* renamed from: t */
    public final KotlinType m126229t(CallableMemberDescriptor callableMemberDescriptor, ValueParameterDescriptor valueParameterDescriptor, LazyJavaResolverContext lazyJavaResolverContext, TypeEnhancementInfo typeEnhancementInfo, boolean z14, Function1<? super CallableMemberDescriptor, ? extends KotlinType> function1) {
        LazyJavaResolverContext lazyJavaResolverContextM125749k;
        return m126224i(callableMemberDescriptor, valueParameterDescriptor, false, (valueParameterDescriptor == null || (lazyJavaResolverContextM125749k = ContextKt.m125749k(lazyJavaResolverContext, valueParameterDescriptor.getAnnotations())) == null) ? lazyJavaResolverContext : lazyJavaResolverContextM125749k, AnnotationQualifierApplicabilityType.f161501f, typeEnhancementInfo, z14, function1);
    }

    /* renamed from: u */
    public final <D extends CallableMemberDescriptor> Annotations m126230u(D d14, LazyJavaResolverContext lazyJavaResolverContext) {
        ClassifierDescriptor classifierDescriptorM124847a = DescriptorUtilKt.m124847a(d14);
        if (classifierDescriptorM124847a == null) {
            return d14.getAnnotations();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptor = classifierDescriptorM124847a instanceof LazyJavaClassDescriptor ? (LazyJavaClassDescriptor) classifierDescriptorM124847a : null;
        List<JavaAnnotation> listM125842T0 = lazyJavaClassDescriptor != null ? lazyJavaClassDescriptor.m125842T0() : null;
        List<JavaAnnotation> list = listM125842T0;
        if (list == null || list.isEmpty()) {
            return d14.getAnnotations();
        }
        List<JavaAnnotation> list2 = listM125842T0;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new LazyJavaAnnotationDescriptor(lazyJavaResolverContext, (JavaAnnotation) it.next(), true));
        }
        return Annotations.f161070o0.m125011a(CollectionsKt.m123317T0(d14.getAnnotations(), arrayList));
    }
}
