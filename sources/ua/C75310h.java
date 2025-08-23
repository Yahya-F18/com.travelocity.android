package ua;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46499t;
import ma.C46501u;
import ma.CompiledCondition;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShouldSkip.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\n\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\r\u001a\u00020\u0005*\u00020\f2\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lma/t;", "", "", "", "variableValues", "", "b", "(Lma/t;Ljava/util/Map;)Z", "", "Lma/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/util/Map;)Z", "Lma/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/u;Ljava/util/Map;)Z", "apollo-normalized-cache-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua.h */
/* loaded from: classes12.dex */
public final class C75310h {
    /* renamed from: a */
    public static final boolean m236161a(List<CompiledCondition> list, Map<String, ? extends Object> map) {
        boolean zBooleanValue;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                return false;
            }
            CompiledCondition compiledCondition = (CompiledCondition) it.next();
            Object obj = map.get(compiledCondition.getName());
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (compiledCondition.getInverted()) {
                zBooleanValue = !zBooleanValue;
            }
        } while (zBooleanValue);
        return true;
    }

    /* renamed from: b */
    public static final boolean m236162b(@NotNull C46499t c46499t, @NotNull Map<String, ? extends Object> variableValues) {
        Intrinsics.checkNotNullParameter(c46499t, "<this>");
        Intrinsics.checkNotNullParameter(variableValues, "variableValues");
        return m236161a(c46499t.m146475e(), variableValues);
    }

    /* renamed from: c */
    public static final boolean m236163c(@NotNull C46501u c46501u, @NotNull Map<String, ? extends Object> variableValues) {
        Intrinsics.checkNotNullParameter(c46501u, "<this>");
        Intrinsics.checkNotNullParameter(variableValues, "variableValues");
        return m236161a(c46501u.m146490a(), variableValues);
    }
}
