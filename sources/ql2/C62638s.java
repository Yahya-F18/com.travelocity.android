package ql2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingInvokeFunction;
import p825zx.ShoppingNavigateToOverlay;
import p825zx.ShoppingNavigateToURI;
import p825zx.ShoppingOverlayContainer;
import p825zx.ShoppingProductJoinListContainer;
import p825zx.ShoppingScrollsToView;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: ShoppingActionHandler.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bm\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010(\u001a\u0004\b)\u0010*R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010.R\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00101R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b \u00102\u001a\u0004\b/\u00103¨\u00064"}, m122960d2 = {"Lql2/s;", "ContentType", "Lql2/a;", "Lzx/k0;", "actionsContainer", "Lql2/b;", "Lzx/d0;", "contentProvider", "Lql2/d;", "Lzx/w;", "navProvider", "Lql2/c;", "Lzx/p;", "invokeFunctionProvider", "Lql2/r;", "Lzx/s0;", "scrollProvider", "Ltz2/v;", "tracking", "<init>", "(Lzx/k0;Lql2/b;Lql2/d;Lql2/c;Lql2/r;Ltz2/v;)V", "", "actionId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "Lzx/t;", "overlay", "overlayContainer", "g", "(Lzx/t;Lzx/d0;)V", "navigateToUri", PhoneLaunchActivity.TAG, "(Lzx/w;)V", "invokeFunction", "e", "(Lzx/p;)V", "scrollsToView", "h", "(Lzx/s0;)V", "Lzx/k0;", "b", "()Lzx/k0;", "Lql2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lql2/b;", "Lql2/d;", "d", "Lql2/c;", "Lql2/r;", "Ltz2/v;", "()Ltz2/v;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ql2.s */
/* loaded from: classes2.dex */
public class C62638s<ContentType> implements InterfaceC62620a {

    /* renamed from: g */
    public static final int f249444g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final ShoppingProductJoinListContainer actionsContainer;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC62621b<ContentType, ShoppingOverlayContainer> contentProvider;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC62623d<ShoppingNavigateToURI> navProvider;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC62622c<ShoppingInvokeFunction> invokeFunctionProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC62637r<ShoppingScrollsToView> scrollProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public final InterfaceC74590v tracking;

    public C62638s() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* renamed from: a */
    public void m194942a(@NotNull String actionId) {
        ShoppingScrollsToView shoppingScrollsToViewM194957h;
        ShoppingInvokeFunction shoppingInvokeFunctionM194953d;
        ShoppingNavigateToURI shoppingNavigateToURIM194955f;
        ShoppingNavigateToOverlay shoppingNavigateToOverlayM194954e;
        ShoppingOverlayContainer shoppingOverlayContainerM194956g;
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        ShoppingProductJoinListContainer shoppingProductJoinListContainer = this.actionsContainer;
        if (shoppingProductJoinListContainer != null && (shoppingNavigateToOverlayM194954e = C62639t.m194954e(shoppingProductJoinListContainer, actionId)) != null && (shoppingOverlayContainerM194956g = C62639t.m194956g(shoppingNavigateToOverlayM194954e, this.actionsContainer)) != null) {
            m194948g(shoppingNavigateToOverlayM194954e, shoppingOverlayContainerM194956g);
        }
        ShoppingProductJoinListContainer shoppingProductJoinListContainer2 = this.actionsContainer;
        if (shoppingProductJoinListContainer2 != null && (shoppingNavigateToURIM194955f = C62639t.m194955f(shoppingProductJoinListContainer2, actionId)) != null) {
            m194947f(shoppingNavigateToURIM194955f);
        }
        ShoppingProductJoinListContainer shoppingProductJoinListContainer3 = this.actionsContainer;
        if (shoppingProductJoinListContainer3 != null && (shoppingInvokeFunctionM194953d = C62639t.m194953d(shoppingProductJoinListContainer3, actionId)) != null) {
            m194946e(shoppingInvokeFunctionM194953d);
        }
        ShoppingProductJoinListContainer shoppingProductJoinListContainer4 = this.actionsContainer;
        if (shoppingProductJoinListContainer4 == null || (shoppingScrollsToViewM194957h = C62639t.m194957h(shoppingProductJoinListContainer4, actionId)) == null) {
            return;
        }
        m194949h(shoppingScrollsToViewM194957h);
    }

