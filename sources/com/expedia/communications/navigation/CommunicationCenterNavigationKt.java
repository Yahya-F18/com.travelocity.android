package com.expedia.communications.navigation;

import android.os.Bundle;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.notification.CommunicationCenterConversastionDetailKt;
import com.expedia.bookings.notification.model.ConversationTopBarUiState;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.Constants;
import com.expedia.communications.activity.ConversationGenericScreenUiState;
import com.expedia.communications.navigation.CommunicationCenterScreen;
import com.expedia.communications.p109vm.CommunicationCenterViewModel;
import com.expedia.communications.p109vm.ConversationDetailViewModel;
import com.expedia.communications.p109vm.DeeplinkConversationDetailViewModelImpl;
import com.expedia.communications.p109vm.NormalConversationDetailViewModelImpl;
import com.expedia.communications.util.GenericUtilKt;
import gs1.ConversationTopBarDto;
import kotlin.AbstractC33731g0;
import kotlin.C33721b0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.C41405k;
import ls1.C45138b;
import ls1.C45140d;
import ms1.MarkConversationAsSeenPayload;
import ms1.TabletAppShellConversationNavigationPayload;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p338j7.C36207i;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import px2.InterfaceC61538a;
import rz2.C66903q;
import ur1.CommunicationCenterAppContext;
import vj0.InterfaceC77835d;
import zr1.CommunicationCenterSharedData;
import zr1.InterfaceC88459f;

