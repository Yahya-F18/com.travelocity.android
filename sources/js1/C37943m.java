package js1;

import a03.C0083j;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bk0.C6676g;
import bk0.ViewMetadata;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.clickstream.serde.Key;
import db3.C21585p;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.List;
import js1.C37943m;
import kotlin.C35518x;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C83725b1;
import kotlin.C83778k0;
import kotlin.C83786l2;
import kotlin.C90423g0;
import kotlin.EnumC83768i2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import ks1.C41671q1;
import lg1.Banner;
import lg1.EmptyState;
import ls1.C45142f;
import md0.ContextInput;
import md0.ss0;
import ns1.C55985e;
import ns1.C55989i;
import ns1.C55990j;
import ns1.C55993m;
import ns1.C55994n;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import os1.ConversationModel;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p699wb.CommunicationCenterConversationViewQuery;
import p727x4.C81550a;
import p727x4.C81552c;
import ps1.AttachmentUploadResponse;
import pz2.C61719f;
import qs1.FileUploadModel;
import qs1.SendMessageModel;
import re.CommunicationCenterConversationMetadataFragment;
import re.CommunicationCenterMessageInputFragment;
import rz2.C66892f0;
import rz2.C66903q;
import tr1.C74043a;
import tr1.C74047e;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ur1.C76257d;
import ur1.EnumC76260g;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vr1.C78266c;
import w12.EnumC78671a;
import wr1.C80805b;
import xv3.InterfaceC84103o0;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: ConversationDetails.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aU\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aM\u0010\u0017\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010\u001b\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010!\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b!\u0010\"\u001al\u00103\u001a\u00020\u0010*\u00020#2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u000f\u001a\u00020\u000e2!\u00102\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u00100.H\u0003¢\u0006\u0004\b3\u00104\u001a\u0087\u0001\u0010>\u001a\u00020\u0010*\u00020#2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u00106\u001a\u0002052\u0006\u0010\r\u001a\u00020\f2\u0006\u00108\u001a\u0002072<\u0010=\u001a8\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(:\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020;0'¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u001009H\u0003¢\u0006\u0004\b>\u0010?¨\u0006B²\u0006\u0012\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020@8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/h$g;", "state", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Liz2/c;", "forceRefresh", "La03/j;", "mutationsViewModel", "Lns1/j;", "attachmentViewModelFactory", "Landroidx/compose/material/h3;", "snackbarHostState", "Lur1/d;", "clickProvider", "", "l", "(Ln0/d3;Ljava/lang/String;Liz2/c;La03/j;Lns1/j;Landroidx/compose/material/h3;Lur1/d;Landroidx/compose/runtime/a;II)V", "Luz2/d$c;", "result", "Ltz2/u;", "telemetryProvider", "n", "(Luz2/d$c;Ljava/lang/String;La03/j;Lns1/j;Lur1/d;Landroidx/compose/material/h3;Ltz2/u;Landroidx/compose/runtime/a;I)V", "Lns1/n;", "conversationDetailsViewModelFactory", "y", "(Luz2/d$c;Lns1/n;Lns1/j;Landroidx/compose/material/h3;Lur1/d;Landroidx/compose/runtime/a;I)V", "Lwb/h$b;", "commCenter", "Ltr1/a;", "analytics", "w", "(Lwb/h$b;Ltr1/a;Ltz2/u;Landroidx/compose/runtime/a;I)V", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/g;", "list", "sendMsg", "", "Los1/a;", "conversationModelList", "Lre/vg;", Key.METADATA, "Lns1/e;", "attachmentDetailViewModel", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "conversationModel", "retryClickAction", "p", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Ljava/util/List;Lre/vg;Lns1/e;Lur1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lqs1/a0;", "sendMessageModel", "Lns1/i;", "attachmentUploadViewModel", "Lkotlin/Function2;", GrowthMobileProviderImpl.MESSAGE, "Lps1/e;", "validAttachments", "onClickSend", "D", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/g;Landroidx/constraintlayout/compose/g;Ljava/util/List;Lqs1/a0;Landroidx/compose/material/h3;Lns1/i;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lxr1/i2;", "isKeyboardOpen", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: js1.m */
/* loaded from: classes18.dex */
public final class C37943m {

