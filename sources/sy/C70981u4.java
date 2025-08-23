package sy;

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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.LodgingCategorizedUnit;

/* compiled from: LodgingCategorizedUnitImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/u4;", "Lma/a;", "Lsy/i4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/i4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/i4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.u4 */
/* loaded from: classes15.dex */
public final class C70981u4 implements InterfaceC46460a<LodgingCategorizedUnit> {

    /* renamed from: a */
    @NotNull
    public static final C70981u4 f284561a = new C70981u4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("unitId", "header", "featureHeader", "baseFeatures", "features", "footerButton", "footerText", "highlightedMessages", "expandoItemsCard", "primaryHeader", "secondaryHeader", "tertiaryHeader", "primarySelections", "lodgingReview", "roomDifferentiators", "generatedHighlights", "tnlFields");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x002b. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingCategorizedUnit fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        List list;
        LodgingCategorizedUnit.Header header;
        String str;
        List list2;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        LodgingCategorizedUnit.Header header2 = null;
        LodgingCategorizedUnit.FeatureHeader featureHeader = null;
        List list3 = null;
        List list4 = null;
        LodgingCategorizedUnit.FooterButton footerButton = null;
        LodgingCategorizedUnit.FooterText footerText = null;
        List listFromJson = null;
        LodgingCategorizedUnit.ExpandoItemsCard expandoItemsCard = null;
        LodgingCategorizedUnit.PrimaryHeader primaryHeader = null;
        LodgingCategorizedUnit.SecondaryHeader secondaryHeader = null;
        LodgingCategorizedUnit.TertiaryHeader tertiaryHeader = null;
        List list5 = null;
        LodgingCategorizedUnit.LodgingReview lodgingReview = null;
        LodgingCategorizedUnit.RoomDifferentiators roomDifferentiators = null;
        List list6 = null;
        List list7 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    header2 = header2;
                case 1:
                    list = list7;
                    header2 = (LodgingCategorizedUnit.Header) C46463b.m146338b(C46463b.m146339c(C70870r4.f284157a, true)).fromJson(reader, customScalarAdapters);
                    list7 = list;
                case 2:
                    header = header2;
                    list = list7;
                    featureHeader = (LodgingCategorizedUnit.FeatureHeader) C46463b.m146338b(C46463b.m146339c(C70685m4.f283193a, true)).fromJson(reader, customScalarAdapters);
                    header2 = header;
                    list7 = list;
                case 3:
                    header = header2;
                    list = list7;
                    str = strFromJson;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70574j4.f282731a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    header2 = header;
                    list7 = list;
                case 4:
                    list = list7;
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70648l4.f283094a, true))).fromJson(reader, customScalarAdapters);
                    list7 = list;
                case 5:
                    list = list7;
                    footerButton = (LodgingCategorizedUnit.FooterButton) C46463b.m146338b(C46463b.m146339c(C70722n4.f283394a, true)).fromJson(reader, customScalarAdapters);
                    list7 = list;
                case 6:
                    header = header2;
                    list = list7;
                    str = strFromJson;
                    footerText = (LodgingCategorizedUnit.FooterText) C46463b.m146338b(C46463b.m146340d(C70759o4.f283657a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    header2 = header;
                    list7 = list;
                case 7:
                    list = list7;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C70907s4.f284314a, true)).fromJson(reader, customScalarAdapters);
                    list7 = list;
                case 8:
                    list = list7;
                    expandoItemsCard = (LodgingCategorizedUnit.ExpandoItemsCard) C46463b.m146338b(C46463b.m146339c(C70611k4.f282929a, true)).fromJson(reader, customScalarAdapters);
                    list7 = list;
                case 9:
                    list = list7;
                    primaryHeader = (LodgingCategorizedUnit.PrimaryHeader) C46463b.m146338b(C46463b.m146339c(C71129y4.f285045a, true)).fromJson(reader, customScalarAdapters);
                    list7 = list;
                case 10:
                    list = list7;
                    secondaryHeader = (LodgingCategorizedUnit.SecondaryHeader) C46463b.m146338b(C46463b.m146339c(C70350d5.f281836a, true)).fromJson(reader, customScalarAdapters);
                    list7 = list;
                case 11:
                    list = list7;
                    tertiaryHeader = (LodgingCategorizedUnit.TertiaryHeader) C46463b.m146338b(C46463b.m146339c(C70461g5.f282236a, true)).fromJson(reader, customScalarAdapters);
                    list7 = list;
                case 12:
                    header = header2;
                    List list8 = list7;
                    str = strFromJson;
                    list = list8;
                    list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70239a5.f281391a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    header2 = header;
                    list7 = list;
                case 13:
                    list2 = list7;
                    str2 = strFromJson;
                    lodgingReview = (LodgingCategorizedUnit.LodgingReview) C46463b.m146338b(C46463b.m146339c(C71018v4.f284700a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    list7 = list2;
                case 14:
                    list2 = list7;
                    str2 = strFromJson;
                    roomDifferentiators = (LodgingCategorizedUnit.RoomDifferentiators) C46463b.m146338b(C46463b.m146339c(C70313c5.f281651a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    list7 = list2;
                case 15:
                    list2 = list7;
                    str2 = strFromJson;
                    list6 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70796p4.f283823a, true))).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    list7 = list2;
                case 16:
                    strFromJson = strFromJson;
                    header2 = header2;
                    list7 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70540i5.f282623a, false, 1, null))).fromJson(reader, customScalarAdapters);
            }
            if (listFromJson != null) {
                return new LodgingCategorizedUnit(strFromJson, header2, featureHeader, list3, list4, footerButton, footerText, listFromJson, expandoItemsCard, primaryHeader, secondaryHeader, tertiaryHeader, list5, lodgingReview, roomDifferentiators, list6, list7);
            }
            C46471f.m146418a(reader, "highlightedMessages");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingCategorizedUnit value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("unitId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getUnitId());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C70870r4.f284157a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("featureHeader");
        C46463b.m146338b(C46463b.m146339c(C70685m4.f283193a, true)).toJson(writer, customScalarAdapters, value.getFeatureHeader());
        writer.mo193593r0("baseFeatures");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70574j4.f282731a, false, 1, null))).toJson(writer, customScalarAdapters, value.m220223a());
        writer.mo193593r0("features");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70648l4.f283094a, true))).toJson(writer, customScalarAdapters, value.m220226d());
        writer.mo193593r0("footerButton");
        C46463b.m146338b(C46463b.m146339c(C70722n4.f283394a, true)).toJson(writer, customScalarAdapters, value.getFooterButton());
        writer.mo193593r0("footerText");
        C46463b.m146338b(C46463b.m146340d(C70759o4.f283657a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFooterText());
        writer.mo193593r0("highlightedMessages");
        C46463b.m146337a(C46463b.m146339c(C70907s4.f284314a, true)).toJson(writer, customScalarAdapters, value.m220231i());
        writer.mo193593r0("expandoItemsCard");
        C46463b.m146338b(C46463b.m146339c(C70611k4.f282929a, true)).toJson(writer, customScalarAdapters, value.getExpandoItemsCard());
        writer.mo193593r0("primaryHeader");
        C46463b.m146338b(C46463b.m146339c(C71129y4.f285045a, true)).toJson(writer, customScalarAdapters, value.getPrimaryHeader());
        writer.mo193593r0("secondaryHeader");
        C46463b.m146338b(C46463b.m146339c(C70350d5.f281836a, true)).toJson(writer, customScalarAdapters, value.getSecondaryHeader());
        writer.mo193593r0("tertiaryHeader");
        C46463b.m146338b(C46463b.m146339c(C70461g5.f282236a, true)).toJson(writer, customScalarAdapters, value.getTertiaryHeader());
        writer.mo193593r0("primarySelections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70239a5.f281391a, false, 1, null))).toJson(writer, customScalarAdapters, value.m220234l());
        writer.mo193593r0("lodgingReview");
        C46463b.m146338b(C46463b.m146339c(C71018v4.f284700a, true)).toJson(writer, customScalarAdapters, value.getLodgingReview());
        writer.mo193593r0("roomDifferentiators");
        C46463b.m146338b(C46463b.m146339c(C70313c5.f281651a, true)).toJson(writer, customScalarAdapters, value.getRoomDifferentiators());
        writer.mo193593r0("generatedHighlights");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C70796p4.f283823a, true))).toJson(writer, customScalarAdapters, value.m220229g());
        writer.mo193593r0("tnlFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70540i5.f282623a, false, 1, null))).toJson(writer, customScalarAdapters, value.m220238p());
    }
}
