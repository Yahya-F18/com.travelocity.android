package p415lq;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import md0.bm0;
import md0.sn3;
import md0.tn3;
import nd0.C54652s9;
import nd0.C54746ut;
import nd0.C54783vt;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsEgdsStylizedTextImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/n5;", "Lma/a;", "Llq/m5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/m5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/m5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.n5 */
/* loaded from: classes14.dex */
public final class C44814n5 implements InterfaceC46460a<FlightsEgdsStylizedText> {

    /* renamed from: a */
    @NotNull
    public static final C44814n5 f180035a = new C44814n5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "size", TextNodeElement.JSON_PROPERTY_TEXT, "theme", TextElement.JSON_PROPERTY_WEIGHT, "decorative", "__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsEgdsStylizedText fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        sn3 sn3Var = null;
        tn3 tn3Var = null;
        bm0 bm0Var = null;
        String strFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    sn3Var = (sn3) C46463b.m146338b(C54746ut.f217146a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    tn3Var = (tn3) C46463b.m146338b(C54783vt.f217183a).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bm0Var = (bm0) C46463b.m146338b(C54652s9.f217052a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 != null) {
                        return new FlightsEgdsStylizedText(strFromJson, strFromJson2, strFromJson3, sn3Var, tn3Var, bm0Var, strFromJson4);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsEgdsStylizedText value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("size");
        c46496r0.toJson(writer, customScalarAdapters, value.getSize());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("theme");
        C46463b.m146338b(C54746ut.f217146a).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0(TextElement.JSON_PROPERTY_WEIGHT);
        C46463b.m146338b(C54783vt.f217183a).toJson(writer, customScalarAdapters, value.getWeight());
        writer.mo193593r0("decorative");
        C46463b.m146338b(C54652s9.f217052a).toJson(writer, customScalarAdapters, value.getDecorative());
        writer.mo193593r0("__typename");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
