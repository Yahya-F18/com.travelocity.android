package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpecialGenericSignatures.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public class SpecialGenericSignatures {

    /* renamed from: a */
    @NotNull
    public static final Companion f161631a = new Companion(null);

    /* renamed from: b */
    @NotNull
    public static final List<Companion.NameAndSignature> f161632b;

    /* renamed from: c */
    @NotNull
    public static final List<String> f161633c;

    /* renamed from: d */
    @NotNull
    public static final List<String> f161634d;

    /* renamed from: e */
    @NotNull
    public static final Map<Companion.NameAndSignature, TypeSafeBarrierDescription> f161635e;

    /* renamed from: f */
    @NotNull
    public static final Map<String, TypeSafeBarrierDescription> f161636f;

    /* renamed from: g */
    @NotNull
    public static final Set<Name> f161637g;

    /* renamed from: h */
    @NotNull
    public static final Set<String> f161638h;

    /* renamed from: i */
    @NotNull
    public static final Companion.NameAndSignature f161639i;

    /* renamed from: j */
    @NotNull
    public static final Map<Companion.NameAndSignature, Name> f161640j;

    /* renamed from: k */
    @NotNull
    public static final Map<String, Name> f161641k;

    /* renamed from: l */
    @NotNull
    public static final Set<String> f161642l;

    /* renamed from: m */
    @NotNull
    public static final Set<Name> f161643m;

    /* renamed from: n */
    @NotNull
    public static final Map<Name, Name> f161644n;

    /* compiled from: SpecialGenericSignatures.kt */
    public static final class Companion {

        /* compiled from: SpecialGenericSignatures.kt */
        public static final class NameAndSignature {

            /* renamed from: a */
            @NotNull
            public final String f161645a;

            /* renamed from: b */
            @NotNull
            public final Name f161646b;

            /* renamed from: c */
            @NotNull
            public final String f161647c;

            /* renamed from: d */
            @NotNull
            public final String f161648d;

            /* renamed from: e */
            @NotNull
            public final String f161649e;

            public NameAndSignature(@NotNull String classInternalName, @NotNull Name name, @NotNull String parameters, @NotNull String returnType) {
                Intrinsics.checkNotNullParameter(classInternalName, "classInternalName");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                Intrinsics.checkNotNullParameter(returnType, "returnType");
                this.f161645a = classInternalName;
                this.f161646b = name;
                this.f161647c = parameters;
                this.f161648d = returnType;
                this.f161649e = SignatureBuildingComponents.f162030a.m126435l(classInternalName, name + '(' + parameters + ')' + returnType);
            }

            /* renamed from: b */
            public static /* synthetic */ NameAndSignature m125664b(NameAndSignature nameAndSignature, String str, Name name, String str2, String str3, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    str = nameAndSignature.f161645a;
                }
                if ((i14 & 2) != 0) {
                    name = nameAndSignature.f161646b;
                }
                if ((i14 & 4) != 0) {
                    str2 = nameAndSignature.f161647c;
                }
                if ((i14 & 8) != 0) {
                    str3 = nameAndSignature.f161648d;
                }
                return nameAndSignature.m125665a(str, name, str2, str3);
            }

            @NotNull
            /* renamed from: a */
            public final NameAndSignature m125665a(@NotNull String classInternalName, @NotNull Name name, @NotNull String parameters, @NotNull String returnType) {
                Intrinsics.checkNotNullParameter(classInternalName, "classInternalName");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                Intrinsics.checkNotNullParameter(returnType, "returnType");
                return new NameAndSignature(classInternalName, name, parameters, returnType);
            }

            @NotNull
            /* renamed from: c */
            public final Name m125666c() {
                return this.f161646b;
            }

            @NotNull
            /* renamed from: d */
            public final String m125667d() {
                return this.f161649e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof NameAndSignature)) {
                    return false;
                }
                NameAndSignature nameAndSignature = (NameAndSignature) obj;
                return Intrinsics.m123810e(this.f161645a, nameAndSignature.f161645a) && Intrinsics.m123810e(this.f161646b, nameAndSignature.f161646b) && Intrinsics.m123810e(this.f161647c, nameAndSignature.f161647c) && Intrinsics.m123810e(this.f161648d, nameAndSignature.f161648d);
            }

            public int hashCode() {
                return (((((this.f161645a.hashCode() * 31) + this.f161646b.hashCode()) * 31) + this.f161647c.hashCode()) * 31) + this.f161648d.hashCode();
            }

            @NotNull
            public String toString() {
                return "NameAndSignature(classInternalName=" + this.f161645a + ", name=" + this.f161646b + ", parameters=" + this.f161647c + ", returnType=" + this.f161648d + ')';
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final Name m125652b(@NotNull Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return m125656f().get(name);
        }

        @NotNull
        /* renamed from: c */
        public final List<String> m125653c() {
            return SpecialGenericSignatures.f161633c;
        }

        @NotNull
        /* renamed from: d */
        public final Set<Name> m125654d() {
            return SpecialGenericSignatures.f161637g;
        }

        @NotNull
        /* renamed from: e */
        public final Set<String> m125655e() {
            return SpecialGenericSignatures.f161638h;
        }

        @NotNull
        /* renamed from: f */
        public final Map<Name, Name> m125656f() {
            return SpecialGenericSignatures.f161644n;
        }

        @NotNull
        /* renamed from: g */
        public final Set<Name> m125657g() {
            return SpecialGenericSignatures.f161643m;
        }

        @NotNull
        /* renamed from: h */
        public final NameAndSignature m125658h() {
            return SpecialGenericSignatures.f161639i;
        }

        @NotNull
        /* renamed from: i */
        public final Map<String, TypeSafeBarrierDescription> m125659i() {
            return SpecialGenericSignatures.f161636f;
        }

        @NotNull
        /* renamed from: j */
        public final Map<String, Name> m125660j() {
            return SpecialGenericSignatures.f161641k;
        }

        /* renamed from: k */
        public final boolean m125661k(@NotNull Name name) {
            Intrinsics.checkNotNullParameter(name, "<this>");
            return m125657g().contains(name);
        }

        @NotNull
        /* renamed from: l */
        public final SpecialSignatureInfo m125662l(@NotNull String builtinSignature) {
            Intrinsics.checkNotNullParameter(builtinSignature, "builtinSignature");
            return m125653c().contains(builtinSignature) ? SpecialSignatureInfo.f161650f : ((TypeSafeBarrierDescription) C41077t.m123591k(m125659i(), builtinSignature)) == TypeSafeBarrierDescription.f161657e ? SpecialSignatureInfo.f161652h : SpecialSignatureInfo.f161651g;
        }

        /* renamed from: m */
        public final NameAndSignature m125663m(String str, String str2, String str3, String str4) {
            Name nameM127885m = Name.m127885m(str2);
            Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
            return new NameAndSignature(str, nameM127885m, str3, str4);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SpecialGenericSignatures.kt */
    public static final class SpecialSignatureInfo {

        /* renamed from: f */
        public static final SpecialSignatureInfo f161650f = new SpecialSignatureInfo("ONE_COLLECTION_PARAMETER", 0, "Ljava/util/Collection<+Ljava/lang/Object;>;", false);

        /* renamed from: g */
        public static final SpecialSignatureInfo f161651g = new SpecialSignatureInfo("OBJECT_PARAMETER_NON_GENERIC", 1, null, true);

        /* renamed from: h */
        public static final SpecialSignatureInfo f161652h = new SpecialSignatureInfo("OBJECT_PARAMETER_GENERIC", 2, "Ljava/lang/Object;", true);

        /* renamed from: i */
        public static final /* synthetic */ SpecialSignatureInfo[] f161653i;

        /* renamed from: j */
        public static final /* synthetic */ EnumEntries f161654j;

        /* renamed from: d */
        public final String f161655d;

        /* renamed from: e */
        public final boolean f161656e;

        static {
            SpecialSignatureInfo[] specialSignatureInfoArrM125668a = m125668a();
            f161653i = specialSignatureInfoArrM125668a;
            f161654j = EnumEntriesKt.m123683a(specialSignatureInfoArrM125668a);
        }

        public SpecialSignatureInfo(String str, int i14, String str2, boolean z14) {
            this.f161655d = str2;
            this.f161656e = z14;
        }

        /* renamed from: a */
        public static final /* synthetic */ SpecialSignatureInfo[] m125668a() {
            return new SpecialSignatureInfo[]{f161650f, f161651g, f161652h};
        }

        public static SpecialSignatureInfo valueOf(String str) {
            return (SpecialSignatureInfo) Enum.valueOf(SpecialSignatureInfo.class, str);
        }

        public static SpecialSignatureInfo[] values() {
            return (SpecialSignatureInfo[]) f161653i.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SpecialGenericSignatures.kt */
    public static final class TypeSafeBarrierDescription {

        /* renamed from: e */
        public static final TypeSafeBarrierDescription f161657e = new TypeSafeBarrierDescription("NULL", 0, null);

        /* renamed from: f */
        public static final TypeSafeBarrierDescription f161658f = new TypeSafeBarrierDescription("INDEX", 1, -1);

        /* renamed from: g */
        public static final TypeSafeBarrierDescription f161659g = new TypeSafeBarrierDescription("FALSE", 2, Boolean.FALSE);

        /* renamed from: h */
        public static final TypeSafeBarrierDescription f161660h = new C41181a("MAP_GET_OR_DEFAULT", 3);

        /* renamed from: i */
        public static final /* synthetic */ TypeSafeBarrierDescription[] f161661i;

        /* renamed from: j */
        public static final /* synthetic */ EnumEntries f161662j;

        /* renamed from: d */
        public final Object f161663d;

        /* compiled from: SpecialGenericSignatures.kt */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures$TypeSafeBarrierDescription$a */
        public static final class C41181a extends TypeSafeBarrierDescription {
            /* JADX WARN: Illegal instructions before constructor call */
            public C41181a(String str, int i14) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i14, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        static {
            TypeSafeBarrierDescription[] typeSafeBarrierDescriptionArrM125669a = m125669a();
            f161661i = typeSafeBarrierDescriptionArrM125669a;
            f161662j = EnumEntriesKt.m123683a(typeSafeBarrierDescriptionArrM125669a);
        }

        public /* synthetic */ TypeSafeBarrierDescription(String str, int i14, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i14, obj);
        }

        /* renamed from: a */
        public static final /* synthetic */ TypeSafeBarrierDescription[] m125669a() {
            return new TypeSafeBarrierDescription[]{f161657e, f161658f, f161659g, f161660h};
        }

        public static TypeSafeBarrierDescription valueOf(String str) {
            return (TypeSafeBarrierDescription) Enum.valueOf(TypeSafeBarrierDescription.class, str);
        }

        public static TypeSafeBarrierDescription[] values() {
            return (TypeSafeBarrierDescription[]) f161661i.clone();
        }

        public TypeSafeBarrierDescription(String str, int i14, Object obj) {
            this.f161663d = obj;
        }
    }

    static {
        Set<String> setM123634j = C41081x.m123634j("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setM123634j, 10));
        for (String str : setM123634j) {
            Companion companion = f161631a;
            String strM128929l = JvmPrimitiveType.BOOLEAN.m128929l();
            Intrinsics.checkNotNullExpressionValue(strM128929l, "getDesc(...)");
            arrayList.add(companion.m125663m("java/util/Collection", str, "Ljava/util/Collection;", strM128929l));
        }
        f161632b = arrayList;
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Companion.NameAndSignature) it.next()).m125667d());
        }
        f161633c = arrayList3;
        List<Companion.NameAndSignature> list = f161632b;
        ArrayList arrayList4 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((Companion.NameAndSignature) it4.next()).m125666c().m127888b());
        }
        f161634d = arrayList4;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f162030a;
        Companion companion2 = f161631a;
        String strM126433i = signatureBuildingComponents.m126433i("Collection");
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        String strM128929l2 = jvmPrimitiveType.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l2, "getDesc(...)");
        Companion.NameAndSignature nameAndSignatureM125663m = companion2.m125663m(strM126433i, "contains", "Ljava/lang/Object;", strM128929l2);
        TypeSafeBarrierDescription typeSafeBarrierDescription = TypeSafeBarrierDescription.f161659g;
        Pair pairM122991a = TuplesKt.m122991a(nameAndSignatureM125663m, typeSafeBarrierDescription);
        String strM126433i2 = signatureBuildingComponents.m126433i("Collection");
        String strM128929l3 = jvmPrimitiveType.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l3, "getDesc(...)");
        Pair pairM122991a2 = TuplesKt.m122991a(companion2.m125663m(strM126433i2, "remove", "Ljava/lang/Object;", strM128929l3), typeSafeBarrierDescription);
        String strM126433i3 = signatureBuildingComponents.m126433i("Map");
        String strM128929l4 = jvmPrimitiveType.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l4, "getDesc(...)");
        Pair pairM122991a3 = TuplesKt.m122991a(companion2.m125663m(strM126433i3, "containsKey", "Ljava/lang/Object;", strM128929l4), typeSafeBarrierDescription);
        String strM126433i4 = signatureBuildingComponents.m126433i("Map");
        String strM128929l5 = jvmPrimitiveType.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l5, "getDesc(...)");
        Pair pairM122991a4 = TuplesKt.m122991a(companion2.m125663m(strM126433i4, "containsValue", "Ljava/lang/Object;", strM128929l5), typeSafeBarrierDescription);
        String strM126433i5 = signatureBuildingComponents.m126433i("Map");
        String strM128929l6 = jvmPrimitiveType.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l6, "getDesc(...)");
        Pair pairM122991a5 = TuplesKt.m122991a(companion2.m125663m(strM126433i5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strM128929l6), typeSafeBarrierDescription);
        Pair pairM122991a6 = TuplesKt.m122991a(companion2.m125663m(signatureBuildingComponents.m126433i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), TypeSafeBarrierDescription.f161660h);
        Companion.NameAndSignature nameAndSignatureM125663m2 = companion2.m125663m(signatureBuildingComponents.m126433i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        TypeSafeBarrierDescription typeSafeBarrierDescription2 = TypeSafeBarrierDescription.f161657e;
        Pair pairM122991a7 = TuplesKt.m122991a(nameAndSignatureM125663m2, typeSafeBarrierDescription2);
        Pair pairM122991a8 = TuplesKt.m122991a(companion2.m125663m(signatureBuildingComponents.m126433i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), typeSafeBarrierDescription2);
        String strM126433i6 = signatureBuildingComponents.m126433i("List");
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.INT;
        String strM128929l7 = jvmPrimitiveType2.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l7, "getDesc(...)");
        Companion.NameAndSignature nameAndSignatureM125663m3 = companion2.m125663m(strM126433i6, "indexOf", "Ljava/lang/Object;", strM128929l7);
        TypeSafeBarrierDescription typeSafeBarrierDescription3 = TypeSafeBarrierDescription.f161658f;
        Pair pairM122991a9 = TuplesKt.m122991a(nameAndSignatureM125663m3, typeSafeBarrierDescription3);
        String strM126433i7 = signatureBuildingComponents.m126433i("List");
        String strM128929l8 = jvmPrimitiveType2.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l8, "getDesc(...)");
        Map<Companion.NameAndSignature, TypeSafeBarrierDescription> mapM123594n = C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, TuplesKt.m122991a(companion2.m125663m(strM126433i7, "lastIndexOf", "Ljava/lang/Object;", strM128929l8), typeSafeBarrierDescription3));
        f161635e = mapM123594n;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(mapM123594n.size()));
        Iterator<T> it5 = mapM123594n.entrySet().iterator();
        while (it5.hasNext()) {
            Map.Entry entry = (Map.Entry) it5.next();
            linkedHashMap.put(((Companion.NameAndSignature) entry.getKey()).m125667d(), entry.getValue());
        }
        f161636f = linkedHashMap;
        Set setM123637m = C41082y.m123637m(f161635e.keySet(), f161632b);
        ArrayList arrayList5 = new ArrayList(C41064g.m123540y(setM123637m, 10));
        Iterator it6 = setM123637m.iterator();
        while (it6.hasNext()) {
            arrayList5.add(((Companion.NameAndSignature) it6.next()).m125666c());
        }
        f161637g = CollectionsKt.m123362v1(arrayList5);
        ArrayList arrayList6 = new ArrayList(C41064g.m123540y(setM123637m, 10));
        Iterator it7 = setM123637m.iterator();
        while (it7.hasNext()) {
            arrayList6.add(((Companion.NameAndSignature) it7.next()).m125667d());
        }
        f161638h = CollectionsKt.m123362v1(arrayList6);
        Companion companion3 = f161631a;
        JvmPrimitiveType jvmPrimitiveType3 = JvmPrimitiveType.INT;
        String strM128929l9 = jvmPrimitiveType3.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l9, "getDesc(...)");
        Companion.NameAndSignature nameAndSignatureM125663m4 = companion3.m125663m("java/util/List", "removeAt", strM128929l9, "Ljava/lang/Object;");
        f161639i = nameAndSignatureM125663m4;
        SignatureBuildingComponents signatureBuildingComponents2 = SignatureBuildingComponents.f162030a;
        String strM126432h = signatureBuildingComponents2.m126432h("Number");
        String strM128929l10 = JvmPrimitiveType.BYTE.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l10, "getDesc(...)");
        Pair pairM122991a10 = TuplesKt.m122991a(companion3.m125663m(strM126432h, "toByte", "", strM128929l10), Name.m127885m("byteValue"));
        String strM126432h2 = signatureBuildingComponents2.m126432h("Number");
        String strM128929l11 = JvmPrimitiveType.SHORT.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l11, "getDesc(...)");
        Pair pairM122991a11 = TuplesKt.m122991a(companion3.m125663m(strM126432h2, "toShort", "", strM128929l11), Name.m127885m("shortValue"));
        String strM126432h3 = signatureBuildingComponents2.m126432h("Number");
        String strM128929l12 = jvmPrimitiveType3.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l12, "getDesc(...)");
        Pair pairM122991a12 = TuplesKt.m122991a(companion3.m125663m(strM126432h3, "toInt", "", strM128929l12), Name.m127885m("intValue"));
        String strM126432h4 = signatureBuildingComponents2.m126432h("Number");
        String strM128929l13 = JvmPrimitiveType.LONG.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l13, "getDesc(...)");
        Pair pairM122991a13 = TuplesKt.m122991a(companion3.m125663m(strM126432h4, "toLong", "", strM128929l13), Name.m127885m("longValue"));
        String strM126432h5 = signatureBuildingComponents2.m126432h("Number");
        String strM128929l14 = JvmPrimitiveType.FLOAT.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l14, "getDesc(...)");
        Pair pairM122991a14 = TuplesKt.m122991a(companion3.m125663m(strM126432h5, "toFloat", "", strM128929l14), Name.m127885m("floatValue"));
        String strM126432h6 = signatureBuildingComponents2.m126432h("Number");
        String strM128929l15 = JvmPrimitiveType.DOUBLE.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l15, "getDesc(...)");
        Pair pairM122991a15 = TuplesKt.m122991a(companion3.m125663m(strM126432h6, "toDouble", "", strM128929l15), Name.m127885m("doubleValue"));
        Pair pairM122991a16 = TuplesKt.m122991a(nameAndSignatureM125663m4, Name.m127885m("remove"));
        String strM126432h7 = signatureBuildingComponents2.m126432h("CharSequence");
        String strM128929l16 = jvmPrimitiveType3.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l16, "getDesc(...)");
        String strM128929l17 = JvmPrimitiveType.CHAR.m128929l();
        Intrinsics.checkNotNullExpressionValue(strM128929l17, "getDesc(...)");
        Map<Companion.NameAndSignature, Name> mapM123594n2 = C41077t.m123594n(pairM122991a10, pairM122991a11, pairM122991a12, pairM122991a13, pairM122991a14, pairM122991a15, pairM122991a16, TuplesKt.m122991a(companion3.m125663m(strM126432h7, "get", strM128929l16, strM128929l17), Name.m127885m("charAt")));
        f161640j = mapM123594n2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(mapM123594n2.size()));
        Iterator<T> it8 = mapM123594n2.entrySet().iterator();
        while (it8.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it8.next();
            linkedHashMap2.put(((Companion.NameAndSignature) entry2.getKey()).m125667d(), entry2.getValue());
        }
        f161641k = linkedHashMap2;
        Map<Companion.NameAndSignature, Name> map = f161640j;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<Companion.NameAndSignature, Name> entry3 : map.entrySet()) {
            linkedHashSet.add(Companion.NameAndSignature.m125664b(entry3.getKey(), null, entry3.getValue(), null, null, 13, null).m125667d());
        }
        f161642l = linkedHashSet;
        Set<Companion.NameAndSignature> setKeySet = f161640j.keySet();
        HashSet hashSet = new HashSet();
        Iterator<T> it9 = setKeySet.iterator();
        while (it9.hasNext()) {
            hashSet.add(((Companion.NameAndSignature) it9.next()).m125666c());
        }
        f161643m = hashSet;
        Set<Map.Entry<Companion.NameAndSignature, Name>> setEntrySet = f161640j.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList(C41064g.m123540y(setEntrySet, 10));
        Iterator<T> it10 = setEntrySet.iterator();
        while (it10.hasNext()) {
            Map.Entry entry4 = (Map.Entry) it10.next();
            arrayList7.add(new Pair(((Companion.NameAndSignature) entry4.getKey()).m125666c(), entry4.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(arrayList7, 10)), 16));
        for (Pair pair : arrayList7) {
            linkedHashMap3.put((Name) pair.m122971f(), (Name) pair.m122970e());
        }
        f161644n = linkedHashMap3;
    }
}
