package p720wy;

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
import p685vy.PropertyPriceSummaryQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyPriceSummaryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwy/o;", "Lma/a;", "Lvy/b$m;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lvy/b$m;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lvy/b$m;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wy.o */
/* loaded from: classes15.dex */
public final class C81066o implements InterfaceC46460a<PropertyPriceSummaryQuery.PropertyOffers> {

    /* renamed from: a */
    @NotNull
    public static final C81066o f334852a = new C81066o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("singleUnitOffer", "stickyBar", "singleUnitOfferDialog", "listingsHeader", "lodgingOneKeyBurnSwitch", "tnlFields");

    /* renamed from: c */
    public static final int f334854c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyPriceSummaryQuery.PropertyOffers fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertyPriceSummaryQuery.SingleUnitOffer singleUnitOffer = null;
        PropertyPriceSummaryQuery.StickyBar stickyBar = null;
        PropertyPriceSummaryQuery.SingleUnitOfferDialog singleUnitOfferDialog = null;
        PropertyPriceSummaryQuery.ListingsHeader listingsHeader = null;
        PropertyPriceSummaryQuery.LodgingOneKeyBurnSwitch lodgingOneKeyBurnSwitch = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                singleUnitOffer = (PropertyPriceSummaryQuery.SingleUnitOffer) C46463b.m146338b(C46463b.m146340d(C81069r.f334861a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                stickyBar = (PropertyPriceSummaryQuery.StickyBar) C46463b.m146338b(C46463b.m146340d(C81071t.f334867a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                singleUnitOfferDialog = (PropertyPriceSummaryQuery.SingleUnitOfferDialog) C46463b.m146338b(C46463b.m146340d(C81070s.f334864a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listingsHeader = (PropertyPriceSummaryQuery.ListingsHeader) C46463b.m146340d(C81060i.f334834a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                lodgingOneKeyBurnSwitch = (PropertyPriceSummaryQuery.LodgingOneKeyBurnSwitch) C46463b.m146338b(C46463b.m146340d(C81061j.f334837a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C81074w.f334876a, false, 1, null))).fromJson(reader, customScalarAdapters);
            }
        }
        if (listingsHeader != null) {
            return new PropertyPriceSummaryQuery.PropertyOffers(singleUnitOffer, stickyBar, singleUnitOfferDialog, listingsHeader, lodgingOneKeyBurnSwitch, list);
        }
        C46471f.m146418a(reader, "listingsHeader");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyPriceSummaryQuery.PropertyOffers value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("singleUnitOffer");
        C46463b.m146338b(C46463b.m146340d(C81069r.f334861a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSingleUnitOffer());
        writer.mo193593r0("stickyBar");
        C46463b.m146338b(C46463b.m146340d(C81071t.f334867a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStickyBar());
        writer.mo193593r0("singleUnitOfferDialog");
        C46463b.m146338b(C46463b.m146340d(C81070s.f334864a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSingleUnitOfferDialog());
        writer.mo193593r0("listingsHeader");
        C46463b.m146340d(C81060i.f334834a, false, 1, null).toJson(writer, customScalarAdapters, value.getListingsHeader());
        writer.mo193593r0("lodgingOneKeyBurnSwitch");
        C46463b.m146338b(C46463b.m146340d(C81061j.f334837a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLodgingOneKeyBurnSwitch());
        writer.mo193593r0("tnlFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C81074w.f334876a, false, 1, null))).toJson(writer, customScalarAdapters, value.m246687f());
    }
}
