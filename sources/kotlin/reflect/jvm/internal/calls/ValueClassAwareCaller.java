package kotlin.reflect.jvm.internal.calls;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValueClassAwareCaller.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002 \u0001*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002\u0015-B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0015\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020&0*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010+¨\u0006."}, m122960d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller;", "Ljava/lang/reflect/Member;", "M", "Lkotlin/reflect/jvm/internal/calls/Caller;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "descriptor", "oldCaller", "", "isDefault", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller;Z)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlin/ranges/IntRange;", PhoneLaunchActivity.TAG, "(I)Lkotlin/ranges/IntRange;", "", "args", "", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/reflect/Member;", "()Ljava/lang/reflect/Member;", "member", "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$a;", "d", "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$a;", "data", "e", "[Lkotlin/ranges/IntRange;", "slices", "hasMfvcParameters", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "", "()Ljava/util/List;", "parameterTypes", "MultiFieldValueClassPrimaryConstructorCaller", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ValueClassAwareCaller<M extends Member> implements Caller<M> {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isDefault;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Caller<M> caller;

    /* renamed from: c, reason: from kotlin metadata */
    public final M member;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C41134a data;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final IntRange[] slices;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean hasMfvcParameters;

    /* compiled from: ValueClassAwareCaller.kt */
    @Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR'\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\t0\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001eR \u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\u0017\u0010\u001eR\u0016\u0010$\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010#R\u0014\u0010'\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "descriptor", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "", "constructorDesc", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "originalParameters", "<init>", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List;)V", "", "args", "", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/lang/reflect/Method;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/reflect/Method;", "constructorImpl", "b", "boxMethod", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "parameterUnboxMethods", "Ljava/lang/Class;", "d", "()Ljava/util/List;", "originalParametersGroups", "Ljava/lang/reflect/Type;", "e", "parameterTypes", "()Ljava/lang/Void;", "member", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class MultiFieldValueClassPrimaryConstructorCaller implements Caller {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Method constructorImpl;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Method boxMethod;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<List<Method>> parameterUnboxMethods;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<List<Class<?>>> originalParametersGroups;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final List<Type> parameterTypes;

        public MultiFieldValueClassPrimaryConstructorCaller(@NotNull FunctionDescriptor descriptor, @NotNull KDeclarationContainerImpl container, @NotNull String constructorDesc, @NotNull List<? extends ParameterDescriptor> originalParameters) throws NoSuchMethodException, SecurityException {
            Collection collectionM123518e;
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(constructorDesc, "constructorDesc");
            Intrinsics.checkNotNullParameter(originalParameters, "originalParameters");
            Method methodM124220z = container.m124220z("constructor-impl", constructorDesc);
            Intrinsics.m123812g(methodM124220z);
            this.constructorImpl = methodM124220z;
            Method methodM124220z2 = container.m124220z("box-impl", StringsKt.m130283G0(constructorDesc, "V") + ReflectClassUtilKt.m125367f(container.mo123786b()));
            Intrinsics.m123812g(methodM124220z2);
            this.boxMethod = methodM124220z2;
            List<? extends ParameterDescriptor> list = originalParameters;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                KotlinType type = ((ParameterDescriptor) it.next()).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                arrayList.add(ValueClassAwareCallerKt.m124466p(TypeSubstitutionKt.m129669a(type), descriptor));
            }
            this.parameterUnboxMethods = arrayList;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                ClassifierDescriptor classifierDescriptorMo124677c = ((ParameterDescriptor) obj).getType().mo128792M0().mo124677c();
                Intrinsics.m123813h(classifierDescriptorMo124677c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorMo124677c;
                List<Method> list2 = this.parameterUnboxMethods.get(i14);
                if (list2 != null) {
                    List<Method> list3 = list2;
                    collectionM123518e = new ArrayList(C41064g.m123540y(list3, 10));
                    Iterator<T> it4 = list3.iterator();
                    while (it4.hasNext()) {
                        collectionM123518e.add(((Method) it4.next()).getReturnType());
                    }
                } else {
                    Class<?> clsM124402q = UtilKt.m124402q(classDescriptor);
                    Intrinsics.m123812g(clsM124402q);
                    collectionM123518e = C41062e.m123518e(clsM124402q);
                }
                arrayList2.add(collectionM123518e);
                i14 = i15;
            }
            this.originalParametersGroups = arrayList2;
            this.parameterTypes = C41064g.m123538A(arrayList2);
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Member mo124406a() {
            return (Member) m124446c();
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        @NotNull
        /* renamed from: b */
        public List<Type> mo124407b() {
            return this.parameterTypes;
        }

        /* renamed from: c */
        public Void m124446c() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public Object call(@NotNull Object[] args) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Collection collectionM123518e;
            Intrinsics.checkNotNullParameter(args, "args");
            List<Pair> listM123278q1 = ArraysKt___ArraysKt.m123278q1(args, this.parameterUnboxMethods);
            ArrayList arrayList = new ArrayList();
            for (Pair pair : listM123278q1) {
                Object objM122967a = pair.m122967a();
                List list = (List) pair.m122968b();
                if (list != null) {
                    List list2 = list;
                    collectionM123518e = new ArrayList(C41064g.m123540y(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        collectionM123518e.add(((Method) it.next()).invoke(objM122967a, null));
                    }
                } else {
                    collectionM123518e = C41062e.m123518e(objM122967a);
                }
                C41068k.m123544E(arrayList, collectionM123518e);
            }
            Object[] array = arrayList.toArray(new Object[0]);
            this.constructorImpl.invoke(null, Arrays.copyOf(array, array.length));
            return this.boxMethod.invoke(null, Arrays.copyOf(array, array.length));
        }

        @NotNull
        /* renamed from: d */
        public final List<List<Class<?>>> m124447d() {
            return this.originalParametersGroups;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        @NotNull
        public Type getReturnType() {
            Class<?> returnType = this.boxMethod.getReturnType();
            Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
            return returnType;
        }
    }

    /* compiled from: ValueClassAwareCaller.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$a;", "", "Lkotlin/ranges/IntRange;", "argumentRange", "", "", "Ljava/lang/reflect/Method;", "unboxParameters", "box", "<init>", "(Lkotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "b", "[Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()[Ljava/util/List;", "Ljava/lang/reflect/Method;", "()Ljava/lang/reflect/Method;", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller$a */
    public static final class C41134a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final IntRange argumentRange;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<Method>[] unboxParameters;

        /* renamed from: c, reason: from kotlin metadata */
        public final Method box;

        public C41134a(@NotNull IntRange argumentRange, @NotNull List<Method>[] unboxParameters, Method method) {
            Intrinsics.checkNotNullParameter(argumentRange, "argumentRange");
            Intrinsics.checkNotNullParameter(unboxParameters, "unboxParameters");
            this.argumentRange = argumentRange;
            this.unboxParameters = unboxParameters;
            this.box = method;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IntRange getArgumentRange() {
            return this.argumentRange;
        }

        /* renamed from: b, reason: from getter */
        public final Method getBox() {
            return this.box;
        }

        @NotNull
        /* renamed from: c */
        public final List<Method>[] m124450c() {
            return this.unboxParameters;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082 A[LOOP:1: B:25:0x007c->B:27:0x0082, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ValueClassAwareCaller(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r11, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.calls.Caller<? extends M> r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller.<init>(kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.calls.Caller, boolean):void");
    }

    /* renamed from: d */
    public static final boolean m124443d(ClassDescriptor makeKotlinParameterTypes) {
        Intrinsics.checkNotNullParameter(makeKotlinParameterTypes, "$this$makeKotlinParameterTypes");
        return InlineClassesUtilsKt.m128629g(makeKotlinParameterTypes);
    }

    /* renamed from: e */
    public static final int m124444e(KotlinType kotlinType) {
        List<Method> listM124464n = ValueClassAwareCallerKt.m124464n(TypeSubstitutionKt.m129669a(kotlinType));
        if (listM124464n != null) {
            return listM124464n.size();
        }
        return 1;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    /* renamed from: a */
    public M mo124406a() {
        return this.member;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    @NotNull
    /* renamed from: b */
    public List<Type> mo124407b() {
        return this.caller.mo124407b();
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public Object call(@NotNull Object[] args) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke;
        Object objM124392g;
        Object objM124392g2;
        Intrinsics.checkNotNullParameter(args, "args");
        IntRange argumentRange = this.data.getArgumentRange();
        List<Method>[] listArrM124450c = this.data.m124450c();
        Method box = this.data.getBox();
        if (!argumentRange.isEmpty()) {
            if (this.hasMfvcParameters) {
                List listM123517d = C41062e.m123517d(args.length);
                int first = argumentRange.getFirst();
                for (int i14 = 0; i14 < first; i14++) {
                    listM123517d.add(args[i14]);
                }
                int first2 = argumentRange.getFirst();
                int last = argumentRange.getLast();
                if (first2 <= last) {
                    while (true) {
                        List<Method> list = listArrM124450c[first2];
                        Object obj = args[first2];
                        if (list != null) {
                            for (Method method : list) {
                                List list2 = listM123517d;
                                if (obj != null) {
                                    objM124392g2 = method.invoke(obj, null);
                                } else {
                                    Class<?> returnType = method.getReturnType();
                                    Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
                                    objM124392g2 = UtilKt.m124392g(returnType);
                                }
                                list2.add(objM124392g2);
                            }
                        } else {
                            listM123517d.add(obj);
                        }
                        if (first2 == last) {
                            break;
                        }
                        first2++;
                    }
                }
                int last2 = argumentRange.getLast() + 1;
                int iM123251d0 = ArraysKt___ArraysKt.m123251d0(args);
                if (last2 <= iM123251d0) {
                    while (true) {
                        listM123517d.add(args[last2]);
                        if (last2 == iM123251d0) {
                            break;
                        }
                        last2++;
                    }
                }
                args = C41062e.m123514a(listM123517d).toArray(new Object[0]);
            } else {
                int length = args.length;
                Object[] objArr = new Object[length];
                for (int i15 = 0; i15 < length; i15++) {
                    int first3 = argumentRange.getFirst();
                    if (i15 > argumentRange.getLast() || first3 > i15) {
                        objM124392g = args[i15];
                    } else {
                        List<Method> list3 = listArrM124450c[i15];
                        Method method2 = list3 != null ? (Method) CollectionsKt.m123324a1(list3) : null;
                        objM124392g = args[i15];
                        if (method2 != null) {
                            if (objM124392g != null) {
                                objM124392g = method2.invoke(objM124392g, null);
                            } else {
                                Class<?> returnType2 = method2.getReturnType();
                                Intrinsics.checkNotNullExpressionValue(returnType2, "getReturnType(...)");
                                objM124392g = UtilKt.m124392g(returnType2);
                            }
                        }
                    }
                    objArr[i15] = objM124392g;
                }
                args = objArr;
            }
        }
        Object objCall = this.caller.call(args);
        return (objCall == C23268a.m68194g() || box == null || (objInvoke = box.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @NotNull
    /* renamed from: f */
    public final IntRange m124445f(int index) {
        if (index >= 0) {
            IntRange[] intRangeArr = this.slices;
            if (index < intRangeArr.length) {
                return intRangeArr[index];
            }
        }
        IntRange[] intRangeArr2 = this.slices;
        if (intRangeArr2.length == 0) {
            return new IntRange(index, index);
        }
        int length = (index - intRangeArr2.length) + ((IntRange) ArraysKt___ArraysKt.m123286x0(intRangeArr2)).getLast() + 1;
        return new IntRange(length, length);
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    @NotNull
    public Type getReturnType() {
        return this.caller.getReturnType();
    }
}
