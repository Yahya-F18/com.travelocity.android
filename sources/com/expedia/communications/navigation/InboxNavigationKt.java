package com.expedia.communications.navigation;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.communications.p109vm.InboxViewModel;
import kotlin.C33721b0;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: InboxNavigation.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Li7/b0;", "navController", "Lcom/expedia/communications/vm/InboxViewModel;", "mainViewModel", "", "InboxNavigation", "(Li7/b0;Lcom/expedia/communications/vm/InboxViewModel;Landroidx/compose/runtime/a;II)V", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class InboxNavigationKt {
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void InboxNavigation(final kotlin.C33721b0 r9, @org.jetbrains.annotations.NotNull final com.expedia.communications.p109vm.InboxViewModel r10, androidx.compose.runtime.InterfaceC3048a r11, final int r12, final int r13) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.navigation.InboxNavigationKt.InboxNavigation(i7.b0, com.expedia.communications.vm.InboxViewModel, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InboxNavigation$lambda$1$lambda$0(InboxViewModel inboxViewModel, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        InboxNavigationScreensKt.home(NavHost, inboxViewModel);
        InboxNavigationScreensKt.conversationsHome(NavHost, inboxViewModel);
        InboxNavigationScreensKt.notificationsHome(NavHost, inboxViewModel);
        InboxNavigationScreensKt.unknownScreen(NavHost);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InboxNavigation$lambda$2(C33721b0 c33721b0, InboxViewModel inboxViewModel, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        InboxNavigation(c33721b0, inboxViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
