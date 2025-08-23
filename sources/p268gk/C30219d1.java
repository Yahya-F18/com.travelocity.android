package p268gk;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import p268gk.SmartFormPrefillSelection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SmartFormPrefillSelectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgk/d1;", "Lma/a;", "Lgk/x0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lgk/x0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lgk/x0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gk.d1 */
/* loaded from: classes13.dex */
public final class C30219d1 implements InterfaceC46460a<SmartFormPrefillSelection> {

    /* renamed from: a */
    @NotNull
    public static final C30219d1 f112996a = new C30219d1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(PillElement.JSON_PROPERTY_LABEL, "leftIcon", "listenerInputIds", "required", "rightIcon", "noPrefillOption", UrlParamsAndKeys.optionsParam, "analyticsData");

    /* renamed from: c */
    public static final int f112998c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SmartFormPrefillSelection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        SmartFormPrefillSelection.LeftIcon leftIcon = null;
        List list = null;
        SmartFormPrefillSelection.RightIcon rightIcon = null;
        SmartFormPrefillSelection.NoPrefillOption noPrefillOption = null;
        List listFromJson = null;
        SmartFormPrefillSelection.AnalyticsData analyticsData = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson;
                    leftIcon = (SmartFormPrefillSelection.LeftIcon) C46463b.m146338b(C46463b.m146339c(C30303z0.f113349a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    bool = boolFromJson;
                    rightIcon = (SmartFormPrefillSelection.RightIcon) C46463b.m146338b(C46463b.m146339c(C30215c1.f112984a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson;
                    noPrefillOption = (SmartFormPrefillSelection.NoPrefillOption) C46463b.m146338b(C46463b.m146339c(C30207a1.f112934a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bool = boolFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C30211b1.f112969a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson;
                    analyticsData = (SmartFormPrefillSelection.AnalyticsData) C46463b.m146338b(C46463b.m146340d(C30300y0.f113338a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson;
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "required");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = bool2.booleanValue();
                    if (listFromJson != null) {
                        return new SmartFormPrefillSelection(strFromJson, leftIcon, list, zBooleanValue, rightIcon, noPrefillOption, listFromJson, analyticsData);
                    }
                    C46471f.m146418a(reader, UrlParamsAndKeys.optionsParam);
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SmartFormPrefillSelection value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("leftIcon");
        C46463b.m146338b(C46463b.m146339c(C30303z0.f113349a, true)).toJson(writer, customScalarAdapters, value.getLeftIcon());
        writer.mo193593r0("listenerInputIds");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m90527d());
        writer.mo193593r0("required");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getRequired()));
        writer.mo193593r0("rightIcon");
        C46463b.m146338b(C46463b.m146339c(C30215c1.f112984a, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
        writer.mo193593r0("noPrefillOption");
        C46463b.m146338b(C46463b.m146339c(C30207a1.f112934a, true)).toJson(writer, customScalarAdapters, value.getNoPrefillOption());
        writer.mo193593r0(UrlParamsAndKeys.optionsParam);
        C46463b.m146337a(C46463b.m146339c(C30211b1.f112969a, true)).toJson(writer, customScalarAdapters, value.m90529f());
        writer.mo193593r0("analyticsData");
        C46463b.m146338b(C46463b.m146340d(C30300y0.f113338a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAnalyticsData());
    }
}
