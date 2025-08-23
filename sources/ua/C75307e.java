package ua;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46461a0;
import ma.AbstractC46507x;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import ma.C46505w;
import ma.C46509y;
import ma.InterfaceC46478i0;
import org.jetbrains.annotations.NotNull;
import p616ta.C71940e;
import p616ta.C71954s;
import p616ta.CacheKey;
import p616ta.InterfaceC71939d;

/* compiled from: Normalizer.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001*B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJI\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\n2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0018\u00010\u0001j\u0002`\u000b0\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013JG\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0018\u00010\u0001j\u0002`\u000b0\n2\u0006\u0010\u0015\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001f\u001a\u0004\u0018\u00010\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J7\u0010%\u001a\u00020$2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J5\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020\u0004*\u0004\u0018\u00010\u00042\u0006\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010.R \u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00100¨\u00062"}, m122960d2 = {"Lua/e;", "", "Lma/i0$b;", GraphQLAction.JSON_PROPERTY_VARIABLES, "", "rootKey", "Lta/d;", "cacheKeyGenerator", "<init>", "(Lma/i0$b;Ljava/lang/String;Lta/d;)V", "", "Lcom/apollographql/apollo/api/json/ApolloJsonElement;", "map", "", "Lma/z;", "selections", "parentType", "Lta/s;", "e", "(Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)Ljava/util/Map;", "obj", Element.JSON_PROPERTY_KEY, "Lta/c;", "b", "(Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lta/c;", "value", "Lma/t;", "field", "Lma/a0;", "type_", "path", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Lma/t;Lma/a0;Ljava/lang/String;)Ljava/lang/Object;", "typename", "Lua/e$a;", "state", "", "d", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lua/e$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "next", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lma/i0$b;", "Ljava/lang/String;", "Lta/d;", "", "Ljava/util/Map;", "records", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua.e */
/* loaded from: classes12.dex */
public final class C75307e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC46478i0.b variables;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String rootKey;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71939d cacheKeyGenerator;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, C71954s> records;

    /* compiled from: Normalizer.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\n"}, m122960d2 = {"Lua/e$a;", "", "<init>", "()V", "", "Lma/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "fields", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ua.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<C46499t> fields = new ArrayList();

        @NotNull
        /* renamed from: a */
        public final List<C46499t> m236149a() {
            return this.fields;
        }
    }

    public C75307e(@NotNull InterfaceC46478i0.b variables, @NotNull String rootKey, @NotNull InterfaceC71939d cacheKeyGenerator) {
        Intrinsics.checkNotNullParameter(variables, "variables");
        Intrinsics.checkNotNullParameter(rootKey, "rootKey");
        Intrinsics.checkNotNullParameter(cacheKeyGenerator, "cacheKeyGenerator");
        this.variables = variables;
        this.rootKey = rootKey;
        this.cacheKeyGenerator = cacheKeyGenerator;
        this.records = new LinkedHashMap();
    }

    /* renamed from: a */
    public final String m236143a(String str, String str2) {
        if (str == null) {
            return str2;
        }
        return str + '.' + str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p616ta.CacheKey m236144b(java.util.Map<java.lang.String, ? extends java.lang.Object> r10, java.lang.String r11, java.util.List<? extends ma.AbstractC46511z> r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ua.C75307e.m236144b(java.util.Map, java.lang.String, java.util.List, java.lang.String):ta.c");
    }

    /* renamed from: c */
    public final List<C46499t> m236145c(List<? extends AbstractC46511z> selections, String parentType, String typename) {
        a aVar = new a();
        m236146d(selections, parentType, typename, aVar);
        return aVar.m236149a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final void m236146d(List<? extends AbstractC46511z> selections, String parentType, String typename, a state) {
        for (AbstractC46511z abstractC46511z : selections) {
            if (abstractC46511z instanceof C46499t) {
                state.m236149a().add(abstractC46511z);
            } else {
                if (!(abstractC46511z instanceof C46501u)) {
                    throw new NoWhenBranchMatchedException();
                }
                C46501u c46501u = (C46501u) abstractC46511z;
                if (CollectionsKt.m123339k0(c46501u.m146491b(), typename) || Intrinsics.m123810e(c46501u.getTypeCondition(), parentType)) {
                    m236146d(c46501u.m146492c(), parentType, typename, state);
                }
            }
        }
    }

    @NotNull
    /* renamed from: e */
    public final Map<String, C71954s> m236147e(@NotNull Map<String, ? extends Object> map, @NotNull List<? extends AbstractC46511z> selections, @NotNull String parentType) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(selections, "selections");
        Intrinsics.checkNotNullParameter(parentType, "parentType");
        m236144b(map, this.rootKey, selections, parentType);
        return this.records;
    }

    /* renamed from: f */
    public final Object m236148f(Object value, C46499t field, AbstractC46461a0 type_, String path) {
        String key;
        if (type_ instanceof C46509y) {
            if (value == null) {
                throw new IllegalStateException("Check failed.");
            }
            type_ = ((C46509y) type_).getOfType();
        } else if (value == null) {
            return null;
        }
        if (!(type_ instanceof C46505w)) {
            if (!(type_ instanceof AbstractC46507x) || !C46503v.m146500d((AbstractC46507x) type_)) {
                return value;
            }
            if (!(value instanceof Map)) {
                throw new IllegalStateException("Check failed.");
            }
            Map<String, ? extends Object> map = (Map) value;
            CacheKey cacheKeyMo224537a = this.cacheKeyGenerator.mo224537a(map, new C71940e(field, this.variables));
            if (cacheKeyMo224537a != null && (key = cacheKeyMo224537a.getKey()) != null) {
                path = key;
            }
            return m236144b(map, path, field.m146478h(), field.getType().mo146334a().getName());
        }
        if (!(value instanceof List)) {
            throw new IllegalStateException("Check failed.");
        }
        Iterable iterable = (Iterable) value;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
        int i14 = 0;
        for (Object obj : iterable) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(m236148f(obj, field, ((C46505w) type_).getOfType(), m236143a(path, String.valueOf(i14))));
            i14 = i15;
        }
        return arrayList;
    }
}
