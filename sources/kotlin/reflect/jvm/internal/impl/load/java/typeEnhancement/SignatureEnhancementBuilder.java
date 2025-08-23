package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

/* compiled from: predefinedEnhancementInfo.kt */
/* loaded from: classes11.dex */
public final class SignatureEnhancementBuilder {

    /* renamed from: a */
    @NotNull
    public final Map<String, PredefinedFunctionEnhancementInfo> f161917a = new LinkedHashMap();

    /* compiled from: predefinedEnhancementInfo.kt */
    public final class ClassEnhancementBuilder {

        /* renamed from: a */
        @NotNull
        public final String f161918a;

        /* renamed from: b */
        public final /* synthetic */ SignatureEnhancementBuilder f161919b;

        /* compiled from: predefinedEnhancementInfo.kt */
        @SourceDebugExtension
        public final class FunctionEnhancementBuilder {

            /* renamed from: a */
            @NotNull
            public final String f161920a;

            /* renamed from: b */
            public final String f161921b;

            /* renamed from: c */
            @NotNull
            public final List<Pair<String, TypeEnhancementInfo>> f161922c;

            /* renamed from: d */
            @NotNull
            public Pair<String, TypeEnhancementInfo> f161923d;

            /* renamed from: e */
            public final /* synthetic */ ClassEnhancementBuilder f161924e;

            public FunctionEnhancementBuilder(@NotNull ClassEnhancementBuilder classEnhancementBuilder, String functionName, String str) {
                Intrinsics.checkNotNullParameter(functionName, "functionName");
                this.f161924e = classEnhancementBuilder;
                this.f161920a = functionName;
                this.f161921b = str;
                this.f161922c = new ArrayList();
                this.f161923d = TuplesKt.m122991a("V", null);
            }

            @NotNull
            /* renamed from: a */
            public final Pair<String, PredefinedFunctionEnhancementInfo> m126236a() {
                SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f162030a;
                String strM126235c = this.f161924e.m126235c();
                String str = this.f161920a;
                List<Pair<String, TypeEnhancementInfo>> list = this.f161922c;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).m122970e());
                }
                String strM126435l = signatureBuildingComponents.m126435l(strM126235c, signatureBuildingComponents.m126434j(str, arrayList, this.f161923d.m122970e()));
                TypeEnhancementInfo typeEnhancementInfoM122971f = this.f161923d.m122971f();
                List<Pair<String, TypeEnhancementInfo>> list2 = this.f161922c;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList2.add((TypeEnhancementInfo) ((Pair) it4.next()).m122971f());
                }
                return TuplesKt.m122991a(strM126435l, new PredefinedFunctionEnhancementInfo(typeEnhancementInfoM122971f, arrayList2, this.f161921b));
            }

            /* renamed from: b */
            public final void m126237b(@NotNull String type, @NotNull JavaTypeQualifiers... qualifiers) {
                TypeEnhancementInfo typeEnhancementInfo;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
                List<Pair<String, TypeEnhancementInfo>> list = this.f161922c;
                if (qualifiers.length == 0) {
                    typeEnhancementInfo = null;
                } else {
                    Iterable<IndexedValue> iterableM123276p1 = ArraysKt___ArraysKt.m123276p1(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(iterableM123276p1, 10)), 16));
                    for (IndexedValue indexedValue : iterableM123276p1) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.m123384c()), (JavaTypeQualifiers) indexedValue.m123385d());
                    }
                    typeEnhancementInfo = new TypeEnhancementInfo(linkedHashMap);
                }
                list.add(TuplesKt.m122991a(type, typeEnhancementInfo));
            }

            /* renamed from: c */
            public final void m126238c(@NotNull String type, @NotNull JavaTypeQualifiers... qualifiers) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
                Iterable<IndexedValue> iterableM123276p1 = ArraysKt___ArraysKt.m123276p1(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(iterableM123276p1, 10)), 16));
                for (IndexedValue indexedValue : iterableM123276p1) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.m123384c()), (JavaTypeQualifiers) indexedValue.m123385d());
                }
                this.f161923d = TuplesKt.m122991a(type, new TypeEnhancementInfo(linkedHashMap));
            }

            /* renamed from: d */
            public final void m126239d(@NotNull JvmPrimitiveType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                String strM128929l = type.m128929l();
                Intrinsics.checkNotNullExpressionValue(strM128929l, "getDesc(...)");
                this.f161923d = TuplesKt.m122991a(strM128929l, null);
            }
        }

        public ClassEnhancementBuilder(@NotNull SignatureEnhancementBuilder signatureEnhancementBuilder, String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.f161919b = signatureEnhancementBuilder;
            this.f161918a = className;
        }

        /* renamed from: b */
        public static /* synthetic */ void m126233b(ClassEnhancementBuilder classEnhancementBuilder, String str, String str2, Function1 function1, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            classEnhancementBuilder.m126234a(str, str2, function1);
        }

        /* renamed from: a */
        public final void m126234a(@NotNull String name, String str, @NotNull Function1<? super FunctionEnhancementBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(block, "block");
            Map map = this.f161919b.f161917a;
            FunctionEnhancementBuilder functionEnhancementBuilder = new FunctionEnhancementBuilder(this, name, str);
            block.invoke(functionEnhancementBuilder);
            Pair<String, PredefinedFunctionEnhancementInfo> pairM126236a = functionEnhancementBuilder.m126236a();
            map.put(pairM126236a.m122970e(), pairM126236a.m122971f());
        }

        @NotNull
        /* renamed from: c */
        public final String m126235c() {
            return this.f161918a;
        }
    }

    @NotNull
    /* renamed from: b */
    public final Map<String, PredefinedFunctionEnhancementInfo> m126232b() {
        return this.f161917a;
    }
}
