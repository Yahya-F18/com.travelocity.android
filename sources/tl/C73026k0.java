package tl;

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
import ma.InterfaceC46460a;
import md0.EnumC50775tv;
import nd0.C54131e4;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.CarDetailsCardMapMarker;

/* compiled from: CarDetailsCardMapMarkerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/k0;", "Lma/a;", "Ltl/i0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/i0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/i0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.k0 */
/* loaded from: classes14.dex */
public final class C73026k0 implements InterfaceC46460a<CarDetailsCardMapMarker> {

    /* renamed from: a */
    @NotNull
    public static final C73026k0 f294769a = new C73026k0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("labelText", "type", "action", "coordinates", IconElement.JSON_PROPERTY_ICON, "itemCard");

    /* renamed from: c */
    public static final int f294771c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailsCardMapMarker fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        EnumC50775tv enumC50775tvFromJson = null;
        CarDetailsCardMapMarker.Action action = null;
        CarDetailsCardMapMarker.Coordinates coordinates = null;
        CarDetailsCardMapMarker.Icon icon = null;
        CarDetailsCardMapMarker.ItemCard itemCard = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                enumC50775tvFromJson = C54131e4.f216522a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                action = (CarDetailsCardMapMarker.Action) C46463b.m146339c(C73014j0.f294724a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                coordinates = (CarDetailsCardMapMarker.Coordinates) C46463b.m146339c(C73038l0.f294807a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                icon = (CarDetailsCardMapMarker.Icon) C46463b.m146338b(C46463b.m146339c(C73050m0.f294846a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                itemCard = (CarDetailsCardMapMarker.ItemCard) C46463b.m146339c(C73062n0.f294925a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "labelText");
            throw new KotlinNothingValueException();
        }
        if (enumC50775tvFromJson == null) {
            C46471f.m146418a(reader, "type");
            throw new KotlinNothingValueException();
        }
        if (action == null) {
            C46471f.m146418a(reader, "action");
            throw new KotlinNothingValueException();
        }
        if (coordinates == null) {
            C46471f.m146418a(reader, "coordinates");
            throw new KotlinNothingValueException();
        }
        if (itemCard != null) {
            return new CarDetailsCardMapMarker(strFromJson, enumC50775tvFromJson, action, coordinates, icon, itemCard);
        }
        C46471f.m146418a(reader, "itemCard");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailsCardMapMarker value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("labelText");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLabelText());
        writer.mo193593r0("type");
        C54131e4.f216522a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("action");
        C46463b.m146339c(C73014j0.f294724a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("coordinates");
        C46463b.m146339c(C73038l0.f294807a, true).toJson(writer, customScalarAdapters, value.getCoordinates());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C73050m0.f294846a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("itemCard");
        C46463b.m146339c(C73062n0.f294925a, true).toJson(writer, customScalarAdapters, value.getItemCard());
    }
}
