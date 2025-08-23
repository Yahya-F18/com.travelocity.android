package bk1;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.affiliate.managecollection.CollectionDetailActivityKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Deeplink.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\r\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000e\"\u001a\u0010\u0012\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011\"\u001a\u0010\u0016\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0017"}, m122960d2 = {"Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", "", "collectionId", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;)V", "", "isDismissOnCollectionDetail", "shopName", "collectoinName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getARG_AFFILIATE_SHOP_NAME", "()Ljava/lang/String;", Constants.ARG_AFFILIATE_SHOP_NAME, "getARG_AFFILIATE_SHOP_COLLECTION_NAME", Constants.ARG_AFFILIATE_SHOP_COLLECTION_NAME, "getARG_AFFILIATE_SHOP_COLLECTION_CROSS_DISMISS_FLOW", Constants.ARG_AFFILIATE_SHOP_COLLECTION_CROSS_DISMISS_FLOW, "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bk1.a */
/* loaded from: classes18.dex */
public final class C6677a {

    /* renamed from: a */
    @NotNull
    public static final String f35037a = "ARG_AFFILIATE_SHOP_NAME";

    /* renamed from: b */
    @NotNull
    public static final String f35038b = "ARG_AFFILIATE_SHOP_COLLECTION_NAME";

    /* renamed from: c */
    @NotNull
    public static final String f35039c = "ARG_AFFILIATE_SHOP_COLLECTION_CROSS_DISMISS_FLOW";

    /* renamed from: a */
    public static final void m29001a(@NotNull Context context, @NotNull String collectionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intent intent = new Intent();
        intent.setClassName(context, "com.expedia.bookings.affiliate.managecollection.CollectionDetailActivity");
        intent.putExtra(CollectionDetailActivityKt.COLLECTION_ID, collectionId);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static final void m29002b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setClassName(context, "com.expedia.bookings.affiliate.managecollection.CollectionListActivity");
        context.startActivity(intent);
    }

    /* renamed from: c */
    public static final void m29003c(@NotNull Context context, boolean z14, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setClassName(context, "com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity");
        intent.putExtra(f35037a, str);
        intent.putExtra(f35038b, str2);
        intent.putExtra(f35039c, z14);
        context.startActivity(intent);
    }

    /* renamed from: d */
    public static /* synthetic */ void m29004d(Context context, boolean z14, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        if ((i14 & 4) != 0) {
            str = null;
        }
        if ((i14 & 8) != 0) {
            str2 = null;
        }
        m29003c(context, z14, str, str2);
    }
}
