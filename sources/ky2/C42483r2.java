package ky2;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2204q;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k22.AttachmentData;
import k22.DownloadStatusObserver;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.GraphQLPairInput;
import md0.VirtualAgentControlMessageInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.joda.time.DateTimeConstants;
import p165d1.C21061g;
import p396l2.C42759h;
import p618te.VirtualAgentControlActionableFragment;
import p618te.VirtualAgentControlInboundTextMessageFragment;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.CreateConversationMutation;
import p699wb.VirtualAgentControlChatbotPopupQuery;
import re.VirtualAgentControlChatHistoryFragment;
import vx2.AbstractC78528n0;
import vx2.AbstractC78544y;
import vx2.ActionSourceData;
import vx2.ActivityIndicatorEvent;
import vx2.C78531p;
import vx2.ParticipantData;
import vx2.TypingIndicatorEvent;
import vx2.VacConversationIntro;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import yy2.C86387d;

/* compiled from: VacChatHistory.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\u001aÝ\u0003\u00105\u001a\u00020\u00172\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u00122!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u001226\u0010\u001f\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00170\u001c2!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00170\u00122>\u0010%\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020#0\u0000¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00170\u001c2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020&0\u00122\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u000e2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\"\b\u0002\u00101\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000200\u0018\u00010\u00000/\u0012\u0004\u0012\u00020\u00170\u00122\b\u00102\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0000H\u0007¢\u0006\u0004\b5\u00106\u001aÍ\u0003\u0010<\u001a\u00020\u00172\u0006\u00107\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u00108\u001a\u0004\u0018\u00010\u000e2!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u001226\u0010\u001f\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00170\u001c2!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00170\u00122>\u0010%\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020#0\u0000¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00170\u001c2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020&0\u00122\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2 \u00101\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000200\u0018\u00010\u00000/\u0012\u0004\u0012\u00020\u00170\u00122\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010;\u001a\u00020\u000e2\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0000H\u0003¢\u0006\u0004\b<\u0010=\u001a\u0017\u0010>\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b>\u0010?\u001a\u001d\u0010A\u001a\u00020@2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\bA\u0010B¨\u0006C"}, m122960d2 = {"", "Lre/pg0$a;", "elements", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lvx2/l0;", "conversationIntro", "Lvx2/n0;", "messageFeedbackContext", "Ln0/i1;", "", "messageContentState", "", "showAvatar", "Lwb/o1$a;", "chatBotPopItems", "Lkotlin/Function1;", "Lmd0/u25;", "Lkotlin/ParameterName;", "name", "messageInput", "", "sendMessage", "id", "Lk22/c;", "downloadObserverProvider", "Lkotlin/Function2;", "Lk22/a;", "attachmentData", "attachmentClick", "Lvx2/a;", "src", "actionClick", "Landroid/net/Uri;", "files", "uploadFiles", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "uploadObserverProvider", "Ln0/d3;", "Lvx2/y;", "typingIndicatorState", "Lvx2/p;", "chatWindowStates", "isOnLandscapeAppShellMode", "showHistoryRetryIcon", "Lma/w0;", "Lmd0/df1;", "getPaginatedChatHistory", "skipToMostRecentLabel", "Lvx2/c0;", "chatParticipants", "p", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Lvx2/l0;Lvx2/n0;Ln0/i1;Ljava/lang/Boolean;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ln0/d3;Lvx2/p;ZLn0/i1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;IIII)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "isLastItem", "shouldFetchPaginatedHistory", "skipToLatestMessage", "isFocusIndex", "n", "(Lre/pg0$a;Lvx2/n0;Ln0/i1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lvx2/p;ZLn0/i1;Lkotlin/jvm/functions/Function1;Ln0/i1;Ln0/i1;ZLjava/util/List;Landroidx/compose/runtime/a;III)V", "l", "(Lvx2/l0;Landroidx/compose/runtime/a;I)V", "", "B", "(Ljava/util/List;)I", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ky2.r2 */
/* loaded from: classes2.dex */
public final class C42483r2 {

    /* compiled from: VacChatHistory.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatHistoryKt$VacChatHistoryContainer$3$1", m123675f = "VacChatHistory.kt", m123676l = {159, 160}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ky2.r2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168720d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168721e;

        /* renamed from: f */
        public final /* synthetic */ List<VirtualAgentControlChatHistoryFragment.Message> f168722f;

        /* renamed from: g */
        public final /* synthetic */ LazyListState f168723g;

