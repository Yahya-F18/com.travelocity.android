package p734xb;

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
import p699wb.CreditCardComparisonHeaderQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CreditCardComparisonHeaderQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/n5;", "Lma/a;", "Lwb/w$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/w$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/w$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.n5 */
/* loaded from: classes12.dex */
public final class C82179n5 implements InterfaceC46460a<CreditCardComparisonHeaderQuery.CreditCardComparisonHeader> {

    /* renamed from: a */
    @NotNull
    public static final C82179n5 f339514a = new C82179n5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "subheading", "cardContainer", "impressionAnalytics", "introOfferDisclaimer");

    /* renamed from: c */
    public static final int f339516c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardComparisonHeaderQuery.CreditCardComparisonHeader fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CreditCardComparisonHeaderQuery.Heading heading = null;
        CreditCardComparisonHeaderQuery.Subheading subheading = null;
        CreditCardComparisonHeaderQuery.CardContainer cardContainer = null;
        CreditCardComparisonHeaderQuery.ImpressionAnalytics impressionAnalytics = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (CreditCardComparisonHeaderQuery.Heading) C46463b.m146339c(C82219p5.f339622a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                subheading = (CreditCardComparisonHeaderQuery.Subheading) C46463b.m146339c(C82259r5.f339730a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                cardContainer = (CreditCardComparisonHeaderQuery.CardContainer) C46463b.m146339c(C82159m5.f339460a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                impressionAnalytics = (CreditCardComparisonHeaderQuery.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C82239q5.f339676a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            }
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (subheading == null) {
            C46471f.m146418a(reader, "subheading");
            throw new KotlinNothingValueException();
        }
        if (cardContainer != null) {
            return new CreditCardComparisonHeaderQuery.CreditCardComparisonHeader(heading, subheading, cardContainer, impressionAnalytics, list);
        }
        C46471f.m146418a(reader, "cardContainer");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardComparisonHeaderQuery.CreditCardComparisonHeader value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C82219p5.f339622a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("subheading");
        C46463b.m146339c(C82259r5.f339730a, true).toJson(writer, customScalarAdapters, value.getSubheading());
        writer.mo193593r0("cardContainer");
        C46463b.m146339c(C82159m5.f339460a, true).toJson(writer, customScalarAdapters, value.getCardContainer());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C82239q5.f339676a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("introOfferDisclaimer");
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m249335d());
    }
}
