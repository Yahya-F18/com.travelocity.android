package tl;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.CarBreakupLineItem;

/* compiled from: CarBreakupLineItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/q;", "Lma/a;", "Ltl/o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.q */
/* loaded from: classes14.dex */
public final class C73097q implements InterfaceC46460a<CarBreakupLineItem> {

    /* renamed from: a */
    @NotNull
    public static final C73097q f295107a = new C73097q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(IconElement.JSON_PROPERTY_ICON, "mark", "dialogContent", "openDialogAction", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "subText", "value", "theme", "richValue");

    /* renamed from: c */
    public static final int f295109c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarBreakupLineItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarBreakupLineItem.Icon icon = null;
        CarBreakupLineItem.Mark mark = null;
        CarBreakupLineItem.DialogContent dialogContent = null;
        CarBreakupLineItem.OpenDialogAction openDialogAction = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        CarBreakupLineItem.RichValue richValue = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    icon = (CarBreakupLineItem.Icon) C46463b.m146338b(C46463b.m146339c(C73132t.f295211a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    mark = (CarBreakupLineItem.Mark) C46463b.m146338b(C46463b.m146340d(C73143u.f295261a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    dialogContent = (CarBreakupLineItem.DialogContent) C46463b.m146338b(C46463b.m146340d(C73121s.f295178a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    openDialogAction = (CarBreakupLineItem.OpenDialogAction) C46463b.m146338b(C46463b.m146339c(C73154v.f295366a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    richValue = (CarBreakupLineItem.RichValue) C46463b.m146338b(C46463b.m146339c(C73165w.f295407a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 != null) {
                        return new CarBreakupLineItem(icon, mark, dialogContent, openDialogAction, strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, richValue);
                    }
                    C46471f.m146418a(reader, "value");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarBreakupLineItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C73132t.f295211a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("mark");
        C46463b.m146338b(C46463b.m146340d(C73143u.f295261a, false, 1, null)).toJson(writer, customScalarAdapters, value.getMark());
        writer.mo193593r0("dialogContent");
        C46463b.m146338b(C46463b.m146340d(C73121s.f295178a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDialogContent());
        writer.mo193593r0("openDialogAction");
        C46463b.m146338b(C46463b.m146339c(C73154v.f295366a, true)).toJson(writer, customScalarAdapters, value.getOpenDialogAction());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("subText");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubText());
        writer.mo193593r0("value");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0("theme");
        c46496r0.toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("richValue");
        C46463b.m146338b(C46463b.m146339c(C73165w.f295407a, true)).toJson(writer, customScalarAdapters, value.getRichValue());
    }
}
