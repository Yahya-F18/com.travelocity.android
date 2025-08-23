package ug2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingHeader;
import sy.LodgingCategorizedUnit;
import sy.LodgingExpandoItemsCard;

/* compiled from: RoomRateData.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lsy/i4$b;", "Lug2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/i4$b;)Lug2/a;", "Lsy/g6$c;", "Lug2/c;", "b", "(Lsy/g6$c;)Lug2/c;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ug2.b */
/* loaded from: classes19.dex */
public final class C75607b {
    @NotNull
    /* renamed from: a */
    public static final RoomRateData m236900a(@NotNull LodgingCategorizedUnit.ExpandoItemsCard expandoItemsCard) {
        String text;
        LodgingHeader lodgingHeader;
        LodgingHeader.EgdsStandardBadge egdsStandardBadge;
        LodgingHeader lodgingHeader2;
        Intrinsics.checkNotNullParameter(expandoItemsCard, "<this>");
        LodgingExpandoItemsCard.Header header = expandoItemsCard.getLodgingExpandoItemsCard().getHeader();
        if (header == null || (lodgingHeader2 = header.getLodgingHeader()) == null || (text = lodgingHeader2.getText()) == null) {
            text = "";
        }
        LodgingExpandoItemsCard.Header header2 = expandoItemsCard.getLodgingExpandoItemsCard().getHeader();
        RoomRateHeader roomRateHeader = new RoomRateHeader(text, (header2 == null || (lodgingHeader = header2.getLodgingHeader()) == null || (egdsStandardBadge = lodgingHeader.getEgdsStandardBadge()) == null) ? null : egdsStandardBadge.getEgdsStandardBadge());
        LodgingExpandoItemsCard.Expando expando = expandoItemsCard.getLodgingExpandoItemsCard().getExpando();
        RoomRateExpando roomRateExpandoM236901b = expando != null ? m236901b(expando) : null;
        List<LodgingExpandoItemsCard.Item> listM219935d = expandoItemsCard.getLodgingExpandoItemsCard().m219935d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM219935d, 10));
        for (LodgingExpandoItemsCard.Item item : listM219935d) {
            arrayList.add(new RoomRateItem(item.getText(), item.getIcon().getIcon()));
        }
        return new RoomRateData(roomRateHeader, arrayList, roomRateExpandoM236901b);
    }

    @NotNull
    /* renamed from: b */
    public static final RoomRateExpando m236901b(@NotNull LodgingExpandoItemsCard.Expando expando) {
        Intrinsics.checkNotNullParameter(expando, "<this>");
        return new RoomRateExpando(expando.getCollapsedLabel(), expando.getExpandedLabel());
    }
}
