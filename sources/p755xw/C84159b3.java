package p755xw;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.ax1;
import md0.jc3;
import nd0.C54046bs;
import nd0.C54220gj;
import org.jetbrains.annotations.NotNull;
import p755xw.PropertyNaturalKey;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyNaturalKeyImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxw/b3;", "Lma/a;", "Lxw/y2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxw/y2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxw/y2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xw.b3 */
/* loaded from: classes15.dex */
public final class C84159b3 implements InterfaceC46460a<PropertyNaturalKey> {

    /* renamed from: a */
    @NotNull
    public static final C84159b3 f346877a = new C84159b3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("checkIn", "checkOut", "id", "inventoryType", "noCreditCard", "ratePlanId", "ratePlanType", "roomTypeId", ShareLogConstants.ROOMS, "petsIncluded", "shoppingPath");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyNaturalKey fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertyNaturalKey.CheckIn checkIn = null;
        PropertyNaturalKey.CheckOut checkOut = null;
        String strFromJson = null;
        ax1 ax1VarFromJson = null;
        Boolean boolFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        List listFromJson = null;
        Boolean boolFromJson2 = null;
        jc3 jc3Var = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    checkIn = (PropertyNaturalKey.CheckIn) C46463b.m146339c(C84259z2.f347217a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    checkOut = (PropertyNaturalKey.CheckOut) C46463b.m146339c(C84154a3.f346867a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    ax1VarFromJson = C54220gj.f216613a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C84164c3.f346902a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    jc3Var = (jc3) C46463b.m146338b(C54046bs.f216434a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (checkIn == null) {
                        C46471f.m146418a(reader, "checkIn");
                        throw new KotlinNothingValueException();
                    }
                    if (checkOut == null) {
                        C46471f.m146418a(reader, "checkOut");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (ax1VarFromJson == null) {
                        C46471f.m146418a(reader, "inventoryType");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "ratePlanId");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "roomTypeId");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new PropertyNaturalKey(checkIn, checkOut, strFromJson, ax1VarFromJson, boolFromJson, strFromJson2, strFromJson3, strFromJson4, listFromJson, boolFromJson2, jc3Var);
                    }
                    C46471f.m146418a(reader, ShareLogConstants.ROOMS);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyNaturalKey value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("checkIn");
        C46463b.m146339c(C84259z2.f347217a, true).toJson(writer, customScalarAdapters, value.getCheckIn());
        writer.mo193593r0("checkOut");
        C46463b.m146339c(C84154a3.f346867a, true).toJson(writer, customScalarAdapters, value.getCheckOut());
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("inventoryType");
        C54220gj.f216613a.toJson(writer, customScalarAdapters, value.getInventoryType());
        writer.mo193593r0("noCreditCard");
        C46496r0<Boolean> c46496r0 = C46463b.f186418l;
        c46496r0.toJson(writer, customScalarAdapters, value.getNoCreditCard());
        writer.mo193593r0("ratePlanId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRatePlanId());
        writer.mo193593r0("ratePlanType");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getRatePlanType());
        writer.mo193593r0("roomTypeId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRoomTypeId());
        writer.mo193593r0(ShareLogConstants.ROOMS);
        C46463b.m146337a(C46463b.m146340d(C84164c3.f346902a, false, 1, null)).toJson(writer, customScalarAdapters, value.m265126j());
        writer.mo193593r0("petsIncluded");
        c46496r0.toJson(writer, customScalarAdapters, value.getPetsIncluded());
        writer.mo193593r0("shoppingPath");
        C46463b.m146338b(C54046bs.f216434a).toJson(writer, customScalarAdapters, value.getShoppingPath());
    }
}
