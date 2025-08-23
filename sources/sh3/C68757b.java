package sh3;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.experiences.searchentry.containers.searchform.p152ui.SearchFormsActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lh3.C44023f;
import mh3.C52265c;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchEntryRouter.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lsh3/b;", "", "Llh3/f;", "fragmentFactory", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "<init>", "(Llh3/f;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Landroid/content/Context;", "context", "", "url", "", "navigateToResultIfValidParams", "", "b", "(Landroid/content/Context;Ljava/lang/String;Z)V", "d", "(Ljava/lang/String;)Ljava/lang/String;", "path", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llh3/f;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sh3.b */
/* loaded from: classes7.dex */
public final class C68757b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C44023f fragmentFactory;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final PointOfSaleSource pointOfSaleSource;

    public C68757b(@NotNull C44023f fragmentFactory, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(fragmentFactory, "fragmentFactory");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.fragmentFactory = fragmentFactory;
        this.pointOfSaleSource = pointOfSaleSource;
    }

    /* renamed from: c */
    public static /* synthetic */ void m214903c(C68757b c68757b, Context context, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        c68757b.m214905b(context, str, z14);
    }

    /* renamed from: a */
    public final String m214904a(String path) {
        HttpUrl.Builder builderScheme = new HttpUrl.Builder().scheme(CarSearchUrlQueryParams.SCHEME_HTTPS);
        String url = this.pointOfSaleSource.getPointOfSale().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        return builderScheme.host(url).addPathSegments(path).toString();
    }

    /* renamed from: b */
    public final void m214905b(@NotNull Context context, String url, boolean navigateToResultIfValidParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.addFlags(536870912);
        intent.setClass(context, SearchFormsActivity.class);
        intent.putExtra("search_entry_deep_link", m214906d(url));
        intent.putExtra("navigate_to_result_if_valid_params", navigateToResultIfValidParams);
        context.startActivity(intent);
    }

    /* renamed from: d */
    public final String m214906d(String url) {
        if (url != null) {
            int iHashCode = url.hashCode();
            if (iHashCode != -1998511461) {
                if (iHashCode != -48223400) {
                    if (iHashCode == 996911251 && url.equals("LODGING_SEARCH_FORM_SCREEN")) {
                    }
                } else if (url.equals("WEB_VIEW_FORM_SCREEN")) {
                    return "";
                }
            } else if (url.equals("CAR_SEARCH_FORM_SCREEN")) {
                return m214904a(C52265c.m164377a().get(0));
            }
            return url;
        }
        return "";
    }
}