    /* compiled from: ConversationDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: js1.m$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, InterfaceC35841c.class, "invoke", "invoke()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC35841c) this.receiver).invoke();
        }
    }

    /* compiled from: ConversationDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.ConversationDetailsKt$ConversationDetails$1$2$1", m123675f = "ConversationDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: js1.m$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145894d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f145895e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C76257d c76257d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f145895e = c76257d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f145895e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f145894d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f145895e.m238901p(EnumC76260g.f309389f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConversationDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.ConversationDetailsKt$ConversationDetails$1$4$1", m123675f = "ConversationDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: js1.m$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145896d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f145897e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f145898f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35841c f145899g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, InterfaceC35841c interfaceC35841c, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f145897e = interfaceC77835d;
            this.f145898f = interfaceC84103o0;
            this.f145899g = interfaceC35841c;
        }

        /* renamed from: n */
        public static final Unit m113741n(InterfaceC35841c interfaceC35841c, C45142f c45142f) {
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f145897e, this.f145898f, this.f145899g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f145896d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f145897e;
            KClass kClassM123839c = Reflection.m123839c(C45142f.class);
            InterfaceC84103o0 interfaceC84103o0 = this.f145898f;
            final InterfaceC35841c interfaceC35841c = this.f145899g;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: js1.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C37943m.c.m113741n(interfaceC35841c, (C45142f) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConversationDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: js1.m$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d.Success<CommunicationCenterConversationViewQuery.Data> f145900d;

        /* renamed from: e */
        public final /* synthetic */ C0083j f145901e;

        /* renamed from: f */
        public final /* synthetic */ String f145902f;

        /* renamed from: g */
        public final /* synthetic */ C74043a f145903g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f145904h;

        /* renamed from: i */
        public final /* synthetic */ C55990j f145905i;

        /* renamed from: j */
        public final /* synthetic */ C2749h3 f145906j;

        /* renamed from: k */
        public final /* synthetic */ C76257d f145907k;

        public d(AbstractC76863d.Success<CommunicationCenterConversationViewQuery.Data> success, C0083j c0083j, String str, C74043a c74043a, InterfaceC74589u interfaceC74589u, C55990j c55990j, C2749h3 c2749h3, C76257d c76257d) {
            this.f145900d = success;
            this.f145901e = c0083j;
            this.f145902f = str;
            this.f145903g = c74043a;
            this.f145904h = interfaceC74589u;
            this.f145905i = c55990j;
            this.f145906j = c2749h3;
            this.f145907k = c76257d;
        }

        /* renamed from: a */
        public final void m113742a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-956702532, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.ConversationDetailsSuccess.<anonymous> (ConversationDetails.kt:183)");
            }
            C37943m.m113738y(this.f145900d, new C55994n(this.f145901e, this.f145902f, this.f145903g, this.f145904h), this.f145905i, this.f145906j, this.f145907k, interfaceC3048a, AbstractC76863d.Success.f311906j);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m113742a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConversationDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.ConversationDetailsKt$ConversationList$1$1", m123675f = "ConversationDetails.kt", m123676l = {289}, m123677m = "invokeSuspend")
    /* renamed from: js1.m$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145908d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f145909e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(LazyListState lazyListState, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f145909e = lazyListState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f145909e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f145908d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListState = this.f145909e;
                this.f145908d = 1;
                if (LazyListState.m7693h(lazyListState, 0, 0, this, 2, null) == objM68194g) {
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: js1.m$f */
    public static final class f extends Lambda implements Function1 {

        /* renamed from: d */
        public static final f f145910d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((ConversationModel) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(ConversationModel conversationModel) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: js1.m$g */
    public static final class g extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f145911d;

        /* renamed from: e */
        public final /* synthetic */ List f145912e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function1 function1, List list) {
            super(1);
            this.f145911d = function1;
            this.f145912e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f145911d.invoke(this.f145912e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: js1.m$h */
    public static final class h extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f145913d;

        /* renamed from: e */
        public final /* synthetic */ List f145914e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function1 function1, List list) {
            super(1);
            this.f145913d = function1;
            this.f145914e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f145913d.invoke(this.f145914e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: js1.m$i */
    public static final class i extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f145915d;

        /* renamed from: e */
        public final /* synthetic */ CommunicationCenterConversationMetadataFragment f145916e;

        /* renamed from: f */
        public final /* synthetic */ C55985e f145917f;

        /* renamed from: g */
        public final /* synthetic */ C76257d f145918g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f145919h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List list, CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment, C55985e c55985e, C76257d c76257d, Function1 function1) {
            super(4);
            this.f145915d = list;
            this.f145916e = communicationCenterConversationMetadataFragment;
            this.f145917f = c55985e;
            this.f145918g = c76257d;
            this.f145919h = function1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            ConversationModel conversationModel = (ConversationModel) this.f145915d.get(i14);
            interfaceC3048a.mo12271u(1932651165);
            C41671q1.m131356g(conversationModel, this.f145916e, InterfaceC2082c.m7749i(interfaceC2082c, Modifier.INSTANCE, null, null, null, 7, null), this.f145917f, this.f145918g, this.f145919h, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ConversationDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.ConversationDetailsKt$ConversationLoadedAction$1$1", m123675f = "ConversationDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: js1.m$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145920d;

        /* renamed from: e */
        public final /* synthetic */ C74043a f145921e;

        /* renamed from: f */
        public final /* synthetic */ CommunicationCenterConversationViewQuery.CommunicationCenter f145922f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f145923g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C74043a c74043a, CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter, InterfaceC74589u interfaceC74589u, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f145921e = c74043a;
            this.f145922f = communicationCenter;
            this.f145923g = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f145921e, this.f145922f, this.f145923g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f145920d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f145921e.m233473i(this.f145922f);
            InterfaceC74589u.a.m234666c(this.f145923g, new SystemEvent("SharedUIAndroid_CommunicationCenterConversationViewQuery", EnumC86408b.f356600e), C41076s.m123584f(new Pair("success", String.valueOf(C80805b.m255694e(this.f145922f).size()))), null, null, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: js1.m$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f145924d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C3673l0 c3673l0) {
            super(1);
            this.f145924d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f145924d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: js1.m$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f145925d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f145926e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f145927f;

        /* renamed from: g */
        public final /* synthetic */ CommunicationCenterConversationViewQuery.CommunicationCenter f145928g;

        /* renamed from: h */
        public final /* synthetic */ C55990j f145929h;

        /* renamed from: i */
        public final /* synthetic */ C76257d f145930i;

        /* renamed from: j */
        public final /* synthetic */ SendMessageModel f145931j;

        /* renamed from: k */
        public final /* synthetic */ C55993m f145932k;

        /* renamed from: l */
        public final /* synthetic */ ContextInput f145933l;

        /* renamed from: m */
        public final /* synthetic */ ViewMetadata f145934m;

        /* renamed from: n */
        public final /* synthetic */ C2749h3 f145935n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53426d3 f145936o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter, C55990j c55990j, C76257d c76257d, SendMessageModel sendMessageModel, C55993m c55993m, ContextInput contextInput, ViewMetadata viewMetadata, C2749h3 c2749h3, InterfaceC53426d3 interfaceC53426d3) {
            super(2);
            this.f145926e = constraintLayoutScope;
            this.f145927f = function0;
            this.f145928g = communicationCenter;
            this.f145929h = c55990j;
            this.f145930i = c76257d;
            this.f145931j = sendMessageModel;
            this.f145932k = c55993m;
            this.f145933l = contextInput;
            this.f145934m = viewMetadata;
            this.f145935n = c2749h3;
            this.f145936o = interfaceC53426d3;
            this.f145925d = i14;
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
            int helpersHashCode = this.f145926e.getHelpersHashCode();
            this.f145926e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f145926e;
            interfaceC3048a.mo12271u(-345441649);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            List listM113705C = C37943m.m113705C(this.f145936o);
            CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragmentM255691b = C80805b.m255691b(this.f145928g);
            interfaceC3048a.mo12197N(1729797275);
            C81550a c81550a = C81550a.f337110a;
            InterfaceC4101i1 interfaceC4101i1M258235a = c81550a.m258235a(interfaceC3048a, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C55985e.class), interfaceC4101i1M258235a, null, this.f145929h, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12221Z();
            C55985e c55985e = (C55985e) abstractC4086d1M258242e;
            C76257d c76257d = this.f145930i;
            interfaceC3048a.mo12271u(-980962690);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f145928g) | interfaceC3048a.mo12203Q(this.f145931j) | interfaceC3048a.mo12203Q(this.f145932k) | interfaceC3048a.mo12203Q(this.f145933l) | interfaceC3048a.mo12203Q(this.f145934m);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new n(this.f145928g, this.f145931j, this.f145932k, this.f145933l, this.f145934m);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            int i15 = ConstraintLayoutScope.f20191i;
            C37943m.m113729p(constraintLayoutScope, c3662gM15583a, c3662gM15584b, listM113705C, communicationCenterConversationMetadataFragmentM255691b, c55985e, c76257d, (Function1) objMo12199O, interfaceC3048a, i15 | 8);
            List listM113705C2 = C37943m.m113705C(this.f145936o);
            SendMessageModel sendMessageModel = this.f145931j;
            C2749h3 c2749h3 = this.f145935n;
            interfaceC3048a.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a2 = c81550a.m258235a(interfaceC3048a, 6);
            if (interfaceC4101i1M258235a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e2 = C81552c.m258242e(Reflection.m123839c(C55989i.class), interfaceC4101i1M258235a2, null, this.f145929h, interfaceC4101i1M258235a2 instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a2).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12221Z();
            C55989i c55989i = (C55989i) abstractC4086d1M258242e2;
            interfaceC3048a.mo12271u(-980946590);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f145928g) | interfaceC3048a.mo12203Q(this.f145931j) | interfaceC3048a.mo12203Q(this.f145932k) | interfaceC3048a.mo12203Q(this.f145933l) | interfaceC3048a.mo12203Q(this.f145934m);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new o(this.f145928g, this.f145931j, this.f145932k, this.f145933l, this.f145934m);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C37943m.m113706D(constraintLayoutScope, c3662gM15583a, c3662gM15584b, listM113705C2, sendMessageModel, c2749h3, c55989i, (Function2) objMo12199O2, interfaceC3048a, i15 | 8);
            interfaceC3048a.mo12262r();
            if (this.f145926e.getHelpersHashCode() != helpersHashCode) {
                this.f145927f.invoke();
            }
        }
    }

    /* compiled from: ConversationDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.ConversationDetailsKt$DisplayConversationList$1$1", m123675f = "ConversationDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: js1.m$m */
    public static final class m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145937d;

        /* renamed from: e */
        public final /* synthetic */ C55993m f145938e;

        /* renamed from: f */
        public final /* synthetic */ CommunicationCenterConversationViewQuery.CommunicationCenter f145939f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C55993m c55993m, CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f145938e = c55993m;
            this.f145939f = communicationCenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f145938e, this.f145939f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f145937d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f145938e.m174766y3(C80805b.m255694e(this.f145939f));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConversationDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: js1.m$n */
    public static final class n implements Function1<ConversationModel, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationCenterConversationViewQuery.CommunicationCenter f145940d;

        /* renamed from: e */
        public final /* synthetic */ SendMessageModel f145941e;

        /* renamed from: f */
        public final /* synthetic */ C55993m f145942f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f145943g;

        /* renamed from: h */
        public final /* synthetic */ ViewMetadata f145944h;

        public n(CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter, SendMessageModel sendMessageModel, C55993m c55993m, ContextInput contextInput, ViewMetadata viewMetadata) {
            this.f145940d = communicationCenter;
            this.f145941e = sendMessageModel;
            this.f145942f = c55993m;
            this.f145943g = contextInput;
            this.f145944h = viewMetadata;
        }

        /* renamed from: a */
        public final void m113743a(ConversationModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            C37943m.m113739z(this.f145940d, this.f145941e, this.f145942f, this.f145943g, this.f145944h, model.m182503f(), model.m182500c(), model.getId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConversationModel conversationModel) {
            m113743a(conversationModel);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConversationDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: js1.m$o */
    public /* synthetic */ class o extends AdaptedFunctionReference implements Function2<String, List<? extends AttachmentUploadResponse>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationCenterConversationViewQuery.CommunicationCenter f145945d;

        /* renamed from: e */
        public final /* synthetic */ SendMessageModel f145946e;

        /* renamed from: f */
        public final /* synthetic */ C55993m f145947f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f145948g;

        /* renamed from: h */
        public final /* synthetic */ ViewMetadata f145949h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter, SendMessageModel sendMessageModel, C55993m c55993m, ContextInput contextInput, ViewMetadata viewMetadata) {
            super(2, Intrinsics.Kotlin.class, "attemptSendMessage", "DisplayConversationList$attemptSendMessage(Lcom/bex/graphqlmodels/CommunicationCenterConversationViewQuery$CommunicationCenter;Lcom/eg/shareduicomponents/communicationcenter/model/cc/SendMessageModel;Lcom/eg/shareduicomponents/communicationcenter/legacy/viewmodel/ConversationDetailsViewModel;Lcom/bex/graphqlmodels/type/ContextInput;Lcom/eg/android/core/view_metadata/ViewMetadata;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", 0);
            this.f145945d = communicationCenter;
            this.f145946e = sendMessageModel;
            this.f145947f = c55993m;
            this.f145948g = contextInput;
            this.f145949h = viewMetadata;
        }

        /* renamed from: a */
        public final void m113744a(String p04, List<AttachmentUploadResponse> p14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            C37943m.m113703A(this.f145945d, this.f145946e, this.f145947f, this.f145948g, this.f145949h, p04, p14, null, 128, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends AttachmentUploadResponse> list) {
            m113744a(str, list);
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static /* synthetic */ void m113703A(CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter, SendMessageModel sendMessageModel, C55993m c55993m, ContextInput contextInput, ViewMetadata viewMetadata, String str, List list, String str2, int i14, Object obj) {
        m113739z(communicationCenter, sendMessageModel, c55993m, contextInput, viewMetadata, str, list, (i14 & 128) != 0 ? null : str2);
    }

    /* renamed from: B */
    public static final Unit m113704B(AbstractC76863d.Success success, C55994n c55994n, C55990j c55990j, C2749h3 c2749h3, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m113738y(success, c55994n, c55990j, c2749h3, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final List<ConversationModel> m113705C(InterfaceC53426d3<? extends List<ConversationModel>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: D */
    public static final void m113706D(final ConstraintLayoutScope constraintLayoutScope, final C3662g c3662g, final C3662g c3662g2, final List<ConversationModel> list, final SendMessageModel sendMessageModel, final C2749h3 c2749h3, final C55989i c55989i, final Function2<? super String, ? super List<AttachmentUploadResponse>, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C2749h3 c2749h32;
        Function2<? super String, ? super List<AttachmentUploadResponse>, Unit> function22;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-839947787);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) : interfaceC3048aMo12172C.mo12203Q(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sendMessageModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            c2749h32 = c2749h3;
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h32) ? 131072 : 65536;
        } else {
            c2749h32 = c2749h3;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55989i) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            function22 = function2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 8388608 : 4194304;
        } else {
            function22 = function2;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-839947787, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.MessageInput (ConversationDetails.kt:329)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(657212993);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: js1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C37943m.m113707E(list, c3662g, (C3660f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C37952v.m113754c(constraintLayoutScope.m15580o(companion, c3662g2, (Function1) objMo12199O), sendMessageModel, c2749h32, c55989i, function22, interfaceC3048aMo12172C, (i15 >> 9) & 65520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: js1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37943m.m113708F(constraintLayoutScope, c3662g, c3662g2, list, sendMessageModel, c2749h3, c55989i, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m113707E(List list, C3662g c3662g, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        if (!list.isEmpty()) {
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        }
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m113708F(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, List list, SendMessageModel sendMessageModel, C2749h3 c2749h3, C55989i c55989i, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m113706D(constraintLayoutScope, c3662g, c3662g2, list, sendMessageModel, c2749h3, c55989i, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0131  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m113725l(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.CommunicationCenterConversationViewQuery.Data>> r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, iz2.InterfaceC35841c r27, @org.jetbrains.annotations.NotNull final a03.C0083j r28, @org.jetbrains.annotations.NotNull final ns1.C55990j r29, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2749h3 r30, @org.jetbrains.annotations.NotNull final ur1.C76257d r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: js1.C37943m.m113725l(n0.d3, java.lang.String, iz2.c, a03.j, ns1.j, androidx.compose.material.h3, ur1.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m113726m(InterfaceC53426d3 interfaceC53426d3, String str, InterfaceC35841c interfaceC35841c, C0083j c0083j, C55990j c55990j, C2749h3 c2749h3, C76257d c76257d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m113725l(interfaceC53426d3, str, interfaceC35841c, c0083j, c55990j, c2749h3, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m113727n(final AbstractC76863d.Success<CommunicationCenterConversationViewQuery.Data> success, final String str, final C0083j c0083j, final C55990j c55990j, final C76257d c76257d, final C2749h3 c2749h3, final InterfaceC74589u interfaceC74589u, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-955399592);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(success) : interfaceC3048aMo12172C.mo12203Q(success) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c0083j) : interfaceC3048aMo12172C.mo12203Q(c0083j) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(c55990j) : interfaceC3048aMo12172C.mo12203Q(c55990j) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-955399592, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.ConversationDetailsSuccess (ConversationDetails.kt:152)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            EmptyState emptyStateM255692c = C80805b.m255692c(success);
            Banner bannerM255693d = C80805b.m255693d(success);
            C74043a c74043a = new C74043a(tracking, C74047e.f299171a);
            if (emptyStateM255692c != null) {
                interfaceC3048aMo12172C.mo12271u(802258691);
                C83725b1.m263684n(emptyStateM255692c, c76257d, c74043a, interfaceC3048aMo12172C, (i15 >> 9) & 112);
                SystemEvent systemEvent = new SystemEvent("SharedUIAndroid_CommunicationCenterConversationViewQuery", EnumC86408b.f356600e);
                Pair pair = new Pair("empty_state_title", C78266c.m245852q(emptyStateM255692c));
                ss0 emptyStateType = emptyStateM255692c.getEmptyStateType();
                String strName = emptyStateType != null ? emptyStateType.name() : null;
                if (strName == null) {
                    strName = "";
                }
                InterfaceC74589u.a.m234666c(interfaceC74589u, systemEvent, C41077t.m123594n(pair, new Pair("empty_state_type", strName)), null, null, 12, null);
                interfaceC3048aMo12172C.mo12262r();
            } else if (bannerM255693d != null) {
                interfaceC3048aMo12172C.mo12271u(802730573);
                C83778k0.m263786G(bannerM255693d, interfaceC3048aMo12172C, 0);
                InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("SharedUIAndroid_CommunicationCenterConversationViewQuery", EnumC86408b.f356600e), C41076s.m123584f(new Pair("banner", bannerM255693d.getTitle())), null, null, 12, null);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(803032513);
                C53482q.m167585a(C21585p.m63429j().m167645d(C35518x.f135709a.m106071a(interfaceC3048aMo12172C, 6)), C76975c.m241308e(-956702532, true, new d(success, c0083j, str2, c74043a, interfaceC74589u, c55990j, c2749h3, c76257d), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: js1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37943m.m113728o(success, str, c0083j, c55990j, c76257d, c2749h3, interfaceC74589u, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m113728o(AbstractC76863d.Success success, String str, C0083j c0083j, C55990j c55990j, C76257d c76257d, C2749h3 c2749h3, InterfaceC74589u interfaceC74589u, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m113727n(success, str, c0083j, c55990j, c76257d, c2749h3, interfaceC74589u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m113729p(final ConstraintLayoutScope constraintLayoutScope, final C3662g c3662g, final C3662g c3662g2, final List<ConversationModel> list, final CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment, final C55985e c55985e, final C76257d c76257d, final Function1<? super ConversationModel, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function1<? super ConversationModel, Unit> function12;
        ConstraintLayoutScope constraintLayoutScope2;
        C3662g c3662g3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1289904042);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) : interfaceC3048aMo12172C.mo12203Q(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3662g2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(communicationCenterConversationMetadataFragment) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55985e) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= (i14 & 2097152) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 8388608 : 4194304;
        } else {
            function12 = function1;
        }
        if ((i15 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            constraintLayoutScope2 = constraintLayoutScope;
            c3662g3 = c3662g;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1289904042, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.ConversationList (ConversationDetails.kt:284)");
            }
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            InterfaceC53426d3<EnumC83768i2> interfaceC53426d3M263828c = C83786l2.m263828c(interfaceC3048aMo12172C, 0);
            Integer numValueOf = Integer.valueOf(list.size());
            EnumC83768i2 enumC83768i2M113730q = m113730q(interfaceC53426d3M263828c);
            interfaceC3048aMo12172C.mo12271u(779897549);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(lazyListStateM7737c, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167426f(numValueOf, enumC83768i2M113730q, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            if (list.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Function1<? super ConversationModel, Unit> function13 = function12;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: js1.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C37943m.m113731r(constraintLayoutScope, c3662g, c3662g2, list, communicationCenterConversationMetadataFragment, c55985e, c76257d, function13, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            constraintLayoutScope2 = constraintLayoutScope;
            c3662g3 = c3662g;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LazyColumn");
            interfaceC3048aMo12172C.mo12271u(779905501);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: js1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C37943m.m113732s(c3662g2, (C3660f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope2.m15580o(modifierM15206a, c3662g3, (Function1) objMo12199O2);
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            interfaceC3048aMo12172C.mo12271u(779915836);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list) | interfaceC3048aMo12172C.mo12203Q(communicationCenterConversationMetadataFragment) | interfaceC3048aMo12172C.mo12203Q(c55985e) | ((3670016 & i15) == 1048576 || ((i15 & 2097152) != 0 && interfaceC3048aMo12172C.mo12203Q(c76257d))) | ((29360128 & i15) == 8388608);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function14 = new Function1() { // from class: js1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C37943m.m113733t(list, communicationCenterConversationMetadataFragment, c55985e, c76257d, function1, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function14);
                objMo12199O3 = function14;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM15580o, lazyListStateM7737c, null, true, mVarM7427h, null, null, false, (Function1) objMo12199O3, interfaceC3048aMo12172C, 27648, 228);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope2;
            final C3662g c3662g4 = c3662g3;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: js1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37943m.m113735v(constraintLayoutScope3, c3662g4, c3662g2, list, communicationCenterConversationMetadataFragment, c55985e, c76257d, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final EnumC83768i2 m113730q(InterfaceC53426d3<? extends EnumC83768i2> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: r */
    public static final Unit m113731r(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, List list, CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment, C55985e c55985e, C76257d c76257d, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m113729p(constraintLayoutScope, c3662g, c3662g2, list, communicationCenterConversationMetadataFragment, c55985e, c76257d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m113732s(C3662g c3662g, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), c3662g.getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m113733t(List list, CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment, C55985e c55985e, C76257d c76257d, Function1 function1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyColumn.mo7967j(list.size(), new g(new Function1() { // from class: js1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C37943m.m113734u((ConversationModel) obj);
            }
        }, list), new h(f.f145910d, list), C76975c.m241306c(-632812321, true, new i(list, communicationCenterConversationMetadataFragment, c55985e, c76257d, function1)));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Object m113734u(ConversationModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* renamed from: v */
    public static final Unit m113735v(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, C3662g c3662g2, List list, CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment, C55985e c55985e, C76257d c76257d, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m113729p(constraintLayoutScope, c3662g, c3662g2, list, communicationCenterConversationMetadataFragment, c55985e, c76257d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m113736w(final CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter, final C74043a c74043a, final InterfaceC74589u interfaceC74589u, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-802455589);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(communicationCenter) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c74043a) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-802455589, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.ConversationLoadedAction (ConversationDetails.kt:264)");
            }
            interfaceC3048aMo12172C.mo12271u(-1707255634);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c74043a) | interfaceC3048aMo12172C.mo12203Q(communicationCenter) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new j(c74043a, communicationCenter, interfaceC74589u, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(communicationCenter, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: js1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37943m.m113737x(communicationCenter, c74043a, interfaceC74589u, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m113737x(CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter, C74043a c74043a, InterfaceC74589u interfaceC74589u, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m113736w(communicationCenter, c74043a, interfaceC74589u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m113738y(final AbstractC76863d.Success<CommunicationCenterConversationViewQuery.Data> success, final C55994n c55994n, final C55990j c55990j, final C2749h3 c2749h3, final C76257d c76257d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1109661292);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(success) : interfaceC3048aMo12172C.mo12203Q(success) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55994n) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c55990j) : interfaceC3048aMo12172C.mo12203Q(c55990j) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1109661292, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.DisplayConversationList (ConversationDetails.kt:206)");
            }
            CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter = success.mo240752a().getCommunicationCenter();
            int i16 = (i15 << 3) & 896;
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C55993m.class), interfaceC4101i1M258235a, null, c55994n, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, (i16 << 3) & 7168, 0);
            interfaceC3048aMo12172C.mo12221Z();
            C55993m c55993m = (C55993m) abstractC4086d1M258242e;
            interfaceC3048aMo12172C.mo12271u(2049818422);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c55993m) | interfaceC3048aMo12172C.mo12203Q(communicationCenter);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new m(c55993m, communicationCenter, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(success, (Function2) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | AbstractC76863d.Success.f311906j);
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c55993m.m174762u3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            SendMessageModel sendMessageModel = new SendMessageModel((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), communicationCenter, C61719f.m192516a(EnumC78671a.f322572t3, true, interfaceC3048aMo12172C, 54, 0));
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            ViewMetadata viewMetadataM28999f = C6676g.m28999f(interfaceC3048aMo12172C, 0);
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048aMo12172C, 4544);
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            Function0<Unit> function0M122968b = pairM15574j.m122968b();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7571f, false, new k(c3673l0), 1, null);
            InterfaceC76973a interfaceC76973aM241305b = C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new l(constraintLayoutScope, 6, function0M122968b, communicationCenter, c55990j, c76257d, sendMessageModel, c55993m, contextInputM209675E, viewMetadataM28999f, c2749h3, interfaceC53426d3M242495c));
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C3297c0.m13978a(modifierM241498f, interfaceC76973aM241305b, interfaceC3321k0M122967a, interfaceC3048a2, 48, 0);
            interfaceC3048a2.mo12221Z();
            m113736w(communicationCenter, c55993m.getAnalytics(), c55993m.getTelemetryProvider(), interfaceC3048a2, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: js1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37943m.m113704B(success, c55994n, c55990j, c2749h3, c76257d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final void m113739z(CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter, SendMessageModel sendMessageModel, C55993m c55993m, ContextInput contextInput, ViewMetadata viewMetadata, String str, List<AttachmentUploadResponse> list, String str2) {
        CommunicationCenterMessageInputFragment communicationCenterMessageInputFragmentM255695f = C80805b.m255695f(communicationCenter);
        CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragmentM255691b = C80805b.m255691b(communicationCenter);
        FileUploadModel fileUploadModel = sendMessageModel.getFileUploadModel();
        c55993m.m174759r3(str, str2, communicationCenterMessageInputFragmentM255695f, communicationCenterConversationMetadataFragmentM255691b, list, contextInput, viewMetadata, fileUploadModel != null ? fileUploadModel.m196100m() : null);
    }
}
