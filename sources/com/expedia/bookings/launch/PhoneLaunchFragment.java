package com.expedia.bookings.launch;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import ao2.AbstractC4997p;
import aw3.InterfaceC5604i;
import bb2.InterfaceC6297a;
import c02.AbstractC7318s;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.action.CategoricalRecommendationsAction;
import com.expedia.bookings.androidcommon.action.ChatbotLaunchAction;
import com.expedia.bookings.androidcommon.action.ChatbotOpenAction;
import com.expedia.bookings.androidcommon.action.CloseAbandonedCheckoutAction;
import com.expedia.bookings.androidcommon.action.DisplayWishlistToastAction;
import com.expedia.bookings.androidcommon.action.DuetSurveyAction;
import com.expedia.bookings.androidcommon.action.EnableLocationAccessAction;
import com.expedia.bookings.androidcommon.action.ErrorShowAction;
import com.expedia.bookings.androidcommon.action.HomePrepareCheckoutNavigationAction;
import com.expedia.bookings.androidcommon.action.LazyMarqueeImpressionAction;
import com.expedia.bookings.androidcommon.action.LoadFinishBookingLivePriceAction;
import com.expedia.bookings.androidcommon.action.LobAction;
import com.expedia.bookings.androidcommon.action.MesoAnalyticsAction;
import com.expedia.bookings.androidcommon.action.MojoAction;
import com.expedia.bookings.androidcommon.action.NavigateToLodgingSRPAction;
import com.expedia.bookings.androidcommon.action.OffersRecommendationAction;
import com.expedia.bookings.androidcommon.action.PrepareCheckoutAction;
import com.expedia.bookings.androidcommon.action.RecentSearchesCarouselAction;
import com.expedia.bookings.androidcommon.action.RecentSearchesCarouselInteraction;
import com.expedia.bookings.androidcommon.action.ReviewFormClickAction;
import com.expedia.bookings.androidcommon.action.ReviewSheetAction;
import com.expedia.bookings.androidcommon.action.ReviewSheetActionType;
import com.expedia.bookings.androidcommon.action.SponsoredContentComponentAction;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexAttemptAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexSuccessAction;
import com.expedia.bookings.androidcommon.chatbot.ChatBotDialogListener;
import com.expedia.bookings.androidcommon.checkout.CheckoutIdentifiers;
import com.expedia.bookings.androidcommon.location.LocationRequester;
import com.expedia.bookings.androidcommon.sponsoredcontent.SponsoredContentType;
import com.expedia.bookings.androidcommon.template.block.composer.BlockComposer;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.launch.PhoneLaunchFragment;
import com.expedia.bookings.storefront.StorefrontScreenKt;
import com.expedia.bookings.storefront.StorefrontState;
import com.expedia.bookings.storefront.action.StorefrontActionHandler;
import com.expedia.bookings.storefront.effect.StorefrontEffect;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.search.utils.SearchFormHelper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.p063eg.checkout.C8905a;
import js2.AbstractC37959g;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p692w4.AbstractC78835a;

