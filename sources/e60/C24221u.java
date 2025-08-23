package e60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e60.TripsUIActionCountToggle;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIActionCountToggleImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le60/u;", "Lma/a;", "Le60/r;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le60/r;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le60/r;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.u */
/* loaded from: classes16.dex */
public final class C24221u implements InterfaceC46460a<TripsUIActionCountToggle> {

    /* renamed from: a */
    @NotNull
    public static final C24221u f85623a = new C24221u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("checked", "checkedAccessibility", "checkedAnalytics", "checkedCount", "checkedIcon", "uncheckedAccessibility", "uncheckedAnalytics", "uncheckedCount", "uncheckedIcon");

    /* renamed from: c */
    public static final int f85625c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIActionCountToggle fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        String strFromJson = null;
        TripsUIActionCountToggle.CheckedAnalytics checkedAnalytics = null;
        TripsUIActionCountToggle.CheckedIcon checkedIcon = null;
        String strFromJson2 = null;
        TripsUIActionCountToggle.UncheckedAnalytics uncheckedAnalytics = null;
        TripsUIActionCountToggle.UncheckedIcon uncheckedIcon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    num = numFromJson;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    num = numFromJson;
                    checkedAnalytics = (TripsUIActionCountToggle.CheckedAnalytics) C46463b.m146339c(C24213s.f85593a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    num = numFromJson;
                    checkedIcon = (TripsUIActionCountToggle.CheckedIcon) C46463b.m146339c(C24217t.f85611a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    num = numFromJson;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    num = numFromJson;
                    uncheckedAnalytics = (TripsUIActionCountToggle.UncheckedAnalytics) C46463b.m146339c(C24225v.f85641a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    num = numFromJson;
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    num = numFromJson;
                    uncheckedIcon = (TripsUIActionCountToggle.UncheckedIcon) C46463b.m146339c(C24229w.f85656a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Integer num2 = numFromJson;
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "checked");
                        throw new KotlinNothingValueException();
                    }
                    Integer num3 = numFromJson2;
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "checkedAccessibility");
                        throw new KotlinNothingValueException();
                    }
                    if (checkedAnalytics == null) {
                        C46471f.m146418a(reader, "checkedAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (num2 == null) {
                        C46471f.m146418a(reader, "checkedCount");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue = num2.intValue();
                    if (checkedIcon == null) {
                        C46471f.m146418a(reader, "checkedIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "uncheckedAccessibility");
                        throw new KotlinNothingValueException();
                    }
                    if (uncheckedAnalytics == null) {
                        C46471f.m146418a(reader, "uncheckedAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (num3 == null) {
                        C46471f.m146418a(reader, "uncheckedCount");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue2 = num3.intValue();
                    if (uncheckedIcon != null) {
                        return new TripsUIActionCountToggle(zBooleanValue, strFromJson, checkedAnalytics, iIntValue, checkedIcon, strFromJson2, uncheckedAnalytics, iIntValue2, uncheckedIcon);
                    }
                    C46471f.m146418a(reader, "uncheckedIcon");
                    throw new KotlinNothingValueException();
            }
            numFromJson = num;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIActionCountToggle value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("checked");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getChecked()));
        writer.mo193593r0("checkedAccessibility");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCheckedAccessibility());
        writer.mo193593r0("checkedAnalytics");
        C46463b.m146339c(C24213s.f85593a, true).toJson(writer, customScalarAdapters, value.getCheckedAnalytics());
        writer.mo193593r0("checkedCount");
        InterfaceC46460a<Integer> interfaceC46460a2 = C46463b.f186408b;
        interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getCheckedCount()));
        writer.mo193593r0("checkedIcon");
        C46463b.m146339c(C24217t.f85611a, true).toJson(writer, customScalarAdapters, value.getCheckedIcon());
        writer.mo193593r0("uncheckedAccessibility");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUncheckedAccessibility());
        writer.mo193593r0("uncheckedAnalytics");
        C46463b.m146339c(C24225v.f85641a, true).toJson(writer, customScalarAdapters, value.getUncheckedAnalytics());
        writer.mo193593r0("uncheckedCount");
        interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getUncheckedCount()));
        writer.mo193593r0("uncheckedIcon");
        C46463b.m146339c(C24229w.f85656a, true).toJson(writer, customScalarAdapters, value.getUncheckedIcon());
    }
}
