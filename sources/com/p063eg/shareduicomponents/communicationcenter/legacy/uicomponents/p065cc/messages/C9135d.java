package com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages;

import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4095g1;
import as1.AnalyticsUiState;
import as1.InterfaceC5358a;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import bk0.ViewMetadata;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleRequest;
import com.google.android.gms.common.internal.ImagesContract;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.C9135d;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.InterfaceC9134c;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.MessageUiState;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import ds1.EnumC23086n;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jg1.CommunicationCenterConversationsListQuery;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.Banner;
import lg1.CommunicationCenterConversationCard;
import lg1.CommunicationCenterConversationsList;
import lg1.CommunicationCenterTripCollaborationConversationCard;
import ls1.C45138b;
import ls1.C45140d;
import ls1.C45141e;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import sz2.InterfaceC71247a;
import tr1.C74043a;
import tz2.AbstractC74583o;
import ur1.C76257d;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vr1.C78270g;
import w12.EnumC78671a;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: MessagesViewModel.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0003B\\]B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&J-\u0010.\u001a\u00020-2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010/J'\u00103\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001022\u0006\u00101\u001a\u0002002\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b3\u00104J'\u00107\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001022\u000e\u00106\u001a\n\u0012\u0004\u0012\u000205\u0018\u000102H\u0002¢\u0006\u0004\b7\u00108J'\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001022\u000e\u00106\u001a\n\u0012\u0004\u0012\u000209\u0018\u000102H\u0002¢\u0006\u0004\b:\u00108J\u0017\u0010=\u001a\u00020\u00142\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00142\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b?\u0010>J\u0017\u0010A\u001a\u00020\u00142\u0006\u0010@\u001a\u00020;H\u0002¢\u0006\u0004\bA\u0010>R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020)0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020+0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010NR\u0016\u0010T\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020-0U8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y¨\u0006^"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d;", "Landroidx/lifecycle/d1;", "Las1/a;", "La03/n;", "Ljg1/b$d;", "sharedUIViewModel", "Lur1/d;", "clickProvider", "Ltz2/o;", "experimentProvider", "Ltr1/a;", "analytics", "Lvj0/d;", "signalProvider", "<init>", "(La03/n;Lur1/d;Ltz2/o;Ltr1/a;Lvj0/d;)V", "Ljg1/b;", "query", "Lbk0/d;", "viewMetadata", "", "I3", "(Ljg1/b;Lbk0/d;)V", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;", "item", "", "isExpandedView", "z3", "(Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;Z)V", "Lsz2/a$a;", "source", "B3", "(Lsz2/a$a;)V", "C3", "()V", "H3", "(Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;)V", "D3", "(Lvj0/d;)V", "Luz2/d$c;", "result", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$d;", ImagesContract.LOCAL, "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$c;", "external", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;", "A3", "(Luz2/d$c;Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$d;Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$c;)Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;", "Ljg1/b$b;", "data", "", "x3", "(Ljg1/b$b;Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$d;)Ljava/util/List;", "Llg1/i1$e;", C20312i.f69494e, "v3", "(Ljava/util/List;)Ljava/util/List;", "Llg1/i1$c;", "w3", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "y3", "(Ljava/lang/String;)V", "J3", "triggerMessageId", "u3", "d", "La03/n;", "e", "Lur1/d;", PhoneLaunchActivity.TAG, "Ltz2/o;", "g", "Ltr1/a;", "getAnalytics", "()Ltr1/a;", "Law3/e0;", "h", "Law3/e0;", ModuleRequest.JSON_PROPERTY_LOCAL_STATE, "i", "externalState", "j", "Z", "forceUpdate", "Law3/s0;", "k", "Law3/s0;", "getUiState", "()Law3/s0;", "uiState", "l", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.d */
/* loaded from: classes18.dex */
public final class C9135d extends AbstractC4086d1 implements InterfaceC5358a {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: m */
    public static final int f44989m = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<CommunicationCenterConversationsListQuery.Data> sharedUIViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C76257d clickProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C74043a analytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<MessagesInternalState> localState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<MessagesExternalState> externalState;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean forceUpdate;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<InterfaceC9134c> uiState;

