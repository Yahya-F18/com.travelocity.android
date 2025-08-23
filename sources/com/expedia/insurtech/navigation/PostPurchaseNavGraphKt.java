package com.expedia.insurtech.navigation;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.insurtech.navigation.PostPurchaseNavGraphKt;
import com.expedia.insurtech.navigation.Screen;
import com.expedia.insurtech.utils.InsurtechHelperKt;
import fa2.C26672k0;
import kotlin.AbstractC33731g0;
import kotlin.C33721b0;
import kotlin.C33727e0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33743m0;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ak2;
import md0.xx1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p338j7.C36209k;
import p658v0.C76975c;

/* compiled from: PostPurchaseNavGraph.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a{\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u007f\u0010\u0011\u001a\u00020\b*\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\b*\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"", "tripId", "lob", "source", "paymentModuleUrl", "Li7/b0;", "navController", "Lkotlin/Function1;", "", "navigateToViewTrips", "redirectToWebView", "Lkotlin/Function0;", "onInsurtechShoppingLoaded", "hideBackButton", "PostPurchaseNavGraph", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Li7/b0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Li7/y;", "postPurchaseScreen", "(Li7/y;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Li7/b0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "confirmationScreen", "(Li7/y;)V", "navigateToConfirmation", "(Li7/b0;Ljava/lang/String;Ljava/lang/String;)V", "insurtech_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PostPurchaseNavGraphKt {

    /* compiled from: PostPurchaseNavGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.insurtech.navigation.PostPurchaseNavGraphKt$postPurchaseScreen$1 */
    public static final class C158581 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $hideBackButton;
        final /* synthetic */ String $lob;
        final /* synthetic */ C33721b0 $navController;
        final /* synthetic */ Function1<String, Unit> $navigateToViewTrips;
        final /* synthetic */ Function0<Unit> $onInsurtechShoppingLoaded;
        final /* synthetic */ String $paymentModuleUrl;
        final /* synthetic */ Function1<String, Unit> $redirectToWebView;
        final /* synthetic */ String $source;
        final /* synthetic */ String $tripId;

        /* JADX WARN: Multi-variable type inference failed */
        public C158581(String str, String str2, String str3, String str4, Function1<? super String, Unit> function1, Function0<Unit> function0, C33721b0 c33721b0, Function1<? super String, Unit> function12, Function0<Unit> function02) {
            this.$lob = str;
            this.$tripId = str2;
            this.$source = str3;
            this.$paymentModuleUrl = str4;
            this.$navigateToViewTrips = function1;
            this.$hideBackButton = function0;
            this.$navController = c33721b0;
            this.$redirectToWebView = function12;
            this.$onInsurtechShoppingLoaded = function02;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0, C33721b0 c33721b0, String str, String bookingTripId) {
            Intrinsics.checkNotNullParameter(bookingTripId, "bookingTripId");
            function0.invoke();
            PostPurchaseNavGraphKt.navigateToConfirmation(c33721b0, bookingTripId, str);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1443042995, i14, -1, "com.expedia.insurtech.navigation.postPurchaseScreen.<anonymous> (PostPurchaseNavGraph.kt:60)");
            }
            xx1 xx1VarMapLobToDomain = InsurtechHelperKt.mapLobToDomain(this.$lob);
            ak2 packageType = InsurtechHelperKt.getPackageType(this.$lob);
            String str = this.$tripId;
            String str2 = this.$source;
            String str3 = this.$paymentModuleUrl;
            Function1<String, Unit> function1 = this.$navigateToViewTrips;
            interfaceC3048a.mo12271u(-194836445);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$hideBackButton) | interfaceC3048a.mo12203Q(this.$navController) | interfaceC3048a.mo12268t(this.$lob);
            final Function0<Unit> function0 = this.$hideBackButton;
            final C33721b0 c33721b0 = this.$navController;
            final String str4 = this.$lob;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.insurtech.navigation.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PostPurchaseNavGraphKt.C158581.invoke$lambda$1$lambda$0(function0, c33721b0, str4, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C26672k0.m79118d0(str, xx1VarMapLobToDomain, str2, str3, packageType, function1, (Function1) objMo12199O, this.$redirectToWebView, this.$onInsurtechShoppingLoaded, null, interfaceC3048a, 0, 512);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void PostPurchaseNavGraph(@NotNull final String tripId, @NotNull final String lob, @NotNull final String source, @NotNull final String paymentModuleUrl, @NotNull final C33721b0 navController, @NotNull final Function1<? super String, Unit> navigateToViewTrips, @NotNull final Function1<? super String, Unit> redirectToWebView, @NotNull final Function0<Unit> onInsurtechShoppingLoaded, @NotNull final Function0<Unit> hideBackButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(paymentModuleUrl, "paymentModuleUrl");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(navigateToViewTrips, "navigateToViewTrips");
        Intrinsics.checkNotNullParameter(redirectToWebView, "redirectToWebView");
        Intrinsics.checkNotNullParameter(onInsurtechShoppingLoaded, "onInsurtechShoppingLoaded");
        Intrinsics.checkNotNullParameter(hideBackButton, "hideBackButton");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1346113037);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tripId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lob) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(source) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(paymentModuleUrl) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navController) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navigateToViewTrips) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(redirectToWebView) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onInsurtechShoppingLoaded) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(hideBackButton) ? 67108864 : 33554432;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1346113037, i15, -1, "com.expedia.insurtech.navigation.PostPurchaseNavGraph (PostPurchaseNavGraph.kt:27)");
            }
            String route = Screen.InsurtechPostPurchaseScreen.INSTANCE.getRoute();
            interfaceC3048aMo12172C.mo12271u(-1340682877);
            boolean zMo12203Q = ((i15 & 14) == 4) | ((i15 & 112) == 32) | ((i15 & 896) == 256) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(navController) | ((458752 & i15) == 131072) | ((3670016 & i15) == 1048576) | ((29360128 & i15) == 8388608) | ((234881024 & i15) == 67108864);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function1 = new Function1() { // from class: com.expedia.insurtech.navigation.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PostPurchaseNavGraphKt.PostPurchaseNavGraph$lambda$1$lambda$0(tripId, lob, source, paymentModuleUrl, navController, navigateToViewTrips, redirectToWebView, onInsurtechShoppingLoaded, hideBackButton, (C33756y) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C36209k.m108300b(navController, route, null, null, (Function1) objMo12199O, interfaceC3048a2, (i15 >> 12) & 14, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.insurtech.navigation.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PostPurchaseNavGraphKt.PostPurchaseNavGraph$lambda$2(tripId, lob, source, paymentModuleUrl, navController, navigateToViewTrips, redirectToWebView, onInsurtechShoppingLoaded, hideBackButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PostPurchaseNavGraph$lambda$1$lambda$0(String str, String str2, String str3, String str4, C33721b0 c33721b0, Function1 function1, Function1 function12, Function0 function0, Function0 function02, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        postPurchaseScreen(NavHost, str, str2, str3, str4, c33721b0, function1, function12, function0, function02);
        confirmationScreen(NavHost);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PostPurchaseNavGraph$lambda$2(String str, String str2, String str3, String str4, C33721b0 c33721b0, Function1 function1, Function1 function12, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PostPurchaseNavGraph(str, str2, str3, str4, c33721b0, function1, function12, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void confirmationScreen(C33756y c33756y) {
        C36207i.m108290b(c33756y, Screen.ConfirmationScreen.INSTANCE.getRoute(), C41063f.m123530q(C33730g.m100094a("tripId", new Function1() { // from class: com.expedia.insurtech.navigation.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostPurchaseNavGraphKt.confirmationScreen$lambda$3((C33742m) obj);
            }
        }), C33730g.m100094a("lob", new Function1() { // from class: com.expedia.insurtech.navigation.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostPurchaseNavGraphKt.confirmationScreen$lambda$4((C33742m) obj);
            }
        })), null, ComposableSingletons$PostPurchaseNavGraphKt.INSTANCE.m280011getLambda1$insurtech_release(), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit confirmationScreen$lambda$3(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit confirmationScreen$lambda$4(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }

    public static final void navigateToConfirmation(@NotNull C33721b0 c33721b0, @NotNull String tripId, @NotNull String lob) {
        Intrinsics.checkNotNullParameter(c33721b0, "<this>");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(lob, "lob");
        c33721b0.m100279a0(Screen.ConfirmationScreen.INSTANCE.withStringArgument$insurtech_release(C41077t.m123594n(new Pair("tripId", tripId), new Pair("lob", lob))), new Function1() { // from class: com.expedia.insurtech.navigation.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostPurchaseNavGraphKt.navigateToConfirmation$lambda$6((C33727e0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToConfirmation$lambda$6(C33727e0 navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.m100085d(Screen.InsurtechPostPurchaseScreen.INSTANCE.getRoute(), new Function1() { // from class: com.expedia.insurtech.navigation.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostPurchaseNavGraphKt.navigateToConfirmation$lambda$6$lambda$5((C33743m0) obj);
            }
        });
        navigate.m100086f(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToConfirmation$lambda$6$lambda$5(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(true);
        return Unit.f159932a;
    }

    private static final void postPurchaseScreen(C33756y c33756y, String str, String str2, String str3, String str4, C33721b0 c33721b0, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function0<Unit> function0, Function0<Unit> function02) {
        C36207i.m108290b(c33756y, Screen.InsurtechPostPurchaseScreen.INSTANCE.getRoute(), null, null, C76975c.m241306c(1443042995, true, new C158581(str2, str, str3, str4, function1, function02, c33721b0, function12, function0)), 6, null);
    }
}
