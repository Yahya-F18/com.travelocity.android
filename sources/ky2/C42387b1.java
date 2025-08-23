package ky2;

import android.net.Uri;
import android.view.View;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import du3.C23268a;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k22.AttachmentData;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ky2.AbstractC42403e;
import ma.AbstractC46506w0;
import md0.VirtualAgentControlMessageInput;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33520k;
import p618te.VirtualAgentControlFileItemFragment;
import p618te.VirtualAgentControlInboundDynamicCardMessageFragment;
import p618te.VirtualAgentControlInboundFileMessageFragment;
import p618te.VirtualAgentControlInboundMessageGroupFragment;
import p618te.VirtualAgentControlInboundTextMessageFragment;
import p618te.VirtualAgentControlOutboundFileMessageElementFragment;
import p618te.VirtualAgentControlOutboundMessageElementGroupFragment;
import p618te.VirtualAgentControlOutboundTextMessageElementFragment;
import p659v1.C77022g;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import vx2.AbstractC78528n0;
import vx2.ActionSourceData;
import vx2.C78531p;
import vx2.C78532p0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: MessageGroup.kt */
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u0083\u0002\u0010\"\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\f26\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u00122!\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00150\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010 \u001a\u00020\u001a2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b\"\u0010#\u001aÂ\u0002\u0010.\u001a\u00020\u00152\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t26\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u00122!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00150\f2>\u0010+\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020)0\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00150\u00122!\u0010-\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020,0\f2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\f2\b\u0010!\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010 \u001a\u00020\u001aH\u0007¢\u0006\u0004\b.\u0010/\u001a\u0088\u0001\u00103\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u00072\f\u00102\u001a\b\u0012\u0004\u0012\u0002010\t2>\u0010+\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020)0\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00150\u00122!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00150\fH\u0003¢\u0006\u0004\b3\u00104\u001a/\u00107\u001a\u00020\u00152\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u00072\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001505H\u0001¢\u0006\u0004\b7\u00108\u001a3\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\t2\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u0002090\t2\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u0002010\t¢\u0006\u0004\b=\u0010>\u001a\u001f\u0010C\u001a\u00020\u00132\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010D\u001a!\u0010G\u001a\u00020\u00132\u0006\u0010B\u001a\u00020E2\b\u0010@\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bG\u0010H\u001a\u0019\u0010J\u001a\u0004\u0018\u00010\u00072\u0006\u0010I\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010K\u001a\u0019\u0010M\u001a\u0004\u0018\u00010\u00072\u0006\u0010L\u001a\u000209H\u0002¢\u0006\u0004\bM\u0010N\u001a\u0019\u0010O\u001a\u0004\u0018\u00010\u00072\u0006\u0010L\u001a\u000209H\u0002¢\u0006\u0004\bO\u0010N\u001a\u0019\u0010P\u001a\u0004\u0018\u00010\u00072\u0006\u0010L\u001a\u000201H\u0002¢\u0006\u0004\bP\u0010Q¨\u0006R"}, m122960d2 = {"Lte/d8;", "messageGroup", "Landroidx/compose/ui/Modifier;", "modifier", "Lvx2/n0;", "messageFeedbackContext", "Ln0/i1;", "", "messageContentState", "", "Lwb/o1$a;", "chatBotPopItems", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "id", "Lk22/c;", "downloadObserverProvider", "Lkotlin/Function2;", "Lk22/a;", "attachmentData", "", "attachmentClick", "Lvx2/a;", "src", "actionClick", "", "showAvatar", "Lvx2/p;", "chatWindowStates", "isOnLandscapeAppShellMode", "skipToLatestMessage", "isFocusIndex", "isLastItem", "s", "(Lte/d8;Landroidx/compose/ui/Modifier;Lvx2/n0;Ln0/i1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/Boolean;Lvx2/p;ZLn0/i1;ZLjava/lang/Boolean;Landroidx/compose/runtime/a;III)V", "Lte/n9;", "messageElementGroup", "Lmd0/u25;", "messageInput", "sendMessage", "Landroid/net/Uri;", "files", "uploadFiles", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "uploadObserverProvider", "z", "(Lte/n9;Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/Boolean;Lvx2/p;ZLn0/i1;ZLandroidx/compose/runtime/a;III)V", "status", "Lte/n9$a;", C20312i.f69494e, "o", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "onRetry", "D", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lte/d8$a;", "messagesLeft", "messagesRight", "Lky2/e;", "J", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lte/h7$d;", "attachmentMetadata", "Lte/h7$b;", "attachmentLink", "H", "(Lte/h7$d;Lte/h7$b;)Lk22/a;", "Lte/y5$b;", "Lte/y5$c;", "I", "(Lte/y5$b;Lte/y5$c;)Lk22/a;", "utcTimeString", "N", "(Ljava/lang/String;)Ljava/lang/String;", GrowthMobileProviderImpl.MESSAGE, "L", "(Lte/d8$a;)Ljava/lang/String;", "O", "M", "(Lte/n9$a;)Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ky2.b1 */
/* loaded from: classes2.dex */
public final class C42387b1 {

    /* compiled from: MessageGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.MessageGroupKt$ShowInboundMessageGroup$2$1", m123675f = "MessageGroup.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ky2.b1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168133d;

        /* renamed from: e */
        public final /* synthetic */ VirtualAgentControlInboundMessageGroupFragment f168134e;

        /* renamed from: f */
        public final /* synthetic */ View f168135f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment, View view, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f168134e = virtualAgentControlInboundMessageGroupFragment;
            this.f168135f = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f168134e, this.f168135f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f168133d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f168134e.getEyebrow() != null) {
                View view = this.f168135f;
                String strM133505O = C42387b1.m133505O(this.f168134e.m225506b().get(0));
                if (strM133505O == null) {
                    strM133505O = "";
                }
                view.announceForAccessibility(strM133505O);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MessageGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.MessageGroupKt$ShowInboundMessageGroup$4$1", m123675f = "MessageGroup.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ky2.b1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168136d;

        /* renamed from: e */
        public final /* synthetic */ boolean f168137e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168138f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f168139g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1, C3143y c3143y, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f168137e = z14;
            this.f168138f = interfaceC53449i1;
            this.f168139g = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f168137e, this.f168138f, this.f168139g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f168136d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f168137e && this.f168138f.getValue().booleanValue()) {
                this.f168139g.m13095g();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MessageGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.MessageGroupKt$ShowOutboundMessageElementGroup$2$1", m123675f = "MessageGroup.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ky2.b1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168140d;

        /* renamed from: e */
        public final /* synthetic */ boolean f168141e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168142f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f168143g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1, C3143y c3143y, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f168141e = z14;
            this.f168142f = interfaceC53449i1;
            this.f168143g = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f168141e, this.f168142f, this.f168143g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f168140d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f168141e && this.f168142f.getValue().booleanValue()) {
                this.f168143g.m13095g();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MessageGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.MessageGroupKt$VacMessageRetry$2$1", m123675f = "MessageGroup.kt", m123676l = {366}, m123677m = "invokeSuspend")
    /* renamed from: ky2.b1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168144d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f168145e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3143y c3143y, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f168145e = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f168145e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f168144d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f168144d = 1;
                if (C84143y0.m264760b(200L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f168145e.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m133491A(List list, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String strM133503M = m133503M((VirtualAgentControlOutboundMessageElementGroupFragment.Message) list.get(0));
        if (strM133503M == null) {
            strM133503M = "";
        }
        C77035t.m241632d0(semantics, strM133503M);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m133492B(ActionSourceData actionSourceData) {
        Intrinsics.checkNotNullParameter(actionSourceData, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m133493C(VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment, Modifier modifier, List list, Function2 function2, Function1 function1, Function2 function22, Function1 function12, Function1 function13, Boolean bool, C78531p c78531p, boolean z14, InterfaceC53449i1 interfaceC53449i1, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m133531z(virtualAgentControlOutboundMessageElementGroupFragment, modifier, list, function2, function1, function22, function12, function13, bool, c78531p, z14, interfaceC53449i1, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m133494D(Modifier modifier, @NotNull String status, @NotNull final Function0<Unit> onRetry, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        String str;
        Modifier modifier3;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-892125810);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(status) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onRetry) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = status;
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-892125810, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacMessageRetry (MessageGroup.kt:336)");
            }
            interfaceC3048aMo12172C.mo12271u(-833966385);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C78532p0 c78532p0 = C78532p0.f321752a;
            final String str2 = c78532p0.m246595t() + c78532p0.m246596u();
            C18465v0.m46468a(status, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (AbstractC52073a.b.f208126f << 3), 60);
            str = status;
            if (Intrinsics.m123810e(str, c78532p0.m246595t())) {
                modifier3 = modifier5;
                Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(C1998d1.m7352o(modifier5, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), c3143y), false, null, 3, null);
                interfaceC3048aMo12172C.mo12271u(-833949860);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str2);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ky2.q0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C42387b1.m133495E(str2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C2711a4.m10603b(c78532p0.m246596u(), C2258n.m8471d(C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O2, 1, null), false, null, null, onRetry, 7, null), C18516a.f60310a.m46993Jo(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), C33519j.m99518h(C33519j.INSTANCE.m99529e()), 0L, 0, false, 0, 0, null, C72522f.f292892a.m228452G(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 100663296, 0, 64760);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-833933474);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new d(c3143y, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            } else {
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                modifier3 = modifier5;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final String str3 = str;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42387b1.m133496F(modifier4, str3, onRetry, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m133495E(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241644j0(semantics, C77022g.INSTANCE.m241424a());
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m133496F(Modifier modifier, String str, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133494D(modifier, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: H */
    public static final AttachmentData m133498H(VirtualAgentControlInboundFileMessageFragment.AttachmentMetadata attachmentMetadata, @NotNull VirtualAgentControlInboundFileMessageFragment.AttachmentLink attachmentLink) {
        Intrinsics.checkNotNullParameter(attachmentLink, "attachmentLink");
        if (attachmentMetadata == null) {
            String text = attachmentLink.getOnEGDSStandardLink().getText();
            String value = attachmentLink.getOnEGDSStandardLink().getAction().getResource().getOnURI().getValue();
            boolean useRelativePath = attachmentLink.getOnEGDSStandardLink().getAction().getUseRelativePath();
            String accessibility = attachmentLink.getOnEGDSStandardLink().getAction().getAccessibility();
            return new AttachmentData(text, "", value, useRelativePath, null, false, accessibility == null ? "" : accessibility, 48, null);
        }
        String name = attachmentMetadata.getOnVirtualAgentControlAttachmentData().getName();
        String value2 = attachmentLink.getOnEGDSStandardLink().getAction().getResource().getOnURI().getValue();
        String mediaType = attachmentMetadata.getOnVirtualAgentControlAttachmentData().getMediaType();
        boolean useRelativePath2 = attachmentLink.getOnEGDSStandardLink().getAction().getUseRelativePath();
        String accessibility2 = attachmentLink.getOnEGDSStandardLink().getAction().getAccessibility();
        return new AttachmentData(name, mediaType, value2, useRelativePath2, null, false, accessibility2 == null ? "" : accessibility2, 48, null);
    }

    /* renamed from: I */
    public static final AttachmentData m133499I(VirtualAgentControlFileItemFragment.AttachmentLink attachmentLink, VirtualAgentControlFileItemFragment.AttachmentMetadata attachmentMetadata) {
        if (attachmentMetadata == null) {
            String text = attachmentLink.getOnEGDSStandardLink().getText();
            String value = attachmentLink.getOnEGDSStandardLink().getAction().getResource().getOnURI().getValue();
            boolean useRelativePath = attachmentLink.getOnEGDSStandardLink().getAction().getUseRelativePath();
            String accessibility = attachmentLink.getOnEGDSStandardLink().getAction().getAccessibility();
            return new AttachmentData(text, "", value, useRelativePath, null, false, accessibility == null ? "" : accessibility, 48, null);
        }
        String name = attachmentMetadata.getName();
        String value2 = attachmentLink.getOnEGDSStandardLink().getAction().getResource().getOnURI().getValue();
        String mediaType = attachmentMetadata.getMediaType();
        boolean useRelativePath2 = attachmentLink.getOnEGDSStandardLink().getAction().getUseRelativePath();
        String accessibility2 = attachmentLink.getOnEGDSStandardLink().getAction().getAccessibility();
        return new AttachmentData(name, mediaType, value2, useRelativePath2, null, false, accessibility2 == null ? "" : accessibility2, 48, null);
    }

    @NotNull
    /* renamed from: J */
    public static final List<AbstractC42403e> m133500J(@NotNull List<VirtualAgentControlInboundMessageGroupFragment.Message> messagesLeft, @NotNull List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> messagesRight) {
        ArrayList arrayList;
        Object attachment;
        VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlAttachmentData onVirtualAgentControlAttachmentData;
        Intrinsics.checkNotNullParameter(messagesLeft, "messagesLeft");
        Intrinsics.checkNotNullParameter(messagesRight, "messagesRight");
        List<AbstractC42403e> listM123527n = C41063f.m123527n();
        Iterator<T> it = messagesLeft.iterator();
        while (true) {
            ArrayList arrayList2 = null;
            if (!it.hasNext()) {
                break;
            }
            VirtualAgentControlInboundMessageGroupFragment.Message message = (VirtualAgentControlInboundMessageGroupFragment.Message) it.next();
            VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragment = message.getVirtualAgentControlInboundMessageFragment().getVirtualAgentControlInboundTextMessageFragment();
            if (virtualAgentControlInboundTextMessageFragment != null) {
                listM123527n = CollectionsKt.m123320W0(listM123527n, new AbstractC42403e.Standard(virtualAgentControlInboundTextMessageFragment.getPrimary(), virtualAgentControlInboundTextMessageFragment.getMetadata().getOnVirtualAgentControlMessageMetadata().getMessageId(), virtualAgentControlInboundTextMessageFragment.getAvatar()));
            }
            VirtualAgentControlInboundDynamicCardMessageFragment virtualAgentControlInboundDynamicCardMessageFragment = message.getVirtualAgentControlInboundMessageFragment().getVirtualAgentControlInboundDynamicCardMessageFragment();
            if (virtualAgentControlInboundDynamicCardMessageFragment != null) {
                listM123527n = CollectionsKt.m123320W0(listM123527n, new AbstractC42403e.DynamicCard(virtualAgentControlInboundDynamicCardMessageFragment.getMetadata().getOnVirtualAgentControlMessageMetadata().getMessageId(), virtualAgentControlInboundDynamicCardMessageFragment, virtualAgentControlInboundDynamicCardMessageFragment.getAvatar(), virtualAgentControlInboundDynamicCardMessageFragment.getAccessibilityLabel()));
            }
            VirtualAgentControlInboundFileMessageFragment virtualAgentControlInboundFileMessageFragment = message.getVirtualAgentControlInboundMessageFragment().getVirtualAgentControlInboundFileMessageFragment();
            if (virtualAgentControlInboundFileMessageFragment != null) {
                VirtualAgentControlInboundFileMessageFragment.Avatar avatar = virtualAgentControlInboundFileMessageFragment.getAvatar();
                List<VirtualAgentControlInboundFileMessageFragment.AttachmentList> listM225651a = virtualAgentControlInboundFileMessageFragment.m225651a();
                if (listM225651a != null) {
                    List<VirtualAgentControlInboundFileMessageFragment.AttachmentList> list = listM225651a;
                    ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                    for (VirtualAgentControlInboundFileMessageFragment.AttachmentList attachmentList : list) {
                        String text = attachmentList.getOnVirtualAgentControlFileItem().getAttachmentLink().getOnEGDSStandardLink().getText();
                        AttachmentData attachmentDataM133498H = m133498H(attachmentList.getOnVirtualAgentControlFileItem().getAttachmentMetadata(), attachmentList.getOnVirtualAgentControlFileItem().getAttachmentLink());
                        VirtualAgentControlInboundFileMessageFragment.AttachmentMetadata attachmentMetadata = attachmentList.getOnVirtualAgentControlFileItem().getAttachmentMetadata();
                        arrayList3.add(new AbstractC42403e.Attachment(text, attachmentDataM133498H, (attachmentMetadata == null || (onVirtualAgentControlAttachmentData = attachmentMetadata.getOnVirtualAgentControlAttachmentData()) == null) ? null : onVirtualAgentControlAttachmentData.getUniqueAttachmentId(), avatar));
                    }
                    arrayList2 = arrayList3;
                }
                if (arrayList2 != null) {
                    listM123527n = CollectionsKt.m123320W0(listM123527n, new AbstractC42403e.Attachments(arrayList2));
                }
            }
        }
        for (VirtualAgentControlOutboundMessageElementGroupFragment.Message message2 : messagesRight) {
            VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment = message2.getVirtualAgentControlOutboundTextMessageElementFragment();
            if (virtualAgentControlOutboundTextMessageElementFragment != null) {
                listM123527n = CollectionsKt.m123320W0(listM123527n, new AbstractC42403e.Standard(virtualAgentControlOutboundTextMessageElementFragment.getPrimary(), virtualAgentControlOutboundTextMessageElementFragment.getMetadata().getMessageId(), null, 4, null));
            }
            VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment = message2.getVirtualAgentControlOutboundFileMessageElementFragment();
            if (virtualAgentControlOutboundFileMessageElementFragment != null) {
                List<VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList> listM225797a = virtualAgentControlOutboundFileMessageElementFragment.m225797a();
                if (listM225797a != null) {
                    List<VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList> list2 = listM225797a;
                    arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                    for (VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList attachmentList2 : list2) {
                        VirtualAgentControlFileItemFragment.Icon icon = attachmentList2.getVirtualAgentControlFileItemFragment().getAttachmentLink().getOnEGDSStandardLink().getIcon();
                        if (Intrinsics.m123810e(icon != null ? icon.getId() : null, "upload_attachment")) {
                            String text2 = attachmentList2.getVirtualAgentControlFileItemFragment().getAttachmentLink().getOnEGDSStandardLink().getText();
                            AttachmentData attachmentDataM133499I = m133499I(attachmentList2.getVirtualAgentControlFileItemFragment().getAttachmentLink(), attachmentList2.getVirtualAgentControlFileItemFragment().getAttachmentMetadata());
                            VirtualAgentControlFileItemFragment.AttachmentMetadata attachmentMetadata2 = attachmentList2.getVirtualAgentControlFileItemFragment().getAttachmentMetadata();
                            attachment = new AbstractC42403e.Upload(text2, attachmentDataM133499I, attachmentMetadata2 != null ? attachmentMetadata2.getUniqueAttachmentId() : null);
                        } else {
                            String text3 = attachmentList2.getVirtualAgentControlFileItemFragment().getAttachmentLink().getOnEGDSStandardLink().getText();
                            AttachmentData attachmentDataM133499I2 = m133499I(attachmentList2.getVirtualAgentControlFileItemFragment().getAttachmentLink(), attachmentList2.getVirtualAgentControlFileItemFragment().getAttachmentMetadata());
                            VirtualAgentControlFileItemFragment.AttachmentMetadata attachmentMetadata3 = attachmentList2.getVirtualAgentControlFileItemFragment().getAttachmentMetadata();
                            attachment = new AbstractC42403e.Attachment(text3, attachmentDataM133499I2, attachmentMetadata3 != null ? attachmentMetadata3.getUniqueAttachmentId() : null, null, 8, null);
                        }
                        arrayList.add(attachment);
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    listM123527n = CollectionsKt.m123320W0(listM123527n, new AbstractC42403e.Uploads(arrayList));
                }
            }
        }
        return listM123527n;
    }

    /* renamed from: K */
    public static /* synthetic */ List m133501K(List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = C41063f.m123527n();
        }
        if ((i14 & 2) != 0) {
            list2 = C41063f.m123527n();
        }
        return m133500J(list, list2);
    }

    /* renamed from: L */
    public static final String m133502L(VirtualAgentControlInboundMessageGroupFragment.Message message) {
        VirtualAgentControlInboundFileMessageFragment.Metadata metadata;
        VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata;
        VirtualAgentControlInboundDynamicCardMessageFragment.Metadata metadata2;
        VirtualAgentControlInboundDynamicCardMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata2;
        VirtualAgentControlInboundTextMessageFragment.Metadata metadata3;
        VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata3;
        String messageContextAccessibilityLabel;
        VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragment = message.getVirtualAgentControlInboundMessageFragment().getVirtualAgentControlInboundTextMessageFragment();
        if (virtualAgentControlInboundTextMessageFragment != null && (metadata3 = virtualAgentControlInboundTextMessageFragment.getMetadata()) != null && (onVirtualAgentControlMessageMetadata3 = metadata3.getOnVirtualAgentControlMessageMetadata()) != null && (messageContextAccessibilityLabel = onVirtualAgentControlMessageMetadata3.getMessageContextAccessibilityLabel()) != null) {
            return messageContextAccessibilityLabel;
        }
        VirtualAgentControlInboundDynamicCardMessageFragment virtualAgentControlInboundDynamicCardMessageFragment = message.getVirtualAgentControlInboundMessageFragment().getVirtualAgentControlInboundDynamicCardMessageFragment();
        String messageContextAccessibilityLabel2 = (virtualAgentControlInboundDynamicCardMessageFragment == null || (metadata2 = virtualAgentControlInboundDynamicCardMessageFragment.getMetadata()) == null || (onVirtualAgentControlMessageMetadata2 = metadata2.getOnVirtualAgentControlMessageMetadata()) == null) ? null : onVirtualAgentControlMessageMetadata2.getMessageContextAccessibilityLabel();
        if (messageContextAccessibilityLabel2 != null) {
            return messageContextAccessibilityLabel2;
        }
        VirtualAgentControlInboundFileMessageFragment virtualAgentControlInboundFileMessageFragment = message.getVirtualAgentControlInboundMessageFragment().getVirtualAgentControlInboundFileMessageFragment();
        if (virtualAgentControlInboundFileMessageFragment == null || (metadata = virtualAgentControlInboundFileMessageFragment.getMetadata()) == null || (onVirtualAgentControlMessageMetadata = metadata.getOnVirtualAgentControlMessageMetadata()) == null) {
            return null;
        }
        return onVirtualAgentControlMessageMetadata.getMessageContextAccessibilityLabel();
    }

    /* renamed from: M */
    public static final String m133503M(VirtualAgentControlOutboundMessageElementGroupFragment.Message message) {
        VirtualAgentControlOutboundFileMessageElementFragment.Metadata metadata;
        VirtualAgentControlOutboundTextMessageElementFragment.Metadata metadata2;
        String messageContextAccessibilityLabel;
        VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment = message.getVirtualAgentControlOutboundTextMessageElementFragment();
        if (virtualAgentControlOutboundTextMessageElementFragment != null && (metadata2 = virtualAgentControlOutboundTextMessageElementFragment.getMetadata()) != null && (messageContextAccessibilityLabel = metadata2.getMessageContextAccessibilityLabel()) != null) {
            return messageContextAccessibilityLabel;
        }
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment = message.getVirtualAgentControlOutboundFileMessageElementFragment();
        if (virtualAgentControlOutboundFileMessageElementFragment == null || (metadata = virtualAgentControlOutboundFileMessageElementFragment.getMetadata()) == null) {
            return null;
        }
        return metadata.getMessageContextAccessibilityLabel();
    }

    /* renamed from: N */
    public static final String m133504N(String str) {
        try {
            return Instant.parse(str).atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("h:mm a", Locale.getDefault()));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: O */
    public static final String m133505O(VirtualAgentControlInboundMessageGroupFragment.Message message) {
        VirtualAgentControlInboundFileMessageFragment.Metadata metadata;
        VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata;
        VirtualAgentControlInboundDynamicCardMessageFragment.Metadata metadata2;
        VirtualAgentControlInboundDynamicCardMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata2;
        VirtualAgentControlInboundTextMessageFragment.Metadata metadata3;
        VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata3;
        String newMessageAccessibilityAnnouncement;
        VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragment = message.getVirtualAgentControlInboundMessageFragment().getVirtualAgentControlInboundTextMessageFragment();
        if (virtualAgentControlInboundTextMessageFragment != null && (metadata3 = virtualAgentControlInboundTextMessageFragment.getMetadata()) != null && (onVirtualAgentControlMessageMetadata3 = metadata3.getOnVirtualAgentControlMessageMetadata()) != null && (newMessageAccessibilityAnnouncement = onVirtualAgentControlMessageMetadata3.getNewMessageAccessibilityAnnouncement()) != null) {
            return newMessageAccessibilityAnnouncement;
        }
        VirtualAgentControlInboundDynamicCardMessageFragment virtualAgentControlInboundDynamicCardMessageFragment = message.getVirtualAgentControlInboundMessageFragment().getVirtualAgentControlInboundDynamicCardMessageFragment();
        String newMessageAccessibilityAnnouncement2 = (virtualAgentControlInboundDynamicCardMessageFragment == null || (metadata2 = virtualAgentControlInboundDynamicCardMessageFragment.getMetadata()) == null || (onVirtualAgentControlMessageMetadata2 = metadata2.getOnVirtualAgentControlMessageMetadata()) == null) ? null : onVirtualAgentControlMessageMetadata2.getNewMessageAccessibilityAnnouncement();
        if (newMessageAccessibilityAnnouncement2 != null) {
            return newMessageAccessibilityAnnouncement2;
        }
        VirtualAgentControlInboundFileMessageFragment virtualAgentControlInboundFileMessageFragment = message.getVirtualAgentControlInboundMessageFragment().getVirtualAgentControlInboundFileMessageFragment();
        if (virtualAgentControlInboundFileMessageFragment == null || (metadata = virtualAgentControlInboundFileMessageFragment.getMetadata()) == null || (onVirtualAgentControlMessageMetadata = metadata.getOnVirtualAgentControlMessageMetadata()) == null) {
            return null;
        }
        return onVirtualAgentControlMessageMetadata.getNewMessageAccessibilityAnnouncement();
    }

    /* renamed from: o */
    public static final void m133520o(final String str, List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> list, final Function2<? super String, ? super List<? extends Uri>, Unit> function2, final Function1<? super VirtualAgentControlMessageInput, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> list2;
        final VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment;
        VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList attachmentList;
        VirtualAgentControlFileItemFragment virtualAgentControlFileItemFragment;
        VirtualAgentControlFileItemFragment.AttachmentLink attachmentLink;
        VirtualAgentControlFileItemFragment.OnEGDSStandardLink onEGDSStandardLink;
        VirtualAgentControlFileItemFragment.Action action;
        VirtualAgentControlFileItemFragment.Resource resource;
        VirtualAgentControlFileItemFragment.OnURI onURI;
        VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList attachmentList2;
        VirtualAgentControlFileItemFragment virtualAgentControlFileItemFragment2;
        VirtualAgentControlFileItemFragment.AttachmentLink attachmentLink2;
        VirtualAgentControlFileItemFragment.OnEGDSStandardLink onEGDSStandardLink2;
        VirtualAgentControlFileItemFragment.Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1803367220);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            list2 = list;
            i15 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 32 : 16;
        } else {
            list2 = list;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1803367220, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.CreateMessageRetryRow (MessageGroup.kt:295)");
            }
            VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment2 = ((VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123304G0(list2)).getVirtualAgentControlOutboundFileMessageElementFragment();
            interfaceC3048aMo12172C.mo12271u(686464252);
            if (virtualAgentControlOutboundFileMessageElementFragment2 != null) {
                interfaceC3048aMo12172C.mo12271u(686464680);
                List<VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList> listM225797a = virtualAgentControlOutboundFileMessageElementFragment2.m225797a();
                final String value = null;
                if (Intrinsics.m123810e((listM225797a == null || (attachmentList2 = (VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList) CollectionsKt.m123304G0(listM225797a)) == null || (virtualAgentControlFileItemFragment2 = attachmentList2.getVirtualAgentControlFileItemFragment()) == null || (attachmentLink2 = virtualAgentControlFileItemFragment2.getAttachmentLink()) == null || (onEGDSStandardLink2 = attachmentLink2.getOnEGDSStandardLink()) == null || (icon = onEGDSStandardLink2.getIcon()) == null) ? null : icon.getId(), "upload_attachment") && (virtualAgentControlOutboundFileMessageElementFragment = ((VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123304G0(list2)).getVirtualAgentControlOutboundFileMessageElementFragment()) != null) {
                    List<VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList> listM225797a2 = virtualAgentControlOutboundFileMessageElementFragment.m225797a();
                    if (listM225797a2 != null && (attachmentList = (VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList) CollectionsKt.m123304G0(listM225797a2)) != null && (virtualAgentControlFileItemFragment = attachmentList.getVirtualAgentControlFileItemFragment()) != null && (attachmentLink = virtualAgentControlFileItemFragment.getAttachmentLink()) != null && (onEGDSStandardLink = attachmentLink.getOnEGDSStandardLink()) != null && (action = onEGDSStandardLink.getAction()) != null && (resource = action.getResource()) != null && (onURI = resource.getOnURI()) != null) {
                        value = onURI.getValue();
                    }
                    interfaceC3048aMo12172C.mo12271u(-824379891);
                    if (value != null) {
                        interfaceC3048aMo12172C.mo12271u(886141977);
                        boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(virtualAgentControlOutboundFileMessageElementFragment) | interfaceC3048aMo12172C.mo12268t(value);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: ky2.a1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C42387b1.m133521p(function2, virtualAgentControlOutboundFileMessageElementFragment, value);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        m133494D(null, str, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 << 3) & 112, 1);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            final VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment = ((VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123304G0(list2)).getVirtualAgentControlOutboundTextMessageElementFragment();
            if (virtualAgentControlOutboundTextMessageElementFragment != null) {
                interfaceC3048aMo12172C.mo12271u(-824360906);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(virtualAgentControlOutboundTextMessageElementFragment) | ((i15 & 7168) == 2048);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ky2.o0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C42387b1.m133522q(virtualAgentControlOutboundTextMessageElementFragment, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m133494D(null, str, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 << 3) & 112, 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42387b1.m133523r(str, list2, function2, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m133521p(Function2 function2, VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment, String str) {
        function2.invoke(virtualAgentControlOutboundFileMessageElementFragment.getMetadata().getMessageId(), C41062e.m123518e(Uri.parse(str)));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m133522q(VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment, Function1 function1) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        function1.invoke(new VirtualAgentControlMessageInput(null, null, null, null, null, null, companion.m146519c(null), companion.m146519c(virtualAgentControlOutboundTextMessageElementFragment.getPrimary()), virtualAgentControlOutboundTextMessageElementFragment.getMetadata().getMessageId(), 63, null));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m133523r(String str, List list, Function2 function2, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133520o(str, list, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:301:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014c  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133524s(@org.jetbrains.annotations.NotNull final p618te.VirtualAgentControlInboundMessageGroupFragment r53, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r54, final vx2.AbstractC78528n0 r55, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r56, java.util.List<p699wb.VirtualAgentControlChatbotPopupQuery.Child> r57, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, k22.DownloadStatusObserver> r58, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super k22.AttachmentData, kotlin.Unit> r59, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.ActionSourceData, kotlin.Unit> r60, final java.lang.Boolean r61, @org.jetbrains.annotations.NotNull final vx2.C78531p r62, boolean r63, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r64, boolean r65, java.lang.Boolean r66, androidx.compose.runtime.InterfaceC3048a r67, final int r68, final int r69, final int r70) {
        /*
            Method dump skipped, instructions count: 1954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42387b1.m133524s(te.d8, androidx.compose.ui.Modifier, vx2.n0, n0.i1, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, java.lang.Boolean, vx2.p, boolean, n0.i1, boolean, java.lang.Boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m133525t(VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment, Modifier modifier, AbstractC78528n0 abstractC78528n0, InterfaceC53449i1 interfaceC53449i1, List list, Function1 function1, Function2 function2, Function1 function12, Boolean bool, C78531p c78531p, boolean z14, InterfaceC53449i1 interfaceC53449i12, boolean z15, Boolean bool2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m133524s(virtualAgentControlInboundMessageGroupFragment, modifier, abstractC78528n0, interfaceC53449i1, list, function1, function2, function12, bool, c78531p, z14, interfaceC53449i12, z15, bool2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final UploadStatusObserver m133526u(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new UploadStatusObserver(null, null, 3, null);
    }

    /* renamed from: v */
    public static final Unit m133527v(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m133528w(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C78532p0.f321752a.m246599x(str));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m133529x(List list, String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String strM133502L = m133502L((VirtualAgentControlInboundMessageGroupFragment.Message) list.get(0));
        if (strM133502L != null) {
            str = strM133502L;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m133530y(VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment, Modifier modifier, AbstractC78528n0 abstractC78528n0, InterfaceC53449i1 interfaceC53449i1, List list, Function1 function1, Function2 function2, Function1 function12, Boolean bool, C78531p c78531p, boolean z14, InterfaceC53449i1 interfaceC53449i12, boolean z15, Boolean bool2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m133524s(virtualAgentControlInboundMessageGroupFragment, modifier, abstractC78528n0, interfaceC53449i1, list, function1, function2, function12, bool, c78531p, z14, interfaceC53449i12, z15, bool2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0146  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133531z(@org.jetbrains.annotations.NotNull final p618te.VirtualAgentControlOutboundMessageElementGroupFragment r37, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r38, java.util.List<p699wb.VirtualAgentControlChatbotPopupQuery.Child> r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super k22.AttachmentData, kotlin.Unit> r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.VirtualAgentControlMessageInput, kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.List<? extends android.net.Uri>, kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver> r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, k22.DownloadStatusObserver> r44, java.lang.Boolean r45, @org.jetbrains.annotations.NotNull final vx2.C78531p r46, boolean r47, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53449i1<java.lang.Boolean> r48, boolean r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42387b1.m133531z(te.n9, androidx.compose.ui.Modifier, java.util.List, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.Boolean, vx2.p, boolean, n0.i1, boolean, androidx.compose.runtime.a, int, int, int):void");
    }
}
