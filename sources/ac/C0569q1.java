package ac;

import ac.AffiliatesCuratedTripLodgingCarouselFragment;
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

/* compiled from: AffiliatesCuratedTripLodgingCarouselFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lac/q1;", "Lma/a;", "Lac/p1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lac/p1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lac/p1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.q1 */
/* loaded from: classes12.dex */
public final class C0569q1 implements InterfaceC46460a<AffiliatesCuratedTripLodgingCarouselFragment> {

    /* renamed from: a */
    @NotNull
    public static final C0569q1 f2783a = new C0569q1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "impressionAnalytics", "nextButton", "previousButton", "items");

    /* renamed from: c */
    public static final int f2785c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCuratedTripLodgingCarouselFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        AffiliatesCuratedTripLodgingCarouselFragment.NextButton nextButton = null;
        AffiliatesCuratedTripLodgingCarouselFragment.PreviousButton previousButton = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C0576r1.f2818a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                nextButton = (AffiliatesCuratedTripLodgingCarouselFragment.NextButton) C46463b.m146339c(C0590t1.f2880a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                previousButton = (AffiliatesCuratedTripLodgingCarouselFragment.PreviousButton) C46463b.m146339c(C0597u1.f2901a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C0583s1.f2839a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (nextButton == null) {
            C46471f.m146418a(reader, "nextButton");
            throw new KotlinNothingValueException();
        }
        if (previousButton == null) {
            C46471f.m146418a(reader, "previousButton");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new AffiliatesCuratedTripLodgingCarouselFragment(strFromJson, listFromJson, nextButton, previousButton, listFromJson2);
        }
        C46471f.m146418a(reader, "items");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCuratedTripLodgingCarouselFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146340d(C0576r1.f2818a, false, 1, null)).toJson(writer, customScalarAdapters, value.m1738a());
        writer.mo193593r0("nextButton");
        C46463b.m146339c(C0590t1.f2880a, true).toJson(writer, customScalarAdapters, value.getNextButton());
        writer.mo193593r0("previousButton");
        C46463b.m146339c(C0597u1.f2901a, true).toJson(writer, customScalarAdapters, value.getPreviousButton());
        writer.mo193593r0("items");
        C46463b.m146337a(C46463b.m146339c(C0583s1.f2839a, true)).toJson(writer, customScalarAdapters, value.m1739b());
    }
}
