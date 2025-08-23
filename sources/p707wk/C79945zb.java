package p707wk;

import com.expedia.communications.Constants;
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
import p707wk.Offers;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: OffersImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/zb;", "Lma/a;", "Lwk/cb$v;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/cb$v;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/cb$v;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.zb */
/* loaded from: classes13.dex */
public final class C79945zb implements InterfaceC46460a<Offers.PriceDetails> {

    /* renamed from: a */
    @NotNull
    public static final C79945zb f329947a = new C79945zb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badge", Constants.INBOX_DETAILS_TITLE, "footer", "lineItems", "priceDisplay", "totalTitle");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Offers.PriceDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Offers.Badge badge = null;
        String strFromJson = null;
        List list = null;
        List listFromJson = null;
        Offers.PriceDisplay priceDisplay = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                badge = (Offers.Badge) C46463b.m146338b(C46463b.m146339c(C79646db.f328717a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C79800ob.f329298a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C79854sb.f329620a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                priceDisplay = (Offers.PriceDisplay) C46463b.m146340d(C79605ac.f328475a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, Constants.INBOX_DETAILS_TITLE);
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "lineItems");
            throw new KotlinNothingValueException();
        }
        if (priceDisplay == null) {
            C46471f.m146418a(reader, "priceDisplay");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new Offers.PriceDetails(badge, strFromJson, list, listFromJson, priceDisplay, strFromJson2);
        }
        C46471f.m146418a(reader, "totalTitle");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull Offers.PriceDetails value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C79646db.f328717a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0(Constants.INBOX_DETAILS_TITLE);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDetailsTitle());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C79800ob.f329298a, true))).toJson(writer, customScalarAdapters, value.m251104c());
        writer.mo193593r0("lineItems");
        C46463b.m146337a(C46463b.m146340d(C79854sb.f329620a, false, 1, null)).toJson(writer, customScalarAdapters, value.m251105d());
        writer.mo193593r0("priceDisplay");
        C46463b.m146340d(C79605ac.f328475a, false, 1, null).toJson(writer, customScalarAdapters, value.getPriceDisplay());
        writer.mo193593r0("totalTitle");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTotalTitle());
    }
}
