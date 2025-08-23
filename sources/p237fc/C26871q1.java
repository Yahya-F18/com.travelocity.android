package p237fc;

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
import ma.InterfaceC46460a;
import md0.EnumC47762fb;
import nd0.C54606r0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTravelShopDestinationDataImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/q1;", "Lma/a;", "Lfc/p1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/p1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/p1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.q1 */
/* loaded from: classes12.dex */
public final class C26871q1 implements InterfaceC46460a<AffiliatesTravelShopDestinationData> {

    /* renamed from: a */
    @NotNull
    public static final C26871q1 f98397a = new C26871q1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collectionIds", "curatedTripIds", "gaiaId", "videoIds", "destinationType", "referenceCount");

    /* renamed from: c */
    public static final int f98399c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesTravelShopDestinationData fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        List listFromJson = null;
        List listFromJson2 = null;
        String strFromJson = null;
        List listFromJson3 = null;
        EnumC47762fb enumC47762fbFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson2 = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson3 = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                enumC47762fbFromJson = C54606r0.f217006a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "collectionIds");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 == null) {
            C46471f.m146418a(reader, "curatedTripIds");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "gaiaId");
            throw new KotlinNothingValueException();
        }
        if (listFromJson3 == null) {
            C46471f.m146418a(reader, "videoIds");
            throw new KotlinNothingValueException();
        }
        if (enumC47762fbFromJson == null) {
            C46471f.m146418a(reader, "destinationType");
            throw new KotlinNothingValueException();
        }
        if (numFromJson != null) {
            return new AffiliatesTravelShopDestinationData(listFromJson, listFromJson2, strFromJson, listFromJson3, enumC47762fbFromJson, numFromJson.intValue());
        }
        C46471f.m146418a(reader, "referenceCount");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesTravelShopDestinationData value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collectionIds");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m79738a());
        writer.mo193593r0("curatedTripIds");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m79739b());
        writer.mo193593r0("gaiaId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getGaiaId());
        writer.mo193593r0("videoIds");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m79743f());
        writer.mo193593r0("destinationType");
        C54606r0.f217006a.toJson(writer, customScalarAdapters, value.getDestinationType());
        writer.mo193593r0("referenceCount");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getReferenceCount()));
    }
}
