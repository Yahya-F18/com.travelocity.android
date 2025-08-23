package p616ta;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46491p;
import ma.C46499t;
import ma.InterfaceC46478i0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheResolver.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0019\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u000b\u0012\t\u0018\u00010\n¢\u0006\u0002\b\u000b0\b2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lta/i;", "Lta/f;", "<init>", "()V", "Lma/t;", "field", "Lma/i0$b;", GraphQLAction.JSON_PROPERTY_VARIABLES, "", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", LocalState.JSON_PROPERTY_PARENT, "parentId", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/t;Lma/i0$b;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Object;", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ta.i */
/* loaded from: classes12.dex */
public final class C71944i implements InterfaceC71941f {

    /* renamed from: a */
    @NotNull
    public static final C71944i f288445a = new C71944i();

    /* renamed from: c */
    public static final boolean m224541c(C46491p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDefinition().getIsKey();
    }

    @Override // p616ta.InterfaceC71941f
    /* renamed from: a */
    public Object mo224539a(@NotNull C46499t field, @NotNull InterfaceC46478i0.b variables, @NotNull Map<String, Object> parent, @NotNull String parentId) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(variables, "variables");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        Collection<Object> collectionValues = field.m146472b(variables, new Function1() { // from class: ta.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C71944i.m224541c((C46491p) obj));
            }
        }).values();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next()));
        }
        return !arrayList.isEmpty() ? new CacheKey(field.getType().mo146334a().getName(), arrayList) : C71942g.f288444a.mo224539a(field, variables, parent, parentId);
    }
}
