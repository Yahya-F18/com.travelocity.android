package p60;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import p60.TripsUISelect;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUISelectImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lp60/e3;", "Lma/a;", "Lp60/a3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lp60/a3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lp60/a3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.e3 */
/* loaded from: classes16.dex */
public final class C59527e3 implements InterfaceC46460a<TripsUISelect> {

    /* renamed from: a */
    @NotNull
    public static final C59527e3 f236487a = new C59527e3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("clickstreamAnalytics", "disabled", "errorMessage", IconElement.JSON_PROPERTY_ICON, ConditionArgument.JSON_PROPERTY_IDENTIFIER, PillElement.JSON_PROPERTY_LABEL, UrlParamsAndKeys.optionsParam, "readOnly", "required", "value");

    /* renamed from: c */
    public static final int f236489c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUISelect fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        TripsUISelect.ClickstreamAnalytics clickstreamAnalytics = null;
        String strFromJson = null;
        TripsUISelect.Icon icon = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        List listFromJson = null;
        Boolean boolFromJson3 = null;
        String strFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson2;
                    clickstreamAnalytics = (TripsUISelect.ClickstreamAnalytics) C46463b.m146338b(C46463b.m146339c(C59509b3.f236414a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 2:
                    bool = boolFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson2;
                    icon = (TripsUISelect.Icon) C46463b.m146338b(C46463b.m146339c(C59515c3.f236437a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson2;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson2;
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bool = boolFromJson2;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C59521d3.f236469a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    bool = boolFromJson2;
                    boolFromJson3 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    bool = boolFromJson2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson2;
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "disabled");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, UrlParamsAndKeys.optionsParam);
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 != null) {
                        return new TripsUISelect(clickstreamAnalytics, zBooleanValue, strFromJson, icon, strFromJson2, strFromJson3, listFromJson, bool2.booleanValue(), boolFromJson3, strFromJson4);
                    }
                    C46471f.m146418a(reader, "readOnly");
                    throw new KotlinNothingValueException();
            }
            boolFromJson2 = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUISelect value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146338b(C46463b.m146339c(C59509b3.f236414a, true)).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
        writer.mo193593r0("disabled");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getDisabled()));
        writer.mo193593r0("errorMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C59515c3.f236437a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        InterfaceC46460a<String> interfaceC46460a2 = C46463b.f186407a;
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0(UrlParamsAndKeys.optionsParam);
        C46463b.m146337a(C46463b.m146339c(C59521d3.f236469a, true)).toJson(writer, customScalarAdapters, value.m186087g());
        writer.mo193593r0("readOnly");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getReadOnly()));
        writer.mo193593r0("required");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getRequired());
        writer.mo193593r0("value");
        c46496r0.toJson(writer, customScalarAdapters, value.getValue());
    }
}
