package p707wk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityOfferTicketTypeImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/q5;", "Lma/a;", "Lwk/p5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/p5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/p5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.q5 */
/* loaded from: classes13.dex */
public final class C79822q5 implements InterfaceC46460a<ActivityOfferTicketType> {

    /* renamed from: a */
    @NotNull
    public static final C79822q5 f329446a = new C79822q5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("minSelectableCount", "maxSelectableCount", "defaultSelectedCount", "step", PillElement.JSON_PROPERTY_LABEL, "promoId", "restrictionText", "ticketKey", "ticketSingular", "ticketPlural", "prices");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityOfferTicketType fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        Integer numFromJson3 = null;
        Integer numFromJson4 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    numFromJson3 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    numFromJson4 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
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
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C79848s5.f329605a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "minSelectableCount");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue = numFromJson.intValue();
                    if (numFromJson2 == null) {
                        C46471f.m146418a(reader, "maxSelectableCount");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue2 = numFromJson2.intValue();
                    if (numFromJson3 == null) {
                        C46471f.m146418a(reader, "defaultSelectedCount");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue3 = numFromJson3.intValue();
                    if (numFromJson4 == null) {
                        C46471f.m146418a(reader, "step");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue4 = numFromJson4.intValue();
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "ticketKey");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "ticketSingular");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson6 == null) {
                        C46471f.m146418a(reader, "ticketPlural");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new ActivityOfferTicketType(iIntValue, iIntValue2, iIntValue3, iIntValue4, strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, listFromJson);
                    }
                    C46471f.m146418a(reader, "prices");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityOfferTicketType value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("minSelectableCount");
        InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMinSelectableCount()));
        writer.mo193593r0("maxSelectableCount");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMaxSelectableCount()));
        writer.mo193593r0("defaultSelectedCount");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getDefaultSelectedCount()));
        writer.mo193593r0("step");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getStep()));
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        InterfaceC46460a<String> interfaceC46460a2 = C46463b.f186407a;
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("promoId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getPromoId());
        writer.mo193593r0("restrictionText");
        c46496r0.toJson(writer, customScalarAdapters, value.getRestrictionText());
        writer.mo193593r0("ticketKey");
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getTicketKey());
        writer.mo193593r0("ticketSingular");
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getTicketSingular());
        writer.mo193593r0("ticketPlural");
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getTicketPlural());
        writer.mo193593r0("prices");
        C46463b.m146337a(C46463b.m146340d(C79848s5.f329605a, false, 1, null)).toJson(writer, customScalarAdapters, value.m251679e());
    }
}
