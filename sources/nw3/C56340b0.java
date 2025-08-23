package nw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import rw3.C66195b1;
import rw3.C66196b2;
import rw3.C66201c2;
import rw3.C66205d1;
import rw3.C66213f;
import rw3.C66264p0;
import rw3.C66266p2;
import rw3.C66274r0;
import uw3.AbstractC76757e;

/* compiled from: Serializers.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a!\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0006\u001a-\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u000e\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0018\u00010\f*\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0010*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aI\u0010\u0018\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00112\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\f2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00112\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001aI\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00112\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\f2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u0019\u001a3\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003\"\b\b\u0000\u0010\u0010*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Luw3/e;", "Lkotlin/reflect/KType;", "type", "Lnw3/d;", "", PhoneLaunchActivity.TAG, "(Luw3/e;Lkotlin/reflect/KType;)Lnw3/d;", "j", "", "failOnMissingTypeArgSerializer", "g", "(Luw3/e;Lkotlin/reflect/KType;Z)Lnw3/d;", "", "typeArguments", "k", "(Luw3/e;Ljava/util/List;Z)Ljava/util/List;", "T", "Lkotlin/reflect/KClass;", "i", "(Lkotlin/reflect/KClass;)Lnw3/d;", "serializers", "Lkotlin/Function0;", "Lkotlin/reflect/KClassifier;", "elementClassifierIfArray", "e", "(Lkotlin/reflect/KClass;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lnw3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/reflect/KClass;Ljava/util/List;)Lnw3/d;", "b", "shouldBeNullable", "d", "(Lnw3/d;Z)Lnw3/d;", "kotlinx-serialization-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/serialization/SerializersKt")
@SourceDebugExtension
/* renamed from: nw3.b0 */
/* loaded from: classes11.dex */
public final /* synthetic */ class C56340b0 {
    /* renamed from: b */
    public static final InterfaceC56343d<? extends Object> m175538b(KClass<Object> kClass, List<? extends InterfaceC56343d<Object>> list, Function0<? extends KClassifier> function0) {
        if (Intrinsics.m123810e(kClass, Reflection.m123839c(Collection.class)) || Intrinsics.m123810e(kClass, Reflection.m123839c(List.class)) || Intrinsics.m123810e(kClass, Reflection.m123839c(List.class)) || Intrinsics.m123810e(kClass, Reflection.m123839c(ArrayList.class))) {
            return new C66213f(list.get(0));
        }
        if (Intrinsics.m123810e(kClass, Reflection.m123839c(HashSet.class))) {
            return new C66274r0(list.get(0));
        }
        if (Intrinsics.m123810e(kClass, Reflection.m123839c(Set.class)) || Intrinsics.m123810e(kClass, Reflection.m123839c(Set.class)) || Intrinsics.m123810e(kClass, Reflection.m123839c(LinkedHashSet.class))) {
            return new C66205d1(list.get(0));
        }
        if (Intrinsics.m123810e(kClass, Reflection.m123839c(HashMap.class))) {
            return new C66264p0(list.get(0), list.get(1));
        }
        if (Intrinsics.m123810e(kClass, Reflection.m123839c(Map.class)) || Intrinsics.m123810e(kClass, Reflection.m123839c(Map.class)) || Intrinsics.m123810e(kClass, Reflection.m123839c(LinkedHashMap.class))) {
            return new C66195b1(list.get(0), list.get(1));
        }
        if (Intrinsics.m123810e(kClass, Reflection.m123839c(Map.Entry.class))) {
            return C58471a.m182797j(list.get(0), list.get(1));
        }
        if (Intrinsics.m123810e(kClass, Reflection.m123839c(Pair.class))) {
            return C58471a.m182800m(list.get(0), list.get(1));
        }
        if (Intrinsics.m123810e(kClass, Reflection.m123839c(Triple.class))) {
            return C58471a.m182803p(list.get(0), list.get(1), list.get(2));
        }
        if (!C66196b2.m207621o(kClass)) {
            return null;
        }
        KClassifier kClassifierInvoke = function0.invoke();
        Intrinsics.m123813h(kClassifierInvoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return C58471a.m182788a((KClass) kClassifierInvoke, list.get(0));
    }

    /* renamed from: c */
    public static final InterfaceC56343d<? extends Object> m175539c(KClass<Object> kClass, List<? extends InterfaceC56343d<Object>> list) {
        InterfaceC56343d[] interfaceC56343dArr = (InterfaceC56343d[]) list.toArray(new InterfaceC56343d[0]);
        return C66196b2.m207610d(kClass, (InterfaceC56343d[]) Arrays.copyOf(interfaceC56343dArr, interfaceC56343dArr.length));
    }

    /* renamed from: d */
    public static final <T> InterfaceC56343d<T> m175540d(InterfaceC56343d<T> interfaceC56343d, boolean z14) {
        if (z14) {
            return C58471a.m182808u(interfaceC56343d);
        }
        Intrinsics.m123813h(interfaceC56343d, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return interfaceC56343d;
    }

    /* renamed from: e */
    public static final InterfaceC56343d<? extends Object> m175541e(@NotNull KClass<Object> kClass, @NotNull List<? extends InterfaceC56343d<Object>> serializers, @NotNull Function0<? extends KClassifier> elementClassifierIfArray) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        Intrinsics.checkNotNullParameter(elementClassifierIfArray, "elementClassifierIfArray");
        InterfaceC56343d<? extends Object> interfaceC56343dM175538b = m175538b(kClass, serializers, elementClassifierIfArray);
        return interfaceC56343dM175538b == null ? m175539c(kClass, serializers) : interfaceC56343dM175538b;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC56343d<Object> m175542f(@NotNull AbstractC76757e abstractC76757e, @NotNull KType type) {
        Intrinsics.checkNotNullParameter(abstractC76757e, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC56343d<Object> interfaceC56343dM175543g = m175543g(abstractC76757e, type, true);
        if (interfaceC56343dM175543g != null) {
            return interfaceC56343dM175543g;
        }
        C66196b2.m207622p(C66201c2.m207650c(type));
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final nw3.InterfaceC56343d<java.lang.Object> m175543g(uw3.AbstractC76757e r6, kotlin.reflect.KType r7, boolean r8) {
        /*
            kotlin.reflect.KClass r0 = rw3.C66201c2.m207650c(r7)
            boolean r1 = r7.mo123902n()
            java.util.List r7 = r7.getArguments()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.C41064g.m123540y(r7, r3)
            r2.<init>(r3)
            java.util.Iterator r7 = r7.iterator()
        L1d:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L31
            java.lang.Object r3 = r7.next()
            kotlin.reflect.KTypeProjection r3 = (kotlin.reflect.KTypeProjection) r3
            kotlin.reflect.KType r3 = rw3.C66201c2.m207654g(r3)
            r2.add(r3)
            goto L1d
        L31:
            boolean r7 = r2.isEmpty()
            r3 = 2
            r4 = 0
            if (r7 == 0) goto L4c
            boolean r7 = rw3.C66196b2.m207618l(r0)
            if (r7 == 0) goto L47
            nw3.d r7 = uw3.AbstractC76757e.m240490c(r6, r0, r4, r3, r4)
            if (r7 == 0) goto L47
        L45:
            r7 = r4
            goto L60
        L47:
            nw3.d r7 = nw3.C56363x.m175578m(r0, r1)
            goto L60
        L4c:
            boolean r7 = r6.getHasInterfaceContextualSerializers()
            if (r7 == 0) goto L53
            goto L45
        L53:
            java.lang.Object r7 = nw3.C56363x.m175579n(r0, r2, r1)
            boolean r5 = kotlin.Result.m122979g(r7)
            if (r5 == 0) goto L5e
            r7 = r4
        L5e:
            nw3.d r7 = (nw3.InterfaceC56343d) r7
        L60:
            if (r7 == 0) goto L63
            return r7
        L63:
            boolean r7 = r2.isEmpty()
            if (r7 == 0) goto L84
            nw3.d r7 = nw3.C56364y.m175583d(r0)
            if (r7 != 0) goto La9
            nw3.d r7 = uw3.AbstractC76757e.m240490c(r6, r0, r4, r3, r4)
            if (r7 != 0) goto La9
            boolean r6 = rw3.C66196b2.m207618l(r0)
            if (r6 == 0) goto L82
            nw3.h r6 = new nw3.h
            r6.<init>(r0)
        L80:
            r7 = r6
            goto La9
        L82:
            r7 = r4
            goto La9
        L84:
            java.util.List r7 = nw3.C56364y.m175586g(r6, r2, r8)
            if (r7 != 0) goto L8b
            return r4
        L8b:
            nw3.a0 r8 = new nw3.a0
            r8.<init>()
            nw3.d r8 = nw3.C56364y.m175580a(r0, r7, r8)
            if (r8 != 0) goto La8
            nw3.d r7 = r6.mo240486b(r0, r7)
            if (r7 != 0) goto La9
            boolean r6 = rw3.C66196b2.m207618l(r0)
            if (r6 == 0) goto L82
            nw3.h r6 = new nw3.h
            r6.<init>(r0)
            goto L80
        La8:
            r7 = r8
        La9:
            if (r7 == 0) goto Lb0
            nw3.d r6 = m175540d(r7, r1)
            return r6
        Lb0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: nw3.C56340b0.m175543g(uw3.e, kotlin.reflect.KType, boolean):nw3.d");
    }

    /* renamed from: h */
    public static final KClassifier m175544h(List list) {
        return ((KType) list.get(0)).mo123898g();
    }

    /* renamed from: i */
    public static final <T> InterfaceC56343d<T> m175545i(@NotNull KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        InterfaceC56343d<T> interfaceC56343dM207608b = C66196b2.m207608b(kClass);
        return interfaceC56343dM207608b == null ? C66266p2.m207818b(kClass) : interfaceC56343dM207608b;
    }

    /* renamed from: j */
    public static final InterfaceC56343d<Object> m175546j(@NotNull AbstractC76757e abstractC76757e, @NotNull KType type) {
        Intrinsics.checkNotNullParameter(abstractC76757e, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        return m175543g(abstractC76757e, type, false);
    }

    /* renamed from: k */
    public static final List<InterfaceC56343d<Object>> m175547k(@NotNull AbstractC76757e abstractC76757e, @NotNull List<? extends KType> typeArguments, boolean z14) {
        Intrinsics.checkNotNullParameter(abstractC76757e, "<this>");
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        if (z14) {
            List<? extends KType> list = typeArguments;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C56364y.m175582c(abstractC76757e, (KType) it.next()));
            }
            return arrayList;
        }
        List<? extends KType> list2 = typeArguments;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            InterfaceC56343d<Object> interfaceC56343dM175585f = C56364y.m175585f(abstractC76757e, (KType) it4.next());
            if (interfaceC56343dM175585f == null) {
                return null;
            }
            arrayList2.add(interfaceC56343dM175585f);
        }
        return arrayList2;
    }
}
