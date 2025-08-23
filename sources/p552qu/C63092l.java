package p552qu;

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
import md0.vw1;
import nd0.C54110dj;
import org.jetbrains.annotations.NotNull;
import p518pu.InsuranceQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsuranceQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lqu/l;", "Lma/a;", "Lpu/a$m;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpu/a$m;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpu/a$m;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qu.l */
/* loaded from: classes15.dex */
public final class C63092l implements InterfaceC46460a<InsuranceQuery.ShopInsurtechOffers> {

    /* renamed from: a */
    @NotNull
    public static final C63092l f251703a = new C63092l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("banners", "badge", "heading", "residencyCard", "residency", "socialProofCard", "header", "messageInfo", "dialogs", "testimonial", "contentSections", "bottomInfo", "egClickstreamAnalytics", "viewId", "views");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsuranceQuery.ShopInsurtechOffers fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        InsuranceQuery.Badge badge = null;
        String strFromJson = null;
        InsuranceQuery.ResidencyCard residencyCard = null;
        InsuranceQuery.Residency residency = null;
        InsuranceQuery.SocialProofCard socialProofCard = null;
        InsuranceQuery.Header header = null;
        List listFromJson = null;
        List list2 = null;
        InsuranceQuery.Testimonial testimonial = null;
        List listFromJson2 = null;
        InsuranceQuery.BottomInfo bottomInfo = null;
        List list3 = null;
        vw1 vw1Var = null;
        List list4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C63082b.f251683a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    badge = (InsuranceQuery.Badge) C46463b.m146338b(C46463b.m146339c(C63081a.f251681a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    residencyCard = (InsuranceQuery.ResidencyCard) C46463b.m146338b(C46463b.m146339c(C63091k.f251701a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    residency = (InsuranceQuery.Residency) C46463b.m146338b(C46463b.m146339c(C63090j.f251699a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    socialProofCard = (InsuranceQuery.SocialProofCard) C46463b.m146338b(C46463b.m146339c(C63093m.f251705a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    header = (InsuranceQuery.Header) C46463b.m146338b(C46463b.m146339c(C63088h.f251695a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C63089i.f251697a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C63086f.f251691a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    testimonial = (InsuranceQuery.Testimonial) C46463b.m146338b(C46463b.m146339c(C63094n.f251707a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C63084d.f251687a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    bottomInfo = (InsuranceQuery.BottomInfo) C46463b.m146338b(C46463b.m146339c(C63083c.f251685a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C63087g.f251693a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    vw1Var = (vw1) C46463b.m146338b(C54110dj.f216500a).fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C63095o.f251709a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "messageInfo");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new InsuranceQuery.ShopInsurtechOffers(list, badge, strFromJson, residencyCard, residency, socialProofCard, header, listFromJson, list2, testimonial, listFromJson2, bottomInfo, list3, vw1Var, list4);
                    }
                    C46471f.m146418a(reader, "contentSections");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsuranceQuery.ShopInsurtechOffers value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("banners");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C63082b.f251683a, true))).toJson(writer, customScalarAdapters, value.m190517b());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C63081a.f251681a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("heading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("residencyCard");
        C46463b.m146338b(C46463b.m146339c(C63091k.f251701a, true)).toJson(writer, customScalarAdapters, value.getResidencyCard());
        writer.mo193593r0("residency");
        C46463b.m146338b(C46463b.m146339c(C63090j.f251699a, true)).toJson(writer, customScalarAdapters, value.getResidency());
        writer.mo193593r0("socialProofCard");
        C46463b.m146338b(C46463b.m146339c(C63093m.f251705a, true)).toJson(writer, customScalarAdapters, value.getSocialProofCard());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C63088h.f251695a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("messageInfo");
        C46463b.m146337a(C46463b.m146339c(C63089i.f251697a, true)).toJson(writer, customScalarAdapters, value.m190524i());
        writer.mo193593r0("dialogs");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C63086f.f251691a, true))).toJson(writer, customScalarAdapters, value.m190520e());
        writer.mo193593r0("testimonial");
        C46463b.m146338b(C46463b.m146339c(C63094n.f251707a, true)).toJson(writer, customScalarAdapters, value.getTestimonial());
        writer.mo193593r0("contentSections");
        C46463b.m146337a(C46463b.m146339c(C63084d.f251687a, true)).toJson(writer, customScalarAdapters, value.m190519d());
        writer.mo193593r0("bottomInfo");
        C46463b.m146338b(C46463b.m146339c(C63083c.f251685a, true)).toJson(writer, customScalarAdapters, value.getBottomInfo());
        writer.mo193593r0("egClickstreamAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C63087g.f251693a, true))).toJson(writer, customScalarAdapters, value.m190521f());
        writer.mo193593r0("viewId");
        C46463b.m146338b(C54110dj.f216500a).toJson(writer, customScalarAdapters, value.getViewId());
        writer.mo193593r0("views");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C63095o.f251709a, true))).toJson(writer, customScalarAdapters, value.m190530o());
    }
}
