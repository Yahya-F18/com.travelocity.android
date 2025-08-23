package p183dn;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p183dn.DestinationRecommendationCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DestinationRecommendationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/e3;", "Lma/a;", "Ldn/n2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/n2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/n2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.e3 */
/* loaded from: classes14.dex */
public final class C22532e3 implements InterfaceC46460a<DestinationRecommendationCard> {

    /* renamed from: a */
    @NotNull
    public static final C22532e3 f77865a = new C22532e3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "analytics", "action", "media", "details", "button", "affinities", "actionCard", "badge", "wishlistButton");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DestinationRecommendationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DestinationRecommendationCard.Heading heading = null;
        DestinationRecommendationCard.Analytics analytics = null;
        DestinationRecommendationCard.Action action = null;
        DestinationRecommendationCard.Media media = null;
        List listFromJson = null;
        DestinationRecommendationCard.Button button = null;
        DestinationRecommendationCard.Affinities affinities = null;
        DestinationRecommendationCard.ActionCard actionCard = null;
        DestinationRecommendationCard.Badge badge = null;
        DestinationRecommendationCard.WishlistButton wishlistButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    heading = (DestinationRecommendationCard.Heading) C46463b.m146338b(C46463b.m146339c(C22554g3.f77963a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analytics = (DestinationRecommendationCard.Analytics) C46463b.m146339c(C22499b3.f77759a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    action = (DestinationRecommendationCard.Action) C46463b.m146339c(C22748y2.f78728a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    media = (DestinationRecommendationCard.Media) C46463b.m146339c(C22565h3.f77995a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C22543f3.f77890a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    button = (DestinationRecommendationCard.Button) C46463b.m146338b(C46463b.m146339c(C22521d3.f77832a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    affinities = (DestinationRecommendationCard.Affinities) C46463b.m146338b(C46463b.m146339c(C22488a3.f77722a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    actionCard = (DestinationRecommendationCard.ActionCard) C46463b.m146338b(C46463b.m146339c(C22758z2.f78756a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    badge = (DestinationRecommendationCard.Badge) C46463b.m146338b(C46463b.m146340d(C22510c3.f77787a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    wishlistButton = (DestinationRecommendationCard.WishlistButton) C46463b.m146338b(C46463b.m146339c(C22576i3.f78054a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (action == null) {
                        C46471f.m146418a(reader, "action");
                        throw new KotlinNothingValueException();
                    }
                    if (media == null) {
                        C46471f.m146418a(reader, "media");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new DestinationRecommendationCard(heading, analytics, action, media, listFromJson, button, affinities, actionCard, badge, wishlistButton);
                    }
                    C46471f.m146418a(reader, "details");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationRecommendationCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C22554g3.f77963a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C22499b3.f77759a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("action");
        C46463b.m146339c(C22748y2.f78728a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("media");
        C46463b.m146339c(C22565h3.f77995a, true).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("details");
        C46463b.m146337a(C46463b.m146339c(C22543f3.f77890a, true)).toJson(writer, customScalarAdapters, value.m66192g());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C22521d3.f77832a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("affinities");
        C46463b.m146338b(C46463b.m146339c(C22488a3.f77722a, true)).toJson(writer, customScalarAdapters, value.getAffinities());
        writer.mo193593r0("actionCard");
        C46463b.m146338b(C46463b.m146339c(C22758z2.f78756a, true)).toJson(writer, customScalarAdapters, value.getActionCard());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146340d(C22510c3.f77787a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("wishlistButton");
        C46463b.m146338b(C46463b.m146339c(C22576i3.f78054a, true)).toJson(writer, customScalarAdapters, value.getWishlistButton());
    }
}
