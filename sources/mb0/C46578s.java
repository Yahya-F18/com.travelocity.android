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
import mb0.TripsUIItemCardCopyContextualContent;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIItemCardCopyContextualContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmb0/s;", "Lma/a;", "Lmb0/j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmb0/j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmb0/j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mb0.s */
/* loaded from: classes16.dex */
public final class C46578s implements InterfaceC46460a<TripsUIItemCardCopyContextualContent> {

    /* renamed from: a */
    @NotNull
    public static final C46578s f187166a = new C46578s();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("button", "buttonAction", "clickstreamAnalytics", IconElement.JSON_PROPERTY_ICON, "impressionAnalytics", "primary");

    /* renamed from: c */
    public static final int f187168c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItemCardCopyContextualContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItemCardCopyContextualContent.Button button = null;
        TripsUIItemCardCopyContextualContent.ButtonAction buttonAction = null;
        TripsUIItemCardCopyContextualContent.ClickstreamAnalytics clickstreamAnalytics = null;
        TripsUIItemCardCopyContextualContent.Icon icon = null;
        TripsUIItemCardCopyContextualContent.ImpressionAnalytics impressionAnalytics = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                button = (TripsUIItemCardCopyContextualContent.Button) C46463b.m146338b(C46463b.m146339c(C46571n.f187145a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                buttonAction = (TripsUIItemCardCopyContextualContent.ButtonAction) C46463b.m146338b(C46463b.m146339c(C46573o.f187151a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                clickstreamAnalytics = (TripsUIItemCardCopyContextualContent.ClickstreamAnalytics) C46463b.m146339c(C46575p.f187157a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                icon = (TripsUIItemCardCopyContextualContent.Icon) C46463b.m146339c(C46576q.f187160a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                impressionAnalytics = (TripsUIItemCardCopyContextualContent.ImpressionAnalytics) C46463b.m146339c(C46577r.f187163a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (clickstreamAnalytics == null) {
            C46471f.m146418a(reader, "clickstreamAnalytics");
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
        if (strFromJson != null) {
            return new TripsUIItemCardCopyContextualContent(button, buttonAction, clickstreamAnalytics, icon, impressionAnalytics, strFromJson);
        }
        C46471f.m146418a(reader, "primary");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItemCardCopyContextualContent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C46571n.f187145a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("buttonAction");
        C46463b.m146338b(C46463b.m146339c(C46573o.f187151a, true)).toJson(writer, customScalarAdapters, value.getButtonAction());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146339c(C46575p.f187157a, true).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C46576q.f187160a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C46577r.f187163a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
    }
}
