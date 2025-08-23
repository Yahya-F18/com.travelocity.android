package p622ts;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import ss.AbandonedCheckoutPriceDetailsQuery;

/* compiled from: AbandonedCheckoutPriceDetailsQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lts/a;", "Lma/a;", "Lss/a$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lss/a$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lss/a$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ts.a */
/* loaded from: classes14.dex */
public final class C74087a implements InterfaceC46460a<AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails> {

    /* renamed from: a */
    @NotNull
    public static final C74087a f299376a = new C74087a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("impressionTracking", "leadPrice", "secondaries", "urgencyMessage", "strikethroughPrice");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AbandonedCheckoutPriceDetailsQuery.ImpressionTracking impressionTracking = null;
        AbandonedCheckoutPriceDetailsQuery.LeadPrice leadPrice = null;
        List listFromJson = null;
        String strFromJson = null;
        AbandonedCheckoutPriceDetailsQuery.StrikethroughPrice strikethroughPrice = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                impressionTracking = (AbandonedCheckoutPriceDetailsQuery.ImpressionTracking) C46463b.m146339c(C74089c.f299380a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                leadPrice = (AbandonedCheckoutPriceDetailsQuery.LeadPrice) C46463b.m146339c(C74090d.f299382a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strikethroughPrice = (AbandonedCheckoutPriceDetailsQuery.StrikethroughPrice) C46463b.m146338b(C46463b.m146339c(C74091e.f299384a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (impressionTracking == null) {
            C46471f.m146418a(reader, "impressionTracking");
            throw new KotlinNothingValueException();
        }
        if (leadPrice == null) {
            C46471f.m146418a(reader, "leadPrice");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "secondaries");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails(impressionTracking, leadPrice, listFromJson, strFromJson, strikethroughPrice);
        }
        C46471f.m146418a(reader, "urgencyMessage");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("impressionTracking");
        C46463b.m146339c(C74089c.f299380a, true).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0("leadPrice");
        C46463b.m146339c(C74090d.f299382a, true).toJson(writer, customScalarAdapters, value.getLeadPrice());
        writer.mo193593r0("secondaries");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m217466c());
        writer.mo193593r0("urgencyMessage");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUrgencyMessage());
        writer.mo193593r0("strikethroughPrice");
        C46463b.m146338b(C46463b.m146339c(C74091e.f299384a, true)).toJson(writer, customScalarAdapters, value.getStrikethroughPrice());
    }
}
