package wi2;

import android.webkit.URLUtil;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uq4;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingNavigateToURI;
import p825zx.ShoppingProductJoinListContainer;
import s72.C68042r;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import zz2.C89027h;

/* compiled from: LinkActionHandler.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aS\u0010\u000b\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aS\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lke/s3;", "uiLinkAction", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "", "", "launchExternalUrl", "launchInternal", "Ltz2/u;", "telemetry", "b", "(Lke/s3;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ltz2/u;)V", "Lzx/k0$a;", "linkAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzx/k0$a;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ltz2/u;)V", "url", "", "external", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZLtz2/u;)Z", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wi2.e */
/* loaded from: classes2.dex */
public final class C79496e {

    /* compiled from: LinkActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wi2.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f327791a;

        static {
            int[] iArr = new int[uq4.values().length];
            try {
                iArr[uq4.f202406g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[uq4.f202407h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f327791a = iArr;
        }
    }

    /* renamed from: a */
    public static final boolean m250670a(String str, boolean z14, InterfaceC74589u interfaceC74589u) {
        if (URLUtil.isValidUrl(str)) {
            return true;
        }
        if (z14) {
            C89027h.m279697d(interfaceC74589u, "ContactHost", str, C41076s.m123584f(TuplesKt.m122991a("ContactHostUrlNavigation", "ExternalUrlError")));
            return false;
        }
        C89027h.m279697d(interfaceC74589u, "ContactHost", str, C41076s.m123584f(TuplesKt.m122991a("ContactHostUrlNavigation", "InternalUrlError")));
        return false;
    }

    /* renamed from: b */
    public static final void m250671b(UiLinkAction uiLinkAction, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super String, Unit> launchExternalUrl, @NotNull Function1<? super String, Unit> launchInternal, @NotNull InterfaceC74589u telemetry) {
        UiLinkAction.Analytics analytics;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(launchExternalUrl, "launchExternalUrl");
        Intrinsics.checkNotNullParameter(launchInternal, "launchInternal");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        C68042r.m213549l(tracking, (uiLinkAction == null || (analytics = uiLinkAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        uq4 target = uiLinkAction != null ? uiLinkAction.getTarget() : null;
        int i14 = target == null ? -1 : a.f327791a[target.ordinal()];
        if (i14 == 1) {
            if (m250670a(uiLinkAction.getResource().getUri().getValue(), true, telemetry)) {
                launchExternalUrl.invoke(uiLinkAction.getResource().getUri().getValue());
            }
        } else if (i14 == 2 && m250670a(uiLinkAction.getResource().getUri().getValue(), false, telemetry)) {
            launchInternal.invoke(uiLinkAction.getResource().getUri().getValue());
        }
    }

    /* renamed from: c */
    public static final void m250672c(ShoppingProductJoinListContainer.Action action, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super String, Unit> launchExternalUrl, @NotNull Function1<? super String, Unit> launchInternal, @NotNull InterfaceC74589u telemetry) {
        ShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI;
        ShoppingNavigateToURI shoppingNavigateToURI;
        ShoppingNavigateToURI.Resource resource;
        ShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI2;
        ShoppingNavigateToURI shoppingNavigateToURI2;
        vr0 eventType;
        String strName;
        ShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI3;
        ShoppingNavigateToURI shoppingNavigateToURI3;
        ShoppingNavigateToURI.Analytics analytics;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(launchExternalUrl, "launchExternalUrl");
        Intrinsics.checkNotNullParameter(launchInternal, "launchInternal");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        String value = null;
        ClientSideAnalytics clientSideAnalytics = (action == null || (onShoppingNavigateToURI3 = action.getOnShoppingNavigateToURI()) == null || (shoppingNavigateToURI3 = onShoppingNavigateToURI3.getShoppingNavigateToURI()) == null || (analytics = shoppingNavigateToURI3.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        if (clientSideAnalytics != null && (eventType = clientSideAnalytics.getEventType()) != null && (strName = eventType.name()) != null) {
            InterfaceC74590v.a.m234672f(tracking, strName, null, null, null, 14, null);
        }
        uq4 target = (action == null || (onShoppingNavigateToURI2 = action.getOnShoppingNavigateToURI()) == null || (shoppingNavigateToURI2 = onShoppingNavigateToURI2.getShoppingNavigateToURI()) == null) ? null : shoppingNavigateToURI2.getTarget();
        if (action != null && (onShoppingNavigateToURI = action.getOnShoppingNavigateToURI()) != null && (shoppingNavigateToURI = onShoppingNavigateToURI.getShoppingNavigateToURI()) != null && (resource = shoppingNavigateToURI.getResource()) != null) {
            value = resource.getValue();
        }
        if (value != null) {
            int i14 = target == null ? -1 : a.f327791a[target.ordinal()];
            if (i14 == 1) {
                if (m250670a(value, true, telemetry)) {
                    launchExternalUrl.invoke(value);
                }
            } else if (i14 == 2 && m250670a(value, false, telemetry)) {
                launchInternal.invoke(value);
            }
        }
    }
}
