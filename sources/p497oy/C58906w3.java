package p497oy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.el0;
import nd0.C54467n9;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/w3;", "Lma/a;", "Loy/c1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/c1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/c1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.w3 */
/* loaded from: classes15.dex */
public final class C58906w3 implements InterfaceC46460a<LodgingCard> {

    /* renamed from: a */
    @NotNull
    public static final C58906w3 f234149a = new C58906w3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "callOut", "featuredHeader", "cardBackgroundTheme", "cardLink", "impressionAnalytics", "headingSection", "dateSection", "summarySections", "footerActions", "mediaSection", "renderAnalytics", "priceSection", "compareSection", "clickActionId", "shoppingInvokeFunctionParams", "shoppingJoinListContainer", "contents", "adaptexSuccessActionTracking", "footer", "tnlFields");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0033. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        List list;
        LodgingCard.CallOut callOut;
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        LodgingCard.CallOut callOut2 = null;
        LodgingCard.FeaturedHeader featuredHeader = null;
        el0 el0Var = null;
        LodgingCard.CardLink cardLink = null;
        LodgingCard.ImpressionAnalytics impressionAnalytics = null;
        LodgingCard.HeadingSection headingSection = null;
        LodgingCard.DateSection dateSection = null;
        List listFromJson = null;
        List listFromJson2 = null;
        LodgingCard.MediaSection mediaSection = null;
        LodgingCard.RenderAnalytics renderAnalytics = null;
        LodgingCard.PriceSection priceSection = null;
        LodgingCard.CompareSection compareSection = null;
        String strFromJson2 = null;
        List list2 = null;
        LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer = null;
        List list3 = null;
        List list4 = null;
        LodgingCard.Footer footer = null;
        List list5 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    callOut2 = callOut2;
                case 1:
                    list = list5;
                    callOut2 = (LodgingCard.CallOut) C46463b.m146338b(C46463b.m146340d(C58551c3.f232965a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = strFromJson;
                    list5 = list;
                case 2:
                    callOut = callOut2;
                    list = list5;
                    str = strFromJson;
                    featuredHeader = (LodgingCard.FeaturedHeader) C46463b.m146338b(C46463b.m146340d(C58694k3.f233389a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    callOut2 = callOut;
                    list5 = list;
                case 3:
                    callOut = callOut2;
                    list = list5;
                    el0Var = (el0) C46463b.m146338b(C54467n9.f216867a).fromJson(reader, customScalarAdapters);
                    callOut2 = callOut;
                    list5 = list;
                case 4:
                    callOut = callOut2;
                    list = list5;
                    str = strFromJson;
                    cardLink = (LodgingCard.CardLink) C46463b.m146338b(C46463b.m146340d(C58569d3.f233025a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    callOut2 = callOut;
                    list5 = list;
                case 5:
                    callOut = callOut2;
                    list = list5;
                    str = strFromJson;
                    impressionAnalytics = (LodgingCard.ImpressionAnalytics) C46463b.m146338b(C46463b.m146340d(C58855t3.f233943a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    callOut2 = callOut;
                    list5 = list;
                case 6:
                    callOut = callOut2;
                    list = list5;
                    str = strFromJson;
                    headingSection = (LodgingCard.HeadingSection) C46463b.m146338b(C46463b.m146340d(C58820r3.f233845a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    callOut2 = callOut;
                    list5 = list;
                case 7:
                    list = list5;
                    dateSection = (LodgingCard.DateSection) C46463b.m146338b(C46463b.m146339c(C58623g3.f233187a, true)).fromJson(reader, customScalarAdapters);
                    list5 = list;
                case 8:
                    list = list5;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C58821r4.f233847a, true)).fromJson(reader, customScalarAdapters);
                    list5 = list;
                case 9:
                    list = list5;
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C58748n3.f233605a, true)).fromJson(reader, customScalarAdapters);
                    list5 = list;
                case 10:
                    list = list5;
                    mediaSection = (LodgingCard.MediaSection) C46463b.m146339c(C58923x3.f234193a, true).fromJson(reader, customScalarAdapters);
                    list5 = list;
                case 11:
                    list = list5;
                    renderAnalytics = (LodgingCard.RenderAnalytics) C46463b.m146338b(C46463b.m146339c(C58713l4.f233448a, true)).fromJson(reader, customScalarAdapters);
                    list5 = list;
                case 12:
                    list = list5;
                    priceSection = (LodgingCard.PriceSection) C46463b.m146338b(C46463b.m146339c(C58677j4.f233338a, true)).fromJson(reader, customScalarAdapters);
                    list5 = list;
                case 13:
                    list = list5;
                    compareSection = (LodgingCard.CompareSection) C46463b.m146338b(C46463b.m146339c(C58587e3.f233085a, true)).fromJson(reader, customScalarAdapters);
                    list5 = list;
                case 14:
                    list = list5;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    list5 = list;
                case 15:
                    list = list5;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58767o4.f233677a, true))).fromJson(reader, customScalarAdapters);
                    list5 = list;
                case 16:
                    callOut = callOut2;
                    list = list5;
                    str = strFromJson;
                    shoppingJoinListContainer = (LodgingCard.ShoppingJoinListContainer) C46463b.m146338b(C46463b.m146340d(C58785p4.f233746a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    callOut2 = callOut;
                    list5 = list;
                case 17:
                    list = list5;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58605f3.f233123a, true))).fromJson(reader, customScalarAdapters);
                    list5 = list;
                case 18:
                    callOut = callOut2;
                    List list6 = list5;
                    str = strFromJson;
                    list = list6;
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58888v2.f234034a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    callOut2 = callOut;
                    list5 = list;
                case 19:
                    List list7 = list5;
                    footer = (LodgingCard.Footer) C46463b.m146338b(C46463b.m146339c(C58730m3.f233503a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = strFromJson;
                    list5 = list7;
                case 20:
                    strFromJson = strFromJson;
                    callOut2 = callOut2;
                    list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58839s4.f233900a, false, 1, null))).fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "id");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "summarySections");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 == null) {
                C46471f.m146418a(reader, "footerActions");
                throw new KotlinNothingValueException();
            }
            if (mediaSection != null) {
                return new LodgingCard(strFromJson, callOut2, featuredHeader, el0Var, cardLink, impressionAnalytics, headingSection, dateSection, listFromJson, listFromJson2, mediaSection, renderAnalytics, priceSection, compareSection, strFromJson2, list2, shoppingJoinListContainer, list3, list4, footer, list5);
            }
            C46471f.m146418a(reader, "mediaSection");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("callOut");
        C46463b.m146338b(C46463b.m146340d(C58551c3.f232965a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCallOut());
        writer.mo193593r0("featuredHeader");
        C46463b.m146338b(C46463b.m146340d(C58694k3.f233389a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFeaturedHeader());
        writer.mo193593r0("cardBackgroundTheme");
        C46463b.m146338b(C54467n9.f216867a).toJson(writer, customScalarAdapters, value.getCardBackgroundTheme());
        writer.mo193593r0("cardLink");
        C46463b.m146338b(C46463b.m146340d(C58569d3.f233025a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCardLink());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146340d(C58855t3.f233943a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("headingSection");
        C46463b.m146338b(C46463b.m146340d(C58820r3.f233845a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHeadingSection());
        writer.mo193593r0("dateSection");
        C46463b.m146338b(C46463b.m146339c(C58623g3.f233187a, true)).toJson(writer, customScalarAdapters, value.getDateSection());
        writer.mo193593r0("summarySections");
        C46463b.m146337a(C46463b.m146339c(C58821r4.f233847a, true)).toJson(writer, customScalarAdapters, value.m183021v());
        writer.mo193593r0("footerActions");
        C46463b.m146337a(C46463b.m146339c(C58748n3.f233605a, true)).toJson(writer, customScalarAdapters, value.m183012m());
        writer.mo193593r0("mediaSection");
        C46463b.m146339c(C58923x3.f234193a, true).toJson(writer, customScalarAdapters, value.getMediaSection());
        writer.mo193593r0("renderAnalytics");
        C46463b.m146338b(C46463b.m146339c(C58713l4.f233448a, true)).toJson(writer, customScalarAdapters, value.getRenderAnalytics());
        writer.mo193593r0("priceSection");
        C46463b.m146338b(C46463b.m146339c(C58677j4.f233338a, true)).toJson(writer, customScalarAdapters, value.getPriceSection());
        writer.mo193593r0("compareSection");
        C46463b.m146338b(C46463b.m146339c(C58587e3.f233085a, true)).toJson(writer, customScalarAdapters, value.getCompareSection());
        writer.mo193593r0("clickActionId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getClickActionId());
        writer.mo193593r0("shoppingInvokeFunctionParams");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58767o4.f233677a, true))).toJson(writer, customScalarAdapters, value.m183019t());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146338b(C46463b.m146340d(C58785p4.f233746a, false, 1, null)).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
        writer.mo193593r0("contents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58605f3.f233123a, true))).toJson(writer, customScalarAdapters, value.m183008i());
        writer.mo193593r0("adaptexSuccessActionTracking");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58888v2.f234034a, false, 1, null))).toJson(writer, customScalarAdapters, value.m183002c());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146339c(C58730m3.f233503a, true)).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("tnlFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58839s4.f233900a, false, 1, null))).toJson(writer, customScalarAdapters, value.m183022w());
    }
}
