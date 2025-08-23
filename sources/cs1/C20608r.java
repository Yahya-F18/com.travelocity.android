package cs1;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2799q3;
import androidx.compose.material.C2803r3;
import androidx.compose.material.TabKt;
import androidx.compose.material.TabPosition;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3668j;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import as1.AnalyticsUiState;
import bk0.ViewMetadata;
import ca3.C7810a;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import cs1.C20608r;
import db3.C21573d;
import db3.C21574e;
import du3.C23268a;
import ge.EgdsHeading;
import gs1.ConversationTopBarDto;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jg1.CommunicationCenterEntryPointQuery;
import kotlin.AbstractC7402n;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.C83826s1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import ma.AbstractC46506w0;
import md0.OptionalContextInput;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42774w;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qq1.C62931l;
import sz2.InterfaceC71247a;
import ur1.C76257d;
import ur1.C76259f;
import ur1.C76269p;
import ur1.CommunicationCenterAppContext;
import vb3.AbstractC77607a;
import vb3.AbstractC77610d;
import vb3.AbstractC77612f;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zr1.CommunicationCenterSharedData;

/* compiled from: InboxScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\u001a«\u0001\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001aÑ\u0001\u0010\"\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010 \u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u00100\u000ej\u0002`\u001f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0017H\u0001¢\u0006\u0004\b\"\u0010#\u001ak\u0010$\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0017H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0080\u0001\u0010.\u001a\u00020\u00102\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2!\u0010-\u001a\u001d\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00100\u000e2\u0018\u0010 \u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u00100\u000ej\u0002`\u001f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0003¢\u0006\u0004\b.\u0010/\u001aG\u00104\u001a\u00020\u00102\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0018\u0010 \u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u00100\u000ej\u0002`\u001fH\u0003¢\u0006\u0004\b4\u00105\u001a%\u00106\u001a\u00020\u00102\u0006\u00103\u001a\u0002022\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0003¢\u0006\u0004\b6\u00107\u001a%\u00108\u001a\u00020\u00102\u0006\u00103\u001a\u0002022\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0003¢\u0006\u0004\b8\u00107\u001a5\u0010>\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u00022\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u0002H\u0003¢\u0006\u0004\b>\u0010?\u001a'\u0010@\u001a\u00020\u00102\u0006\u0010<\u001a\u00020;2\u0006\u00109\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u0002H\u0003¢\u0006\u0004\b@\u0010A\u001a\u000f\u0010B\u001a\u00020\u0010H\u0003¢\u0006\u0004\bB\u0010C¨\u0006D²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lur1/d;", "clickProvider", "", "shouldDisplayPushOptInReminder", "Lsz2/a;", "pushNotificationPermissionHelper", "Lur1/e;", "communicationCenterAppContext", "Lma/w0;", "Lmd0/cj2;", "optionalContextInput", "refreshNotificationList", "Lzr1/e;", "sharedData", "Lkotlin/Function1;", "Lgs1/a;", "", "onConversationClick", "Lkotlin/Function0;", "onTabSwipeChange", "onTabChange", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lkotlin/Function2;", "Landroidx/compose/ui/Modifier;", "portraitDetailContent", Defaults.ABLY_VERSION_PARAM, "(Lur1/d;ZLsz2/a;Lur1/e;Lma/w0;ZLzr1/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/x;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "Lcs1/w;", "uiState", "Las1/c;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/analytics/TrackAnalytics;", "trackAnalytics", "onAllNotificationRead", "t", "(Lcs1/w;Lur1/d;Lsz2/a;Lur1/e;Lma/w0;ZLkotlin/jvm/functions/Function1;ZLzr1/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "J", "(Lur1/d;Lur1/e;Lsz2/a;Lma/w0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "", "Lcs1/v;", "tabs", "Lcs1/u;", "Lkotlin/ParameterName;", "name", "tab", "contentByTab", "u", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lzr1/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "O", "(Ljava/util/List;Lxv3/o0;Landroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "N", "(Landroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "R", "isSelected", "onClick", "", "title", "shouldDisplayUnseenBadge", "H", "(ZLkotlin/jvm/functions/Function0;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "L", "(Ljava/lang/String;ZZLandroidx/compose/runtime/a;I)V", "r", "(Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cs1.r */
/* loaded from: classes18.dex */
public final class C20608r {

