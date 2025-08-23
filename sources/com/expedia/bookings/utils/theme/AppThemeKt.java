package com.expedia.bookings.utils.theme;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.ComponentActivity;
import com.expedia.android.design.C9671R;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import db3.C21575f;
import db3.C21585p;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C7553r;
import kotlin.C90444j;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p265g9.InterfaceC29139e;
import p658v0.C76975c;

/* compiled from: AppTheme.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u0001*\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u0006\u001a\u00020\u0001*\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lkotlin/Function0;", "", "content", "AppTheme", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/platform/ComposeView;", "setAppContent", "(Landroidx/compose/ui/platform/ComposeView;Lkotlin/jvm/functions/Function2;)V", "Landroidx/activity/ComponentActivity;", "Landroidx/compose/runtime/c;", LocalState.JSON_PROPERTY_PARENT, "(Landroidx/activity/ComponentActivity;Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AppThemeKt {
    public static final void AppTheme(@NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1815168274);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1815168274, i15, -1, "com.expedia.bookings.utils.theme.AppTheme (AppTheme.kt:16)");
            }
            C90444j.m228549a(C76975c.m241308e(1461139385, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.utils.theme.AppThemeKt.AppTheme.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1461139385, i16, -1, "com.expedia.bookings.utils.theme.AppTheme.<anonymous> (AppTheme.kt:18)");
                    }
                    int i17 = C9671R.color.app_primary;
                    int i18 = C18515R.color.accent__2;
                    final Function2<InterfaceC3048a, Integer, Unit> function2 = content;
                    C21575f.m63402a(i17, i18, C76975c.m241308e(2015609348, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.utils.theme.AppThemeKt.AppTheme.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i19) {
                            if ((i19 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(2015609348, i19, -1, "com.expedia.bookings.utils.theme.AppTheme.<anonymous>.<anonymous> (AppTheme.kt:19)");
                            }
                            AbstractC53500u1<InterfaceC29139e> abstractC53500u1M63429j = C21585p.m63429j();
                            C7553r c7553r = C7553r.f38873a;
                            Context applicationContext = ((Context) interfaceC3048a3.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            C53482q.m167585a(abstractC53500u1M63429j.m167645d(c7553r.m31536a(applicationContext)), function2, interfaceC3048a3, C53504v1.f214261i);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 384, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.utils.theme.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppThemeKt.AppTheme$lambda$0(content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppTheme$lambda$0(Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        AppTheme(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void setAppContent(@NotNull ComposeView composeView, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        composeView.setContent(C76975c.m241306c(-320693105, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.utils.theme.AppThemeKt.setAppContent.1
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
                    C3049b.m12472S(-320693105, i14, -1, "com.expedia.bookings.utils.theme.setAppContent.<anonymous> (AppTheme.kt:30)");
                }
                AppThemeKt.AppTheme(content, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    public static /* synthetic */ void setAppContent$default(ComponentActivity componentActivity, AbstractC3050c abstractC3050c, Function2 function2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC3050c = null;
        }
        setAppContent(componentActivity, abstractC3050c, function2);
    }

    public static final void setAppContent(@NotNull ComponentActivity componentActivity, AbstractC3050c abstractC3050c, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        C21021e.m61611a(componentActivity, abstractC3050c, C76975c.m241306c(-60639634, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.utils.theme.AppThemeKt.setAppContent.2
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
                    C3049b.m12472S(-60639634, i14, -1, "com.expedia.bookings.utils.theme.setAppContent.<anonymous> (AppTheme.kt:38)");
                }
                AppThemeKt.AppTheme(content, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
