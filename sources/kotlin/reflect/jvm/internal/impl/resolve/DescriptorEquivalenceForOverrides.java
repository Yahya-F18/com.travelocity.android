package kotlin.reflect.jvm.internal.impl.resolve;

import gv3.C30779b;
import gv3.C30780c;
import gv3.C30781d;
import gv3.C30782e;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* compiled from: DescriptorEquivalenceForOverrides.kt */
/* loaded from: classes11.dex */
public final class DescriptorEquivalenceForOverrides {

    /* renamed from: a */
    @NotNull
    public static final DescriptorEquivalenceForOverrides f163268a = new DescriptorEquivalenceForOverrides();

    private DescriptorEquivalenceForOverrides() {
    }

    /* renamed from: f */
    public static /* synthetic */ boolean m128552f(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, boolean z14, boolean z15, boolean z16, KotlinTypeRefiner kotlinTypeRefiner, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z15 = true;
        }
        boolean z17 = z15;
        if ((i14 & 16) != 0) {
            z16 = false;
        }
        return descriptorEquivalenceForOverrides.m128559e(callableDescriptor, callableDescriptor2, z14, z17, z16, kotlinTypeRefiner);
    }

    /* renamed from: g */
    public static final boolean m128553g(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        return false;
    }

    /* renamed from: h */
    public static final boolean m128554h(boolean z14, CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, TypeConstructor c14, TypeConstructor c24) {
        Intrinsics.checkNotNullParameter(c14, "c1");
        Intrinsics.checkNotNullParameter(c24, "c2");
        if (Intrinsics.m123810e(c14, c24)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorMo124677c = c14.mo124677c();
        ClassifierDescriptor classifierDescriptorMo124677c2 = c24.mo124677c();
        if ((classifierDescriptorMo124677c instanceof TypeParameterDescriptor) && (classifierDescriptorMo124677c2 instanceof TypeParameterDescriptor)) {
            return f163268a.m128563n((TypeParameterDescriptor) classifierDescriptorMo124677c, (TypeParameterDescriptor) classifierDescriptorMo124677c2, z14, new C30782e(callableDescriptor, callableDescriptor2));
        }
        return false;
    }

    /* renamed from: i */
    public static final boolean m128555i(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        return Intrinsics.m123810e(declarationDescriptor, callableDescriptor) && Intrinsics.m123810e(declarationDescriptor2, callableDescriptor2);
    }

    /* renamed from: l */
    public static /* synthetic */ boolean m128556l(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z15 = true;
        }
        return descriptorEquivalenceForOverrides.m128561k(declarationDescriptor, declarationDescriptor2, z14, z15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public static /* synthetic */ boolean m128557o(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, TypeParameterDescriptor typeParameterDescriptor, TypeParameterDescriptor typeParameterDescriptor2, boolean z14, Function2 function2, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            function2 = C30779b.f115060d;
        }
        return descriptorEquivalenceForOverrides.m128563n(typeParameterDescriptor, typeParameterDescriptor2, z14, function2);
    }

    /* renamed from: p */
    public static final boolean m128558p(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        return false;
    }

    /* renamed from: e */
    public final boolean m128559e(@NotNull CallableDescriptor a14, @NotNull CallableDescriptor b14, boolean z14, boolean z15, boolean z16, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (Intrinsics.m123810e(a14, b14)) {
            return true;
        }
        if (!Intrinsics.m123810e(a14.getName(), b14.getName())) {
            return false;
        }
        if (z15 && (a14 instanceof MemberDescriptor) && (b14 instanceof MemberDescriptor) && ((MemberDescriptor) a14).mo124669t0() != ((MemberDescriptor) b14).mo124669t0()) {
            return false;
        }
        if ((Intrinsics.m123810e(a14.mo124658b(), b14.mo124658b()) && (!z14 || !Intrinsics.m123810e(m128565r(a14), m128565r(b14)))) || DescriptorUtils.m128588E(a14) || DescriptorUtils.m128588E(b14) || !m128564q(a14, b14, C30780c.f115061d, z14)) {
            return false;
        }
        OverridingUtil overridingUtilM128659i = OverridingUtil.m128659i(kotlinTypeRefiner, new C30781d(z14, a14, b14));
        Intrinsics.checkNotNullExpressionValue(overridingUtilM128659i, "create(...)");
        OverridingUtil.OverrideCompatibilityInfo.Result resultM128684c = overridingUtilM128659i.m128675E(a14, b14, null, !z16).m128684c();
        OverridingUtil.OverrideCompatibilityInfo.Result result = OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
        return resultM128684c == result && overridingUtilM128659i.m128675E(b14, a14, null, z16 ^ true).m128684c() == result;
    }

    /* renamed from: j */
    public final boolean m128560j(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        return Intrinsics.m123810e(classDescriptor.mo124665o(), classDescriptor2.mo124665o());
    }

    /* renamed from: k */
    public final boolean m128561k(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, boolean z14, boolean z15) {
        return ((declarationDescriptor instanceof ClassDescriptor) && (declarationDescriptor2 instanceof ClassDescriptor)) ? m128560j((ClassDescriptor) declarationDescriptor, (ClassDescriptor) declarationDescriptor2) : ((declarationDescriptor instanceof TypeParameterDescriptor) && (declarationDescriptor2 instanceof TypeParameterDescriptor)) ? m128557o(this, (TypeParameterDescriptor) declarationDescriptor, (TypeParameterDescriptor) declarationDescriptor2, z14, null, 8, null) : ((declarationDescriptor instanceof CallableDescriptor) && (declarationDescriptor2 instanceof CallableDescriptor)) ? m128552f(this, (CallableDescriptor) declarationDescriptor, (CallableDescriptor) declarationDescriptor2, z14, z15, false, KotlinTypeRefiner.Default.f163877a, 16, null) : ((declarationDescriptor instanceof PackageFragmentDescriptor) && (declarationDescriptor2 instanceof PackageFragmentDescriptor)) ? Intrinsics.m123810e(((PackageFragmentDescriptor) declarationDescriptor).mo124932e(), ((PackageFragmentDescriptor) declarationDescriptor2).mo124932e()) : Intrinsics.m123810e(declarationDescriptor, declarationDescriptor2);
    }

    @JvmOverloads
    /* renamed from: m */
    public final boolean m128562m(@NotNull TypeParameterDescriptor a14, @NotNull TypeParameterDescriptor b14, boolean z14) {
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        return m128557o(this, a14, b14, z14, null, 8, null);
    }

    @JvmOverloads
    /* renamed from: n */
    public final boolean m128563n(@NotNull TypeParameterDescriptor a14, @NotNull TypeParameterDescriptor b14, boolean z14, @NotNull Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> equivalentCallables) {
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        Intrinsics.checkNotNullParameter(equivalentCallables, "equivalentCallables");
        if (Intrinsics.m123810e(a14, b14)) {
            return true;
        }
        return !Intrinsics.m123810e(a14.mo124658b(), b14.mo124658b()) && m128564q(a14, b14, equivalentCallables, z14) && a14.getIndex() == b14.getIndex();
    }

    /* renamed from: q */
    public final boolean m128564q(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> function2, boolean z14) {
        DeclarationDescriptor declarationDescriptorMo124658b = declarationDescriptor.mo124658b();
        DeclarationDescriptor declarationDescriptorMo124658b2 = declarationDescriptor2.mo124658b();
        return ((declarationDescriptorMo124658b instanceof CallableMemberDescriptor) || (declarationDescriptorMo124658b2 instanceof CallableMemberDescriptor)) ? function2.invoke(declarationDescriptorMo124658b, declarationDescriptorMo124658b2).booleanValue() : m128556l(this, declarationDescriptorMo124658b, declarationDescriptorMo124658b2, z14, false, 8, null);
    }

    /* renamed from: r */
    public final SourceElement m128565r(CallableDescriptor callableDescriptor) {
        while (callableDescriptor instanceof CallableMemberDescriptor) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) callableDescriptor;
            if (callableMemberDescriptor.mo124818h() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends CallableMemberDescriptor> collectionMo124812g = callableMemberDescriptor.mo124812g();
            Intrinsics.checkNotNullExpressionValue(collectionMo124812g, "getOverriddenDescriptors(...)");
            callableDescriptor = (CallableMemberDescriptor) CollectionsKt.m123325b1(collectionMo124812g);
            if (callableDescriptor == null) {
                return null;
            }
        }
        return callableDescriptor.mo124660i();
    }
}
