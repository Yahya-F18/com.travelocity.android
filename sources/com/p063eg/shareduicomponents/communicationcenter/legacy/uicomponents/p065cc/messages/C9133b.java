package com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import as1.AnalyticsUiState;
import bk0.ViewMetadata;
import bs1.C6982b;
import bs1.C6990j;
import bs1.InterfaceC6984d;
import bs1.NoItemsAction;
import bs1.NoItemsContent;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18516a;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.C9133b;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.InterfaceC9132a;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.InterfaceC9134c;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.MessageUiState;
import ds1.C23084m;
import du3.C23268a;
import gs1.ConversationTopBarDto;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jg1.CommunicationCenterConversationsListQuery;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.C90460h2;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import lg1.Banner;
import ma.AbstractC46506w0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sz2.InterfaceC71247a;
import ur1.C76257d;
import ur1.C76269p;
import ur1.C76271r;
import ur1.CommunicationCenterAppContext;
import xv3.InterfaceC84103o0;

/* compiled from: MessagesScreen.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001ae\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0091\u0001\u0010\u001f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u001e\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\r0\u0019j\u0002`\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a°\u0001\u0010*\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132%\u0010&\u001a!\u0012\u0013\u0012\u00110!¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\r0\u000bj\u0002`%2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\r0\u0019j\u0002`\u001c2\u0018\u0010(\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\r0\u000bj\u0002`'2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0001¢\u0006\u0004\b*\u0010+\u001aW\u00103\u001a\u00020\r2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020,2\b\u00101\u001a\u0004\u0018\u00010\u001b2\b\u00102\u001a\u0004\u0018\u00010\u001b2\u001a\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\r0\u0019H\u0003¢\u0006\u0004\b3\u00104\u001a/\u00107\u001a\u00020\r2\b\u00106\u001a\u0004\u0018\u0001052\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0003¢\u0006\u0004\b7\u00108\u001a\u000f\u00109\u001a\u00020\rH\u0003¢\u0006\u0004\b9\u0010:\u001at\u0010B\u001a\u00020\r2\b\b\u0002\u0010<\u001a\u00020;2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020!0=2\u0006\u0010@\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010,2%\u0010&\u001a!\u0012\u0013\u0012\u00110!¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\r0\u000bj\u0002`%2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\r0\u000bH\u0001¢\u0006\u0004\bB\u0010C¨\u0006F²\u0006\u000e\u0010E\u001a\u00020D8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\u0012\u0010>\u001a\b\u0012\u0004\u0012\u00020!0=8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lur1/d;", "clickProvider", "Lur1/e;", "networkObserver", "Lsz2/a;", "pushNotificationPermissionHelper", "Lma/w0;", "Lmd0/cj2;", "optionalContextInput", "Lkotlin/Function1;", "Lgs1/a;", "", "onConversationClick", "Lkotlin/Function0;", "onSignedOut", "B", "(Landroidx/compose/ui/Modifier;Lur1/d;Lur1/e;Lsz2/a;Lma/w0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;", "uiState", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d;", "viewModel", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "Lbs1/d;", "Las1/c;", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/common/NoItemsActionClick;", "onEmptyActionClick", "onTryAgainClick", "A", "(Landroidx/compose/ui/Modifier;Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;Lur1/e;Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/d;Lur1/d;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;", "Lkotlin/ParameterName;", "name", "item", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageClick;", "onItemClick", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/analytics/TrackAnalytics;", "trackAnalytics", "trackItemImpression", "C", "(Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/c;Lkotlin/jvm/functions/Function1;Lur1/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "imageUrl", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/a;", "type", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "buttonAnalytics", "impressionAnalytics", "r", "(Ljava/lang/String;Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/a;Ljava/lang/String;Las1/c;Las1/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Llg1/h;", "banner", "t", "(Llg1/h;Lur1/e;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/lazy/LazyListState;", "listState", "", "items", "", "counter", "selectedItemId", "x", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/util/List;ILjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "refreshQuery", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b */
/* loaded from: classes18.dex */
public final class C9133b {

