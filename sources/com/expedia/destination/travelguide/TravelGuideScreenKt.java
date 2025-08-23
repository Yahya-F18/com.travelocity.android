package com.expedia.destination.travelguide;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.destination.model.PropertyRecommendationsQueryParams;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.destination.viewmodel.DestinationViewModel;
import iy2.C35796e;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.DestinationShareData;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.InterfaceC45644m0;
import ly1.LoginResultHandler;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p183dn.WishlistToast;
import p183dn.WishlistToastButton;
import p396l2.C42769r;

/* compiled from: TravelGuideScreen.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aO\u0010\f\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0013\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012\"\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001f²\u0006\u000e\u0010\u001c\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lkotlin/Function0;", "", "callbackBackButton", "Lly1/m0;", "onDestinationLinkClicked", "Lcom/expedia/destination/viewmodel/DestinationViewModel;", "viewModel", "Lcom/expedia/destination/model/PropertyRecommendationsQueryParams;", "propertyRecsParams", "onBannerClick", "TravelGuideScreen", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lly1/m0;Lcom/expedia/destination/viewmodel/DestinationViewModel;Lcom/expedia/destination/model/PropertyRecommendationsQueryParams;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "MAX_NEIGHBORHOODS", "I", "PAGE_LINK_NAME", "Ljava/lang/String;", "PAGE_REFERRER_ID", "Lke/l;", "pageAnalytics", "Lke/l;", "getPageAnalytics", "()Lke/l;", "ShareButtonAnalytics", "getShareButtonAnalytics", "", "hasNavigatedBack", "isShareButtonPressed", "isHeadingEmpty", "destination_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TravelGuideScreenKt {
    public static final int MAX_NEIGHBORHOODS = 20;

    @NotNull
    public static final String PAGE_LINK_NAME = "page impression";

    @NotNull
    public static final String PAGE_REFERRER_ID = "App.TravelGuide.impression";

    @NotNull
    private static final ClientSideAnalytics pageAnalytics = new ClientSideAnalytics(PAGE_LINK_NAME, PAGE_REFERRER_ID, vr0.f205001h);

    @NotNull
    private static final ClientSideAnalytics ShareButtonAnalytics = new ClientSideAnalytics("Share button click event", "App.TravelGuide.Share.Clicked", vr0.f205000g);

    /* JADX WARN: Removed duplicated region for block: B:285:0x0cf7  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0d03  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0d07  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0d34  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0d85  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0dcb  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0deb  */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
    @android.annotation.SuppressLint({"UnusedMaterialScaffoldPaddingParameter"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TravelGuideScreen(final java.lang.String r77, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r78, @org.jetbrains.annotations.NotNull final ly1.InterfaceC45644m0 r79, @org.jetbrains.annotations.NotNull final com.expedia.destination.viewmodel.DestinationViewModel r80, final com.expedia.destination.model.PropertyRecommendationsQueryParams r81, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r82, androidx.compose.runtime.InterfaceC3048a r83, final int r84) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.travelguide.TravelGuideScreenKt.TravelGuideScreen(java.lang.String, kotlin.jvm.functions.Function0, ly1.m0, com.expedia.destination.viewmodel.DestinationViewModel, com.expedia.destination.model.PropertyRecommendationsQueryParams, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$0(String str, Function0 function0, InterfaceC45644m0 interfaceC45644m0, DestinationViewModel destinationViewModel, PropertyRecommendationsQueryParams propertyRecommendationsQueryParams, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        TravelGuideScreen(str, function0, interfaceC45644m0, destinationViewModel, propertyRecommendationsQueryParams, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TravelGuideScreen$lambda$11(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TravelGuideScreen$lambda$12(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    private static final boolean TravelGuideScreen$lambda$14(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void TravelGuideScreen$lambda$15(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    private static final boolean TravelGuideScreen$lambda$50$lambda$29$lambda$19(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void TravelGuideScreen$lambda$50$lambda$29$lambda$20(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$50$lambda$29$lambda$22$lambda$21(InterfaceC53449i1 interfaceC53449i1, C42769r c42769r) {
        TravelGuideScreen$lambda$50$lambda$29$lambda$20(interfaceC53449i1, C42769r.m134845f(c42769r.getPackedValue()) == 0);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: TravelGuideScreen$lambda$50$lambda$29$lambda$25$lambda$24$lambda$23 */
    public static final Unit m43045x368e4b13(DestinationViewModel destinationViewModel, String str, DestinationShareData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        destinationViewModel.setShareData(str, it.getImageUrl(), it.getDestinationTitle());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: TravelGuideScreen$lambda$50$lambda$29$lambda$28$lambda$27$lambda$26 */
    public static final Unit m43046x1b0743dc(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$50$lambda$46$lambda$31$lambda$30(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$50$lambda$46$lambda$33$lambda$32(InterfaceC53449i1 interfaceC53449i1, ClientSideAnalytics clientSideAnalytics) {
        interfaceC53449i1.setValue(clientSideAnalytics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$50$lambda$46$lambda$35$lambda$34(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
        interfaceC53449i1.setValue(function0);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$50$lambda$46$lambda$37$lambda$36(InterfaceC53449i1 interfaceC53449i1, WishlistToast wishlistToast) {
        interfaceC53449i1.setValue(wishlistToast);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$50$lambda$46$lambda$39$lambda$38(DestinationViewModel destinationViewModel, Context context, LoginResultHandler loginResultHandler) {
        Intrinsics.checkNotNullParameter(loginResultHandler, "loginResultHandler");
        destinationViewModel.wishlistToggleSignIn(loginResultHandler, context);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$50$lambda$46$lambda$41$lambda$40(InterfaceC53449i1 interfaceC53449i1) {
        TravelGuideScreen$lambda$15(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$50$lambda$46$lambda$45$lambda$44(InterfaceC53449i1 interfaceC53449i1) {
        TravelGuideScreen$lambda$15(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$50$lambda$49$lambda$48$lambda$47(DestinationViewModel destinationViewModel, InterfaceC53449i1 interfaceC53449i1, Context context) {
        WishlistToast.Button button;
        WishlistToastButton wishlistToastButton;
        WishlistToastButton.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        DeepLinkActionHandler deepLinkActionHandler = destinationViewModel.getDeepLinkActionHandler();
        WishlistToast wishlistToast = (WishlistToast) interfaceC53449i1.getValue();
        DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(deepLinkActionHandler, (wishlistToast == null || (button = wishlistToast.getButton()) == null || (wishlistToastButton = button.getWishlistToastButton()) == null || (action = wishlistToastButton.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue(), context, false, 4, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 TravelGuideScreen$lambda$54$lambda$53(final InterfaceC4149x interfaceC4149x, final Context context, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: com.expedia.destination.travelguide.n
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                TravelGuideScreenKt.TravelGuideScreen$lambda$54$lambda$53$lambda$51(context, interfaceC4149x2, aVar);
            }
        };
        interfaceC4149x.getLifecycle().mo18743a(interfaceC4139u);
        return new InterfaceC53418c0() { // from class: com.expedia.destination.travelguide.TravelGuideScreenKt$TravelGuideScreen$lambda$54$lambda$53$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                interfaceC4149x.getLifecycle().mo18746d(interfaceC4139u);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TravelGuideScreen$lambda$54$lambda$53$lambda$51(Context context, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_DESTROY) {
            C35796e.INSTANCE.m107054d(context, "romie_chat_dismissed", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TravelGuideScreen$lambda$55(String str, Function0 function0, InterfaceC45644m0 interfaceC45644m0, DestinationViewModel destinationViewModel, PropertyRecommendationsQueryParams propertyRecommendationsQueryParams, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        TravelGuideScreen(str, function0, interfaceC45644m0, destinationViewModel, propertyRecommendationsQueryParams, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final ClientSideAnalytics getPageAnalytics() {
        return pageAnalytics;
    }

    @NotNull
    public static final ClientSideAnalytics getShareButtonAnalytics() {
        return ShareButtonAnalytics;
    }
}
