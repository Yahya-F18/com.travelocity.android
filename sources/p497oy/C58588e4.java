package p497oy;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.uq4;
import nd0.C54491nx;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/e4;", "Lma/a;", "Loy/c1$j0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/c1$j0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/c1$j0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.e4 */
/* loaded from: classes15.dex */
public final class C58588e4 implements InterfaceC46460a<LodgingCard.OnShoppingNavigateToURI> {

    /* renamed from: a */
    @NotNull
    public static final C58588e4 f233087a = new C58588e4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "actionId", "resource", "target", "useRelativePath", "event");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingCard.OnShoppingNavigateToURI fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        LodgingCard.Analytics2 analytics2 = null;
        String strFromJson2 = null;
        LodgingCard.Resource1 resource1 = null;
        uq4 uq4VarFromJson = null;
        LodgingCard.Event event = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson;
                    analytics2 = (LodgingCard.Analytics2) C46463b.m146339c(C58939y2.f234249a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson;
                    resource1 = (LodgingCard.Resource1) C46463b.m146340d(C58731m4.f233505a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson;
                    uq4VarFromJson = C54491nx.f216891a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    bool = boolFromJson;
                    event = (LodgingCard.Event) C46463b.m146338b(C46463b.m146339c(C58659i3.f233273a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson;
                    if (analytics2 == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "actionId");
                        throw new KotlinNothingValueException();
                    }
                    if (resource1 == null) {
                        C46471f.m146418a(reader, "resource");
                        throw new KotlinNothingValueException();
                    }
                    if (uq4VarFromJson == null) {
                        C46471f.m146418a(reader, "target");
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 != null) {
                        return new LodgingCard.OnShoppingNavigateToURI(strFromJson, analytics2, strFromJson2, resource1, uq4VarFromJson, bool2.booleanValue(), event);
                    }
                    C46471f.m146418a(reader, "useRelativePath");
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingCard.OnShoppingNavigateToURI value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C58939y2.f234249a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("actionId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getActionId());
        writer.mo193593r0("resource");
        C46463b.m146340d(C58731m4.f233505a, false, 1, null).toJson(writer, customScalarAdapters, value.getResource());
        writer.mo193593r0("target");
        C54491nx.f216891a.toJson(writer, customScalarAdapters, value.getTarget());
        writer.mo193593r0("useRelativePath");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getUseRelativePath()));
        writer.mo193593r0("event");
        C46463b.m146338b(C46463b.m146339c(C58659i3.f233273a, true)).toJson(writer, customScalarAdapters, value.getEvent());
    }
}
