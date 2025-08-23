package p588ry;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p556qy.PropertySpacesQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertySpacesQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lry/d2;", "Lma/a;", "Lqy/o$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqy/o$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqy/o$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ry.d2 */
/* loaded from: classes15.dex */
public final class C66751d2 implements InterfaceC46460a<PropertySpacesQuery.Data> {

    /* renamed from: a */
    @NotNull
    public static final C66751d2 f267441a = new C66751d2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("propertySpaces", "detailed", "card");

    /* renamed from: c */
    public static final int f267443c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertySpacesQuery.Data fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertySpacesQuery.PropertySpaces eVar = null;
        PropertySpacesQuery.Detailed dVar = null;
        PropertySpacesQuery.Card aVar = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                eVar = (PropertySpacesQuery.PropertySpaces) C46463b.m146338b(C46463b.m146339c(C66761f2.f267467a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                dVar = (PropertySpacesQuery.Detailed) C46463b.m146338b(C46463b.m146339c(C66756e2.f267456a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    return new PropertySpacesQuery.Data(eVar, dVar, aVar);
                }
                aVar = (PropertySpacesQuery.Card) C46463b.m146338b(C46463b.m146339c(C66746c2.f267426a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySpacesQuery.Data value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("propertySpaces");
        C46463b.m146338b(C46463b.m146339c(C66761f2.f267467a, true)).toJson(writer, customScalarAdapters, value.getPropertySpaces());
        writer.mo193593r0("detailed");
        C46463b.m146338b(C46463b.m146339c(C66756e2.f267456a, true)).toJson(writer, customScalarAdapters, value.getDetailed());
        writer.mo193593r0("card");
        C46463b.m146338b(C46463b.m146339c(C66746c2.f267426a, true)).toJson(writer, customScalarAdapters, value.getCard());
    }
}