        /* renamed from: h */
        public final /* synthetic */ int f168724h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, List<VirtualAgentControlChatHistoryFragment.Message> list, LazyListState lazyListState, int i14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f168721e = interfaceC53449i1;
            this.f168722f = list;
            this.f168723g = lazyListState;
            this.f168724h = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f168721e, this.f168722f, this.f168723g, this.f168724h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            if (xv3.C84143y0.m264760b(1000, r7) != r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f168720d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r11)
                r7 = r10
                goto L51
            L13:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1b:
                kotlin.ResultKt.m122984b(r11)
                goto L45
            L1f:
                kotlin.ResultKt.m122984b(r11)
                n0.i1<java.lang.Boolean> r11 = r10.f168721e
                java.lang.Object r11 = r11.getValue()
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto L5b
                java.util.List<re.pg0$a> r11 = r10.f168722f
                if (r11 == 0) goto L45
                androidx.compose.foundation.lazy.LazyListState r4 = r10.f168723g
                int r5 = r10.f168724h
                r10.f168720d = r3
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r10 = androidx.compose.foundation.lazy.LazyListState.m7693h(r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L46
                goto L50
            L45:
                r7 = r10
            L46:
                r7.f168720d = r2
                r10 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r10 = xv3.C84143y0.m264760b(r10, r7)
                if (r10 != r0) goto L51
            L50:
                return r0
            L51:
                n0.i1<java.lang.Boolean> r10 = r7.f168721e
                r11 = 0
                java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r11)
                r10.setValue(r11)
            L5b:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: ky2.C42483r2.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacChatHistory.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatHistoryKt$VacChatHistoryContainer$4$1", m123675f = "VacChatHistory.kt", m123676l = {166, DateTimeConstants.HOURS_PER_WEEK}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ky2.r2$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168725d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168726e;

        /* renamed from: f */
        public final /* synthetic */ List<VirtualAgentControlChatHistoryFragment.Message> f168727f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168728g;

        /* renamed from: h */
        public final /* synthetic */ LazyListState f168729h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, List<VirtualAgentControlChatHistoryFragment.Message> list, InterfaceC53449i1<Boolean> interfaceC53449i12, LazyListState lazyListState, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f168726e = interfaceC53449i1;
            this.f168727f = list;
            this.f168728g = interfaceC53449i12;
            this.f168729h = lazyListState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f168726e, this.f168727f, this.f168728g, this.f168729h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
        
            if (xv3.C84143y0.m264760b(1000, r5) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f168725d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L59
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L45
            L1e:
                kotlin.ResultKt.m122984b(r6)
                n0.i1<java.lang.Boolean> r6 = r5.f168726e
                java.lang.Object r6 = r6.getValue()
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L63
                java.util.List<re.pg0$a> r6 = r5.f168727f
                if (r6 == 0) goto L45
                androidx.compose.foundation.lazy.LazyListState r1 = r5.f168729h
                int r6 = r6.size()
                r5.f168725d = r3
                r4 = 2147483647(0x7fffffff, float:NaN)
                java.lang.Object r6 = r1.m7707g(r6, r4, r5)
                if (r6 != r0) goto L45
                goto L58
            L45:
                n0.i1<java.lang.Boolean> r6 = r5.f168728g
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
                r6.setValue(r1)
                r5.f168725d = r2
                r1 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r6 = xv3.C84143y0.m264760b(r1, r5)
                if (r6 != r0) goto L59
            L58:
                return r0
            L59:
                n0.i1<java.lang.Boolean> r5 = r5.f168726e
                r6 = 0
                java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r6)
                r5.setValue(r6)
            L63:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ky2.C42483r2.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacChatHistory.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatHistoryKt$VacChatHistoryContainer$5", m123675f = "VacChatHistory.kt", m123676l = {188, 196, 202, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ky2.r2$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168730d;

        /* renamed from: e */
        public final /* synthetic */ VirtualAgentControlChatHistoryFragment.Message f168731e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<VirtualAgentControlChatHistoryFragment.Message> f168732f;

        /* renamed from: g */
        public final /* synthetic */ boolean f168733g;

        /* renamed from: h */
        public final /* synthetic */ int f168734h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168735i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Integer> f168736j;

        /* renamed from: k */
        public final /* synthetic */ LazyListState f168737k;

        /* renamed from: l */
        public final /* synthetic */ List<VirtualAgentControlChatHistoryFragment.Message> f168738l;

