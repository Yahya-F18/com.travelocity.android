package jo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jo.DiscoverySlimCard;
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

/* compiled from: DiscoverySlimCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljo/g8;", "Lma/a;", "Ljo/e8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljo/e8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljo/e8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.g8 */
/* loaded from: classes14.dex */
public final class C37419g8 implements InterfaceC46460a<DiscoverySlimCard> {

    /* renamed from: a */
    @NotNull
    public static final C37419g8 f143687a = new C37419g8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "graphic", "impressionTracking", "primary", "rightIcon", "secondaries");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DiscoverySlimCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DiscoverySlimCard.Action action = null;
        DiscoverySlimCard.Graphic graphic = null;
        DiscoverySlimCard.ImpressionTracking impressionTracking = null;
        String strFromJson = null;
        DiscoverySlimCard.RightIcon rightIcon = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                action = (DiscoverySlimCard.Action) C46463b.m146338b(C46463b.m146339c(C37407f8.f143652a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                graphic = (DiscoverySlimCard.Graphic) C46463b.m146338b(C46463b.m146339c(C37431h8.f143719a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                impressionTracking = (DiscoverySlimCard.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C37443i8.f143764a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                rightIcon = (DiscoverySlimCard.RightIcon) C46463b.m146338b(C46463b.m146339c(C37491m8.f143913a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C37503n8.f143948a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new DiscoverySlimCard(action, graphic, impressionTracking, strFromJson, rightIcon, listFromJson);
        }
        C46471f.m146418a(reader, "secondaries");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DiscoverySlimCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C37407f8.f143652a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C37431h8.f143719a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C37443i8.f143764a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0("primary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("rightIcon");
        C46463b.m146338b(C46463b.m146339c(C37491m8.f143913a, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(C46463b.m146339c(C37503n8.f143948a, true)).toJson(writer, customScalarAdapters, value.m111841f());
    }
}
