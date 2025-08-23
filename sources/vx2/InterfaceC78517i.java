package vx2;

import android.content.Context;
import android.net.Uri;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver;
import ix2.InterfaceC35731n;
import java.util.List;
import k22.AttachmentData;
import k22.DownloadStatusObserver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ma.AbstractC46506w0;
import md0.ConversationContextInput;
import md0.GraphQLPairInput;
import md0.VirtualAgentControlMessageInput;
import org.jetbrains.annotations.NotNull;
import p618te.VacChatConfigFragment;
import p618te.VacMenuItemAction;

/* compiled from: ChatModel.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\u00032\u0014\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010\"\u001a\u00020\u00032\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0003H&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0003H&¢\u0006\u0004\b)\u0010(J)\u0010/\u001a\u00020\u00032\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010-H&¢\u0006\u0004\b/\u00100J)\u00103\u001a\u00020\u00032\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u0011H&¢\u0006\u0004\b3\u00104R\u001c\u0010:\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010@\u001a\u00020;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010F\u001a\u00020A8&@&X¦\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010L\u001a\u00020G8&@&X¦\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010R\u001a\u00020M8&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u001e\u0010^\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001c\u0010d\u001a\u00020_8&@&X¦\u000e¢\u0006\f\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010\f¨\u0006i"}, m122960d2 = {"Lvx2/i;", "", "Lkotlin/Function0;", "", "onSuccess", "r2", "(Lkotlin/jvm/functions/Function0;)V", "Lma/w0;", "", "Lmd0/df1;", "conversationHistoryAttributes", "u1", "(Lma/w0;)V", "Lmd0/u25;", "messageInput", "I0", "(Lmd0/u25;)V", "", "id", "Lk22/a;", "attachmentData", "Lix2/n;", "tracker", "C1", "(Ljava/lang/String;Lk22/a;Lix2/n;)V", "Lk22/c;", "d", "(Ljava/lang/String;)Lk22/c;", "Lvx2/a;", "actionSourceData", "X2", "(Lvx2/a;)V", "Landroid/net/Uri;", "fileList", "w0", "(Ljava/util/List;Ljava/lang/String;Lix2/n;)V", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "a1", "(Ljava/lang/String;)Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "F2", "()V", "g0", "Landroid/content/Context;", "appContext", "conversationType", "Lte/x3;", "action", "Y1", "(Landroid/content/Context;Ljava/lang/String;Lte/x3;)V", "Lte/y1$c;", "notificationConfig", "Q2", "(Lte/y1$c;Landroid/content/Context;Ljava/lang/String;)V", "Lvx2/p;", "i1", "()Lvx2/p;", "setChatWindowStates", "(Lvx2/p;)V", "chatWindowStates", "Lvx2/f;", "K0", "()Lvx2/f;", "setChatFooterStates", "(Lvx2/f;)V", "chatFooterStates", "Lvx2/h;", "v0", "()Lvx2/h;", "setChatHeaderState", "(Lvx2/h;)V", "chatHeaderState", "Lvx2/q;", "e2", "()Lvx2/q;", "setChatWindowUIQueryStates", "(Lvx2/q;)V", "chatWindowUIQueryStates", "Lvx2/d0;", "d0", "()Lvx2/d0;", "setChatParticipantStates", "(Lvx2/d0;)V", "chatParticipantStates", "getTrackingProvider", "()Lix2/n;", "trackingProvider", "Lmd0/x40;", "e", "()Lmd0/x40;", "conversationContextInput", "s2", "()Ljava/lang/String;", "setDuaId", "(Ljava/lang/String;)V", "duaId", "Lvx2/s;", "n1", "()Lvx2/s;", "setConversationConfigs", "(Lvx2/s;)V", "conversationConfigs", "h", "()Lma/w0;", "setBuildVersion", "buildVersion", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.i */
/* loaded from: classes2.dex */
public interface InterfaceC78517i {
    /* renamed from: C1 */
    void mo218986C1(@NotNull String id4, @NotNull AttachmentData attachmentData, @NotNull InterfaceC35731n tracker);

    /* renamed from: F2 */
    void mo218990F2();

    /* renamed from: I0 */
    void mo114994I0(@NotNull VirtualAgentControlMessageInput messageInput);

    @NotNull
    /* renamed from: K0 */
    C78511f getChatFooterStates();

    /* renamed from: Q2 */
    void mo219001Q2(VacChatConfigFragment.NotificationConfig notificationConfig, @NotNull Context appContext, @NotNull String conversationType);

    /* renamed from: X2 */
    void mo219003X2(@NotNull ActionSourceData actionSourceData);

    /* renamed from: Y1 */
    void mo219005Y1(@NotNull Context appContext, @NotNull String conversationType, VacMenuItemAction action);

    @NotNull
    /* renamed from: a1 */
    UploadStatusObserver mo219008a1(@NotNull String id4);

    @NotNull
    /* renamed from: d */
    DownloadStatusObserver mo219011d(@NotNull String id4);

    @NotNull
    /* renamed from: d0 */
    C78508d0 getChatParticipantStates();

    @NotNull
    /* renamed from: e */
    ConversationContextInput getConversationContextInput();

    @NotNull
    /* renamed from: e2 */
    C78533q getChatWindowUIQueryStates();

    /* renamed from: g0 */
    void mo219018g0();

    @NotNull
    InterfaceC35731n getTrackingProvider();

    @NotNull
    /* renamed from: h */
    AbstractC46506w0<String> mo219020h();

    @NotNull
    /* renamed from: i1 */
    C78531p getChatWindowStates();

    @NotNull
    /* renamed from: n1 */
    ConversationConfigs getConversationConfigs();

    /* renamed from: r2 */
    void mo219033r2(@NotNull Function0<Unit> onSuccess);

    /* renamed from: s2 */
    String getDuaId();

    /* renamed from: u1 */
    void mo219038u1(@NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> conversationHistoryAttributes);

    @NotNull
    /* renamed from: v0 */
    C78515h getChatHeaderState();

    /* renamed from: w0 */
    void mo219040w0(@NotNull List<? extends Uri> fileList, String id4, @NotNull InterfaceC35731n tracker);
}
