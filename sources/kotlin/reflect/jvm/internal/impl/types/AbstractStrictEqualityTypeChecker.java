package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractStrictEqualityTypeChecker.kt */
/* loaded from: classes11.dex */
public final class AbstractStrictEqualityTypeChecker {

    /* renamed from: a */
    @NotNull
    public static final AbstractStrictEqualityTypeChecker f163727a = new AbstractStrictEqualityTypeChecker();

    private AbstractStrictEqualityTypeChecker() {
    }

    /* renamed from: a */
    public final boolean m129412a(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        if (typeSystemContext.mo128746i(simpleTypeMarker) == typeSystemContext.mo128746i(simpleTypeMarker2) && typeSystemContext.mo128766s(simpleTypeMarker) == typeSystemContext.mo128766s(simpleTypeMarker2)) {
            if ((typeSystemContext.mo128704F0(simpleTypeMarker) == null) == (typeSystemContext.mo128704F0(simpleTypeMarker2) == null) && typeSystemContext.mo128710I0(typeSystemContext.mo128738e(simpleTypeMarker), typeSystemContext.mo128738e(simpleTypeMarker2))) {
                if (typeSystemContext.mo128778y(simpleTypeMarker, simpleTypeMarker2)) {
                    return true;
                }
                int iMo128746i = typeSystemContext.mo128746i(simpleTypeMarker);
                for (int i14 = 0; i14 < iMo128746i; i14++) {
                    TypeArgumentMarker typeArgumentMarkerMo128747i0 = typeSystemContext.mo128747i0(simpleTypeMarker, i14);
                    TypeArgumentMarker typeArgumentMarkerMo128747i02 = typeSystemContext.mo128747i0(simpleTypeMarker2, i14);
                    if (typeSystemContext.mo128758o(typeArgumentMarkerMo128747i0) != typeSystemContext.mo128758o(typeArgumentMarkerMo128747i02)) {
                        return false;
                    }
                    if (!typeSystemContext.mo128758o(typeArgumentMarkerMo128747i0) && (typeSystemContext.mo128721R(typeArgumentMarkerMo128747i0) != typeSystemContext.mo128721R(typeArgumentMarkerMo128747i02) || !m129414c(typeSystemContext, typeSystemContext.mo128723T(typeArgumentMarkerMo128747i0), typeSystemContext.mo128723T(typeArgumentMarkerMo128747i02)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m129413b(@NotNull TypeSystemContext context, @NotNull KotlinTypeMarker a14, @NotNull KotlinTypeMarker b14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        return m129414c(context, a14, b14);
    }

    /* renamed from: c */
    public final boolean m129414c(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        if (kotlinTypeMarker == kotlinTypeMarker2) {
            return true;
        }
        SimpleTypeMarker simpleTypeMarkerMo128730a = typeSystemContext.mo128730a(kotlinTypeMarker);
        SimpleTypeMarker simpleTypeMarkerMo128730a2 = typeSystemContext.mo128730a(kotlinTypeMarker2);
        if (simpleTypeMarkerMo128730a != null && simpleTypeMarkerMo128730a2 != null) {
            return m129412a(typeSystemContext, simpleTypeMarkerMo128730a, simpleTypeMarkerMo128730a2);
        }
        FlexibleTypeMarker flexibleTypeMarkerMo128712K = typeSystemContext.mo128712K(kotlinTypeMarker);
        FlexibleTypeMarker flexibleTypeMarkerMo128712K2 = typeSystemContext.mo128712K(kotlinTypeMarker2);
        return flexibleTypeMarkerMo128712K != null && flexibleTypeMarkerMo128712K2 != null && m129412a(typeSystemContext, typeSystemContext.mo128736d(flexibleTypeMarkerMo128712K), typeSystemContext.mo128736d(flexibleTypeMarkerMo128712K2)) && m129412a(typeSystemContext, typeSystemContext.mo128742g(flexibleTypeMarkerMo128712K), typeSystemContext.mo128742g(flexibleTypeMarkerMo128712K2));
    }
}
