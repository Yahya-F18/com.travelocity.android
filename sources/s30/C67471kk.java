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
import s30.TripsSaveItem;

/* compiled from: TripsSaveItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/kk;", "Lma/a;", "Ls30/zj;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/zj;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/zj;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.kk */
/* loaded from: classes16.dex */
public final class C67471kk implements InterfaceC46460a<TripsSaveItem> {

    /* renamed from: a */
    @NotNull
    public static final C67471kk f269991a = new C67471kk();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(C20314k.a.f69536h, "initialChecked", "itemId", "remove", "save", "source", "subscriptionAttributes", "viewType", "coachmark");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsSaveItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        TripsSaveItem.Attributes attributes = null;
        String strFromJson = null;
        TripsSaveItem.Remove remove = null;
        TripsSaveItem.Save save = null;
        zl2 zl2VarFromJson = null;
        TripsSaveItem.SubscriptionAttributes subscriptionAttributes = null;
        TripsSaveItem.ViewType viewType = null;
        TripsSaveItem.Coachmark coachmark = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    attributes = (TripsSaveItem.Attributes) C46463b.m146338b(C46463b.m146339c(C67332fk.f269432a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 2:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson;
                    remove = (TripsSaveItem.Remove) C46463b.m146339c(C67388hk.f269693a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson;
                    save = (TripsSaveItem.Save) C46463b.m146339c(C67415ik.f269776a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson;
                    zl2VarFromJson = C54041bn.f216429a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bool = boolFromJson;
                    subscriptionAttributes = (TripsSaveItem.SubscriptionAttributes) C46463b.m146338b(C46463b.m146340d(C67443jk.f269902a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson;
                    viewType = (TripsSaveItem.ViewType) C46463b.m146338b(C46463b.m146339c(C67499lk.f270063a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    bool = boolFromJson;
                    coachmark = (TripsSaveItem.Coachmark) C46463b.m146338b(C46463b.m146339c(C67360gk.f269587a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson;
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "initialChecked");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = bool2.booleanValue();
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "itemId");
                        throw new KotlinNothingValueException();
                    }
                    if (remove == null) {
                        C46471f.m146418a(reader, "remove");
                        throw new KotlinNothingValueException();
                    }
                    if (save == null) {
                        C46471f.m146418a(reader, "save");
                        throw new KotlinNothingValueException();
                    }
                    if (zl2VarFromJson != null) {
                        return new TripsSaveItem(attributes, zBooleanValue, strFromJson, remove, save, zl2VarFromJson, subscriptionAttributes, viewType, coachmark);
                    }
                    C46471f.m146418a(reader, "source");
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsSaveItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(C20314k.a.f69536h);
        C46463b.m146338b(C46463b.m146339c(C67332fk.f269432a, true)).toJson(writer, customScalarAdapters, value.getAttributes());
        writer.mo193593r0("initialChecked");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getInitialChecked()));
        writer.mo193593r0("itemId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getItemId());
        writer.mo193593r0("remove");
        C46463b.m146339c(C67388hk.f269693a, true).toJson(writer, customScalarAdapters, value.getRemove());
        writer.mo193593r0("save");
        C46463b.m146339c(C67415ik.f269776a, true).toJson(writer, customScalarAdapters, value.getSave());
        writer.mo193593r0("source");
        C54041bn.f216429a.toJson(writer, customScalarAdapters, value.getSource());
        writer.mo193593r0("subscriptionAttributes");
        C46463b.m146338b(C46463b.m146340d(C67443jk.f269902a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSubscriptionAttributes());
        writer.mo193593r0("viewType");
        C46463b.m146338b(C46463b.m146339c(C67499lk.f270063a, true)).toJson(writer, customScalarAdapters, value.getViewType());
        writer.mo193593r0("coachmark");
        C46463b.m146338b(C46463b.m146339c(C67360gk.f269587a, true)).toJson(writer, customScalarAdapters, value.getCoachmark());
    }
}
