package com.expedia.bookings.notification;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.notification.CommunicationCenterConversastionDetailKt;
import com.expedia.bookings.notification.model.ConversationTopBarUiState;
import com.expedia.bookings.notification.util.CommunicationCenterConversationAction;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C32920j0;
import kotlin.C32933w;
import kotlin.C53512x1;
import kotlin.C83826s1;
import kotlin.C90412q;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ConversationContextInput;
import md0.d50;
import md0.g50;
import md0.o20;
import mx2.C53336e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import px2.InterfaceC61538a;
import qs1.AbstractC62997f;
import qs1.InterfaceC63011t;
import qs1.SupplierViewDetailsModel;
import ur1.CommunicationCenterAppContext;
import vx2.AbstractC78518i0;
import vx2.C78531p;
import vx2.ChatOptions;

/* compiled from: CommunicationCenterConversastionDetail.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001am\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aE\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aA\u0010\u001c\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a=\u0010$\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r0!H\u0003¢\u0006\u0004\b$\u0010%\u001a9\u0010(\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010&¢\u0006\u0004\b,\u0010-¨\u0006/²\u0006\u0010\u0010.\u001a\u0004\u0018\u00010\u001a8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/bookings/notification/model/ConversationTopBarUiState;", "uiState", "Lpx2/a;", "conversationDataSource", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "actionHandler", "", "isOnAppShellLandscapeMode", "enableMPChatInbox", "isFullTakeover", "Lkotlin/Function0;", "", "onBackClick", "onMarkAsSeen", "CommunicationCenterConversationComponentDetail", "(Landroidx/compose/ui/Modifier;Lcom/expedia/bookings/notification/model/ConversationTopBarUiState;Lpx2/a;Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lur1/e;", "appContext", "onClose", "tryAgainAction", "CommunicationCenterConversationErrorScreen", "(Landroidx/compose/ui/Modifier;Lur1/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "Lqs1/f;", "model", "Landroidx/compose/foundation/lazy/LazyListState;", "listState", "CommunicationCenterConversationToolbar", "(Lqs1/f;Lkotlin/jvm/functions/Function0;Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;Landroidx/compose/foundation/lazy/LazyListState;ZLandroidx/compose/runtime/a;I)V", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "participantId", "Lkotlin/Function1;", "Lvx2/p;", "onChatWindowStates", "ChatUsingCommunicationCentre", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmd0/o20;", "conversationType", "ChatUsingInboxEntry", "(Lpx2/a;Ljava/lang/String;Ljava/lang/String;Lmd0/o20;ZLandroidx/compose/runtime/a;I)V", "value", "Lmd0/g50;", "getConversationTypeEnum", "(Lmd0/o20;)Lmd0/g50;", "changingState", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CommunicationCenterConversastionDetailKt {

    /* compiled from: CommunicationCenterConversastionDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.notification.CommunicationCenterConversastionDetailKt$CommunicationCenterConversationComponentDetail$3 */
    public static final class C120333 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC53449i1<LazyListState> $changingState$delegate;
        final /* synthetic */ InterfaceC61538a $conversationDataSource;
        final /* synthetic */ boolean $enableMPChatInbox;
        final /* synthetic */ boolean $isOnAppShellLandscapeMode;
        final /* synthetic */ ConversationTopBarUiState $uiState;

        public C120333(boolean z14, InterfaceC61538a interfaceC61538a, ConversationTopBarUiState conversationTopBarUiState, boolean z15, InterfaceC53449i1<LazyListState> interfaceC53449i1) {
            this.$enableMPChatInbox = z14;
            this.$conversationDataSource = interfaceC61538a;
            this.$uiState = conversationTopBarUiState;
            this.$isOnAppShellLandscapeMode = z15;
            this.$changingState$delegate = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1, C78531p it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.m246554l().getValue() != null) {
                CommunicationCenterConversastionDetailKt.CommunicationCenterConversationComponentDetail$lambda$3(interfaceC53449i1, it.m246554l().getValue());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            String str;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1713009269, i14, -1, "com.expedia.bookings.notification.CommunicationCenterConversationComponentDetail.<anonymous> (CommunicationCenterConversastionDetail.kt:69)");
            }
            if (this.$enableMPChatInbox) {
                interfaceC3048a.mo12271u(-283083089);
                InterfaceC61538a interfaceC61538a = this.$conversationDataSource;
                ConversationTopBarUiState conversationTopBarUiState = this.$uiState;
                String cardId = conversationTopBarUiState != null ? conversationTopBarUiState.getCardId() : null;
                if (cardId == null) {
                    cardId = "";
                }
                ConversationTopBarUiState conversationTopBarUiState2 = this.$uiState;
                String participantId = conversationTopBarUiState2 != null ? conversationTopBarUiState2.getParticipantId() : null;
                str = participantId != null ? participantId : "";
                ConversationTopBarUiState conversationTopBarUiState3 = this.$uiState;
                CommunicationCenterConversastionDetailKt.ChatUsingInboxEntry(interfaceC61538a, cardId, str, conversationTopBarUiState3 != null ? conversationTopBarUiState3.getConversationType() : null, this.$isOnAppShellLandscapeMode, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-282695651);
                ConversationTopBarUiState conversationTopBarUiState4 = this.$uiState;
                String cardId2 = conversationTopBarUiState4 != null ? conversationTopBarUiState4.getCardId() : null;
                if (cardId2 == null) {
                    cardId2 = "";
                }
                ConversationTopBarUiState conversationTopBarUiState5 = this.$uiState;
                String participantId2 = conversationTopBarUiState5 != null ? conversationTopBarUiState5.getParticipantId() : null;
                str = participantId2 != null ? participantId2 : "";
                boolean z14 = this.$isOnAppShellLandscapeMode;
                interfaceC3048a.mo12271u(-424752617);
                final InterfaceC53449i1<LazyListState> interfaceC53449i1 = this.$changingState$delegate;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.bookings.notification.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CommunicationCenterConversastionDetailKt.C120333.invoke$lambda$1$lambda$0(interfaceC53449i1, (C78531p) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                CommunicationCenterConversastionDetailKt.ChatUsingCommunicationCentre(cardId2, str, z14, (Function1) objMo12199O, interfaceC3048a, 3072, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CommunicationCenterConversastionDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[o20.values().length];
            try {
                iArr[o20.f196770g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o20.f196771h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ChatUsingCommunicationCentre(final java.lang.String r22, final java.lang.String r23, final boolean r24, kotlin.jvm.functions.Function1<? super vx2.C78531p, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.notification.CommunicationCenterConversastionDetailKt.ChatUsingCommunicationCentre(java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatUsingCommunicationCentre$lambda$12$lambda$11(C78531p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatUsingCommunicationCentre$lambda$14$lambda$13(AbstractC78518i0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatUsingCommunicationCentre$lambda$15(String str, String str2, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ChatUsingCommunicationCentre(str, str2, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatUsingInboxEntry(final InterfaceC61538a interfaceC61538a, final String str, final String str2, o20 o20Var, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC61538a interfaceC61538a2;
        int i15;
        o20 o20Var2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(137789184);
        if ((i14 & 6) == 0) {
            interfaceC61538a2 = interfaceC61538a;
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC61538a2) ? 4 : 2) | i14;
        } else {
            interfaceC61538a2 = interfaceC61538a;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            o20Var2 = o20Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(o20Var2) ? 2048 : 1024;
        } else {
            o20Var2 = o20Var;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(137789184, i15, -1, "com.expedia.bookings.notification.ChatUsingInboxEntry (CommunicationCenterConversastionDetail.kt:192)");
            }
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            ChatOptions chatOptions = new ChatOptions(new ConversationContextInput(null, null, companion.m146518b(str), companion.m146518b(getConversationTypeEnum(o20Var2)), companion.m146518b(str2), null, null, 99, null), d50.f189637i, false, null, null, null, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(-1648068220);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.notification.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CommunicationCenterConversastionDetailKt.ChatUsingInboxEntry$lambda$17$lambda$16((AbstractC78518i0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C53336e.m167163e(chatOptions, interfaceC61538a2, z14, (Function1) objMo12199O, interfaceC3048aMo12172C, ChatOptions.f321670h | 3072 | ((i15 << 3) & 112) | ((i15 >> 6) & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final o20 o20Var3 = o20Var2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.notification.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommunicationCenterConversastionDetailKt.ChatUsingInboxEntry$lambda$18(interfaceC61538a, str, str2, o20Var3, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatUsingInboxEntry$lambda$17$lambda$16(AbstractC78518i0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatUsingInboxEntry$lambda$18(InterfaceC61538a interfaceC61538a, String str, String str2, o20 o20Var, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ChatUsingInboxEntry(interfaceC61538a, str, str2, o20Var, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CommunicationCenterConversationComponentDetail(androidx.compose.p019ui.Modifier r40, final com.expedia.bookings.notification.model.ConversationTopBarUiState r41, @org.jetbrains.annotations.NotNull final px2.InterfaceC61538a r42, @org.jetbrains.annotations.NotNull final com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler r43, boolean r44, boolean r45, boolean r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.notification.CommunicationCenterConversastionDetailKt.CommunicationCenterConversationComponentDetail(androidx.compose.ui.Modifier, com.expedia.bookings.notification.model.ConversationTopBarUiState, px2.a, com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LazyListState CommunicationCenterConversationComponentDetail$lambda$2(InterfaceC53449i1<LazyListState> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CommunicationCenterConversationComponentDetail$lambda$3(InterfaceC53449i1<LazyListState> interfaceC53449i1, LazyListState lazyListState) {
        interfaceC53449i1.setValue(lazyListState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommunicationCenterConversationComponentDetail$lambda$4(Modifier modifier, ConversationTopBarUiState conversationTopBarUiState, InterfaceC61538a interfaceC61538a, CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, boolean z14, boolean z15, boolean z16, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CommunicationCenterConversationComponentDetail(modifier, conversationTopBarUiState, interfaceC61538a, communicationCenterConversationActionHandler, z14, z15, z16, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void CommunicationCenterConversationErrorScreen(Modifier modifier, @NotNull final CommunicationCenterAppContext appContext, @NotNull final Function0<Unit> onClose, @NotNull final Function0<Unit> tryAgainAction, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(tryAgainAction, "tryAgainAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-174454962);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(appContext) : interfaceC3048aMo12172C.mo12203Q(appContext) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tryAgainAction) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-174454962, i16, -1, "com.expedia.bookings.notification.CommunicationCenterConversationErrorScreen (CommunicationCenterConversastionDetail.kt:100)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(modifier4, null, C76975c.m241308e(943820755, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.notification.CommunicationCenterConversastionDetailKt.CommunicationCenterConversationErrorScreen.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a3, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(943820755, i18, -1, "com.expedia.bookings.notification.CommunicationCenterConversationErrorScreen.<anonymous> (CommunicationCenterConversastionDetail.kt:104)");
                    }
                    C90412q.m97708d(onClose, null, z14, interfaceC3048a3, 0, 2);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-1138469236, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.notification.CommunicationCenterConversastionDetailKt.CommunicationCenterConversationErrorScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a3, int i18) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i18 & 17) == 16 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1138469236, i18, -1, "com.expedia.bookings.notification.CommunicationCenterConversationErrorScreen.<anonymous> (CommunicationCenterConversastionDetail.kt:110)");
                    }
                    C83826s1.m263953y(appContext, null, tryAgainAction, interfaceC3048a3, CommunicationCenterAppContext.f309379c | 48);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048a2, (i16 & 14) | 384, 12582912, 131066);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.notification.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommunicationCenterConversastionDetailKt.CommunicationCenterConversationErrorScreen$lambda$5(modifier3, appContext, onClose, tryAgainAction, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommunicationCenterConversationErrorScreen$lambda$5(Modifier modifier, CommunicationCenterAppContext communicationCenterAppContext, Function0 function0, Function0 function02, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CommunicationCenterConversationErrorScreen(modifier, communicationCenterAppContext, function0, function02, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CommunicationCenterConversationToolbar(final AbstractC62997f abstractC62997f, final Function0<Unit> function0, final CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, final LazyListState lazyListState, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LazyListState lazyListState2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1596650628);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC62997f) : interfaceC3048aMo12172C.mo12203Q(abstractC62997f) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(communicationCenterConversationActionHandler) : interfaceC3048aMo12172C.mo12203Q(communicationCenterConversationActionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            lazyListState2 = lazyListState;
            i15 |= interfaceC3048aMo12172C.mo12268t(lazyListState2) ? 2048 : 1024;
        } else {
            lazyListState2 = lazyListState;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1596650628, i15, -1, "com.expedia.bookings.notification.CommunicationCenterConversationToolbar (CommunicationCenterConversastionDetail.kt:125)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            boolean z15 = true;
            if (abstractC62997f instanceof AbstractC62997f.a) {
                interfaceC3048aMo12172C.mo12271u(-796997080);
                AbstractC62997f.a aVar = (AbstractC62997f.a) abstractC62997f;
                interfaceC3048aMo12172C.mo12271u(1359766806);
                if ((i15 & 896) != 256 && ((i15 & 512) == 0 || !interfaceC3048aMo12172C.mo12203Q(communicationCenterConversationActionHandler))) {
                    z15 = false;
                }
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | z15;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.bookings.notification.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CommunicationCenterConversastionDetailKt.CommunicationCenterConversationToolbar$lambda$7$lambda$6(communicationCenterConversationActionHandler, context, (InterfaceC63011t) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C32933w.m97718f(aVar, (Function1) objMo12199O, function0, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TripCollaborationTopBar"), interfaceC3048aMo12172C, AbstractC62997f.a.f251337f | ((i15 << 3) & 896), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC62997f instanceof AbstractC62997f.b) {
                interfaceC3048aMo12172C.mo12271u(-796540264);
                AbstractC62997f.b bVar = (AbstractC62997f.b) abstractC62997f;
                interfaceC3048aMo12172C.mo12271u(1359781521);
                boolean zMo12203Q2 = ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(communicationCenterConversationActionHandler))) | interfaceC3048aMo12172C.mo12203Q(context);
                if ((i15 & 14) != 4 && ((i15 & 8) == 0 || !interfaceC3048aMo12172C.mo12203Q(abstractC62997f))) {
                    z15 = false;
                }
                boolean z16 = zMo12203Q2 | z15;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.notification.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CommunicationCenterConversastionDetailKt.CommunicationCenterConversationToolbar$lambda$9$lambda$8(communicationCenterConversationActionHandler, context, abstractC62997f);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i16 = i15 << 3;
                C32920j0.m97678k(bVar, (Function0) objMo12199O2, function0, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "SupplierTopBar"), lazyListState2, z14, interfaceC3048aMo12172C, AbstractC62997f.b.f251339i | (i16 & 896) | (57344 & i16) | (i16 & 458752), 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-795746819);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.notification.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommunicationCenterConversastionDetailKt.CommunicationCenterConversationToolbar$lambda$10(abstractC62997f, function0, communicationCenterConversationActionHandler, lazyListState, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommunicationCenterConversationToolbar$lambda$10(AbstractC62997f abstractC62997f, Function0 function0, CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, LazyListState lazyListState, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CommunicationCenterConversationToolbar(abstractC62997f, function0, communicationCenterConversationActionHandler, lazyListState, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommunicationCenterConversationToolbar$lambda$7$lambda$6(CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, Context context, InterfaceC63011t action) {
        Intrinsics.checkNotNullParameter(action, "action");
        communicationCenterConversationActionHandler.handle(context, action);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommunicationCenterConversationToolbar$lambda$9$lambda$8(CommunicationCenterConversationActionHandler communicationCenterConversationActionHandler, Context context, AbstractC62997f abstractC62997f) {
        AbstractC62997f.b bVar = (AbstractC62997f.b) abstractC62997f;
        String viewDetailsDeeplink = bVar.getViewDetailsDeeplink();
        SupplierViewDetailsModel viewDetailsButton = bVar.getViewDetailsButton();
        communicationCenterConversationActionHandler.handle(new CommunicationCenterConversationAction.ViewBookingDetails(context, viewDetailsDeeplink, viewDetailsButton != null ? viewDetailsButton.getClickAnalytics() : null));
        return Unit.f159932a;
    }

    @NotNull
    public static final g50 getConversationTypeEnum(o20 o20Var) {
        int i14 = o20Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[o20Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? g50.f191502n : g50.f191503o : g50.f191502n;
    }
}
