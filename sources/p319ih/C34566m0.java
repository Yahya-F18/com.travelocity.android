package p319ih;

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
import p319ih.DealsFlightOfferCardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DealsFlightOfferCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lih/m0;", "Lma/a;", "Lih/e0$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lih/e0$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lih/e0$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih.m0 */
/* loaded from: classes13.dex */
public final class C34566m0 implements InterfaceC46460a<DealsFlightOfferCardFragment.PriceSection> {

    /* renamed from: a */
    @NotNull
    public static final C34566m0 f131530a = new C34566m0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("mainPrice", "primaryText", "secondaryText");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DealsFlightOfferCardFragment.PriceSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DealsFlightOfferCardFragment.MainPrice mainPrice = null;
        DealsFlightOfferCardFragment.PrimaryText primaryText = null;
        DealsFlightOfferCardFragment.SecondaryText secondaryText = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                mainPrice = (DealsFlightOfferCardFragment.MainPrice) C46463b.m146339c(C34560k0.f131510a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                primaryText = (DealsFlightOfferCardFragment.PrimaryText) C46463b.m146338b(C46463b.m146339c(C34569n0.f131536a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                secondaryText = (DealsFlightOfferCardFragment.SecondaryText) C46463b.m146338b(C46463b.m146339c(C34572o0.f131542a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (mainPrice != null) {
            return new DealsFlightOfferCardFragment.PriceSection(mainPrice, primaryText, secondaryText);
        }
        C46471f.m146418a(reader, "mainPrice");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DealsFlightOfferCardFragment.PriceSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("mainPrice");
        C46463b.m146339c(C34560k0.f131510a, true).toJson(writer, customScalarAdapters, value.getMainPrice());
        writer.mo193593r0("primaryText");
        C46463b.m146338b(C46463b.m146339c(C34569n0.f131536a, true)).toJson(writer, customScalarAdapters, value.getPrimaryText());
        writer.mo193593r0("secondaryText");
        C46463b.m146338b(C46463b.m146339c(C34572o0.f131542a, true)).toJson(writer, customScalarAdapters, value.getSecondaryText());
    }
}
