package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeSubstitution.kt */
/* loaded from: classes11.dex */
public abstract class TypeConstructorSubstitution extends TypeSubstitution {

    /* renamed from: c */
    @NotNull
    public static final Companion f163825c = new Companion(null);

    /* compiled from: TypeSubstitution.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: e */
        public static /* synthetic */ TypeConstructorSubstitution m129646e(Companion companion, Map map, boolean z14, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return companion.m129650d(map, z14);
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final TypeSubstitution m129647a(@NotNull KotlinType kotlinType) {
            Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
            return m129648b(kotlinType.mo128792M0(), kotlinType.mo128790K0());
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final TypeSubstitution m129648b(@NotNull TypeConstructor typeConstructor, @NotNull List<? extends TypeProjection> arguments) {
            Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) CollectionsKt.m123306I0(parameters);
            if (typeParameterDescriptor == null || !typeParameterDescriptor.mo124971F()) {
                return new IndexedParametersSubstitution(parameters, arguments);
            }
            List<TypeParameterDescriptor> parameters2 = typeConstructor.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
            List<TypeParameterDescriptor> list = parameters2;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TypeParameterDescriptor) it.next()).mo124665o());
            }
            return m129646e(this, C41077t.m123602v(CollectionsKt.m123299B1(arrayList, arguments)), false, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        /* renamed from: c */
        public final TypeConstructorSubstitution m129649c(@NotNull Map<TypeConstructor, ? extends TypeProjection> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            return m129646e(this, map, false, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        /* renamed from: d */
        public final TypeConstructorSubstitution m129650d(@NotNull final Map<TypeConstructor, ? extends TypeProjection> map, final boolean z14) {
            Intrinsics.checkNotNullParameter(map, "map");
            return new TypeConstructorSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution$Companion$createByConstructorsMap$1
                @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                /* renamed from: a */
                public boolean mo129490a() {
                    return z14;
                }

                @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                /* renamed from: f */
                public boolean mo126055f() {
                    return map.isEmpty();
                }

                @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution
                /* renamed from: k */
                public TypeProjection mo129582k(TypeConstructor key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return map.get(key);
                }
            };
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: i */
    public static final TypeSubstitution m129644i(@NotNull TypeConstructor typeConstructor, @NotNull List<? extends TypeProjection> list) {
        return f163825c.m129648b(typeConstructor, list);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    /* renamed from: j */
    public static final TypeConstructorSubstitution m129645j(@NotNull Map<TypeConstructor, ? extends TypeProjection> map) {
        return f163825c.m129649c(map);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* renamed from: e */
    public TypeProjection mo126054e(@NotNull KotlinType key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return mo129582k(key.mo128792M0());
    }

    /* renamed from: k */
    public abstract TypeProjection mo129582k(@NotNull TypeConstructor typeConstructor);
}
