package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.kt3;
import nd0.C54012av;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsImageSlimCard;

/* compiled from: TripsImageSlimCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/ad;", "Lma/a;", "Ls30/pc;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/pc;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/pc;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ad */
/* loaded from: classes16.dex */
public final class C67186ad implements InterfaceC46460a<TripsImageSlimCard> {

    /* renamed from: a */
    @NotNull
    public static final C67186ad f268887a = new C67186ad();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "secondaries", "thumbnail", "badges", "badgeList", "primaryAction", "priceAlertToggle", "itemPricePrimer", "secondaryAction", "impressionTracking", "state", "cardIcon", "signal");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsImageSlimCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        TripsImageSlimCard.Thumbnail thumbnail = null;
        List list2 = null;
        List list3 = null;
        TripsImageSlimCard.PrimaryAction primaryAction = null;
        TripsImageSlimCard.PriceAlertToggle priceAlertToggle = null;
        TripsImageSlimCard.ItemPricePrimer itemPricePrimer = null;
        TripsImageSlimCard.SecondaryAction secondaryAction = null;
        TripsImageSlimCard.ImpressionTracking impressionTracking = null;
        kt3 kt3Var = null;
        TripsImageSlimCard.CardIcon cardIcon = null;
        TripsImageSlimCard.Signal signal = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    thumbnail = (TripsImageSlimCard.Thumbnail) C46463b.m146338b(C46463b.m146339c(C67869zc.f271341a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67626qc.f270496a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67653rc.f270590a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    primaryAction = (TripsImageSlimCard.PrimaryAction) C46463b.m146338b(C46463b.m146339c(C67788wc.f271125a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    priceAlertToggle = (TripsImageSlimCard.PriceAlertToggle) C46463b.m146338b(C46463b.m146339c(C67761vc.f271039a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    itemPricePrimer = (TripsImageSlimCard.ItemPricePrimer) C46463b.m146338b(C46463b.m146339c(C67734uc.f270841a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    secondaryAction = (TripsImageSlimCard.SecondaryAction) C46463b.m146338b(C46463b.m146339c(C67815xc.f271201a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    impressionTracking = (TripsImageSlimCard.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C67707tc.f270756a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    kt3Var = (kt3) C46463b.m146338b(C54012av.f216399a).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    cardIcon = (TripsImageSlimCard.CardIcon) C46463b.m146338b(C46463b.m146339c(C67680sc.f270671a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    signal = (TripsImageSlimCard.Signal) C46463b.m146338b(C46463b.m146339c(C67842yc.f271262a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new TripsImageSlimCard(strFromJson, list, thumbnail, list2, list3, primaryAction, priceAlertToggle, itemPricePrimer, secondaryAction, impressionTracking, kt3Var, cardIcon, signal);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsImageSlimCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m212052i());
        writer.mo193593r0("thumbnail");
        C46463b.m146338b(C46463b.m146339c(C67869zc.f271341a, true)).toJson(writer, customScalarAdapters, value.getThumbnail());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67626qc.f270496a, true))).toJson(writer, customScalarAdapters, value.m212045b());
        writer.mo193593r0("badgeList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67653rc.f270590a, true))).toJson(writer, customScalarAdapters, value.m212044a());
        writer.mo193593r0("primaryAction");
        C46463b.m146338b(C46463b.m146339c(C67788wc.f271125a, true)).toJson(writer, customScalarAdapters, value.getPrimaryAction());
        writer.mo193593r0("priceAlertToggle");
        C46463b.m146338b(C46463b.m146339c(C67761vc.f271039a, true)).toJson(writer, customScalarAdapters, value.getPriceAlertToggle());
        writer.mo193593r0("itemPricePrimer");
        C46463b.m146338b(C46463b.m146339c(C67734uc.f270841a, true)).toJson(writer, customScalarAdapters, value.getItemPricePrimer());
        writer.mo193593r0("secondaryAction");
        C46463b.m146338b(C46463b.m146339c(C67815xc.f271201a, true)).toJson(writer, customScalarAdapters, value.getSecondaryAction());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C67707tc.f270756a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0("state");
        C46463b.m146338b(C54012av.f216399a).toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("cardIcon");
        C46463b.m146338b(C46463b.m146339c(C67680sc.f270671a, true)).toJson(writer, customScalarAdapters, value.getCardIcon());
        writer.mo193593r0("signal");
        C46463b.m146338b(C46463b.m146339c(C67842yc.f271262a, true)).toJson(writer, customScalarAdapters, value.getSignal());
    }
}
