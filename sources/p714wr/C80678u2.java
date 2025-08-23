package p714wr;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.u41;
import nd0.C54878yd;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightExperienceActionLinkFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightExperienceActionLinkFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/u2;", "Lma/a;", "Lwr/r2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/r2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/r2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.u2 */
/* loaded from: classes14.dex */
public final class C80678u2 implements InterfaceC46460a<FlightExperienceActionLinkFragment> {

    /* renamed from: a */
    @NotNull
    public static final C80678u2 f333476a = new C80678u2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "primary", "disabled", "egcsOnClickAnalytics", IconElement.JSON_PROPERTY_ICON, "iconPosition", "clientAction");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightExperienceActionLinkFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        FlightExperienceActionLinkFragment.Icon icon = null;
        u41 u41Var = null;
        FlightExperienceActionLinkFragment.ClientAction clientAction = null;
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
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C80657t2.f333365a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    icon = (FlightExperienceActionLinkFragment.Icon) C46463b.m146338b(C46463b.m146339c(C80699v2.f333549a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    u41Var = (u41) C46463b.m146338b(C54878yd.f217278a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    clientAction = (FlightExperienceActionLinkFragment.ClientAction) C46463b.m146339c(C80636s2.f333304a, true).fromJson(reader, customScalarAdapters);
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
                    if (clientAction != null) {
                        return new FlightExperienceActionLinkFragment(strFromJson, strFromJson2, zBooleanValue, listFromJson, icon, u41Var, clientAction);
                    }
                    C46471f.m146418a(reader, "clientAction");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightExperienceActionLinkFragment value) {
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
        writer.mo193593r0("egcsOnClickAnalytics");
        C46463b.m146337a(C46463b.m146339c(C80657t2.f333365a, true)).toJson(writer, customScalarAdapters, value.m254983d());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C80699v2.f333549a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("iconPosition");
        C46463b.m146338b(C54878yd.f217278a).toJson(writer, customScalarAdapters, value.getIconPosition());
        writer.mo193593r0("clientAction");
        C46463b.m146339c(C80636s2.f333304a, true).toJson(writer, customScalarAdapters, value.getClientAction());
    }
}
