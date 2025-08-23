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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p699wb.CreditCardAccountPlacementQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CreditCardAccountPlacementQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/j3;", "Lma/a;", "Lwb/o$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/o$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/o$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.j3 */
/* loaded from: classes12.dex */
public final class C82097j3 implements InterfaceC46460a<CreditCardAccountPlacementQuery.CreditCardAccountPlacement> {

    /* renamed from: a */
    @NotNull
    public static final C82097j3 f339286a = new C82097j3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badge", "cardImage", "stylizedHeading", "subHeading", "ctaAction", "ctaIcon", "bottomLabel", "impressionAnalytics", "bottomLinkText");

    /* renamed from: c */
    public static final int f339288c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardAccountPlacementQuery.CreditCardAccountPlacement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CreditCardAccountPlacementQuery.Badge badge = null;
        CreditCardAccountPlacementQuery.CardImage cardImage = null;
        CreditCardAccountPlacementQuery.StylizedHeading stylizedHeading = null;
        String strFromJson = null;
        CreditCardAccountPlacementQuery.CtaAction ctaAction = null;
        CreditCardAccountPlacementQuery.CtaIcon ctaIcon = null;
        String strFromJson2 = null;
        CreditCardAccountPlacementQuery.ImpressionAnalytics impressionAnalytics = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    badge = (CreditCardAccountPlacementQuery.Badge) C46463b.m146338b(C46463b.m146339c(C82058h3.f339177a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    cardImage = (CreditCardAccountPlacementQuery.CardImage) C46463b.m146339c(C82078i3.f339235a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    stylizedHeading = (CreditCardAccountPlacementQuery.StylizedHeading) C46463b.m146339c(C82197o3.f339564a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    ctaAction = (CreditCardAccountPlacementQuery.CtaAction) C46463b.m146339c(C82117k3.f339344a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    ctaIcon = (CreditCardAccountPlacementQuery.CtaIcon) C46463b.m146339c(C82137l3.f339398a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    impressionAnalytics = (CreditCardAccountPlacementQuery.ImpressionAnalytics) C46463b.m146339c(C82177n3.f339508a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (cardImage == null) {
                        C46471f.m146418a(reader, "cardImage");
                        throw new KotlinNothingValueException();
                    }
                    if (stylizedHeading == null) {
                        C46471f.m146418a(reader, "stylizedHeading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "subHeading");
                        throw new KotlinNothingValueException();
                    }
                    if (ctaAction == null) {
                        C46471f.m146418a(reader, "ctaAction");
                        throw new KotlinNothingValueException();
                    }
                    if (ctaIcon == null) {
                        C46471f.m146418a(reader, "ctaIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (impressionAnalytics != null) {
                        return new CreditCardAccountPlacementQuery.CreditCardAccountPlacement(badge, cardImage, stylizedHeading, strFromJson, ctaAction, ctaIcon, strFromJson2, impressionAnalytics, strFromJson3);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardAccountPlacementQuery.CreditCardAccountPlacement value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C82058h3.f339177a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("cardImage");
        C46463b.m146339c(C82078i3.f339235a, true).toJson(writer, customScalarAdapters, value.getCardImage());
        writer.mo193593r0("stylizedHeading");
        C46463b.m146339c(C82197o3.f339564a, true).toJson(writer, customScalarAdapters, value.getStylizedHeading());
        writer.mo193593r0("subHeading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getSubHeading());
        writer.mo193593r0("ctaAction");
        C46463b.m146339c(C82117k3.f339344a, true).toJson(writer, customScalarAdapters, value.getCtaAction());
        writer.mo193593r0("ctaIcon");
        C46463b.m146339c(C82137l3.f339398a, true).toJson(writer, customScalarAdapters, value.getCtaIcon());
        writer.mo193593r0("bottomLabel");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getBottomLabel());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C82177n3.f339508a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("bottomLinkText");
        c46496r0.toJson(writer, customScalarAdapters, value.getBottomLinkText());
    }
}