/* compiled from: CommunicationCenterNavigation.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u00ad\u0001\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u00122!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001aC\u0010#\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00042\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00160 H\u0002¢\u0006\u0004\b#\u0010$\u001aA\u0010-\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010\r\u001a\u00020\u0004H\u0001¢\u0006\u0004\b-\u0010.\u001a[\u00104\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00100\u001a\u00020/2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00102\u001a\u0002012\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00160\u0012H\u0003¢\u0006\u0004\b4\u00105\u001aG\u00106\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00100\u001a\u00020/2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0003¢\u0006\u0004\b6\u00107\u001aG\u00108\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00100\u001a\u00020/2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0003¢\u0006\u0004\b8\u00109\u001a\u0019\u0010:\u001a\u0004\u0018\u00010\n2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b:\u0010;\u001a\u001b\u0010<\u001a\u00020\u0016*\u00020\u00002\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b<\u0010=¨\u0006B²\u0006\u000e\u0010>\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\u0014\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0?8\nX\u008a\u0084\u0002"}, m122960d2 = {"Li7/b0;", "navController", "Lcom/expedia/communications/vm/CommunicationCenterViewModel;", "mainViewModel", "", "userLogged", "Lzr1/e;", "sharedData", "Lzr1/f;", "type", "", "conversationIdRequested", "isTabletAppShellSignalReady", "enableMPChatInbox", "Lcom/expedia/communications/vm/NormalConversationDetailViewModelImpl$Companion$Factory;", "normalConversationFactory", "Lcom/expedia/communications/vm/DeeplinkConversationDetailViewModelImpl$Companion$Factory;", "deeplinkConversationFactory", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "", "onVrboConversationNavigation", "onAppShellNavigation", "CommunicationCenterNavigation", "(Li7/b0;Lcom/expedia/communications/vm/CommunicationCenterViewModel;ZLzr1/e;Lzr1/f;Ljava/lang/String;ZZLcom/expedia/communications/vm/NormalConversationDetailViewModelImpl$Companion$Factory;Lcom/expedia/communications/vm/DeeplinkConversationDetailViewModelImpl$Companion$Factory;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lvj0/d;", "signalProvider", "executeDoubleColumnDeeplinkNavigation", "(Ljava/lang/String;ZLvj0/d;Lcom/expedia/communications/vm/CommunicationCenterViewModel;)V", "isExpandedView", "Lkotlin/Function2;", "Lcom/expedia/communications/navigation/DeeplinkNavigationType;", "onNavigation", "handleConversationIdFromDeeplink", "(Ljava/lang/String;Lcom/expedia/communications/vm/CommunicationCenterViewModel;ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lgs1/a;", "dto", "Lpx2/a;", "cds", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "actionHandler", "TabletConversationDetail", "(Landroidx/compose/ui/Modifier;Lgs1/a;Lcom/expedia/communications/vm/NormalConversationDetailViewModelImpl$Companion$Factory;Lpx2/a;Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;ZLandroidx/compose/runtime/a;I)V", "Li7/n;", "backStackEntry", "Lcom/expedia/communications/vm/ConversationDetailViewModel;", "conversationViewModel", "initCard", "ConversationDetail", "(Li7/b0;Li7/n;Lcom/expedia/communications/vm/CommunicationCenterViewModel;Lcom/expedia/communications/vm/ConversationDetailViewModel;Lpx2/a;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "ConversationDetailDestination", "(Li7/b0;Li7/n;Lcom/expedia/communications/vm/CommunicationCenterViewModel;Lcom/expedia/communications/vm/NormalConversationDetailViewModelImpl$Companion$Factory;Lpx2/a;ZZLandroidx/compose/runtime/a;I)V", "DeeplinkConversationDestination", "(Li7/b0;Li7/n;Lcom/expedia/communications/vm/CommunicationCenterViewModel;Lcom/expedia/communications/vm/DeeplinkConversationDetailViewModelImpl$Companion$Factory;Lpx2/a;ZZLandroidx/compose/runtime/a;I)V", "getInitialArgument", "(Li7/n;)Ljava/lang/String;", "navigateToConversationDetail", "(Li7/b0;Lgs1/a;)V", "conversationArgument", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/communications/activity/ConversationGenericScreenUiState;", "cardState", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CommunicationCenterNavigationKt {
    /* JADX WARN: Removed duplicated region for block: B:104:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CommunicationCenterNavigation(kotlin.C33721b0 r28, @org.jetbrains.annotations.NotNull final com.expedia.communications.p109vm.CommunicationCenterViewModel r29, final boolean r30, @org.jetbrains.annotations.NotNull final zr1.CommunicationCenterSharedData r31, zr1.InterfaceC88459f r32, java.lang.String r33, final boolean r34, boolean r35, @org.jetbrains.annotations.NotNull final com.expedia.communications.vm.NormalConversationDetailViewModelImpl.Companion.Factory r36, @org.jetbrains.annotations.NotNull final com.expedia.communications.vm.DeeplinkConversationDetailViewModelImpl.Companion.Factory r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 1027
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.navigation.CommunicationCenterNavigationKt.CommunicationCenterNavigation(i7.b0, com.expedia.communications.vm.CommunicationCenterViewModel, boolean, zr1.e, zr1.f, java.lang.String, boolean, boolean, com.expedia.communications.vm.NormalConversationDetailViewModelImpl$Companion$Factory, com.expedia.communications.vm.DeeplinkConversationDetailViewModelImpl$Companion$Factory, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommunicationCenterNavigation$lambda$3$lambda$2(final CommunicationCenterViewModel communicationCenterViewModel, InterfaceC88459f interfaceC88459f, Function1 function1, final C33721b0 c33721b0, CommunicationCenterSharedData communicationCenterSharedData, final NormalConversationDetailViewModelImpl.Companion.Factory factory, final InterfaceC61538a interfaceC61538a, final boolean z14, final boolean z15, final DeeplinkConversationDetailViewModelImpl.Companion.Factory factory2, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        C36207i.m108290b(NavHost, CommunicationCenterScreen.Home.INSTANCE.getRoute(), null, null, C76975c.m241306c(-616340476, true, new C14178x61ed1c0a(communicationCenterViewModel, interfaceC88459f, function1, c33721b0, communicationCenterSharedData, factory, interfaceC61538a, z14)), 6, null);
        C36207i.m108290b(NavHost, CommunicationCenterScreen.ConversationDetail.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a(CommunicationCenterScreenKt.CONVERSATION_DESTINATION_ARG, new Function1() { // from class: com.expedia.communications.navigation.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CommunicationCenterNavigationKt.CommunicationCenterNavigation$lambda$3$lambda$2$lambda$0((C33742m) obj);
            }
        })), null, C76975c.m241306c(850005485, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.navigation.CommunicationCenterNavigationKt$CommunicationCenterNavigation$1$1$3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(850005485, i14, -1, "com.expedia.communications.navigation.CommunicationCenterNavigation.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterNavigation.kt:119)");
                }
                CommunicationCenterNavigationKt.ConversationDetailDestination(c33721b0, backStackEntry, communicationCenterViewModel, factory, interfaceC61538a, z15, z14, interfaceC3048a, (i14 << 3) & 112);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
        C36207i.m108290b(NavHost, CommunicationCenterScreen.DeeplinkConversationDetail.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, new Function1() { // from class: com.expedia.communications.navigation.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CommunicationCenterNavigationKt.CommunicationCenterNavigation$lambda$3$lambda$2$lambda$1((C33742m) obj);
            }
        })), null, C76975c.m241306c(145145164, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.navigation.CommunicationCenterNavigationKt$CommunicationCenterNavigation$1$1$5
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(145145164, i14, -1, "com.expedia.communications.navigation.CommunicationCenterNavigation.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterNavigation.kt:139)");
                }
                CommunicationCenterNavigationKt.DeeplinkConversationDestination(c33721b0, backStackEntry, communicationCenterViewModel, factory2, interfaceC61538a, z15, z14, interfaceC3048a, (i14 << 3) & 112);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommunicationCenterNavigation$lambda$3$lambda$2$lambda$0(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommunicationCenterNavigation$lambda$3$lambda$2$lambda$1(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommunicationCenterNavigation$lambda$5(C33721b0 c33721b0, CommunicationCenterViewModel communicationCenterViewModel, boolean z14, CommunicationCenterSharedData communicationCenterSharedData, InterfaceC88459f interfaceC88459f, String str, boolean z15, boolean z16, NormalConversationDetailViewModelImpl.Companion.Factory factory, DeeplinkConversationDetailViewModelImpl.Companion.Factory factory2, Function1 function1, Function1 function12, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        CommunicationCenterNavigation(c33721b0, communicationCenterViewModel, z14, communicationCenterSharedData, interfaceC88459f, str, z15, z16, factory, factory2, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    private static final void ConversationDetail(final C33721b0 c33721b0, C33744n c33744n, final CommunicationCenterViewModel communicationCenterViewModel, final ConversationDetailViewModel conversationDetailViewModel, final InterfaceC61538a interfaceC61538a, final boolean z14, final boolean z15, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C33744n c33744n2;
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-576540932);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c33721b0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            c33744n2 = c33744n;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c33744n2) ? 32 : 16;
        } else {
            c33744n2 = c33744n;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(communicationCenterViewModel) : interfaceC3048aMo12172C.mo12203Q(communicationCenterViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(conversationDetailViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC61538a) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-576540932, i15, -1, "com.expedia.communications.navigation.ConversationDetail (CommunicationCenterNavigation.kt:269)");
            }
            interfaceC3048aMo12172C.mo12271u(732704029);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c33721b0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new CommunicationCenterNavigationKt$ConversationDetail$1$1(c33721b0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 1);
            if (!z14) {
                c33721b0.m100281d0();
            }
            interfaceC3048aMo12172C.mo12271u(732707788);
            boolean z16 = (i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(communicationCenterViewModel));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.communications.navigation.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CommunicationCenterNavigationKt.ConversationDetail$lambda$16$lambda$15(communicationCenterViewModel, (AbstractC4126q.a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            GenericUtilKt.OnLifecycleEvent((Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(732713167);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(getInitialArgument(c33744n2), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            String strConversationDetail$lambda$18 = ConversationDetail$lambda$18(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(732716463);
            if (strConversationDetail$lambda$18 == null) {
                i17 = 0;
                i16 = 29360128;
            } else {
                i16 = 29360128;
                interfaceC3048aMo12172C.mo12271u(1654619559);
                boolean zMo12268t = ((i15 & 29360128) == 8388608) | interfaceC3048aMo12172C.mo12268t(strConversationDetail$lambda$18);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new CommunicationCenterNavigationKt$ConversationDetail$3$1$1(function1, strConversationDetail$lambda$18, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                i17 = 0;
                C90423g0.m167427g(strConversationDetail$lambda$18, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i15;
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(conversationDetailViewModel.getUiState(), null, interfaceC3048aMo12172C, i17, 1);
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            EGResult<ConversationGenericScreenUiState> eGResultConversationDetail$lambda$21 = ConversationDetail$lambda$21(interfaceC53426d3M167615b);
            if (eGResultConversationDetail$lambda$21 instanceof EGResult.Loading) {
                interfaceC3048aMo12172C.mo12271u(732724601);
                GenericUtilKt.GenericLoadingState(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (eGResultConversationDetail$lambda$21 instanceof EGResult.Error) {
                interfaceC3048aMo12172C.mo12271u(732726524);
                CommunicationCenterAppContext value = communicationCenterViewModel.getCommunicationCenterAppContext().getValue();
                interfaceC3048aMo12172C.mo12271u(732730781);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c33721b0);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new CommunicationCenterNavigationKt$ConversationDetail$4$1(c33721b0);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                Function0 function0 = (Function0) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(732732615);
                boolean z17 = (i18 & i16) == 8388608;
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (z17 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: com.expedia.communications.navigation.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CommunicationCenterNavigationKt.ConversationDetail$lambda$25$lambda$24(function1, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                CommunicationCenterConversastionDetailKt.CommunicationCenterConversationErrorScreen(null, value, function0, (Function0) objMo12199O6, false, interfaceC3048aMo12172C, (CommunicationCenterAppContext.f309379c << 3) | 24576, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(eGResultConversationDetail$lambda$21 instanceof EGResult.Success)) {
                    interfaceC3048aMo12172C.mo12271u(732724102);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1240039104);
                ConversationGenericScreenUiState data = ConversationDetail$lambda$21(interfaceC53426d3M167615b).getData();
                ConversationTopBarUiState topBarUiState = data != null ? data.getTopBarUiState() : null;
                CommunicationCenterConversationActionHandler conversationDetailActionHandlerImpl = communicationCenterViewModel.getConversationDetailActionHandlerImpl();
                interfaceC3048aMo12172C.mo12271u(732742690);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c33721b0);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function0() { // from class: com.expedia.communications.navigation.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CommunicationCenterNavigationKt.ConversationDetail$lambda$27$lambda$26(c33721b0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                Function0 function02 = (Function0) objMo12199O7;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(732748886);
                boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(conversationDetailViewModel) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q4 || objMo12199O8 == companion.m12453a()) {
                    objMo12199O8 = new Function0() { // from class: com.expedia.communications.navigation.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CommunicationCenterNavigationKt.ConversationDetail$lambda$30$lambda$29(conversationDetailViewModel, interfaceC77835d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O8);
                }
                interfaceC3048aMo12172C.mo12262r();
                CommunicationCenterConversastionDetailKt.CommunicationCenterConversationComponentDetail(null, topBarUiState, interfaceC61538a, conversationDetailActionHandlerImpl, false, z15, false, function02, (Function0) objMo12199O8, interfaceC3048aMo12172C, (ConversationTopBarUiState.$stable << 3) | ((i18 >> 6) & 896) | (458752 & (i18 >> 3)), 81);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C33744n c33744n3 = c33744n2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.communications.navigation.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommunicationCenterNavigationKt.ConversationDetail$lambda$31(c33721b0, c33744n3, communicationCenterViewModel, conversationDetailViewModel, interfaceC61538a, z14, z15, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationDetail$lambda$16$lambda$15(CommunicationCenterViewModel communicationCenterViewModel, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_RESUME) {
            communicationCenterViewModel.refreshUserAuthenticationStatus();
        }
        return Unit.f159932a;
    }

    private static final String ConversationDetail$lambda$18(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    private static final EGResult<ConversationGenericScreenUiState> ConversationDetail$lambda$21(InterfaceC53426d3<? extends EGResult<ConversationGenericScreenUiState>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationDetail$lambda$25$lambda$24(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        String strConversationDetail$lambda$18 = ConversationDetail$lambda$18(interfaceC53449i1);
        if (strConversationDetail$lambda$18 != null) {
            function1.invoke(strConversationDetail$lambda$18);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationDetail$lambda$27$lambda$26(C33721b0 c33721b0) {
        c33721b0.m100281d0();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationDetail$lambda$30$lambda$29(ConversationDetailViewModel conversationDetailViewModel, final InterfaceC77835d interfaceC77835d) {
        conversationDetailViewModel.markAsSeen(new Function1() { // from class: com.expedia.communications.navigation.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CommunicationCenterNavigationKt.ConversationDetail$lambda$30$lambda$29$lambda$28(interfaceC77835d, (String) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationDetail$lambda$30$lambda$29$lambda$28(InterfaceC77835d interfaceC77835d, String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        interfaceC77835d.publish(new C45138b(new MarkConversationAsSeenPayload(cardId)));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationDetail$lambda$31(C33721b0 c33721b0, C33744n c33744n, CommunicationCenterViewModel communicationCenterViewModel, ConversationDetailViewModel conversationDetailViewModel, InterfaceC61538a interfaceC61538a, boolean z14, boolean z15, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ConversationDetail(c33721b0, c33744n, communicationCenterViewModel, conversationDetailViewModel, interfaceC61538a, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConversationDetailDestination(final C33721b0 c33721b0, final C33744n c33744n, final CommunicationCenterViewModel communicationCenterViewModel, final NormalConversationDetailViewModelImpl.Companion.Factory factory, final InterfaceC61538a interfaceC61538a, final boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        C33721b0 c33721b02;
        int i15;
        C33744n c33744n2;
        InterfaceC61538a interfaceC61538a2;
        boolean z16;
        boolean z17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2134261913);
        if ((i14 & 6) == 0) {
            c33721b02 = c33721b0;
            i15 = (interfaceC3048aMo12172C.mo12203Q(c33721b02) ? 4 : 2) | i14;
        } else {
            c33721b02 = c33721b0;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            c33744n2 = c33744n;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c33744n2) ? 32 : 16;
        } else {
            c33744n2 = c33744n;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(communicationCenterViewModel) : interfaceC3048aMo12172C.mo12203Q(communicationCenterViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(factory) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            interfaceC61538a2 = interfaceC61538a;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC61538a2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            interfaceC61538a2 = interfaceC61538a;
        }
        if ((196608 & i14) == 0) {
            z16 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 131072 : 65536;
        } else {
            z16 = z14;
        }
        if ((1572864 & i14) == 0) {
            z17 = z15;
            i15 |= interfaceC3048aMo12172C.mo12274v(z17) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            z17 = z15;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2134261913, i15, -1, "com.expedia.communications.navigation.ConversationDetailDestination (CommunicationCenterNavigation.kt:336)");
            }
            int i16 = (i15 >> 3) & 896;
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(NormalConversationDetailViewModelImpl.class), interfaceC4101i1M258235a, null, factory, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, (i16 << 3) & 7168, 0);
            interfaceC3048aMo12172C.mo12221Z();
            NormalConversationDetailViewModelImpl normalConversationDetailViewModelImpl = (NormalConversationDetailViewModelImpl) abstractC4086d1M258242e;
            interfaceC3048aMo12172C.mo12271u(2073995339);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(normalConversationDetailViewModelImpl);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C14184xd23729b8(normalConversationDetailViewModelImpl);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            ConversationDetail(c33721b02, c33744n2, communicationCenterViewModel, normalConversationDetailViewModelImpl, interfaceC61538a2, z16, z17, (Function1) ((KFunction) objMo12199O), interfaceC3048aMo12172C, 4187134 & i15);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.communications.navigation.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommunicationCenterNavigationKt.ConversationDetailDestination$lambda$33(c33721b0, c33744n, communicationCenterViewModel, factory, interfaceC61538a, z14, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationDetailDestination$lambda$33(C33721b0 c33721b0, C33744n c33744n, CommunicationCenterViewModel communicationCenterViewModel, NormalConversationDetailViewModelImpl.Companion.Factory factory, InterfaceC61538a interfaceC61538a, boolean z14, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ConversationDetailDestination(c33721b0, c33744n, communicationCenterViewModel, factory, interfaceC61538a, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeeplinkConversationDestination(final C33721b0 c33721b0, final C33744n c33744n, final CommunicationCenterViewModel communicationCenterViewModel, final DeeplinkConversationDetailViewModelImpl.Companion.Factory factory, final InterfaceC61538a interfaceC61538a, final boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        C33721b0 c33721b02;
        int i15;
        C33744n c33744n2;
        InterfaceC61538a interfaceC61538a2;
        boolean z16;
        boolean z17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1770678546);
        if ((i14 & 6) == 0) {
            c33721b02 = c33721b0;
            i15 = (interfaceC3048aMo12172C.mo12203Q(c33721b02) ? 4 : 2) | i14;
        } else {
            c33721b02 = c33721b0;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            c33744n2 = c33744n;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c33744n2) ? 32 : 16;
        } else {
            c33744n2 = c33744n;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(communicationCenterViewModel) : interfaceC3048aMo12172C.mo12203Q(communicationCenterViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(factory) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            interfaceC61538a2 = interfaceC61538a;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC61538a2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            interfaceC61538a2 = interfaceC61538a;
        }
        if ((196608 & i14) == 0) {
            z16 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 131072 : 65536;
        } else {
            z16 = z14;
        }
        if ((1572864 & i14) == 0) {
            z17 = z15;
            i15 |= interfaceC3048aMo12172C.mo12274v(z17) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            z17 = z15;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1770678546, i15, -1, "com.expedia.communications.navigation.DeeplinkConversationDestination (CommunicationCenterNavigation.kt:363)");
            }
            int i16 = (i15 >> 3) & 896;
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(DeeplinkConversationDetailViewModelImpl.class), interfaceC4101i1M258235a, null, factory, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, (i16 << 3) & 7168, 0);
            interfaceC3048aMo12172C.mo12221Z();
            DeeplinkConversationDetailViewModelImpl deeplinkConversationDetailViewModelImpl = (DeeplinkConversationDetailViewModelImpl) abstractC4086d1M258242e;
            interfaceC3048aMo12172C.mo12271u(-724385123);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(deeplinkConversationDetailViewModelImpl);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C14185x8b1c043(deeplinkConversationDetailViewModelImpl);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            ConversationDetail(c33721b02, c33744n2, communicationCenterViewModel, deeplinkConversationDetailViewModelImpl, interfaceC61538a2, z16, z17, (Function1) ((KFunction) objMo12199O), interfaceC3048aMo12172C, 4187134 & i15);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.communications.navigation.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommunicationCenterNavigationKt.DeeplinkConversationDestination$lambda$35(c33721b0, c33744n, communicationCenterViewModel, factory, interfaceC61538a, z14, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeeplinkConversationDestination$lambda$35(C33721b0 c33721b0, C33744n c33744n, CommunicationCenterViewModel communicationCenterViewModel, DeeplinkConversationDetailViewModelImpl.Companion.Factory factory, InterfaceC61538a interfaceC61538a, boolean z14, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        DeeplinkConversationDestination(c33721b0, c33744n, communicationCenterViewModel, factory, interfaceC61538a, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void TabletConversationDetail(@NotNull final Modifier modifier, final ConversationTopBarDto conversationTopBarDto, @NotNull final NormalConversationDetailViewModelImpl.Companion.Factory normalConversationFactory, @NotNull final InterfaceC61538a cds, @NotNull final CommunicationCenterConversationActionHandler actionHandler, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(normalConversationFactory, "normalConversationFactory");
        Intrinsics.checkNotNullParameter(cds, "cds");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(281079796);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(conversationTopBarDto) : interfaceC3048aMo12172C.mo12203Q(conversationTopBarDto) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(normalConversationFactory) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cds) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(281079796, i16, -1, "com.expedia.communications.navigation.TabletConversationDetail (CommunicationCenterNavigation.kt:224)");
            }
            if (conversationTopBarDto == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                int i17 = i16 & 896;
                interfaceC3048aMo12172C.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(NormalConversationDetailViewModelImpl.class), interfaceC4101i1M258235a, null, normalConversationFactory, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, (i17 << 3) & 7168, 0);
                interfaceC3048aMo12172C.mo12221Z();
                final NormalConversationDetailViewModelImpl normalConversationDetailViewModelImpl = (NormalConversationDetailViewModelImpl) abstractC4086d1M258242e;
                interfaceC3048aMo12172C.mo12271u(380812270);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(normalConversationDetailViewModelImpl) | interfaceC3048aMo12172C.mo12203Q(conversationTopBarDto);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new CommunicationCenterNavigationKt$TabletConversationDetail$1$1$1(normalConversationDetailViewModelImpl, conversationTopBarDto, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i18 = i16 >> 3;
                C90423g0.m167427g(conversationTopBarDto, (Function2) objMo12199O, interfaceC3048aMo12172C, ConversationTopBarDto.f114447j | (i18 & 14));
                final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
                ConversationTopBarUiState conversationTopBarUiState = new ConversationTopBarUiState(conversationTopBarDto);
                interfaceC3048aMo12172C.mo12271u(380823147);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.communications.navigation.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.f159932a;
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(380828923);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(normalConversationDetailViewModelImpl) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.communications.navigation.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CommunicationCenterNavigationKt.TabletConversationDetail$lambda$12$lambda$11$lambda$10(normalConversationDetailViewModelImpl, interfaceC77835d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                CommunicationCenterConversastionDetailKt.CommunicationCenterConversationComponentDetail(modifier, conversationTopBarUiState, cds, actionHandler, true, z14, false, function0, (Function0) objMo12199O3, interfaceC3048a2, 12607488 | (i16 & 14) | (ConversationTopBarUiState.$stable << 3) | (i18 & 896) | (i18 & 7168) | (458752 & i16), 64);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.communications.navigation.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommunicationCenterNavigationKt.TabletConversationDetail$lambda$13(modifier, conversationTopBarDto, normalConversationFactory, cds, actionHandler, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabletConversationDetail$lambda$12$lambda$11$lambda$10(NormalConversationDetailViewModelImpl normalConversationDetailViewModelImpl, final InterfaceC77835d interfaceC77835d) {
        normalConversationDetailViewModelImpl.markAsSeen(new Function1() { // from class: com.expedia.communications.navigation.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CommunicationCenterNavigationKt.TabletConversationDetail$lambda$12$lambda$11$lambda$10$lambda$9(interfaceC77835d, (String) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabletConversationDetail$lambda$12$lambda$11$lambda$10$lambda$9(InterfaceC77835d interfaceC77835d, String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        interfaceC77835d.publish(new C45138b(new MarkConversationAsSeenPayload(cardId)));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabletConversationDetail$lambda$13(Modifier modifier, ConversationTopBarDto conversationTopBarDto, NormalConversationDetailViewModelImpl.Companion.Factory factory, InterfaceC61538a interfaceC61538a, CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TabletConversationDetail(modifier, conversationTopBarDto, factory, interfaceC61538a, communicationCenterConversationActionHandler, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeDoubleColumnDeeplinkNavigation(String str, boolean z14, InterfaceC77835d interfaceC77835d, CommunicationCenterViewModel communicationCenterViewModel) {
        if (z14) {
            interfaceC77835d.publish(new C45140d(new TabletAppShellConversationNavigationPayload(str)));
            communicationCenterViewModel.clearConversationId();
        }
    }

    private static final String getInitialArgument(C33744n c33744n) {
        Bundle arguments = c33744n.getArguments();
        String string = arguments != null ? arguments.getString(CommunicationCenterScreenKt.CONVERSATION_DESTINATION_ARG) : null;
        Bundle arguments2 = c33744n.getArguments();
        String string2 = arguments2 != null ? arguments2.getString(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG) : null;
        if (string != null && string.length() > 0) {
            return string;
        }
        if (string2 == null || string2.length() <= 0) {
            return null;
        }
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleConversationIdFromDeeplink(String str, CommunicationCenterViewModel communicationCenterViewModel, boolean z14, Function2<? super String, ? super DeeplinkNavigationType, Unit> function2) {
        DeeplinkNavigationType deeplinkNavigationType;
        if (str != null) {
            boolean z15 = true;
            if (communicationCenterViewModel.shouldOpenVrboConversationDetail()) {
                deeplinkNavigationType = DeeplinkNavigationType.VRBO;
            } else if (z14) {
                deeplinkNavigationType = DeeplinkNavigationType.APP_SHELL_DOUBLE_COLUMN;
                z15 = false;
            } else {
                deeplinkNavigationType = DeeplinkNavigationType.APP_SHELL_NORMAL;
            }
            function2.invoke(str, deeplinkNavigationType);
            if (z15) {
                communicationCenterViewModel.clearConversationId();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateToConversationDetail(C33721b0 c33721b0, ConversationTopBarDto conversationTopBarDto) {
        C33747p.m100233b0(c33721b0, C41405k.m130407J(CommunicationCenterScreen.ConversationDetail.INSTANCE.getRoute(), "{transferJson}", GenericUtilKt.toJSON(conversationTopBarDto), false, 4, null), null, null, 6, null);
    }
}
