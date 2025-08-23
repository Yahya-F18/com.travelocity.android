package ma;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46500t0;
import ma.InterfaceC46478i0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompiledGraphQL.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\f\u001a\u0004\u0018\u00010\u00072\f\u0010\t\u001a\b\u0018\u00010\u0007j\u0002`\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u001a\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u0012\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001c\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0017\u0012\u0004\b\u001b\u0010\u0019\"\u001a\u0010\u001f\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u0012\u0004\b\u001e\u0010\u0019\"\u001a\u0010!\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u0012\u0004\b \u0010\u0019\"\u001a\u0010#\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u0012\u0004\b\"\u0010\u0019\"\u001a\u0010%\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u0012\u0004\b$\u0010\u0019*\u000e\u0010&\"\u0004\u0018\u00010\u00072\u0004\u0018\u00010\u0007¨\u0006'"}, m122960d2 = {"Lma/a0;", "Lma/y;", "b", "(Lma/a0;)Lma/y;", "Lma/w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/a0;)Lma/w;", "", "Lcom/apollographql/apollo/api/json/ApolloJsonElement;", "value", "Lma/i0$b;", GraphQLAction.JSON_PROPERTY_VARIABLES, PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Lma/i0$b;)Ljava/lang/Object;", "Lma/x;", "", "d", "(Lma/x;)Z", "", "", "e", "(Lma/x;)Ljava/util/List;", "Lma/t0;", "Lma/t0;", "getCompiledSchemaType$annotations", "()V", "CompiledSchemaType", "getCompiledTypeType$annotations", "CompiledTypeType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getCompiledFieldType$annotations", "CompiledFieldType", "getCompiledInputValueType$annotations", "CompiledInputValueType", "getCompiledEnumValueType$annotations", "CompiledEnumValueType", "getCompiledDirectiveType$annotations", "CompiledDirectiveType", "CompiledValue", "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: ma.v */
/* loaded from: classes12.dex */
public final class C46503v {

    /* renamed from: a */
    @JvmField
    @NotNull
    public static final C46500t0 f186565a = new C46500t0.a("__Schema").m146488a();

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final C46500t0 f186566b = new C46500t0.a("__Type").m146488a();

    /* renamed from: c */
    @JvmField
    @NotNull
    public static final C46500t0 f186567c = new C46500t0.a("__Field").m146488a();

    /* renamed from: d */
    @JvmField
    @NotNull
    public static final C46500t0 f186568d = new C46500t0.a("__InputValue").m146488a();

    /* renamed from: e */
    @JvmField
    @NotNull
    public static final C46500t0 f186569e = new C46500t0.a("__EnumValue").m146488a();

    /* renamed from: f */
    @JvmField
    @NotNull
    public static final C46500t0 f186570f = new C46500t0.a("__Directive").m146488a();

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ma.v$a */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d((String) ((Pair) t14).m122970e(), (String) ((Pair) t15).m122970e());
        }
    }

    @JvmName
    @NotNull
    /* renamed from: a */
    public static final C46505w m146497a(@NotNull AbstractC46461a0 abstractC46461a0) {
        Intrinsics.checkNotNullParameter(abstractC46461a0, "<this>");
        return new C46505w(abstractC46461a0);
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public static final C46509y m146498b(@NotNull AbstractC46461a0 abstractC46461a0) {
        Intrinsics.checkNotNullParameter(abstractC46461a0, "<this>");
        return new C46509y(abstractC46461a0);
    }

    /* renamed from: d */
    public static final boolean m146500d(@NotNull AbstractC46507x abstractC46507x) {
        Intrinsics.checkNotNullParameter(abstractC46507x, "<this>");
        return (abstractC46507x instanceof C46512z0) || (abstractC46507x instanceof C46488n0) || (abstractC46507x instanceof C46500t0);
    }

    @NotNull
    /* renamed from: e */
    public static final List<String> m146501e(@NotNull AbstractC46507x abstractC46507x) {
        Intrinsics.checkNotNullParameter(abstractC46507x, "<this>");
        return abstractC46507x instanceof C46488n0 ? ((C46488n0) abstractC46507x).m146455c() : abstractC46507x instanceof C46500t0 ? ((C46500t0) abstractC46507x).m146487c() : C41063f.m123527n();
    }

    /* renamed from: f */
    public static final Object m146502f(Object obj, InterfaceC46478i0.b bVar) {
        Object objM146502f;
        Pair pairM122991a;
        if (obj == null) {
            return null;
        }
        if (obj instanceof C46464b0) {
            throw new IllegalStateException("must be checked by the caller");
        }
        if (obj instanceof Map) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object value = entry.getValue();
                if (value instanceof C46464b0) {
                    C46464b0 c46464b0 = (C46464b0) value;
                    pairM122991a = bVar.m146431a().containsKey(c46464b0.getName()) ? TuplesKt.m122991a(entry.getKey(), bVar.m146431a().get(c46464b0.getName())) : null;
                } else {
                    pairM122991a = TuplesKt.m122991a(entry.getKey(), m146502f(value, bVar));
                }
                if (pairM122991a != null) {
                    arrayList.add(pairM122991a);
                }
            }
            return C41077t.m123602v(CollectionsKt.m123330f1(CollectionsKt.m123352q1(arrayList), new a()));
        }
        if (!(obj instanceof List)) {
            return obj;
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(iterable, 10));
        for (Object obj2 : iterable) {
            if (obj2 instanceof C46464b0) {
                C46464b0 c46464b02 = (C46464b0) obj2;
                objM146502f = bVar.m146431a().containsKey(c46464b02.getName()) ? bVar.m146431a().get(c46464b02.getName()) : null;
            } else {
                objM146502f = m146502f(obj2, bVar);
            }
            arrayList2.add(objM146502f);
        }
        return arrayList2;
    }
}
