package p575rh;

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
import p539qh.LoyaltyEarnCalculationDetailsQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LoyaltyEarnCalculationDetailsQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrh/h;", "Lma/a;", "Lqh/a$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqh/a$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqh/a$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rh.h */
/* loaded from: classes13.dex */
public final class C65423h implements InterfaceC46460a<LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails> {

    /* renamed from: a */
    @NotNull
    public static final C65423h f262232a = new C65423h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("containerLink", "body", "triggerIcon", "graphic", "darkThemeGraphic", "lightThemeGraphic", "backgroundTheme", "saveYourWayBannerCard", "theme", "actions");

    /* renamed from: c */
    public static final int f262234c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LoyaltyEarnCalculationDetailsQuery.ContainerLink containerLink = null;
        LoyaltyEarnCalculationDetailsQuery.Body body = null;
        LoyaltyEarnCalculationDetailsQuery.TriggerIcon triggerIcon = null;
        LoyaltyEarnCalculationDetailsQuery.Graphic graphic = null;
        LoyaltyEarnCalculationDetailsQuery.DarkThemeGraphic darkThemeGraphic = null;
        LoyaltyEarnCalculationDetailsQuery.LightThemeGraphic lightThemeGraphic = null;
        String strFromJson = null;
        LoyaltyEarnCalculationDetailsQuery.SaveYourWayBannerCard saveYourWayBannerCard = null;
        LoyaltyEarnCalculationDetailsQuery.Theme theme = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    containerLink = (LoyaltyEarnCalculationDetailsQuery.ContainerLink) C46463b.m146338b(C46463b.m146339c(C65418c.f262217a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    body = (LoyaltyEarnCalculationDetailsQuery.Body) C46463b.m146339c(C65417b.f262214a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    triggerIcon = (LoyaltyEarnCalculationDetailsQuery.TriggerIcon) C46463b.m146338b(C46463b.m146339c(C65426k.f262241a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    graphic = (LoyaltyEarnCalculationDetailsQuery.Graphic) C46463b.m146338b(C46463b.m146339c(C65421f.f262226a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    darkThemeGraphic = (LoyaltyEarnCalculationDetailsQuery.DarkThemeGraphic) C46463b.m146338b(C46463b.m146339c(C65419d.f262220a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    lightThemeGraphic = (LoyaltyEarnCalculationDetailsQuery.LightThemeGraphic) C46463b.m146338b(C46463b.m146339c(C65422g.f262229a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    saveYourWayBannerCard = (LoyaltyEarnCalculationDetailsQuery.SaveYourWayBannerCard) C46463b.m146338b(C46463b.m146339c(C65424i.f262235a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    theme = (LoyaltyEarnCalculationDetailsQuery.Theme) C46463b.m146338b(C46463b.m146339c(C65425j.f262238a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C65416a.f262211a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (body != null) {
                        return new LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails(containerLink, body, triggerIcon, graphic, darkThemeGraphic, lightThemeGraphic, strFromJson, saveYourWayBannerCard, theme, list);
                    }
                    C46471f.m146418a(reader, "body");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltyEarnCalculationDetailsQuery.LoyaltyEarnCalculationDetails value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("containerLink");
        C46463b.m146338b(C46463b.m146339c(C65418c.f262217a, true)).toJson(writer, customScalarAdapters, value.getContainerLink());
        writer.mo193593r0("body");
        C46463b.m146339c(C65417b.f262214a, true).toJson(writer, customScalarAdapters, value.getBody());
        writer.mo193593r0("triggerIcon");
        C46463b.m146338b(C46463b.m146339c(C65426k.f262241a, true)).toJson(writer, customScalarAdapters, value.getTriggerIcon());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C65421f.f262226a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("darkThemeGraphic");
        C46463b.m146338b(C46463b.m146339c(C65419d.f262220a, true)).toJson(writer, customScalarAdapters, value.getDarkThemeGraphic());
        writer.mo193593r0("lightThemeGraphic");
        C46463b.m146338b(C46463b.m146339c(C65422g.f262229a, true)).toJson(writer, customScalarAdapters, value.getLightThemeGraphic());
        writer.mo193593r0("backgroundTheme");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getBackgroundTheme());
        writer.mo193593r0("saveYourWayBannerCard");
        C46463b.m146338b(C46463b.m146339c(C65424i.f262235a, true)).toJson(writer, customScalarAdapters, value.getSaveYourWayBannerCard());
        writer.mo193593r0("theme");
        C46463b.m146338b(C46463b.m146339c(C65425j.f262238a, true)).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("actions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C65416a.f262211a, true))).toJson(writer, customScalarAdapters, value.m194338a());
    }
}
