package gg;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg.MishopUIPriceDetailViewFragment;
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

/* compiled from: MishopUIPriceDetailViewFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgg/r;", "Lma/a;", "Lgg/a$p;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lgg/a$p;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lgg/a$p;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gg.r */
/* loaded from: classes13.dex */
public final class C29905r implements InterfaceC46460a<MishopUIPriceDetailViewFragment.PriceSummary> {

    /* renamed from: a */
    @NotNull
    public static final C29905r f111571a = new C29905r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "displayPrice", "title", "strikeThroughPriceDialog");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MishopUIPriceDetailViewFragment.PriceSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        MishopUIPriceDetailViewFragment.DisplayPrice displayPrice = null;
        MishopUIPriceDetailViewFragment.Title title = null;
        MishopUIPriceDetailViewFragment.StrikeThroughPriceDialog strikeThroughPriceDialog = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                displayPrice = (MishopUIPriceDetailViewFragment.DisplayPrice) C46463b.m146339c(C29883g.f111506a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                title = (MishopUIPriceDetailViewFragment.Title) C46463b.m146339c(C29915w.f111591a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                strikeThroughPriceDialog = (MishopUIPriceDetailViewFragment.StrikeThroughPriceDialog) C46463b.m146338b(C46463b.m146339c(C29913v.f111587a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (displayPrice == null) {
            C46471f.m146418a(reader, "displayPrice");
            throw new KotlinNothingValueException();
        }
        if (title != null) {
            return new MishopUIPriceDetailViewFragment.PriceSummary(strFromJson, displayPrice, title, strikeThroughPriceDialog);
        }
        C46471f.m146418a(reader, "title");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MishopUIPriceDetailViewFragment.PriceSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("displayPrice");
        C46463b.m146339c(C29883g.f111506a, true).toJson(writer, customScalarAdapters, value.getDisplayPrice());
        writer.mo193593r0("title");
        C46463b.m146339c(C29915w.f111591a, true).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("strikeThroughPriceDialog");
        C46463b.m146338b(C46463b.m146339c(C29913v.f111587a, true)).toJson(writer, customScalarAdapters, value.getStrikeThroughPriceDialog());
    }
}
