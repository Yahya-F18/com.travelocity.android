package gl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import l71.Event;
import l71.Experience;
import l71.Identifiers;
import l71.PriceDetailClosed;
import n71.PriceDetailSelected;
import org.jetbrains.annotations.NotNull;

/* compiled from: HybridCheckoutTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ln71/e;", "b", "()Ln71/e;", "Ll71/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll71/e;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gl2.a */
/* loaded from: classes2.dex */
public final class C30334a {
    @NotNull
    /* renamed from: a */
    public static final PriceDetailClosed m90629a() {
        return new PriceDetailClosed(new Event(null, "price_details", null, null, null, null, null, null, 253, null), new Identifiers(null, null, 3, null), Experience.INSTANCE.m136380a("booking form").m136379a());
    }

    @NotNull
    /* renamed from: b */
    public static final PriceDetailSelected m90630b() {
        return new PriceDetailSelected(new n71.Event(null, "price_details", null, null, null, null, null, null, 253, null), new n71.Identifiers(null, null, 3, null), n71.Experience.INSTANCE.m168666a("booking form").m168665a());
    }
}
