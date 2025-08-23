package re;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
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
import re.PackageCard;

/* compiled from: PackageCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/x80;", "Lma/a;", "Lre/z70;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/z70;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/z70;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class x80 implements InterfaceC46460a<PackageCard> {

    /* renamed from: a */
    @NotNull
    public static final x80 f261004a = new x80();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ConditionArgument.JSON_PROPERTY_IDENTIFIER, "bundleDetails", "mediaSection", "priceSection", "cardAction", "impressionAnalytics", Constants.HOTEL_FILTER_ACCESSIBILITY, "headerSection");

    /* renamed from: c */
    public static final int f261006c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackageCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        PackageCard.MediaSection mediaSection = null;
        PackageCard.PriceSection priceSection = null;
        PackageCard.CardAction cardAction = null;
        PackageCard.ImpressionAnalytics impressionAnalytics = null;
        String strFromJson2 = null;
        PackageCard.HeaderSection headerSection = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(p80.f259161a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    mediaSection = (PackageCard.MediaSection) C46463b.m146340d(u80.f260296a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    priceSection = (PackageCard.PriceSection) C46463b.m146339c(y80.f261190a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    cardAction = (PackageCard.CardAction) C46463b.m146338b(C46463b.m146339c(q80.f259403a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    impressionAnalytics = (PackageCard.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(t80.f260063a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    headerSection = (PackageCard.HeaderSection) C46463b.m146338b(C46463b.m146339c(s80.f259807a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "bundleDetails");
                        throw new KotlinNothingValueException();
                    }
                    if (mediaSection == null) {
                        C46471f.m146418a(reader, "mediaSection");
                        throw new KotlinNothingValueException();
                    }
                    if (priceSection == null) {
                        C46471f.m146418a(reader, "priceSection");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new PackageCard(strFromJson, listFromJson, mediaSection, priceSection, cardAction, impressionAnalytics, strFromJson2, headerSection);
                    }
                    C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackageCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0("bundleDetails");
        C46463b.m146337a(C46463b.m146339c(p80.f259161a, true)).toJson(writer, customScalarAdapters, value.m204154b());
        writer.mo193593r0("mediaSection");
        C46463b.m146340d(u80.f260296a, false, 1, null).toJson(writer, customScalarAdapters, value.getMediaSection());
        writer.mo193593r0("priceSection");
        C46463b.m146339c(y80.f261190a, true).toJson(writer, customScalarAdapters, value.getPriceSection());
        writer.mo193593r0("cardAction");
        C46463b.m146338b(C46463b.m146339c(q80.f259403a, true)).toJson(writer, customScalarAdapters, value.getCardAction());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(t80.f260063a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("headerSection");
        C46463b.m146338b(C46463b.m146339c(s80.f259807a, true)).toJson(writer, customScalarAdapters, value.getHeaderSection());
    }
}
