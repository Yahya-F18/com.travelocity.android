package ma;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ma.AbstractC46506w0;
import ma.InterfaceC46478i0;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import qa.C62140b;
import qa.C62141c;

/* compiled from: CompiledGraphQL.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001\u001eBM\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0018\u00010\u0015j\u0002`\u00160\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b%\u0010!R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b&\u0010)R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010'\u001a\u0004\b*\u0010)R\u0011\u0010,\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b+\u0010!¨\u0006-"}, m122960d2 = {"Lma/t;", "Lma/z;", "", "name", "Lma/a0;", "type", "alias", "", "Lma/r;", ConditionalElement.JSON_PROPERTY_CONDITION, "Lma/p;", Condition.JSON_PROPERTY_ARGUMENTS, "selections", "<init>", "(Ljava/lang/String;Lma/a0;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lma/i0$b;", GraphQLAction.JSON_PROPERTY_VARIABLES, "Lkotlin/Function1;", "", "filter", "", "", "Lcom/apollographql/apollo/api/json/ApolloJsonElement;", "b", "(Lma/i0$b;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "j", "(Lma/i0$b;)Ljava/lang/String;", "Lma/t$a;", "l", "()Lma/t$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "()Ljava/lang/String;", "Lma/a0;", "i", "()Lma/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "e", "()Ljava/util/List;", "h", "g", "responseName", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ma.t */
/* loaded from: classes12.dex */
public final class C46499t extends AbstractC46511z {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC46461a0 type;

    /* renamed from: c, reason: from kotlin metadata */
    public final String alias;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<CompiledCondition> condition;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<C46491p> arguments;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC46511z> selections;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C46499t(@NotNull String name, @NotNull AbstractC46461a0 type, String str, @NotNull List<CompiledCondition> condition, @NotNull List<C46491p> arguments, @NotNull List<? extends AbstractC46511z> selections) {
        super(null);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(selections, "selections");
        this.name = name;
        this.type = type;
        this.alias = str;
        this.condition = condition;
        this.arguments = arguments;
        this.selections = selections;
    }

    /* renamed from: k */
    public static final boolean m146471k(C46491p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.getDefinition().getIsPagination();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public final Map<String, Object> m146472b(@NotNull InterfaceC46478i0.b variables, @NotNull Function1<? super C46491p, Boolean> filter) {
        Intrinsics.checkNotNullParameter(variables, "variables");
        Intrinsics.checkNotNullParameter(filter, "filter");
        List<C46491p> list = this.arguments;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (filter.invoke(obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList<C46491p> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((C46491p) obj2).m146461b() instanceof AbstractC46506w0.Present) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            return C41077t.m123590j();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(arrayList2, 10)), 16));
        for (C46491p c46491p : arrayList2) {
            Pair pairM122991a = TuplesKt.m122991a(c46491p.getDefinition().getName(), c46491p.m146461b().m146516b());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        Object objM146502f = C46503v.m146502f(linkedHashMap, variables);
        Intrinsics.m123813h(objM146502f, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        return (Map) objM146502f;
    }

    /* renamed from: c, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    @NotNull
    /* renamed from: d */
    public final List<C46491p> m146474d() {
        return this.arguments;
    }

    @NotNull
    /* renamed from: e */
    public final List<CompiledCondition> m146475e() {
        return this.condition;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: g */
    public final String m146477g() {
        String str = this.alias;
        return str == null ? this.name : str;
    }

    @NotNull
    /* renamed from: h */
    public final List<AbstractC46511z> m146478h() {
        return this.selections;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final AbstractC46461a0 getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: j */
    public final String m146480j(@NotNull InterfaceC46478i0.b variables) {
        Intrinsics.checkNotNullParameter(variables, "variables");
        Map<String, Object> mapM146472b = m146472b(variables, new Function1() { // from class: ma.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C46499t.m146471k((C46491p) obj));
            }
        });
        if (mapM146472b.isEmpty()) {
            return this.name;
        }
        try {
            Buffer buffer = new Buffer();
            C62141c c62141c = new C62141c(buffer, null, 2, 0 == true ? 1 : 0);
            C62140b.m193573a(c62141c, mapM146472b);
            c62141c.close();
            return this.name + '(' + buffer.readUtf8() + ')';
        } catch (Exception e14) {
            throw new RuntimeException(e14);
        }
    }

    @NotNull
    /* renamed from: l */
    public final a m146481l() {
        return new a(this);
    }

    /* compiled from: CompiledGraphQL.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\u0004\b\u0015\u0010\u0012J\u001b\u0010\u0018\u001a\u00020\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e¢\u0006\u0004\b\u0018\u0010\u0012J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!¨\u0006#"}, m122960d2 = {"Lma/t$a;", "", "", "name", "Lma/a0;", "type", "<init>", "(Ljava/lang/String;Lma/a0;)V", "Lma/t;", "compiledField", "(Lma/t;)V", "alias", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lma/t$a;", "", "Lma/r;", ConditionalElement.JSON_PROPERTY_CONDITION, "d", "(Ljava/util/List;)Lma/t$a;", "Lma/p;", Condition.JSON_PROPERTY_ARGUMENTS, "b", "Lma/z;", "selections", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/t;", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Lma/a0;", "getType", "()Lma/a0;", "Ljava/util/List;", PhoneLaunchActivity.TAG, "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.t$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final AbstractC46461a0 type;

        /* renamed from: c, reason: from kotlin metadata */
        public String alias;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public List<CompiledCondition> condition;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public List<C46491p> arguments;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public List<? extends AbstractC46511z> selections;

        public a(@NotNull String name, @NotNull AbstractC46461a0 type) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            this.name = name;
            this.type = type;
            this.condition = C41063f.m123527n();
            this.arguments = C41063f.m123527n();
            this.selections = C41063f.m123527n();
        }

        @NotNull
        /* renamed from: a */
        public final a m146482a(String alias) {
            this.alias = alias;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final a m146483b(@NotNull List<C46491p> arguments) {
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            this.arguments = arguments;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final C46499t m146484c() {
            return new C46499t(this.name, this.type, this.alias, this.condition, this.arguments, this.selections);
        }

        @NotNull
        /* renamed from: d */
        public final a m146485d(@NotNull List<CompiledCondition> condition) {
            Intrinsics.checkNotNullParameter(condition, "condition");
            this.condition = condition;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final a m146486e(@NotNull List<? extends AbstractC46511z> selections) {
            Intrinsics.checkNotNullParameter(selections, "selections");
            this.selections = selections;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull C46499t compiledField) {
            this(compiledField.getName(), compiledField.getType());
            Intrinsics.checkNotNullParameter(compiledField, "compiledField");
            this.alias = compiledField.getAlias();
            this.condition = compiledField.m146475e();
            this.arguments = compiledField.m146474d();
            this.selections = compiledField.m146478h();
        }
    }
}
