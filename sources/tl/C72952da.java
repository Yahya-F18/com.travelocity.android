package tl;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.RentalProtectionCard;

/* compiled from: RentalProtectionCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/da;", "Lma/a;", "Ltl/u9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/u9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/u9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.da */
/* loaded from: classes14.dex */
public final class C72952da implements InterfaceC46460a<RentalProtectionCard> {

    /* renamed from: a */
    @NotNull
    public static final C72952da f294488a = new C72952da();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "infos", "seeDetailsAction", "priceSummary", "pricePeriod", "offerBadge", "dialog", "selected", "clickAction");

    /* renamed from: c */
    public static final int f294490c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RentalProtectionCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        List listFromJson = null;
        RentalProtectionCard.SeeDetailsAction seeDetailsAction = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        RentalProtectionCard.OfferBadge offerBadge = null;
        RentalProtectionCard.Dialog dialog = null;
        RentalProtectionCard.ClickAction clickAction = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C72928ba.f294328a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson;
                    seeDetailsAction = (RentalProtectionCard.SeeDetailsAction) C46463b.m146339c(C72964ea.f294533a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson;
                    offerBadge = (RentalProtectionCard.OfferBadge) C46463b.m146338b(C46463b.m146339c(C72940ca.f294442a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bool = boolFromJson;
                    dialog = (RentalProtectionCard.Dialog) C46463b.m146340d(C73197y9.f295677a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    bool = boolFromJson;
                    clickAction = (RentalProtectionCard.ClickAction) C46463b.m146339c(C73164v9.f295404a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson;
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "infos");
                        throw new KotlinNothingValueException();
                    }
                    if (seeDetailsAction == null) {
                        C46471f.m146418a(reader, "seeDetailsAction");
                        throw new KotlinNothingValueException();
                    }
                    if (dialog == null) {
                        C46471f.m146418a(reader, "dialog");
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "selected");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = bool2.booleanValue();
                    if (clickAction != null) {
                        return new RentalProtectionCard(strFromJson, listFromJson, seeDetailsAction, strFromJson2, strFromJson3, offerBadge, dialog, zBooleanValue, clickAction);
                    }
                    C46471f.m146418a(reader, "clickAction");
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull RentalProtectionCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("infos");
        C46463b.m146337a(C46463b.m146340d(C72928ba.f294328a, false, 1, null)).toJson(writer, customScalarAdapters, value.m230438c());
        writer.mo193593r0("seeDetailsAction");
        C46463b.m146339c(C72964ea.f294533a, true).toJson(writer, customScalarAdapters, value.getSeeDetailsAction());
        writer.mo193593r0("priceSummary");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getPriceSummary());
        writer.mo193593r0("pricePeriod");
        c46496r0.toJson(writer, customScalarAdapters, value.getPricePeriod());
        writer.mo193593r0("offerBadge");
        C46463b.m146338b(C46463b.m146339c(C72940ca.f294442a, true)).toJson(writer, customScalarAdapters, value.getOfferBadge());
        writer.mo193593r0("dialog");
        C46463b.m146340d(C73197y9.f295677a, false, 1, null).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("selected");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSelected()));
        writer.mo193593r0("clickAction");
        C46463b.m146339c(C73164v9.f295404a, true).toJson(writer, customScalarAdapters, value.getClickAction());
    }
}
