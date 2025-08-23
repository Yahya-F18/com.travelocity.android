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
import p707wk.ActivityTile;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityTileImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/n9;", "Lma/a;", "Lwk/p8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/p8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/p8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.n9 */
/* loaded from: classes13.dex */
public final class C79784n9 implements InterfaceC46460a<ActivityTile> {

    /* renamed from: a */
    @NotNull
    public static final C79784n9 f329216a = new C79784n9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cardBadges", "gallery", "id", "primary", "activityDuration", "reviewSummary", "leadTicketPrice", "saveItem", "features");

    /* renamed from: c */
    public static final int f329218c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityTile fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivityTile.CardBadges cardBadges = null;
        ActivityTile.Gallery gallery = null;
        String strFromJson = null;
        ActivityTile.Primary1 primary1 = null;
        ActivityTile.ActivityDuration activityDuration = null;
        ActivityTile.ReviewSummary reviewSummary = null;
        ActivityTile.LeadTicketPrice leadTicketPrice = null;
        ActivityTile.SaveItem saveItem = null;
        ActivityTile.Features features = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    cardBadges = (ActivityTile.CardBadges) C46463b.m146338b(C46463b.m146340d(C79826q9.f329508a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    gallery = (ActivityTile.Gallery) C46463b.m146338b(C46463b.m146340d(C79904w9.f329812a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    primary1 = (ActivityTile.Primary1) C46463b.m146339c(C79943z9.f329942a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    activityDuration = (ActivityTile.ActivityDuration) C46463b.m146338b(C46463b.m146339c(C79770m9.f329170a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    reviewSummary = (ActivityTile.ReviewSummary) C46463b.m146338b(C46463b.m146340d(C79631ca.f328591a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    leadTicketPrice = (ActivityTile.LeadTicketPrice) C46463b.m146340d(C79917x9.f329853a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    saveItem = (ActivityTile.SaveItem) C46463b.m146338b(C46463b.m146339c(C79659ea.f328768a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    features = (ActivityTile.Features) C46463b.m146340d(C79878u9.f329710a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (primary1 == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (leadTicketPrice == null) {
                        C46471f.m146418a(reader, "leadTicketPrice");
                        throw new KotlinNothingValueException();
                    }
                    if (features != null) {
                        return new ActivityTile(cardBadges, gallery, strFromJson, primary1, activityDuration, reviewSummary, leadTicketPrice, saveItem, features);
                    }
                    C46471f.m146418a(reader, "features");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityTile value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cardBadges");
        C46463b.m146338b(C46463b.m146340d(C79826q9.f329508a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCardBadges());
        writer.mo193593r0("gallery");
        C46463b.m146338b(C46463b.m146340d(C79904w9.f329812a, false, 1, null)).toJson(writer, customScalarAdapters, value.getGallery());
        writer.mo193593r0("id");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("primary");
        C46463b.m146339c(C79943z9.f329942a, true).toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("activityDuration");
        C46463b.m146338b(C46463b.m146339c(C79770m9.f329170a, true)).toJson(writer, customScalarAdapters, value.getActivityDuration());
        writer.mo193593r0("reviewSummary");
        C46463b.m146338b(C46463b.m146340d(C79631ca.f328591a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewSummary());
        writer.mo193593r0("leadTicketPrice");
        C46463b.m146340d(C79917x9.f329853a, false, 1, null).toJson(writer, customScalarAdapters, value.getLeadTicketPrice());
        writer.mo193593r0("saveItem");
        C46463b.m146338b(C46463b.m146339c(C79659ea.f328768a, true)).toJson(writer, customScalarAdapters, value.getSaveItem());
        writer.mo193593r0("features");
        C46463b.m146340d(C79878u9.f329710a, false, 1, null).toJson(writer, customScalarAdapters, value.getFeatures());
    }
}
