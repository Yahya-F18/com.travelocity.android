package mp;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.u41;
import mp.FlightsBagExperienceActionLinkFragment;
import nd0.C54878yd;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsBagExperienceActionLinkFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmp/g1;", "Lma/a;", "Lmp/c1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmp/c1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmp/c1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.g1 */
/* loaded from: classes14.dex */
public final class C52733g1 implements InterfaceC46460a<FlightsBagExperienceActionLinkFragment> {

    /* renamed from: a */
    @NotNull
    public static final C52733g1 f211181a = new C52733g1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "disabled", "egcsOnClickAnalytics", "egcsAnalytics", IconElement.JSON_PROPERTY_ICON, "clientAction", "iconPosition", "primary");

    /* renamed from: c */
    public static final int f211183c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsBagExperienceActionLinkFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        List listFromJson = null;
        List listFromJson2 = null;
        FlightsBagExperienceActionLinkFragment.Icon icon = null;
        FlightsBagExperienceActionLinkFragment.ClientAction clientAction = null;
        u41 u41Var = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C52725f1.f211153a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C52717e1.f211129a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    icon = (FlightsBagExperienceActionLinkFragment.Icon) C46463b.m146338b(C46463b.m146339c(C52741h1.f211216a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    clientAction = (FlightsBagExperienceActionLinkFragment.ClientAction) C46463b.m146339c(C52709d1.f211101a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    u41Var = (u41) C46463b.m146338b(C54878yd.f217278a).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "disabled");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "egcsOnClickAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "egcsAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (clientAction != null) {
                        return new FlightsBagExperienceActionLinkFragment(strFromJson, zBooleanValue, listFromJson, listFromJson2, icon, clientAction, u41Var, strFromJson2);
                    }
                    C46471f.m146418a(reader, "clientAction");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsBagExperienceActionLinkFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("disabled");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getDisabled()));
        writer.mo193593r0("egcsOnClickAnalytics");
        C46463b.m146337a(C46463b.m146339c(C52725f1.f211153a, true)).toJson(writer, customScalarAdapters, value.m165656e());
        writer.mo193593r0("egcsAnalytics");
        C46463b.m146337a(C46463b.m146339c(C52717e1.f211129a, true)).toJson(writer, customScalarAdapters, value.m165655d());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C52741h1.f211216a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("clientAction");
        C46463b.m146339c(C52709d1.f211101a, true).toJson(writer, customScalarAdapters, value.getClientAction());
        writer.mo193593r0("iconPosition");
        C46463b.m146338b(C54878yd.f217278a).toJson(writer, customScalarAdapters, value.getIconPosition());
        writer.mo193593r0("primary");
        c46496r0.toJson(writer, customScalarAdapters, value.getPrimary());
    }
}
