package nh3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.shoppingnavigation.ShoppingNavigationActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qh3.C62373a;
import sh3.InterfaceC68756a;

/* compiled from: CarsSearchFormScreenRouter.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lnh3/a;", "Lsh3/a;", "Lqh3/a;", "rumLogger", "<init>", "(Lqh3/a;)V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", "", "url", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;)V", "Lqh3/a;", "getRumLogger", "()Lqh3/a;", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nh3.a */
/* loaded from: classes7.dex */
public final class C55155a implements InterfaceC68756a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C62373a rumLogger;

    public C55155a(@NotNull C62373a rumLogger) {
        Intrinsics.checkNotNullParameter(rumLogger, "rumLogger");
        this.rumLogger = rumLogger;
    }

    @Override // sh3.InterfaceC68756a
    /* renamed from: a */
    public void mo171634a(@NotNull Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.rumLogger.m194430a(url);
        Intent intent = new Intent();
        intent.addFlags(536870912);
        intent.setClass(context, ShoppingNavigationActivity.class);
        intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_LOB, LineOfBusiness.CARS);
        intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_DEEPLINK, url);
        context.startActivity(intent);
    }

    @Override // sh3.InterfaceC68756a
    /* renamed from: b */
    public void mo171635b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }
}
