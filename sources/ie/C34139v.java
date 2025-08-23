package ie;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ie.EgdsRoomsTravelerSelector;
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

/* compiled from: EgdsRoomsTravelerSelectorImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lie/v;", "Lma/a;", "Lie/r;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lie/r;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lie/r;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie.v */
/* loaded from: classes12.dex */
public final class C34139v implements InterfaceC46460a<EgdsRoomsTravelerSelector> {

    /* renamed from: a */
    @NotNull
    public static final C34139v f129637a = new C34139v();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("addAnotherRoomButton", "doneButton", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "egdsElementId", "infantSeatSelection", "maxRoomCount", ShareLogConstants.ROOMS, "validations");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsRoomsTravelerSelector fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsRoomsTravelerSelector.AddAnotherRoomButton addAnotherRoomButton = null;
        EgdsRoomsTravelerSelector.DoneButton doneButton = null;
        EgdsRoomsTravelerSelector.CloseButton closeButton = null;
        String strFromJson = null;
        EgdsRoomsTravelerSelector.InfantSeatSelection infantSeatSelection = null;
        Integer numFromJson = null;
        List listFromJson = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    addAnotherRoomButton = (EgdsRoomsTravelerSelector.AddAnotherRoomButton) C46463b.m146339c(C34133s.f129624a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    doneButton = (EgdsRoomsTravelerSelector.DoneButton) C46463b.m146339c(C34137u.f129633a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    closeButton = (EgdsRoomsTravelerSelector.CloseButton) C46463b.m146339c(C34135t.f129628a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    infantSeatSelection = (EgdsRoomsTravelerSelector.InfantSeatSelection) C46463b.m146338b(C46463b.m146339c(C34141w.f129654a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C34145y.f129662a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C34147z.f129668a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (addAnotherRoomButton == null) {
                        C46471f.m146418a(reader, "addAnotherRoomButton");
                        throw new KotlinNothingValueException();
                    }
                    if (doneButton == null) {
                        C46471f.m146418a(reader, "doneButton");
                        throw new KotlinNothingValueException();
                    }
                    if (closeButton == null) {
                        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new EgdsRoomsTravelerSelector(addAnotherRoomButton, doneButton, closeButton, strFromJson, infantSeatSelection, numFromJson, listFromJson, list);
                    }
                    C46471f.m146418a(reader, ShareLogConstants.ROOMS);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsRoomsTravelerSelector value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("addAnotherRoomButton");
        C46463b.m146339c(C34133s.f129624a, true).toJson(writer, customScalarAdapters, value.getAddAnotherRoomButton());
        writer.mo193593r0("doneButton");
        C46463b.m146339c(C34137u.f129633a, true).toJson(writer, customScalarAdapters, value.getDoneButton());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        C46463b.m146339c(C34135t.f129628a, true).toJson(writer, customScalarAdapters, value.getCloseButton());
        writer.mo193593r0("egdsElementId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("infantSeatSelection");
        C46463b.m146338b(C46463b.m146339c(C34141w.f129654a, true)).toJson(writer, customScalarAdapters, value.getInfantSeatSelection());
        writer.mo193593r0("maxRoomCount");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getMaxRoomCount());
        writer.mo193593r0(ShareLogConstants.ROOMS);
        C46463b.m146337a(C46463b.m146339c(C34145y.f129662a, true)).toJson(writer, customScalarAdapters, value.m101664g());
        writer.mo193593r0("validations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C34147z.f129668a, true))).toJson(writer, customScalarAdapters, value.m101665h());
    }
}
