package p513pi;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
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
import org.jetbrains.annotations.NotNull;
import p513pi.AffirmCheckoutDetails;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffirmCheckoutDetailsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpi/b;", "Lma/a;", "Lpi/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpi/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpi/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.b */
/* loaded from: classes13.dex */
public final class C60092b implements InterfaceC46460a<AffirmCheckoutDetails> {

    /* renamed from: a */
    @NotNull
    public static final C60092b f238910a = new C60092b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("currency", "items", "merchant", Key.METADATA, "total");

    /* renamed from: c */
    public static final int f238912c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffirmCheckoutDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        String strFromJson = null;
        List listFromJson = null;
        AffirmCheckoutDetails.Merchant merchant = null;
        AffirmCheckoutDetails.Metadata metadata = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C60099c.f238941a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                merchant = (AffirmCheckoutDetails.Merchant) C46463b.m146339c(C60106d.f238963a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                metadata = (AffirmCheckoutDetails.Metadata) C46463b.m146339c(C60113e.f238987a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "currency");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "items");
            throw new KotlinNothingValueException();
        }
        if (merchant == null) {
            C46471f.m146418a(reader, "merchant");
            throw new KotlinNothingValueException();
        }
        if (metadata == null) {
            C46471f.m146418a(reader, Key.METADATA);
            throw new KotlinNothingValueException();
        }
        if (numFromJson != null) {
            return new AffirmCheckoutDetails(strFromJson, listFromJson, merchant, metadata, numFromJson.intValue());
        }
        C46471f.m146418a(reader, "total");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffirmCheckoutDetails value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("currency");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getCurrency());
        writer.mo193593r0("items");
        C46463b.m146337a(C46463b.m146339c(C60099c.f238941a, true)).toJson(writer, customScalarAdapters, value.m187627b());
        writer.mo193593r0("merchant");
        C46463b.m146339c(C60106d.f238963a, true).toJson(writer, customScalarAdapters, value.getMerchant());
        writer.mo193593r0(Key.METADATA);
        C46463b.m146339c(C60113e.f238987a, true).toJson(writer, customScalarAdapters, value.getMetadata());
        writer.mo193593r0("total");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getTotal()));
    }
}
