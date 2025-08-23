package kotlin;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.animation.C1817i;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.C2370c;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.graphics.SolidColor;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C35465a1;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ns1.C55989i;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0009e;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p031b0.InterfaceC5810f;
import p031b0.InterfaceC5811g;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p658v0.C76975c;
import p659v1.C77022g;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p687w.C78642c;
import p687w.C78645f;
import p687w.C78646g;
import p687w.InterfaceC78643d;
import p723x0.C81225c;
import p724x1.TextStyle;
import ps1.AbstractC60917a;
import ps1.AttachmentUploadRequest;
import ps1.AttachmentUploadResponse;
import qs1.FileUploadModel;
import qs1.SendMessageModel;
import sb3.AbstractC68185j;
import sb3.EnumC68178c;
import xv3.InterfaceC84103o0;

/* compiled from: ConversationAttachmentSendMessageArea.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001aE\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aW\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001aW\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000b0\u000fH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a;\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010#\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010%\u001a\u00020\u0015*\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&¨\u0006/²\u0006\u000e\u0010(\u001a\u00020'8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\u0012\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lqs1/a0;", "sendMessageModel", "Lqs1/r;", "fileUploadModel", "Lns1/i;", "attachmentUploadViewModel", "Landroidx/compose/foundation/text/input/TextFieldState;", "textFieldState", "Landroidx/compose/material/h3;", "snackbarHostState", "Lkotlin/Function0;", "", "sendButton", "n", "(Lqs1/a0;Lqs1/r;Lns1/i;Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Lns1/i$b;", "onPasteToUploadError", "addAttachmentButton", "u", "(Lqs1/a0;Lns1/i;Landroidx/compose/foundation/text/input/TextFieldState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "updatePadding", "r", "(Landroidx/compose/ui/Modifier;Lqs1/a0;Lns1/i;Landroidx/compose/foundation/text/input/TextFieldState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lps1/d;", "onAttachmentPasted", "A", "(Landroidx/compose/ui/Modifier;Lqs1/a0;Landroidx/compose/foundation/text/input/TextFieldState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "textValue", "placeholder", "innerTextField", "F", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "K", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "", "buttonsPaddingTop", "", "isFocused", "isLoading", "", "Lps1/e;", "attachments", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: is1.a1 */
/* loaded from: classes18.dex */
public final class C35465a1 {

    /* compiled from: ConversationAttachmentSendMessageArea.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: is1.a1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FileUploadModel f135500d;

        /* renamed from: e */
        public final /* synthetic */ C55989i f135501e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f135502f;

        public a(FileUploadModel fileUploadModel, C55989i c55989i, C2749h3 c2749h3) {
            this.f135500d = fileUploadModel;
            this.f135501e = c55989i;
            this.f135502f = c2749h3;
        }

