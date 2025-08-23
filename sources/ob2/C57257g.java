package ob2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import l81.Event;
import l81.Experience;
import l81.ProductUpsellPresented;
import mb1.SearchLocationOpened;
import nc1.SkipToCheckoutSelected;
import org.jetbrains.annotations.NotNull;
import pb1.SearchLocationSelected;
import u91.PurchaseButtonSelected;

/* compiled from: GTAnalyticEvents.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lob2/g;", "", "<init>", "()V", "Ll81/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll81/c;", "Lmb1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmb1/c;", "Lpb1/c;", "d", "()Lpb1/c;", "Lu91/c;", "b", "()Lu91/c;", "Lnc1/c;", "e", "()Lnc1/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ob2.g */
/* loaded from: classes19.dex */
public final class C57257g {

    /* renamed from: a */
    @NotNull
    public static final C57257g f227246a = new C57257g();

    @NotNull
    /* renamed from: a */
    public final ProductUpsellPresented m178514a() {
        return ProductUpsellPresented.INSTANCE.m136493a(new Event("Impression", "product_upsell.presented", null, null, 12, null), new Experience("Intercept Sheet")).m136492a();
    }

    @NotNull
    /* renamed from: b */
    public final PurchaseButtonSelected m178515b() {
        return PurchaseButtonSelected.INSTANCE.m236081a(new u91.Event("Interaction", "purchase_button.selected", null, null, 12, null), new u91.Experience("Intercept Sheet")).m236080a();
    }

    @NotNull
    /* renamed from: c */
    public final SearchLocationOpened m178516c() {
        return SearchLocationOpened.INSTANCE.m146807a(new mb1.Event("Interaction", "search_location.opened", null, null, 12, null), new mb1.Experience("Intercept Sheet")).m146806a();
    }

    @NotNull
    /* renamed from: d */
    public final SearchLocationSelected m178517d() {
        return SearchLocationSelected.INSTANCE.m187036a(new pb1.Event("Interaction", "search_location.selected", null, null, 12, null), new pb1.Experience("Intercept Sheet")).m187035a();
    }

    @NotNull
    /* renamed from: e */
    public final SkipToCheckoutSelected m178518e() {
        return SkipToCheckoutSelected.INSTANCE.m168966a(new nc1.Event("Interaction", "skip_to_checkout.selected", null, null, 12, null), new nc1.Experience("Intercept Sheet")).m168965a();
    }
}
