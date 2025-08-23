package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.jvm.internal.impl.util.ArrayMap;
import kotlin.reflect.jvm.internal.impl.util.AttributeArrayOwner;
import kotlin.reflect.jvm.internal.impl.util.TypeRegistry;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAttributes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeAttributes extends AttributeArrayOwner<TypeAttribute<?>, TypeAttribute<?>> implements Iterable<TypeAttribute<?>>, KMappedMarker {

    /* renamed from: e */
    @NotNull
    public static final Companion f163804e = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final TypeAttributes f163805f = new TypeAttributes((List<? extends TypeAttribute<?>>) C41063f.m123527n());

    /* compiled from: TypeAttributes.kt */
    @SourceDebugExtension
    public static final class Companion extends TypeRegistry<TypeAttribute<?>, TypeAttribute<?>> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.TypeRegistry
        /* renamed from: b */
        public int mo129616b(@NotNull ConcurrentHashMap<String, Integer> concurrentHashMap, @NotNull String key, @NotNull Function1<? super String, Integer> compute) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(compute, "compute");
            Integer num = concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = concurrentHashMap.get(key);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        Integer numInvoke = compute.invoke(key);
                        concurrentHashMap.putIfAbsent(key, Integer.valueOf(numInvoke.intValue()));
                        iIntValue = numInvoke.intValue();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return iIntValue;
        }

        @NotNull
        /* renamed from: i */
        public final TypeAttributes m129617i(@NotNull List<? extends TypeAttribute<?>> attributes) {
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            return attributes.isEmpty() ? m129618j() : new TypeAttributes(attributes, null);
        }

        @NotNull
        /* renamed from: j */
        public final TypeAttributes m129618j() {
            return TypeAttributes.f163805f;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TypeAttributes(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<? extends TypeAttribute<?>>) list);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    @NotNull
    /* renamed from: j */
    public TypeRegistry<TypeAttribute<?>, TypeAttribute<?>> mo129609j() {
        return f163804e;
    }

    @NotNull
    /* renamed from: p */
    public final TypeAttributes m129610p(@NotNull TypeAttributes other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f163804e.m130014g().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TypeAttribute<?> typeAttribute = mo129969b().get(iIntValue);
            TypeAttribute<?> typeAttribute2 = other.mo129969b().get(iIntValue);
            CollectionsKt.m130023a(arrayList, typeAttribute == null ? typeAttribute2 != null ? typeAttribute2.mo129472a(typeAttribute) : null : typeAttribute.mo129472a(typeAttribute2));
        }
        return f163804e.m129617i(arrayList);
    }

    /* renamed from: q */
    public final boolean m129611q(@NotNull TypeAttribute<?> attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        return mo129969b().get(f163804e.m130013e(attribute.mo129473b())) != null;
    }

    @NotNull
    /* renamed from: s */
    public final TypeAttributes m129612s(@NotNull TypeAttributes other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f163804e.m130014g().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TypeAttribute<?> typeAttribute = mo129969b().get(iIntValue);
            TypeAttribute<?> typeAttribute2 = other.mo129969b().get(iIntValue);
            CollectionsKt.m130023a(arrayList, typeAttribute == null ? typeAttribute2 != null ? typeAttribute2.mo129474c(typeAttribute) : null : typeAttribute.mo129474c(typeAttribute2));
        }
        return f163804e.m129617i(arrayList);
    }

    @NotNull
    /* renamed from: t */
    public final TypeAttributes m129613t(@NotNull TypeAttribute<?> attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (m129611q(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new TypeAttributes(attribute);
        }
        return f163804e.m129617i(kotlin.collections.CollectionsKt.m123320W0(kotlin.collections.CollectionsKt.m123352q1(this), attribute));
    }

    @NotNull
    /* renamed from: u */
    public final TypeAttributes m129614u(@NotNull TypeAttribute<?> attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (!isEmpty()) {
            ArrayMap<TypeAttribute<?>> arrayMapMo129969b = mo129969b();
            ArrayList arrayList = new ArrayList();
            for (TypeAttribute<?> typeAttribute : arrayMapMo129969b) {
                if (!Intrinsics.m123810e(typeAttribute, attribute)) {
                    arrayList.add(typeAttribute);
                }
            }
            if (arrayList.size() != mo129969b().mo129975b()) {
                return f163804e.m129617i(arrayList);
            }
        }
        return this;
    }

    public TypeAttributes(List<? extends TypeAttribute<?>> list) {
        for (TypeAttribute<?> typeAttribute : list) {
            m129971n(typeAttribute.mo129473b(), typeAttribute);
        }
    }

    public TypeAttributes(TypeAttribute<?> typeAttribute) {
        this((List<? extends TypeAttribute<?>>) C41062e.m123518e(typeAttribute));
    }
}
