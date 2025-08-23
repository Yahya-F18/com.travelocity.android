package kotlin.reflect.jvm.internal.impl.resolve;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyAccessorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class OverridingUtil {

    /* renamed from: e */
    public static final List<ExternalOverridabilityCondition> f163283e = CollectionsKt.m123352q1(ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader()));

    /* renamed from: f */
    public static final OverridingUtil f163284f;

    /* renamed from: g */
    public static final KotlinTypeChecker.TypeConstructorEquality f163285g;

    /* renamed from: a */
    public final KotlinTypeRefiner f163286a;

    /* renamed from: b */
    public final KotlinTypePreparator f163287b;

    /* renamed from: c */
    public final KotlinTypeChecker.TypeConstructorEquality f163288c;

    /* renamed from: d */
    public final Function2<KotlinType, KotlinType, Boolean> f163289d;

    public static class OverrideCompatibilityInfo {

        /* renamed from: c */
        public static final OverrideCompatibilityInfo f163290c = new OverrideCompatibilityInfo(Result.OVERRIDABLE, ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS);

        /* renamed from: a */
        public final Result f163291a;

        /* renamed from: b */
        public final String f163292b;

        public enum Result {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public OverrideCompatibilityInfo(@NotNull Result result, @NotNull String str) {
            if (result == null) {
                m128680a(3);
            }
            if (str == null) {
                m128680a(4);
            }
            this.f163291a = result;
            this.f163292b = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static /* synthetic */ void m128680a(int r10) {
            /*
                r0 = 4
                r1 = 3
                r2 = 2
                r3 = 1
                if (r10 == r3) goto Lf
                if (r10 == r2) goto Lf
                if (r10 == r1) goto Lf
                if (r10 == r0) goto Lf
                java.lang.String r4 = "@NotNull method %s.%s must not return null"
                goto L11
            Lf:
                java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            L11:
                if (r10 == r3) goto L1b
                if (r10 == r2) goto L1b
                if (r10 == r1) goto L1b
                if (r10 == r0) goto L1b
                r5 = r2
                goto L1c
            L1b:
                r5 = r1
            L1c:
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r6 = "success"
                java.lang.String r7 = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo"
                r8 = 0
                if (r10 == r3) goto L31
                if (r10 == r2) goto L31
                if (r10 == r1) goto L2e
                if (r10 == r0) goto L31
                r5[r8] = r7
                goto L35
            L2e:
                r5[r8] = r6
                goto L35
            L31:
                java.lang.String r9 = "debugMessage"
                r5[r8] = r9
            L35:
                switch(r10) {
                    case 1: goto L45;
                    case 2: goto L45;
                    case 3: goto L45;
                    case 4: goto L45;
                    case 5: goto L40;
                    case 6: goto L3b;
                    default: goto L38;
                }
            L38:
                r5[r3] = r6
                goto L47
            L3b:
                java.lang.String r6 = "getDebugMessage"
                r5[r3] = r6
                goto L47
            L40:
                java.lang.String r6 = "getResult"
                r5[r3] = r6
                goto L47
            L45:
                r5[r3] = r7
            L47:
                if (r10 == r3) goto L5a
                if (r10 == r2) goto L55
                if (r10 == r1) goto L50
                if (r10 == r0) goto L50
                goto L5e
            L50:
                java.lang.String r6 = "<init>"
                r5[r2] = r6
                goto L5e
            L55:
                java.lang.String r6 = "conflict"
                r5[r2] = r6
                goto L5e
            L5a:
                java.lang.String r6 = "incompatible"
                r5[r2] = r6
            L5e:
                java.lang.String r4 = java.lang.String.format(r4, r5)
                if (r10 == r3) goto L70
                if (r10 == r2) goto L70
                if (r10 == r1) goto L70
                if (r10 == r0) goto L70
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                r10.<init>(r4)
                goto L75
            L70:
                java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
                r10.<init>(r4)
            L75:
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.m128680a(int):void");
        }

        @NotNull
        /* renamed from: b */
        public static OverrideCompatibilityInfo m128681b(@NotNull String str) {
            if (str == null) {
                m128680a(2);
            }
            return new OverrideCompatibilityInfo(Result.CONFLICT, str);
        }

        @NotNull
        /* renamed from: d */
        public static OverrideCompatibilityInfo m128682d(@NotNull String str) {
            if (str == null) {
                m128680a(1);
            }
            return new OverrideCompatibilityInfo(Result.INCOMPATIBLE, str);
        }

        @NotNull
        /* renamed from: e */
        public static OverrideCompatibilityInfo m128683e() {
            OverrideCompatibilityInfo overrideCompatibilityInfo = f163290c;
            if (overrideCompatibilityInfo == null) {
                m128680a(0);
            }
            return overrideCompatibilityInfo;
        }

        @NotNull
        /* renamed from: c */
        public Result m128684c() {
            Result result = this.f163291a;
            if (result == null) {
                m128680a(5);
            }
            return result;
        }

        public String toString() {
            return this.f163291a + ": " + this.f163292b;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$a */
    public static class C41278a implements KotlinTypeChecker.TypeConstructorEquality {
        /* renamed from: b */
        public static /* synthetic */ void m128685b(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX;
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker.TypeConstructorEquality
        /* renamed from: a */
        public boolean mo91874a(@NotNull TypeConstructor typeConstructor, @NotNull TypeConstructor typeConstructor2) {
            if (typeConstructor == null) {
                m128685b(0);
            }
            if (typeConstructor2 == null) {
                m128685b(1);
            }
            return typeConstructor.equals(typeConstructor2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$b */
    public static class C41279b<D> implements Function2<D, D, Pair<CallableDescriptor, CallableDescriptor>> {
        /* JADX WARN: Incorrect types in method signature: (TD;TD;)Lkotlin/Pair<Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;>; */
        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Pair invoke(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
            return new Pair(callableDescriptor, callableDescriptor2);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$c */
    public static class C41280c implements Function1<CallableMemberDescriptor, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ DeclarationDescriptor f163297d;

        public C41280c(DeclarationDescriptor declarationDescriptor) {
            this.f163297d = declarationDescriptor;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return Boolean.valueOf(callableMemberDescriptor.mo124658b() == this.f163297d);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$e */
    public static class C41282e implements Function1<CallableMemberDescriptor, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ ClassDescriptor f163298d;

        public C41282e(ClassDescriptor classDescriptor) {
            this.f163298d = classDescriptor;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
            boolean z14 = false;
            if (!DescriptorVisibilities.m124857g(callableMemberDescriptor.getVisibility()) && DescriptorVisibilities.m124858h(callableMemberDescriptor, this.f163298d, false)) {
                z14 = true;
            }
            return Boolean.valueOf(z14);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$g */
    public static class C41284g implements Function1<CallableMemberDescriptor, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OverridingStrategy f163299d;

        /* renamed from: e */
        public final /* synthetic */ CallableMemberDescriptor f163300e;

        public C41284g(OverridingStrategy overridingStrategy, CallableMemberDescriptor callableMemberDescriptor) {
            this.f163299d = overridingStrategy;
            this.f163300e = callableMemberDescriptor;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(CallableMemberDescriptor callableMemberDescriptor) {
            this.f163299d.mo128640b(this.f163300e, callableMemberDescriptor);
            return Unit.f159932a;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$h */
    public static /* synthetic */ class C41285h {

        /* renamed from: a */
        public static final /* synthetic */ int[] f163301a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f163302b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f163303c;

        static {
            int[] iArr = new int[Modality.values().length];
            f163303c = iArr;
            try {
                iArr[Modality.f161004e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f163303c[Modality.f161005f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f163303c[Modality.f161006g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f163303c[Modality.f161007h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[OverrideCompatibilityInfo.Result.values().length];
            f163302b = iArr2;
            try {
                iArr2[OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f163302b[OverrideCompatibilityInfo.Result.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f163302b[OverrideCompatibilityInfo.Result.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[ExternalOverridabilityCondition.Result.values().length];
            f163301a = iArr3;
            try {
                iArr3[ExternalOverridabilityCondition.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f163301a[ExternalOverridabilityCondition.Result.INCOMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f163301a[ExternalOverridabilityCondition.Result.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    static {
        C41278a c41278a = new C41278a();
        f163285g = c41278a;
        f163284f = new OverridingUtil(c41278a, KotlinTypeRefiner.Default.f163877a, KotlinTypePreparator.Default.f163876a, null);
    }

    public OverridingUtil(@NotNull KotlinTypeChecker.TypeConstructorEquality typeConstructorEquality, @NotNull KotlinTypeRefiner kotlinTypeRefiner, @NotNull KotlinTypePreparator kotlinTypePreparator, Function2<KotlinType, KotlinType, Boolean> function2) {
        if (typeConstructorEquality == null) {
            m128651a(5);
        }
        if (kotlinTypeRefiner == null) {
            m128651a(6);
        }
        if (kotlinTypePreparator == null) {
            m128651a(7);
        }
        this.f163288c = typeConstructorEquality;
        this.f163286a = kotlinTypeRefiner;
        this.f163287b = kotlinTypePreparator;
        this.f163289d = function2;
    }

    /* renamed from: A */
    public static boolean m128642A(PropertyAccessorDescriptor propertyAccessorDescriptor, PropertyAccessorDescriptor propertyAccessorDescriptor2) {
        if (propertyAccessorDescriptor == null || propertyAccessorDescriptor2 == null) {
            return true;
        }
        return m128646H(propertyAccessorDescriptor, propertyAccessorDescriptor2);
    }

    /* renamed from: B */
    public static boolean m128643B(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2) {
        if (callableDescriptor == null) {
            m128651a(65);
        }
        if (callableDescriptor2 == null) {
            m128651a(66);
        }
        KotlinType returnType = callableDescriptor.getReturnType();
        KotlinType returnType2 = callableDescriptor2.getReturnType();
        if (!m128646H(callableDescriptor, callableDescriptor2)) {
            return false;
        }
        TypeCheckerState typeCheckerStateM128677l = f163284f.m128677l(callableDescriptor.getTypeParameters(), callableDescriptor2.getTypeParameters());
        if (callableDescriptor instanceof FunctionDescriptor) {
            return m128645G(callableDescriptor, returnType, callableDescriptor2, returnType2, typeCheckerStateM128677l);
        }
        if (!(callableDescriptor instanceof PropertyDescriptor)) {
            throw new IllegalArgumentException("Unexpected callable: " + callableDescriptor.getClass());
        }
        PropertyDescriptor propertyDescriptor = (PropertyDescriptor) callableDescriptor;
        PropertyDescriptor propertyDescriptor2 = (PropertyDescriptor) callableDescriptor2;
        if (m128642A(propertyDescriptor.mo124955d(), propertyDescriptor2.mo124955d())) {
            return (propertyDescriptor.mo124991D() && propertyDescriptor2.mo124991D()) ? AbstractTypeChecker.f163732a.m129434m(typeCheckerStateM128677l, returnType.mo129532P0(), returnType2.mo129532P0()) : (propertyDescriptor.mo124991D() || !propertyDescriptor2.mo124991D()) && m128645G(callableDescriptor, returnType, callableDescriptor2, returnType2, typeCheckerStateM128677l);
        }
        return false;
    }

    /* renamed from: C */
    public static boolean m128644C(@NotNull CallableDescriptor callableDescriptor, @NotNull Collection<CallableDescriptor> collection) {
        if (callableDescriptor == null) {
            m128651a(69);
        }
        if (collection == null) {
            m128651a(70);
        }
        Iterator<CallableDescriptor> it = collection.iterator();
        while (it.hasNext()) {
            if (!m128643B(callableDescriptor, it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: G */
    public static boolean m128645G(@NotNull CallableDescriptor callableDescriptor, @NotNull KotlinType kotlinType, @NotNull CallableDescriptor callableDescriptor2, @NotNull KotlinType kotlinType2, @NotNull TypeCheckerState typeCheckerState) {
        if (callableDescriptor == null) {
            m128651a(71);
        }
        if (kotlinType == null) {
            m128651a(72);
        }
        if (callableDescriptor2 == null) {
            m128651a(73);
        }
        if (kotlinType2 == null) {
            m128651a(74);
        }
        if (typeCheckerState == null) {
            m128651a(75);
        }
        return AbstractTypeChecker.f163732a.m129441t(typeCheckerState, kotlinType.mo129532P0(), kotlinType2.mo129532P0());
    }

    /* renamed from: H */
    public static boolean m128646H(@NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility2) {
        if (declarationDescriptorWithVisibility == null) {
            m128651a(67);
        }
        if (declarationDescriptorWithVisibility2 == null) {
            m128651a(68);
        }
        Integer numM124854d = DescriptorVisibilities.m124854d(declarationDescriptorWithVisibility.getVisibility(), declarationDescriptorWithVisibility2.getVisibility());
        return numM124854d == null || numM124854d.intValue() >= 0;
    }

    /* renamed from: I */
    public static boolean m128647I(@NotNull MemberDescriptor memberDescriptor, @NotNull MemberDescriptor memberDescriptor2, boolean z14) {
        if (memberDescriptor == null) {
            m128651a(55);
        }
        if (memberDescriptor2 == null) {
            m128651a(56);
        }
        return !DescriptorVisibilities.m124857g(memberDescriptor2.getVisibility()) && DescriptorVisibilities.m124858h(memberDescriptor2, memberDescriptor, z14);
    }

    /* renamed from: J */
    public static <D extends CallableDescriptor> boolean m128648J(@NotNull D d14, @NotNull D d15, boolean z14, boolean z15) {
        if (d14 == null) {
            m128651a(13);
        }
        if (d15 == null) {
            m128651a(14);
        }
        if (!d14.equals(d15) && DescriptorEquivalenceForOverrides.f163268a.m128561k(d14.mo124810a(), d15.mo124810a(), z14, z15)) {
            return true;
        }
        CallableDescriptor callableDescriptorMo124810a = d15.mo124810a();
        Iterator it = DescriptorUtils.m128600d(d14).iterator();
        while (it.hasNext()) {
            if (DescriptorEquivalenceForOverrides.f163268a.m128561k(callableDescriptorMo124810a, (CallableDescriptor) it.next(), z14, z15)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: K */
    public static void m128649K(@NotNull CallableMemberDescriptor callableMemberDescriptor, Function1<CallableMemberDescriptor, Unit> function1) {
        DescriptorVisibility descriptorVisibility;
        if (callableMemberDescriptor == null) {
            m128651a(105);
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : callableMemberDescriptor.mo124812g()) {
            if (callableMemberDescriptor2.getVisibility() == DescriptorVisibilities.f160987g) {
                m128649K(callableMemberDescriptor2, function1);
            }
        }
        if (callableMemberDescriptor.getVisibility() != DescriptorVisibilities.f160987g) {
            return;
        }
        DescriptorVisibility descriptorVisibilityM128658h = m128658h(callableMemberDescriptor);
        if (descriptorVisibilityM128658h == null) {
            if (function1 != null) {
                function1.invoke(callableMemberDescriptor);
            }
            descriptorVisibility = DescriptorVisibilities.f160985e;
        } else {
            descriptorVisibility = descriptorVisibilityM128658h;
        }
        if (callableMemberDescriptor instanceof PropertyDescriptorImpl) {
            ((PropertyDescriptorImpl) callableMemberDescriptor).m125239d1(descriptorVisibility);
            Iterator<PropertyAccessorDescriptor> it = ((PropertyDescriptor) callableMemberDescriptor).mo124957w().iterator();
            while (it.hasNext()) {
                m128649K(it.next(), descriptorVisibilityM128658h == null ? null : function1);
            }
            return;
        }
        if (callableMemberDescriptor instanceof FunctionDescriptorImpl) {
            ((FunctionDescriptorImpl) callableMemberDescriptor).m125134j1(descriptorVisibility);
            return;
        }
        PropertyAccessorDescriptorImpl propertyAccessorDescriptorImpl = (PropertyAccessorDescriptorImpl) callableMemberDescriptor;
        propertyAccessorDescriptorImpl.m125218O0(descriptorVisibility);
        if (descriptorVisibility != propertyAccessorDescriptorImpl.mo124952j0().getVisibility()) {
            propertyAccessorDescriptorImpl.m125216M0(false);
        }
    }

    @NotNull
    /* renamed from: L */
    public static <H> H m128650L(@NotNull Collection<H> collection, @NotNull Function1<H, CallableDescriptor> function1) {
        H h14;
        if (collection == null) {
            m128651a(76);
        }
        if (function1 == null) {
            m128651a(77);
        }
        if (collection.size() == 1) {
            H h15 = (H) CollectionsKt.m123359u0(collection);
            if (h15 == null) {
                m128651a(78);
            }
            return h15;
        }
        ArrayList arrayList = new ArrayList(2);
        List listJ0 = CollectionsKt.m123307J0(collection, function1);
        H h16 = (H) CollectionsKt.m123359u0(collection);
        CallableDescriptor callableDescriptorInvoke = function1.invoke(h16);
        for (H h17 : collection) {
            CallableDescriptor callableDescriptorInvoke2 = function1.invoke(h17);
            if (m128644C(callableDescriptorInvoke2, listJ0)) {
                arrayList.add(h17);
            }
            if (m128643B(callableDescriptorInvoke2, callableDescriptorInvoke) && !m128643B(callableDescriptorInvoke, callableDescriptorInvoke2)) {
                h16 = h17;
            }
        }
        if (arrayList.isEmpty()) {
            if (h16 == null) {
                m128651a(79);
            }
            return h16;
        }
        if (arrayList.size() == 1) {
            H h18 = (H) CollectionsKt.m123359u0(arrayList);
            if (h18 == null) {
                m128651a(80);
            }
            return h18;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                h14 = null;
                break;
            }
            h14 = (H) it.next();
            if (!FlexibleTypesKt.m129513b(function1.invoke(h14).getReturnType())) {
                break;
            }
        }
        if (h14 != null) {
            return h14;
        }
        H h19 = (H) CollectionsKt.m123359u0(arrayList);
        if (h19 == null) {
            m128651a(82);
        }
        return h19;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058 A[FALL_THROUGH] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m128651a(int r24) {
        /*
            Method dump skipped, instructions count: 1298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.m128651a(int):void");
    }

    /* renamed from: b */
    public static boolean m128652b(@NotNull Collection<CallableMemberDescriptor> collection) {
        if (collection == null) {
            m128651a(61);
        }
        if (collection.size() < 2) {
            return true;
        }
        return CollectionsKt.m123329f0(collection, new C41280c(collection.iterator().next().mo124658b()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        r1.remove();
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m128653c(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor r4, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor r5, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.TypeCheckerState r6) {
        /*
            if (r4 != 0) goto L7
            r0 = 47
            m128651a(r0)
        L7:
            if (r5 != 0) goto Le
            r0 = 48
            m128651a(r0)
        Le:
            if (r6 != 0) goto L15
            r0 = 49
            m128651a(r0)
        L15:
            java.util.List r4 = r4.getUpperBounds()
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r5 = r5.getUpperBounds()
            r0.<init>(r5)
            int r5 = r4.size()
            int r1 = r0.size()
            r2 = 0
            if (r5 == r1) goto L2e
            return r2
        L2e:
            java.util.Iterator r4 = r4.iterator()
        L32:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L59
            java.lang.Object r5 = r4.next()
            kotlin.reflect.jvm.internal.impl.types.KotlinType r5 = (kotlin.reflect.jvm.internal.impl.types.KotlinType) r5
            java.util.ListIterator r1 = r0.listIterator()
        L42:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L58
            java.lang.Object r3 = r1.next()
            kotlin.reflect.jvm.internal.impl.types.KotlinType r3 = (kotlin.reflect.jvm.internal.impl.types.KotlinType) r3
            boolean r3 = m128654d(r5, r3, r6)
            if (r3 == 0) goto L42
            r1.remove()
            goto L32
        L58:
            return r2
        L59:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.m128653c(kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor, kotlin.reflect.jvm.internal.impl.types.TypeCheckerState):boolean");
    }

    /* renamed from: d */
    public static boolean m128654d(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2, @NotNull TypeCheckerState typeCheckerState) {
        if (kotlinType == null) {
            m128651a(44);
        }
        if (kotlinType2 == null) {
            m128651a(45);
        }
        if (typeCheckerState == null) {
            m128651a(46);
        }
        if (KotlinTypeKt.m129553a(kotlinType) && KotlinTypeKt.m129553a(kotlinType2)) {
            return true;
        }
        return AbstractTypeChecker.f163732a.m129434m(typeCheckerState, kotlinType.mo129532P0(), kotlinType2.mo129532P0());
    }

    /* renamed from: e */
    public static OverrideCompatibilityInfo m128655e(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        if ((callableDescriptor.mo124813h0() == null) != (callableDescriptor2.mo124813h0() == null)) {
            return OverrideCompatibilityInfo.m128682d("Receiver presence mismatch");
        }
        if (callableDescriptor.mo124814j().size() != callableDescriptor2.mo124814j().size()) {
            return OverrideCompatibilityInfo.m128682d("Value parameter number mismatch");
        }
        return null;
    }

    /* renamed from: f */
    public static void m128656f(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Set<CallableMemberDescriptor> set) {
        if (callableMemberDescriptor == null) {
            m128651a(17);
        }
        if (set == null) {
            m128651a(18);
        }
        if (callableMemberDescriptor.mo124818h().m124819a()) {
            set.add(callableMemberDescriptor);
            return;
        }
        if (callableMemberDescriptor.mo124812g().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + callableMemberDescriptor);
        }
        Iterator<? extends CallableMemberDescriptor> it = callableMemberDescriptor.mo124812g().iterator();
        while (it.hasNext()) {
            m128656f(it.next(), set);
        }
    }

    /* renamed from: g */
    public static List<KotlinType> m128657g(CallableDescriptor callableDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0 = callableDescriptor.mo124813h0();
        ArrayList arrayList = new ArrayList();
        if (receiverParameterDescriptorMo124813h0 != null) {
            arrayList.add(receiverParameterDescriptorMo124813h0.getType());
        }
        Iterator<ValueParameterDescriptor> it = callableDescriptor.mo124814j().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    /* renamed from: h */
    public static DescriptorVisibility m128658h(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m128651a(106);
        }
        Collection<? extends CallableMemberDescriptor> collectionMo124812g = callableMemberDescriptor.mo124812g();
        DescriptorVisibility descriptorVisibilityM128669u = m128669u(collectionMo124812g);
        if (descriptorVisibilityM128669u == null) {
            return null;
        }
        if (callableMemberDescriptor.mo124818h() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            return descriptorVisibilityM128669u.mo124846f();
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : collectionMo124812g) {
            if (callableMemberDescriptor2.mo124663l() != Modality.f161007h && !callableMemberDescriptor2.getVisibility().equals(descriptorVisibilityM128669u)) {
                return null;
            }
        }
        return descriptorVisibilityM128669u;
    }

    @NotNull
    /* renamed from: i */
    public static OverridingUtil m128659i(@NotNull KotlinTypeRefiner kotlinTypeRefiner, @NotNull KotlinTypeChecker.TypeConstructorEquality typeConstructorEquality) {
        if (kotlinTypeRefiner == null) {
            m128651a(3);
        }
        if (typeConstructorEquality == null) {
            m128651a(4);
        }
        return new OverridingUtil(typeConstructorEquality, kotlinTypeRefiner, KotlinTypePreparator.Default.f163876a, null);
    }

    /* renamed from: j */
    public static void m128660j(@NotNull Collection<CallableMemberDescriptor> collection, @NotNull ClassDescriptor classDescriptor, @NotNull OverridingStrategy overridingStrategy) {
        if (collection == null) {
            m128651a(83);
        }
        if (classDescriptor == null) {
            m128651a(84);
        }
        if (overridingStrategy == null) {
            m128651a(85);
        }
        Collection<CallableMemberDescriptor> collectionM128668t = m128668t(classDescriptor, collection);
        boolean zIsEmpty = collectionM128668t.isEmpty();
        if (!zIsEmpty) {
            collection = collectionM128668t;
        }
        CallableMemberDescriptor callableMemberDescriptorMo124817g0 = ((CallableMemberDescriptor) m128650L(collection, new C41281d())).mo124817g0(classDescriptor, m128663n(collection, classDescriptor), zIsEmpty ? DescriptorVisibilities.f160988h : DescriptorVisibilities.f160987g, CallableMemberDescriptor.Kind.FAKE_OVERRIDE, false);
        overridingStrategy.mo125680d(callableMemberDescriptorMo124817g0, collection);
        overridingStrategy.mo125108a(callableMemberDescriptorMo124817g0);
    }

    /* renamed from: k */
    public static void m128661k(@NotNull ClassDescriptor classDescriptor, @NotNull Collection<CallableMemberDescriptor> collection, @NotNull OverridingStrategy overridingStrategy) {
        if (classDescriptor == null) {
            m128651a(62);
        }
        if (collection == null) {
            m128651a(63);
        }
        if (overridingStrategy == null) {
            m128651a(64);
        }
        if (m128652b(collection)) {
            Iterator<CallableMemberDescriptor> it = collection.iterator();
            while (it.hasNext()) {
                m128660j(Collections.singleton(it.next()), classDescriptor, overridingStrategy);
            }
        } else {
            LinkedList linkedList = new LinkedList(collection);
            while (!linkedList.isEmpty()) {
                m128660j(m128665q(VisibilityUtilKt.m128789a(linkedList), linkedList, overridingStrategy), classDescriptor, overridingStrategy);
            }
        }
    }

    @NotNull
    /* renamed from: m */
    public static OverridingUtil m128662m(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m128651a(0);
        }
        return new OverridingUtil(f163285g, kotlinTypeRefiner, KotlinTypePreparator.Default.f163876a, null);
    }

    @NotNull
    /* renamed from: n */
    public static Modality m128663n(@NotNull Collection<CallableMemberDescriptor> collection, @NotNull ClassDescriptor classDescriptor) {
        if (collection == null) {
            m128651a(86);
        }
        if (classDescriptor == null) {
            m128651a(87);
        }
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            int i14 = C41285h.f163303c[callableMemberDescriptor.mo124663l().ordinal()];
            if (i14 == 1) {
                Modality modality = Modality.f161004e;
                if (modality == null) {
                    m128651a(88);
                }
                return modality;
            }
            if (i14 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + callableMemberDescriptor);
            }
            if (i14 == 3) {
                z15 = true;
            } else if (i14 == 4) {
                z16 = true;
            }
        }
        if (classDescriptor.mo124669t0() && classDescriptor.mo124663l() != Modality.f161007h && classDescriptor.mo124663l() != Modality.f161005f) {
            z14 = true;
        }
        if (z15 && !z16) {
            Modality modality2 = Modality.f161006g;
            if (modality2 == null) {
                m128651a(89);
            }
            return modality2;
        }
        if (!z15 && z16) {
            Modality modalityMo124663l = z14 ? classDescriptor.mo124663l() : Modality.f161007h;
            if (modalityMo124663l == null) {
                m128651a(90);
            }
            return modalityMo124663l;
        }
        HashSet hashSet = new HashSet();
        Iterator<CallableMemberDescriptor> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.addAll(m128673z(it.next()));
        }
        return m128672y(m128666r(hashSet), z14, classDescriptor.mo124663l());
    }

    @NotNull
    /* renamed from: p */
    public static <H> Collection<H> m128664p(@NotNull H h14, @NotNull Collection<H> collection, @NotNull Function1<H, CallableDescriptor> function1, @NotNull Function1<H, Unit> function12) {
        if (h14 == null) {
            m128651a(97);
        }
        if (collection == null) {
            m128651a(98);
        }
        if (function1 == null) {
            m128651a(99);
        }
        if (function12 == null) {
            m128651a(100);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(h14);
        CallableDescriptor callableDescriptorInvoke = function1.invoke(h14);
        Iterator<H> it = collection.iterator();
        while (it.hasNext()) {
            H next = it.next();
            CallableDescriptor callableDescriptorInvoke2 = function1.invoke(next);
            if (h14 == next) {
                it.remove();
            } else {
                OverrideCompatibilityInfo.Result resultM128671x = m128671x(callableDescriptorInvoke, callableDescriptorInvoke2);
                if (resultM128671x == OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (resultM128671x == OverrideCompatibilityInfo.Result.CONFLICT) {
                    function12.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: q */
    public static Collection<CallableMemberDescriptor> m128665q(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Queue<CallableMemberDescriptor> queue, @NotNull OverridingStrategy overridingStrategy) {
        if (callableMemberDescriptor == null) {
            m128651a(102);
        }
        if (queue == null) {
            m128651a(103);
        }
        if (overridingStrategy == null) {
            m128651a(104);
        }
        return m128664p(callableMemberDescriptor, queue, new C41283f(), new C41284g(overridingStrategy, callableMemberDescriptor));
    }

    @NotNull
    /* renamed from: r */
    public static <D extends CallableDescriptor> Set<D> m128666r(@NotNull Set<D> set) {
        if (set == null) {
            m128651a(8);
        }
        return m128667s(set, !set.isEmpty() && DescriptorUtilsKt.m128895y(DescriptorUtilsKt.m128889s(set.iterator().next())), null, new C41279b());
    }

    @NotNull
    /* renamed from: s */
    public static <D> Set<D> m128667s(@NotNull Set<D> set, boolean z14, Function0<?> function0, @NotNull Function2<? super D, ? super D, Pair<CallableDescriptor, CallableDescriptor>> function2) {
        if (set == null) {
            m128651a(9);
        }
        if (function2 == null) {
            m128651a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (function0 != null) {
                function0.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(obj);
                    break;
                }
                Pair<CallableDescriptor, CallableDescriptor> pairInvoke = function2.invoke(obj, (Object) it.next());
                CallableDescriptor callableDescriptorM122967a = pairInvoke.m122967a();
                CallableDescriptor callableDescriptorM122968b = pairInvoke.m122968b();
                if (!m128648J(callableDescriptorM122967a, callableDescriptorM122968b, z14, true)) {
                    if (m128648J(callableDescriptorM122968b, callableDescriptorM122967a, z14, true)) {
                        break;
                    }
                } else {
                    it.remove();
                }
            }
        }
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: t */
    public static Collection<CallableMemberDescriptor> m128668t(@NotNull ClassDescriptor classDescriptor, @NotNull Collection<CallableMemberDescriptor> collection) {
        if (classDescriptor == null) {
            m128651a(94);
        }
        if (collection == null) {
            m128651a(95);
        }
        List listR0 = CollectionsKt.m123353r0(collection, new C41282e(classDescriptor));
        if (listR0 == null) {
            m128651a(96);
        }
        return listR0;
    }

    /* renamed from: u */
    public static DescriptorVisibility m128669u(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        DescriptorVisibility descriptorVisibility;
        if (collection == null) {
            m128651a(107);
        }
        if (collection.isEmpty()) {
            return DescriptorVisibilities.f160992l;
        }
        Iterator<? extends CallableMemberDescriptor> it = collection.iterator();
        loop0: while (true) {
            descriptorVisibility = null;
            while (it.hasNext()) {
                DescriptorVisibility visibility = it.next().getVisibility();
                if (descriptorVisibility != null) {
                    Integer numM124854d = DescriptorVisibilities.m124854d(visibility, descriptorVisibility);
                    if (numM124854d == null) {
                        break;
                    }
                    if (numM124854d.intValue() > 0) {
                    }
                }
                descriptorVisibility = visibility;
            }
        }
        if (descriptorVisibility == null) {
            return null;
        }
        Iterator<? extends CallableMemberDescriptor> it4 = collection.iterator();
        while (it4.hasNext()) {
            Integer numM124854d2 = DescriptorVisibilities.m124854d(descriptorVisibility, it4.next().getVisibility());
            if (numM124854d2 == null || numM124854d2.intValue() < 0) {
                return null;
            }
        }
        return descriptorVisibility;
    }

    /* renamed from: w */
    public static OverrideCompatibilityInfo m128670w(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2) {
        boolean z14;
        if (callableDescriptor == null) {
            m128651a(38);
        }
        if (callableDescriptor2 == null) {
            m128651a(39);
        }
        boolean z15 = callableDescriptor instanceof FunctionDescriptor;
        if ((z15 && !(callableDescriptor2 instanceof FunctionDescriptor)) || (((z14 = callableDescriptor instanceof PropertyDescriptor)) && !(callableDescriptor2 instanceof PropertyDescriptor))) {
            return OverrideCompatibilityInfo.m128682d("Member kind mismatch");
        }
        if (!z15 && !z14) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + callableDescriptor);
        }
        if (!callableDescriptor.getName().equals(callableDescriptor2.getName())) {
            return OverrideCompatibilityInfo.m128682d("Name mismatch");
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM128655e = m128655e(callableDescriptor, callableDescriptor2);
        if (overrideCompatibilityInfoM128655e != null) {
            return overrideCompatibilityInfoM128655e;
        }
        return null;
    }

    /* renamed from: x */
    public static OverrideCompatibilityInfo.Result m128671x(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        OverridingUtil overridingUtil = f163284f;
        OverrideCompatibilityInfo.Result resultM128684c = overridingUtil.m128674D(callableDescriptor2, callableDescriptor, null).m128684c();
        OverrideCompatibilityInfo.Result resultM128684c2 = overridingUtil.m128674D(callableDescriptor, callableDescriptor2, null).m128684c();
        OverrideCompatibilityInfo.Result result = OverrideCompatibilityInfo.Result.OVERRIDABLE;
        if (resultM128684c == result && resultM128684c2 == result) {
            return result;
        }
        OverrideCompatibilityInfo.Result result2 = OverrideCompatibilityInfo.Result.CONFLICT;
        return (resultM128684c == result2 || resultM128684c2 == result2) ? result2 : OverrideCompatibilityInfo.Result.INCOMPATIBLE;
    }

    @NotNull
    /* renamed from: y */
    public static Modality m128672y(@NotNull Collection<CallableMemberDescriptor> collection, boolean z14, @NotNull Modality modality) {
        if (collection == null) {
            m128651a(91);
        }
        if (modality == null) {
            m128651a(92);
        }
        Modality modality2 = Modality.f161007h;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            Modality modalityMo124663l = (z14 && callableMemberDescriptor.mo124663l() == Modality.f161007h) ? modality : callableMemberDescriptor.mo124663l();
            if (modalityMo124663l.compareTo(modality2) < 0) {
                modality2 = modalityMo124663l;
            }
        }
        if (modality2 == null) {
            m128651a(93);
        }
        return modality2;
    }

    @NotNull
    /* renamed from: z */
    public static Set<CallableMemberDescriptor> m128673z(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m128651a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m128656f(callableMemberDescriptor, linkedHashSet);
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: D */
    public OverrideCompatibilityInfo m128674D(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        if (callableDescriptor == null) {
            m128651a(19);
        }
        if (callableDescriptor2 == null) {
            m128651a(20);
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM128675E = m128675E(callableDescriptor, callableDescriptor2, classDescriptor, false);
        if (overrideCompatibilityInfoM128675E == null) {
            m128651a(21);
        }
        return overrideCompatibilityInfoM128675E;
    }

    @NotNull
    /* renamed from: E */
    public OverrideCompatibilityInfo m128675E(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor, boolean z14) {
        if (callableDescriptor == null) {
            m128651a(22);
        }
        if (callableDescriptor2 == null) {
            m128651a(23);
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM128676F = m128676F(callableDescriptor, callableDescriptor2, z14);
        boolean z15 = overrideCompatibilityInfoM128676F.m128684c() == OverrideCompatibilityInfo.Result.OVERRIDABLE;
        for (ExternalOverridabilityCondition externalOverridabilityCondition : f163283e) {
            if (externalOverridabilityCondition.mo125536a() != ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY && (!z15 || externalOverridabilityCondition.mo125536a() != ExternalOverridabilityCondition.Contract.SUCCESS_ONLY)) {
                int i14 = C41285h.f163301a[externalOverridabilityCondition.mo125537b(callableDescriptor, callableDescriptor2, classDescriptor).ordinal()];
                if (i14 == 1) {
                    z15 = true;
                } else if (i14 == 2) {
                    OverrideCompatibilityInfo overrideCompatibilityInfoM128682d = OverrideCompatibilityInfo.m128682d("External condition");
                    if (overrideCompatibilityInfoM128682d == null) {
                        m128651a(24);
                    }
                    return overrideCompatibilityInfoM128682d;
                }
            }
        }
        if (!z15) {
            return overrideCompatibilityInfoM128676F;
        }
        for (ExternalOverridabilityCondition externalOverridabilityCondition2 : f163283e) {
            if (externalOverridabilityCondition2.mo125536a() == ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                int i15 = C41285h.f163301a[externalOverridabilityCondition2.mo125537b(callableDescriptor, callableDescriptor2, classDescriptor).ordinal()];
                if (i15 == 1) {
                    throw new IllegalStateException("Contract violation in " + externalOverridabilityCondition2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i15 == 2) {
                    OverrideCompatibilityInfo overrideCompatibilityInfoM128682d2 = OverrideCompatibilityInfo.m128682d("External condition");
                    if (overrideCompatibilityInfoM128682d2 == null) {
                        m128651a(26);
                    }
                    return overrideCompatibilityInfoM128682d2;
                }
            }
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM128683e = OverrideCompatibilityInfo.m128683e();
        if (overrideCompatibilityInfoM128683e == null) {
            m128651a(27);
        }
        return overrideCompatibilityInfoM128683e;
    }

    @NotNull
    /* renamed from: F */
    public OverrideCompatibilityInfo m128676F(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2, boolean z14) {
        if (callableDescriptor == null) {
            m128651a(28);
        }
        if (callableDescriptor2 == null) {
            m128651a(29);
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM128670w = m128670w(callableDescriptor, callableDescriptor2);
        if (overrideCompatibilityInfoM128670w != null) {
            return overrideCompatibilityInfoM128670w;
        }
        List<KotlinType> listM128657g = m128657g(callableDescriptor);
        List<KotlinType> listM128657g2 = m128657g(callableDescriptor2);
        List<TypeParameterDescriptor> typeParameters = callableDescriptor.getTypeParameters();
        List<TypeParameterDescriptor> typeParameters2 = callableDescriptor2.getTypeParameters();
        int i14 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i14 < listM128657g.size()) {
                if (!KotlinTypeChecker.f163875a.mo129807a(listM128657g.get(i14), listM128657g2.get(i14))) {
                    OverrideCompatibilityInfo overrideCompatibilityInfoM128682d = OverrideCompatibilityInfo.m128682d("Type parameter number mismatch");
                    if (overrideCompatibilityInfoM128682d == null) {
                        m128651a(31);
                    }
                    return overrideCompatibilityInfoM128682d;
                }
                i14++;
            }
            OverrideCompatibilityInfo overrideCompatibilityInfoM128681b = OverrideCompatibilityInfo.m128681b("Type parameter number mismatch");
            if (overrideCompatibilityInfoM128681b == null) {
                m128651a(32);
            }
            return overrideCompatibilityInfoM128681b;
        }
        TypeCheckerState typeCheckerStateM128677l = m128677l(typeParameters, typeParameters2);
        for (int i15 = 0; i15 < typeParameters.size(); i15++) {
            if (!m128653c(typeParameters.get(i15), typeParameters2.get(i15), typeCheckerStateM128677l)) {
                OverrideCompatibilityInfo overrideCompatibilityInfoM128682d2 = OverrideCompatibilityInfo.m128682d("Type parameter bounds mismatch");
                if (overrideCompatibilityInfoM128682d2 == null) {
                    m128651a(33);
                }
                return overrideCompatibilityInfoM128682d2;
            }
        }
        while (i14 < listM128657g.size()) {
            if (!m128654d(listM128657g.get(i14), listM128657g2.get(i14), typeCheckerStateM128677l)) {
                OverrideCompatibilityInfo overrideCompatibilityInfoM128682d3 = OverrideCompatibilityInfo.m128682d("Value parameter type mismatch");
                if (overrideCompatibilityInfoM128682d3 == null) {
                    m128651a(34);
                }
                return overrideCompatibilityInfoM128682d3;
            }
            i14++;
        }
        if ((callableDescriptor instanceof FunctionDescriptor) && (callableDescriptor2 instanceof FunctionDescriptor) && ((FunctionDescriptor) callableDescriptor).isSuspend() != ((FunctionDescriptor) callableDescriptor2).isSuspend()) {
            OverrideCompatibilityInfo overrideCompatibilityInfoM128681b2 = OverrideCompatibilityInfo.m128681b("Incompatible suspendability");
            if (overrideCompatibilityInfoM128681b2 == null) {
                m128651a(35);
            }
            return overrideCompatibilityInfoM128681b2;
        }
        if (z14) {
            KotlinType returnType = callableDescriptor.getReturnType();
            KotlinType returnType2 = callableDescriptor2.getReturnType();
            if (returnType != null && returnType2 != null && ((!KotlinTypeKt.m129553a(returnType2) || !KotlinTypeKt.m129553a(returnType)) && !AbstractTypeChecker.f163732a.m129441t(typeCheckerStateM128677l, returnType2.mo129532P0(), returnType.mo129532P0()))) {
                OverrideCompatibilityInfo overrideCompatibilityInfoM128681b3 = OverrideCompatibilityInfo.m128681b("Return type mismatch");
                if (overrideCompatibilityInfoM128681b3 == null) {
                    m128651a(36);
                }
                return overrideCompatibilityInfoM128681b3;
            }
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM128683e = OverrideCompatibilityInfo.m128683e();
        if (overrideCompatibilityInfoM128683e == null) {
            m128651a(37);
        }
        return overrideCompatibilityInfoM128683e;
    }

    @NotNull
    /* renamed from: l */
    public final TypeCheckerState m128677l(@NotNull List<TypeParameterDescriptor> list, @NotNull List<TypeParameterDescriptor> list2) {
        if (list == null) {
            m128651a(40);
        }
        if (list2 == null) {
            m128651a(41);
        }
        if (list.isEmpty()) {
            TypeCheckerState typeCheckerStateM128715L0 = new OverridingUtilTypeSystemContext(null, this.f163288c, this.f163286a, this.f163287b, this.f163289d).m128715L0(true, true);
            if (typeCheckerStateM128715L0 == null) {
                m128651a(42);
            }
            return typeCheckerStateM128715L0;
        }
        HashMap map = new HashMap();
        for (int i14 = 0; i14 < list.size(); i14++) {
            map.put(list.get(i14).mo124665o(), list2.get(i14).mo124665o());
        }
        TypeCheckerState typeCheckerStateM128715L02 = new OverridingUtilTypeSystemContext(map, this.f163288c, this.f163286a, this.f163287b, this.f163289d).m128715L0(true, true);
        if (typeCheckerStateM128715L02 == null) {
            m128651a(43);
        }
        return typeCheckerStateM128715L02;
    }

    /* renamed from: o */
    public final Collection<CallableMemberDescriptor> m128678o(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Collection<? extends CallableMemberDescriptor> collection, @NotNull ClassDescriptor classDescriptor, @NotNull OverridingStrategy overridingStrategy) {
        if (callableMemberDescriptor == null) {
            m128651a(57);
        }
        if (collection == null) {
            m128651a(58);
        }
        if (classDescriptor == null) {
            m128651a(59);
        }
        if (overridingStrategy == null) {
            m128651a(60);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        SmartSet smartSetM130064j = SmartSet.m130064j();
        for (CallableMemberDescriptor callableMemberDescriptor2 : collection) {
            OverrideCompatibilityInfo.Result resultM128684c = m128674D(callableMemberDescriptor2, callableMemberDescriptor, classDescriptor).m128684c();
            boolean zM128647I = m128647I(callableMemberDescriptor, callableMemberDescriptor2, false);
            int i14 = C41285h.f163302b[resultM128684c.ordinal()];
            if (i14 == 1) {
                if (zM128647I) {
                    smartSetM130064j.add(callableMemberDescriptor2);
                }
                arrayList.add(callableMemberDescriptor2);
            } else if (i14 == 2) {
                if (zM128647I) {
                    overridingStrategy.mo128641c(callableMemberDescriptor2, callableMemberDescriptor);
                }
                arrayList.add(callableMemberDescriptor2);
            }
        }
        overridingStrategy.mo125680d(callableMemberDescriptor, smartSetM130064j);
        return arrayList;
    }

    /* renamed from: v */
    public void m128679v(@NotNull Name name, @NotNull Collection<? extends CallableMemberDescriptor> collection, @NotNull Collection<? extends CallableMemberDescriptor> collection2, @NotNull ClassDescriptor classDescriptor, @NotNull OverridingStrategy overridingStrategy) {
        if (name == null) {
            m128651a(50);
        }
        if (collection == null) {
            m128651a(51);
        }
        if (collection2 == null) {
            m128651a(52);
        }
        if (classDescriptor == null) {
            m128651a(53);
        }
        if (overridingStrategy == null) {
            m128651a(54);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator<? extends CallableMemberDescriptor> it = collection2.iterator();
        while (it.hasNext()) {
            linkedHashSet.removeAll(m128678o(it.next(), collection, classDescriptor, overridingStrategy));
        }
        m128661k(classDescriptor, linkedHashSet, overridingStrategy);
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$d */
    public static class C41281d implements Function1<CallableMemberDescriptor, CallableDescriptor> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CallableMemberDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return callableMemberDescriptor;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$f */
    public static class C41283f implements Function1<CallableMemberDescriptor, CallableDescriptor> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CallableDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor) {
            return callableMemberDescriptor;
        }
    }
}
