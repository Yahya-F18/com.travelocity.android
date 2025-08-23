package com.expedia.destination.travelguide;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2744g3;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.WishlistToast;
import p183dn.WishlistToastButton;
import sb3.AbstractC68185j;
import tz2.InterfaceC74590v;

/* compiled from: WishlistMutationToast.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a]\u0010\r\u001a\u00020\b2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aC\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ln0/i1;", "Ldn/g9;", "toastData", "Lke/l;", "toastImpression", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "retryAction", "", "loadingState", "onClick", "DisplayWishlistToast", "(Ln0/i1;Lke/l;Ltz2/v;Lkotlin/jvm/functions/Function0;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/h3;", "snackbarHostState", "ShowToast", "(Ldn/g9;Ltz2/v;Lke/l;Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "MutationToast", "(Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "WishlistLoadingSpinner", "(Landroidx/compose/runtime/a;I)V", "destination_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class WishlistMutationToastKt {
    public static final void DisplayWishlistToast(@NotNull final InterfaceC53449i1<WishlistToast> toastData, final ClientSideAnalytics clientSideAnalytics, @NotNull final InterfaceC74590v tracking, final Function0<Unit> function0, @NotNull final InterfaceC53449i1<Boolean> loadingState, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ClientSideAnalytics clientSideAnalytics2;
        int i16;
        WishlistToast.Button button;
        WishlistToastButton wishlistToastButton;
        WishlistToastButton.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        Intrinsics.checkNotNullParameter(toastData, "toastData");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(312960487);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(toastData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            clientSideAnalytics2 = clientSideAnalytics;
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics2) ? 32 : 16;
        } else {
            clientSideAnalytics2 = clientSideAnalytics;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(loadingState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(312960487, i15, -1, "com.expedia.destination.travelguide.DisplayWishlistToast (WishlistMutationToast.kt:33)");
            }
            interfaceC3048aMo12172C.mo12271u(-1395561549);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            WishlistToast value = toastData.getValue();
            final String value2 = (value == null || (button = value.getButton()) == null || (wishlistToastButton = button.getWishlistToastButton()) == null || (action = wishlistToastButton.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            MutationToast(c2749h3, interfaceC3048aMo12172C, 6);
            WishlistToast value3 = toastData.getValue();
            interfaceC3048aMo12172C.mo12271u(-1007626027);
            if (value3 == null) {
                i16 = 0;
            } else {
                interfaceC3048aMo12172C.mo12271u(-528155910);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(value2) | ((458752 & i15) == 131072) | ((i15 & 7168) == 2048);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.destination.travelguide.g0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WishlistMutationToastKt.DisplayWishlistToast$lambda$4$lambda$3$lambda$2$lambda$1(value2, onClick, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = 0;
                ShowToast(value3, tracking, clientSideAnalytics2, c2749h3, (Function0) objMo12199O2, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | 3072 | ((i15 << 3) & 896), 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1007611686);
            if (loadingState.getValue().booleanValue()) {
                WishlistLoadingSpinner(interfaceC3048aMo12172C, i16);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.destination.travelguide.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WishlistMutationToastKt.DisplayWishlistToast$lambda$5(toastData, clientSideAnalytics, tracking, function0, loadingState, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayWishlistToast$lambda$4$lambda$3$lambda$2$lambda$1(String str, Function0 function0, Function0 function02) {
        if (str != null) {
            function0.invoke();
        } else if (function02 != null) {
            function02.invoke();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayWishlistToast$lambda$5(InterfaceC53449i1 interfaceC53449i1, ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, Function0 function0, InterfaceC53449i1 interfaceC53449i12, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        DisplayWishlistToast(interfaceC53449i1, clientSideAnalytics, interfaceC74590v, function0, interfaceC53449i12, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void MutationToast(@NotNull C2749h3 snackbarHostState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C2749h3 c2749h3;
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1957039252);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(snackbarHostState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2749h3 = snackbarHostState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1957039252, i15, -1, "com.expedia.destination.travelguide.MutationToast (WishlistMutationToast.kt:91)");
            }
            c2749h3 = snackbarHostState;
            C2744g3.m10834b(c2749h3, null, ComposableSingletons$WishlistMutationToastKt.INSTANCE.m279970getLambda1$destination_release(), interfaceC3048aMo12172C, (i15 & 14) | 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.destination.travelguide.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WishlistMutationToastKt.MutationToast$lambda$8(c2749h3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MutationToast$lambda$8(C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MutationToast(c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void ShowToast(final p183dn.WishlistToast r12, final tz2.InterfaceC74590v r13, final ke.ClientSideAnalytics r14, final androidx.compose.material.C2749h3 r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.travelguide.WishlistMutationToastKt.ShowToast(dn.g9, tz2.v, ke.l, androidx.compose.material.h3, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowToast$lambda$7(WishlistToast wishlistToast, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, C2749h3 c2749h3, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ShowToast(wishlistToast, interfaceC74590v, clientSideAnalytics, c2749h3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final void WishlistLoadingSpinner(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(984683104);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(984683104, i14, -1, "com.expedia.destination.travelguide.WishlistLoadingSpinner (WishlistMutationToast.kt:102)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C18422e0.m45866b(AbstractC68185j.b.f272771i, C2024l.f10204a.mo7508d(companion, companion2.m12802e()), null, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.destination.travelguide.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WishlistMutationToastKt.WishlistLoadingSpinner$lambda$10(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WishlistLoadingSpinner$lambda$10(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        WishlistLoadingSpinner(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
