package jo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jo.GenericDismissibleDiscoveryCard;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.el0;
import nd0.C54467n9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: GenericDismissibleDiscoveryCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljo/y9;", "Lma/a;", "Ljo/q9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljo/q9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljo/q9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.y9 */
/* loaded from: classes14.dex */
public final class C37628y9 implements InterfaceC46460a<GenericDismissibleDiscoveryCard> {

    /* renamed from: a */
    @NotNull
    public static final C37628y9 f144416a = new C37628y9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("backgroundTheme", "cardContext", "detailedContent", "dismiss", "graphic", "impressionAnalytics", "impressionTracking", "primary", "secondaries");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GenericDismissibleDiscoveryCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        el0 el0Var = null;
        GenericDismissibleDiscoveryCard.CardContext cardContext = null;
        GenericDismissibleDiscoveryCard.DetailedContent detailedContent = null;
        GenericDismissibleDiscoveryCard.Dismiss dismiss = null;
        GenericDismissibleDiscoveryCard.Graphic graphic = null;
        String str = null;
        GenericDismissibleDiscoveryCard.ImpressionTracking impressionTracking = null;
        String strFromJson = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    el0Var = (el0) C46463b.m146338b(C54467n9.f216867a).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    cardContext = (GenericDismissibleDiscoveryCard.CardContext) C46463b.m146338b(C46463b.m146339c(C37595v9.f144283a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    detailedContent = (GenericDismissibleDiscoveryCard.DetailedContent) C46463b.m146338b(C46463b.m146339c(C37606w9.f144318a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    dismiss = (GenericDismissibleDiscoveryCard.Dismiss) C46463b.m146338b(C46463b.m146340d(C37617x9.f144361a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    graphic = (GenericDismissibleDiscoveryCard.Graphic) C46463b.m146338b(C46463b.m146339c(C37639z9.f144438a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    impressionTracking = (GenericDismissibleDiscoveryCard.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C37349aa.f143413a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C37361ba.f143488a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new GenericDismissibleDiscoveryCard(el0Var, cardContext, detailedContent, dismiss, graphic, str, impressionTracking, strFromJson, listFromJson);
                    }
                    C46471f.m146418a(reader, "secondaries");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull GenericDismissibleDiscoveryCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("backgroundTheme");
        C46463b.m146338b(C54467n9.f216867a).toJson(writer, customScalarAdapters, value.getBackgroundTheme());
        writer.mo193593r0("cardContext");
        C46463b.m146338b(C46463b.m146339c(C37595v9.f144283a, true)).toJson(writer, customScalarAdapters, value.getCardContext());
        writer.mo193593r0("detailedContent");
        C46463b.m146338b(C46463b.m146339c(C37606w9.f144318a, true)).toJson(writer, customScalarAdapters, value.getDetailedContent());
        writer.mo193593r0("dismiss");
        C46463b.m146338b(C46463b.m146340d(C37617x9.f144361a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDismiss());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C37639z9.f144438a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C37349aa.f143413a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0("primary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(C46463b.m146339c(C37361ba.f143488a, true)).toJson(writer, customScalarAdapters, value.m112294i());
    }
}
