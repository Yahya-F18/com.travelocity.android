package com.expedia.dealdiscovery.presentation;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.core.app.C3747q;
import androidx.view.AbstractC1524s;
import androidx.view.AbstractC4126q;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4149x;
import androidx.view.result.ActivityResult;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.dealdiscovery.navigation.NavGraphKt;
import com.expedia.dealdiscovery.presentation.DealDiscoveryActivity;
import com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel;
import com.expedia.dealdiscovery.util.DealDiscoveryViewUtilsKt;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33752u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28657l;
import p255g.C28658m;
import p338j7.C36208j;
import p658v0.C76975c;
import p692w4.AbstractC78835a;

/* compiled from: DealDiscoveryActivity.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u00100\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010.0.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\"\u00102\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\f0\f0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101¨\u00066²\u0006\u000e\u00105\u001a\u0004\u0018\u0001048\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/dealdiscovery/presentation/DealDiscoveryActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "Content", "(Landroidx/compose/runtime/a;I)V", "requestNotificationPermissions", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "toolbarTitle", "Lnd3/t;", "navigationIcon", "DealDiscoveryRootComponent", "(Ljava/lang/String;Lnd3/t;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "getDeepLinkIntentFactory", "()Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "setDeepLinkIntentFactory", "(Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;)V", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "setSignInLauncher", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "Li7/b0;", "navController", "Li7/b0;", "getNavController", "()Li7/b0;", "setNavController", "(Li7/b0;)V", "Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel;", "dealDiscoveryActivityViewModel$delegate", "Lkotlin/Lazy;", "getDealDiscoveryActivityViewModel", "()Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel;", "dealDiscoveryActivityViewModel", "Lf/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "notificationSettingsLauncher", "Lf/b;", "requestPermissionLauncher", "Companion", "Li7/n;", "navBackStackEntry", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DealDiscoveryActivity extends Hilt_DealDiscoveryActivity {

    @NotNull
    public static final String DEAL_DESTINATION_PARAMS = "DEAL_DESTINATION_PARAMS";

    /* renamed from: dealDiscoveryActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dealDiscoveryActivityViewModel;
    public DeepLinkIntentFactory deepLinkIntentFactory;
    public C33721b0 navController;

    @NotNull
    private final AbstractC26144b<Intent> notificationSettingsLauncher;

    @NotNull
    private final AbstractC26144b<String> requestPermissionLauncher;
    public SignInLauncher signInLauncher;
    public static final int $stable = 8;

    /* compiled from: DealDiscoveryActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity$DealDiscoveryRootComponent$1 */
    public static final class C142931 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ EnumC54971t $navigationIcon;
        final /* synthetic */ String $toolbarTitle;
        final /* synthetic */ DealDiscoveryActivity this$0;

        public C142931(String str, EnumC54971t enumC54971t, DealDiscoveryActivity dealDiscoveryActivity) {
            this.$toolbarTitle = str;
            this.$navigationIcon = enumC54971t;
            this.this$0 = dealDiscoveryActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(DealDiscoveryActivity dealDiscoveryActivity) {
            if (!dealDiscoveryActivity.getNavController().m100283f0()) {
                dealDiscoveryActivity.getOnBackPressedDispatcher().m4808l();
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
                C3049b.m12472S(-1532754903, i14, -1, "com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.DealDiscoveryRootComponent.<anonymous> (DealDiscoveryActivity.kt:117)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "DealDiscoveryToolbar");
            String str = this.$toolbarTitle;
            EnumC54971t enumC54971t = this.$navigationIcon;
            interfaceC3048a.mo12271u(-1848225402);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
            final DealDiscoveryActivity dealDiscoveryActivity = this.this$0;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.dealdiscovery.presentation.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DealDiscoveryActivity.C142931.invoke$lambda$1$lambda$0(dealDiscoveryActivity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            DealDiscoveryToolbarKt.DealDiscoveryToolbar(modifierM15206a, str, enumC54971t, (Function0) objMo12199O, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public DealDiscoveryActivity() {
        final Function0 function0 = null;
        this.dealDiscoveryActivityViewModel = new C4092f1(Reflection.m123839c(DealDiscoveryActivityViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
        AbstractC26144b<Intent> abstractC26144bRegisterForActivityResult = registerForActivityResult(new C28658m(), new InterfaceC26143a() { // from class: com.expedia.dealdiscovery.presentation.c
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                DealDiscoveryActivity.notificationSettingsLauncher$lambda$0(this.f51623a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC26144bRegisterForActivityResult, "registerForActivityResult(...)");
        this.notificationSettingsLauncher = abstractC26144bRegisterForActivityResult;
        AbstractC26144b<String> abstractC26144bRegisterForActivityResult2 = registerForActivityResult(new C28657l(), new InterfaceC26143a() { // from class: com.expedia.dealdiscovery.presentation.d
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                DealDiscoveryActivity.requestPermissionLauncher$lambda$1(this.f51624a, ((Boolean) obj).booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC26144bRegisterForActivityResult2, "registerForActivityResult(...)");
        this.requestPermissionLauncher = abstractC26144bRegisterForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Content(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        C33752u destination;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-623840318);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-623840318, i15, -1, "com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.Content (DealDiscoveryActivity.kt:97)");
            }
            setNavController(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048aMo12172C, 0));
            C33744n c33744nContent$lambda$3 = Content$lambda$3(C36208j.m108294d(getNavController(), interfaceC3048aMo12172C, 0));
            if (c33744nContent$lambda$3 == null || (destination = c33744nContent$lambda$3.getDestination()) == null || (str = destination.getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String()) == null) {
                str = "";
            }
            DealDiscoveryRootComponent(DealDiscoveryViewUtilsKt.getToolbarTitle(str, interfaceC3048aMo12172C, 0), DealDiscoveryViewUtilsKt.getToolbarNavIcon(str, interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, (i15 << 6) & 896);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.dealdiscovery.presentation.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DealDiscoveryActivity.Content$lambda$4(this.f51617d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final C33744n Content$lambda$3(InterfaceC53426d3<C33744n> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$4(DealDiscoveryActivity dealDiscoveryActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        dealDiscoveryActivity.Content(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DealDiscoveryRootComponent$lambda$5(DealDiscoveryActivity dealDiscoveryActivity, String str, EnumC54971t enumC54971t, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        dealDiscoveryActivity.DealDiscoveryRootComponent(str, enumC54971t, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DealDiscoveryActivityViewModel getDealDiscoveryActivityViewModel() {
        return (DealDiscoveryActivityViewModel) this.dealDiscoveryActivityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notificationSettingsLauncher$lambda$0(DealDiscoveryActivity dealDiscoveryActivity, ActivityResult activityResult) {
        if (C3747q.m16418c(dealDiscoveryActivity).m16421a()) {
            dealDiscoveryActivity.getDealDiscoveryActivityViewModel().onNotificationPermissionGranted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestNotificationPermissions() {
        if (Build.VERSION.SDK_INT < 33) {
            this.notificationSettingsLauncher.m77483a(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", getPackageName()));
        } else if (shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS")) {
            this.requestPermissionLauncher.m77483a("android.permission.POST_NOTIFICATIONS");
        } else {
            this.notificationSettingsLauncher.m77483a(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", getPackageName()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$1(DealDiscoveryActivity dealDiscoveryActivity, boolean z14) {
        if (z14) {
            dealDiscoveryActivity.getDealDiscoveryActivityViewModel().onNotificationPermissionGranted();
        } else {
            dealDiscoveryActivity.notificationSettingsLauncher.m77483a(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", dealDiscoveryActivity.getPackageName()));
        }
    }

    public final void DealDiscoveryRootComponent(@NotNull final String toolbarTitle, @NotNull final EnumC54971t navigationIcon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(navigationIcon, "navigationIcon");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-554055068);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(toolbarTitle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(navigationIcon) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-554055068, i15, -1, "com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.DealDiscoveryRootComponent (DealDiscoveryActivity.kt:112)");
            }
            final AbstractC4126q lifecycle = ((InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, C76975c.m241308e(-1532754903, true, new C142931(toolbarTitle, navigationIcon, this), interfaceC3048aMo12172C, 54), C76975c.m241308e(610729258, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.DealDiscoveryRootComponent.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(610729258, i16, -1, "com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.DealDiscoveryRootComponent.<anonymous> (DealDiscoveryActivity.kt:130)");
                    }
                    DealsToastContainerKt.DealsToastContainer(null, DealDiscoveryActivity.this.getDealDiscoveryActivityViewModel(), interfaceC3048a3, 0, 1);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), 0L, C76975c.m241308e(-452638430, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.DealDiscoveryRootComponent.3

                /* compiled from: DealDiscoveryActivity.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity$DealDiscoveryRootComponent$3$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ AbstractC4126q $lifecycle;
                    final /* synthetic */ DealDiscoveryActivity this$0;

                    public AnonymousClass1(AbstractC4126q abstractC4126q, DealDiscoveryActivity dealDiscoveryActivity) {
                        this.$lifecycle = abstractC4126q;
                        this.this$0 = dealDiscoveryActivity;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1(DealDiscoveryActivity dealDiscoveryActivity, String uri) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intent intentCreate$default = DeepLinkIntentFactory.DefaultImpls.create$default(dealDiscoveryActivity.getDeepLinkIntentFactory(), dealDiscoveryActivity, Uri.parse(uri), false, false, false, false, 56, null);
                        if (intentCreate$default.resolveActivity(dealDiscoveryActivity.getPackageManager()) != null) {
                            dealDiscoveryActivity.startActivity(intentCreate$default);
                        }
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3(DealDiscoveryActivity dealDiscoveryActivity) {
                        dealDiscoveryActivity.getSignInLauncher().goToSignIn(dealDiscoveryActivity, new SignInOptions(false, false, null, false, null, null, 54, null));
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$6$lambda$5(DealDiscoveryActivity dealDiscoveryActivity) {
                        dealDiscoveryActivity.requestNotificationPermissions();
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
                            C3049b.m12472S(1357897054, i14, -1, "com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.DealDiscoveryRootComponent.<anonymous>.<anonymous> (DealDiscoveryActivity.kt:138)");
                        }
                        Unit unit = Unit.f159932a;
                        interfaceC3048a.mo12271u(-921451221);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$lifecycle) | interfaceC3048a.mo12203Q(this.this$0);
                        AbstractC4126q abstractC4126q = this.$lifecycle;
                        DealDiscoveryActivity dealDiscoveryActivity = this.this$0;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new DealDiscoveryActivity$DealDiscoveryRootComponent$3$1$1$1(abstractC4126q, dealDiscoveryActivity, null);
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                        C33721b0 navController = this.this$0.getNavController();
                        DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel = this.this$0.getDealDiscoveryActivityViewModel();
                        interfaceC3048a.mo12271u(-921423796);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                        final DealDiscoveryActivity dealDiscoveryActivity2 = this.this$0;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: com.expedia.dealdiscovery.presentation.f
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DealDiscoveryActivity.C142953.AnonymousClass1.invoke$lambda$2$lambda$1(dealDiscoveryActivity2, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        Function1 function1 = (Function1) objMo12199O2;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-921408502);
                        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0);
                        final DealDiscoveryActivity dealDiscoveryActivity3 = this.this$0;
                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: com.expedia.dealdiscovery.presentation.g
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DealDiscoveryActivity.C142953.AnonymousClass1.invoke$lambda$4$lambda$3(dealDiscoveryActivity3);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O3);
                        }
                        Function0 function0 = (Function0) objMo12199O3;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-921396029);
                        boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this.this$0);
                        final DealDiscoveryActivity dealDiscoveryActivity4 = this.this$0;
                        Object objMo12199O4 = interfaceC3048a.mo12199O();
                        if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function0() { // from class: com.expedia.dealdiscovery.presentation.h
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DealDiscoveryActivity.C142953.AnonymousClass1.invoke$lambda$6$lambda$5(dealDiscoveryActivity4);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a.mo12262r();
                        NavGraphKt.DealDiscoveryNavHost(navController, dealDiscoveryActivityViewModel, null, function1, function0, (Function0) objMo12199O4, interfaceC3048a, 0, 4);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a3, int i16) {
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    if ((i16 & 6) == 0) {
                        i16 |= interfaceC3048a3.mo12268t(padding) ? 4 : 2;
                    }
                    if ((i16 & 19) == 18 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-452638430, i16, -1, "com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.DealDiscoveryRootComponent.<anonymous> (DealDiscoveryActivity.kt:133)");
                    }
                    C2774l3.m10993a(C3519q2.m15206a(C1998d1.m7347j(Modifier.INSTANCE, padding), "DealDiscoveryRoot"), null, 0L, 0L, null, 0.0f, C76975c.m241308e(1357897054, true, new AnonymousClass1(lifecycle, this), interfaceC3048a3, 54), interfaceC3048a3, 1572864, 62);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048a2, 3462, 12582912, 98290);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.dealdiscovery.presentation.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DealDiscoveryActivity.DealDiscoveryRootComponent$lambda$5(this.f51619d, toolbarTitle, navigationIcon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final DeepLinkIntentFactory getDeepLinkIntentFactory() {
        DeepLinkIntentFactory deepLinkIntentFactory = this.deepLinkIntentFactory;
        if (deepLinkIntentFactory != null) {
            return deepLinkIntentFactory;
        }
        Intrinsics.m123828w("deepLinkIntentFactory");
        return null;
    }

    @NotNull
    public final C33721b0 getNavController() {
        C33721b0 c33721b0 = this.navController;
        if (c33721b0 != null) {
            return c33721b0;
        }
        Intrinsics.m123828w("navController");
        return null;
    }

    @NotNull
    public final SignInLauncher getSignInLauncher() {
        SignInLauncher signInLauncher = this.signInLauncher;
        if (signInLauncher != null) {
            return signInLauncher;
        }
        Intrinsics.m123828w("signInLauncher");
        return null;
    }

    @Override // com.expedia.dealdiscovery.presentation.Hilt_DealDiscoveryActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra(DEAL_DESTINATION_PARAMS);
        DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel = getDealDiscoveryActivityViewModel();
        dealDiscoveryActivityViewModel.handleDealDestinationDeepLink(stringExtra);
        DealDiscoveryActivityViewModel.fetchDealsData$default(dealDiscoveryActivityViewModel, null, 1, null);
        getOnBackPressedDispatcher().m4804h(new AbstractC1524s() { // from class: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity$onCreate$onBackPressedCallback$1
            {
                super(true);
            }

            @Override // androidx.view.AbstractC1524s
            public void handleOnBackPressed() {
                this.this$0.getNavController().m100304w().clear();
                this.this$0.finish();
            }
        });
        AppThemeKt.setAppContent$default(this, null, C76975c.m241306c(-1562259820, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.onCreate.2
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
                    C3049b.m12472S(-1562259820, i14, -1, "com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.onCreate.<anonymous> (DealDiscoveryActivity.kt:92)");
                }
                DealDiscoveryActivity.this.Content(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setDeepLinkIntentFactory(@NotNull DeepLinkIntentFactory deepLinkIntentFactory) {
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "<set-?>");
        this.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    public final void setNavController(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<set-?>");
        this.navController = c33721b0;
    }

    public final void setSignInLauncher(@NotNull SignInLauncher signInLauncher) {
        Intrinsics.checkNotNullParameter(signInLauncher, "<set-?>");
        this.signInLauncher = signInLauncher;
    }
}