    /* compiled from: MessagesViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesViewModel$1", m123675f = "MessagesViewModel.kt", m123676l = {202}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44998d;

        /* compiled from: MessagesViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.d$a$a, reason: collision with other inner class name */
        public static final class C89377a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C9135d f45000d;

            public C89377a(C9135d c9135d) {
                this.f45000d = c9135d;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<CommunicationCenterConversationsListQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object value;
                MessagesExternalState messagesExternalState;
                if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    InterfaceC5597e0 interfaceC5597e0 = this.f45000d.externalState;
                    do {
                        value = interfaceC5597e0.getValue();
                        messagesExternalState = (MessagesExternalState) value;
                    } while (!interfaceC5597e0.compareAndSet(value, messagesExternalState.m36043a(abstractC76863d, messagesExternalState.getCounter() + 1)));
                    this.f45000d.forceUpdate = true;
                }
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C9135d.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44998d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 state = C9135d.this.sharedUIViewModel.getState();
                C89377a c89377a = new C89377a(C9135d.this);
                this.f44998d = 1;
                if (state.collect(c89377a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MessagesViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$b;", "", "<init>", "()V", "Llg1/i1;", "Lke/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llg1/i1;)Lke/n;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.d$b, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: MessagesViewModel.kt */
        @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0010*\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$b$a;", "Landroidx/lifecycle/g1$d;", "La03/n;", "Ljg1/b$d;", "sharedUIViewModel", "Lur1/d;", "clickProvider", "Ltr1/a;", "analytics", "Ltz2/o;", "experimentProvider", "Lvj0/d;", "signalProvider", "<init>", "(La03/n;Lur1/d;Ltr1/a;Ltz2/o;Lvj0/d;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "Lw4/a;", "extras", "create", "(Ljava/lang/Class;Lw4/a;)Landroidx/lifecycle/d1;", "b", "La03/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lur1/d;", "d", "Ltr1/a;", "e", "Ltz2/o;", PhoneLaunchActivity.TAG, "Lvj0/d;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.d$b$a */
        public static final class a extends C4095g1.d {

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC0087n<CommunicationCenterConversationsListQuery.Data> sharedUIViewModel;

            /* renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final C76257d clickProvider;

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final C74043a analytics;

            /* renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final AbstractC74583o experimentProvider;

            /* renamed from: f, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC77835d signalProvider;

            public a(@NotNull InterfaceC0087n<CommunicationCenterConversationsListQuery.Data> sharedUIViewModel, @NotNull C76257d clickProvider, @NotNull C74043a analytics, @NotNull AbstractC74583o experimentProvider, @NotNull InterfaceC77835d signalProvider) {
                Intrinsics.checkNotNullParameter(sharedUIViewModel, "sharedUIViewModel");
                Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
                Intrinsics.checkNotNullParameter(analytics, "analytics");
                Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
                Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
                this.sharedUIViewModel = sharedUIViewModel;
                this.clickProvider = clickProvider;
                this.analytics = analytics;
                this.experimentProvider = experimentProvider;
                this.signalProvider = signalProvider;
            }

            @Override // androidx.view.C4095g1.d, androidx.view.C4095g1.c
            @NotNull
            public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass, @NotNull AbstractC78835a extras) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                Intrinsics.checkNotNullParameter(extras, "extras");
                return new C9135d(this.sharedUIViewModel, this.clickProvider, this.experimentProvider, this.analytics, this.signalProvider);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ClientSideImpressionEventAnalytics m36042a(@NotNull CommunicationCenterConversationsList communicationCenterConversationsList) {
            CommunicationCenterConversationsList.ImpressionAnalytic impressionAnalytic;
            Intrinsics.checkNotNullParameter(communicationCenterConversationsList, "<this>");
            List<CommunicationCenterConversationsList.ImpressionAnalytic> listM137907g = communicationCenterConversationsList.m137907g();
            if (listM137907g == null || (impressionAnalytic = (CommunicationCenterConversationsList.ImpressionAnalytic) CollectionsKt.firstOrNull(listM137907g)) == null) {
                return null;
            }
            return impressionAnalytic.getClientSideImpressionEventAnalytics();
        }

        public Companion() {
        }
    }

    /* compiled from: MessagesViewModel.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$c;", "", "Luz2/d;", "Ljg1/b$d;", "queryResult", "", "counter", "<init>", "(Luz2/d;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luz2/d;I)Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$c;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Luz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Luz2/d;", "b", "I", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.d$c, reason: from toString */
    public static final /* data */ class MessagesExternalState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<CommunicationCenterConversationsListQuery.Data> queryResult;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int counter;

        /* JADX WARN: Multi-variable type inference failed */
        public MessagesExternalState() {
            this(null, 0, 3, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final MessagesExternalState m36043a(@NotNull AbstractC76863d<CommunicationCenterConversationsListQuery.Data> queryResult, int counter) {
            Intrinsics.checkNotNullParameter(queryResult, "queryResult");
            return new MessagesExternalState(queryResult, counter);
        }

        /* renamed from: b, reason: from getter */
        public final int getCounter() {
            return this.counter;
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC76863d<CommunicationCenterConversationsListQuery.Data> m36045c() {
            return this.queryResult;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessagesExternalState)) {
                return false;
            }
            MessagesExternalState messagesExternalState = (MessagesExternalState) other;
            return Intrinsics.m123810e(this.queryResult, messagesExternalState.queryResult) && this.counter == messagesExternalState.counter;
        }

        public int hashCode() {
            return (this.queryResult.hashCode() * 31) + Integer.hashCode(this.counter);
        }

        @NotNull
        public String toString() {
            return "MessagesExternalState(queryResult=" + this.queryResult + ", counter=" + this.counter + ")";
        }

        public MessagesExternalState(@NotNull AbstractC76863d<CommunicationCenterConversationsListQuery.Data> queryResult, int i14) {
            Intrinsics.checkNotNullParameter(queryResult, "queryResult");
            this.queryResult = queryResult;
            this.counter = i14;
        }

        public /* synthetic */ MessagesExternalState(AbstractC76863d abstractC76863d, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this((i15 & 1) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d, (i15 & 2) != 0 ? 0 : i14);
        }
    }

    /* compiled from: MessagesViewModel.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJB\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001c\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$d;", "", "", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;", "items", "", "deeplinkRequested", "messageIdClicked", "", "firstMessageDisplayed", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Z)Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "Ljava/lang/String;", "getDeeplinkRequested", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Z", "()Z", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.d$d, reason: from toString */
    public static final /* data */ class MessagesInternalState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<MessageUiState> items;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String deeplinkRequested;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String messageIdClicked;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean firstMessageDisplayed;

        public MessagesInternalState() {
            this(null, null, null, false, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ MessagesInternalState m36046b(MessagesInternalState messagesInternalState, List list, String str, String str2, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = messagesInternalState.items;
            }
            if ((i14 & 2) != 0) {
                str = messagesInternalState.deeplinkRequested;
            }
            if ((i14 & 4) != 0) {
                str2 = messagesInternalState.messageIdClicked;
            }
            if ((i14 & 8) != 0) {
                z14 = messagesInternalState.firstMessageDisplayed;
            }
            return messagesInternalState.m36047a(list, str, str2, z14);
        }

        @NotNull
        /* renamed from: a */
        public final MessagesInternalState m36047a(@NotNull List<MessageUiState> items, String deeplinkRequested, String messageIdClicked, boolean firstMessageDisplayed) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new MessagesInternalState(items, deeplinkRequested, messageIdClicked, firstMessageDisplayed);
        }

        /* renamed from: c, reason: from getter */
        public final boolean getFirstMessageDisplayed() {
            return this.firstMessageDisplayed;
        }

        @NotNull
        /* renamed from: d */
        public final List<MessageUiState> m36049d() {
            return this.items;
        }

        /* renamed from: e, reason: from getter */
        public final String getMessageIdClicked() {
            return this.messageIdClicked;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessagesInternalState)) {
                return false;
            }
            MessagesInternalState messagesInternalState = (MessagesInternalState) other;
            return Intrinsics.m123810e(this.items, messagesInternalState.items) && Intrinsics.m123810e(this.deeplinkRequested, messagesInternalState.deeplinkRequested) && Intrinsics.m123810e(this.messageIdClicked, messagesInternalState.messageIdClicked) && this.firstMessageDisplayed == messagesInternalState.firstMessageDisplayed;
        }

        public int hashCode() {
            int iHashCode = this.items.hashCode() * 31;
            String str = this.deeplinkRequested;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.messageIdClicked;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.firstMessageDisplayed);
        }

