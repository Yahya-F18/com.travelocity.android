package p654uv;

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
import md0.xa3;
import nd0.C54855xr;
import org.jetbrains.annotations.NotNull;
import p654uv.LodgingShoppingButton;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingShoppingButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luv/f;", "Lma/a;", "Luv/c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luv/c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luv/c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uv.f */
/* loaded from: classes15.dex */
public final class C76506f implements InterfaceC46460a<LodgingShoppingButton> {

    /* renamed from: a */
    @NotNull
    public static final C76506f f310311a = new C76506f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("actionId", "buttonType", "primary", Constants.HOTEL_FILTER_ACCESSIBILITY, "disabled", IconElement.JSON_PROPERTY_ICON, "actions");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingShoppingButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        xa3 xa3VarFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        LodgingShoppingButton.Icon icon = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    xa3VarFromJson = C54855xr.f217255a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    icon = (LodgingShoppingButton.Icon) C46463b.m146338b(C46463b.m146339c(C76504e.f310307a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76502d.f310303a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "actionId");
                        throw new KotlinNothingValueException();
                    }
                    if (xa3VarFromJson == null) {
                        C46471f.m146418a(reader, "buttonType");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson != null) {
                        return new LodgingShoppingButton(strFromJson, xa3VarFromJson, strFromJson2, strFromJson3, boolFromJson.booleanValue(), icon, list);
                    }
                    C46471f.m146418a(reader, "disabled");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingShoppingButton value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("actionId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getActionId());
        writer.mo193593r0("buttonType");
        C54855xr.f217255a.toJson(writer, customScalarAdapters, value.getButtonType());
        writer.mo193593r0("primary");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("disabled");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getDisabled()));
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C76504e.f310307a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("actions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76502d.f310303a, true))).toJson(writer, customScalarAdapters, value.m239689c());
    }
}
