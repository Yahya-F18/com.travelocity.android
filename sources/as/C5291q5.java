package as;

import as.FlightsToolbarActionItemFragment;
import com.expedia.bookings.utils.Constants;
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
import md0.vd2;
import nd0.C54148el;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsToolbarActionItemFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Las/q5;", "Lma/a;", "Las/o5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Las/o5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Las/o5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.q5 */
/* loaded from: classes14.dex */
public final class C5291q5 implements InterfaceC46460a<FlightsToolbarActionItemFragment> {

    /* renamed from: a */
    @NotNull
    public static final C5291q5 f28713a = new C5291q5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "clickAnalytics", "analytics", "isEnabled", "navigationType", "title", IconElement.JSON_PROPERTY_ICON);

    /* renamed from: c */
    public static final int f28715c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsToolbarActionItemFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String str = null;
        FlightsToolbarActionItemFragment.Analytics analytics = null;
        vd2 vd2Var = null;
        FlightsToolbarActionItemFragment.Title title = null;
        FlightsToolbarActionItemFragment.Icon icon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    analytics = (FlightsToolbarActionItemFragment.Analytics) C46463b.m146338b(C46463b.m146339c(C5284p5.f28689a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    vd2Var = (vd2) C46463b.m146338b(C54148el.f216539a).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    title = (FlightsToolbarActionItemFragment.Title) C46463b.m146338b(C46463b.m146339c(C5305s5.f28798a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    icon = (FlightsToolbarActionItemFragment.Icon) C46463b.m146338b(C46463b.m146339c(C5298r5.f28745a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson != null) {
                        return new FlightsToolbarActionItemFragment(strFromJson, str, analytics, boolFromJson.booleanValue(), vd2Var, title, icon);
                    }
                    C46471f.m146418a(reader, "isEnabled");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsToolbarActionItemFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getClickAnalytics());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C5284p5.f28689a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("isEnabled");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsEnabled()));
        writer.mo193593r0("navigationType");
        C46463b.m146338b(C54148el.f216539a).toJson(writer, customScalarAdapters, value.getNavigationType());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C5305s5.f28798a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C5298r5.f28745a, true)).toJson(writer, customScalarAdapters, value.getIcon());
    }
}
