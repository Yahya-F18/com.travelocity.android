package l30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import l30.TravelerQAComponent;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TravelerQAComponentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ll30/m1;", "Lma/a;", "Ll30/c1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ll30/c1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ll30/c1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l30.m1 */
/* loaded from: classes15.dex */
public final class C42879m1 implements InterfaceC46460a<TravelerQAComponent> {

    /* renamed from: a */
    @NotNull
    public static final C42879m1 f170917a = new C42879m1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badge", "travellerSearchDialogTrigger", "searchAction", "theme", "heading", "impressionAnalytics", "paragraph", "travellerSearchDialog", "travellerSearchInput", "__typename");

    /* renamed from: c */
    public static final int f170919c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TravelerQAComponent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TravelerQAComponent.Badge badge = null;
        TravelerQAComponent.TravellerSearchDialogTrigger travellerSearchDialogTrigger = null;
        TravelerQAComponent.SearchAction searchAction = null;
        TravelerQAComponent.Theme theme = null;
        String strFromJson = null;
        TravelerQAComponent.ImpressionAnalytics impressionAnalytics = null;
        String strFromJson2 = null;
        TravelerQAComponent.TravellerSearchDialog travellerSearchDialog = null;
        TravelerQAComponent.TravellerSearchInput1 travellerSearchInput1 = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    badge = (TravelerQAComponent.Badge) C46463b.m146338b(C46463b.m146339c(C42843d1.f170753a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    travellerSearchDialogTrigger = (TravelerQAComponent.TravellerSearchDialogTrigger) C46463b.m146338b(C46463b.m146340d(C42887o1.f170941a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    searchAction = (TravelerQAComponent.SearchAction) C46463b.m146338b(C46463b.m146339c(C42871k1.f170860a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    theme = (TravelerQAComponent.Theme) C46463b.m146338b(C46463b.m146339c(C42875l1.f170872a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    impressionAnalytics = (TravelerQAComponent.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C42867j1.f170844a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    travellerSearchDialog = (TravelerQAComponent.TravellerSearchDialog) C46463b.m146338b(C46463b.m146340d(C42883n1.f170929a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    travellerSearchInput1 = (TravelerQAComponent.TravellerSearchInput1) C46463b.m146338b(C46463b.m146339c(C42891p1.f170956a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson3 != null) {
                        return new TravelerQAComponent(badge, travellerSearchDialogTrigger, searchAction, theme, strFromJson, impressionAnalytics, strFromJson2, travellerSearchDialog, travellerSearchInput1, strFromJson3);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TravelerQAComponent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C42843d1.f170753a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("travellerSearchDialogTrigger");
        C46463b.m146338b(C46463b.m146340d(C42887o1.f170941a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTravellerSearchDialogTrigger());
        writer.mo193593r0("searchAction");
        C46463b.m146338b(C46463b.m146339c(C42871k1.f170860a, true)).toJson(writer, customScalarAdapters, value.getSearchAction());
        writer.mo193593r0("theme");
        C46463b.m146338b(C46463b.m146339c(C42875l1.f170872a, true)).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C42867j1.f170844a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("paragraph");
        c46496r0.toJson(writer, customScalarAdapters, value.getParagraph());
        writer.mo193593r0("travellerSearchDialog");
        C46463b.m146338b(C46463b.m146340d(C42883n1.f170929a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTravellerSearchDialog());
        writer.mo193593r0("travellerSearchInput");
        C46463b.m146338b(C46463b.m146339c(C42891p1.f170956a, true)).toJson(writer, customScalarAdapters, value.getTravellerSearchInput());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
