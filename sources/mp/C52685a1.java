package mp;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.cl0;
import md0.s11;
import md0.u41;
import mp.FlightsBagExperienceActionButtonFragment;
import nd0.C54430m9;
import nd0.C54878yd;
import nd0.C54914zc;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsBagExperienceActionButtonFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmp/a1;", "Lma/a;", "Lmp/x0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmp/x0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmp/x0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.a1 */
/* loaded from: classes14.dex */
public final class C52685a1 implements InterfaceC46460a<FlightsBagExperienceActionButtonFragment> {

    /* renamed from: a */
    @NotNull
    public static final C52685a1 f210963a = new C52685a1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "primary", "disabled", "style", "clientAction", "egcsOnClickAnalytics", IconElement.JSON_PROPERTY_ICON, "iconPosition", OTUXParamsKeys.OT_UX_WIDTH);

    /* renamed from: c */
    public static final int f210965c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsBagExperienceActionButtonFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        cl0 cl0VarFromJson = null;
        FlightsBagExperienceActionButtonFragment.ClientAction clientAction = null;
        List listFromJson = null;
        FlightsBagExperienceActionButtonFragment.Icon icon = null;
        u41 u41Var = null;
        s11 s11Var = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    cl0VarFromJson = C54430m9.f216829a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    clientAction = (FlightsBagExperienceActionButtonFragment.ClientAction) C46463b.m146339c(C52868y0.f211770a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C52875z0.f211804a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    icon = (FlightsBagExperienceActionButtonFragment.Icon) C46463b.m146338b(C46463b.m146339c(C52693b1.f210987a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    u41Var = (u41) C46463b.m146338b(C54878yd.f217278a).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    s11Var = (s11) C46463b.m146338b(C54914zc.f217314a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "disabled");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (cl0VarFromJson == null) {
                        C46471f.m146418a(reader, "style");
                        throw new KotlinNothingValueException();
                    }
                    if (clientAction == null) {
                        C46471f.m146418a(reader, "clientAction");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new FlightsBagExperienceActionButtonFragment(strFromJson, strFromJson2, zBooleanValue, cl0VarFromJson, clientAction, listFromJson, icon, u41Var, s11Var);
                    }
                    C46471f.m146418a(reader, "egcsOnClickAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsBagExperienceActionButtonFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("primary");
        c46496r0.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("disabled");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getDisabled()));
        writer.mo193593r0("style");
        C54430m9.f216829a.toJson(writer, customScalarAdapters, value.getStyle());
        writer.mo193593r0("clientAction");
        C46463b.m146339c(C52868y0.f211770a, true).toJson(writer, customScalarAdapters, value.getClientAction());
        writer.mo193593r0("egcsOnClickAnalytics");
        C46463b.m146337a(C46463b.m146339c(C52875z0.f211804a, true)).toJson(writer, customScalarAdapters, value.m166230d());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C52693b1.f210987a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("iconPosition");
        C46463b.m146338b(C54878yd.f217278a).toJson(writer, customScalarAdapters, value.getIconPosition());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_WIDTH);
        C46463b.m146338b(C54914zc.f217314a).toJson(writer, customScalarAdapters, value.getWidth());
    }
}
