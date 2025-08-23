package p183dn;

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
import org.jetbrains.annotations.NotNull;
import p183dn.BestTimeToGoMonthlyHotelPricingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: BestTimeToGoMonthlyHotelPricingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/f0;", "Lma/a;", "Ldn/w$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/w$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/w$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.f0 */
/* loaded from: classes14.dex */
public final class C22540f0 implements InterfaceC46460a<BestTimeToGoMonthlyHotelPricingCard.PriceSection> {

    /* renamed from: a */
    @NotNull
    public static final C22540f0 f77883a = new C22540f0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "interaction", "header", "body", "description");

    /* renamed from: c */
    public static final int f77885c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BestTimeToGoMonthlyHotelPricingCard.PriceSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BestTimeToGoMonthlyHotelPricingCard.Analytics analytics = null;
        BestTimeToGoMonthlyHotelPricingCard.Interaction interaction = null;
        BestTimeToGoMonthlyHotelPricingCard.Header header = null;
        BestTimeToGoMonthlyHotelPricingCard.Body body = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (BestTimeToGoMonthlyHotelPricingCard.Analytics) C46463b.m146339c(C22745y.f78718a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                interaction = (BestTimeToGoMonthlyHotelPricingCard.Interaction) C46463b.m146339c(C22518d0.f77823a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                header = (BestTimeToGoMonthlyHotelPricingCard.Header) C46463b.m146339c(C22507c0.f77780a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                body = (BestTimeToGoMonthlyHotelPricingCard.Body) C46463b.m146339c(C22485a0.f77715a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (interaction == null) {
            C46471f.m146418a(reader, "interaction");
            throw new KotlinNothingValueException();
        }
        if (header == null) {
            C46471f.m146418a(reader, "header");
            throw new KotlinNothingValueException();
        }
        if (body == null) {
            C46471f.m146418a(reader, "body");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new BestTimeToGoMonthlyHotelPricingCard.PriceSection(analytics, interaction, header, body, strFromJson);
        }
        C46471f.m146418a(reader, "description");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BestTimeToGoMonthlyHotelPricingCard.PriceSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C22745y.f78718a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("interaction");
        C46463b.m146339c(C22518d0.f77823a, true).toJson(writer, customScalarAdapters, value.getInteraction());
        writer.mo193593r0("header");
        C46463b.m146339c(C22507c0.f77780a, true).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("body");
        C46463b.m146339c(C22485a0.f77715a, true).toJson(writer, customScalarAdapters, value.getBody());
        writer.mo193593r0("description");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getDescription());
    }
}
