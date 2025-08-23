package mb0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import mb0.TripsUIItemCardCommentContextualContent;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIItemCardCommentContextualContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmb0/g;", "Lma/a;", "Lmb0/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmb0/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmb0/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mb0.g */
/* loaded from: classes16.dex */
public final class C46557g implements InterfaceC46460a<TripsUIItemCardCommentContextualContent> {

    /* renamed from: a */
    @NotNull
    public static final C46557g f187082a = new C46557g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", IconElement.JSON_PROPERTY_ICON, "impressionAnalytics", "primary", "secondary", "trailingIcon", "sheet");

    /* renamed from: c */
    public static final int f187084c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItemCardCommentContextualContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItemCardCommentContextualContent.Analytics analytics = null;
        TripsUIItemCardCommentContextualContent.Icon icon = null;
        TripsUIItemCardCommentContextualContent.ImpressionAnalytics impressionAnalytics = null;
        String strFromJson = null;
        String strFromJson2 = null;
        TripsUIItemCardCommentContextualContent.TrailingIcon trailingIcon = null;
        TripsUIItemCardCommentContextualContent.Sheet sheet = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    analytics = (TripsUIItemCardCommentContextualContent.Analytics) C46463b.m146339c(C46547b.f187042a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    icon = (TripsUIItemCardCommentContextualContent.Icon) C46463b.m146339c(C46549c.f187048a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    impressionAnalytics = (TripsUIItemCardCommentContextualContent.ImpressionAnalytics) C46463b.m146339c(C46551d.f187054a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    trailingIcon = (TripsUIItemCardCommentContextualContent.TrailingIcon) C46463b.m146338b(C46463b.m146339c(C46555f.f187066a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    sheet = (TripsUIItemCardCommentContextualContent.Sheet) C46463b.m146339c(C46553e.f187060a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (icon == null) {
                        C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
                        throw new KotlinNothingValueException();
                    }
                    if (impressionAnalytics == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (sheet != null) {
                        return new TripsUIItemCardCommentContextualContent(analytics, icon, impressionAnalytics, strFromJson, strFromJson2, trailingIcon, sheet);
                    }
                    C46471f.m146418a(reader, "sheet");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItemCardCommentContextualContent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C46547b.f187042a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C46549c.f187048a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C46551d.f187054a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSecondary());
        writer.mo193593r0("trailingIcon");
        C46463b.m146338b(C46463b.m146339c(C46555f.f187066a, true)).toJson(writer, customScalarAdapters, value.getTrailingIcon());
        writer.mo193593r0("sheet");
        C46463b.m146339c(C46553e.f187060a, true).toJson(writer, customScalarAdapters, value.getSheet());
    }
}
