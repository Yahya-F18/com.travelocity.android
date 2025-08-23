package ie;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ie.EgdsTravelerSelectorRoom;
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

/* compiled from: EgdsTravelerSelectorRoomImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lie/o0;", "Lma/a;", "Lie/l0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lie/l0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lie/l0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie.o0 */
/* loaded from: classes12.dex */
public final class C34126o0 implements InterfaceC46460a<EgdsTravelerSelectorRoom> {

    /* renamed from: a */
    @NotNull
    public static final C34126o0 f129590a = new C34126o0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("adults", "children", "infants", PillElement.JSON_PROPERTY_LABEL, "removeRoomButton", "travelerNote");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsTravelerSelectorRoom fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsTravelerSelectorRoom.Adults adults = null;
        EgdsTravelerSelectorRoom.Children children = null;
        EgdsTravelerSelectorRoom.Infants infants = null;
        EgdsTravelerSelectorRoom.Label label = null;
        EgdsTravelerSelectorRoom.RemoveRoomButton removeRoomButton = null;
        EgdsTravelerSelectorRoom.TravelerNote travelerNote = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                adults = (EgdsTravelerSelectorRoom.Adults) C46463b.m146339c(C34122m0.f129582a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                children = (EgdsTravelerSelectorRoom.Children) C46463b.m146339c(C34124n0.f129586a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                infants = (EgdsTravelerSelectorRoom.Infants) C46463b.m146338b(C46463b.m146339c(C34128p0.f129593a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                label = (EgdsTravelerSelectorRoom.Label) C46463b.m146339c(C34130q0.f129597a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                removeRoomButton = (EgdsTravelerSelectorRoom.RemoveRoomButton) C46463b.m146338b(C46463b.m146339c(C34132r0.f129622a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                travelerNote = (EgdsTravelerSelectorRoom.TravelerNote) C46463b.m146338b(C46463b.m146339c(C34134s0.f129626a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (adults == null) {
            C46471f.m146418a(reader, "adults");
            throw new KotlinNothingValueException();
        }
        if (children == null) {
            C46471f.m146418a(reader, "children");
            throw new KotlinNothingValueException();
        }
        if (label != null) {
            return new EgdsTravelerSelectorRoom(adults, children, infants, label, removeRoomButton, travelerNote);
        }
        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsTravelerSelectorRoom value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("adults");
        C46463b.m146339c(C34122m0.f129582a, true).toJson(writer, customScalarAdapters, value.getAdults());
        writer.mo193593r0("children");
        C46463b.m146339c(C34124n0.f129586a, true).toJson(writer, customScalarAdapters, value.getChildren());
        writer.mo193593r0("infants");
        C46463b.m146338b(C46463b.m146339c(C34128p0.f129593a, true)).toJson(writer, customScalarAdapters, value.getInfants());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.m146339c(C34130q0.f129597a, true).toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("removeRoomButton");
        C46463b.m146338b(C46463b.m146339c(C34132r0.f129622a, true)).toJson(writer, customScalarAdapters, value.getRemoveRoomButton());
        writer.mo193593r0("travelerNote");
        C46463b.m146338b(C46463b.m146339c(C34134s0.f129626a, true)).toJson(writer, customScalarAdapters, value.getTravelerNote());
    }
}
