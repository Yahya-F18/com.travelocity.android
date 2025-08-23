package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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
import md0.zl2;
import nd0.C54041bn;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsSaveItemToTripAction;

/* compiled from: TripsSaveItemToTripActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/al;", "Lma/a;", "Ls30/pk$k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/pk$k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/pk$k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.al */
/* loaded from: classes16.dex */
public final class C67194al implements InterfaceC46460a<TripsSaveItemToTripAction.SaveItemInput> {

    /* renamed from: a */
    @NotNull
    public static final C67194al f268915a = new C67194al();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(C20314k.a.f69536h, "itemId", "pageLocation", "subscriptionAttributes", "tripItem");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsSaveItemToTripAction.SaveItemInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsSaveItemToTripAction.Attributes attributes = null;
        String strFromJson = null;
        zl2 zl2Var = null;
        TripsSaveItemToTripAction.SubscriptionAttributes subscriptionAttributes = null;
        TripsSaveItemToTripAction.TripItem tripItem = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                attributes = (TripsSaveItemToTripAction.Attributes) C46463b.m146338b(C46463b.m146339c(C67661rk.f270607a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                zl2Var = (zl2) C46463b.m146338b(C54041bn.f216429a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                subscriptionAttributes = (TripsSaveItemToTripAction.SubscriptionAttributes) C46463b.m146338b(C46463b.m146340d(C67278dl.f269204a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                tripItem = (TripsSaveItemToTripAction.TripItem) C46463b.m146338b(C46463b.m146340d(C67333fl.f269434a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson != null) {
            return new TripsSaveItemToTripAction.SaveItemInput(attributes, strFromJson, zl2Var, subscriptionAttributes, tripItem);
        }
        C46471f.m146418a(reader, "itemId");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsSaveItemToTripAction.SaveItemInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(C20314k.a.f69536h);
        C46463b.m146338b(C46463b.m146339c(C67661rk.f270607a, true)).toJson(writer, customScalarAdapters, value.getAttributes());
        writer.mo193593r0("itemId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getItemId());
        writer.mo193593r0("pageLocation");
        C46463b.m146338b(C54041bn.f216429a).toJson(writer, customScalarAdapters, value.getPageLocation());
        writer.mo193593r0("subscriptionAttributes");
        C46463b.m146338b(C46463b.m146340d(C67278dl.f269204a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSubscriptionAttributes());
        writer.mo193593r0("tripItem");
        C46463b.m146338b(C46463b.m146340d(C67333fl.f269434a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTripItem());
    }
}
