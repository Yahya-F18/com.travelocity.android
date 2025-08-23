package p497oy;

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
import p497oy.PropertyInfoContentItem;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyInfoContentItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/tc;", "Lma/a;", "Loy/oc;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/oc;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/oc;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.tc */
/* loaded from: classes15.dex */
public final class C58864tc implements InterfaceC46460a<PropertyInfoContentItem> {

    /* renamed from: a */
    @NotNull
    public static final C58864tc f233960a = new C58864tc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(TextNodeElement.JSON_PROPERTY_TEXT, "state", "background", "primary", "moreInfo", IconElement.JSON_PROPERTY_ICON, "subItems", "highlights", "themeProvider");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyInfoContentItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        PropertyInfoContentItem.Primary primary = null;
        String strFromJson4 = null;
        PropertyInfoContentItem.Icon icon = null;
        PropertyInfoContentItem.SubItems subItems = null;
        PropertyInfoContentItem.Highlights highlights = null;
        PropertyInfoContentItem.ThemeProvider themeProvider = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    primary = (PropertyInfoContentItem.Primary) C46463b.m146338b(C46463b.m146339c(C58847sc.f233916a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    icon = (PropertyInfoContentItem.Icon) C46463b.m146338b(C46463b.m146339c(C58811qc.f233817a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    subItems = (PropertyInfoContentItem.SubItems) C46463b.m146338b(C46463b.m146340d(C58881uc.f234011a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    highlights = (PropertyInfoContentItem.Highlights) C46463b.m146338b(C46463b.m146339c(C58793pc.f233762a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    themeProvider = (PropertyInfoContentItem.ThemeProvider) C46463b.m146338b(C46463b.m146339c(C58898vc.f234128a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson != null) {
                        return new PropertyInfoContentItem(strFromJson, strFromJson2, strFromJson3, primary, strFromJson4, icon, subItems, highlights, themeProvider);
                    }
                    C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyInfoContentItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("state");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("background");
        c46496r0.toJson(writer, customScalarAdapters, value.getBackground());
        writer.mo193593r0("primary");
        C46463b.m146338b(C46463b.m146339c(C58847sc.f233916a, true)).toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("moreInfo");
        c46496r0.toJson(writer, customScalarAdapters, value.getMoreInfo());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C58811qc.f233817a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("subItems");
        C46463b.m146338b(C46463b.m146340d(C58881uc.f234011a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSubItems());
        writer.mo193593r0("highlights");
        C46463b.m146338b(C46463b.m146339c(C58793pc.f233762a, true)).toJson(writer, customScalarAdapters, value.getHighlights());
        writer.mo193593r0("themeProvider");
        C46463b.m146338b(C46463b.m146339c(C58898vc.f234128a, true)).toJson(writer, customScalarAdapters, value.getThemeProvider());
    }
}
