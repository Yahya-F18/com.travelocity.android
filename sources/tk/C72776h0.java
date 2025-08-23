package tk;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sk.ActivityOverviewQuery;

/* compiled from: ActivityOverviewQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltk/h0;", "Lma/a;", "Lsk/e$j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsk/e$j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsk/e$j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk.h0 */
/* loaded from: classes13.dex */
public final class C72776h0 implements InterfaceC46460a<ActivityOverviewQuery.Overview> {

    /* renamed from: a */
    @NotNull
    public static final C72776h0 f293746a = new C72776h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "subHeading", "priceDisplay", "reviewSummary", "contents", "location");

    /* renamed from: c */
    public static final int f293748c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityOverviewQuery.Overview fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivityOverviewQuery.Heading heading = null;
        List list = null;
        ActivityOverviewQuery.PriceDisplay priceDisplay = null;
        ActivityOverviewQuery.ReviewSummary reviewSummary = null;
        ActivityOverviewQuery.Contents contents = null;
        ActivityOverviewQuery.Location location = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (ActivityOverviewQuery.Heading) C46463b.m146339c(C72761e0.f293713a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72801m0.f293805a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                priceDisplay = (ActivityOverviewQuery.PriceDisplay) C46463b.m146338b(C46463b.m146340d(C72781i0.f293758a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                reviewSummary = (ActivityOverviewQuery.ReviewSummary) C46463b.m146338b(C46463b.m146339c(C72796l0.f293792a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                contents = (ActivityOverviewQuery.Contents) C46463b.m146339c(C72746b0.f293677a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                location = (ActivityOverviewQuery.Location) C46463b.m146338b(C46463b.m146340d(C72766f0.f293725a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (contents != null) {
            return new ActivityOverviewQuery.Overview(heading, list, priceDisplay, reviewSummary, contents, location);
        }
        C46471f.m146418a(reader, "contents");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityOverviewQuery.Overview value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C72761e0.f293713a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("subHeading");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72801m0.f293805a, true))).toJson(writer, customScalarAdapters, value.m215420f());
        writer.mo193593r0("priceDisplay");
        C46463b.m146338b(C46463b.m146340d(C72781i0.f293758a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPriceDisplay());
        writer.mo193593r0("reviewSummary");
        C46463b.m146338b(C46463b.m146339c(C72796l0.f293792a, true)).toJson(writer, customScalarAdapters, value.getReviewSummary());
        writer.mo193593r0("contents");
        C46463b.m146339c(C72746b0.f293677a, true).toJson(writer, customScalarAdapters, value.getContents());
        writer.mo193593r0("location");
        C46463b.m146338b(C46463b.m146340d(C72766f0.f293725a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLocation());
    }
}