    /* renamed from: b, reason: from getter */
    public final ShoppingProductJoinListContainer getActionsContainer() {
        return this.actionsContainer;
    }

    /* renamed from: c */
    public final InterfaceC62621b<ContentType, ShoppingOverlayContainer> m194944c() {
        return this.contentProvider;
    }

    /* renamed from: d, reason: from getter */
    public final InterfaceC74590v getTracking() {
        return this.tracking;
    }

    /* renamed from: e */
    public void m194946e(@NotNull ShoppingInvokeFunction invokeFunction) {
        Intrinsics.checkNotNullParameter(invokeFunction, "invokeFunction");
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            C68042r.m213549l(interfaceC74590v, C62639t.m194950a(invokeFunction));
        }
        InterfaceC62622c<ShoppingInvokeFunction> interfaceC62622c = this.invokeFunctionProvider;
        if (interfaceC62622c != null) {
            interfaceC62622c.mo187064a(invokeFunction);
        }
    }

    /* renamed from: f */
    public void m194947f(@NotNull ShoppingNavigateToURI navigateToUri) {
        Intrinsics.checkNotNullParameter(navigateToUri, "navigateToUri");
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            C68042r.m213549l(interfaceC74590v, C62639t.m194952c(navigateToUri));
        }
        InterfaceC62623d<ShoppingNavigateToURI> interfaceC62623d = this.navProvider;
        if (interfaceC62623d != null) {
            interfaceC62623d.mo80210a(navigateToUri);
        }
    }

    /* renamed from: g */
    public void m194948g(@NotNull ShoppingNavigateToOverlay overlay, @NotNull ShoppingOverlayContainer overlayContainer) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(overlayContainer, "overlayContainer");
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            C68042r.m213549l(interfaceC74590v, C62639t.m194951b(overlay));
        }
        InterfaceC62621b<ContentType, ShoppingOverlayContainer> interfaceC62621b = this.contentProvider;
        if (interfaceC62621b != null) {
            interfaceC62621b.mo194902d(overlayContainer);
        }
    }

    /* renamed from: h */
    public void m194949h(@NotNull ShoppingScrollsToView scrollsToView) {
        Intrinsics.checkNotNullParameter(scrollsToView, "scrollsToView");
        InterfaceC62621b<ContentType, ShoppingOverlayContainer> interfaceC62621b = this.contentProvider;
        if (interfaceC62621b != null) {
            interfaceC62621b.mo194901a();
        }
        InterfaceC62637r<ShoppingScrollsToView> interfaceC62637r = this.scrollProvider;
        if (interfaceC62637r != null) {
            interfaceC62637r.mo194941a(scrollsToView);
        }
    }

    public C62638s(ShoppingProductJoinListContainer shoppingProductJoinListContainer, InterfaceC62621b<ContentType, ShoppingOverlayContainer> interfaceC62621b, InterfaceC62623d<ShoppingNavigateToURI> interfaceC62623d, InterfaceC62622c<ShoppingInvokeFunction> interfaceC62622c, InterfaceC62637r<ShoppingScrollsToView> interfaceC62637r, InterfaceC74590v interfaceC74590v) {
        this.actionsContainer = shoppingProductJoinListContainer;
        this.contentProvider = interfaceC62621b;
        this.navProvider = interfaceC62623d;
        this.invokeFunctionProvider = interfaceC62622c;
        this.scrollProvider = interfaceC62637r;
        this.tracking = interfaceC74590v;
    }

    public /* synthetic */ C62638s(ShoppingProductJoinListContainer shoppingProductJoinListContainer, InterfaceC62621b interfaceC62621b, InterfaceC62623d interfaceC62623d, InterfaceC62622c interfaceC62622c, InterfaceC62637r interfaceC62637r, InterfaceC74590v interfaceC74590v, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : shoppingProductJoinListContainer, (i14 & 2) != 0 ? null : interfaceC62621b, (i14 & 4) != 0 ? null : interfaceC62623d, (i14 & 8) != 0 ? null : interfaceC62622c, (i14 & 16) != 0 ? null : interfaceC62637r, (i14 & 32) != 0 ? null : interfaceC74590v);
    }
}