    /* compiled from: InboxScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxScreenKt$InboxScreen$10$1", m123675f = "InboxScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cs1.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f71051d;

        /* renamed from: e */
        public final /* synthetic */ CommunicationCenterSharedData f71052e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f71053f;

        /* renamed from: g */
        public final /* synthetic */ List<InboxTabUiState> f71054g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f71055h;

        /* renamed from: i */
        public final /* synthetic */ PagerState f71056i;

        /* compiled from: InboxScreen.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxScreenKt$InboxScreen$10$1$1", m123675f = "InboxScreen.kt", m123676l = {252}, m123677m = "invokeSuspend")
        /* renamed from: cs1.r$a$a, reason: collision with other inner class name */
        public static final class C89614a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f71057d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f71058e;

            /* renamed from: f */
            public final /* synthetic */ List<InboxTabUiState> f71059f;

            /* renamed from: g */
            public final /* synthetic */ InboxTabUiState f71060g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89614a(PagerState pagerState, List<InboxTabUiState> list, InboxTabUiState inboxTabUiState, Continuation<? super C89614a> continuation) {
                super(2, continuation);
                this.f71058e = pagerState;
                this.f71059f = list;
                this.f71060g = inboxTabUiState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89614a(this.f71058e, this.f71059f, this.f71060g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f71057d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    PagerState pagerState = this.f71058e;
                    int iIndexOf = this.f71059f.indexOf(this.f71060g);
                    C76969y1 c76969y1M240974n = C76914j.m240974n(200, 0, null, 6, null);
                    this.f71057d = 1;
                    if (PagerState.animateScrollToPage$default(pagerState, iIndexOf, 0.0f, c76969y1M240974n, this, 2, null) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89614a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CommunicationCenterSharedData communicationCenterSharedData, Function0<Unit> function0, List<InboxTabUiState> list, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f71052e = communicationCenterSharedData;
            this.f71053f = function0;
            this.f71054g = list;
            this.f71055h = interfaceC84103o0;
            this.f71056i = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f71052e, this.f71053f, this.f71054g, this.f71055h, this.f71056i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            C23268a.m68194g();
            if (this.f71051d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f71052e.getSwipeToTab() != null) {
                this.f71053f.invoke();
                List<InboxTabUiState> list = this.f71054g;
                CommunicationCenterSharedData communicationCenterSharedData = this.f71052e;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((InboxTabUiState) next).getType() == communicationCenterSharedData.getSwipeToTab()) {
                        break;
                    }
                }
                InboxTabUiState inboxTabUiState = (InboxTabUiState) next;
                if (inboxTabUiState == null) {
                    return Unit.f159932a;
                }
                C84086k.m264625d(this.f71055h, null, null, new C89614a(this.f71056i, this.f71054g, inboxTabUiState, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxScreenKt$InboxScreen$11$1", m123675f = "InboxScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cs1.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f71061d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f71062e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f71062e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f71062e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f71061d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f71062e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$c */
    public static final class c implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<EnumC20611u, InterfaceC3048a, Integer, Unit> f71063d;

        /* renamed from: e */
        public final /* synthetic */ List<InboxTabUiState> f71064e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function3<? super EnumC20611u, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<InboxTabUiState> list) {
            this.f71063d = function3;
            this.f71064e = list;
        }

        /* renamed from: a */
        public final void m60419a(InterfaceC2296u HorizontalPager, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
            if (C3049b.m12463J()) {
                C3049b.m12472S(692830849, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxScreen.<anonymous>.<anonymous> (InboxScreen.kt:268)");
            }
            this.f71063d.invoke(this.f71064e.get(i14).getType(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m60419a(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<AnalyticsUiState, Unit> {
        public d(Object obj) {
            super(1, obj, C20614x.class, "trackAnalytics", "trackAnalytics(Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/analytics/AnalyticsUiState;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AnalyticsUiState analyticsUiState) {
            m60420r(analyticsUiState);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m60420r(AnalyticsUiState analyticsUiState) {
            ((C20614x) this.receiver).m60453y3(analyticsUiState);
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, C20614x.class, "hideUnseenBadgeForNotifications", "hideUnseenBadgeForNotifications()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C20614x) this.receiver).m60452x3();
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cs1.r$f */
    public static final class f implements Function3<EnumC20611u, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76257d f71065d;

        /* renamed from: e */
        public final /* synthetic */ CommunicationCenterAppContext f71066e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC71247a f71067f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<OptionalContextInput> f71068g;

        /* renamed from: h */
        public final /* synthetic */ Function1<ConversationTopBarDto, Unit> f71069h;

        /* renamed from: i */
        public final /* synthetic */ Function4<ConversationTopBarDto, Modifier, InterfaceC3048a, Integer, Unit> f71070i;

        /* renamed from: j */
        public final /* synthetic */ boolean f71071j;

        /* renamed from: k */
        public final /* synthetic */ boolean f71072k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f71073l;

        /* compiled from: InboxScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: cs1.r$f$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f71074a;

            static {
                int[] iArr = new int[EnumC20611u.values().length];
                try {
                    iArr[EnumC20611u.f71112d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC20611u.f71113e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f71074a = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(C76257d c76257d, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC71247a interfaceC71247a, AbstractC46506w0<OptionalContextInput> abstractC46506w0, Function1<? super ConversationTopBarDto, Unit> function1, Function4<? super ConversationTopBarDto, ? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function4, boolean z14, boolean z15, Function0<Unit> function0) {
            this.f71065d = c76257d;
            this.f71066e = communicationCenterAppContext;
            this.f71067f = interfaceC71247a;
            this.f71068g = abstractC46506w0;
            this.f71069h = function1;
            this.f71070i = function4;
            this.f71071j = z14;
            this.f71072k = z15;
            this.f71073l = function0;
        }

        /* renamed from: a */
        public final void m60421a(EnumC20611u tab, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(tab, "tab");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(tab) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2116557589, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxScreen.<anonymous> (InboxScreen.kt:180)");
            }
            int i16 = a.f71074a[tab.ordinal()];
            if (i16 == 1) {
                interfaceC3048a.mo12271u(-1097125707);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "NotificationsScreen");
                boolean z14 = this.f71071j;
                AbstractC46506w0<OptionalContextInput> abstractC46506w0 = this.f71068g;
                C76257d c76257d = this.f71065d;
                InterfaceC71247a interfaceC71247a = this.f71067f;
                CommunicationCenterAppContext communicationCenterAppContext = this.f71066e;
                boolean z15 = this.f71072k;
                Function0<Unit> function0 = this.f71073l;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                interfaceC3048a.mo12209T(1742352437, Boolean.valueOf(z14));
                C83826s1.m263945q(null, abstractC46506w0, false, c76257d, interfaceC71247a, communicationCenterAppContext, z15, false, function0, interfaceC3048a, 12582912, 5);
                interfaceC3048a.mo12219Y();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                if (i16 != 2) {
                    interfaceC3048a.mo12271u(-1097127112);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(349687350);
                C20608r.m60380J(this.f71065d, this.f71066e, this.f71067f, this.f71068g, this.f71069h, this.f71070i, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(EnumC20611u enumC20611u, InterfaceC3048a interfaceC3048a, Integer num) {
            m60421a(enumC20611u, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"cs1/r$g", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cs1.r$g */
    public static final class g implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4126q f71075a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f71076b;

        public g(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            this.f71075a = abstractC4126q;
            this.f71076b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f71075a.mo18746d(this.f71076b);
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f71077d;

        /* renamed from: e */
        public final /* synthetic */ boolean f71078e;

        /* renamed from: f */
        public final /* synthetic */ boolean f71079f;

        public h(String str, boolean z14, boolean z15) {
            this.f71077d = str;
            this.f71078e = z14;
            this.f71079f = z15;
        }

        /* renamed from: a */
        public final void m60422a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-955300167, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxTab.<anonymous> (InboxScreen.kt:391)");
            }
            C20608r.m60382L(this.f71077d, this.f71078e, this.f71079f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m60422a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$i */
    public static final class i extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f71080d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C3673l0 c3673l0) {
            super(1);
            this.f71080d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f71080d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cs1.r$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f71081d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f71082e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f71083f;

        /* renamed from: g */
        public final /* synthetic */ boolean f71084g;

        /* renamed from: h */
        public final /* synthetic */ String f71085h;

        /* renamed from: i */
        public final /* synthetic */ boolean f71086i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, boolean z14, String str, boolean z15) {
            super(2);
            this.f71082e = constraintLayoutScope;
            this.f71083f = function0;
            this.f71084g = z14;
            this.f71085h = str;
            this.f71086i = z15;
            this.f71081d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            long jM11283i;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f71082e.getHelpersHashCode();
            this.f71082e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f71082e;
            interfaceC3048a.mo12271u(-1899366922);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1878394636);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = k.f71087d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            if (this.f71084g) {
                interfaceC3048a.mo12271u(1878403646);
                jM11283i = C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11284j();
            } else {
                interfaceC3048a.mo12271u(1878404288);
                jM11283i = C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11283i();
            }
            interfaceC3048a.mo12262r();
            int iM99525a = C33519j.INSTANCE.m99525a();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            long jM134875e = C42774w.m134875e(c18518c.m48486v6(interfaceC3048a, i15));
            long jM134875e2 = C42774w.m134875e(c18518c.m48478u6(interfaceC3048a, i15));
            long j14 = jM11283i;
            C2711a4.m10603b(this.f71085h, modifierM15580o, j14, jM134875e, null, EnumC52076d.f208149f.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), abstractC7402nM63398a, 0L, null, C33519j.m99518h(iM99525a), jM134875e2, 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 129424);
            interfaceC3048a.mo12271u(1878413519);
            if (this.f71086i) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                String str = String.format("UnseenBadge%s", Arrays.copyOf(new Object[]{this.f71085h}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                Modifier modifierM15206a = C3519q2.m15206a(companion, str);
                interfaceC3048a.mo12271u(1878424602);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new l(c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C7810a.m32195a(new AbstractC77610d.Notification(AbstractC77612f.a.f316525a, AbstractC77607a.b.f316455a), constraintLayoutScope.m15580o(modifierM15206a, c3662gM15584b, (Function1) objMo12199O2), null, null, null, interfaceC3048a, AbstractC77610d.Notification.f316504e, 28);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f71082e.getHelpersHashCode() != helpersHashCode) {
                this.f71083f.invoke();
            }
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$k */
    public static final class k implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final k f71087d = new k();

        /* renamed from: a */
        public final void m60423a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m60423a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$l */
    public static final class l implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f71088d;

        public l(C3662g c3662g) {
            this.f71088d = c3662g;
        }

        /* renamed from: a */
        public final void m60424a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f71088d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f71088d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f71088d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m60424a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$m */
    public static final class m implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f71089d;

        public m(PagerState pagerState) {
            this.f71089d = pagerState;
        }

        /* renamed from: a */
        public final void m60425a(List<TabPosition> tabPosition, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPosition, "tabPosition");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-598475586, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.TabRow.<anonymous> (InboxScreen.kt:321)");
            }
            Modifier modifierM11125e = C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPosition.get(this.f71089d.getCurrentPage()));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C3519q2.m15206a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM11125e, c18518c.m48518z6(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i15))), c18518c.m48494w6(interfaceC3048a, i15), 0.0f, 2, null), C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11284j(), null, 2, null), "InboxTabIndicator"), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m60425a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cs1.r$n */
    public static final class n implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InboxTabUiState> f71090d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f71091e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f71092f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AnalyticsUiState, Unit> f71093g;

        /* compiled from: InboxScreen.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxScreenKt$TabRow$tabsContent$1$1$onTabClick$1$1$1", m123675f = "InboxScreen.kt", m123676l = {285}, m123677m = "invokeSuspend")
        /* renamed from: cs1.r$n$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f71094d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f71095e;

            /* renamed from: f */
            public final /* synthetic */ int f71096f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagerState pagerState, int i14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f71095e = pagerState;
                this.f71096f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f71095e, this.f71096f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f71094d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    PagerState pagerState = this.f71095e;
                    int i15 = this.f71096f;
                    this.f71094d = 1;
                    if (PagerState.animateScrollToPage$default(pagerState, i15, 0.0f, null, this, 6, null) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public n(List<InboxTabUiState> list, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, Function1<? super AnalyticsUiState, Unit> function1) {
            this.f71090d = list;
            this.f71091e = interfaceC84103o0;
            this.f71092f = pagerState;
            this.f71093g = function1;
        }

        /* renamed from: i */
        public static final Unit m60428i(InterfaceC84103o0 interfaceC84103o0, Function1 function1, InboxTabUiState inboxTabUiState, PagerState pagerState, int i14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(pagerState, i14, null), 3, null);
            function1.invoke(inboxTabUiState.getClickAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m60429k(Function1 function1, InboxTabUiState inboxTabUiState) {
            function1.invoke(inboxTabUiState.getImpressionAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m60430h(InterfaceC3048a interfaceC3048a, int i14) {
            final InboxTabUiState inboxTabUiState;
            final Function1<AnalyticsUiState, Unit> function1;
            InterfaceC84103o0 interfaceC84103o0;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1791698585, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.TabRow.<anonymous> (InboxScreen.kt:281)");
            }
            List<InboxTabUiState> list = this.f71090d;
            final InterfaceC84103o0 interfaceC84103o02 = this.f71091e;
            final PagerState pagerState = this.f71092f;
            final Function1<AnalyticsUiState, Unit> function12 = this.f71093g;
            final int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                final InboxTabUiState inboxTabUiState2 = (InboxTabUiState) obj;
                interfaceC3048a.mo12209T(1434610207, Integer.valueOf(i15));
                interfaceC3048a.mo12271u(1434611349);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o02) | interfaceC3048a.mo12268t(pagerState) | interfaceC3048a.mo12283y(i15) | interfaceC3048a.mo12268t(function12) | interfaceC3048a.mo12268t(inboxTabUiState2);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj2 = new Function0() { // from class: cs1.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C20608r.n.m60428i(interfaceC84103o02, function12, inboxTabUiState2, pagerState, i15);
                        }
                    };
                    inboxTabUiState = inboxTabUiState2;
                    function1 = function12;
                    interfaceC84103o0 = interfaceC84103o02;
                    interfaceC3048a.mo12187I(obj2);
                    objMo12199O = obj2;
                } else {
                    inboxTabUiState = inboxTabUiState2;
                    function1 = function12;
                    interfaceC84103o0 = interfaceC84103o02;
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                C20608r.m60378H(pagerState.getCurrentPage() == i15, function0, inboxTabUiState.m60439f().invoke(interfaceC3048a, 0), inboxTabUiState.getShouldDisplayUnseenBadge(), interfaceC3048a, 0);
                interfaceC3048a.mo12219Y();
                boolean z14 = inboxTabUiState.getImpressionAnalytics() != null;
                Boolean boolValueOf = Boolean.valueOf(inboxTabUiState.getShouldDisplayUnseenBadge());
                interfaceC3048a.mo12271u(1434628478);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(inboxTabUiState);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: cs1.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C20608r.n.m60429k(function1, inboxTabUiState);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C76269p.m238935i(z14, boolValueOf, (Function0) objMo12199O2, interfaceC3048a, 0, 0);
                interfaceC84103o02 = interfaceC84103o0;
                function12 = function1;
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m60430h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$o */
    public static final class o extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f71097d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(C3673l0 c3673l0) {
            super(1);
            this.f71097d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f71097d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cs1.r$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f71098d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f71099e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f71100f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f71101g;

        /* renamed from: h */
        public final /* synthetic */ Function2 f71102h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, PagerState pagerState, Function2 function2) {
            super(2);
            this.f71099e = constraintLayoutScope;
            this.f71100f = function0;
            this.f71101g = pagerState;
            this.f71102h = function2;
            this.f71098d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f71099e.getHelpersHashCode();
            this.f71099e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f71099e;
            interfaceC3048a.mo12271u(-2003041148);
            C3662g c3662gM15581p = constraintLayoutScope.m15581p();
            AbstractC3668j.VerticalAnchor verticalAnchorM15675d = constraintLayoutScope.m15675d(0.42f);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1736520077);
            boolean zMo12268t = interfaceC3048a.mo12268t(verticalAnchorM15675d);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new q(verticalAnchorM15675d);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2803r3.m11145a(this.f71101g.getCurrentPage(), constraintLayoutScope.m15580o(companion, c3662gM15581p, (Function1) objMo12199O), C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), 0L, C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b), C76975c.m241308e(-191322219, true, new r(this.f71101g), interfaceC3048a, 54), null, this.f71102h, interfaceC3048a, 196608, 72);
            interfaceC3048a.mo12262r();
            if (this.f71099e.getHelpersHashCode() != helpersHashCode) {
                this.f71100f.invoke();
            }
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$q */
    public static final class q implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3668j.VerticalAnchor f71103d;

        public q(AbstractC3668j.VerticalAnchor verticalAnchor) {
            this.f71103d = verticalAnchor;
        }

        /* renamed from: a */
        public final void m60431a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f71103d, 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m60431a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs1.r$r */
    public static final class r implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f71104d;

        public r(PagerState pagerState) {
            this.f71104d = pagerState;
        }

        /* renamed from: a */
        public final void m60432a(List<TabPosition> tabPosition, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPosition, "tabPosition");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-191322219, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.TabletTabRow.<anonymous>.<anonymous> (InboxScreen.kt:363)");
            }
            Modifier modifierM11125e = C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPosition.get(this.f71104d.getCurrentPage()));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C3519q2.m15206a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM11125e, c18518c.m48518z6(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i15))), c18518c.m48494w6(interfaceC3048a, i15), 0.0f, 2, null), C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11284j(), null, 2, null), "InboxTabIndicator"), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m60432a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m60371A() {
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final int m60372B(List list) {
        return list.size();
    }

    /* renamed from: C */
    public static final Unit m60373C(List list, Function3 function3, Function1 function1, CommunicationCenterSharedData communicationCenterSharedData, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60413u(list, function3, function1, communicationCenterSharedData, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final String m60374D() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: E */
    public static final InterfaceC20613w m60375E(InterfaceC53426d3<? extends InterfaceC20613w> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: F */
    public static final InterfaceC53418c0 m60376F(InterfaceC4149x interfaceC4149x, final C20614x c20614x, final CommunicationCenterEntryPointQuery communicationCenterEntryPointQuery, final ViewMetadata viewMetadata, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        AbstractC4126q lifecycle = interfaceC4149x.getLifecycle();
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: cs1.n
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C20608r.m60377G(c20614x, communicationCenterEntryPointQuery, viewMetadata, interfaceC4149x2, aVar);
            }
        };
        lifecycle.mo18743a(interfaceC4139u);
        return new g(lifecycle, interfaceC4139u);
    }

    /* renamed from: G */
    public static final void m60377G(C20614x c20614x, CommunicationCenterEntryPointQuery communicationCenterEntryPointQuery, ViewMetadata viewMetadata, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_RESUME) {
            c20614x.m60454z3(communicationCenterEntryPointQuery, viewMetadata);
        }
    }

    /* renamed from: H */
    public static final void m60378H(final boolean z14, final Function0<Unit> function0, final String str, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2114335860);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2114335860, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.InboxTab (InboxScreen.kt:385)");
            }
            TabKt.m10568a(z14, function0, C3519q2.m15206a(Modifier.INSTANCE, "InboxTab"), false, null, C76975c.m241308e(-955300167, true, new h(str, z14, z15), interfaceC3048aMo12172C, 54), null, 0L, 0L, interfaceC3048aMo12172C, (i15 & 14) | 196992 | (i15 & 112), 472);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cs1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20608r.m60379I(z14, function0, str, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m60379I(boolean z14, Function0 function0, String str, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m60378H(z14, function0, str, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0171  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60380J(final ur1.C76257d r16, final ur1.CommunicationCenterAppContext r17, final sz2.InterfaceC71247a r18, final ma.AbstractC46506w0<md0.OptionalContextInput> r19, final kotlin.jvm.functions.Function1<? super gs1.ConversationTopBarDto, kotlin.Unit> r20, kotlin.jvm.functions.Function4<? super gs1.ConversationTopBarDto, ? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cs1.C20608r.m60380J(ur1.d, ur1.e, sz2.a, ma.w0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K */
    public static final Unit m60381K(C76257d c76257d, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC71247a interfaceC71247a, AbstractC46506w0 abstractC46506w0, Function1 function1, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60380J(c76257d, communicationCenterAppContext, interfaceC71247a, abstractC46506w0, function1, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m60382L(final String str, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z16;
        final boolean z17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-888781213);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z16 = z14;
            z17 = z15;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-888781213, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.TabContent (InboxScreen.kt:405)");
            }
            Modifier modifierM7576k = C2043r1.m7576k(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48444q4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            Function0<Unit> function0M122968b = pairM15574j.m122968b();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7576k, false, new i(c3673l0), 1, null);
            j jVar = new j(constraintLayoutScope, 0, function0M122968b, z14, str, z15);
            z16 = z14;
            z17 = z15;
            C3297c0.m13978a(modifierM241498f, C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, jVar), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cs1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20608r.m60383M(str, z16, z17, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m60383M(String str, boolean z14, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m60382L(str, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m60384N(final PagerState pagerState, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1235332390);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(pagerState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1235332390, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.TabRow (InboxScreen.kt:312)");
            }
            C2803r3.m11146b(pagerState.getCurrentPage(), C3519q2.m15206a(Modifier.INSTANCE, "InboxTabRow"), C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), 0L, C76975c.m241308e(-598475586, true, new m(pagerState), interfaceC3048aMo12172C, 54), null, function2, interfaceC3048aMo12172C, ((i15 << 15) & 3670016) | 24624, 40);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cs1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20608r.m60387Q(pagerState, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final void m60385O(final List<InboxTabUiState> list, final InterfaceC84103o0 interfaceC84103o0, final PagerState pagerState, final Function1<? super AnalyticsUiState, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(699169590);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(699169590, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.TabRow (InboxScreen.kt:279)");
            }
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1791698585, true, new n(list, interfaceC84103o0, pagerState, function1), interfaceC3048aMo12172C, 54);
            if (C76269p.m238948v(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-772865612);
                m60388R(pagerState, interfaceC76973aM241308e, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 48);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-772807270);
                m60384N(pagerState, interfaceC76973aM241308e, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 48);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cs1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20608r.m60386P(list, interfaceC84103o0, pagerState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m60386P(List list, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m60385O(list, interfaceC84103o0, pagerState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m60387Q(PagerState pagerState, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m60384N(pagerState, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m60388R(final PagerState pagerState, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1131659552);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(pagerState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1131659552, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.TabletTabRow (InboxScreen.kt:339)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "AppShellInboxTabRow");
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM15206a, false, new o(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new p(constraintLayoutScope, 6, pairM15574j.m122968b(), pagerState, function2)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cs1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20608r.m60389S(pagerState, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m60389S(PagerState pagerState, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m60388R(pagerState, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m60410r(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1005285199);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1005285199, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.inbox.Header (InboxScreen.kt:451)");
            }
            Modifier modifierM7576k = C2043r1.m7576k(C2043r1.m7573h(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), C18518c.f60317a.m48444q4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            C76259f c76259f = C76259f.f309382a;
            Modifier modifierM7347j = C1998d1.m7347j(modifierM7576k, c76259f.m238916j(interfaceC3048aMo12172C, 6));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7347j);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C62931l.m195906b(null, new EgdsHeading(C71330i.m223057b(C9130R.string.toolbar_inbox_default, interfaceC3048aMo12172C, 0), c76259f.m238917k(interfaceC3048aMo12172C, 6)), null, null, 0, interfaceC3048aMo12172C, 0, 29);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cs1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20608r.m60411s(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m60411s(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m60410r(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0143  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60412t(@org.jetbrains.annotations.NotNull final cs1.InterfaceC20613w r28, @org.jetbrains.annotations.NotNull final ur1.C76257d r29, @org.jetbrains.annotations.NotNull final sz2.InterfaceC71247a r30, @org.jetbrains.annotations.NotNull final ur1.CommunicationCenterAppContext r31, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.OptionalContextInput> r32, final boolean r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super as1.AnalyticsUiState, kotlin.Unit> r34, final boolean r35, @org.jetbrains.annotations.NotNull final zr1.CommunicationCenterSharedData r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super gs1.ConversationTopBarDto, kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, kotlin.jvm.functions.Function4<? super gs1.ConversationTopBarDto, ? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cs1.C20608r.m60412t(cs1.w, ur1.d, sz2.a, ur1.e, ma.w0, boolean, kotlin.jvm.functions.Function1, boolean, zr1.e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015a  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60413u(final java.util.List<cs1.InboxTabUiState> r27, final kotlin.jvm.functions.Function3<? super cs1.EnumC20611u, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, final kotlin.jvm.functions.Function1<? super as1.AnalyticsUiState, kotlin.Unit> r29, zr1.CommunicationCenterSharedData r30, final kotlin.jvm.functions.Function0<kotlin.Unit> r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cs1.C20608r.m60413u(java.util.List, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, zr1.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011b  */
    @com.eg.sharedui.NoTestCoverageGenerated
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60414v(@org.jetbrains.annotations.NotNull final ur1.C76257d r24, final boolean r25, @org.jetbrains.annotations.NotNull final sz2.InterfaceC71247a r26, @org.jetbrains.annotations.NotNull final ur1.CommunicationCenterAppContext r27, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.OptionalContextInput> r28, final boolean r29, @org.jetbrains.annotations.NotNull final zr1.CommunicationCenterSharedData r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super gs1.ConversationTopBarDto, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.view.InterfaceC4149x r34, kotlin.jvm.functions.Function4<? super gs1.ConversationTopBarDto, ? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cs1.C20608r.m60414v(ur1.d, boolean, sz2.a, ur1.e, ma.w0, boolean, zr1.e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.lifecycle.x, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m60415w() {
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m60416x(C76257d c76257d, boolean z14, InterfaceC71247a interfaceC71247a, CommunicationCenterAppContext communicationCenterAppContext, AbstractC46506w0 abstractC46506w0, boolean z15, CommunicationCenterSharedData communicationCenterSharedData, Function1 function1, Function0 function0, Function0 function02, InterfaceC4149x interfaceC4149x, Function4 function4, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m60414v(c76257d, z14, interfaceC71247a, communicationCenterAppContext, abstractC46506w0, z15, communicationCenterSharedData, function1, function0, function02, interfaceC4149x, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m60417y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m60418z(InterfaceC20613w interfaceC20613w, C76257d c76257d, InterfaceC71247a interfaceC71247a, CommunicationCenterAppContext communicationCenterAppContext, AbstractC46506w0 abstractC46506w0, boolean z14, Function1 function1, boolean z15, CommunicationCenterSharedData communicationCenterSharedData, Function1 function12, Function0 function0, Function0 function02, Function0 function03, Function4 function4, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m60412t(interfaceC20613w, c76257d, interfaceC71247a, communicationCenterAppContext, abstractC46506w0, z14, function1, z15, communicationCenterSharedData, function12, function0, function02, function03, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
