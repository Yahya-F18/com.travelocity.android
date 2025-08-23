package ke;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import ke.LodgingMapMarker;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.qn0;
import nd0.C54874y9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingMapMarkerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lke/j2;", "Lma/a;", "Lke/h2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lke/h2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lke/h2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.j2 */
/* loaded from: classes12.dex */
public final class C40182j2 implements InterfaceC46460a<LodgingMapMarker> {

    /* renamed from: a */
    @NotNull
    public static final C40182j2 f156380a = new C40182j2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("card", "markerStatus", "markerPosition", "markerIconType", "markerType", "lodgingMapMarkerText");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingMapMarker fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LodgingMapMarker.Card card = null;
        qn0 qn0Var = null;
        LodgingMapMarker.MarkerPosition markerPosition = null;
        List listFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                card = (LodgingMapMarker.Card) C46463b.m146338b(C46463b.m146339c(C40176i2.f156349a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                qn0Var = (qn0) C46463b.m146338b(C54874y9.f217274a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                markerPosition = (LodgingMapMarker.MarkerPosition) C46463b.m146339c(C40188k2.f156397a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (markerPosition == null) {
            C46471f.m146418a(reader, "markerPosition");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "markerIconType");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "markerType");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new LodgingMapMarker(card, qn0Var, markerPosition, listFromJson, strFromJson, strFromJson2);
        }
        C46471f.m146418a(reader, "lodgingMapMarkerText");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingMapMarker value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("card");
        C46463b.m146338b(C46463b.m146339c(C40176i2.f156349a, true)).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("markerStatus");
        C46463b.m146338b(C54874y9.f217274a).toJson(writer, customScalarAdapters, value.getMarkerStatus());
        writer.mo193593r0("markerPosition");
        C46463b.m146339c(C40188k2.f156397a, true).toJson(writer, customScalarAdapters, value.getMarkerPosition());
        writer.mo193593r0("markerIconType");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m120647c());
        writer.mo193593r0("markerType");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMarkerType());
        writer.mo193593r0("lodgingMapMarkerText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLodgingMapMarkerText());
    }
}
