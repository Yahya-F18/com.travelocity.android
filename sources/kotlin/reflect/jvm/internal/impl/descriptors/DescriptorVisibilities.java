package kotlin.reflect.jvm.internal.impl.descriptors;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.C41081x;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.SuperCallReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ThisClassReceiver;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.ModuleVisibilityHelper;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class DescriptorVisibilities {

    /* renamed from: a */
    @NotNull
    public static final DescriptorVisibility f160981a;

    /* renamed from: b */
    @NotNull
    public static final DescriptorVisibility f160982b;

    /* renamed from: c */
    @NotNull
    public static final DescriptorVisibility f160983c;

    /* renamed from: d */
    @NotNull
    public static final DescriptorVisibility f160984d;

    /* renamed from: e */
    @NotNull
    public static final DescriptorVisibility f160985e;

    /* renamed from: f */
    @NotNull
    public static final DescriptorVisibility f160986f;

    /* renamed from: g */
    @NotNull
    public static final DescriptorVisibility f160987g;

    /* renamed from: h */
    @NotNull
    public static final DescriptorVisibility f160988h;

    /* renamed from: i */
    @NotNull
    public static final DescriptorVisibility f160989i;

    /* renamed from: j */
    public static final Set<DescriptorVisibility> f160990j;

    /* renamed from: k */
    public static final Map<DescriptorVisibility, Integer> f160991k;

    /* renamed from: l */
    public static final DescriptorVisibility f160992l;

    /* renamed from: m */
    public static final ReceiverValue f160993m;

    /* renamed from: n */
    public static final ReceiverValue f160994n;

    /* renamed from: o */
    @Deprecated
    public static final ReceiverValue f160995o;

    /* renamed from: p */
    @NotNull
    public static final ModuleVisibilityHelper f160996p;

    /* renamed from: q */
    @NotNull
    public static final Map<Visibility, DescriptorVisibility> f160997q;

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$a */
    public static class C41144a implements ReceiverValue {
        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
        @NotNull
        public KotlinType getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$b */
    public static class C41145b implements ReceiverValue {
        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
        @NotNull
        public KotlinType getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$c */
    public static class C41146c implements ReceiverValue {
        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
        @NotNull
        public KotlinType getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$d */
    public static class C41147d extends DelegatedDescriptorVisibility {
        public C41147d(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        public static /* synthetic */ void m124861g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 == 1) {
                objArr[0] = "what";
            } else if (i14 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = UrlParamsAndKeys.originKey;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i14 == 1 || i14 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility] */
        /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor] */
        /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor] */
        /* JADX WARN: Type inference failed for: r3v4, types: [kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor] */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            if (declarationDescriptorWithVisibility == 0) {
                m124861g(1);
            }
            if (declarationDescriptor == null) {
                m124861g(2);
            }
            if (DescriptorUtils.m128593J(declarationDescriptorWithVisibility) && m124863h(declarationDescriptor)) {
                return DescriptorVisibilities.m124856f(declarationDescriptorWithVisibility, declarationDescriptor);
            }
            if (declarationDescriptorWithVisibility instanceof ConstructorDescriptor) {
                ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo124658b = ((ConstructorDescriptor) declarationDescriptorWithVisibility).mo124658b();
                if (z14 && DescriptorUtils.m128590G(classifierDescriptorWithTypeParametersMo124658b) && DescriptorUtils.m128593J(classifierDescriptorWithTypeParametersMo124658b) && (declarationDescriptor instanceof ConstructorDescriptor) && DescriptorUtils.m128593J(declarationDescriptor.mo124658b()) && DescriptorVisibilities.m124856f(declarationDescriptorWithVisibility, declarationDescriptor)) {
                    return true;
                }
            }
            while (declarationDescriptorWithVisibility != 0) {
                declarationDescriptorWithVisibility = declarationDescriptorWithVisibility.mo124658b();
                if (((declarationDescriptorWithVisibility instanceof ClassDescriptor) && !DescriptorUtils.m128620x(declarationDescriptorWithVisibility)) || (declarationDescriptorWithVisibility instanceof PackageFragmentDescriptor)) {
                    break;
                }
            }
            if (declarationDescriptorWithVisibility == 0) {
                return false;
            }
            while (declarationDescriptor != null) {
                if (declarationDescriptorWithVisibility == declarationDescriptor) {
                    return true;
                }
                if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                    return (declarationDescriptorWithVisibility instanceof PackageFragmentDescriptor) && declarationDescriptorWithVisibility.mo124932e().equals(((PackageFragmentDescriptor) declarationDescriptor).mo124932e()) && DescriptorUtils.m128598b(declarationDescriptor, declarationDescriptorWithVisibility);
                }
                declarationDescriptor = declarationDescriptor.mo124658b();
            }
            return false;
        }

        /* renamed from: h */
        public final boolean m124863h(@NotNull DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m124861g(0);
            }
            return DescriptorUtils.m128606j(declarationDescriptor) != SourceFile.f161033a;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$e */
    public static class C41148e extends DelegatedDescriptorVisibility {
        public C41148e(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m124864g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = UrlParamsAndKeys.originKey;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            DeclarationDescriptor declarationDescriptorM128613q;
            if (declarationDescriptorWithVisibility == null) {
                m124864g(0);
            }
            if (declarationDescriptor == null) {
                m124864g(1);
            }
            if (!DescriptorVisibilities.f160981a.mo124862e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor, z14)) {
                return false;
            }
            if (receiverValue == DescriptorVisibilities.f160994n) {
                return true;
            }
            if (receiverValue == DescriptorVisibilities.f160993m || (declarationDescriptorM128613q = DescriptorUtils.m128613q(declarationDescriptorWithVisibility, ClassDescriptor.class)) == null || !(receiverValue instanceof ThisClassReceiver)) {
                return false;
            }
            return ((ThisClassReceiver) receiverValue).mo129008m().mo124810a().equals(declarationDescriptorM128613q.mo124810a());
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$f */
    public static class C41149f extends DelegatedDescriptorVisibility {
        public C41149f(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m124865g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 == 1) {
                objArr[0] = UrlParamsAndKeys.originKey;
            } else if (i14 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i14 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i14 == 2 || i14 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            ClassDescriptor classDescriptor;
            if (declarationDescriptorWithVisibility == null) {
                m124865g(0);
            }
            if (declarationDescriptor == null) {
                m124865g(1);
            }
            ClassDescriptor classDescriptor2 = (ClassDescriptor) DescriptorUtils.m128613q(declarationDescriptorWithVisibility, ClassDescriptor.class);
            ClassDescriptor classDescriptor3 = (ClassDescriptor) DescriptorUtils.m128614r(declarationDescriptor, ClassDescriptor.class, false);
            if (classDescriptor3 == null) {
                return false;
            }
            if (classDescriptor2 != null && DescriptorUtils.m128620x(classDescriptor2) && (classDescriptor = (ClassDescriptor) DescriptorUtils.m128613q(classDescriptor2, ClassDescriptor.class)) != null && DescriptorUtils.m128591H(classDescriptor3, classDescriptor)) {
                return true;
            }
            DeclarationDescriptorWithVisibility declarationDescriptorWithVisibilityM128596M = DescriptorUtils.m128596M(declarationDescriptorWithVisibility);
            ClassDescriptor classDescriptor4 = (ClassDescriptor) DescriptorUtils.m128613q(declarationDescriptorWithVisibilityM128596M, ClassDescriptor.class);
            if (classDescriptor4 == null) {
                return false;
            }
            if (DescriptorUtils.m128591H(classDescriptor3, classDescriptor4) && m124866h(receiverValue, declarationDescriptorWithVisibilityM128596M, classDescriptor3)) {
                return true;
            }
            return mo124862e(receiverValue, declarationDescriptorWithVisibility, classDescriptor3.mo124658b(), z14);
        }

        /* renamed from: h */
        public final boolean m124866h(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull ClassDescriptor classDescriptor) {
            if (declarationDescriptorWithVisibility == null) {
                m124865g(2);
            }
            if (classDescriptor == null) {
                m124865g(3);
            }
            if (receiverValue == DescriptorVisibilities.f160995o) {
                return false;
            }
            if (!(declarationDescriptorWithVisibility instanceof CallableMemberDescriptor) || (declarationDescriptorWithVisibility instanceof ConstructorDescriptor) || receiverValue == DescriptorVisibilities.f160994n) {
                return true;
            }
            if (receiverValue == DescriptorVisibilities.f160993m || receiverValue == null) {
                return false;
            }
            KotlinType kotlinTypeM129009b = receiverValue instanceof SuperCallReceiverValue ? ((SuperCallReceiverValue) receiverValue).m129009b() : receiverValue.getType();
            return DescriptorUtils.m128592I(kotlinTypeM129009b, classDescriptor) || DynamicTypesKt.m129501a(kotlinTypeM129009b);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$g */
    public static class C41150g extends DelegatedDescriptorVisibility {
        public C41150g(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m124867g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = UrlParamsAndKeys.originKey;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            if (declarationDescriptorWithVisibility == null) {
                m124867g(0);
            }
            if (declarationDescriptor == null) {
                m124867g(1);
            }
            if (DescriptorUtils.m128603g(declarationDescriptor).mo124913C(DescriptorUtils.m128603g(declarationDescriptorWithVisibility))) {
                return DescriptorVisibilities.f160996p.mo129991a(declarationDescriptorWithVisibility, declarationDescriptor);
            }
            return false;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$h */
    public static class C41151h extends DelegatedDescriptorVisibility {
        public C41151h(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m124868g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = UrlParamsAndKeys.originKey;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            if (declarationDescriptorWithVisibility == null) {
                m124868g(0);
            }
            if (declarationDescriptor == null) {
                m124868g(1);
            }
            return true;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$i */
    public static class C41152i extends DelegatedDescriptorVisibility {
        public C41152i(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m124869g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = UrlParamsAndKeys.originKey;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            if (declarationDescriptorWithVisibility == null) {
                m124869g(0);
            }
            if (declarationDescriptor == null) {
                m124869g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$j */
    public static class C41153j extends DelegatedDescriptorVisibility {
        public C41153j(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m124870g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = UrlParamsAndKeys.originKey;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            if (declarationDescriptorWithVisibility == null) {
                m124870g(0);
            }
            if (declarationDescriptor == null) {
                m124870g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$k */
    public static class C41154k extends DelegatedDescriptorVisibility {
        public C41154k(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m124871g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = UrlParamsAndKeys.originKey;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            if (declarationDescriptorWithVisibility == null) {
                m124871g(0);
            }
            if (declarationDescriptor == null) {
                m124871g(1);
            }
            return false;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities$l */
    public static class C41155l extends DelegatedDescriptorVisibility {
        public C41155l(Visibility visibility) {
            super(visibility);
        }

        /* renamed from: g */
        private static /* synthetic */ void m124872g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = UrlParamsAndKeys.originKey;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        /* renamed from: e */
        public boolean mo124862e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
            if (declarationDescriptorWithVisibility == null) {
                m124872g(0);
            }
            if (declarationDescriptor == null) {
                m124872g(1);
            }
            return false;
        }
    }

    static {
        C41147d c41147d = new C41147d(Visibilities.Private.f161042c);
        f160981a = c41147d;
        C41148e c41148e = new C41148e(Visibilities.PrivateToThis.f161043c);
        f160982b = c41148e;
        C41149f c41149f = new C41149f(Visibilities.Protected.f161044c);
        f160983c = c41149f;
        C41150g c41150g = new C41150g(Visibilities.Internal.f161039c);
        f160984d = c41150g;
        C41151h c41151h = new C41151h(Visibilities.Public.f161045c);
        f160985e = c41151h;
        C41152i c41152i = new C41152i(Visibilities.Local.f161041c);
        f160986f = c41152i;
        C41153j c41153j = new C41153j(Visibilities.Inherited.f161038c);
        f160987g = c41153j;
        C41154k c41154k = new C41154k(Visibilities.InvisibleFake.f161040c);
        f160988h = c41154k;
        C41155l c41155l = new C41155l(Visibilities.Unknown.f161046c);
        f160989i = c41155l;
        f160990j = Collections.unmodifiableSet(C41081x.m123634j(c41147d, c41148e, c41150g, c41152i));
        HashMap mapM130027e = CollectionsKt.m130027e(4);
        mapM130027e.put(c41148e, 0);
        mapM130027e.put(c41147d, 0);
        mapM130027e.put(c41150g, 1);
        mapM130027e.put(c41149f, 1);
        mapM130027e.put(c41151h, 2);
        f160991k = Collections.unmodifiableMap(mapM130027e);
        f160992l = c41151h;
        f160993m = new C41144a();
        f160994n = new C41145b();
        f160995o = new C41146c();
        Iterator it = ServiceLoader.load(ModuleVisibilityHelper.class, ModuleVisibilityHelper.class.getClassLoader()).iterator();
        f160996p = it.hasNext() ? (ModuleVisibilityHelper) it.next() : ModuleVisibilityHelper.EMPTY.f164086a;
        f160997q = new HashMap();
        m124859i(c41147d);
        m124859i(c41148e);
        m124859i(c41149f);
        m124859i(c41150g);
        m124859i(c41151h);
        m124859i(c41152i);
        m124859i(c41153j);
        m124859i(c41154k);
        m124859i(c41155l);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m124851a(int r8) {
        /*
            r0 = 16
            if (r8 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 3
            r3 = 2
            if (r8 == r0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r3
        L10:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities"
            r6 = 1
            r7 = 0
            if (r8 == r6) goto L3a
            if (r8 == r2) goto L3a
            r2 = 5
            if (r8 == r2) goto L3a
            r2 = 7
            if (r8 == r2) goto L3a
            switch(r8) {
                case 9: goto L3a;
                case 10: goto L35;
                case 11: goto L30;
                case 12: goto L35;
                case 13: goto L30;
                case 14: goto L2b;
                case 15: goto L2b;
                case 16: goto L28;
                default: goto L23;
            }
        L23:
            java.lang.String r2 = "what"
            r4[r7] = r2
            goto L3e
        L28:
            r4[r7] = r5
            goto L3e
        L2b:
            java.lang.String r2 = "visibility"
            r4[r7] = r2
            goto L3e
        L30:
            java.lang.String r2 = "second"
            r4[r7] = r2
            goto L3e
        L35:
            java.lang.String r2 = "first"
            r4[r7] = r2
            goto L3e
        L3a:
            java.lang.String r2 = "from"
            r4[r7] = r2
        L3e:
            java.lang.String r2 = "toDescriptorVisibility"
            if (r8 == r0) goto L45
            r4[r6] = r5
            goto L47
        L45:
            r4[r6] = r2
        L47:
            switch(r8) {
                case 2: goto L70;
                case 3: goto L70;
                case 4: goto L6b;
                case 5: goto L6b;
                case 6: goto L66;
                case 7: goto L66;
                case 8: goto L61;
                case 9: goto L61;
                case 10: goto L5c;
                case 11: goto L5c;
                case 12: goto L57;
                case 13: goto L57;
                case 14: goto L52;
                case 15: goto L4f;
                case 16: goto L74;
                default: goto L4a;
            }
        L4a:
            java.lang.String r2 = "isVisible"
            r4[r3] = r2
            goto L74
        L4f:
            r4[r3] = r2
            goto L74
        L52:
            java.lang.String r2 = "isPrivate"
            r4[r3] = r2
            goto L74
        L57:
            java.lang.String r2 = "compare"
            r4[r3] = r2
            goto L74
        L5c:
            java.lang.String r2 = "compareLocal"
            r4[r3] = r2
            goto L74
        L61:
            java.lang.String r2 = "findInvisibleMember"
            r4[r3] = r2
            goto L74
        L66:
            java.lang.String r2 = "inSameFile"
            r4[r3] = r2
            goto L74
        L6b:
            java.lang.String r2 = "isVisibleWithAnyReceiver"
            r4[r3] = r2
            goto L74
        L70:
            java.lang.String r2 = "isVisibleIgnoringReceiver"
            r4[r3] = r2
        L74:
            java.lang.String r1 = java.lang.String.format(r1, r4)
            if (r8 == r0) goto L80
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r1)
            goto L85
        L80:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
        L85:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.m124851a(int):void");
    }

    /* renamed from: d */
    public static Integer m124854d(@NotNull DescriptorVisibility descriptorVisibility, @NotNull DescriptorVisibility descriptorVisibility2) {
        if (descriptorVisibility == null) {
            m124851a(12);
        }
        if (descriptorVisibility2 == null) {
            m124851a(13);
        }
        Integer numM124873a = descriptorVisibility.m124873a(descriptorVisibility2);
        if (numM124873a != null) {
            return numM124873a;
        }
        Integer numM124873a2 = descriptorVisibility2.m124873a(descriptorVisibility);
        if (numM124873a2 != null) {
            return Integer.valueOf(-numM124873a2.intValue());
        }
        return null;
    }

    /* renamed from: e */
    public static DeclarationDescriptorWithVisibility m124855e(ReceiverValue receiverValue, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
        DeclarationDescriptorWithVisibility declarationDescriptorWithVisibilityM124855e;
        if (declarationDescriptorWithVisibility == null) {
            m124851a(8);
        }
        if (declarationDescriptor == null) {
            m124851a(9);
        }
        for (DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility2 = (DeclarationDescriptorWithVisibility) declarationDescriptorWithVisibility.mo124810a(); declarationDescriptorWithVisibility2 != null && declarationDescriptorWithVisibility2.getVisibility() != f160986f; declarationDescriptorWithVisibility2 = (DeclarationDescriptorWithVisibility) DescriptorUtils.m128613q(declarationDescriptorWithVisibility2, DeclarationDescriptorWithVisibility.class)) {
            if (!declarationDescriptorWithVisibility2.getVisibility().mo124862e(receiverValue, declarationDescriptorWithVisibility2, declarationDescriptor, z14)) {
                return declarationDescriptorWithVisibility2;
            }
        }
        if (!(declarationDescriptorWithVisibility instanceof TypeAliasConstructorDescriptor) || (declarationDescriptorWithVisibilityM124855e = m124855e(receiverValue, ((TypeAliasConstructorDescriptor) declarationDescriptorWithVisibility).mo125278G(), declarationDescriptor, z14)) == null) {
            return null;
        }
        return declarationDescriptorWithVisibilityM124855e;
    }

    /* renamed from: f */
    public static boolean m124856f(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m124851a(6);
        }
        if (declarationDescriptor2 == null) {
            m124851a(7);
        }
        SourceFile sourceFileM128606j = DescriptorUtils.m128606j(declarationDescriptor2);
        if (sourceFileM128606j != SourceFile.f161033a) {
            return sourceFileM128606j.equals(DescriptorUtils.m128606j(declarationDescriptor));
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m124857g(@NotNull DescriptorVisibility descriptorVisibility) {
        if (descriptorVisibility == null) {
            m124851a(14);
        }
        return descriptorVisibility == f160981a || descriptorVisibility == f160982b;
    }

    /* renamed from: h */
    public static boolean m124858h(@NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptor declarationDescriptor, boolean z14) {
        if (declarationDescriptorWithVisibility == null) {
            m124851a(2);
        }
        if (declarationDescriptor == null) {
            m124851a(3);
        }
        return m124855e(f160994n, declarationDescriptorWithVisibility, declarationDescriptor, z14) == null;
    }

    /* renamed from: i */
    public static void m124859i(DescriptorVisibility descriptorVisibility) {
        f160997q.put(descriptorVisibility.mo124844b(), descriptorVisibility);
    }

    @NotNull
    /* renamed from: j */
    public static DescriptorVisibility m124860j(@NotNull Visibility visibility) {
        if (visibility == null) {
            m124851a(15);
        }
        DescriptorVisibility descriptorVisibility = f160997q.get(visibility);
        if (descriptorVisibility != null) {
            return descriptorVisibility;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + visibility);
    }
}
