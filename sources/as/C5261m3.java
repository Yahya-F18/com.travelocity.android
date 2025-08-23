package as;

import as.FlightsSeatCellFragment;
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
import md0.c93;
import md0.pa1;
import nd0.C54633rr;
import nd0.C54694te;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsSeatCellFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Las/m3;", "Lma/a;", "Las/g3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Las/g3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Las/g3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.m3 */
/* loaded from: classes14.dex */
public final class C5261m3 implements InterfaceC46460a<FlightsSeatCellFragment> {

    /* renamed from: a */
    @NotNull
    public static final C5261m3 f28599a = new C5261m3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityMessage", "action", "clickAnalytics", "exitRowDialog", "selectedSeatAccessibility", IconElement.JSON_PROPERTY_ICON, "id", "isEmpty", "name", "theme", "info", "span", "variant", "__typename");

    /* renamed from: c */
    public static final int f28601c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsSeatCellFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        FlightsSeatCellFragment.Action action = null;
        List list = null;
        FlightsSeatCellFragment.ExitRowDialog exitRowDialog = null;
        FlightsSeatCellFragment.SelectedSeatAccessibility selectedSeatAccessibility = null;
        FlightsSeatCellFragment.Icon1 icon1 = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        pa1 pa1Var = null;
        FlightsSeatCellFragment.Info info = null;
        Integer numFromJson = null;
        c93 c93VarFromJson = null;
        String strFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    action = (FlightsSeatCellFragment.Action) C46463b.m146338b(C46463b.m146340d(C5221h3.f28411a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = boolFromJson;
                    strFromJson = strFromJson;
                    continue;
                case 2:
                    bool = boolFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C5237j3.f28505a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson;
                    exitRowDialog = (FlightsSeatCellFragment.ExitRowDialog) C46463b.m146338b(C46463b.m146339c(C5253l3.f28570a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson;
                    selectedSeatAccessibility = (FlightsSeatCellFragment.SelectedSeatAccessibility) C46463b.m146338b(C46463b.m146339c(C5289q3.f28707a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson;
                    icon1 = (FlightsSeatCellFragment.Icon1) C46463b.m146338b(C46463b.m146339c(C5268n3.f28624a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    pa1Var = (pa1) C46463b.m146338b(C54694te.f217094a).fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    bool = boolFromJson;
                    info = (FlightsSeatCellFragment.Info) C46463b.m146338b(C46463b.m146339c(C5282p3.f28683a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    continue;
                case 12:
                    c93VarFromJson = C54633rr.f217033a.fromJson(reader, customScalarAdapters);
                    continue;
                case 13:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    Boolean bool2 = boolFromJson;
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "isEmpty");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = bool2.booleanValue();
                    if (c93VarFromJson == null) {
                        C46471f.m146418a(reader, "variant");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 != null) {
                        return new FlightsSeatCellFragment(strFromJson, action, list, exitRowDialog, selectedSeatAccessibility, icon1, strFromJson2, zBooleanValue, strFromJson3, pa1Var, info, numFromJson, c93VarFromJson, strFromJson4);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsSeatCellFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146340d(C5221h3.f28411a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C5237j3.f28505a, true))).toJson(writer, customScalarAdapters, value.m24443c());
        writer.mo193593r0("exitRowDialog");
        C46463b.m146338b(C46463b.m146339c(C5253l3.f28570a, true)).toJson(writer, customScalarAdapters, value.getExitRowDialog());
        writer.mo193593r0("selectedSeatAccessibility");
        C46463b.m146338b(C46463b.m146339c(C5289q3.f28707a, true)).toJson(writer, customScalarAdapters, value.getSelectedSeatAccessibility());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C5268n3.f28624a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("id");
        c46496r0.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("isEmpty");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsEmpty()));
        writer.mo193593r0("name");
        c46496r0.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("theme");
        C46463b.m146338b(C54694te.f217094a).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("info");
        C46463b.m146338b(C46463b.m146339c(C5282p3.f28683a, true)).toJson(writer, customScalarAdapters, value.getInfo());
        writer.mo193593r0("span");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getSpan());
        writer.mo193593r0("variant");
        C54633rr.f217033a.toJson(writer, customScalarAdapters, value.getVariant());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
