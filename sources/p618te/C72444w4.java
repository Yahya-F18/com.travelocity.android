package p618te;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p618te.VacToggleMenuListItem;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VacToggleMenuListItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/w4;", "Lma/a;", "Lte/n4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/n4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/n4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.w4 */
/* loaded from: classes13.dex */
public final class C72444w4 implements InterfaceC46460a<VacToggleMenuListItem> {

    /* renamed from: a */
    @NotNull
    public static final C72444w4 f290727a = new C72444w4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("checked", "checkedAccessibilityLabel", "checkedAction", "checkedDescription", "checkedIcon", "checkedLabel", "checkedToast", "id", "uncheckedAccessibilityLabel", "uncheckedAction", "uncheckedDescription", "uncheckedIcon", "uncheckedLabel", "uncheckedToast", "checkedAnalytics", "uncheckedAnalytics");

    /* renamed from: c */
    public static final int f290729c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VacToggleMenuListItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        VacToggleMenuListItem.CheckedAction checkedAction = null;
        String strFromJson2 = null;
        VacToggleMenuListItem.CheckedIcon checkedIcon = null;
        String strFromJson3 = null;
        VacToggleMenuListItem.CheckedToast checkedToast = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        VacToggleMenuListItem.UncheckedAction uncheckedAction = null;
        String strFromJson6 = null;
        VacToggleMenuListItem.UncheckedIcon uncheckedIcon = null;
        String strFromJson7 = null;
        VacToggleMenuListItem.UncheckedToast uncheckedToast = null;
        List listFromJson = null;
        List listFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    checkedAction = (VacToggleMenuListItem.CheckedAction) C46463b.m146338b(C46463b.m146339c(C72356o4.f290390a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    checkedIcon = (VacToggleMenuListItem.CheckedIcon) C46463b.m146339c(C72378q4.f290457a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    checkedToast = (VacToggleMenuListItem.CheckedToast) C46463b.m146338b(C46463b.m146339c(C72389r4.f290499a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    uncheckedAction = (VacToggleMenuListItem.UncheckedAction) C46463b.m146338b(C46463b.m146339c(C72400s4.f290547a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    uncheckedIcon = (VacToggleMenuListItem.UncheckedIcon) C46463b.m146339c(C72422u4.f290650a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson7 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    uncheckedToast = (VacToggleMenuListItem.UncheckedToast) C46463b.m146338b(C46463b.m146339c(C72433v4.f290690a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    listFromJson = C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C72367p4.f290423a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 15:
                    listFromJson2 = C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C72411t4.f290580a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "checked");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (checkedIcon == null) {
                        C46471f.m146418a(reader, "checkedIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "checkedLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (uncheckedIcon == null) {
                        C46471f.m146418a(reader, "uncheckedIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson7 == null) {
                        C46471f.m146418a(reader, "uncheckedLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "checkedAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new VacToggleMenuListItem(zBooleanValue, strFromJson, checkedAction, strFromJson2, checkedIcon, strFromJson3, checkedToast, strFromJson4, strFromJson5, uncheckedAction, strFromJson6, uncheckedIcon, strFromJson7, uncheckedToast, listFromJson, listFromJson2);
                    }
                    C46471f.m146418a(reader, "uncheckedAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VacToggleMenuListItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("checked");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getChecked()));
        writer.mo193593r0("checkedAccessibilityLabel");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getCheckedAccessibilityLabel());
        writer.mo193593r0("checkedAction");
        C46463b.m146338b(C46463b.m146339c(C72356o4.f290390a, true)).toJson(writer, customScalarAdapters, value.getCheckedAction());
        writer.mo193593r0("checkedDescription");
        c46496r0.toJson(writer, customScalarAdapters, value.getCheckedDescription());
        writer.mo193593r0("checkedIcon");
        C46463b.m146339c(C72378q4.f290457a, true).toJson(writer, customScalarAdapters, value.getCheckedIcon());
        writer.mo193593r0("checkedLabel");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCheckedLabel());
        writer.mo193593r0("checkedToast");
        C46463b.m146338b(C46463b.m146339c(C72389r4.f290499a, true)).toJson(writer, customScalarAdapters, value.getCheckedToast());
        writer.mo193593r0("id");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("uncheckedAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getUncheckedAccessibilityLabel());
        writer.mo193593r0("uncheckedAction");
        C46463b.m146338b(C46463b.m146339c(C72400s4.f290547a, true)).toJson(writer, customScalarAdapters, value.getUncheckedAction());
        writer.mo193593r0("uncheckedDescription");
        c46496r0.toJson(writer, customScalarAdapters, value.getUncheckedDescription());
        writer.mo193593r0("uncheckedIcon");
        C46463b.m146339c(C72422u4.f290650a, true).toJson(writer, customScalarAdapters, value.getUncheckedIcon());
        writer.mo193593r0("uncheckedLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUncheckedLabel());
        writer.mo193593r0("uncheckedToast");
        C46463b.m146338b(C46463b.m146339c(C72433v4.f290690a, true)).toJson(writer, customScalarAdapters, value.getUncheckedToast());
        writer.mo193593r0("checkedAnalytics");
        C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C72367p4.f290423a, true))).toJson(writer, customScalarAdapters, value.m225950d());
        writer.mo193593r0("uncheckedAnalytics");
        C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C72411t4.f290580a, true))).toJson(writer, customScalarAdapters, value.m225958l());
    }
}