        @NotNull
        public String toString() {
            return "MessagesInternalState(items=" + this.items + ", deeplinkRequested=" + this.deeplinkRequested + ", messageIdClicked=" + this.messageIdClicked + ", firstMessageDisplayed=" + this.firstMessageDisplayed + ")";
        }

        public MessagesInternalState(@NotNull List<MessageUiState> items, String str, String str2, boolean z14) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.deeplinkRequested = str;
            this.messageIdClicked = str2;
            this.firstMessageDisplayed = z14;
        }

        public /* synthetic */ MessagesInternalState(List list, String str, String str2, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? false : z14);
        }
    }

    /* compiled from: MessagesViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.d$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f45012a;

        static {
            int[] iArr = new int[InterfaceC71247a.a.values().length];
            try {
                iArr[InterfaceC71247a.a.f285451d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC71247a.a.f285452e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC71247a.a.f285453f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f45012a = iArr;
        }
    }

    /* compiled from: MessagesViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$d;", ImagesContract.LOCAL, "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$c;", "external", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;", "<anonymous>", "(Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$d;Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d$c;)Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesViewModel$uiState$1", m123675f = "MessagesViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.d$f */
    public static final class f extends SuspendLambda implements Function3<MessagesInternalState, MessagesExternalState, Continuation<? super InterfaceC9134c>, Object> {

        /* renamed from: d */
        public int f45013d;

        /* renamed from: e */
        public /* synthetic */ Object f45014e;

        /* renamed from: f */
        public /* synthetic */ Object f45015f;

        public f(Continuation<? super f> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f45013d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            MessagesInternalState messagesInternalState = (MessagesInternalState) this.f45014e;
            MessagesExternalState messagesExternalState = (MessagesExternalState) this.f45015f;
            AbstractC76863d<CommunicationCenterConversationsListQuery.Data> abstractC76863dM36045c = messagesExternalState.m36045c();
            if (abstractC76863dM36045c instanceof AbstractC76863d.Loading) {
                return InterfaceC9134c.b.f44975a;
            }
            if (abstractC76863dM36045c instanceof AbstractC76863d.Success) {
                return C9135d.this.m36027A3((AbstractC76863d.Success) abstractC76863dM36045c, messagesInternalState, messagesExternalState);
            }
            if (!(abstractC76863dM36045c instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            CommunicationCenterConversationsListQuery.Data data = (CommunicationCenterConversationsListQuery.Data) ((AbstractC76863d.Error) abstractC76863dM36045c).mo240752a();
            return new InterfaceC9134c.a(data != null ? C78270g.m245894g(data) : null);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MessagesInternalState messagesInternalState, MessagesExternalState messagesExternalState, Continuation<? super InterfaceC9134c> continuation) {
            f fVar = C9135d.this.new f(continuation);
            fVar.f45014e = messagesInternalState;
            fVar.f45015f = messagesExternalState;
            return fVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MessagesViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesViewModel$uiState$2", m123675f = "MessagesViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.d$g */
    public static final class g extends SuspendLambda implements Function3<InterfaceC5606j<? super InterfaceC9134c>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f45017d;

        public g(Continuation<? super g> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super InterfaceC9134c> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return new g(continuation).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f45017d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            new InterfaceC9134c.a(null);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C9135d(@NotNull InterfaceC0087n<CommunicationCenterConversationsListQuery.Data> sharedUIViewModel, @NotNull C76257d clickProvider, @NotNull AbstractC74583o experimentProvider, @NotNull C74043a analytics, @NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(sharedUIViewModel, "sharedUIViewModel");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.sharedUIViewModel = sharedUIViewModel;
        this.clickProvider = clickProvider;
        this.experimentProvider = experimentProvider;
        this.analytics = analytics;
        m36030D3(signalProvider);
        InterfaceC5597e0<MessagesInternalState> interfaceC5597e0M25784a = C5629u0.m25784a(new MessagesInternalState(null, null, null, false, 15, null));
        this.localState = interfaceC5597e0M25784a;
        InterfaceC5597e0<MessagesExternalState> interfaceC5597e0M25784a2 = C5629u0.m25784a(new MessagesExternalState(null, 0, 3, 0 == true ? 1 : 0));
        this.externalState = interfaceC5597e0M25784a2;
        this.uiState = C5608k.m25683d0(C5608k.m25688g(C5608k.m25660K(interfaceC5597e0M25784a, interfaceC5597e0M25784a2, new f(null)), new g(null)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), InterfaceC9134c.b.f44975a);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: E3 */
    public static final Unit m36019E3(C9135d c9135d, C45138b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c9135d.m36039y3(it.getPayload().getConversationId());
        return Unit.f159932a;
    }

    /* renamed from: F3 */
    public static final Unit m36020F3(C9135d c9135d, C45140d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c9135d.m36034J3(it.getPayload().getConversationId());
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final InterfaceC9134c m36027A3(AbstractC76863d.Success<CommunicationCenterConversationsListQuery.Data> result, MessagesInternalState local, MessagesExternalState external) {
        CommunicationCenterConversationsListQuery.CommunicationCenter communicationCenter = result.mo240752a().getCommunicationCenter();
        List<MessageUiState> listM36038x3 = m36038x3(communicationCenter.getCommunicationCenterConversations(), local);
        Banner bannerM245894g = C78270g.m245894g(result.mo240752a());
        if (bannerM245894g != null) {
            return new InterfaceC9134c.a(bannerM245894g);
        }
        List<MessageUiState> list = listM36038x3;
        if (list == null || list.isEmpty()) {
            try {
                return new InterfaceC9134c.c(communicationCenter, external.getCounter());
            } catch (IllegalArgumentException unused) {
                return new InterfaceC9134c.a(null);
            }
        }
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM36042a = INSTANCE.m36042a(communicationCenter.getCommunicationCenterConversations().getCommunicationCenterConversationsList());
        return new InterfaceC9134c.d(listM36038x3, clientSideImpressionEventAnalyticsM36042a != null ? new AnalyticsUiState(clientSideImpressionEventAnalyticsM36042a, false, 2, (DefaultConstructorMarker) null) : null, local.getMessageIdClicked(), 0, local.getFirstMessageDisplayed(), 8, null);
    }

    /* renamed from: B3 */
    public final void m36028B3(@NotNull InterfaceC71247a.a source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int i14 = e.f45012a[source.ordinal()];
        if (i14 == 1) {
            getAnalytics().m233471g();
        } else if (i14 == 2) {
            getAnalytics().m233470f();
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            getAnalytics().m233472h();
        }
    }

    /* renamed from: C3 */
    public final void m36029C3() {
        MessagesInternalState value;
        InterfaceC5597e0<MessagesInternalState> interfaceC5597e0 = this.localState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, MessagesInternalState.m36046b(value, null, null, null, false, 3, null)));
    }

    /* renamed from: D3 */
    public final void m36030D3(InterfaceC77835d signalProvider) {
        InterfaceC84103o0 interfaceC84103o0M18680a = C4089e1.m18680a(this);
        Function1 function1 = new Function1() { // from class: ds1.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9135d.m36019E3(this.f80057d, (C45138b) obj);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(C45138b.class), interfaceC84103o0M18680a, C84060e1.m264496c(), null, function1);
        InterfaceC84103o0 interfaceC84103o0M18680a2 = C4089e1.m18680a(this);
        Function1 function12 = new Function1() { // from class: ds1.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9135d.m36020F3(this.f80059d, (C45140d) obj);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(C45140d.class), interfaceC84103o0M18680a2, C84060e1.m264496c(), null, function12);
        signalProvider.publish(new C45141e());
    }

    /* renamed from: G3 */
    public void m36031G3(AnalyticsUiState analyticsUiState) {
        InterfaceC5358a.a.m24988a(this, analyticsUiState);
    }

    /* renamed from: H3 */
    public final void m36032H3(@NotNull MessageUiState item) {
        MessagesInternalState value;
        MessagesInternalState messagesInternalState;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(item, "item");
        AnalyticsUiState impressionAnalytics = item.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            m36031G3(impressionAnalytics);
            InterfaceC5597e0<MessagesInternalState> interfaceC5597e0 = this.localState;
            do {
                value = interfaceC5597e0.getValue();
                messagesInternalState = value;
                List<MessageUiState> listM36049d = messagesInternalState.m36049d();
                arrayList = new ArrayList(C41064g.m123540y(listM36049d, 10));
                for (MessageUiState messageUiStateM35930b : listM36049d) {
                    if (Intrinsics.m123810e(messageUiStateM35930b.getId(), item.getId())) {
                        messageUiStateM35930b = MessageUiState.m35930b(messageUiStateM35930b, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 229375, null);
                    }
                    arrayList.add(messageUiStateM35930b);
                }
            } while (!interfaceC5597e0.compareAndSet(value, MessagesInternalState.m36046b(messagesInternalState, arrayList, null, null, false, 14, null)));
        }
    }

    /* renamed from: I3 */
    public final void m36033I3(@NotNull CommunicationCenterConversationsListQuery query, ViewMetadata viewMetadata) {
        Intrinsics.checkNotNullParameter(query, "query");
        InterfaceC0087n.a.m244b(this.sharedUIViewModel, query, null, null, false, viewMetadata, 14, null);
    }

    /* renamed from: J3 */
    public final void m36034J3(String conversationId) {
        InterfaceC5597e0<MessagesInternalState> interfaceC5597e0 = this.localState;
        while (true) {
            MessagesInternalState value = interfaceC5597e0.getValue();
            String str = conversationId;
            if (interfaceC5597e0.compareAndSet(value, MessagesInternalState.m36046b(value, null, null, str, false, 3, null))) {
                return;
            } else {
                conversationId = str;
            }
        }
    }

    @Override // as1.InterfaceC5358a
    @NotNull
    public C74043a getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final InterfaceC5625s0<InterfaceC9134c> getUiState() {
        return this.uiState;
    }

    /* renamed from: u3 */
    public final void m36035u3(String triggerMessageId) {
        List<MessageUiState> listM36049d = this.localState.getValue().m36049d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM36049d) {
            if (!Intrinsics.m123810e(((MessageUiState) obj).getId(), triggerMessageId)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((MessageUiState) it.next()).getIsRead()) {
                    return;
                }
            }
        }
        this.clickProvider.m238890e();
    }

    /* renamed from: v3 */
    public final List<MessageUiState> m36036v3(List<CommunicationCenterConversationsList.GenericConversation> messages) {
        MessagesInternalState value;
        MessagesInternalState messagesInternalState;
        String messageIdClicked;
        String str;
        CommunicationCenterTripCollaborationConversationCard communicationCenterTripCollaborationConversationCard;
        CommunicationCenterConversationCard communicationCenterConversationCard;
        if (messages == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (CommunicationCenterConversationsList.GenericConversation genericConversation : messages) {
            try {
                communicationCenterTripCollaborationConversationCard = genericConversation.getCommunicationCenterTripCollaborationConversationCard();
                communicationCenterConversationCard = genericConversation.getCommunicationCenterConversationCard();
            } catch (MessageUiState.MissingProperties unused) {
            }
            MessageUiState messageUiState = communicationCenterTripCollaborationConversationCard != null ? new MessageUiState(communicationCenterTripCollaborationConversationCard) : communicationCenterConversationCard != null ? new MessageUiState(communicationCenterConversationCard) : null;
            if (messageUiState != null) {
                arrayList.add(messageUiState);
            }
        }
        InterfaceC5597e0<MessagesInternalState> interfaceC5597e0 = this.localState;
        do {
            value = interfaceC5597e0.getValue();
            messagesInternalState = value;
            if (this.localState.getValue().getMessageIdClicked() == null) {
                MessageUiState messageUiState2 = (MessageUiState) CollectionsKt.firstOrNull(arrayList);
                if (messageUiState2 != null) {
                    messageIdClicked = messageUiState2.getId();
                } else {
                    str = null;
                }
            } else {
                messageIdClicked = this.localState.getValue().getMessageIdClicked();
            }
            str = messageIdClicked;
        } while (!interfaceC5597e0.compareAndSet(value, MessagesInternalState.m36046b(messagesInternalState, arrayList, null, str, false, 10, null)));
        return arrayList;
    }

    /* renamed from: w3 */
    public final List<MessageUiState> m36037w3(List<CommunicationCenterConversationsList.Conversation> messages) {
        MessagesInternalState value;
        MessagesInternalState messagesInternalState;
        String messageIdClicked;
        String str;
        MessageUiState messageUiState;
        if (messages == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            try {
                messageUiState = new MessageUiState(((CommunicationCenterConversationsList.Conversation) it.next()).getCommunicationCenterConversationCard());
            } catch (Exception unused) {
                messageUiState = null;
            }
            if (messageUiState != null) {
                arrayList.add(messageUiState);
            }
        }
        InterfaceC5597e0<MessagesInternalState> interfaceC5597e0 = this.localState;
        do {
            value = interfaceC5597e0.getValue();
            messagesInternalState = value;
            if (this.localState.getValue().getMessageIdClicked() == null) {
                MessageUiState messageUiState2 = (MessageUiState) CollectionsKt.firstOrNull(arrayList);
                if (messageUiState2 != null) {
                    messageIdClicked = messageUiState2.getId();
                } else {
                    str = null;
                }
            } else {
                messageIdClicked = this.localState.getValue().getMessageIdClicked();
            }
            str = messageIdClicked;
        } while (!interfaceC5597e0.compareAndSet(value, MessagesInternalState.m36046b(messagesInternalState, arrayList, null, str, false, 10, null)));
        return arrayList;
    }

    /* renamed from: x3 */
    public final List<MessageUiState> m36038x3(CommunicationCenterConversationsListQuery.CommunicationCenterConversations data, MessagesInternalState local) {
        if (!this.forceUpdate) {
            return local.m36049d();
        }
        this.forceUpdate = false;
        return this.experimentProvider.resolveExperiment(EnumC78671a.f322472W0.getId()).isVariant1() ? m36036v3(data.getCommunicationCenterConversationsList().m137905e()) : m36037w3(data.getCommunicationCenterConversationsList().m137903c());
    }

    /* renamed from: y3 */
    public final void m36039y3(String conversationId) {
        MessagesInternalState value;
        MessagesInternalState messagesInternalState;
        ArrayList arrayList;
        InterfaceC5597e0<MessagesInternalState> interfaceC5597e0 = this.localState;
        do {
            value = interfaceC5597e0.getValue();
            messagesInternalState = value;
            List<MessageUiState> listM36049d = messagesInternalState.m36049d();
            arrayList = new ArrayList(C41064g.m123540y(listM36049d, 10));
            for (MessageUiState messageUiStateM35930b : listM36049d) {
                if (Intrinsics.m123810e(messageUiStateM35930b.getId(), conversationId) && !messageUiStateM35930b.getIsRead()) {
                    messageUiStateM35930b = MessageUiState.m35930b(messageUiStateM35930b, null, null, null, null, null, null, null, null, null, null, null, null, EnumC23086n.f80135d, null, null, null, null, null, 258047, null);
                }
                arrayList.add(messageUiStateM35930b);
            }
        } while (!interfaceC5597e0.compareAndSet(value, MessagesInternalState.m36046b(messagesInternalState, arrayList, null, null, false, 14, null)));
        m36035u3(conversationId);
    }

    /* renamed from: z3 */
    public final void m36040z3(@NotNull MessageUiState item, boolean isExpandedView) {
        MessagesInternalState value;
        Intrinsics.checkNotNullParameter(item, "item");
        AnalyticsUiState clickAnalytics = item.getClickAnalytics();
        if (clickAnalytics != null) {
            m36031G3(clickAnalytics);
        }
        if (isExpandedView) {
            InterfaceC5597e0<MessagesInternalState> interfaceC5597e0 = this.localState;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, MessagesInternalState.m36046b(value, null, null, item.getId(), true, 3, null)));
        }
    }
}
