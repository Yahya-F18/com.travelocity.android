package com.expedia.creditcard.application.presentation;

import android.os.Bundle;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bu1.CreditCardApplicationData;
import com.expedia.bookings.utils.Constants;
import com.expedia.creditcard.CreditCardDestination;
import com.expedia.creditcard.application.presentation.confirmidentity.CreditCardApplicationConfirmIdentityScreenKt;
import com.expedia.creditcard.application.presentation.form.CreditCardApplicationFormScreenKt;
import com.expedia.creditcard.application.presentation.prefill.CreditCardApplicationPrefillScreenKt;
import com.expedia.creditcard.utils.CreditCardTestTags;
import com.google.gson.C19427e;
import cu1.InterfaceC20688b;
import java.util.List;
import kotlin.C33721b0;
import kotlin.C33727e0;
import kotlin.C33743m0;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.GraphQLPairInput;
import md0.la0;
import md0.pa0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p338j7.C36209k;
import p658v0.C76975c;
import qt1.InterfaceC63068a;
import tp3.C73923a;

/* compiled from: CreditCardApplicationNavHost.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u001ai\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u000bH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aQ\u0010\u0016\u001a\u00020\r*\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001aA\u0010\u0018\u001a\u00020\r*\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001aW\u0010\u001a\u001a\u00020\r*\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001f\u001a\u00020\r*\u00020\u00002\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010\"\u001a\u00020\r*\u00020\u00002\u0006\u0010!\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Li7/b0;", "navHostController", "", "acquisitionId", CreditCardApplicationActivity.LANDING_URL, "Lmd0/pa0;", "cardType", "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "Lqt1/a;", "sessionTimeoutHandler", "Lkotlin/Function1;", "Lcu1/b;", "", "onNavigationEvent", "Lbu1/a;", "setApplicationData", "CreditCardApplicationNavHost", "(Li7/b0;Ljava/lang/String;Ljava/lang/String;Lmd0/pa0;Lmd0/la0;Lqt1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Li7/y;", "Landroidx/compose/ui/Modifier;", "modifier", CreditCardTestTags.applicationFormDestination, "(Li7/y;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/pa0;Lmd0/la0;Lkotlin/jvm/functions/Function1;Lqt1/a;)V", CreditCardTestTags.applicationConfirmIdentityDestination, "(Li7/y;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/pa0;Lkotlin/jvm/functions/Function1;)V", CreditCardTestTags.applicationPrefillDestination, "(Li7/y;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/la0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "Lmd0/df1;", "prefillInfo", "navigateToApplicationForm", "(Li7/b0;Ljava/util/List;)V", "phoneNumber", "navigateToConfirmYourIdentity", "(Li7/b0;Ljava/lang/String;)V", "credit-card_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CreditCardApplicationNavHostKt {
    public static final void CreditCardApplicationNavHost(@NotNull final C33721b0 navHostController, @NotNull final String acquisitionId, final String str, @NotNull final pa0 cardType, @NotNull final la0 sourcePage, @NotNull final InterfaceC63068a sessionTimeoutHandler, @NotNull final Function1<? super InterfaceC20688b, Unit> onNavigationEvent, @NotNull final Function1<? super CreditCardApplicationData, Unit> setApplicationData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(navHostController, "navHostController");
        Intrinsics.checkNotNullParameter(acquisitionId, "acquisitionId");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(sessionTimeoutHandler, "sessionTimeoutHandler");
        Intrinsics.checkNotNullParameter(onNavigationEvent, "onNavigationEvent");
        Intrinsics.checkNotNullParameter(setApplicationData, "setApplicationData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1721786973);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(navHostController) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(acquisitionId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(cardType) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(sourcePage) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sessionTimeoutHandler) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onNavigationEvent) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(setApplicationData) ? 8388608 : 4194304;
        }
        int i16 = i15;
        if ((4793491 & i16) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1721786973, i16, -1, "com.expedia.creditcard.application.presentation.CreditCardApplicationNavHost (CreditCardApplicationNavHost.kt:40)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, CreditCardTestTags.applicationNavHost);
            String route = CreditCardDestination.Prefill.INSTANCE.getRoute();
            interfaceC3048aMo12172C.mo12271u(-1398343163);
            boolean zMo12203Q = ((i16 & 896) == 256) | ((57344 & i16) == 16384) | ((3670016 & i16) == 1048576) | ((29360128 & i16) == 8388608) | ((i16 & 112) == 32) | ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(sessionTimeoutHandler);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final String str3 = str2;
                Function1 function1 = new Function1() { // from class: com.expedia.creditcard.application.presentation.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CreditCardApplicationNavHostKt.CreditCardApplicationNavHost$lambda$1$lambda$0(str3, sourcePage, onNavigationEvent, setApplicationData, acquisitionId, cardType, sessionTimeoutHandler, (C33756y) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C36209k.m108300b(navHostController, route, modifierM15206a, null, (Function1) objMo12199O, interfaceC3048a2, (i16 & 14) | 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.creditcard.application.presentation.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreditCardApplicationNavHostKt.CreditCardApplicationNavHost$lambda$2(navHostController, acquisitionId, str, cardType, sourcePage, sessionTimeoutHandler, onNavigationEvent, setApplicationData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardApplicationNavHost$lambda$1$lambda$0(String str, la0 la0Var, Function1 function1, Function1 function12, String str2, pa0 pa0Var, InterfaceC63068a interfaceC63068a, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        Modifier.Companion companion = Modifier.INSTANCE;
        applicationPrefillDestination(NavHost, C3519q2.m15206a(companion, CreditCardTestTags.applicationPrefillDestination), str, la0Var, function1, function12);
        applicationConfirmIdentityDestination(NavHost, C3519q2.m15206a(companion, CreditCardTestTags.applicationConfirmIdentityDestination), str2, pa0Var, function1);
        applicationFormDestination(NavHost, C3519q2.m15206a(companion, CreditCardTestTags.applicationFormDestination), str2, pa0Var, la0Var, function1, interfaceC63068a);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardApplicationNavHost$lambda$2(C33721b0 c33721b0, String str, String str2, pa0 pa0Var, la0 la0Var, InterfaceC63068a interfaceC63068a, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CreditCardApplicationNavHost(c33721b0, str, str2, pa0Var, la0Var, interfaceC63068a, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void applicationConfirmIdentityDestination(C33756y c33756y, final Modifier modifier, final String str, final pa0 pa0Var, final Function1<? super InterfaceC20688b, Unit> function1) {
        CreditCardDestination.ConfirmIdentity confirmIdentity = CreditCardDestination.ConfirmIdentity.INSTANCE;
        C36207i.m108290b(c33756y, confirmIdentity.getRoute(), confirmIdentity.arguments(), null, C76975c.m241306c(1564771561, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.creditcard.application.presentation.CreditCardApplicationNavHostKt.applicationConfirmIdentityDestination.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n navBackStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1564771561, i14, -1, "com.expedia.creditcard.application.presentation.applicationConfirmIdentityDestination.<anonymous> (CreditCardApplicationNavHost.kt:110)");
                }
                Bundle arguments = navBackStackEntry.getArguments();
                String string = arguments != null ? arguments.getString(CreditCardDestination.PHONE_NUMBER) : null;
                Intrinsics.m123812g(string);
                CreditCardApplicationConfirmIdentityScreenKt.CreditCardApplicationConfirmIdentityScreen(modifier, str, pa0Var, string, function1, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    public static /* synthetic */ void applicationConfirmIdentityDestination$default(C33756y c33756y, Modifier modifier, String str, pa0 pa0Var, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        applicationConfirmIdentityDestination(c33756y, modifier, str, pa0Var, function1);
    }

    private static final void applicationFormDestination(C33756y c33756y, final Modifier modifier, final String str, final pa0 pa0Var, final la0 la0Var, final Function1<? super InterfaceC20688b, Unit> function1, final InterfaceC63068a interfaceC63068a) {
        CreditCardDestination.ApplicationForm applicationForm = CreditCardDestination.ApplicationForm.INSTANCE;
        C36207i.m108290b(c33756y, applicationForm.getRoute(), applicationForm.arguments(), null, C76975c.m241306c(177803178, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.creditcard.application.presentation.CreditCardApplicationNavHostKt.applicationFormDestination.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n navBackStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                String string;
                Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(177803178, i14, -1, "com.expedia.creditcard.application.presentation.applicationFormDestination.<anonymous> (CreditCardApplicationNavHost.kt:83)");
                }
                Bundle arguments = navBackStackEntry.getArguments();
                List listM123527n = (arguments == null || (string = arguments.getString(CreditCardDestination.PREFILL_DATA)) == null) ? null : (List) new C19427e().m53907m(string, new C73923a<List<? extends GraphQLPairInput>>() { // from class: com.expedia.creditcard.application.presentation.CreditCardApplicationNavHostKt$applicationFormDestination$1$prefillData$1$type$1
                }.getType());
                if (listM123527n == null) {
                    listM123527n = C41063f.m123527n();
                }
                CreditCardApplicationFormScreenKt.CreditCardApplicationFormScreen(modifier, listM123527n, str, pa0Var, la0Var, function1, interfaceC63068a, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    public static /* synthetic */ void applicationFormDestination$default(C33756y c33756y, Modifier modifier, String str, pa0 pa0Var, la0 la0Var, Function1 function1, InterfaceC63068a interfaceC63068a, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        applicationFormDestination(c33756y, modifier, str, pa0Var, la0Var, function1, interfaceC63068a);
    }

    private static final void applicationPrefillDestination(C33756y c33756y, final Modifier modifier, final String str, final la0 la0Var, final Function1<? super InterfaceC20688b, Unit> function1, final Function1<? super CreditCardApplicationData, Unit> function12) {
        CreditCardDestination.Prefill prefill = CreditCardDestination.Prefill.INSTANCE;
        C36207i.m108290b(c33756y, prefill.getRoute(), prefill.arguments(), null, C76975c.m241306c(-1608380402, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.creditcard.application.presentation.CreditCardApplicationNavHostKt.applicationPrefillDestination.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1608380402, i14, -1, "com.expedia.creditcard.application.presentation.applicationPrefillDestination.<anonymous> (CreditCardApplicationNavHost.kt:133)");
                }
                CreditCardApplicationPrefillScreenKt.CreditCardApplicationPrefillScreen(modifier, str, la0Var, function1, function12, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    public static /* synthetic */ void applicationPrefillDestination$default(C33756y c33756y, Modifier modifier, String str, la0 la0Var, Function1 function1, Function1 function12, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        applicationPrefillDestination(c33756y, modifier, str, la0Var, function1, function12);
    }

    public static final void navigateToApplicationForm(@NotNull C33721b0 c33721b0, List<GraphQLPairInput> list) {
        Intrinsics.checkNotNullParameter(c33721b0, "<this>");
        c33721b0.m100279a0(CreditCardDestination.ApplicationForm.INSTANCE.navigationRoute(TuplesKt.m122991a(CreditCardDestination.PREFILL_DATA, list != null ? new C19427e().m53917x(list) : null)), new Function1() { // from class: com.expedia.creditcard.application.presentation.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardApplicationNavHostKt.navigateToApplicationForm$lambda$5((C33727e0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToApplicationForm$lambda$5(C33727e0 navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.m100085d(CreditCardDestination.Prefill.INSTANCE.getRoute(), new Function1() { // from class: com.expedia.creditcard.application.presentation.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardApplicationNavHostKt.navigateToApplicationForm$lambda$5$lambda$4((C33743m0) obj);
            }
        });
        navigate.m100086f(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToApplicationForm$lambda$5$lambda$4(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(true);
        return Unit.f159932a;
    }

    public static final void navigateToConfirmYourIdentity(@NotNull C33721b0 c33721b0, @NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(c33721b0, "<this>");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        c33721b0.m100279a0(CreditCardDestination.ConfirmIdentity.INSTANCE.navigationRoute(TuplesKt.m122991a(CreditCardDestination.PHONE_NUMBER, phoneNumber)), new Function1() { // from class: com.expedia.creditcard.application.presentation.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardApplicationNavHostKt.navigateToConfirmYourIdentity$lambda$7((C33727e0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToConfirmYourIdentity$lambda$7(C33727e0 navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.m100085d(CreditCardDestination.Prefill.INSTANCE.getRoute(), new Function1() { // from class: com.expedia.creditcard.application.presentation.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreditCardApplicationNavHostKt.navigateToConfirmYourIdentity$lambda$7$lambda$6((C33743m0) obj);
            }
        });
        navigate.m100086f(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToConfirmYourIdentity$lambda$7$lambda$6(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(true);
        return Unit.f159932a;
    }
}