        /* renamed from: a */
        public final void m105935a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-831915808, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.ConversationAttachmentSendMessageArea.<anonymous>.<anonymous> (ConversationAttachmentSendMessageArea.kt:105)");
            }
            C35496m.m105995m(this.f135500d, this.f135501e, this.f135502f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m105935a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConversationAttachmentSendMessageArea.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: is1.a1$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C55989i f135503d;

        /* renamed from: e */
        public final /* synthetic */ Function1<C42759h, Unit> f135504e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC42755d f135505f;

        /* renamed from: g */
        public final /* synthetic */ SendMessageModel f135506g;

        /* renamed from: h */
        public final /* synthetic */ TextFieldState f135507h;

        /* renamed from: i */
        public final /* synthetic */ Function1<C55989i.b, Unit> f135508i;

        /* compiled from: ConversationAttachmentSendMessageArea.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: is1.a1$b$a */
        public /* synthetic */ class a extends AdaptedFunctionReference implements Function1<AbstractC60917a, Unit> {
            public a(Object obj) {
                super(1, obj, C55989i.class, "removeAttachment", "removeAttachment(Lcom/eg/shareduicomponents/communicationcenter/model/attachments/AttachmentData;)Z", 8);
            }

            /* renamed from: a */
            public final void m105943a(AbstractC60917a p04) {
                Intrinsics.checkNotNullParameter(p04, "p0");
                ((C55989i) this.receiver).m174745y3(p04);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC60917a abstractC60917a) {
                m105943a(abstractC60917a);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(C55989i c55989i, Function1<? super C42759h, Unit> function1, InterfaceC42755d interfaceC42755d, SendMessageModel sendMessageModel, TextFieldState textFieldState, Function1<? super C55989i.b, Unit> function12) {
            this.f135503d = c55989i;
            this.f135504e = function1;
            this.f135505f = interfaceC42755d;
            this.f135506g = sendMessageModel;
            this.f135507h = textFieldState;
            this.f135508i = function12;
        }

        /* renamed from: i */
        public static final boolean m105938i(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* renamed from: k */
        public static final List<AttachmentUploadResponse> m105939k(InterfaceC53426d3<? extends List<AttachmentUploadResponse>> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* renamed from: m */
        public static final Unit m105940m(Function1 function1, InterfaceC42755d interfaceC42755d, C42769r c42769r) {
            function1.invoke(C42759h.m134760k(interfaceC42755d.mo6764w(C42769r.m134845f(c42769r.getPackedValue()))));
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m105941n(C55989i c55989i, Function1 function1, AttachmentUploadRequest it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c55989i.m174738A3(C41062e.m123518e(it), function1);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m105942h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-918552754, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.SendMessageTextArea.<anonymous> (ConversationAttachmentSendMessageArea.kt:180)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            final C55989i c55989i = this.f135503d;
            final Function1<C42759h, Unit> function1 = this.f135504e;
            final InterfaceC42755d interfaceC42755d = this.f135505f;
            SendMessageModel sendMessageModel = this.f135506g;
            TextFieldState textFieldState = this.f135507h;
            final Function1<C55989i.b, Unit> function12 = this.f135508i;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(c55989i.m174744x3(), Boolean.FALSE, null, null, null, interfaceC3048a, 48, 14);
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c55989i.m174743w3(), null, null, null, interfaceC3048a, 0, 7);
            interfaceC3048a.mo12271u(1490649666);
            if (m105938i(interfaceC53426d3M242494b) || m105939k(interfaceC53426d3M242495c).isEmpty()) {
                function1.invoke(C42759h.m134760k(C42759h.m134762p(0)));
            } else {
                interfaceC3048a.mo12271u(1490654681);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(interfaceC42755d);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: is1.b1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35465a1.b.m105940m(function1, interfaceC42755d, (C42769r) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM14163a = C3351x0.m14163a(companion, (Function1) objMo12199O);
                List<AttachmentUploadResponse> listM105939k = m105939k(interfaceC53426d3M242495c);
                interfaceC3048a.mo12271u(1490660859);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(c55989i);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new a(c55989i);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C35497m0.m106023o(modifierM14163a, listM105939k, (Function1) objMo12199O2, interfaceC3048a, 0);
                C18452r.m46347a(C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048a, 6);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048a.mo12271u(1490674629);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c55989i) | interfaceC3048a.mo12268t(function12);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: is1.c1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35465a1.b.m105941n(c55989i, function12, (AttachmentUploadRequest) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C35465a1.m105898A(modifierM7573h, sendMessageModel, textFieldState, (Function1) objMo12199O3, interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m105942h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConversationAttachmentSendMessageArea.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", "<anonymous>", "(Lkotlin/jvm/functions/Function0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: is1.a1$c, reason: from Kotlin metadata */
    public static final class Function0 implements InterfaceC5810f {

        /* renamed from: a */
        public final /* synthetic */ TextFieldState f135509a;

        /* renamed from: b */
        public final /* synthetic */ SendMessageModel f135510b;

        public Function0(TextFieldState textFieldState, SendMessageModel sendMessageModel) {
            this.f135509a = textFieldState;
            this.f135510b = sendMessageModel;
        }

        @Override // p031b0.InterfaceC5810f
        /* renamed from: a */
        public final void mo8934a(Function2<? super InterfaceC3048a, ? super Integer, Unit> innerTextField, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
            interfaceC3048a.mo12271u(1239891943);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1239891943, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.TextAreaField.<no name provided>.Decoration (ConversationAttachmentSendMessageArea.kt:252)");
            }
            C35465a1.m105903F(this.f135509a.m9047i().toString(), this.f135510b.getPlaceholder(), innerTextField, interfaceC3048a, (i14 << 6) & 896);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
        }
    }

    /* compiled from: ConversationAttachmentSendMessageArea.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: is1.a1$d */
    public static final class d implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final d f135511d = new d();

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"is1/a1$d$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: is1.a1$d$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ ViewTreeObserver f135512a;

            /* renamed from: b */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f135513b;

            public a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f135512a = viewTreeObserver;
                this.f135513b = onGlobalLayoutListener;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                if (this.f135512a.isAlive()) {
                    this.f135512a.removeOnGlobalLayoutListener(this.f135513b);
                }
            }
        }

        /* renamed from: i */
        public static final InterfaceC53418c0 m105946i(ViewTreeObserver viewTreeObserver, final View view, final InterfaceC3127m interfaceC3127m, C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: is1.e1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    C35465a1.d.m105947k(view, booleanRef, interfaceC3127m);
                }
            };
            viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
            return new a(viewTreeObserver, onGlobalLayoutListener);
        }

        /* renamed from: k */
        public static final void m105947k(View view, Ref.BooleanRef booleanRef, InterfaceC3127m interfaceC3127m) {
            C46032e2 c46032e2M144965F = C46023c1.m144965F(view);
            boolean zM145189r = c46032e2M144965F != null ? c46032e2M144965F.m145189r(C46032e2.l.m145237d()) : true;
            if (booleanRef.f160321d && !zM145189r) {
                InterfaceC3127m.m13023e(interfaceC3127m, false, 1, null);
            }
            booleanRef.f160321d = zM145189r;
        }

        /* renamed from: h */
        public final Modifier m105948h(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1944349690);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1944349690, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.clearFocusOnKeyboardDismiss.<anonymous> (ConversationAttachmentSendMessageArea.kt:299)");
            }
            final View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            final InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048a.mo12231e(C3448c1.m14927h());
            final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            interfaceC3048a.mo12271u(1209610736);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(view) | interfaceC3048a.mo12203Q(interfaceC3127m) | interfaceC3048a.mo12203Q(viewTreeObserver);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: is1.d1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35465a1.d.m105946i(viewTreeObserver, view, interfaceC3127m, (C53423d0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167423c(viewTreeObserver, (Function1) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m105948h(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: A */
    public static final void m105898A(final Modifier modifier, final SendMessageModel sendMessageModel, final TextFieldState textFieldState, final Function1<? super AttachmentUploadRequest, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        Modifier modifier2;
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-953988751);
        if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sendMessageModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(textFieldState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-953988751, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.TextAreaField (ConversationAttachmentSendMessageArea.kt:216)");
            }
            EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
            TextStyle textStyleM257796c = TextStyle.m257796c(C72522f.f292892a.m228482Y(interfaceC3048aMo12172C, C72522f.f292893b), ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getOnSurface(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, C33519j.INSTANCE.m99530f(), 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16220158, null);
            final ContentResolver contentResolver = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getContentResolver();
            interfaceC3048aMo12172C.mo12271u(1755038484);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new InterfaceC78643d() { // from class: is1.n0
                    @Override // p687w.InterfaceC78643d
                    /* renamed from: a */
                    public final C78645f mo106038a(C78645f c78645f) {
                        return C35465a1.m105899B(sendMessageModel, function1, contentResolver, c78645f);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC78643d interfaceC78643d = (InterfaceC78643d) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1755062816);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            int minRows = sendMessageModel.getMinRows();
            Integer maxRows = sendMessageModel.getMaxRows();
            InterfaceC5811g.MultiLine multiLine = new InterfaceC5811g.MultiLine(minRows, maxRows != null ? maxRows.intValue() : Integer.MAX_VALUE);
            SolidColor solidColor = new SolidColor(eGDSColorTheme.getOnSurface(), null);
            Function0 function0 = new Function0(textFieldState, sendMessageModel);
            Modifier modifierM105908K = m105908K(modifier2);
            interfaceC3048aMo12172C.mo12271u(1755084074);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sendMessageModel);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: is1.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35465a1.m105901D(sendMessageModel, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2370c.m8912b(textFieldState, C78642c.m246971a(C77028m.m241498f(modifierM105908K, false, (Function1) objMo12199O3, 1, null), interfaceC78643d), false, false, null, textStyleM257796c, null, null, multiLine, null, interfaceC0016l, solidColor, null, function0, null, interfaceC3048a2, (i15 >> 6) & 14, 6, 21212);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35465a1.m105902E(modifier, sendMessageModel, textFieldState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final C78645f m105899B(SendMessageModel sendMessageModel, final Function1 function1, final ContentResolver contentResolver, C78645f transferableContent) {
        Intrinsics.checkNotNullParameter(transferableContent, "transferableContent");
        FileUploadModel fileUploadModel = sendMessageModel.getFileUploadModel();
        List listV0 = fileUploadModel != null ? CollectionsKt.m123319V0(CollectionsKt.m123319V0(fileUploadModel.m196091d(), fileUploadModel.m196092e()), fileUploadModel.m196093f()) : null;
        if (listV0 == null) {
            listV0 = C41063f.m123527n();
        }
        List list = listV0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return transferableContent;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (transferableContent.getClipMetadata().getClipDescription().hasMimeType((String) it.next())) {
                return C78646g.m246990a(transferableContent, new Function1() { // from class: is1.v0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C35465a1.m105900C(function1, contentResolver, (ClipData.Item) obj));
                    }
                });
            }
        }
        return transferableContent;
    }

    /* renamed from: C */
    public static final boolean m105900C(Function1 function1, ContentResolver contentResolver, ClipData.Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Uri uri = item.getUri();
        if (uri != null) {
            AttachmentUploadRequest.Companion companion = AttachmentUploadRequest.INSTANCE;
            Intrinsics.m123812g(contentResolver);
            function1.invoke(companion.m190304a(contentResolver, uri));
        } else {
            uri = null;
        }
        return uri != null;
    }

    /* renamed from: D */
    public static final Unit m105901D(SendMessageModel sendMessageModel, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, sendMessageModel.getPlaceholder());
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m105902E(Modifier modifier, SendMessageModel sendMessageModel, TextFieldState textFieldState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105898A(modifier, sendMessageModel, textFieldState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m105903F(final String str, final String str2, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(224923610);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(224923610, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.TextFieldContent (ConversationAttachmentSendMessageArea.kt:272)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48434p2(interfaceC3048aMo12172C, i16), c18518c.m48466t2(interfaceC3048aMo12172C, i16));
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 6) & 14));
            interfaceC3048aMo12172C.mo12271u(-242949099);
            if (str2.length() <= 0 || str.length() != 0) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228481X(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0);
                long onSurfaceVariant = ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getOnSurfaceVariant();
                interfaceC3048aMo12172C.mo12271u(-242938719);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: is1.t0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35465a1.m105904G(str2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str2, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), onSurfaceVariant, 0L, null, null, null, 0L, null, null, 0L, C33529t.INSTANCE.m99603a(), false, Integer.MAX_VALUE, 0, null, textStyleM32277c, interfaceC3048a2, (i15 >> 3) & 14, 3120, 55288);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35465a1.m105905H(str, str2, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m105904G(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m105905H(String str, String str2, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105903F(str, str2, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Modifier m105908K(Modifier modifier) {
        return C3093f.m12880c(modifier, null, d.f135511d, 1, null);
    }

    /* renamed from: n */
    public static final void m105922n(@NotNull final SendMessageModel sendMessageModel, @NotNull final FileUploadModel fileUploadModel, @NotNull final C55989i attachmentUploadViewModel, @NotNull final TextFieldState textFieldState, @NotNull final C2749h3 snackbarHostState, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> sendButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        Intrinsics.checkNotNullParameter(sendMessageModel, "sendMessageModel");
        Intrinsics.checkNotNullParameter(fileUploadModel, "fileUploadModel");
        Intrinsics.checkNotNullParameter(attachmentUploadViewModel, "attachmentUploadViewModel");
        Intrinsics.checkNotNullParameter(textFieldState, "textFieldState");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Intrinsics.checkNotNullParameter(sendButton, "sendButton");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-476457162);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sendMessageModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(fileUploadModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(attachmentUploadViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(textFieldState) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackbarHostState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sendButton) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-476457162, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.ConversationAttachmentSendMessageArea (ConversationAttachmentSendMessageArea.kt:82)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(attachmentUploadViewModel.m174744x3(), Boolean.FALSE, null, null, null, interfaceC3048aMo12172C, 48, 14);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            boolean zBooleanValue = ((Boolean) interfaceC53426d3M242494b.getValue()).booleanValue();
            interfaceC3048aMo12172C.mo12271u(1950917702);
            if (zBooleanValue) {
                Modifier modifierMo7548c = c2044s.mo7548c(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), companion2.m12804g());
                interfaceC3048aMo12172C.mo12271u(1950924848);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: is1.w0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35465a1.m105923o((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierMo7548c, false, (Function1) objMo12199O, 1, null);
                z14 = true;
                C18422e0.m45866b(AbstractC68185j.e.f272781i, modifierM241498f, null, interfaceC3048aMo12172C, AbstractC68185j.e.f272782j, 4);
            } else {
                z14 = true;
            }
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion4.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(1950939233);
            boolean zMo12203Q = ((57344 & i15) == 16384 ? z14 : false) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(fileUploadModel);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: is1.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35465a1.m105924p(coroutineScope, snackbarHostState, fileUploadModel, (C55989i.b) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 >> 3;
            m105929u(sendMessageModel, attachmentUploadViewModel, textFieldState, (Function1) objMo12199O3, C76975c.m241308e(-831915808, z14, new a(fileUploadModel, attachmentUploadViewModel, snackbarHostState), interfaceC3048aMo12172C, 54), sendButton, interfaceC3048aMo12172C, (i15 & 14) | 24576 | (i16 & 112) | (i16 & 896) | (i15 & 458752));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35465a1.m105925q(sendMessageModel, fileUploadModel, attachmentUploadViewModel, textFieldState, snackbarHostState, sendButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m105923o(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241644j0(semantics, C77022g.INSTANCE.m241425b());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m105924p(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, FileUploadModel fileUploadModel, C55989i.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.m174748b(interfaceC84103o0, c2749h3, fileUploadModel);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m105925q(SendMessageModel sendMessageModel, FileUploadModel fileUploadModel, C55989i c55989i, TextFieldState textFieldState, C2749h3 c2749h3, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105922n(sendMessageModel, fileUploadModel, c55989i, textFieldState, c2749h3, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m105926r(final Modifier modifier, final SendMessageModel sendMessageModel, final C55989i c55989i, final TextFieldState textFieldState, final Function1<? super C55989i.b, Unit> function1, final Function1<? super C42759h, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48386j2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(43915505);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sendMessageModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55989i) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(textFieldState) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(43915505, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.SendMessageTextArea (ConversationAttachmentSendMessageArea.kt:157)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c18518c.m48378i2(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(1763156345);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3<Boolean> interfaceC53426d3M10a = C0009e.m10a((InterfaceC0016l) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier modifierM15206a = C3519q2.m15206a(C1817i.m6414b(modifier, null, null, 3, null), "AttachmentTextArea");
            if (m105927s(interfaceC53426d3M10a)) {
                interfaceC3048aMo12172C.mo12271u(1763167079);
                fM48386j2 = c18518c.m48402l2(interfaceC3048aMo12172C, i16);
            } else {
                interfaceC3048aMo12172C.mo12271u(1763168297);
                fM48386j2 = c18518c.m48386j2(interfaceC3048aMo12172C, i16);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46022l(false, false, BorderKt.m6643e(modifierM15206a, C1962k.m7183a(fM48386j2, m105927s(interfaceC53426d3M10a) ? eGDSColorTheme.getOutlineFocus() : eGDSColorTheme.getOutline()), roundedCornerShapeM8720d), null, null, EnumC68178c.f272727d, false, false, false, null, null, C76975c.m241308e(-918552754, true, new b(c55989i, function12, interfaceC42755d, sendMessageModel, textFieldState, function1), interfaceC3048aMo12172C, 54), interfaceC3048a2, 196662, 48, 2008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35465a1.m105928t(modifier, sendMessageModel, c55989i, textFieldState, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final boolean m105927s(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final Unit m105928t(Modifier modifier, SendMessageModel sendMessageModel, C55989i c55989i, TextFieldState textFieldState, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105926r(modifier, sendMessageModel, c55989i, textFieldState, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m105929u(final SendMessageModel sendMessageModel, final C55989i c55989i, final TextFieldState textFieldState, final Function1<? super C55989i.b, Unit> function1, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C55989i c55989i2;
        TextFieldState textFieldState2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1227575417);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sendMessageModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            c55989i2 = c55989i;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55989i2) ? 32 : 16;
        } else {
            c55989i2 = c55989i;
        }
        if ((i14 & 384) == 0) {
            textFieldState2 = textFieldState;
            i15 |= interfaceC3048aMo12172C.mo12268t(textFieldState2) ? 256 : 128;
        } else {
            textFieldState2 = textFieldState;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1227575417, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.SendMessageTextAreaAndButtons (ConversationAttachmentSendMessageArea.kt:124)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(70409297);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new kotlin.jvm.functions.Function0() { // from class: is1.z0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35465a1.m105931w();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (kotlin.jvm.functions.Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C42759h.m134762p(m105932x(interfaceC53449i1)), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 12) & 14));
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            interfaceC3048aMo12172C.mo12271u(70424055);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: is1.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35465a1.m105930v(interfaceC53449i1, (C42759h) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m105926r(modifierM7538e, sendMessageModel, c55989i2, textFieldState2, function1, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i15 << 3) & 65520);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, C42759h.m134762p(m105932x(interfaceC53449i1)), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
            kotlin.jvm.functions.Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            function22.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 15) & 14));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35465a1.m105934z(sendMessageModel, c55989i, textFieldState, function1, function2, function22, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m105930v(InterfaceC53449i1 interfaceC53449i1, C42759h c42759h) {
        m105933y(interfaceC53449i1, c42759h.m134769v());
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final InterfaceC53449i1 m105931w() {
        return C53513x2.m167685f(Float.valueOf(0.0f), null, 2, null);
    }

    /* renamed from: x */
    public static final float m105932x(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: y */
    public static final void m105933y(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: z */
    public static final Unit m105934z(SendMessageModel sendMessageModel, C55989i c55989i, TextFieldState textFieldState, Function1 function1, Function2 function2, Function2 function22, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105929u(sendMessageModel, c55989i, textFieldState, function1, function2, function22, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
