package re;

import com.expedia.bookings.utils.Constants;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.CreditCardApplicationBenefitDetail;

/* compiled from: CreditCardApplicationBenefitDetailImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/ek;", "Lma/a;", "Lre/ck;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/ck;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/ck;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ek */
/* loaded from: classes13.dex */
public final class C64291ek implements InterfaceC46460a<CreditCardApplicationBenefitDetail> {

    /* renamed from: a */
    @NotNull
    public static final C64291ek f256639a = new C64291ek();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "heading", "subHeading", "detailDescription", "showMorePeek", "intermediateHeading", "badge");

    /* renamed from: c */
    public static final int f256641c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardApplicationBenefitDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        CreditCardApplicationBenefitDetail.SubHeading subHeading = null;
        CreditCardApplicationBenefitDetail.DetailDescription detailDescription = null;
        CreditCardApplicationBenefitDetail.ShowMorePeek showMorePeek = null;
        CreditCardApplicationBenefitDetail.IntermediateHeading intermediateHeading = null;
        CreditCardApplicationBenefitDetail.Badge badge = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C64384gk.f257087a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    subHeading = (CreditCardApplicationBenefitDetail.SubHeading) C46463b.m146338b(C46463b.m146339c(C64580kk.f258017a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    detailDescription = (CreditCardApplicationBenefitDetail.DetailDescription) C46463b.m146339c(C64338fk.f256833a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    showMorePeek = (CreditCardApplicationBenefitDetail.ShowMorePeek) C46463b.m146338b(C46463b.m146339c(C64518jk.f257766a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    intermediateHeading = (CreditCardApplicationBenefitDetail.IntermediateHeading) C46463b.m146338b(C46463b.m146339c(C64435hk.f257346a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    badge = (CreditCardApplicationBenefitDetail.Badge) C46463b.m146338b(C46463b.m146339c(C64239dk.f256411a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (detailDescription != null) {
                        return new CreditCardApplicationBenefitDetail(strFromJson, listFromJson, subHeading, detailDescription, showMorePeek, intermediateHeading, badge);
                    }
                    C46471f.m146418a(reader, "detailDescription");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardApplicationBenefitDetail value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("heading");
        C46463b.m146337a(C46463b.m146339c(C64384gk.f257087a, true)).toJson(writer, customScalarAdapters, value.m199757d());
        writer.mo193593r0("subHeading");
        C46463b.m146338b(C46463b.m146339c(C64580kk.f258017a, true)).toJson(writer, customScalarAdapters, value.getSubHeading());
        writer.mo193593r0("detailDescription");
        C46463b.m146339c(C64338fk.f256833a, true).toJson(writer, customScalarAdapters, value.getDetailDescription());
        writer.mo193593r0("showMorePeek");
        C46463b.m146338b(C46463b.m146339c(C64518jk.f257766a, true)).toJson(writer, customScalarAdapters, value.getShowMorePeek());
        writer.mo193593r0("intermediateHeading");
        C46463b.m146338b(C46463b.m146339c(C64435hk.f257346a, true)).toJson(writer, customScalarAdapters, value.getIntermediateHeading());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C64239dk.f256411a, true)).toJson(writer, customScalarAdapters, value.getBadge());
    }
}