    /* compiled from: MessagesScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesScreenKt$MessagesScreen$10$1", m123675f = "MessagesScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44939d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AnalyticsUiState, Unit> f44940e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC9134c f44941f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super AnalyticsUiState, Unit> function1, InterfaceC9134c interfaceC9134c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44940e = function1;
            this.f44941f = interfaceC9134c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f44940e, this.f44941f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f44939d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f44940e.invoke(((InterfaceC9134c.d) this.f44941f).getImpressionAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MessagesScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesScreenKt$MessagesScreen$11$1", m123675f = "MessagesScreen.kt", m123676l = {258}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44942d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC9134c f44943e;

        /* renamed from: f */
        public final /* synthetic */ boolean f44944f;

        /* renamed from: g */
        public final /* synthetic */ Function1<MessageUiState, Unit> f44945g;

        /* renamed from: h */
        public final /* synthetic */ LazyListState f44946h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<List<MessageUiState>> f44947i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC9134c interfaceC9134c, boolean z14, Function1<? super MessageUiState, Unit> function1, LazyListState lazyListState, InterfaceC53426d3<? extends List<MessageUiState>> interfaceC53426d3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f44943e = interfaceC9134c;
            this.f44944f = z14;
            this.f44945g = function1;
            this.f44946h = lazyListState;
            this.f44947i = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f44943e, this.f44944f, this.f44945g, this.f44946h, this.f44947i, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44942d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC9134c interfaceC9134c = this.f44943e;
                boolean z14 = this.f44944f;
                Function1<MessageUiState, Unit> function1 = this.f44945g;
                LazyListState lazyListState = this.f44946h;
                InterfaceC53426d3<List<MessageUiState>> interfaceC53426d3 = this.f44947i;
                InterfaceC9134c.d dVar = (InterfaceC9134c.d) interfaceC9134c;
                if (z14 && dVar.getItemIdClicked() != null && !dVar.getFirstMessageDisplayed()) {
                    Iterator it = C9133b.m35970P(interfaceC53426d3).iterator();
                    int i15 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i15 = -1;
                            break;
                        }
                        if (Intrinsics.m123810e(((MessageUiState) it.next()).getId(), dVar.getItemIdClicked())) {
                            break;
                        }
                        i15++;
                    }
                    if (i15 >= 0) {
                        function1.invoke(C9133b.m35970P(interfaceC53426d3).get(i15));
                        this.f44942d = 1;
                        if (LazyListState.m7687H(lazyListState, i15, 0, this, 2, null) == objM68194g) {
                            return objM68194g;
                        }
                    }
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MessagesScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C9135d f44948d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC9134c f44949e;

        /* renamed from: f */
        public final /* synthetic */ Function1<ConversationTopBarDto, Unit> f44950f;

        /* renamed from: g */
        public final /* synthetic */ C76257d f44951g;

        /* renamed from: h */
        public final /* synthetic */ Context f44952h;

        /* renamed from: i */
        public final /* synthetic */ CommunicationCenterAppContext f44953i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC6984d, AnalyticsUiState, Unit> f44954j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f44955k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f44956l;

        /* compiled from: MessagesScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b$c$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<AnalyticsUiState, Unit> {
            public a(Object obj) {
                super(1, obj, C9135d.class, "trackAnalytics", "trackAnalytics(Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/analytics/AnalyticsUiState;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AnalyticsUiState analyticsUiState) {
                m36005r(analyticsUiState);
                return Unit.f159932a;
            }

            /* renamed from: r */
            public final void m36005r(AnalyticsUiState analyticsUiState) {
                ((C9135d) this.receiver).m36031G3(analyticsUiState);
            }
        }

        /* compiled from: MessagesScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b$c$b */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<MessageUiState, Unit> {
            public b(Object obj) {
                super(1, obj, C9135d.class, "trackItemImpression", "trackItemImpression(Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageUiState messageUiState) {
                m36006r(messageUiState);
                return Unit.f159932a;
            }

            /* renamed from: r */
            public final void m36006r(MessageUiState p04) {
                Intrinsics.checkNotNullParameter(p04, "p0");
                ((C9135d) this.receiver).m36032H3(p04);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(C9135d c9135d, InterfaceC9134c interfaceC9134c, Function1<? super ConversationTopBarDto, Unit> function1, C76257d c76257d, Context context, CommunicationCenterAppContext communicationCenterAppContext, Function2<? super InterfaceC6984d, ? super AnalyticsUiState, Unit> function2, Function0<Unit> function0, Function0<Unit> function02) {
            this.f44948d = c9135d;
            this.f44949e = interfaceC9134c;
            this.f44950f = function1;
            this.f44951g = c76257d;
            this.f44952h = context;
            this.f44953i = communicationCenterAppContext;
            this.f44954j = function2;
            this.f44955k = function0;
            this.f44956l = function02;
        }

        /* renamed from: h */
        public static final Unit m36003h(C9135d c9135d, boolean z14, Function1 function1, C76257d c76257d, Context context, MessageUiState conversation) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            c9135d.m36040z3(conversation, z14);
            if (z14) {
                function1.invoke(new ConversationTopBarDto(conversation));
            } else {
                c76257d.m238892g(context, conversation.getId());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m36004g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(723346164, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesScreen.<anonymous> (MessagesScreen.kt:184)");
            }
            final boolean zM238947u = C76269p.m238947u(interfaceC3048a, 0);
            C9135d c9135d = this.f44948d;
            interfaceC3048a.mo12271u(433485382);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c9135d);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c9135d);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            KFunction kFunction = (KFunction) objMo12199O;
            interfaceC3048a.mo12262r();
            C9135d c9135d2 = this.f44948d;
            interfaceC3048a.mo12271u(433487339);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c9135d2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(c9135d2);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            KFunction kFunction2 = (KFunction) objMo12199O2;
            interfaceC3048a.mo12262r();
            InterfaceC9134c interfaceC9134c = this.f44949e;
            interfaceC3048a.mo12271u(433472377);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f44948d) | interfaceC3048a.mo12274v(zM238947u) | interfaceC3048a.mo12268t(this.f44950f) | interfaceC3048a.mo12203Q(this.f44951g) | interfaceC3048a.mo12203Q(this.f44952h);
            final C9135d c9135d3 = this.f44948d;
            final Function1<ConversationTopBarDto, Unit> function1 = this.f44950f;
            final C76257d c76257d = this.f44951g;
            final Context context = this.f44952h;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function12 = new Function1() { // from class: ds1.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9133b.c.m36003h(c9135d3, zM238947u, function1, c76257d, context, (MessageUiState) obj);
                    }
                };
                interfaceC3048a.mo12187I(function12);
                objMo12199O3 = function12;
            }
            interfaceC3048a.mo12262r();
            C9133b.m35957C(interfaceC9134c, (Function1) objMo12199O3, this.f44953i, this.f44954j, (Function1) kFunction, (Function1) kFunction2, this.f44955k, this.f44956l, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m36004g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MessagesScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesScreenKt$MessagesScreen$8$1", m123675f = "MessagesScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44957d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AnalyticsUiState, Unit> f44958e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC9134c f44959f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super AnalyticsUiState, Unit> function1, InterfaceC9134c interfaceC9134c, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f44958e = function1;
            this.f44959f = interfaceC9134c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f44958e, this.f44959f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f44957d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f44958e.invoke(((InterfaceC9134c.c) this.f44959f).getImpressionAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MessagesScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesScreenKt$MessagesScreen$9$1", m123675f = "MessagesScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44960d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC9134c f44961e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f44962f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC9134c interfaceC9134c, Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f44961e = interfaceC9134c;
            this.f44962f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f44961e, this.f44962f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f44960d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (((InterfaceC9134c.c) this.f44961e).getType() instanceof InterfaceC9132a.b) {
                this.f44962f.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/b$f", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b$f */
    public static final class f implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4126q f44963a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f44964b;

        public f(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            this.f44963a = abstractC4126q;
            this.f44964b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f44963a.mo18746d(this.f44964b);
        }
    }

    /* compiled from: MessagesScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesScreenKt$MessagesScreen$viewModel$1$2$1", m123675f = "MessagesScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44965d;

        /* renamed from: e */
        public final /* synthetic */ C9135d f44966e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<CommunicationCenterConversationsListQuery> f44967f;

        /* renamed from: g */
        public final /* synthetic */ ViewMetadata f44968g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C9135d c9135d, InterfaceC53449i1<CommunicationCenterConversationsListQuery> interfaceC53449i1, ViewMetadata viewMetadata, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f44966e = c9135d;
            this.f44967f = interfaceC53449i1;
            this.f44968g = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f44966e, this.f44967f, this.f44968g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f44965d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f44966e.m36033I3(this.f44967f.getValue(), this.f44968g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MessagesScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesScreenKt$MessagesScreen$viewModel$1$3$1", m123675f = "MessagesScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.b$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44969d;

        /* renamed from: e */
        public final /* synthetic */ C9135d f44970e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<CommunicationCenterConversationsListQuery> f44971f;

        /* renamed from: g */
        public final /* synthetic */ ViewMetadata f44972g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f44973h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C9135d c9135d, InterfaceC53449i1<CommunicationCenterConversationsListQuery> interfaceC53449i1, ViewMetadata viewMetadata, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f44970e = c9135d;
            this.f44971f = interfaceC53449i1;
            this.f44972g = viewMetadata;
            this.f44973h = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f44970e, this.f44971f, this.f44972g, this.f44973h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f44969d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C9133b.m35969O(this.f44973h)) {
                this.f44970e.m36033I3(this.f44971f.getValue(), this.f44972g);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m35955A(Modifier modifier, @NotNull final InterfaceC9134c uiState, @NotNull final CommunicationCenterAppContext networkObserver, @NotNull final C9135d viewModel, @NotNull final C76257d clickProvider, @NotNull final Context context, @NotNull final Function1<? super ConversationTopBarDto, Unit> onConversationClick, @NotNull final Function2<? super InterfaceC6984d, ? super AnalyticsUiState, Unit> onEmptyActionClick, @NotNull final Function0<Unit> onTryAgainClick, @NotNull final Function0<Unit> onSignedOut, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(networkObserver, "networkObserver");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onConversationClick, "onConversationClick");
        Intrinsics.checkNotNullParameter(onEmptyActionClick, "onEmptyActionClick");
        Intrinsics.checkNotNullParameter(onTryAgainClick, "onTryAgainClick");
        Intrinsics.checkNotNullParameter(onSignedOut, "onSignedOut");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1510307920);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(uiState) : interfaceC3048aMo12172C.mo12203Q(uiState) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(networkObserver) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(context) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onConversationClick) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 128) != 0) {
            i16 |= 12582912;
        } else if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onEmptyActionClick) ? 8388608 : 4194304;
        }
        if ((i15 & 256) != 0) {
            i16 |= 100663296;
        } else if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onTryAgainClick) ? 67108864 : 33554432;
        }
        if ((i15 & 512) != 0) {
            i16 |= 805306368;
        } else if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onSignedOut) ? 536870912 : 268435456;
        }
        if ((306783379 & i16) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            if (i17 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1510307920, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesScreen (MessagesScreen.kt:177)");
            }
            Modifier modifier4 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2774l3.m10993a(C3519q2.m15206a(C2043r1.m7571f(modifier2, 0.0f, 1, null), "MessagesContainer"), null, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, 0.0f, C76975c.m241308e(723346164, true, new c(viewModel, uiState, onConversationClick, clickProvider, context, networkObserver, onEmptyActionClick, onTryAgainClick, onSignedOut), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1572864, 58);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9133b.m35968N(modifier3, uiState, networkObserver, viewModel, clickProvider, context, onConversationClick, onEmptyActionClick, onTryAgainClick, onSignedOut, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015d  */
    @com.eg.sharedui.NoTestCoverageGenerated
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m35956B(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final ur1.C76257d r25, @org.jetbrains.annotations.NotNull final ur1.CommunicationCenterAppContext r26, @org.jetbrains.annotations.NotNull final sz2.InterfaceC71247a r27, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.OptionalContextInput> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super gs1.ConversationTopBarDto, kotlin.Unit> r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.C9133b.m35956B(androidx.compose.ui.Modifier, ur1.d, ur1.e, sz2.a, ma.w0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final void m35957C(@NotNull InterfaceC9134c uiState, @NotNull final Function1<? super MessageUiState, Unit> onItemClick, @NotNull final CommunicationCenterAppContext networkObserver, @NotNull final Function2<? super InterfaceC6984d, ? super AnalyticsUiState, Unit> onEmptyActionClick, @NotNull final Function1<? super AnalyticsUiState, Unit> trackAnalytics, @NotNull final Function1<? super MessageUiState, Unit> trackItemImpression, @NotNull Function0<Unit> onTryAgainClick, @NotNull final Function0<Unit> onSignedOut, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Function0<Unit> function0;
        InterfaceC9134c interfaceC9134c;
        Object bVar;
        LazyListState lazyListState;
        InterfaceC53426d3 interfaceC53426d3;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(networkObserver, "networkObserver");
        Intrinsics.checkNotNullParameter(onEmptyActionClick, "onEmptyActionClick");
        Intrinsics.checkNotNullParameter(trackAnalytics, "trackAnalytics");
        Intrinsics.checkNotNullParameter(trackItemImpression, "trackItemImpression");
        Intrinsics.checkNotNullParameter(onTryAgainClick, "onTryAgainClick");
        Intrinsics.checkNotNullParameter(onSignedOut, "onSignedOut");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-536339919);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(uiState) : interfaceC3048aMo12172C.mo12203Q(uiState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onItemClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(networkObserver) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onEmptyActionClick) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(trackAnalytics) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(trackItemImpression) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTryAgainClick) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSignedOut) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onTryAgainClick;
            interfaceC9134c = uiState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-536339919, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesScreen (MessagesScreen.kt:216)");
            }
            boolean zM238947u = C76269p.m238947u(interfaceC3048aMo12172C, 0);
            if (Intrinsics.m123810e(uiState, InterfaceC9134c.b.f44975a)) {
                interfaceC3048aMo12172C.mo12271u(1491812645);
                m35997v(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                function0 = onTryAgainClick;
                interfaceC9134c = uiState;
            } else {
                if (uiState instanceof InterfaceC9134c.c) {
                    interfaceC3048aMo12172C.mo12271u(1491919285);
                    InterfaceC9134c.c cVar = (InterfaceC9134c.c) uiState;
                    Integer numValueOf = Integer.valueOf(cVar.getCounter());
                    InterfaceC9132a type = cVar.getType();
                    interfaceC3048aMo12172C.mo12271u(602317049);
                    int i16 = i15 & 14;
                    boolean z14 = ((i15 & 57344) == 16384) | (i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(uiState)));
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new d(trackAnalytics, uiState, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167426f(numValueOf, type, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
                    InterfaceC9132a type2 = cVar.getType();
                    interfaceC3048aMo12172C.mo12271u(602320899);
                    boolean z15 = (i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(uiState))) | ((29360128 & i15) == 8388608);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new e(uiState, onSignedOut, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167427g(type2, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
                    m35993r(cVar.getImageUrl(), cVar.getType(), cVar.getCom.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT java.lang.String(), cVar.getButtonClickAnalytics(), cVar.getImpressionAnalytics(), onEmptyActionClick, interfaceC3048aMo12172C, (i15 << 6) & 458752);
                    interfaceC3048aMo12172C.mo12262r();
                    function0 = onTryAgainClick;
                    interfaceC9134c = uiState;
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                } else {
                    int i17 = i15;
                    if (uiState instanceof InterfaceC9134c.d) {
                        interfaceC3048aMo12172C.mo12271u(1492670508);
                        LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
                        InterfaceC9134c.d dVar = (InterfaceC9134c.d) uiState;
                        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(dVar.m36018e(), interfaceC3048aMo12172C, 0);
                        int counter = dVar.getCounter();
                        Integer numValueOf2 = Integer.valueOf(counter);
                        interfaceC3048aMo12172C.mo12271u(602345145);
                        int i18 = i17 & 14;
                        boolean z16 = (i18 == 4 || ((i17 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(uiState))) | ((i17 & 57344) == 16384);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new a(trackAnalytics, uiState, null);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90423g0.m167427g(numValueOf2, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
                        String itemIdClicked = dVar.getItemIdClicked();
                        interfaceC3048aMo12172C.mo12271u(602349555);
                        boolean zMo12274v = (i18 == 4 || ((i17 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(uiState))) | interfaceC3048aMo12172C.mo12274v(zM238947u) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167631r) | ((i17 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12274v || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            lazyListState = lazyListStateM7737c;
                            interfaceC53426d3 = interfaceC53426d3M167631r;
                            function0 = onTryAgainClick;
                            bVar = new b(uiState, zM238947u, onItemClick, lazyListState, interfaceC53426d3, null);
                            interfaceC9134c = uiState;
                            interfaceC3048aMo12172C.mo12187I(bVar);
                        } else {
                            interfaceC9134c = uiState;
                            lazyListState = lazyListStateM7737c;
                            interfaceC53426d3 = interfaceC53426d3M167631r;
                            bVar = objMo12199O4;
                            function0 = onTryAgainClick;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90423g0.m167427g(itemIdClicked, (Function2) bVar, interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                        m35999x(lazyListState, m35970P(interfaceC53426d3), counter, dVar.getItemIdClicked(), onItemClick, trackItemImpression, interfaceC3048aMo12172C, ((i17 << 9) & 57344) | (i17 & 458752), 0);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        function0 = onTryAgainClick;
                        interfaceC9134c = uiState;
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                        if (!(interfaceC9134c instanceof InterfaceC9134c.a)) {
                            interfaceC3048aMo12172C.mo12271u(602312831);
                            interfaceC3048aMo12172C.mo12262r();
                            throw new NoWhenBranchMatchedException();
                        }
                        interfaceC3048aMo12172C.mo12271u(1493767691);
                        m35995t(((InterfaceC9134c.a) interfaceC9134c).getBanner(), networkObserver, function0, interfaceC3048aMo12172C, ((i17 >> 3) & 112) | ((i17 >> 12) & 896));
                        interfaceC3048aMo12172C.mo12262r();
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function0<Unit> function02 = function0;
            final InterfaceC9134c interfaceC9134c2 = interfaceC9134c;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9133b.m35971Q(interfaceC9134c2, onItemClick, networkObserver, onEmptyActionClick, trackAnalytics, trackItemImpression, function02, onSignedOut, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m35958D() {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final InterfaceC53418c0 m35959E(InterfaceC4149x interfaceC4149x, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        AbstractC4126q lifecycle = interfaceC4149x.getLifecycle();
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: ds1.v
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C9133b.m35960F(interfaceC53449i1, interfaceC4149x2, aVar);
            }
        };
        lifecycle.mo18743a(interfaceC4139u);
        return new f(lifecycle, interfaceC4139u);
    }

    /* renamed from: F */
    public static final void m35960F(InterfaceC53449i1 interfaceC53449i1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        m35972R(interfaceC53449i1, event == AbstractC4126q.a.ON_RESUME);
    }

    /* renamed from: G */
    public static final InterfaceC9134c m35961G(InterfaceC53426d3<? extends InterfaceC9134c> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: H */
    public static final Unit m35962H(C76257d c76257d, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC71247a.a from) {
        Intrinsics.checkNotNullParameter(from, "from");
        c76257d.m238900o(from);
        interfaceC53449i1.setValue(from);
        interfaceC53449i12.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m35963I(C9135d c9135d, C76257d c76257d, Context context, Function1 function1, InterfaceC6984d actionType, AnalyticsUiState analyticsUiState) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        c9135d.m36031G3(analyticsUiState);
        if (Intrinsics.m123810e(actionType, InterfaceC6984d.b.f36504a)) {
            c76257d.m238902q(context);
        } else if (Intrinsics.m123810e(actionType, InterfaceC6984d.a.f36503a)) {
            function1.invoke(InterfaceC71247a.a.f285452e);
        } else if (!Intrinsics.m123810e(actionType, InterfaceC6984d.c.f36505a)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m35964J(C9135d c9135d, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        if (z14) {
            c9135d.m36028B3((InterfaceC71247a.a) interfaceC53449i1.getValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m35965K(C9135d c9135d, InterfaceC53449i1 interfaceC53449i1, ViewMetadata viewMetadata) {
        c9135d.m36033I3((CommunicationCenterConversationsListQuery) interfaceC53449i1.getValue(), viewMetadata);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m35966L(Function0 function0, C9135d c9135d) {
        function0.invoke();
        c9135d.m36029C3();
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m35967M(Modifier modifier, C76257d c76257d, CommunicationCenterAppContext communicationCenterAppContext, InterfaceC71247a interfaceC71247a, AbstractC46506w0 abstractC46506w0, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35956B(modifier, c76257d, communicationCenterAppContext, interfaceC71247a, abstractC46506w0, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m35968N(Modifier modifier, InterfaceC9134c interfaceC9134c, CommunicationCenterAppContext communicationCenterAppContext, C9135d c9135d, C76257d c76257d, Context context, Function1 function1, Function2 function2, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35955A(modifier, interfaceC9134c, communicationCenterAppContext, c9135d, c76257d, context, function1, function2, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final boolean m35969O(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: P */
    public static final List<MessageUiState> m35970P(InterfaceC53426d3<? extends List<MessageUiState>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: Q */
    public static final Unit m35971Q(InterfaceC9134c interfaceC9134c, Function1 function1, CommunicationCenterAppContext communicationCenterAppContext, Function2 function2, Function1 function12, Function1 function13, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m35957C(interfaceC9134c, function1, communicationCenterAppContext, function2, function12, function13, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m35972R(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: S */
    public static final String m35973S() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: r */
    public static final void m35993r(final String str, final InterfaceC9132a interfaceC9132a, final String str2, final AnalyticsUiState analyticsUiState, final AnalyticsUiState analyticsUiState2, final Function2<? super InterfaceC6984d, ? super AnalyticsUiState, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        NoItemsContent noItemsContent;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1846480024);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC9132a) : interfaceC3048aMo12172C.mo12203Q(interfaceC9132a) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(analyticsUiState) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(analyticsUiState2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1846480024, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesEmptyScreen (MessagesScreen.kt:290)");
            }
            if (interfaceC9132a instanceof InterfaceC9132a.b) {
                InterfaceC9132a.b bVar = (InterfaceC9132a.b) interfaceC9132a;
                String title = bVar.getTitle();
                if (title == null) {
                    title = "";
                }
                String description = bVar.getDescription();
                noItemsContent = new NoItemsContent(title, description != null ? description : "");
            } else {
                if (!(interfaceC9132a instanceof InterfaceC9132a.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC9132a.a aVar = (InterfaceC9132a.a) interfaceC9132a;
                noItemsContent = new NoItemsContent(aVar.getTitle(), aVar.getDescription());
            }
            NoItemsContent noItemsContent2 = noItemsContent;
            InterfaceC6984d actionType = interfaceC9132a.getActionType();
            C6990j.m29814e(str, noItemsContent2, actionType != null ? new NoItemsAction(str2, actionType, analyticsUiState, analyticsUiState2) : null, function2, null, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 6) & 7168), 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9133b.m35994s(str, interfaceC9132a, str2, analyticsUiState, analyticsUiState2, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m35994s(String str, InterfaceC9132a interfaceC9132a, String str2, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m35993r(str, interfaceC9132a, str2, analyticsUiState, analyticsUiState2, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m35995t(final Banner banner, final CommunicationCenterAppContext communicationCenterAppContext, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1222708549);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(banner) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(communicationCenterAppContext) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1222708549, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesErrorScreen (MessagesScreen.kt:316)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "MessagesErrorScreen");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (communicationCenterAppContext.getIsInternetAvailable()) {
                interfaceC3048aMo12172C.mo12271u(1410441111);
                C90460h2.m263737g(null, C76271r.m238952a(banner, function0), interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1410627824);
                C90460h2.m263734d(function0, interfaceC3048aMo12172C, (i15 >> 6) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9133b.m35996u(banner, communicationCenterAppContext, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m35996u(Banner banner, CommunicationCenterAppContext communicationCenterAppContext, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m35995t(banner, communicationCenterAppContext, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m35997v(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(900066690);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(900066690, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessagesLoadingScreen (MessagesScreen.kt:330)");
            }
            C6982b.m29803b(interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9133b.m35998w(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m35998w(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35997v(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0134  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m35999x(androidx.compose.foundation.lazy.LazyListState r20, @org.jetbrains.annotations.NotNull final java.util.List<com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.MessageUiState> r21, final int r22, final java.lang.String r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.MessageUiState, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.MessageUiState, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.C9133b.m35999x(androidx.compose.foundation.lazy.LazyListState, java.util.List, int, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m36000y(List list, int i14, String str, Function1 function1, Function1 function12, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        C23084m.m67609p(LazyColumn, list, i14, str, function1, function12);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m36001z(LazyListState lazyListState, List list, int i14, String str, Function1 function1, Function1 function12, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m35999x(lazyListState, list, i14, str, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
