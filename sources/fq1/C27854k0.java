package fq1;

import ac1.ShareTripDetailsClosed;
import androidx.view.AbstractC4086d1;
import bc1.ShareTripDetailsPresented;
import com.expedia.bookings.data.SuggestionResultType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nr1.C55919e;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import yb1.Event;
import yb1.Experience;
import yb1.Identifiers;
import yb1.ShareDismissedSelected;
import zb1.ShareSelected;

/* compiled from: AppGrowthSheetViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\r\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000bJ)\u0010\u000f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000bJ)\u0010\u0010\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, m122960d2 = {"Lfq1/k0;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Ltz2/v;", "tracking", "", "impressionAnalyticsPayLoad", "pageName", "", "p3", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;)V", "onCloseAnalyticsPayLoad", "r3", "clickAnalyticsPayLoad", "q3", "o3", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fq1.k0 */
/* loaded from: classes18.dex */
public final class C27854k0 extends AbstractC4086d1 {
    /* renamed from: o3 */
    public final void m83041o3(InterfaceC74590v tracking, String onCloseAnalyticsPayLoad, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C55919e.INSTANCE.m174481a(tracking, new ShareDismissedSelected(new Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Identifiers(null, null, 3, null), new Experience(pageName, null, null, null, null, 30, null), null, 8, null), onCloseAnalyticsPayLoad);
    }

    /* renamed from: p3 */
    public final void m83042p3(InterfaceC74590v tracking, String impressionAnalyticsPayLoad, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C55919e.INSTANCE.m174481a(tracking, new ShareTripDetailsPresented(new bc1.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new bc1.Identifiers(null, null, 3, null), new bc1.Experience(pageName, null, null, null, null, 30, null), null, 8, null), impressionAnalyticsPayLoad);
    }

    /* renamed from: q3 */
    public final void m83043q3(InterfaceC74590v tracking, String clickAnalyticsPayLoad, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C55919e.INSTANCE.m174481a(tracking, new ShareSelected(new zb1.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new zb1.Identifiers(null, null, 3, null), new zb1.Experience(pageName, null, null, null, null, 30, null), null, 8, null), clickAnalyticsPayLoad);
    }

    /* renamed from: r3 */
    public final void m83044r3(InterfaceC74590v tracking, String onCloseAnalyticsPayLoad, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C55919e.INSTANCE.m174481a(tracking, new ShareTripDetailsClosed(new ac1.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new ac1.Identifiers(null, null, 3, null), new ac1.Experience(pageName, null, null, null, null, 30, null), null, 8, null), onCloseAnalyticsPayLoad);
    }
}