        /* renamed from: m */
        public final /* synthetic */ VacConversationIntro f168739m;

        /* renamed from: n */
        public final /* synthetic */ Ref.BooleanRef f168740n;

        /* renamed from: o */
        public final /* synthetic */ View f168741o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168742p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(VirtualAgentControlChatHistoryFragment.Message message, InterfaceC53449i1<VirtualAgentControlChatHistoryFragment.Message> interfaceC53449i1, boolean z14, int i14, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Integer> interfaceC53449i13, LazyListState lazyListState, List<VirtualAgentControlChatHistoryFragment.Message> list, VacConversationIntro vacConversationIntro, Ref.BooleanRef booleanRef, View view, InterfaceC53449i1<Boolean> interfaceC53449i14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f168731e = message;
            this.f168732f = interfaceC53449i1;
            this.f168733g = z14;
            this.f168734h = i14;
            this.f168735i = interfaceC53449i12;
            this.f168736j = interfaceC53449i13;
            this.f168737k = lazyListState;
            this.f168738l = list;
            this.f168739m = vacConversationIntro;
            this.f168740n = booleanRef;
            this.f168741o = view;
            this.f168742p = interfaceC53449i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f168731e, this.f168732f, this.f168733g, this.f168734h, this.f168735i, this.f168736j, this.f168737k, this.f168738l, this.f168739m, this.f168740n, this.f168741o, this.f168742p, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:52:0x00fc, code lost:
        
            if (androidx.compose.foundation.lazy.LazyListState.m7693h(r7, r8, 0, r10, 2, null) == r0) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0126, code lost:
        
            if (xv3.C84143y0.m264760b(1000, r10) == r0) goto L61;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 309
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ky2.C42483r2.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacChatHistory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.r2$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreateConversationMutation.AiAgentMarker f168743d;

        /* renamed from: e */
        public final /* synthetic */ Function1<VirtualAgentControlActionableFragment, Unit> f168744e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(CreateConversationMutation.AiAgentMarker aiAgentMarker, Function1<? super VirtualAgentControlActionableFragment, Unit> function1) {
            this.f168743d = aiAgentMarker;
            this.f168744e = function1;
        }

        /* renamed from: a */
        public final void m133822a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1784738112, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatHistoryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VacChatHistory.kt:256)");
            }
            C42391c.m133534c(this.f168743d, this.f168744e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m133822a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHistory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.r2$e */
    public static final class e implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ VacConversationIntro f168745d;

        public e(VacConversationIntro vacConversationIntro) {
            this.f168745d = vacConversationIntro;
        }

        /* renamed from: a */
        public final void m133823a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2147018007, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatHistoryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VacChatHistory.kt:261)");
            }
            C42483r2.m133807l(this.f168745d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m133823a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHistory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.r2$f */
    public static final class f implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<Integer, Boolean> f168746d;

        /* renamed from: e */
        public final /* synthetic */ List<VirtualAgentControlChatHistoryFragment.Message> f168747e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC78528n0 f168748f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f168749g;

        /* renamed from: h */
        public final /* synthetic */ List<VirtualAgentControlChatbotPopupQuery.Child> f168750h;

        /* renamed from: i */
        public final /* synthetic */ Function1<VirtualAgentControlMessageInput, Unit> f168751i;

        /* renamed from: j */
        public final /* synthetic */ Boolean f168752j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, DownloadStatusObserver> f168753k;

        /* renamed from: l */
        public final /* synthetic */ Function2<String, AttachmentData, Unit> f168754l;

        /* renamed from: m */
        public final /* synthetic */ Function1<ActionSourceData, Unit> f168755m;

        /* renamed from: n */
        public final /* synthetic */ Function2<String, List<? extends Uri>, Unit> f168756n;

        /* renamed from: o */
        public final /* synthetic */ Function1<String, UploadStatusObserver> f168757o;

        /* renamed from: p */
        public final /* synthetic */ C78531p f168758p;

        /* renamed from: q */
        public final /* synthetic */ boolean f168759q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168760r;

        /* renamed from: s */
        public final /* synthetic */ Function1<AbstractC46506w0<? extends List<GraphQLPairInput>>, Unit> f168761s;

        /* renamed from: t */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168762t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168763u;

        /* renamed from: v */
        public final /* synthetic */ int f168764v;

        /* renamed from: w */
        public final /* synthetic */ List<ParticipantData> f168765w;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Map<Integer, Boolean> map, List<VirtualAgentControlChatHistoryFragment.Message> list, AbstractC78528n0 abstractC78528n0, InterfaceC53449i1<String> interfaceC53449i1, List<VirtualAgentControlChatbotPopupQuery.Child> list2, Function1<? super VirtualAgentControlMessageInput, Unit> function1, Boolean bool, Function1<? super String, DownloadStatusObserver> function12, Function2<? super String, ? super AttachmentData, Unit> function2, Function1<? super ActionSourceData, Unit> function13, Function2<? super String, ? super List<? extends Uri>, Unit> function22, Function1<? super String, UploadStatusObserver> function14, C78531p c78531p, boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i12, Function1<? super AbstractC46506w0<? extends List<GraphQLPairInput>>, Unit> function15, InterfaceC53449i1<Boolean> interfaceC53449i13, InterfaceC53449i1<Boolean> interfaceC53449i14, int i14, List<ParticipantData> list3) {
            this.f168746d = map;
            this.f168747e = list;
            this.f168748f = abstractC78528n0;
            this.f168749g = interfaceC53449i1;
            this.f168750h = list2;
            this.f168751i = function1;
            this.f168752j = bool;
            this.f168753k = function12;
            this.f168754l = function2;
            this.f168755m = function13;
            this.f168756n = function22;
            this.f168757o = function14;
            this.f168758p = c78531p;
            this.f168759q = z14;
            this.f168760r = interfaceC53449i12;
            this.f168761s = function15;
            this.f168762t = interfaceC53449i13;
            this.f168763u = interfaceC53449i14;
            this.f168764v = i14;
            this.f168765w = list3;
        }

        /* renamed from: a */
        public final void m133824a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            InterfaceC3048a interfaceC3048a2;
            int i16;
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                interfaceC3048a2 = interfaceC3048a;
                i16 = i15 | (interfaceC3048a2.mo12283y(i14) ? 32 : 16);
            } else {
                interfaceC3048a2 = interfaceC3048a;
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1687537938, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatHistoryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VacChatHistory.kt:266)");
            }
            C42483r2.m133809n(this.f168747e.get(i14), this.f168748f, this.f168749g, this.f168750h, this.f168751i, this.f168752j, this.f168746d.get(Integer.valueOf(i14)), this.f168753k, this.f168754l, this.f168755m, this.f168756n, this.f168757o, this.f168758p, this.f168759q, this.f168760r, this.f168761s, this.f168762t, this.f168763u, i14 == this.f168764v, this.f168765w, interfaceC3048a, 0, 14155776, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m133824a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHistory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.r2$g */
    public static final class g implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC78544y> f168766d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f168767e;

        /* renamed from: f */
        public final /* synthetic */ String f168768f;

        /* renamed from: g */
        public final /* synthetic */ C78531p f168769g;

        /* renamed from: h */
        public final /* synthetic */ TypingIndicatorEvent f168770h;

        /* renamed from: i */
        public final /* synthetic */ Ref.BooleanRef f168771i;

        /* renamed from: j */
        public final /* synthetic */ View f168772j;

        /* compiled from: VacChatHistory.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatHistoryKt$VacChatHistoryContainer$6$3$2$4$1", m123675f = "VacChatHistory.kt", m123676l = {299, 306}, m123677m = "invokeSuspend")
        /* renamed from: ky2.r2$g$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f168773d;

            /* renamed from: e */
            public final /* synthetic */ String f168774e;

            /* renamed from: f */
            public final /* synthetic */ C78531p f168775f;

            /* renamed from: g */
            public final /* synthetic */ TypingIndicatorEvent f168776g;

            /* renamed from: h */
            public final /* synthetic */ Ref.BooleanRef f168777h;

            /* renamed from: i */
            public final /* synthetic */ View f168778i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, C78531p c78531p, TypingIndicatorEvent typingIndicatorEvent, Ref.BooleanRef booleanRef, View view, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f168774e = str;
                this.f168775f = c78531p;
                this.f168776g = typingIndicatorEvent;
                this.f168777h = booleanRef;
                this.f168778i = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f168774e, this.f168775f, this.f168776g, this.f168777h, this.f168778i, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
            
                if (xv3.C84143y0.m264760b(com.expedia.android.foundation.remotelogger.model.ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY, r7) == r0) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r7.f168773d
                    r2 = 10000(0x2710, double:4.9407E-320)
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r5) goto L1c
                    if (r1 != r4) goto L14
                    kotlin.ResultKt.m122984b(r8)
                    goto L44
                L14:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1c:
                    kotlin.ResultKt.m122984b(r8)
                    goto L2c
                L20:
                    kotlin.ResultKt.m122984b(r8)
                    r7.f168773d = r5
                    java.lang.Object r8 = xv3.C84143y0.m264760b(r2, r7)
                    if (r8 != r0) goto L2c
                    goto L43
                L2c:
                    java.lang.String r8 = r7.f168774e
                    if (r8 == 0) goto L3b
                    android.view.View r1 = r7.f168778i
                    vx2.p0 r5 = vx2.C78532p0.f321752a
                    java.lang.String r8 = r5.m246601z(r8)
                    r1.announceForAccessibility(r8)
                L3b:
                    r7.f168773d = r4
                    java.lang.Object r8 = xv3.C84143y0.m264760b(r2, r7)
                    if (r8 != r0) goto L44
                L43:
                    return r0
                L44:
                    vx2.p r8 = r7.f168775f
                    vx2.g0 r0 = r7.f168776g
                    r5 = 14
                    r6 = 0
                    r1 = 0
                    r2 = 0
                    r3 = 0
                    r4 = 0
                    vx2.g0 r0 = vx2.TypingIndicatorEvent.m246482c(r0, r1, r2, r3, r4, r5, r6)
                    r8.m246543P(r0)
                    kotlin.jvm.internal.Ref$BooleanRef r7 = r7.f168777h
                    r8 = 0
                    r7.f160321d = r8
                    kotlin.Unit r7 = kotlin.Unit.f159932a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: ky2.C42483r2.g.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC53426d3<? extends AbstractC78544y> interfaceC53426d3, Modifier modifier, String str, C78531p c78531p, TypingIndicatorEvent typingIndicatorEvent, Ref.BooleanRef booleanRef, View view) {
            this.f168766d = interfaceC53426d3;
            this.f168767e = modifier;
            this.f168768f = str;
            this.f168769g = c78531p;
            this.f168770h = typingIndicatorEvent;
            this.f168771i = booleanRef;
            this.f168772j = view;
        }

        /* renamed from: a */
        public final void m133825a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1655412877, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatHistoryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VacChatHistory.kt:297)");
            }
            C90423g0.m167427g(Unit.f159932a, new a(this.f168768f, this.f168769g, this.f168770h, this.f168771i, this.f168772j, null), interfaceC3048a, 6);
            C86387d.m271083d(this.f168766d, null, this.f168767e, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m133825a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHistory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.r2$h */
    public static final class h implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C78531p f168779d;

        /* renamed from: e */
        public final /* synthetic */ ActivityIndicatorEvent f168780e;

        /* renamed from: f */
        public final /* synthetic */ Ref.BooleanRef f168781f;

        /* renamed from: g */
        public final /* synthetic */ Boolean f168782g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<AbstractC78544y> f168783h;

        /* compiled from: VacChatHistory.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatHistoryKt$VacChatHistoryContainer$6$3$2$5$1", m123675f = "VacChatHistory.kt", m123676l = {327}, m123677m = "invokeSuspend")
        /* renamed from: ky2.r2$h$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f168784d;

            /* renamed from: e */
            public final /* synthetic */ C78531p f168785e;

            /* renamed from: f */
            public final /* synthetic */ ActivityIndicatorEvent f168786f;

            /* renamed from: g */
            public final /* synthetic */ Ref.BooleanRef f168787g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C78531p c78531p, ActivityIndicatorEvent activityIndicatorEvent, Ref.BooleanRef booleanRef, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f168785e = c78531p;
                this.f168786f = activityIndicatorEvent;
                this.f168787g = booleanRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f168785e, this.f168786f, this.f168787g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f168784d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    this.f168784d = 1;
                    if (C84143y0.m264760b(8000L, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f168785e.m246543P(ActivityIndicatorEvent.m246444c(this.f168786f, false, null, null, null, null, null, 62, null));
                this.f168787g.f160321d = false;
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public h(C78531p c78531p, ActivityIndicatorEvent activityIndicatorEvent, Ref.BooleanRef booleanRef, Boolean bool, InterfaceC53426d3<? extends AbstractC78544y> interfaceC53426d3) {
            this.f168779d = c78531p;
            this.f168780e = activityIndicatorEvent;
            this.f168781f = booleanRef;
            this.f168782g = bool;
            this.f168783h = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m133826a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            VirtualAgentControlInboundTextMessageFragment.OnAvatar onAvatar;
            VirtualAgentControlInboundTextMessageFragment.OnAvatar onAvatar2;
            VirtualAgentControlInboundTextMessageFragment.Image image;
            VirtualAgentControlInboundTextMessageFragment.OnImage onImage;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1077311252, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatHistoryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VacChatHistory.kt:325)");
            }
            C90423g0.m167427g(Unit.f159932a, new a(this.f168779d, this.f168780e, this.f168781f, null), interfaceC3048a, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null);
            Boolean bool = this.f168782g;
            ActivityIndicatorEvent activityIndicatorEvent = this.f168780e;
            InterfaceC53426d3<AbstractC78544y> interfaceC53426d3 = this.f168783h;
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(300181968);
            if (Intrinsics.m123810e(bool, Boolean.TRUE)) {
                VirtualAgentControlInboundTextMessageFragment.Avatar avatar = activityIndicatorEvent.getAvatar();
                C42500v.m133854p(C1998d1.m7352o(c2038p1.mo7513c(companion, companion2.m12798a()), 0.0f, 0.0f, C42759h.m134762p(c18518c.m48517z5(interfaceC3048a, i15) + c18518c.m48469t5(interfaceC3048a, i15)), 0.0f, 11, null), new Pair((avatar == null || (onAvatar2 = avatar.getOnAvatar()) == null || (image = onAvatar2.getImage()) == null || (onImage = image.getOnImage()) == null) ? null : onImage.getUrl(), (avatar == null || (onAvatar = avatar.getOnAvatar()) == null) ? null : onAvatar.getText()), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C86387d.m271083d(interfaceC53426d3, activityIndicatorEvent.getActivityIndicatorMessage(), null, interfaceC3048a, 0, 4);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m133826a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatHistory.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"ky2/r2$i", "Landroidx/compose/ui/input/nestedscroll/a;", "Ld1/g;", "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.r2$i */
    public static final class i implements InterfaceC3261a {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168788d;

        public i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f168788d = interfaceC53449i1;
        }

        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPostScroll-DzOQY0M */
        public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
            return super.mo279718onPostScrollDzOQY0M(consumed, available, source);
        }

        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPreScroll-OzD1aCk */
        public long mo279749onPreScrollOzD1aCk(long available, int source) {
            if (C3266f.m13866f(source, C3266f.INSTANCE.m13870d())) {
                this.f168788d.setValue(Boolean.TRUE);
            }
            return C21061g.INSTANCE.m61908c();
        }
    }

    /* renamed from: B */
    public static final int m133795B(List<VirtualAgentControlChatHistoryFragment.Message> list) {
        for (VirtualAgentControlChatHistoryFragment.Message message : CollectionsKt.m123322Y0(list)) {
            if (message.getVirtualAgentControlOutboundMessageElementGroupFragment() != null || message.getVirtualAgentControlInboundMessageGroupFragment() != null) {
                return list.indexOf(message);
            }
        }
        return list.size() - 1;
    }

    /* renamed from: l */
    public static final void m133807l(final VacConversationIntro vacConversationIntro, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1352646549);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(vacConversationIntro) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1352646549, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.ConversationIntro (VacChatHistory.kt:455)");
            }
            String primary = vacConversationIntro.getPrimary();
            AbstractC52073a.g gVar = new AbstractC52073a.g(EnumC52076d.f208149f, null, 0, null, 14, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "ConversationIntro");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(primary, gVar, C1998d1.m7352o(C1998d1.m7350m(modifierM15206a, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.g.f208131f << 3, 56);
            C18465v0.m46468a(vacConversationIntro.getSecondary(), new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7350m(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            C42429i1.m133649l(vacConversationIntro.getBorderText(), null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.g2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42483r2.m133808m(vacConversationIntro, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m133808m(VacConversationIntro vacConversationIntro, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133807l(vacConversationIntro, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0132  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133809n(final re.VirtualAgentControlChatHistoryFragment.Message r43, final vx2.AbstractC78528n0 r44, final kotlin.InterfaceC53449i1<java.lang.String> r45, java.util.List<p699wb.VirtualAgentControlChatbotPopupQuery.Child> r46, final kotlin.jvm.functions.Function1<? super md0.VirtualAgentControlMessageInput, kotlin.Unit> r47, final java.lang.Boolean r48, final java.lang.Boolean r49, final kotlin.jvm.functions.Function1<? super java.lang.String, k22.DownloadStatusObserver> r50, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super k22.AttachmentData, kotlin.Unit> r51, final kotlin.jvm.functions.Function1<? super vx2.ActionSourceData, kotlin.Unit> r52, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.List<? extends android.net.Uri>, kotlin.Unit> r53, final kotlin.jvm.functions.Function1<? super java.lang.String, com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver> r54, final vx2.C78531p r55, boolean r56, final kotlin.InterfaceC53449i1<java.lang.Boolean> r57, final kotlin.jvm.functions.Function1<? super ma.AbstractC46506w0<? extends java.util.List<md0.GraphQLPairInput>>, kotlin.Unit> r58, final kotlin.InterfaceC53449i1<java.lang.Boolean> r59, final kotlin.InterfaceC53449i1<java.lang.Boolean> r60, final boolean r61, java.util.List<vx2.ParticipantData> r62, androidx.compose.runtime.InterfaceC3048a r63, final int r64, final int r65, final int r66) {
        /*
            Method dump skipped, instructions count: 1055
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42483r2.m133809n(re.pg0$a, vx2.n0, n0.i1, java.util.List, kotlin.jvm.functions.Function1, java.lang.Boolean, java.lang.Boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, vx2.p, boolean, n0.i1, kotlin.jvm.functions.Function1, n0.i1, n0.i1, boolean, java.util.List, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m133810o(VirtualAgentControlChatHistoryFragment.Message message, AbstractC78528n0 abstractC78528n0, InterfaceC53449i1 interfaceC53449i1, List list, Function1 function1, Boolean bool, Boolean bool2, Function1 function12, Function2 function2, Function1 function13, Function2 function22, Function1 function14, C78531p c78531p, boolean z14, InterfaceC53449i1 interfaceC53449i12, Function1 function15, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, boolean z15, List list2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m133809n(message, abstractC78528n0, interfaceC53449i1, list, function1, bool, bool2, function12, function2, function13, function22, function14, c78531p, z14, interfaceC53449i12, function15, interfaceC53449i13, interfaceC53449i14, z15, list2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x07e1  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x084b  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x09b0  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:459:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0185  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r27v30 */
    /* JADX WARN: Type inference failed for: r27v31 */
    /* JADX WARN: Type inference failed for: r27v32, types: [java.lang.Object] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133811p(final java.util.List<re.VirtualAgentControlChatHistoryFragment.Message> r57, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r58, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.lazy.LazyListState r59, final vx2.VacConversationIntro r60, final vx2.AbstractC78528n0 r61, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r62, final java.lang.Boolean r63, java.util.List<p699wb.VirtualAgentControlChatbotPopupQuery.Child> r64, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.VirtualAgentControlMessageInput, kotlin.Unit> r65, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, k22.DownloadStatusObserver> r66, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super k22.AttachmentData, kotlin.Unit> r67, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.ActionSourceData, kotlin.Unit> r68, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.List<? extends android.net.Uri>, kotlin.Unit> r69, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver> r70, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends vx2.AbstractC78544y> r71, @org.jetbrains.annotations.NotNull final vx2.C78531p r72, boolean r73, kotlin.InterfaceC53449i1<java.lang.Boolean> r74, kotlin.jvm.functions.Function1<? super ma.AbstractC46506w0<? extends java.util.List<md0.GraphQLPairInput>>, kotlin.Unit> r75, final java.lang.String r76, java.util.List<vx2.ParticipantData> r77, androidx.compose.runtime.InterfaceC3048a r78, final int r79, final int r80, final int r81, final int r82) {
        /*
            Method dump skipped, instructions count: 2552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42483r2.m133811p(java.util.List, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, vx2.l0, vx2.n0, n0.i1, java.lang.Boolean, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, n0.d3, vx2.p, boolean, n0.i1, kotlin.jvm.functions.Function1, java.lang.String, java.util.List, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m133812q(AbstractC46506w0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final boolean m133813r(LazyListState lazyListState, InterfaceC53449i1 interfaceC53449i1) {
        InterfaceC2204q interfaceC2204qM7718t = lazyListState.m7718t();
        int totalItemsCount = interfaceC2204qM7718t.getTotalItemsCount();
        if (totalItemsCount == 0) {
            return true;
        }
        if (lazyListState.isScrollInProgress() && !((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            return true;
        }
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123306I0(interfaceC2204qM7718t.mo7673h());
        if (interfaceC2135l != null) {
            boolean z14 = interfaceC2135l.getIndex() == totalItemsCount - 1;
            boolean z15 = interfaceC2135l.getOffset() + interfaceC2135l.getSize() <= interfaceC2204qM7718t.getViewportEndOffset();
            if (z14 && z15) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s */
    public static final Unit m133814s(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, -4.0f);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m133815t(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m133816u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 5.0f);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m133817v(C78531p c78531p, VacConversationIntro vacConversationIntro, List list, InterfaceC53426d3 interfaceC53426d3, List list2, final Function1 function1, final Context context, Map map, AbstractC78528n0 abstractC78528n0, InterfaceC53449i1 interfaceC53449i1, List list3, Function1 function12, Boolean bool, Function1 function13, Function2 function2, Function2 function22, Function1 function14, boolean z14, InterfaceC53449i1 interfaceC53449i12, Function1 function15, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, int i14, Modifier modifier, Ref.BooleanRef booleanRef, View view, InterfaceC2252x LazyColumn) {
        Object next;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        CreateConversationMutation.AiAgentMarker value = c78531p.m246548f().getValue();
        Function1 function16 = new Function1() { // from class: ky2.h2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C42483r2.m133818w(function1, context, (VirtualAgentControlActionableFragment) obj);
            }
        };
        if (value != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1784738112, true, new d(value, function16)), 3, null);
        }
        if (vacConversationIntro != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-2147018007, true, new e(vacConversationIntro)), 3, null);
        }
        InterfaceC2252x.m8446e(LazyColumn, (list == null ? C41063f.m123527n() : list).size(), null, null, C76975c.m241306c(1687537938, true, new f(map, list, abstractC78528n0, interfaceC53449i1, list3, function12, bool, function13, function2, function1, function22, function14, c78531p, z14, interfaceC53449i12, function15, interfaceC53449i13, interfaceC53449i14, i14, list2)), 6, null);
        if (interfaceC53426d3.getValue() instanceof TypingIndicatorEvent) {
            Object value2 = interfaceC53426d3.getValue();
            Intrinsics.m123813h(value2, "null cannot be cast to non-null type com.eg.shareduicomponents.virtualAgent.chatbot.common.TypingIndicatorEvent");
            TypingIndicatorEvent typingIndicatorEvent = (TypingIndicatorEvent) value2;
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((ParticipantData) next).getParticipantId(), typingIndicatorEvent.getParticipantId())) {
                    break;
                }
            }
            ParticipantData participantData = (ParticipantData) next;
            String preferredName = participantData != null ? participantData.getPreferredName() : null;
            if (typingIndicatorEvent.getStart()) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1655412877, true, new g(interfaceC53426d3, modifier, preferredName, c78531p, typingIndicatorEvent, booleanRef, view)), 3, null);
            }
        }
        if (interfaceC53426d3.getValue() instanceof ActivityIndicatorEvent) {
            Object value3 = interfaceC53426d3.getValue();
            Intrinsics.m123813h(value3, "null cannot be cast to non-null type com.eg.shareduicomponents.virtualAgent.chatbot.common.ActivityIndicatorEvent");
            ActivityIndicatorEvent activityIndicatorEvent = (ActivityIndicatorEvent) value3;
            if (activityIndicatorEvent.getIsActivityIndicatorMessage()) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1077311252, true, new h(c78531p, activityIndicatorEvent, booleanRef, bool, interfaceC53426d3)), 3, null);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m133818w(Function1 function1, Context context, VirtualAgentControlActionableFragment actionFrag) {
        Intrinsics.checkNotNullParameter(actionFrag, "actionFrag");
        function1.invoke(new ActionSourceData(context, actionFrag, null, null, null, null, 60, null));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m133819x(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m133820y(List list, Modifier modifier, LazyListState lazyListState, VacConversationIntro vacConversationIntro, AbstractC78528n0 abstractC78528n0, InterfaceC53449i1 interfaceC53449i1, Boolean bool, List list2, Function1 function1, Function1 function12, Function2 function2, Function1 function13, Function2 function22, Function1 function14, InterfaceC53426d3 interfaceC53426d3, C78531p c78531p, boolean z14, InterfaceC53449i1 interfaceC53449i12, Function1 function15, String str, List list3, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m133811p(list, modifier, lazyListState, vacConversationIntro, abstractC78528n0, interfaceC53449i1, bool, list2, function1, function12, function2, function13, function22, function14, interfaceC53426d3, c78531p, z14, interfaceC53449i12, function15, str, list3, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
