package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

/* compiled from: protoTypeTableUtil.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ProtoTypeTableUtilKt {
    /* renamed from: a */
    public static final ProtoBuf.Type m127613a(@NotNull ProtoBuf.Type type, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (type.m127273f0()) {
            return type.m127256N();
        }
        if (type.m127274g0()) {
            return typeTable.m127633a(type.m127257O());
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final List<ProtoBuf.Type> m127614b(@NotNull ProtoBuf.Class r24, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(r24, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf.Type> listM126712t0 = r24.m126712t0();
        if (listM126712t0.isEmpty()) {
            listM126712t0 = null;
        }
        if (listM126712t0 == null) {
            List<Integer> listM126711s0 = r24.m126711s0();
            Intrinsics.checkNotNullExpressionValue(listM126711s0, "getContextReceiverTypeIdList(...)");
            List<Integer> list = listM126711s0;
            listM126712t0 = new ArrayList<>(C41064g.m123540y(list, 10));
            for (Integer num : list) {
                Intrinsics.m123812g(num);
                listM126712t0.add(typeTable.m127633a(num.intValue()));
            }
        }
        return listM126712t0;
    }

    @NotNull
    /* renamed from: c */
    public static final List<ProtoBuf.Type> m127615c(@NotNull ProtoBuf.Function function, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(function, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf.Type> listM126947U = function.m126947U();
        if (listM126947U.isEmpty()) {
            listM126947U = null;
        }
        if (listM126947U == null) {
            List<Integer> listM126946T = function.m126946T();
            Intrinsics.checkNotNullExpressionValue(listM126946T, "getContextReceiverTypeIdList(...)");
            List<Integer> list = listM126946T;
            listM126947U = new ArrayList<>(C41064g.m123540y(list, 10));
            for (Integer num : list) {
                Intrinsics.m123812g(num);
                listM126947U.add(typeTable.m127633a(num.intValue()));
            }
        }
        return listM126947U;
    }

    @NotNull
    /* renamed from: d */
    public static final List<ProtoBuf.Type> m127616d(@NotNull ProtoBuf.Property property, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf.Type> listM127111T = property.m127111T();
        if (listM127111T.isEmpty()) {
            listM127111T = null;
        }
        if (listM127111T == null) {
            List<Integer> listM127110S = property.m127110S();
            Intrinsics.checkNotNullExpressionValue(listM127110S, "getContextReceiverTypeIdList(...)");
            List<Integer> list = listM127110S;
            listM127111T = new ArrayList<>(C41064g.m123540y(list, 10));
            for (Integer num : list) {
                Intrinsics.m123812g(num);
                listM127111T.add(typeTable.m127633a(num.intValue()));
            }
        }
        return listM127111T;
    }

    @NotNull
    /* renamed from: e */
    public static final ProtoBuf.Type m127617e(@NotNull ProtoBuf.TypeAlias typeAlias, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(typeAlias, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (typeAlias.m127375Z()) {
            ProtoBuf.Type typeM127365P = typeAlias.m127365P();
            Intrinsics.checkNotNullExpressionValue(typeM127365P, "getExpandedType(...)");
            return typeM127365P;
        }
        if (typeAlias.m127376a0()) {
            return typeTable.m127633a(typeAlias.m127366Q());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
    }

    /* renamed from: f */
    public static final ProtoBuf.Type m127618f(@NotNull ProtoBuf.Type type, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (type.m127278k0()) {
            return type.m127265X();
        }
        if (type.m127279l0()) {
            return typeTable.m127633a(type.m127266Y());
        }
        return null;
    }

    /* renamed from: g */
    public static final boolean m127619g(@NotNull ProtoBuf.Function function) {
        Intrinsics.checkNotNullParameter(function, "<this>");
        return function.m126969r0() || function.m126970s0();
    }

    /* renamed from: h */
    public static final boolean m127620h(@NotNull ProtoBuf.Property property) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        return property.m127131o0() || property.m127132p0();
    }

    /* renamed from: i */
    public static final ProtoBuf.Type m127621i(@NotNull ProtoBuf.Class r14, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (r14.m126700k1()) {
            return r14.m126669F0();
        }
        if (r14.m126701l1()) {
            return typeTable.m127633a(r14.m126670G0());
        }
        return null;
    }

    /* renamed from: j */
    public static final ProtoBuf.Type m127622j(@NotNull ProtoBuf.Type type, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (type.m127281n0()) {
            return type.m127268a0();
        }
        if (type.m127282o0()) {
            return typeTable.m127633a(type.m127269b0());
        }
        return null;
    }

    /* renamed from: k */
    public static final ProtoBuf.Type m127623k(@NotNull ProtoBuf.Function function, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(function, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (function.m126969r0()) {
            return function.m126953b0();
        }
        if (function.m126970s0()) {
            return typeTable.m127633a(function.m126954c0());
        }
        return null;
    }

    /* renamed from: l */
    public static final ProtoBuf.Type m127624l(@NotNull ProtoBuf.Property property, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (property.m127131o0()) {
            return property.m127117a0();
        }
        if (property.m127132p0()) {
            return typeTable.m127633a(property.m127118b0());
        }
        return null;
    }

    @NotNull
    /* renamed from: m */
    public static final ProtoBuf.Type m127625m(@NotNull ProtoBuf.Function function, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(function, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (function.m126971t0()) {
            ProtoBuf.Type typeM126955d0 = function.m126955d0();
            Intrinsics.checkNotNullExpressionValue(typeM126955d0, "getReturnType(...)");
            return typeM126955d0;
        }
        if (function.m126972u0()) {
            return typeTable.m127633a(function.m126956e0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    @NotNull
    /* renamed from: n */
    public static final ProtoBuf.Type m127626n(@NotNull ProtoBuf.Property property, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (property.m127133q0()) {
            ProtoBuf.Type typeM127119c0 = property.m127119c0();
            Intrinsics.checkNotNullExpressionValue(typeM127119c0, "getReturnType(...)");
            return typeM127119c0;
        }
        if (property.m127134r0()) {
            return typeTable.m127633a(property.m127120d0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    @NotNull
    /* renamed from: o */
    public static final List<ProtoBuf.Type> m127627o(@NotNull ProtoBuf.Class r24, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(r24, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf.Type> listM126686W0 = r24.m126686W0();
        if (listM126686W0.isEmpty()) {
            listM126686W0 = null;
        }
        if (listM126686W0 == null) {
            List<Integer> listM126685V0 = r24.m126685V0();
            Intrinsics.checkNotNullExpressionValue(listM126685V0, "getSupertypeIdList(...)");
            List<Integer> list = listM126685V0;
            listM126686W0 = new ArrayList<>(C41064g.m123540y(list, 10));
            for (Integer num : list) {
                Intrinsics.m123812g(num);
                listM126686W0.add(typeTable.m127633a(num.intValue()));
            }
        }
        return listM126686W0;
    }

    /* renamed from: p */
    public static final ProtoBuf.Type m127628p(@NotNull ProtoBuf.Type.Argument argument, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(argument, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (argument.m127303x()) {
            return argument.m127300u();
        }
        if (argument.m127304y()) {
            return typeTable.m127633a(argument.m127301v());
        }
        return null;
    }

    @NotNull
    /* renamed from: q */
    public static final ProtoBuf.Type m127629q(@NotNull ProtoBuf.ValueParameter valueParameter, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(valueParameter, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (valueParameter.m127495O()) {
            ProtoBuf.Type typeM127489I = valueParameter.m127489I();
            Intrinsics.checkNotNullExpressionValue(typeM127489I, "getType(...)");
            return typeM127489I;
        }
        if (valueParameter.m127496P()) {
            return typeTable.m127633a(valueParameter.m127490J());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    @NotNull
    /* renamed from: r */
    public static final ProtoBuf.Type m127630r(@NotNull ProtoBuf.TypeAlias typeAlias, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(typeAlias, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (typeAlias.m127379d0()) {
            ProtoBuf.Type typeM127372W = typeAlias.m127372W();
            Intrinsics.checkNotNullExpressionValue(typeM127372W, "getUnderlyingType(...)");
            return typeM127372W;
        }
        if (typeAlias.m127380e0()) {
            return typeTable.m127633a(typeAlias.m127373X());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
    }

    @NotNull
    /* renamed from: s */
    public static final List<ProtoBuf.Type> m127631s(@NotNull ProtoBuf.TypeParameter typeParameter, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(typeParameter, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf.Type> listM127422O = typeParameter.m127422O();
        if (listM127422O.isEmpty()) {
            listM127422O = null;
        }
        if (listM127422O == null) {
            List<Integer> listM127421N = typeParameter.m127421N();
            Intrinsics.checkNotNullExpressionValue(listM127421N, "getUpperBoundIdList(...)");
            List<Integer> list = listM127421N;
            listM127422O = new ArrayList<>(C41064g.m123540y(list, 10));
            for (Integer num : list) {
                Intrinsics.m123812g(num);
                listM127422O.add(typeTable.m127633a(num.intValue()));
            }
        }
        return listM127422O;
    }

    /* renamed from: t */
    public static final ProtoBuf.Type m127632t(@NotNull ProtoBuf.ValueParameter valueParameter, @NotNull TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(valueParameter, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (valueParameter.m127497Q()) {
            return valueParameter.m127491K();
        }
        if (valueParameter.m127498R()) {
            return typeTable.m127633a(valueParameter.m127492L());
        }
        return null;
    }
}
