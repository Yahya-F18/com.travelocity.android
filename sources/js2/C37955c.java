package js2;

import com.expedia.cars.utils.Extensions;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphqlExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a!\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)Ljava/lang/String;", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: js2.c */
/* loaded from: classes2.dex */
public final class C37955c {
    /* renamed from: a */
    public static final String m113770a(@NotNull Map<String, ?> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Object obj = extensions.get(Extensions.KEY_TRACE);
        if (obj != null) {
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map != null ? map.get(Extensions.KEY_TRACE_ID) : null;
            if (obj2 instanceof String) {
                return (String) obj2;
            }
        }
        return null;
    }
}
