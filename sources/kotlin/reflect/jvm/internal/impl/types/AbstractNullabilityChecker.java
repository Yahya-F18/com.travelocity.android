package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractTypeChecker.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class AbstractNullabilityChecker {

    /* renamed from: a */
    @NotNull
    public static final AbstractNullabilityChecker f163726a = new AbstractNullabilityChecker();

    private AbstractNullabilityChecker() {
    }

    /* renamed from: a */
    public final boolean m129407a(@NotNull TypeCheckerState typeCheckerState, @NotNull SimpleTypeMarker type, @NotNull TypeCheckerState.SupertypesPolicy supertypesPolicy) {
        Intrinsics.checkNotNullParameter(typeCheckerState, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(supertypesPolicy, "supertypesPolicy");
        TypeSystemContext typeSystemContextM129631j = typeCheckerState.m129631j();
        if ((typeSystemContextM129631j.mo128780z(type) && !typeSystemContextM129631j.mo128766s(type)) || typeSystemContextM129631j.mo128711J(type)) {
            return true;
        }
        typeCheckerState.m129632k();
        ArrayDeque<SimpleTypeMarker> arrayDequeM129629h = typeCheckerState.m129629h();
        Intrinsics.m123812g(arrayDequeM129629h);
        Set<SimpleTypeMarker> setM129630i = typeCheckerState.m129630i();
        Intrinsics.m123812g(setM129630i);
        arrayDequeM129629h.push(type);
        while (!arrayDequeM129629h.isEmpty()) {
            if (setM129630i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + CollectionsKt.m123302E0(setM129630i, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker simpleTypeMarkerPop = arrayDequeM129629h.pop();
            Intrinsics.m123812g(simpleTypeMarkerPop);
            if (setM129630i.add(simpleTypeMarkerPop)) {
                TypeCheckerState.SupertypesPolicy supertypesPolicy2 = typeSystemContextM129631j.mo128766s(simpleTypeMarkerPop) ? TypeCheckerState.SupertypesPolicy.None.f163823a : supertypesPolicy;
                if (Intrinsics.m123810e(supertypesPolicy2, TypeCheckerState.SupertypesPolicy.None.f163823a)) {
                    supertypesPolicy2 = null;
                }
                if (supertypesPolicy2 == null) {
                    continue;
                } else {
                    TypeSystemContext typeSystemContextM129631j2 = typeCheckerState.m129631j();
                    Iterator<KotlinTypeMarker> it = typeSystemContextM129631j2.mo128765r0(typeSystemContextM129631j2.mo128738e(simpleTypeMarkerPop)).iterator();
                    while (it.hasNext()) {
                        SimpleTypeMarker simpleTypeMarkerMo129642a = supertypesPolicy2.mo129642a(typeCheckerState, it.next());
                        if ((typeSystemContextM129631j.mo128780z(simpleTypeMarkerMo129642a) && !typeSystemContextM129631j.mo128766s(simpleTypeMarkerMo129642a)) || typeSystemContextM129631j.mo128711J(simpleTypeMarkerMo129642a)) {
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

    /* renamed from: b */
    public final boolean m129408b(@NotNull TypeCheckerState state, @NotNull SimpleTypeMarker start, @NotNull TypeConstructorMarker end) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        TypeSystemContext typeSystemContextM129631j = state.m129631j();
        if (f163726a.m129409c(state, start, end)) {
            return true;
        }
        state.m129632k();
        ArrayDeque<SimpleTypeMarker> arrayDequeM129629h = state.m129629h();
        Intrinsics.m123812g(arrayDequeM129629h);
        Set<SimpleTypeMarker> setM129630i = state.m129630i();
        Intrinsics.m123812g(setM129630i);
        arrayDequeM129629h.push(start);
        while (!arrayDequeM129629h.isEmpty()) {
            if (setM129630i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + start + ". Supertypes = " + CollectionsKt.m123302E0(setM129630i, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker simpleTypeMarkerPop = arrayDequeM129629h.pop();
            Intrinsics.m123812g(simpleTypeMarkerPop);
            if (setM129630i.add(simpleTypeMarkerPop)) {
                TypeCheckerState.SupertypesPolicy supertypesPolicy = typeSystemContextM129631j.mo128766s(simpleTypeMarkerPop) ? TypeCheckerState.SupertypesPolicy.None.f163823a : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f163822a;
                if (Intrinsics.m123810e(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.f163823a)) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy == null) {
                    continue;
                } else {
                    TypeSystemContext typeSystemContextM129631j2 = state.m129631j();
                    Iterator<KotlinTypeMarker> it = typeSystemContextM129631j2.mo128765r0(typeSystemContextM129631j2.mo128738e(simpleTypeMarkerPop)).iterator();
                    while (it.hasNext()) {
                        SimpleTypeMarker simpleTypeMarkerMo129642a = supertypesPolicy.mo129642a(state, it.next());
                        if (f163726a.m129409c(state, simpleTypeMarkerMo129642a, end)) {
                            state.m129627e();
                            return true;
                        }
                        arrayDequeM129629h.add(simpleTypeMarkerMo129642a);
                    }
                }
            }
        }
        state.m129627e();
        return false;
    }

    /* renamed from: c */
    public final boolean m129409c(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        TypeSystemContext typeSystemContextM129631j = typeCheckerState.m129631j();
        if (typeSystemContextM129631j.mo128696B0(simpleTypeMarker)) {
            return true;
        }
        if (typeSystemContextM129631j.mo128766s(simpleTypeMarker)) {
            return false;
        }
        if (typeCheckerState.m129635n() && typeSystemContextM129631j.mo128774w(simpleTypeMarker)) {
            return true;
        }
        return typeSystemContextM129631j.mo128710I0(typeSystemContextM129631j.mo128738e(simpleTypeMarker), typeConstructorMarker);
    }

    /* renamed from: d */
    public final boolean m129410d(@NotNull TypeCheckerState state, @NotNull SimpleTypeMarker subType, @NotNull SimpleTypeMarker superType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return m129411e(state, subType, superType);
    }

    /* renamed from: e */
    public final boolean m129411e(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        TypeSystemContext typeSystemContextM129631j = typeCheckerState.m129631j();
        if (AbstractTypeChecker.f163733b) {
            if (!typeSystemContextM129631j.mo128734c(simpleTypeMarker) && !typeSystemContextM129631j.mo128719P(typeSystemContextM129631j.mo128738e(simpleTypeMarker))) {
                typeCheckerState.m129633l(simpleTypeMarker);
            }
            if (!typeSystemContextM129631j.mo128734c(simpleTypeMarker2)) {
                typeCheckerState.m129633l(simpleTypeMarker2);
            }
        }
        if (typeSystemContextM129631j.mo128766s(simpleTypeMarker2) || typeSystemContextM129631j.mo128711J(simpleTypeMarker) || typeSystemContextM129631j.mo128733b0(simpleTypeMarker)) {
            return true;
        }
        if ((simpleTypeMarker instanceof CapturedTypeMarker) && typeSystemContextM129631j.mo128725V((CapturedTypeMarker) simpleTypeMarker)) {
            return true;
        }
        AbstractNullabilityChecker abstractNullabilityChecker = f163726a;
        if (abstractNullabilityChecker.m129407a(typeCheckerState, simpleTypeMarker, TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f163822a)) {
            return true;
        }
        if (typeSystemContextM129631j.mo128711J(simpleTypeMarker2) || abstractNullabilityChecker.m129407a(typeCheckerState, simpleTypeMarker2, TypeCheckerState.SupertypesPolicy.UpperIfFlexible.f163824a) || typeSystemContextM129631j.mo128780z(simpleTypeMarker)) {
            return false;
        }
        return abstractNullabilityChecker.m129408b(typeCheckerState, simpleTypeMarker, typeSystemContextM129631j.mo128738e(simpleTypeMarker2));
    }
}
