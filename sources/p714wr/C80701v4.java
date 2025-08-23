package p714wr;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsCategorizedListItem;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsCategorizedListItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/v4;", "Lma/a;", "Lwr/t4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/t4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/t4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.v4 */
/* loaded from: classes14.dex */
public final class C80701v4 implements InterfaceC46460a<FlightsCategorizedListItem> {

    /* renamed from: a */
    @NotNull
    public static final C80701v4 f333553a = new C80701v4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("displayAnalytics", "graphic", "primary", "secondaryContent", "secondary", "tertiary", "tertiaryContent", "__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsCategorizedListItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        FlightsCategorizedListItem.Graphic graphic = null;
        FlightsCategorizedListItem.Primary primary = null;
        FlightsCategorizedListItem.SecondaryContent secondaryContent = null;
        String strFromJson = null;
        String strFromJson2 = null;
        FlightsCategorizedListItem.TertiaryContent tertiaryContent = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80680u4.f333480a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    graphic = (FlightsCategorizedListItem.Graphic) C46463b.m146338b(C46463b.m146339c(C80722w4.f333630a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    primary = (FlightsCategorizedListItem.Primary) C46463b.m146339c(C80743x4.f333716a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    secondaryContent = (FlightsCategorizedListItem.SecondaryContent) C46463b.m146338b(C46463b.m146339c(C80764y4.f333780a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    tertiaryContent = (FlightsCategorizedListItem.TertiaryContent) C46463b.m146338b(C46463b.m146339c(C80785z4.f333849a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (primary == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new FlightsCategorizedListItem(list, graphic, primary, secondaryContent, strFromJson, strFromJson2, tertiaryContent, strFromJson3);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsCategorizedListItem value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80680u4.f333480a, true))).toJson(writer, customScalarAdapters, value.m255134c());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C80722w4.f333630a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("primary");
        C46463b.m146339c(C80743x4.f333716a, true).toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaryContent");
        C46463b.m146338b(C46463b.m146339c(C80764y4.f333780a, true)).toJson(writer, customScalarAdapters, value.getSecondaryContent());
        writer.mo193593r0("secondary");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getSecondary());
        writer.mo193593r0("tertiary");
        c46496r0.toJson(writer, customScalarAdapters, value.getTertiary());
        writer.mo193593r0("tertiaryContent");
        C46463b.m146338b(C46463b.m146339c(C80785z4.f333849a, true)).toJson(writer, customScalarAdapters, value.getTertiaryContent());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
