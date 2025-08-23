package p745xm;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import p709wm.GeoLocationQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: GeoLocationQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxm/u4;", "Lma/a;", "Lwm/n$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwm/n$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwm/n$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm.u4 */
/* loaded from: classes14.dex */
public final class C83360u4 implements InterfaceC46460a<GeoLocationQuery.GeoLocation> {

    /* renamed from: a */
    @NotNull
    public static final C83360u4 f343795a = new C83360u4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(IconElement.JSON_PROPERTY_ICON, "location", "isClickEnabled", "viewAnalytics", "clickAnalytics", Constants.HOTEL_FILTER_ACCESSIBILITY);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GeoLocationQuery.GeoLocation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        GeoLocationQuery.Icon icon = null;
        String strFromJson = null;
        GeoLocationQuery.ViewAnalytics viewAnalytics = null;
        GeoLocationQuery.ClickAnalytics clickAnalytics = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                icon = (GeoLocationQuery.Icon) C46463b.m146339c(C83366v4.f343811a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                viewAnalytics = (GeoLocationQuery.ViewAnalytics) C46463b.m146338b(C46463b.m146339c(C83372w4.f343827a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                clickAnalytics = (GeoLocationQuery.ClickAnalytics) C46463b.m146338b(C46463b.m146339c(C83348s4.f343763a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (icon == null) {
            C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "location");
            throw new KotlinNothingValueException();
        }
        if (boolFromJson != null) {
            return new GeoLocationQuery.GeoLocation(icon, strFromJson, boolFromJson.booleanValue(), viewAnalytics, clickAnalytics, strFromJson2);
        }
        C46471f.m146418a(reader, "isClickEnabled");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull GeoLocationQuery.GeoLocation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C83366v4.f343811a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("location");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLocation());
        writer.mo193593r0("isClickEnabled");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsClickEnabled()));
        writer.mo193593r0("viewAnalytics");
        C46463b.m146338b(C46463b.m146339c(C83372w4.f343827a, true)).toJson(writer, customScalarAdapters, value.getViewAnalytics());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.m146339c(C83348s4.f343763a, true)).toJson(writer, customScalarAdapters, value.getClickAnalytics());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
    }
}
