package p378kc;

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
import p378kc.AffiliatesCommissionInfo;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesCommissionInfoImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/x6;", "Lma/a;", "Lkc/w6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/w6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/w6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.x6 */
/* loaded from: classes12.dex */
public final class C39988x6 implements InterfaceC46460a<AffiliatesCommissionInfo> {

    /* renamed from: a */
    @NotNull
    public static final C39988x6 f155488a = new C39988x6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "avgBookingValue", "brandDomain", "brandLogo", "commissionRate", "estimatedCommission", "title", "validityPeriod");

    /* renamed from: c */
    public static final int f155490c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCommissionInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AffiliatesCommissionInfo.AvgBookingValue avgBookingValue = null;
        String strFromJson2 = null;
        AffiliatesCommissionInfo.BrandLogo brandLogo = null;
        AffiliatesCommissionInfo.CommissionRate commissionRate = null;
        AffiliatesCommissionInfo.EstimatedCommission estimatedCommission = null;
        String strFromJson3 = null;
        AffiliatesCommissionInfo.ValidityPeriod validityPeriod = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    avgBookingValue = (AffiliatesCommissionInfo.AvgBookingValue) C46463b.m146338b(C46463b.m146339c(C40025y6.f155664a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    brandLogo = (AffiliatesCommissionInfo.BrandLogo) C46463b.m146339c(C40062z6.f155843a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    commissionRate = (AffiliatesCommissionInfo.CommissionRate) C46463b.m146339c(C39142a7.f151797a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    estimatedCommission = (AffiliatesCommissionInfo.EstimatedCommission) C46463b.m146338b(C46463b.m146339c(C39179b7.f151919a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    validityPeriod = (AffiliatesCommissionInfo.ValidityPeriod) C46463b.m146339c(C39215c7.f152079a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "brandDomain");
                        throw new KotlinNothingValueException();
                    }
                    if (brandLogo == null) {
                        C46471f.m146418a(reader, "brandLogo");
                        throw new KotlinNothingValueException();
                    }
                    if (commissionRate == null) {
                        C46471f.m146418a(reader, "commissionRate");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (validityPeriod != null) {
                        return new AffiliatesCommissionInfo(strFromJson, avgBookingValue, strFromJson2, brandLogo, commissionRate, estimatedCommission, strFromJson3, validityPeriod);
                    }
                    C46471f.m146418a(reader, "validityPeriod");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCommissionInfo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("avgBookingValue");
        C46463b.m146338b(C46463b.m146339c(C40025y6.f155664a, true)).toJson(writer, customScalarAdapters, value.getAvgBookingValue());
        writer.mo193593r0("brandDomain");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getBrandDomain());
        writer.mo193593r0("brandLogo");
        C46463b.m146339c(C40062z6.f155843a, true).toJson(writer, customScalarAdapters, value.getBrandLogo());
        writer.mo193593r0("commissionRate");
        C46463b.m146339c(C39142a7.f151797a, true).toJson(writer, customScalarAdapters, value.getCommissionRate());
        writer.mo193593r0("estimatedCommission");
        C46463b.m146338b(C46463b.m146339c(C39179b7.f151919a, true)).toJson(writer, customScalarAdapters, value.getEstimatedCommission());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("validityPeriod");
        C46463b.m146339c(C39215c7.f152079a, true).toJson(writer, customScalarAdapters, value.getValidityPeriod());
    }
}