/* compiled from: PhoneLaunchFragment.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 c2\u00020\u0001:\u0002cdB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R(\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b)\u0010\u0003\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006e"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroidx/compose/ui/platform/ComposeView;", "view", "", "setUpComposeView", "(Landroidx/compose/ui/platform/ComposeView;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onResume", "onPause", "refreshState", "smoothScrollToTop", "Lcom/expedia/bookings/launch/PhoneLaunchFragment$LaunchFragmentListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setLaunchListener", "(Lcom/expedia/bookings/launch/PhoneLaunchFragment$LaunchFragmentListener;)V", "onDetach", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "action", "onAction", "(Lcom/expedia/bookings/androidcommon/action/StorefrontAction;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/launch/PhoneLaunchFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/launch/PhoneLaunchFragmentViewModel;", "viewModel", "launchListener", "Lcom/expedia/bookings/launch/PhoneLaunchFragment$LaunchFragmentListener;", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "layoutInflater", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "getLayoutInflater", "()Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "setLayoutInflater", "(Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;)V", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getFetchResources", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "setFetchResources", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/storefront/action/StorefrontActionHandler;", "storefrontActionHandler", "Lcom/expedia/bookings/storefront/action/StorefrontActionHandler;", "getStorefrontActionHandler", "()Lcom/expedia/bookings/storefront/action/StorefrontActionHandler;", "setStorefrontActionHandler", "(Lcom/expedia/bookings/storefront/action/StorefrontActionHandler;)V", "Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "blockComposer", "Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "getBlockComposer", "()Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "setBlockComposer", "(Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;)V", "Lcom/eg/checkout/a;", "checkoutNavigator", "Lcom/eg/checkout/a;", "getCheckoutNavigator", "()Lcom/eg/checkout/a;", "setCheckoutNavigator", "(Lcom/eg/checkout/a;)V", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "setSearchFormHelper", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "Companion", "LaunchFragmentListener", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PhoneLaunchFragment extends Hilt_PhoneLaunchFragment {
    private static boolean homePageIsLoaded;
    public BlockComposer blockComposer;
    public C8905a checkoutNavigator;
    public IFetchResources fetchResources;
    private LaunchFragmentListener launchListener;
    public EGLayoutInflater layoutInflater;
    public SearchFormHelper searchFormHelper;
    public StorefrontActionHandler storefrontActionHandler;
    public StringSource stringSource;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PhoneLaunchFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchFragment$Companion;", "", "<init>", "()V", "homePageIsLoaded", "", "getHomePageIsLoaded", "()Z", "setHomePageIsLoaded", "(Z)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getHomePageIsLoaded() {
            return PhoneLaunchFragment.homePageIsLoaded;
        }

        public final void setHomePageIsLoaded(boolean z14) {
            PhoneLaunchFragment.homePageIsLoaded = z14;
        }

        private Companion() {
        }
    }

    /* compiled from: PhoneLaunchFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchFragment$LaunchFragmentListener;", "Lcom/expedia/bookings/androidcommon/location/LocationRequester;", "Lcom/expedia/bookings/androidcommon/chatbot/ChatBotDialogListener;", "onLaunchFragmentAttached", "", "frag", "Lcom/expedia/bookings/launch/PhoneLaunchFragment;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface LaunchFragmentListener extends LocationRequester, ChatBotDialogListener {
        void onLaunchFragmentAttached(@NotNull PhoneLaunchFragment frag);
    }

    /* compiled from: PhoneLaunchFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReviewSheetActionType.values().length];
            try {
                iArr[ReviewSheetActionType.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PhoneLaunchFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.bookings.launch.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48599d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(PhoneLaunchFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return C4030r0.m18441c(lazyM122955a).getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
            }
        }, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhoneLaunchFragmentViewModel getViewModel() {
        return (PhoneLaunchFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAction$lambda$2(PhoneLaunchFragment phoneLaunchFragment, StorefrontAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        phoneLaunchFragment.onAction(it);
        return Unit.f159932a;
    }

    private final void setUpComposeView(ComposeView view) {
        view.setContent(C76975c.m241306c(1900106367, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.PhoneLaunchFragment.setUpComposeView.1

            /* compiled from: PhoneLaunchFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.launch.PhoneLaunchFragment$setUpComposeView$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ PhoneLaunchFragment this$0;

                public AnonymousClass1(PhoneLaunchFragment phoneLaunchFragment) {
                    this.this$0 = phoneLaunchFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(PhoneLaunchFragment phoneLaunchFragment, StorefrontAction it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    phoneLaunchFragment.onAction(it);
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$4$lambda$3(PhoneLaunchFragment phoneLaunchFragment, Object action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    if ((action instanceof MesoAnalyticsAction ? (MesoAnalyticsAction) action : null) != null) {
                        phoneLaunchFragment.getViewModel().fireBeacon(((MesoAnalyticsAction) action).getMesoAdUrls());
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1269669172, i14, -1, "com.expedia.bookings.launch.PhoneLaunchFragment.setUpComposeView.<anonymous>.<anonymous> (PhoneLaunchFragment.kt:155)");
                    }
                    InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(this.this$0.getViewModel().getState(), StorefrontState.INSTANCE.getEMPTY(), null, interfaceC3048a, 0, 2);
                    StorefrontState storefrontState = (StorefrontState) interfaceC53426d3M167614a.getValue();
                    InterfaceC5604i<StorefrontEffect> effect = this.this$0.getViewModel().getEffect();
                    BlockComposer blockComposer = this.this$0.getBlockComposer();
                    interfaceC3048a.mo12271u(939809075);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                    final PhoneLaunchFragment phoneLaunchFragment = this.this$0;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.bookings.launch.e0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PhoneLaunchFragment.C116461.AnonymousClass1.invoke$lambda$1$lambda$0(phoneLaunchFragment, (StorefrontAction) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    Function1 function1 = (Function1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(939812577);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                    final PhoneLaunchFragment phoneLaunchFragment2 = this.this$0;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.bookings.launch.f0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PhoneLaunchFragment.C116461.AnonymousClass1.invoke$lambda$4$lambda$3(phoneLaunchFragment2, obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    StorefrontScreenKt.StorefrontScreen(storefrontState, effect, blockComposer, function1, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
                    if (((StorefrontState) interfaceC53426d3M167614a.getValue()).getListItems().size() > 1) {
                        PhoneLaunchFragment.INSTANCE.setHomePageIsLoaded(true);
                        this.this$0.getViewModel().stopHomePerformanceTracker();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1900106367, i14, -1, "com.expedia.bookings.launch.PhoneLaunchFragment.setUpComposeView.<anonymous> (PhoneLaunchFragment.kt:154)");
                }
                AppThemeKt.AppTheme(C76975c.m241308e(1269669172, true, new AnonymousClass1(PhoneLaunchFragment.this), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    @NotNull
    public final BlockComposer getBlockComposer() {
        BlockComposer blockComposer = this.blockComposer;
        if (blockComposer != null) {
            return blockComposer;
        }
        Intrinsics.m123828w("blockComposer");
        return null;
    }

    @NotNull
    public final C8905a getCheckoutNavigator() {
        C8905a c8905a = this.checkoutNavigator;
        if (c8905a != null) {
            return c8905a;
        }
        Intrinsics.m123828w("checkoutNavigator");
        return null;
    }

    @NotNull
    public final IFetchResources getFetchResources() {
        IFetchResources iFetchResources = this.fetchResources;
        if (iFetchResources != null) {
            return iFetchResources;
        }
        Intrinsics.m123828w("fetchResources");
        return null;
    }

    @NotNull
    public final EGLayoutInflater getLayoutInflater() {
        EGLayoutInflater eGLayoutInflater = this.layoutInflater;
        if (eGLayoutInflater != null) {
            return eGLayoutInflater;
        }
        Intrinsics.m123828w("layoutInflater");
        return null;
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        SearchFormHelper searchFormHelper = this.searchFormHelper;
        if (searchFormHelper != null) {
            return searchFormHelper;
        }
        Intrinsics.m123828w("searchFormHelper");
        return null;
    }

    @NotNull
    public final StorefrontActionHandler getStorefrontActionHandler() {
        StorefrontActionHandler storefrontActionHandler = this.storefrontActionHandler;
        if (storefrontActionHandler != null) {
            return storefrontActionHandler;
        }
        Intrinsics.m123828w("storefrontActionHandler");
        return null;
    }

    @NotNull
    public final StringSource getStringSource() {
        StringSource stringSource = this.stringSource;
        if (stringSource != null) {
            return stringSource;
        }
        Intrinsics.m123828w("stringSource");
        return null;
    }

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    public final void onAction(@NotNull StorefrontAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        boolean z14 = action instanceof OffersRecommendationAction;
        if (z14) {
            OffersRecommendationAction offersRecommendationAction = (OffersRecommendationAction) action;
            if (offersRecommendationAction.getInteraction() instanceof InterfaceC6297a) {
                PhoneLaunchFragmentViewModel viewModel = getViewModel();
                Object interaction = offersRecommendationAction.getInteraction();
                Intrinsics.m123813h(interaction, "null cannot be cast to non-null type com.eg.shareduicomponents.legacy.interactions.TripsSaveItemInteraction");
                viewModel.handle((InterfaceC6297a) interaction);
                return;
            }
        }
        if (action instanceof CloseAbandonedCheckoutAction) {
            getViewModel().closeAbandonedCheckoutAction();
            return;
        }
        if (action instanceof LoadFinishBookingLivePriceAction) {
            getViewModel().fetchFinishBookingPriceDetails(((LoadFinishBookingLivePriceAction) action).getAbandonedCheckoutId());
            return;
        }
        if (action instanceof PrepareCheckoutAction) {
            getViewModel().prepareCheckoutAction(((PrepareCheckoutAction) action).getPrepareCheckout());
            return;
        }
        if (action instanceof HomePrepareCheckoutNavigationAction) {
            Context context = getContext();
            if (context != null) {
                HomePrepareCheckoutNavigationAction homePrepareCheckoutNavigationAction = (HomePrepareCheckoutNavigationAction) action;
                getCheckoutNavigator().m35595e(context, new CheckoutIdentifiers(homePrepareCheckoutNavigationAction.getHomePrepareCheckout().getCheckoutSessionId(), homePrepareCheckoutNavigationAction.getHomePrepareCheckout().getCheckoutSessionToken(), homePrepareCheckoutNavigationAction.getHomePrepareCheckout().getTripId(), null, homePrepareCheckoutNavigationAction.getHomePrepareCheckout().getCheckoutErrorToken(), homePrepareCheckoutNavigationAction.getHomePrepareCheckout().getCheckoutUrl(), homePrepareCheckoutNavigationAction.getLineOfBusiness(), null, null, 392, null));
                return;
            }
            return;
        }
        if (action instanceof RecentSearchesCarouselAction) {
            RecentSearchesCarouselAction recentSearchesCarouselAction = (RecentSearchesCarouselAction) action;
            RecentSearchesCarouselInteraction interaction2 = recentSearchesCarouselAction.getInteraction();
            if (interaction2 instanceof RecentSearchesCarouselInteraction.OnCardClick) {
                StorefrontActionHandler storefrontActionHandler = getStorefrontActionHandler();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                storefrontActionHandler.handleAction(action, contextRequireContext, C38792d.m115975a(this));
                return;
            }
            if (!(interaction2 instanceof RecentSearchesCarouselInteraction.OnCloseIconClick)) {
                throw new NoWhenBranchMatchedException();
            }
            RecentSearchesCarouselInteraction interaction3 = recentSearchesCarouselAction.getInteraction();
            Intrinsics.m123813h(interaction3, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.action.RecentSearchesCarouselInteraction.OnCloseIconClick");
            getViewModel().deleteRecentSearchItem(((RecentSearchesCarouselInteraction.OnCloseIconClick) interaction3).getSearchId());
            return;
        }
        if (action instanceof EnableLocationAccessAction) {
            LaunchFragmentListener launchFragmentListener = this.launchListener;
            if (launchFragmentListener != null) {
                launchFragmentListener.requestLocation();
                return;
            }
            return;
        }
        if (action instanceof ReviewSheetAction) {
            if (WhenMappings.$EnumSwitchMapping$0[((ReviewSheetAction) action).getType().ordinal()] != 1) {
                throw new NoWhenBranchMatchedException();
            }
            getViewModel().closeReviewsSheet();
            return;
        }
        if (action instanceof ChatbotOpenAction) {
            getViewModel().openChatbot();
            return;
        }
        if (action instanceof ChatbotLaunchAction) {
            LaunchFragmentListener launchFragmentListener2 = this.launchListener;
            if (launchFragmentListener2 != null) {
                launchFragmentListener2.onChatBotUrlLoaded(null, ((ChatbotLaunchAction) action).getUrl(), " ", "App.LaunchScreen", "App.LS");
                return;
            }
            return;
        }
        if (action instanceof ErrorShowAction) {
            LaunchFragmentListener launchFragmentListener3 = this.launchListener;
            if (launchFragmentListener3 != null) {
                ErrorShowAction errorShowAction = (ErrorShowAction) action;
                launchFragmentListener3.onError(errorShowAction.getDialog(), errorShowAction.getThrowable());
                return;
            }
            return;
        }
        if (action instanceof LazyMarqueeImpressionAction) {
            getViewModel().fireBeacon(((LazyMarqueeImpressionAction) action).getMesoAdUrls());
            return;
        }
        if (action instanceof SponsoredContentComponentAction) {
            SponsoredContentComponentAction sponsoredContentComponentAction = (SponsoredContentComponentAction) action;
            AbstractC37959g interaction4 = sponsoredContentComponentAction.getInteraction();
            if ((interaction4 instanceof AbstractC37959g.LinkActionInteraction) || (interaction4 instanceof AbstractC37959g.OnClick)) {
                if (sponsoredContentComponentAction.getSponsoredContentType() == SponsoredContentType.Marquee) {
                    getViewModel().navigateToMarquee();
                } else {
                    getViewModel().navigateToSponsoredContent();
                }
            }
            StorefrontActionHandler storefrontActionHandler2 = getStorefrontActionHandler();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            storefrontActionHandler2.handleAction(action, contextRequireContext2, C38792d.m115975a(this));
            return;
        }
        if (z14) {
            AbstractC4997p interaction5 = ((OffersRecommendationAction) action).getInteraction();
            if (interaction5 instanceof AbstractC4997p.b) {
                getViewModel().fireBeacon(((AbstractC4997p.b) interaction5).getItem().m133171e());
            } else if (interaction5 instanceof AbstractC4997p.c) {
                getViewModel().fireBeacon(((AbstractC4997p.c) interaction5).getItem().m133171e());
            }
            StorefrontActionHandler storefrontActionHandler3 = getStorefrontActionHandler();
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            storefrontActionHandler3.handleAction(action, contextRequireContext3, C38792d.m115975a(this));
            return;
        }
        if (action instanceof TemplateComponentAdaptexAttemptAction) {
            getViewModel().handleTemplateComponentAdaptexAttempt((TemplateComponentAdaptexAttemptAction) action);
            return;
        }
        if (action instanceof TemplateComponentAdaptexSuccessAction) {
            getViewModel().handleTemplateComponentAdaptexSuccess((TemplateComponentAdaptexSuccessAction) action);
            return;
        }
        if (action instanceof MojoAction) {
            getViewModel().handleMojoAction((MojoAction) action, new Function1() { // from class: com.expedia.bookings.launch.c0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PhoneLaunchFragment.onAction$lambda$2(this.f48595d, (StorefrontAction) obj);
                }
            });
            return;
        }
        if (action instanceof DuetSurveyAction) {
            PhoneLaunchFragmentViewModel viewModel2 = getViewModel();
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            viewModel2.handleDuetSurveyLaunch(contextRequireContext4);
            return;
        }
        if (action instanceof DisplayWishlistToastAction) {
            DisplayWishlistToastAction displayWishlistToastAction = (DisplayWishlistToastAction) action;
            getViewModel().displayWishlistToast(displayWishlistToastAction.getWishlistToast(), displayWishlistToastAction.getActionLink());
            return;
        }
        if (action instanceof CategoricalRecommendationsAction.Interaction) {
            CategoricalRecommendationsAction.Interaction interaction6 = (CategoricalRecommendationsAction.Interaction) action;
            if (interaction6.getInteraction() instanceof InterfaceC6297a) {
                PhoneLaunchFragmentViewModel viewModel3 = getViewModel();
                Object interaction7 = interaction6.getInteraction();
                Intrinsics.m123813h(interaction7, "null cannot be cast to non-null type com.eg.shareduicomponents.legacy.interactions.TripsSaveItemInteraction");
                viewModel3.handle((InterfaceC6297a) interaction7);
                if (interaction6.getInteraction() instanceof AbstractC7318s.u) {
                    refreshState();
                    return;
                }
                return;
            }
        }
        if (action instanceof MesoAnalyticsAction) {
            getViewModel().navigateToMarquee();
        }
        if (action instanceof ReviewFormClickAction) {
            getViewModel().addPendingAction(action);
            getViewModel().closeReviewsSheet();
        }
        if ((action instanceof LobAction) || (action instanceof NavigateToLodgingSRPAction)) {
            getViewModel().setShouldRefreshTemplate(true);
        }
        StorefrontActionHandler storefrontActionHandler4 = getStorefrontActionHandler();
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        storefrontActionHandler4.handleAction(action, contextRequireContext5, C38792d.m115975a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(C9869R.layout.storefront_screen, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.launchListener = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        getViewModel().invalidateAdaptexAttempt();
        getSearchFormHelper().phoneLaunchFragmentOnPaused(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!getViewModel().isFragmentInitialCreation()) {
            getViewModel().refresh();
        }
        getViewModel().setIsFragmentInitialCreation(false);
        getSearchFormHelper().phoneLaunchFragmentOnPaused(false);
        getViewModel().resetPrepareCheckoutState();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        getViewModel().onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        setUpComposeView((ComposeView) view);
    }

    public final void refreshState() {
        if (getLifecycle().getState().m18755b(AbstractC4126q.b.STARTED)) {
            getViewModel().refresh();
        }
    }

    public final void setBlockComposer(@NotNull BlockComposer blockComposer) {
        Intrinsics.checkNotNullParameter(blockComposer, "<set-?>");
        this.blockComposer = blockComposer;
    }

    public final void setCheckoutNavigator(@NotNull C8905a c8905a) {
        Intrinsics.checkNotNullParameter(c8905a, "<set-?>");
        this.checkoutNavigator = c8905a;
    }

    public final void setFetchResources(@NotNull IFetchResources iFetchResources) {
        Intrinsics.checkNotNullParameter(iFetchResources, "<set-?>");
        this.fetchResources = iFetchResources;
    }

    public final void setLaunchListener(LaunchFragmentListener listener) {
        this.launchListener = listener;
    }

    public final void setLayoutInflater(@NotNull EGLayoutInflater eGLayoutInflater) {
        Intrinsics.checkNotNullParameter(eGLayoutInflater, "<set-?>");
        this.layoutInflater = eGLayoutInflater;
    }

    public final void setSearchFormHelper(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "<set-?>");
        this.searchFormHelper = searchFormHelper;
    }

    public final void setStorefrontActionHandler(@NotNull StorefrontActionHandler storefrontActionHandler) {
        Intrinsics.checkNotNullParameter(storefrontActionHandler, "<set-?>");
        this.storefrontActionHandler = storefrontActionHandler;
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void smoothScrollToTop() {
        getViewModel().smoothScrollToTop();
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
