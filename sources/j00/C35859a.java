package j00;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import i00.AndroidProductDetailPageReviewsOverviewComponentQuery;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lj00/a;", "Lma/a;", "Li00/a$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Li00/a$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Li00/a$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j00.a */
/* loaded from: classes15.dex */
public final class C35859a implements InterfaceC46460a<AndroidProductDetailPageReviewsOverviewComponentQuery.Carousel> {

    /* renamed from: a */
    @NotNull
    public static final C35859a f137285a = new C35859a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "items", "nextButton", "previousButton");

    /* renamed from: c */
    public static final int f137287c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidProductDetailPageReviewsOverviewComponentQuery.Carousel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidProductDetailPageReviewsOverviewComponentQuery.Heading1 heading1 = null;
        List list = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.NextButton nextButton = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.PreviousButton previousButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading1 = (AndroidProductDetailPageReviewsOverviewComponentQuery.Heading1) C46463b.m146338b(C46463b.m146339c(C35862d.f137294a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C35866h.f137306a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                nextButton = (AndroidProductDetailPageReviewsOverviewComponentQuery.NextButton) C46463b.m146338b(C46463b.m146339c(C35867i.f137309a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new AndroidProductDetailPageReviewsOverviewComponentQuery.Carousel(heading1, list, nextButton, previousButton);
                }
                previousButton = (AndroidProductDetailPageReviewsOverviewComponentQuery.PreviousButton) C46463b.m146338b(C46463b.m146339c(C35870l.f137318a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidProductDetailPageReviewsOverviewComponentQuery.Carousel value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C35862d.f137294a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("items");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C35866h.f137306a, true))).toJson(writer, customScalarAdapters, value.m99110b());
        writer.mo193593r0("nextButton");
        C46463b.m146338b(C46463b.m146339c(C35867i.f137309a, true)).toJson(writer, customScalarAdapters, value.getNextButton());
        writer.mo193593r0("previousButton");
        C46463b.m146338b(C46463b.m146339c(C35870l.f137318a, true)).toJson(writer, customScalarAdapters, value.getPreviousButton());
    }
}
