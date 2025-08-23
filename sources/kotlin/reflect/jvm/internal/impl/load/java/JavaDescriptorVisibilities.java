package kotlin.reflect.jvm.internal.impl.load.java;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DelegatedDescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class JavaDescriptorVisibilities {

    /* renamed from: a */
    @NotNull
    public static final DescriptorVisibility f161535a;

    /* renamed from: b */
    @NotNull
    public static final DescriptorVisibility f161536b;

    /* renamed from: c */
    @NotNull
    public static final DescriptorVisibility f161537c;

    /* renamed from: d */
    @NotNull
    public static final Map<Visibility, DescriptorVisibility> f161538d;

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities$a */
    public static class C41177a extends DelegatedDescriptorVisibility {
        public C41177a(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m125558g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 == 1) {
                objArr[0] = UrlParamsAndKeys.originKey;
            } else if (i14 == 2) {
                objArr[0] = "fromPackage";
            } else if (i14 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "myPackage";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            if (i14 == 2 || i14 == 3) {
                objArr[2] = "visibleFromPackage";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            if (declarationDescriptorWithVisibility == null) {
                m125558g(0);
            }
            if (declarationDescriptor == null) {
                m125558g(1);
            }
            return JavaDescriptorVisibilities.m125554d(declarationDescriptorWithVisibility, declarationDescriptor);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities$b */
    public static class C41178b extends DelegatedDescriptorVisibility {
        public C41178b(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m125559g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = UrlParamsAndKeys.originKey;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            if (declarationDescriptorWithVisibility == null) {
                m125559g(0);
            }
            if (declarationDescriptor == null) {
                m125559g(1);
            }
            return JavaDescriptorVisibilities.m125555e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities$c */
    public static class C41179c extends DelegatedDescriptorVisibility {
        public C41179c(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m125560g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = UrlParamsAndKeys.originKey;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            if (declarationDescriptorWithVisibility == null) {
                m125560g(0);
            }
            if (declarationDescriptor == null) {
                m125560g(1);
            }
            return JavaDescriptorVisibilities.m125555e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor);
        }
    }

    static {
        C41177a c41177a = new C41177a(JavaVisibilities.PackageVisibility.f161387c);
        f161535a = c41177a;
        C41178b c41178b = new C41178b(JavaVisibilities.ProtectedStaticVisibility.f161389c);
        f161536b = c41178b;
        C41179c c41179c = new C41179c(JavaVisibilities.ProtectedAndPackage.f161388c);
        f161537c = c41179c;
        f161538d = new HashMap();
        m125556f(c41177a);
        m125556f(c41178b);
        m125556f(c41179c);
    }

    /* renamed from: a */
    public static /* synthetic */ void m125551a(int i14) {
        String str = (i14 == 5 || i14 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 5 || i14 == 6) ? 2 : 3];
        switch (i14) {
            case 1:
                objArr[0] = UrlParamsAndKeys.originKey;
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i14 == 5 || i14 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i14 == 2 || i14 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i14 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i14 != 5 && i14 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i14 != 5 && i14 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* renamed from: d */
    public static boolean m125554d(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m125551a(2);
        }
        if (declarationDescriptor2 == null) {
            m125551a(3);
        }
        PackageFragmentDescriptor packageFragmentDescriptor = (PackageFragmentDescriptor) DescriptorUtils.m128614r(declarationDescriptor, PackageFragmentDescriptor.class, false);
        PackageFragmentDescriptor packageFragmentDescriptor2 = (PackageFragmentDescriptor) DescriptorUtils.m128614r(declarationDescriptor2, PackageFragmentDescriptor.class, false);
        return (packageFragmentDescriptor2 == null || packageFragmentDescriptor == null || !packageFragmentDescriptor.mo124932e().equals(packageFragmentDescriptor2.mo124932e())) ? false : true;
    }

    /* renamed from: e */
    public static boolean m125555e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptorWithVisibility == null) {
            m125551a(0);
        }
        if (declarationDescriptor == null) {
            m125551a(1);
        }
        if (m125554d(DescriptorUtils.m128596M(declarationDescriptorWithVisibility), declarationDescriptor)) {
            return true;
        }
        return DescriptorVisibilities.f160983c.mo124862e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor, false);
    }

    /* renamed from: f */
    public static void m125556f(DescriptorVisibility descriptorVisibility) {
        f161538d.put(descriptorVisibility.mo124844b(), descriptorVisibility);
    }

    @NotNull
    /* renamed from: g */
    public static DescriptorVisibility m125557g(@NotNull Visibility visibility) {
        if (visibility == null) {
            m125551a(4);
        }
        DescriptorVisibility descriptorVisibility = f161538d.get(visibility);
        if (descriptorVisibility != null) {
            return descriptorVisibility;
        }
        DescriptorVisibility descriptorVisibilityM124860j = DescriptorVisibilities.m124860j(visibility);
        if (descriptorVisibilityM124860j == null) {
            m125551a(5);
        }
        return descriptorVisibilityM124860j;
    }
}
