package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public final class DescriptorResolverUtils {

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils$a */
    public static class C41182a extends NonReportingOverrideStrategy {

        /* renamed from: a */
        public final /* synthetic */ ErrorReporter f161664a;

        /* renamed from: b */
        public final /* synthetic */ Set f161665b;

        /* renamed from: c */
        public final /* synthetic */ boolean f161666c;

        /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils$a$a */
        public class a implements Function1<CallableMemberDescriptor, Unit> {
            public a() {
            }

            /* renamed from: a */
            private static /* synthetic */ void m125681a(int i14) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public Unit invoke(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
                if (callableMemberDescriptor == null) {
                    m125681a(0);
                }
                C41182a.this.f161664a.mo125333a(callableMemberDescriptor);
                return Unit.f159932a;
            }
        }

        public C41182a(ErrorReporter errorReporter, Set set, boolean z14) {
            this.f161664a = errorReporter;
            this.f161665b = set;
            this.f161666c = z14;
        }

        /* renamed from: f */
        private static /* synthetic */ void m125679f(int i14) {
            Object[] objArr = new Object[3];
            if (i14 == 1) {
                objArr[0] = "fromSuper";
            } else if (i14 == 2) {
                objArr[0] = "fromCurrent";
            } else if (i14 == 3) {
                objArr[0] = "member";
            } else if (i14 != 4) {
                objArr[0] = "fakeOverride";
            } else {
                objArr[0] = "overridden";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
            if (i14 == 1 || i14 == 2) {
                objArr[2] = "conflict";
            } else if (i14 == 3 || i14 == 4) {
                objArr[2] = "setOverriddenDescriptors";
            } else {
                objArr[2] = "addFakeOverride";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
        /* renamed from: a */
        public void mo125108a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor == null) {
                m125679f(0);
            }
            OverridingUtil.m128649K(callableMemberDescriptor, new a());
            this.f161665b.add(callableMemberDescriptor);
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
        /* renamed from: d */
        public void mo125680d(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Collection<? extends CallableMemberDescriptor> collection) {
            if (callableMemberDescriptor == null) {
                m125679f(3);
            }
            if (collection == null) {
                m125679f(4);
            }
            if (!this.f161666c || callableMemberDescriptor.mo124818h() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                super.mo125680d(callableMemberDescriptor, collection);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
        /* renamed from: e */
        public void mo125109e(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull CallableMemberDescriptor callableMemberDescriptor2) {
            if (callableMemberDescriptor == null) {
                m125679f(1);
            }
            if (callableMemberDescriptor2 == null) {
                m125679f(2);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m125674a(int i14) {
        String str = i14 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i14 != 18 ? 3 : 2];
        switch (i14) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i14 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i14) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i14 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    /* renamed from: b */
    public static ValueParameterDescriptor m125675b(@NotNull Name name, @NotNull ClassDescriptor classDescriptor) {
        if (name == null) {
            m125674a(19);
        }
        if (classDescriptor == null) {
            m125674a(20);
        }
        Collection<ClassConstructorDescriptor> collectionMo124666p = classDescriptor.mo124666p();
        if (collectionMo124666p.size() != 1) {
            return null;
        }
        for (ValueParameterDescriptor valueParameterDescriptor : collectionMo124666p.iterator().next().mo124814j()) {
            if (valueParameterDescriptor.getName().equals(name)) {
                return valueParameterDescriptor;
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static <D extends CallableMemberDescriptor> Collection<D> m125676c(@NotNull Name name, @NotNull Collection<D> collection, @NotNull Collection<D> collection2, @NotNull ClassDescriptor classDescriptor, @NotNull ErrorReporter errorReporter, @NotNull OverridingUtil overridingUtil, boolean z14) {
        if (name == null) {
            m125674a(12);
        }
        if (collection == null) {
            m125674a(13);
        }
        if (collection2 == null) {
            m125674a(14);
        }
        if (classDescriptor == null) {
            m125674a(15);
        }
        if (errorReporter == null) {
            m125674a(16);
        }
        if (overridingUtil == null) {
            m125674a(17);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        overridingUtil.m128679v(name, collection, collection2, classDescriptor, new C41182a(errorReporter, linkedHashSet, z14));
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: d */
    public static <D extends CallableMemberDescriptor> Collection<D> m125677d(@NotNull Name name, @NotNull Collection<D> collection, @NotNull Collection<D> collection2, @NotNull ClassDescriptor classDescriptor, @NotNull ErrorReporter errorReporter, @NotNull OverridingUtil overridingUtil) {
        if (name == null) {
            m125674a(0);
        }
        if (collection == null) {
            m125674a(1);
        }
        if (collection2 == null) {
            m125674a(2);
        }
        if (classDescriptor == null) {
            m125674a(3);
        }
        if (errorReporter == null) {
            m125674a(4);
        }
        if (overridingUtil == null) {
            m125674a(5);
        }
        return m125676c(name, collection, collection2, classDescriptor, errorReporter, overridingUtil, false);
    }

    @NotNull
    /* renamed from: e */
    public static <D extends CallableMemberDescriptor> Collection<D> m125678e(@NotNull Name name, @NotNull Collection<D> collection, @NotNull Collection<D> collection2, @NotNull ClassDescriptor classDescriptor, @NotNull ErrorReporter errorReporter, @NotNull OverridingUtil overridingUtil) {
        if (name == null) {
            m125674a(6);
        }
        if (collection == null) {
            m125674a(7);
        }
        if (collection2 == null) {
            m125674a(8);
        }
        if (classDescriptor == null) {
            m125674a(9);
        }
        if (errorReporter == null) {
            m125674a(10);
        }
        if (overridingUtil == null) {
            m125674a(11);
        }
        return m125676c(name, collection, collection2, classDescriptor, errorReporter, overridingUtil, true);
    }
}
