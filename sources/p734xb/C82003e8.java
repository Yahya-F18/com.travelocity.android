package p734xb;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p699wb.FlightDelayBenefitPageQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightDelayBenefitPageQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/e8;", "Lma/a;", "Lwb/h0$m;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/h0$m;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/h0$m;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.e8 */
/* loaded from: classes12.dex */
public final class C82003e8 implements InterfaceC46460a<FlightDelayBenefitPageQuery.FlightDelayBenefits> {

    /* renamed from: a */
    @NotNull
    public static final C82003e8 f339028a = new C82003e8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "tierInfo", "description", "spannableDisclaimer", "nextCarouselLabel", "previousCarouselLabel", "benefitPasses");

    /* renamed from: c */
    public static final int f339030c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightDelayBenefitPageQuery.FlightDelayBenefits fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        FlightDelayBenefitPageQuery.SpannableDisclaimer spannableDisclaimer = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    spannableDisclaimer = (FlightDelayBenefitPageQuery.SpannableDisclaimer) C46463b.m146339c(C82242q8.f339685a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C82319u7.f339888a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (spannableDisclaimer == null) {
                        C46471f.m146418a(reader, "spannableDisclaimer");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new FlightDelayBenefitPageQuery.FlightDelayBenefits(strFromJson, strFromJson2, strFromJson3, spannableDisclaimer, strFromJson4, strFromJson5, listFromJson);
                    }
                    C46471f.m146418a(reader, "benefitPasses");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightDelayBenefitPageQuery.FlightDelayBenefits value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("tierInfo");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getTierInfo());
        writer.mo193593r0("description");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("spannableDisclaimer");
        C46463b.m146339c(C82242q8.f339685a, true).toJson(writer, customScalarAdapters, value.getSpannableDisclaimer());
        writer.mo193593r0("nextCarouselLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getNextCarouselLabel());
        writer.mo193593r0("previousCarouselLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getPreviousCarouselLabel());
        writer.mo193593r0("benefitPasses");
        C46463b.m146337a(C46463b.m146339c(C82319u7.f339888a, true)).toJson(writer, customScalarAdapters, value.m248512a());
    }
}
