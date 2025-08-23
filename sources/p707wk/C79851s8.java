package p707wk;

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
import p707wk.ActivityTileFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityTileFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/s8;", "Lma/a;", "Lwk/q8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/q8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/q8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.s8 */
/* loaded from: classes13.dex */
public final class C79851s8 implements InterfaceC46460a<ActivityTileFragment> {

    /* renamed from: a */
    @NotNull
    public static final C79851s8 f329611a = new C79851s8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "primary", "imageCarousel", "cardBadges", "activityDuration", "reviewSummary", "features", "detailsLink", "leadTicketPrice", "tripUpdateButtons", "tripUpdateButtonsAction", "clientSideAnalytics");

    /* renamed from: c */
    public static final int f329613c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityTileFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ActivityTileFragment.Primary primary = null;
        ActivityTileFragment.ImageCarousel imageCarousel = null;
        ActivityTileFragment.CardBadges cardBadges = null;
        ActivityTileFragment.ActivityDuration activityDuration = null;
        ActivityTileFragment.ReviewSummary reviewSummary = null;
        ActivityTileFragment.Features features = null;
        ActivityTileFragment.DetailsLink detailsLink = null;
        ActivityTileFragment.LeadTicketPrice leadTicketPrice = null;
        ActivityTileFragment.TripUpdateButtons tripUpdateButtons = null;
        ActivityTileFragment.TripUpdateButtonsAction tripUpdateButtonsAction = null;
        ActivityTileFragment.ClientSideAnalytics clientSideAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    str = strFromJson;
                    primary = (ActivityTileFragment.Primary) C46463b.m146339c(C79658e9.f328765a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = strFromJson;
                    imageCarousel = (ActivityTileFragment.ImageCarousel) C46463b.m146338b(C46463b.m146339c(C79616b9.f328530a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = strFromJson;
                    cardBadges = (ActivityTileFragment.CardBadges) C46463b.m146338b(C46463b.m146339c(C79877u8.f329707a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    str = strFromJson;
                    activityDuration = (ActivityTileFragment.ActivityDuration) C46463b.m146338b(C46463b.m146339c(C79838r8.f329557a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    str = strFromJson;
                    reviewSummary = (ActivityTileFragment.ReviewSummary) C46463b.m146338b(C46463b.m146340d(C79686g9.f328873a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    str = strFromJson;
                    features = (ActivityTileFragment.Features) C46463b.m146340d(C79942z8.f329939a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    detailsLink = (ActivityTileFragment.DetailsLink) C46463b.m146338b(C46463b.m146339c(C79903w8.f329809a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    leadTicketPrice = (ActivityTileFragment.LeadTicketPrice) C46463b.m146339c(C79630c9.f328588a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    tripUpdateButtons = (ActivityTileFragment.TripUpdateButtons) C46463b.m146338b(C46463b.m146339c(C79742k9.f329079a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    tripUpdateButtonsAction = (ActivityTileFragment.TripUpdateButtonsAction) C46463b.m146338b(C46463b.m146339c(C79756l9.f329124a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    clientSideAnalytics = (ActivityTileFragment.ClientSideAnalytics) C46463b.m146338b(C46463b.m146339c(C79890v8.f329776a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (primary == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (features == null) {
                        C46471f.m146418a(reader, "features");
                        throw new KotlinNothingValueException();
                    }
                    if (leadTicketPrice != null) {
                        return new ActivityTileFragment(strFromJson, primary, imageCarousel, cardBadges, activityDuration, reviewSummary, features, detailsLink, leadTicketPrice, tripUpdateButtons, tripUpdateButtonsAction, clientSideAnalytics);
                    }
                    C46471f.m146418a(reader, "leadTicketPrice");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityTileFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("primary");
        C46463b.m146339c(C79658e9.f328765a, true).toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("imageCarousel");
        C46463b.m146338b(C46463b.m146339c(C79616b9.f328530a, true)).toJson(writer, customScalarAdapters, value.getImageCarousel());
        writer.mo193593r0("cardBadges");
        C46463b.m146338b(C46463b.m146339c(C79877u8.f329707a, true)).toJson(writer, customScalarAdapters, value.getCardBadges());
        writer.mo193593r0("activityDuration");
        C46463b.m146338b(C46463b.m146339c(C79838r8.f329557a, true)).toJson(writer, customScalarAdapters, value.getActivityDuration());
        writer.mo193593r0("reviewSummary");
        C46463b.m146338b(C46463b.m146340d(C79686g9.f328873a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewSummary());
        writer.mo193593r0("features");
        C46463b.m146340d(C79942z8.f329939a, false, 1, null).toJson(writer, customScalarAdapters, value.getFeatures());
        writer.mo193593r0("detailsLink");
        C46463b.m146338b(C46463b.m146339c(C79903w8.f329809a, true)).toJson(writer, customScalarAdapters, value.getDetailsLink());
        writer.mo193593r0("leadTicketPrice");
        C46463b.m146339c(C79630c9.f328588a, true).toJson(writer, customScalarAdapters, value.getLeadTicketPrice());
        writer.mo193593r0("tripUpdateButtons");
        C46463b.m146338b(C46463b.m146339c(C79742k9.f329079a, true)).toJson(writer, customScalarAdapters, value.getTripUpdateButtons());
        writer.mo193593r0("tripUpdateButtonsAction");
        C46463b.m146338b(C46463b.m146339c(C79756l9.f329124a, true)).toJson(writer, customScalarAdapters, value.getTripUpdateButtonsAction());
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146338b(C46463b.m146339c(C79890v8.f329776a, true)).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
    }
}
