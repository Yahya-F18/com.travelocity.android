package com.expedia.communications.navigation;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.communications.navigation.InboxScreen;
import com.expedia.communications.p109vm.InboxViewModel;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.C83826s1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.OptionalContextInput;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p658v0.C76975c;
import p662v4.C77246a;
import ts1.C74120p;
import ur1.C76257d;
import ur1.CommunicationCenterAppContext;
import us1.C76426f;

/* compiled from: InboxNavigationScreens.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Li7/y;", "Lcom/expedia/communications/vm/InboxViewModel;", "viewModel", "", "home", "(Li7/y;Lcom/expedia/communications/vm/InboxViewModel;)V", "conversationsHome", "notificationsHome", "unknownScreen", "(Li7/y;)V", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InboxNavigationScreensKt {
    public static final void conversationsHome(@NotNull C33756y c33756y, @NotNull final InboxViewModel viewModel) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C36207i.m108290b(c33756y, InboxScreen.ConversationsHomeScreen.INSTANCE.getRoute(), null, null, C76975c.m241306c(1459035089, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.navigation.InboxNavigationScreensKt.conversationsHome.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1459035089, i14, -1, "com.expedia.communications.navigation.conversationsHome.<anonymous> (InboxNavigationScreens.kt:30)");
                }
                C76426f.m239448f(null, (CommunicationCenterAppContext) C77246a.m242495c(viewModel.getCommunicationCenterAppContext(), null, null, null, interfaceC3048a, 0, 7).getValue(), interfaceC3048a, CommunicationCenterAppContext.f309379c << 3, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    public static final void home(@NotNull C33756y c33756y, @NotNull final InboxViewModel viewModel) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C36207i.m108290b(c33756y, InboxScreen.HomeScreen.INSTANCE.getRoute(), null, null, C76975c.m241306c(1823710151, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.navigation.InboxNavigationScreensKt.home.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1823710151, i14, -1, "com.expedia.communications.navigation.home.<anonymous> (InboxNavigationScreens.kt:15)");
                }
                C74120p.m233675w(viewModel.getActionsClickProvider(), (CommunicationCenterAppContext) C77246a.m242495c(viewModel.getCommunicationCenterAppContext(), null, null, null, interfaceC3048a, 0, 7).getValue(), viewModel.getNotificationPermissionRequester(), (OptionalContextInput) C77246a.m242495c(viewModel.getOptionalContextInput(), null, null, null, interfaceC3048a, 0, 7).getValue(), interfaceC3048a, C76257d.f309377b | (CommunicationCenterAppContext.f309379c << 3));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    public static final void notificationsHome(@NotNull C33756y c33756y, @NotNull final InboxViewModel viewModel) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C36207i.m108290b(c33756y, InboxScreen.NotificationsHomeScreen.INSTANCE.getRoute(), null, null, C76975c.m241306c(812609081, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.navigation.InboxNavigationScreensKt.notificationsHome.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(812609081, i14, -1, "com.expedia.communications.navigation.notificationsHome.<anonymous> (InboxNavigationScreens.kt:42)");
                }
                CommunicationCenterAppContext communicationCenterAppContext = (CommunicationCenterAppContext) C77246a.m242495c(viewModel.getCommunicationCenterAppContext(), null, null, null, interfaceC3048a, 0, 7).getValue();
                C83826s1.m263945q(null, AbstractC46506w0.INSTANCE.m146518b((OptionalContextInput) C77246a.m242495c(viewModel.getOptionalContextInput(), null, null, null, interfaceC3048a, 0, 7).getValue()), false, viewModel.getActionsClickProvider(), viewModel.getNotificationPermissionRequester(), communicationCenterAppContext, false, communicationCenterAppContext.getShouldDisplayPushOptInReminder(), null, interfaceC3048a, (C76257d.f309377b << 9) | (CommunicationCenterAppContext.f309379c << 15), 325);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    public static final void unknownScreen(@NotNull C33756y c33756y) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        C36207i.m108290b(c33756y, InboxScreen.UnknownScreen.INSTANCE.getRoute(), null, null, ComposableSingletons$InboxNavigationScreensKt.INSTANCE.m279966getLambda1$communications_release(), 6, null);
    }
}
