package vb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPriceAlertsState.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, m122960d2 = {"Lvb2/c;", "", "<init>", "()V", "Lke/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/n;", "impression", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/l;", "clickGotIt", "b", "closeClick", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vb2.c */
/* loaded from: classes19.dex */
public final class C77544c {

    /* renamed from: a */
    @NotNull
    public static final C77544c f316196a = new C77544c();

    @NotNull
    /* renamed from: a */
    public final ClientSideAnalytics m243289a() {
        return new ClientSideAnalytics("lodgingalertpdp_bottomsheet_gotit.selected", "LodgingPDP.PriceAlert.BottomSheet.GotIt.Click", vr0.f205000g);
    }

    @NotNull
    /* renamed from: b */
    public final ClientSideAnalytics m243290b() {
        return new ClientSideAnalytics("lodgingalertpdp_bottomsheet_close.selected", "LodgingPDP.PriceAlert.BottomSheet.Close.Click", vr0.f205000g);
    }

    @NotNull
    /* renamed from: c */
    public final ClientSideImpressionEventAnalytics m243291c() {
        return new ClientSideImpressionEventAnalytics("lodgingalertpdp_bottomsheet.presented", "LodgingPDP.PriceAlert.BottomSheet.Impression", "");
    }
}
