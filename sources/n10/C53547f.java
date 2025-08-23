package n10;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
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
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsSearchFormLocationFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ln10/f;", "Lma/a;", "Ln10/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ln10/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ln10/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n10.f */
/* loaded from: classes15.dex */
public final class C53547f implements InterfaceC46460a<EgdsSearchFormLocationField> {

    /* renamed from: a */
    @NotNull
    public static final C53547f f214469a = new C53547f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "egdsElementId", "errorMessage", "instructions", PillElement.JSON_PROPERTY_LABEL, "labelTemplate", "leftIcon", "placeholder", "required", "rightIcon", "validations", "changeAnalytics", "closeAnalytics", "regionId", "value", "multiLocations", "debounceRate", "airportCode", "coordinates", PSRSortAndFilterViewModel.PSRFilterConstants.HOTEL_ID_FILTER);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsSearchFormLocationField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsSearchFormLocationField.Action action = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        EgdsSearchFormLocationField.LabelTemplate labelTemplate = null;
        EgdsSearchFormLocationField.LeftIcon leftIcon = null;
        String strFromJson5 = null;
        Boolean boolFromJson = null;
        EgdsSearchFormLocationField.RightIcon rightIcon = null;
        List list = null;
        EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics = null;
        EgdsSearchFormLocationField.CloseAnalytics closeAnalytics = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        List list2 = null;
        Integer numFromJson = null;
        String strFromJson8 = null;
        EgdsSearchFormLocationField.Coordinates coordinates = null;
        String strFromJson9 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    action = (EgdsSearchFormLocationField.Action) C46463b.m146338b(C46463b.m146339c(C53539b.f214445a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    labelTemplate = (EgdsSearchFormLocationField.LabelTemplate) C46463b.m146338b(C46463b.m146339c(C53549g.f214473a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    leftIcon = (EgdsSearchFormLocationField.LeftIcon) C46463b.m146338b(C46463b.m146339c(C53550h.f214475a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    rightIcon = (EgdsSearchFormLocationField.RightIcon) C46463b.m146338b(C46463b.m146339c(C53552j.f214479a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C53553k.f214481a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    changeAnalytics = (EgdsSearchFormLocationField.ChangeAnalytics) C46463b.m146338b(C46463b.m146339c(C53541c.f214449a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    closeAnalytics = (EgdsSearchFormLocationField.CloseAnalytics) C46463b.m146338b(C46463b.m146339c(C53543d.f214453a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 15:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C53551i.f214477a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 16:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 17:
                    strFromJson8 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 18:
                    coordinates = (EgdsSearchFormLocationField.Coordinates) C46463b.m146338b(C46463b.m146339c(C53545e.f214457a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 19:
                    strFromJson9 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson != null) {
                        return new EgdsSearchFormLocationField(action, strFromJson, strFromJson2, strFromJson3, strFromJson4, labelTemplate, leftIcon, strFromJson5, boolFromJson, rightIcon, list, changeAnalytics, closeAnalytics, strFromJson6, strFromJson7, list2, numFromJson, strFromJson8, coordinates, strFromJson9);
                    }
                    C46471f.m146418a(reader, "egdsElementId");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsSearchFormLocationField value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C53539b.f214445a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("egdsElementId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("errorMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("instructions");
        c46496r0.toJson(writer, customScalarAdapters, value.getInstructions());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        c46496r0.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("labelTemplate");
        C46463b.m146338b(C46463b.m146339c(C53549g.f214473a, true)).toJson(writer, customScalarAdapters, value.getLabelTemplate());
        writer.mo193593r0("leftIcon");
        C46463b.m146338b(C46463b.m146339c(C53550h.f214475a, true)).toJson(writer, customScalarAdapters, value.getLeftIcon());
        writer.mo193593r0("placeholder");
        c46496r0.toJson(writer, customScalarAdapters, value.getPlaceholder());
        writer.mo193593r0("required");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getRequired());
        writer.mo193593r0("rightIcon");
        C46463b.m146338b(C46463b.m146339c(C53552j.f214479a, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
        writer.mo193593r0("validations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C53553k.f214481a, true))).toJson(writer, customScalarAdapters, value.m167794u());
        writer.mo193593r0("changeAnalytics");
        C46463b.m146338b(C46463b.m146339c(C53541c.f214449a, true)).toJson(writer, customScalarAdapters, value.getChangeAnalytics());
        writer.mo193593r0("closeAnalytics");
        C46463b.m146338b(C46463b.m146339c(C53543d.f214453a, true)).toJson(writer, customScalarAdapters, value.getCloseAnalytics());
        writer.mo193593r0("regionId");
        c46496r0.toJson(writer, customScalarAdapters, value.getRegionId());
        writer.mo193593r0("value");
        c46496r0.toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0("multiLocations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C53551i.f214477a, true))).toJson(writer, customScalarAdapters, value.m167788o());
        writer.mo193593r0("debounceRate");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getDebounceRate());
        writer.mo193593r0("airportCode");
        c46496r0.toJson(writer, customScalarAdapters, value.getAirportCode());
        writer.mo193593r0("coordinates");
        C46463b.m146338b(C46463b.m146339c(C53545e.f214457a, true)).toJson(writer, customScalarAdapters, value.getCoordinates());
        writer.mo193593r0(PSRSortAndFilterViewModel.PSRFilterConstants.HOTEL_ID_FILTER);
        c46496r0.toJson(writer, customScalarAdapters, value.getPinnedPropertyId());
    }
}
