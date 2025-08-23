package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import org.jetbrains.annotations.NotNull;
import ov3.C58419b;

/* compiled from: AbstractTypeChecker.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class AbstractTypeChecker {

    /* renamed from: a */
    @NotNull
    public static final AbstractTypeChecker f163732a = new AbstractTypeChecker();

    /* renamed from: b */
    @JvmField
    public static boolean f163733b;

    /* compiled from: AbstractTypeChecker.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f163734a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f163735b;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.f164056g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeVariance.f164055f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeVariance.f164054e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f163734a = iArr;
            int[] iArr2 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.f163817d.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.f163818e.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.f163819f.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f163735b = iArr2;
        }
    }

    private AbstractTypeChecker() {
    }

    /* renamed from: d */
    public static final boolean m129420d(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        if (!(simpleTypeMarker instanceof CapturedTypeMarker)) {
            return false;
        }
        TypeArgumentMarker typeArgumentMarkerMo128716M = typeSystemContext.mo128716M(typeSystemContext.mo128745h0((CapturedTypeMarker) simpleTypeMarker));
        return !typeSystemContext.mo128758o(typeArgumentMarkerMo128716M) && typeSystemContext.mo128773v0(typeSystemContext.mo128764r(typeSystemContext.mo128723T(typeArgumentMarkerMo128716M)));
    }

    /* renamed from: e */
    public static final boolean m129421e(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        TypeConstructorMarker typeConstructorMarkerMo128738e = typeSystemContext.mo128738e(simpleTypeMarker);
        if (!(typeConstructorMarkerMo128738e instanceof IntersectionTypeConstructorMarker)) {
            return false;
        }
        Collection<KotlinTypeMarker> collectionMo128765r0 = typeSystemContext.mo128765r0(typeConstructorMarkerMo128738e);
        if ((collectionMo128765r0 instanceof Collection) && collectionMo128765r0.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionMo128765r0.iterator();
        while (it.hasNext()) {
            SimpleTypeMarker simpleTypeMarkerMo128730a = typeSystemContext.mo128730a((KotlinTypeMarker) it.next());
            if (simpleTypeMarkerMo128730a != null && typeSystemContext.mo128773v0(simpleTypeMarkerMo128730a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static final boolean m129422f(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        return typeSystemContext.mo128773v0(simpleTypeMarker) || m129420d(typeSystemContext, simpleTypeMarker);
    }

    /* renamed from: g */
    public static final boolean m129423g(TypeSystemContext typeSystemContext, TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2, boolean z14) {
        TypeCheckerState typeCheckerState2;
        SimpleTypeMarker simpleTypeMarker3;
        Collection<KotlinTypeMarker> collectionMo128767s0 = typeSystemContext.mo128767s0(simpleTypeMarker);
        if ((collectionMo128767s0 instanceof Collection) && collectionMo128767s0.isEmpty()) {
            return false;
        }
        for (KotlinTypeMarker kotlinTypeMarker : collectionMo128767s0) {
            if (Intrinsics.m123810e(typeSystemContext.mo128707H(kotlinTypeMarker), typeSystemContext.mo128738e(simpleTypeMarker2))) {
                return true;
            }
            if (z14) {
                typeCheckerState2 = typeCheckerState;
                simpleTypeMarker3 = simpleTypeMarker2;
                if (m129424v(f163732a, typeCheckerState2, simpleTypeMarker3, kotlinTypeMarker, false, 8, null)) {
                    return true;
                }
            } else {
                typeCheckerState2 = typeCheckerState;
                simpleTypeMarker3 = simpleTypeMarker2;
            }
            typeCheckerState = typeCheckerState2;
            simpleTypeMarker2 = simpleTypeMarker3;
        }
        return false;
    }

    /* renamed from: v */
    public static /* synthetic */ boolean m129424v(AbstractTypeChecker abstractTypeChecker, TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z14, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        return abstractTypeChecker.m129442u(typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, z14);
    }

    /* renamed from: x */
    public static final Unit m129425x(Collection collection, TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker, TypeCheckerState.ForkPointContext runForkingPoint) {
        Intrinsics.checkNotNullParameter(runForkingPoint, "$this$runForkingPoint");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            runForkingPoint.mo129639a(new C58419b(typeCheckerState, typeSystemContext, (SimpleTypeMarker) it.next(), simpleTypeMarker));
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final boolean m129426y(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        return f163732a.m129440s(typeCheckerState, typeSystemContext.mo128727X(simpleTypeMarker), simpleTypeMarker2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A */
    public final List<SimpleTypeMarker> m129427A(TypeCheckerState typeCheckerState, List<? extends SimpleTypeMarker> list) {
        int i14;
        TypeSystemContext typeSystemContextM129631j = typeCheckerState.m129631j();
        if (list.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                TypeArgumentListMarker typeArgumentListMarkerMo128727X = typeSystemContextM129631j.mo128727X((SimpleTypeMarker) obj);
                int iMo128737d0 = typeSystemContextM129631j.mo128737d0(typeArgumentListMarkerMo128727X);
                while (true) {
                    if (i14 >= iMo128737d0) {
                        arrayList.add(obj);
                        break;
                    }
                    i14 = typeSystemContextM129631j.mo128712K(typeSystemContextM129631j.mo128723T(typeSystemContextM129631j.mo128750k(typeArgumentListMarkerMo128727X, i14))) == null ? i14 + 1 : 0;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return list;
    }

    /* renamed from: c */
    public final Boolean m129428c(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        TypeSystemContext typeSystemContextM129631j = typeCheckerState.m129631j();
        if (!typeSystemContextM129631j.mo128773v0(simpleTypeMarker) && !typeSystemContextM129631j.mo128773v0(simpleTypeMarker2)) {
            return null;
        }
        if (m129422f(typeSystemContextM129631j, simpleTypeMarker) && m129422f(typeSystemContextM129631j, simpleTypeMarker2)) {
            return Boolean.TRUE;
        }
        if (typeSystemContextM129631j.mo128773v0(simpleTypeMarker)) {
            if (m129423g(typeSystemContextM129631j, typeCheckerState, simpleTypeMarker, simpleTypeMarker2, false)) {
                return Boolean.TRUE;
            }
        } else if (typeSystemContextM129631j.mo128773v0(simpleTypeMarker2) && (m129421e(typeSystemContextM129631j, simpleTypeMarker) || m129423g(typeSystemContextM129631j, typeCheckerState, simpleTypeMarker2, simpleTypeMarker, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0138  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean m129429h(kotlin.reflect.jvm.internal.impl.types.TypeCheckerState r13, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r14, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r15) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker.m129429h(kotlin.reflect.jvm.internal.impl.types.TypeCheckerState, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker):java.lang.Boolean");
    }

    /* renamed from: i */
    public final List<SimpleTypeMarker> m129430i(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        TypeCheckerState.SupertypesPolicy supertypesPolicyMo128771u0;
        TypeSystemContext typeSystemContextM129631j = typeCheckerState.m129631j();
        List<SimpleTypeMarker> listMo128699D = typeSystemContextM129631j.mo128699D(simpleTypeMarker, typeConstructorMarker);
        if (listMo128699D != null) {
            return listMo128699D;
        }
        if (!typeSystemContextM129631j.mo128718O(typeConstructorMarker) && typeSystemContextM129631j.mo128780z(simpleTypeMarker)) {
            return C41063f.m123527n();
        }
        if (typeSystemContextM129631j.mo128706G0(typeConstructorMarker)) {
            if (!typeSystemContextM129631j.mo128710I0(typeSystemContextM129631j.mo128738e(simpleTypeMarker), typeConstructorMarker)) {
                return C41063f.m123527n();
            }
            SimpleTypeMarker simpleTypeMarkerMo128702E0 = typeSystemContextM129631j.mo128702E0(simpleTypeMarker, CaptureStatus.f164048d);
            if (simpleTypeMarkerMo128702E0 != null) {
                simpleTypeMarker = simpleTypeMarkerMo128702E0;
            }
            return C41062e.m123518e(simpleTypeMarker);
        }
        SmartList smartList = new SmartList();
        typeCheckerState.m129632k();
        ArrayDeque<SimpleTypeMarker> arrayDequeM129629h = typeCheckerState.m129629h();
        Intrinsics.m123812g(arrayDequeM129629h);
        Set<SimpleTypeMarker> setM129630i = typeCheckerState.m129630i();
        Intrinsics.m123812g(setM129630i);
        arrayDequeM129629h.push(simpleTypeMarker);
        while (!arrayDequeM129629h.isEmpty()) {
            if (setM129630i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + simpleTypeMarker + ". Supertypes = " + CollectionsKt.m123302E0(setM129630i, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker simpleTypeMarkerPop = arrayDequeM129629h.pop();
            Intrinsics.m123812g(simpleTypeMarkerPop);
            if (setM129630i.add(simpleTypeMarkerPop)) {
                SimpleTypeMarker simpleTypeMarkerMo128702E02 = typeSystemContextM129631j.mo128702E0(simpleTypeMarkerPop, CaptureStatus.f164048d);
                if (simpleTypeMarkerMo128702E02 == null) {
                    simpleTypeMarkerMo128702E02 = simpleTypeMarkerPop;
                }
                if (typeSystemContextM129631j.mo128710I0(typeSystemContextM129631j.mo128738e(simpleTypeMarkerMo128702E02), typeConstructorMarker)) {
                    smartList.add(simpleTypeMarkerMo128702E02);
                    supertypesPolicyMo128771u0 = TypeCheckerState.SupertypesPolicy.None.f163823a;
                } else {
                    supertypesPolicyMo128771u0 = typeSystemContextM129631j.mo128746i(simpleTypeMarkerMo128702E02) == 0 ? TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f163822a : typeCheckerState.m129631j().mo128771u0(simpleTypeMarkerMo128702E02);
                }
                if (Intrinsics.m123810e(supertypesPolicyMo128771u0, TypeCheckerState.SupertypesPolicy.None.f163823a)) {
                    supertypesPolicyMo128771u0 = null;
                }
                if (supertypesPolicyMo128771u0 != null) {
                    TypeSystemContext typeSystemContextM129631j2 = typeCheckerState.m129631j();
                    Iterator<KotlinTypeMarker> it = typeSystemContextM129631j2.mo128765r0(typeSystemContextM129631j2.mo128738e(simpleTypeMarkerPop)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM129629h.add(supertypesPolicyMo128771u0.mo129642a(typeCheckerState, it.next()));
                    }
                }
            }
        }
        typeCheckerState.m129627e();
        return smartList;
    }

    /* renamed from: j */
    public final List<SimpleTypeMarker> m129431j(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        return m129427A(typeCheckerState, m129430i(typeCheckerState, simpleTypeMarker, typeConstructorMarker));
    }

    /* renamed from: k */
    public final boolean m129432k(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z14) {
        TypeSystemContext typeSystemContextM129631j = typeCheckerState.m129631j();
        KotlinTypeMarker kotlinTypeMarkerM129636o = typeCheckerState.m129636o(typeCheckerState.m129637p(kotlinTypeMarker));
        KotlinTypeMarker kotlinTypeMarkerM129636o2 = typeCheckerState.m129636o(typeCheckerState.m129637p(kotlinTypeMarker2));
        AbstractTypeChecker abstractTypeChecker = f163732a;
        Boolean boolM129429h = abstractTypeChecker.m129429h(typeCheckerState, typeSystemContextM129631j.mo128720Q(kotlinTypeMarkerM129636o), typeSystemContextM129631j.mo128764r(kotlinTypeMarkerM129636o2));
        if (boolM129429h == null) {
            Boolean boolM129626c = typeCheckerState.m129626c(kotlinTypeMarkerM129636o, kotlinTypeMarkerM129636o2, z14);
            return boolM129626c != null ? boolM129626c.booleanValue() : abstractTypeChecker.m129443w(typeCheckerState, typeSystemContextM129631j.mo128720Q(kotlinTypeMarkerM129636o), typeSystemContextM129631j.mo128764r(kotlinTypeMarkerM129636o2));
        }
        boolean zBooleanValue = boolM129429h.booleanValue();
        typeCheckerState.m129626c(kotlinTypeMarkerM129636o, kotlinTypeMarkerM129636o2, z14);
        return zBooleanValue;
    }

    /* renamed from: l */
    public final TypeVariance m129433l(@NotNull TypeVariance declared, @NotNull TypeVariance useSite) {
        Intrinsics.checkNotNullParameter(declared, "declared");
        Intrinsics.checkNotNullParameter(useSite, "useSite");
        TypeVariance typeVariance = TypeVariance.f164056g;
        if (declared == typeVariance) {
            return useSite;
        }
        if (useSite == typeVariance || declared == useSite) {
            return declared;
        }
        return null;
    }

    /* renamed from: m */
    public final boolean m129434m(@NotNull TypeCheckerState state, @NotNull KotlinTypeMarker a14, @NotNull KotlinTypeMarker b14) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        TypeSystemContext typeSystemContextM129631j = state.m129631j();
        if (a14 == b14) {
            return true;
        }
        AbstractTypeChecker abstractTypeChecker = f163732a;
        if (abstractTypeChecker.m129438q(typeSystemContextM129631j, a14) && abstractTypeChecker.m129438q(typeSystemContextM129631j, b14)) {
            KotlinTypeMarker kotlinTypeMarkerM129636o = state.m129636o(state.m129637p(a14));
            KotlinTypeMarker kotlinTypeMarkerM129636o2 = state.m129636o(state.m129637p(b14));
            SimpleTypeMarker simpleTypeMarkerMo128720Q = typeSystemContextM129631j.mo128720Q(kotlinTypeMarkerM129636o);
            if (!typeSystemContextM129631j.mo128710I0(typeSystemContextM129631j.mo128707H(kotlinTypeMarkerM129636o), typeSystemContextM129631j.mo128707H(kotlinTypeMarkerM129636o2))) {
                return false;
            }
            if (typeSystemContextM129631j.mo128746i(simpleTypeMarkerMo128720Q) == 0) {
                return typeSystemContextM129631j.mo128769t0(kotlinTypeMarkerM129636o) || typeSystemContextM129631j.mo128769t0(kotlinTypeMarkerM129636o2) || typeSystemContextM129631j.mo128766s(simpleTypeMarkerMo128720Q) == typeSystemContextM129631j.mo128766s(typeSystemContextM129631j.mo128720Q(kotlinTypeMarkerM129636o2));
            }
        }
        return m129424v(abstractTypeChecker, state, a14, b14, false, 8, null) && m129424v(abstractTypeChecker, state, b14, a14, false, 8, null);
    }

    @NotNull
    /* renamed from: n */
    public final List<SimpleTypeMarker> m129435n(@NotNull TypeCheckerState state, @NotNull SimpleTypeMarker subType, @NotNull TypeConstructorMarker superConstructor) {
        TypeCheckerState.SupertypesPolicy supertypesPolicy;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superConstructor, "superConstructor");
        TypeSystemContext typeSystemContextM129631j = state.m129631j();
        if (typeSystemContextM129631j.mo128780z(subType)) {
            return f163732a.m129431j(state, subType, superConstructor);
        }
        if (!typeSystemContextM129631j.mo128718O(superConstructor) && !typeSystemContextM129631j.mo128776x(superConstructor)) {
            return f163732a.m129430i(state, subType, superConstructor);
        }
        SmartList<SimpleTypeMarker> smartList = new SmartList();
        state.m129632k();
        ArrayDeque<SimpleTypeMarker> arrayDequeM129629h = state.m129629h();
        Intrinsics.m123812g(arrayDequeM129629h);
        Set<SimpleTypeMarker> setM129630i = state.m129630i();
        Intrinsics.m123812g(setM129630i);
        arrayDequeM129629h.push(subType);
        while (!arrayDequeM129629h.isEmpty()) {
            if (setM129630i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + CollectionsKt.m123302E0(setM129630i, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker simpleTypeMarkerPop = arrayDequeM129629h.pop();
            Intrinsics.m123812g(simpleTypeMarkerPop);
            if (setM129630i.add(simpleTypeMarkerPop)) {
                if (typeSystemContextM129631j.mo128780z(simpleTypeMarkerPop)) {
                    smartList.add(simpleTypeMarkerPop);
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.None.f163823a;
                } else {
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f163822a;
                }
                if (Intrinsics.m123810e(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.f163823a)) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy != null) {
                    TypeSystemContext typeSystemContextM129631j2 = state.m129631j();
                    Iterator<KotlinTypeMarker> it = typeSystemContextM129631j2.mo128765r0(typeSystemContextM129631j2.mo128738e(simpleTypeMarkerPop)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM129629h.add(supertypesPolicy.mo129642a(state, it.next()));
                    }
                }
            }
        }
        state.m129627e();
        ArrayList arrayList = new ArrayList();
        for (SimpleTypeMarker simpleTypeMarker : smartList) {
            AbstractTypeChecker abstractTypeChecker = f163732a;
            Intrinsics.m123812g(simpleTypeMarker);
            C41068k.m123544E(arrayList, abstractTypeChecker.m129431j(state, simpleTypeMarker, superConstructor));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        return r7.mo128729Z(r7.mo128707H(r8), r2);
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker m129436o(kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext r7, kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r8, kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r9) {
        /*
            r6 = this;
            int r0 = r7.mo128746i(r8)
            r1 = 0
            r2 = r1
        L6:
            r3 = 0
            if (r2 >= r0) goto L66
            kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker r4 = r7.mo128747i0(r8, r2)
            boolean r5 = r7.mo128758o(r4)
            if (r5 != 0) goto L14
            r3 = r4
        L14:
            if (r3 == 0) goto L63
            kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r3 = r7.mo128723T(r3)
            if (r3 != 0) goto L1d
            goto L63
        L1d:
            kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r4 = r7.mo128720Q(r3)
            kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r4 = r7.mo128763q0(r4)
            boolean r4 = r7.mo128728Y(r4)
            if (r4 == 0) goto L3b
            kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r4 = r7.mo128720Q(r9)
            kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r4 = r7.mo128763q0(r4)
            boolean r4 = r7.mo128728Y(r4)
            if (r4 == 0) goto L3b
            r4 = 1
            goto L3c
        L3b:
            r4 = r1
        L3c:
            boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r9)
            if (r5 != 0) goto L5a
            if (r4 == 0) goto L53
            kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker r4 = r7.mo128707H(r3)
            kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker r5 = r7.mo128707H(r9)
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
            if (r4 == 0) goto L53
            goto L5a
        L53:
            kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker r3 = r6.m129436o(r7, r3, r9)
            if (r3 == 0) goto L63
            return r3
        L5a:
            kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker r6 = r7.mo128707H(r8)
            kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker r6 = r7.mo128729Z(r6, r2)
            return r6
        L63:
            int r2 = r2 + 1
            goto L6
        L66:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker.m129436o(kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext, kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker, kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker):kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker");
    }

    /* renamed from: p */
    public final boolean m129437p(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker) {
        TypeSystemContext typeSystemContextM129631j = typeCheckerState.m129631j();
        TypeConstructorMarker typeConstructorMarkerMo128738e = typeSystemContextM129631j.mo128738e(simpleTypeMarker);
        if (typeSystemContextM129631j.mo128718O(typeConstructorMarkerMo128738e)) {
            return typeSystemContextM129631j.mo128701E(typeConstructorMarkerMo128738e);
        }
        if (typeSystemContextM129631j.mo128701E(typeSystemContextM129631j.mo128738e(simpleTypeMarker))) {
            return true;
        }
        typeCheckerState.m129632k();
        ArrayDeque<SimpleTypeMarker> arrayDequeM129629h = typeCheckerState.m129629h();
        Intrinsics.m123812g(arrayDequeM129629h);
        Set<SimpleTypeMarker> setM129630i = typeCheckerState.m129630i();
        Intrinsics.m123812g(setM129630i);
        arrayDequeM129629h.push(simpleTypeMarker);
        while (!arrayDequeM129629h.isEmpty()) {
            if (setM129630i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + simpleTypeMarker + ". Supertypes = " + CollectionsKt.m123302E0(setM129630i, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker simpleTypeMarkerPop = arrayDequeM129629h.pop();
            Intrinsics.m123812g(simpleTypeMarkerPop);
            if (setM129630i.add(simpleTypeMarkerPop)) {
                TypeCheckerState.SupertypesPolicy supertypesPolicy = typeSystemContextM129631j.mo128780z(simpleTypeMarkerPop) ? TypeCheckerState.SupertypesPolicy.None.f163823a : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f163822a;
                if (Intrinsics.m123810e(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.f163823a)) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy == null) {
                    continue;
                } else {
                    TypeSystemContext typeSystemContextM129631j2 = typeCheckerState.m129631j();
                    Iterator<KotlinTypeMarker> it = typeSystemContextM129631j2.mo128765r0(typeSystemContextM129631j2.mo128738e(simpleTypeMarkerPop)).iterator();
                    while (it.hasNext()) {
                        SimpleTypeMarker simpleTypeMarkerMo129642a = supertypesPolicy.mo129642a(typeCheckerState, it.next());
                        if (typeSystemContextM129631j.mo128701E(typeSystemContextM129631j.mo128738e(simpleTypeMarkerMo129642a))) {
                            typeCheckerState.m129627e();
                            return true;
                        }
                        arrayDequeM129629h.add(simpleTypeMarkerMo129642a);
                    }
                }
            }
        }
        typeCheckerState.m129627e();
        return false;
    }

    /* renamed from: q */
    public final boolean m129438q(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker) {
        return (!typeSystemContext.mo128709I(typeSystemContext.mo128707H(kotlinTypeMarker)) || typeSystemContext.mo128705G(kotlinTypeMarker) || typeSystemContext.mo128711J(kotlinTypeMarker) || typeSystemContext.mo128733b0(kotlinTypeMarker) || typeSystemContext.mo128748j(kotlinTypeMarker)) ? false : true;
    }

    /* renamed from: r */
    public final boolean m129439r(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        SimpleTypeMarker simpleTypeMarkerMo128756n;
        SimpleTypeMarker simpleTypeMarkerMo128756n2;
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerMo128704F0 = typeSystemContext.mo128704F0(simpleTypeMarker);
        if (definitelyNotNullTypeMarkerMo128704F0 == null || (simpleTypeMarkerMo128756n = typeSystemContext.mo128756n(definitelyNotNullTypeMarkerMo128704F0)) == null) {
            simpleTypeMarkerMo128756n = simpleTypeMarker;
        }
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerMo128704F02 = typeSystemContext.mo128704F0(simpleTypeMarker2);
        if (definitelyNotNullTypeMarkerMo128704F02 == null || (simpleTypeMarkerMo128756n2 = typeSystemContext.mo128756n(definitelyNotNullTypeMarkerMo128704F02)) == null) {
            simpleTypeMarkerMo128756n2 = simpleTypeMarker2;
        }
        if (typeSystemContext.mo128738e(simpleTypeMarkerMo128756n) != typeSystemContext.mo128738e(simpleTypeMarkerMo128756n2)) {
            return false;
        }
        if (typeSystemContext.mo128711J(simpleTypeMarker) || !typeSystemContext.mo128711J(simpleTypeMarker2)) {
            return !typeSystemContext.mo128766s(simpleTypeMarker) || typeSystemContext.mo128766s(simpleTypeMarker2);
        }
        return false;
    }

    /* renamed from: s */
    public final boolean m129440s(@NotNull TypeCheckerState typeCheckerState, @NotNull TypeArgumentListMarker capturedSubArguments, @NotNull SimpleTypeMarker superType) {
        boolean zM129434m;
        TypeCheckerState typeCheckerState2 = typeCheckerState;
        Intrinsics.checkNotNullParameter(typeCheckerState2, "<this>");
        Intrinsics.checkNotNullParameter(capturedSubArguments, "capturedSubArguments");
        Intrinsics.checkNotNullParameter(superType, "superType");
        TypeSystemContext typeSystemContextM129631j = typeCheckerState2.m129631j();
        TypeConstructorMarker typeConstructorMarkerMo128738e = typeSystemContextM129631j.mo128738e(superType);
        int iMo128737d0 = typeSystemContextM129631j.mo128737d0(capturedSubArguments);
        int iMo128759o0 = typeSystemContextM129631j.mo128759o0(typeConstructorMarkerMo128738e);
        if (iMo128737d0 != iMo128759o0 || iMo128737d0 != typeSystemContextM129631j.mo128746i(superType)) {
            return false;
        }
        for (int i14 = 0; i14 < iMo128759o0; i14++) {
            TypeArgumentMarker typeArgumentMarkerMo128747i0 = typeSystemContextM129631j.mo128747i0(superType, i14);
            if (!typeSystemContextM129631j.mo128758o(typeArgumentMarkerMo128747i0)) {
                KotlinTypeMarker kotlinTypeMarkerMo128723T = typeSystemContextM129631j.mo128723T(typeArgumentMarkerMo128747i0);
                TypeArgumentMarker typeArgumentMarkerMo128750k = typeSystemContextM129631j.mo128750k(capturedSubArguments, i14);
                typeSystemContextM129631j.mo128721R(typeArgumentMarkerMo128750k);
                TypeVariance typeVariance = TypeVariance.f164056g;
                KotlinTypeMarker kotlinTypeMarkerMo128723T2 = typeSystemContextM129631j.mo128723T(typeArgumentMarkerMo128750k);
                AbstractTypeChecker abstractTypeChecker = f163732a;
                TypeVariance typeVarianceM129433l = abstractTypeChecker.m129433l(typeSystemContextM129631j.mo128735c0(typeSystemContextM129631j.mo128729Z(typeConstructorMarkerMo128738e, i14)), typeSystemContextM129631j.mo128721R(typeArgumentMarkerMo128747i0));
                if (typeVarianceM129433l == null) {
                    return typeCheckerState2.m129634m();
                }
                if (typeVarianceM129433l != typeVariance || (!abstractTypeChecker.m129444z(typeSystemContextM129631j, kotlinTypeMarkerMo128723T2, kotlinTypeMarkerMo128723T, typeConstructorMarkerMo128738e) && !abstractTypeChecker.m129444z(typeSystemContextM129631j, kotlinTypeMarkerMo128723T, kotlinTypeMarkerMo128723T2, typeConstructorMarkerMo128738e))) {
                    if (typeCheckerState2.f163812g > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + kotlinTypeMarkerMo128723T2).toString());
                    }
                    typeCheckerState2.f163812g++;
                    int i15 = WhenMappings.f163734a[typeVarianceM129433l.ordinal()];
                    if (i15 == 1) {
                        zM129434m = abstractTypeChecker.m129434m(typeCheckerState2, kotlinTypeMarkerMo128723T2, kotlinTypeMarkerMo128723T);
                    } else if (i15 == 2) {
                        typeCheckerState2 = typeCheckerState;
                        zM129434m = m129424v(abstractTypeChecker, typeCheckerState2, kotlinTypeMarkerMo128723T2, kotlinTypeMarkerMo128723T, false, 8, null);
                    } else {
                        if (i15 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zM129434m = m129424v(abstractTypeChecker, typeCheckerState2, kotlinTypeMarkerMo128723T, kotlinTypeMarkerMo128723T2, false, 8, null);
                        typeCheckerState2 = typeCheckerState;
                    }
                    typeCheckerState2.f163812g--;
                    if (!zM129434m) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @JvmOverloads
    /* renamed from: t */
    public final boolean m129441t(@NotNull TypeCheckerState state, @NotNull KotlinTypeMarker subType, @NotNull KotlinTypeMarker superType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return m129424v(this, state, subType, superType, false, 8, null);
    }

    @JvmOverloads
    /* renamed from: u */
    public final boolean m129442u(@NotNull TypeCheckerState state, @NotNull KotlinTypeMarker subType, @NotNull KotlinTypeMarker superType, boolean z14) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (state.mo128782f(subType, superType)) {
            return m129432k(state, subType, superType, z14);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b9  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m129443w(kotlin.reflect.jvm.internal.impl.types.TypeCheckerState r18, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r19, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r20) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker.m129443w(kotlin.reflect.jvm.internal.impl.types.TypeCheckerState, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker):boolean");
    }

    /* renamed from: z */
    public final boolean m129444z(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, TypeConstructorMarker typeConstructorMarker) {
        TypeParameterMarker typeParameterMarkerMo128698C0;
        SimpleTypeMarker simpleTypeMarkerMo128730a = typeSystemContext.mo128730a(kotlinTypeMarker);
        if (simpleTypeMarkerMo128730a instanceof CapturedTypeMarker) {
            CapturedTypeMarker capturedTypeMarker = (CapturedTypeMarker) simpleTypeMarkerMo128730a;
            if (typeSystemContext.mo128703F(capturedTypeMarker) || !typeSystemContext.mo128758o(typeSystemContext.mo128716M(typeSystemContext.mo128745h0(capturedTypeMarker))) || typeSystemContext.mo128714L(capturedTypeMarker) != CaptureStatus.f164048d) {
                return false;
            }
            TypeConstructorMarker typeConstructorMarkerMo128707H = typeSystemContext.mo128707H(kotlinTypeMarker2);
            TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker = typeConstructorMarkerMo128707H instanceof TypeVariableTypeConstructorMarker ? (TypeVariableTypeConstructorMarker) typeConstructorMarkerMo128707H : null;
            if (typeVariableTypeConstructorMarker != null && (typeParameterMarkerMo128698C0 = typeSystemContext.mo128698C0(typeVariableTypeConstructorMarker)) != null && typeSystemContext.mo128726W(typeParameterMarkerMo128698C0, typeConstructorMarker)) {
                return true;
            }
        }
        return false;
    }
}
