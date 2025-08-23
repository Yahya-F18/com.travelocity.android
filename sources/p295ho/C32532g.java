package p295ho;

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
import md0.a20;
import nd0.C54280i5;
import org.jetbrains.annotations.NotNull;
import p295ho.CollectionClickstreamPayload;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CollectionClickstreamPayloadImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lho/g;", "Lma/a;", "Lho/e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lho/e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lho/e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ho.g */
/* loaded from: classes14.dex */
public final class C32532g implements InterfaceC46460a<CollectionClickstreamPayload> {

    /* renamed from: a */
    @NotNull
    public static final C32532g f122309a = new C32532g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collectionId", "collectionType", "productId", "destinationGeoId", "trackingId", "componentPosition", "componentName", "componentId", "categoryId", "globalResponseId", "responseId", "categoryList", "productList", "imageList", "imageGallery", "saveToTrip");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0029. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CollectionClickstreamPayload fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        CollectionClickstreamPayload.SaveToTrip saveToTrip;
        a20 a20Var;
        a20 a20Var2;
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        a20 a20VarFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        Integer numFromJson = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        String strFromJson9 = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        CollectionClickstreamPayload.ImageGallery imageGallery = null;
        CollectionClickstreamPayload.SaveToTrip saveToTrip2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20VarFromJson;
                case 1:
                    saveToTrip = saveToTrip2;
                    a20VarFromJson = C54280i5.f216675a.fromJson(reader, customScalarAdapters);
                    saveToTrip2 = saveToTrip;
                case 2:
                    a20Var = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var;
                    saveToTrip2 = saveToTrip;
                case 3:
                    a20Var = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var;
                    saveToTrip2 = saveToTrip;
                case 4:
                    a20Var = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var;
                    saveToTrip2 = saveToTrip;
                case 5:
                    a20Var = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var;
                    saveToTrip2 = saveToTrip;
                case 6:
                    a20Var = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var;
                    saveToTrip2 = saveToTrip;
                case 7:
                    a20Var = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var;
                    saveToTrip2 = saveToTrip;
                case 8:
                    a20Var = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var;
                    saveToTrip2 = saveToTrip;
                case 9:
                    a20Var = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    strFromJson8 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var;
                    saveToTrip2 = saveToTrip;
                case 10:
                    a20Var = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    strFromJson9 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var;
                    saveToTrip2 = saveToTrip;
                case 11:
                    a20Var2 = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    str = strFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C32531f.f122307a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var2;
                    strFromJson = str;
                    saveToTrip2 = saveToTrip;
                case 12:
                    a20Var2 = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    str = strFromJson;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C32536k.f122317a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var2;
                    strFromJson = str;
                    saveToTrip2 = saveToTrip;
                case 13:
                    a20Var2 = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    str = strFromJson;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C32534i.f122313a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var2;
                    strFromJson = str;
                    saveToTrip2 = saveToTrip;
                case 14:
                    a20Var2 = a20VarFromJson;
                    saveToTrip = saveToTrip2;
                    str = strFromJson;
                    imageGallery = (CollectionClickstreamPayload.ImageGallery) C46463b.m146338b(C46463b.m146340d(C32533h.f122311a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    a20VarFromJson = a20Var2;
                    strFromJson = str;
                    saveToTrip2 = saveToTrip;
                case 15:
                    a20VarFromJson = a20VarFromJson;
                    strFromJson = strFromJson;
                    saveToTrip2 = (CollectionClickstreamPayload.SaveToTrip) C46463b.m146338b(C46463b.m146340d(C32538m.f122321a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "collectionId");
                throw new KotlinNothingValueException();
            }
            if (a20VarFromJson != null) {
                return new CollectionClickstreamPayload(strFromJson, a20VarFromJson, strFromJson2, strFromJson3, strFromJson4, numFromJson, strFromJson5, strFromJson6, strFromJson7, strFromJson8, strFromJson9, list, list2, list3, imageGallery, saveToTrip2);
            }
            C46471f.m146418a(reader, "collectionType");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CollectionClickstreamPayload value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collectionId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getCollectionId());
        writer.mo193593r0("collectionType");
        C54280i5.f216675a.toJson(writer, customScalarAdapters, value.getCollectionType());
        writer.mo193593r0("productId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getProductId());
        writer.mo193593r0("destinationGeoId");
        c46496r0.toJson(writer, customScalarAdapters, value.getDestinationGeoId());
        writer.mo193593r0("trackingId");
        c46496r0.toJson(writer, customScalarAdapters, value.getTrackingId());
        writer.mo193593r0("componentPosition");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getComponentPosition());
        writer.mo193593r0("componentName");
        c46496r0.toJson(writer, customScalarAdapters, value.getComponentName());
        writer.mo193593r0("componentId");
        c46496r0.toJson(writer, customScalarAdapters, value.getComponentId());
        writer.mo193593r0("categoryId");
        c46496r0.toJson(writer, customScalarAdapters, value.getCategoryId());
        writer.mo193593r0("globalResponseId");
        c46496r0.toJson(writer, customScalarAdapters, value.getGlobalResponseId());
        writer.mo193593r0("responseId");
        c46496r0.toJson(writer, customScalarAdapters, value.getResponseId());
        writer.mo193593r0("categoryList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C32531f.f122307a, false, 1, null))).toJson(writer, customScalarAdapters, value.m96317b());
        writer.mo193593r0("productList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C32536k.f122317a, false, 1, null))).toJson(writer, customScalarAdapters, value.m96328m());
        writer.mo193593r0("imageList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C32534i.f122313a, false, 1, null))).toJson(writer, customScalarAdapters, value.m96326k());
        writer.mo193593r0("imageGallery");
        C46463b.m146338b(C46463b.m146340d(C32533h.f122311a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImageGallery());
        writer.mo193593r0("saveToTrip");
        C46463b.m146338b(C46463b.m146340d(C32538m.f122321a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSaveToTrip());
    }
}
