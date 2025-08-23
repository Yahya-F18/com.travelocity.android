package kotlin.reflect.jvm.internal.calls;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValueClassAwareCaller.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0014\u001a\u00020\u0013*\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a@\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00110\u0018¢\u0006\u0002\b\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010\u001f\u001a\u00020\u0011*\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a=\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\n\b\u0000\u0010!*\u0004\u0018\u00010\u0016*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0011*\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010'\u001a\u00020\t*\u0006\u0012\u0002\b\u00030&2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010)\u001a\u00020\t*\u0006\u0012\u0002\b\u00030&2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010(\u001a\u0019\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010&*\u00020\u001cH\u0002¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010&*\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b-\u0010.\u001a\u001f\u00100\u001a\u0004\u0018\u00010/*\u0004\u0018\u00010/2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b0\u00101\"\u001a\u00104\u001a\u0004\u0018\u00010\u001c*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;", "", "u", "(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/types/SimpleType;", "type", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "descriptor", "", "Ljava/lang/reflect/Method;", "p", "(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/util/List;", "n", "(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Ljava/util/List;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "expectedArgsSize", "", "isDefault", "", "g", "(Lkotlin/reflect/jvm/internal/calls/Caller;ILkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)V", "Ljava/lang/reflect/Member;", "member", "Lkotlin/Function1;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "Lkotlin/ExtensionFunctionType;", "isSpecificClass", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "r", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Ljava/lang/reflect/Member;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/reflect/Member;)Z", "M", "i", "(Lkotlin/reflect/jvm/internal/calls/Caller;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Z)Lkotlin/reflect/jvm/internal/calls/Caller;", "q", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z", "Ljava/lang/Class;", "m", "(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/reflect/Method;", "k", "t", "(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;", "s", "(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Ljava/lang/Class;", "", "h", "(Ljava/lang/Object;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/Object;", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "expectedReceiverType", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ValueClassAwareCallerKt {
    /* renamed from: a */
    public static final boolean m124451a(Member member) {
        if (member.getDeclaringClass() == null) {
            return false;
        }
        return !JvmClassMappingKt.m123765e(r0).mo123791v();
    }

    /* renamed from: g */
    public static final void m124457g(Caller<?> caller, int i14, CallableMemberDescriptor callableMemberDescriptor, boolean z14) {
        if (CallerKt.m124437a(caller) == i14) {
            return;
        }
        throw new KotlinReflectionInternalError("Inconsistent number of parameters in the descriptor and Java reflection object: " + CallerKt.m124437a(caller) + " != " + i14 + "\nCalling: " + callableMemberDescriptor + "\nParameter types: " + caller.mo124407b() + ")\nDefault: " + z14);
    }

    /* renamed from: h */
    public static final Object m124458h(Object obj, @NotNull CallableMemberDescriptor descriptor) {
        KotlinType kotlinTypeM124462l;
        Class<?> clsM124470t;
        Method methodM124463m;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (((descriptor instanceof PropertyDescriptor) && InlineClassesUtilsKt.m128627e((VariableDescriptor) descriptor)) || (kotlinTypeM124462l = m124462l(descriptor)) == null || (clsM124470t = m124470t(kotlinTypeM124462l)) == null || (methodM124463m = m124463m(clsM124470t, descriptor)) == null) ? obj : methodM124463m.invoke(obj, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <M extends java.lang.reflect.Member> kotlin.reflect.jvm.internal.calls.Caller<M> m124459i(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.calls.Caller<? extends M> r3, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r4, boolean r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt.m128623a(r4)
            if (r0 != 0) goto L96
            java.util.List r0 = r4.mo124808D0()
            java.lang.String r1 = "getContextReceiverParameters(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            java.lang.String r2 = "getType(...)"
            if (r1 == 0) goto L2b
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L2b
            goto L49
        L2b:
            java.util.Iterator r0 = r0.iterator()
        L2f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r0.next()
            kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor r1 = (kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor) r1
            kotlin.reflect.jvm.internal.impl.types.KotlinType r1 = r1.getType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            boolean r1 = kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt.m128630h(r1)
            if (r1 == 0) goto L2f
            goto L96
        L49:
            java.util.List r0 = r4.mo124814j()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L62
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L62
            goto L80
        L62:
            java.util.Iterator r0 = r0.iterator()
        L66:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L80
            java.lang.Object r1 = r0.next()
            kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor r1 = (kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor) r1
            kotlin.reflect.jvm.internal.impl.types.KotlinType r1 = r1.getType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            boolean r1 = kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt.m128630h(r1)
            if (r1 == 0) goto L66
            goto L96
        L80:
            kotlin.reflect.jvm.internal.impl.types.KotlinType r0 = r4.getReturnType()
            if (r0 == 0) goto L8e
            boolean r0 = kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt.m128625c(r0)
            r1 = 1
            if (r0 != r1) goto L8e
            goto L96
        L8e:
            boolean r0 = m124467q(r4)
            if (r0 == 0) goto L95
            goto L96
        L95:
            return r3
        L96:
            kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller r0 = new kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller
            r0.<init>(r4, r3, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt.m124459i(kotlin.reflect.jvm.internal.calls.Caller, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, boolean):kotlin.reflect.jvm.internal.calls.Caller");
    }

    /* renamed from: j */
    public static /* synthetic */ Caller m124460j(Caller caller, CallableMemberDescriptor callableMemberDescriptor, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m124459i(caller, callableMemberDescriptor, z14);
    }

    /* renamed from: k */
    public static final Method m124461k(Class<?> cls, CallableMemberDescriptor callableMemberDescriptor) {
        try {
            return cls.getDeclaredMethod("box-impl", m124463m(cls, callableMemberDescriptor).getReturnType());
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No box method found in inline class: " + cls + " (calling " + callableMemberDescriptor + ')');
        }
    }

    /* renamed from: l */
    public static final KotlinType m124462l(CallableMemberDescriptor callableMemberDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0 = callableMemberDescriptor.mo124813h0();
        ReceiverParameterDescriptor receiverParameterDescriptorMo124811e0 = callableMemberDescriptor.mo124811e0();
        if (receiverParameterDescriptorMo124813h0 != null) {
            return receiverParameterDescriptorMo124813h0.getType();
        }
        if (receiverParameterDescriptorMo124811e0 == null) {
            return null;
        }
        if (callableMemberDescriptor instanceof ConstructorDescriptor) {
            return receiverParameterDescriptorMo124811e0.getType();
        }
        DeclarationDescriptor declarationDescriptorMo124658b = callableMemberDescriptor.mo124658b();
        ClassDescriptor classDescriptor = declarationDescriptorMo124658b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo124658b : null;
        if (classDescriptor != null) {
            return classDescriptor.mo124825t();
        }
        return null;
    }

    @NotNull
    /* renamed from: m */
    public static final Method m124463m(@NotNull Class<?> cls, @NotNull CallableMemberDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        try {
            return cls.getDeclaredMethod("unbox-impl", null);
        } catch (NoSuchMethodException unused) {
            throw new KotlinReflectionInternalError("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    /* renamed from: n */
    public static final List<Method> m124464n(@NotNull SimpleType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<String> listM124465o = m124465o(TypeSubstitutionKt.m129669a(type));
        if (listM124465o == null) {
            return null;
        }
        List<String> list = listM124465o;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        ClassifierDescriptor classifierDescriptorMo124677c = type.mo128792M0().mo124677c();
        Intrinsics.m123813h(classifierDescriptorMo124677c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class<?> clsM124402q = UtilKt.m124402q((ClassDescriptor) classifierDescriptorMo124677c);
        Intrinsics.m123812g(clsM124402q);
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(clsM124402q.getDeclaredMethod((String) it4.next(), null));
        }
        return arrayList2;
    }

    /* renamed from: o */
    public static final List<String> m124465o(SimpleType simpleType) {
        Collection collectionM123518e;
        if (!InlineClassesUtilsKt.m128631i(simpleType)) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo124677c = simpleType.mo128792M0().mo124677c();
        Intrinsics.m123813h(classifierDescriptorMo124677c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        MultiFieldValueClassRepresentation<SimpleType> multiFieldValueClassRepresentationM128890t = DescriptorUtilsKt.m128890t((ClassDescriptor) classifierDescriptorMo124677c);
        Intrinsics.m123812g(multiFieldValueClassRepresentationM128890t);
        Iterable<Pair> iterableM124921c = multiFieldValueClassRepresentationM128890t.m124921c();
        ArrayList arrayList = new ArrayList();
        for (Pair pair : iterableM124921c) {
            Name name = (Name) pair.m122967a();
            List<String> listM124465o = m124465o((SimpleType) pair.m122968b());
            if (listM124465o != null) {
                List<String> list = listM124465o;
                collectionM123518e = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    collectionM123518e.add(name.m127890k() + '-' + ((String) it.next()));
                }
            } else {
                collectionM123518e = C41062e.m123518e(name.m127890k());
            }
            C41068k.m123544E(arrayList, collectionM123518e);
        }
        return arrayList;
    }

    /* renamed from: p */
    public static final List<Method> m124466p(SimpleType simpleType, CallableMemberDescriptor callableMemberDescriptor) {
        Method methodM124463m;
        List<Method> listM124464n = m124464n(simpleType);
        if (listM124464n != null) {
            return listM124464n;
        }
        Class<?> clsM124470t = m124470t(simpleType);
        if (clsM124470t == null || (methodM124463m = m124463m(clsM124470t, callableMemberDescriptor)) == null) {
            return null;
        }
        return C41062e.m123518e(methodM124463m);
    }

    /* renamed from: q */
    public static final boolean m124467q(CallableMemberDescriptor callableMemberDescriptor) {
        KotlinType kotlinTypeM124462l = m124462l(callableMemberDescriptor);
        return kotlinTypeM124462l != null && InlineClassesUtilsKt.m128630h(kotlinTypeM124462l);
    }

    /* renamed from: r */
    public static final List<KotlinType> m124468r(CallableMemberDescriptor callableMemberDescriptor, Member member, Function1<? super ClassDescriptor, Boolean> function1) {
        ArrayList arrayList = new ArrayList();
        ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0 = callableMemberDescriptor.mo124813h0();
        KotlinType type = receiverParameterDescriptorMo124813h0 != null ? receiverParameterDescriptorMo124813h0.getType() : null;
        if (type != null) {
            arrayList.add(type);
        } else if (callableMemberDescriptor instanceof ConstructorDescriptor) {
            ClassDescriptor classDescriptorMo124831L = ((ConstructorDescriptor) callableMemberDescriptor).mo124831L();
            Intrinsics.checkNotNullExpressionValue(classDescriptorMo124831L, "getConstructedClass(...)");
            if (classDescriptorMo124831L.mo124674y()) {
                DeclarationDescriptor declarationDescriptorMo124658b = classDescriptorMo124831L.mo124658b();
                Intrinsics.m123813h(declarationDescriptorMo124658b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                arrayList.add(((ClassDescriptor) declarationDescriptorMo124658b).mo124825t());
            }
        } else {
            DeclarationDescriptor declarationDescriptorMo124658b2 = callableMemberDescriptor.mo124658b();
            Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b2, "getContainingDeclaration(...)");
            if ((declarationDescriptorMo124658b2 instanceof ClassDescriptor) && function1.invoke(declarationDescriptorMo124658b2).booleanValue()) {
                if (member == null || !m124451a(member)) {
                    arrayList.add(((ClassDescriptor) declarationDescriptorMo124658b2).mo124825t());
                } else {
                    SimpleType simpleTypeMo124825t = ((ClassDescriptor) declarationDescriptorMo124658b2).mo124825t();
                    Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
                    arrayList.add(TypeUtilsKt.m129923B(simpleTypeMo124825t));
                }
            }
        }
        List<ValueParameterDescriptor> listMo124814j = callableMemberDescriptor.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        Iterator<T> it = listMo124814j.iterator();
        while (it.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it.next()).getType());
        }
        return arrayList;
    }

    /* renamed from: s */
    public static final Class<?> m124469s(DeclarationDescriptor declarationDescriptor) {
        if (!(declarationDescriptor instanceof ClassDescriptor) || !InlineClassesUtilsKt.m128624b(declarationDescriptor)) {
            return null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
        Class<?> clsM124402q = UtilKt.m124402q(classDescriptor);
        if (clsM124402q != null) {
            return clsM124402q;
        }
        throw new KotlinReflectionInternalError("Class object for the class " + classDescriptor.getName() + " cannot be found (classId=" + DescriptorUtilsKt.m128884n((ClassifierDescriptor) declarationDescriptor) + ')');
    }

    /* renamed from: t */
    public static final Class<?> m124470t(KotlinType kotlinType) {
        KotlinType kotlinTypeM128633k;
        Class<?> clsM124469s = m124469s(kotlinType.mo128792M0().mo124677c());
        if (clsM124469s == null) {
            return null;
        }
        if (TypeUtils.m129710l(kotlinType) && ((kotlinTypeM128633k = InlineClassesUtilsKt.m128633k(kotlinType)) == null || TypeUtils.m129710l(kotlinTypeM128633k) || KotlinBuiltIns.m124540s0(kotlinTypeM128633k))) {
            return null;
        }
        return clsM124469s;
    }

    @NotNull
    /* renamed from: u */
    public static final String m124471u(@NotNull ClassifierDescriptor classifierDescriptor) {
        Intrinsics.checkNotNullParameter(classifierDescriptor, "<this>");
        ClassId classIdM128884n = DescriptorUtilsKt.m128884n(classifierDescriptor);
        Intrinsics.m123812g(classIdM128884n);
        return ClassMapperLite.m127805b(classIdM128884n.m127840b());
    }
}
