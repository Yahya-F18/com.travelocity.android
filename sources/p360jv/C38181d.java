package p360jv;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.fx0;
import nd0.C54580qb;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchMapQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchMapQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljv/d;", "Lma/a;", "Liv/a$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Liv/a$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Liv/a$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jv.d */
/* loaded from: classes15.dex */
public final class C38181d implements InterfaceC46460a<PropertySearchMapQuery.DynamicMap> {

    /* renamed from: a */
    @NotNull
    public static final C38181d f147672a = new C38181d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "mapToolbar", "map", "filterPlacement");

    /* renamed from: c */
    public static final int f147674c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertySearchMapQuery.DynamicMap fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertySearchMapQuery.Action action = null;
        PropertySearchMapQuery.MapToolbar mapToolbar = null;
        PropertySearchMapQuery.Map map = null;
        fx0 fx0Var = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                action = (PropertySearchMapQuery.Action) C46463b.m146338b(C46463b.m146339c(C38172a.f147651a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                mapToolbar = (PropertySearchMapQuery.MapToolbar) C46463b.m146338b(C46463b.m146340d(C38190g.f147693a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                map = (PropertySearchMapQuery.Map) C46463b.m146338b(C46463b.m146339c(C38187f.f147686a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new PropertySearchMapQuery.DynamicMap(action, mapToolbar, map, fx0Var);
                }
                fx0Var = (fx0) C46463b.m146338b(C54580qb.f216980a).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchMapQuery.DynamicMap value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C38172a.f147651a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("mapToolbar");
        C46463b.m146338b(C46463b.m146340d(C38190g.f147693a, false, 1, null)).toJson(writer, customScalarAdapters, value.getMapToolbar());
        writer.mo193593r0("map");
        C46463b.m146338b(C46463b.m146339c(C38187f.f147686a, true)).toJson(writer, customScalarAdapters, value.getMap());
        writer.mo193593r0("filterPlacement");
        C46463b.m146338b(C54580qb.f216980a).toJson(writer, customScalarAdapters, value.getFilterPlacement());
    }
}
