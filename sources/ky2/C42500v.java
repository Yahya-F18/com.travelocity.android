package ky2;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.C8501a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21585p;
import fz2.C28639s;
import ix2.AbstractC35723f;
import ix2.ClientSideAttributes;
import ix2.InterfaceC35731n;
import java.util.Iterator;
import java.util.List;
import k22.AttachmentData;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ky2.AbstractC42403e;
import ky2.C42500v;
import ly2.C45684n;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p469o9.C57178i;
import p509p9.EnumC59715h;
import p618te.DynamicCardActionFragment;
import p618te.VacDynamicCardFragment;
import p618te.VirtualAgentControlActionableFragment;
import p618te.VirtualAgentControlInboundDynamicCardMessageFragment;
import p618te.VirtualAgentControlInboundFileMessageFragment;
import p618te.VirtualAgentControlInboundTextMessageFragment;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import qc3.AbstractC62206h;
import re.VacAnalyticsFragment;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import vx2.AbstractC78528n0;
import vx2.ActionSourceData;
import vx2.C78531p;

/* compiled from: ChatBubble.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0088\u0002\u0010\"\u001a\u00020\u00172\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00002!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000e26\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u00142!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00170\u000e2!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#\u001a%\u0010&\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0%2\u0006\u0010$\u001a\u00020\u0001¢\u0006\u0004\b&\u0010'\u001a/\u0010)\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00032\u0016\u0010(\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0%H\u0007¢\u0006\u0004\b)\u0010*\u001ao\u0010/\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b/\u00100\u001a¦\u0001\u00104\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000e28\u0010\u0018\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\u00170\u00142\b\b\u0002\u00103\u001a\u00020\nH\u0007¢\u0006\u0004\b4\u00105\u001a\u008f\u0001\u00106\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u001c0\u000e2!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00170\u000e2\b\b\u0002\u00103\u001a\u00020\nH\u0007¢\u0006\u0004\b6\u00107\u001a'\u0010:\u001a\u0002092\u0006\u0010-\u001a\u00020,2\u0006\u00108\u001a\u00020,2\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b:\u0010;\u001a\u0017\u0010=\u001a\u00020<2\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b=\u0010>¨\u0006?"}, m122960d2 = {"", "Lky2/e;", "items", "Landroidx/compose/ui/Modifier;", "modifier", "Lky2/d;", "alignment", "Lvx2/n0;", "messageFeedbackContext", "Ln0/i1;", "", "messageContentState", "Lwb/o1$a;", "chatBotPopItems", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "id", "Lk22/c;", "downloadObserverProvider", "Lkotlin/Function2;", "Lk22/a;", "attachmentData", "", "attachmentClick", "Lvx2/a;", "src", "actionClick", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "uploadObserverProvider", "Lvx2/p;", "chatWindowStates", "", "isOnLandscapeAppShellMode", "r", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Lky2/d;Lvx2/n0;Ln0/i1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lvx2/p;ZLandroidx/compose/runtime/a;III)V", "item", "Lkotlin/Pair;", "J", "(Lky2/e;)Lkotlin/Pair;", "avatar", "p", "(Landroidx/compose/ui/Modifier;Lkotlin/Pair;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "size", "C", "(Ljava/lang/String;Ljava/lang/String;IILky2/d;Landroidx/compose/ui/Modifier;Lvx2/n0;Ln0/i1;Ljava/util/List;Lvx2/p;Landroidx/compose/runtime/a;II)V", "uniqueAttachmentId", "uri", "accessibilityDescription", "G", "(IILky2/d;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "E", "(IILky2/d;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "listSize", "Landroidx/compose/foundation/shape/d;", "L", "(IILky2/d;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "Landroidx/compose/ui/graphics/Color;", "K", "(Lky2/d;Landroidx/compose/runtime/a;I)J", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ky2.v */
/* loaded from: classes2.dex */
public final class C42500v {

    /* compiled from: ChatBubble.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.v$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81400d f168853d;

        /* renamed from: e */
        public final /* synthetic */ Context f168854e;

        public a(C81400d c81400d, Context context) {
            this.f168853d = c81400d;
            this.f168854e = context;
        }

        /* renamed from: h */
        public static final Unit m133866h(Context context, C81400d.Range stringAnnotation) {
            Intrinsics.checkNotNullParameter(stringAnnotation, "stringAnnotation");
            C28639s c28639s = new C28639s();
            String strM85307c = c28639s.m85307c((String) stringAnnotation.m257467g());
            if (strM85307c == null) {
                c28639s.m85306a((String) stringAnnotation.m257467g(), context, false);
            } else {
                C28639s.m85305b(c28639s, strM85307c, context, false, 4, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m133867g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-254548989, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.ChatBubbleTextContent.<anonymous>.<anonymous> (ChatBubble.kt:435)");
            }
            C81400d c81400dM143947d = C45684n.m143947d(this.f168853d);
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            long jM46993Jo = C18516a.f60310a.m46993Jo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12271u(-718842011);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f168854e);
            final Context context = this.f168854e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ky2.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42500v.a.m133866h(context, (C81400d.Range) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C42416g0.m133630d(null, c81400dM143947d, cVar, "link", jM46993Jo, null, (Function1) objMo12199O, interfaceC3048a, (AbstractC52073a.c.f208127f << 6) | 3072, 33);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m133867g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ChatBubble.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.v$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81400d f168855d;

        /* renamed from: e */
        public final /* synthetic */ C78531p f168856e;

        public b(C81400d c81400d, C78531p c78531p) {
            this.f168855d = c81400d;
            this.f168856e = c78531p;
        }

        /* renamed from: h */
        public static final Unit m133869h(C78531p c78531p, C81400d.Range stringAnnotation) {
            Intrinsics.checkNotNullParameter(stringAnnotation, "stringAnnotation");
            c78531p.m246544Q((String) stringAnnotation.m257467g());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m133870g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1287094156, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.ChatBubbleTextContent.<anonymous>.<anonymous> (ChatBubble.kt:453)");
            }
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, EnumC52075c.f208141l, 0, null, 13, null);
            long jM46863Eo = C18516a.f60310a.m46863Eo(interfaceC3048a, C18516a.f60311b);
            C81400d c81400d = this.f168855d;
            interfaceC3048a.mo12271u(-718816975);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f168856e);
            final C78531p c78531p = this.f168856e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ky2.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42500v.b.m133869h(c78531p, (C81400d.Range) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C42416g0.m133630d(null, c81400d, cVar, "link", jM46863Eo, null, (Function1) objMo12199O, interfaceC3048a, (AbstractC52073a.c.f208127f << 6) | 3072, 33);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m133870g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ChatBubble.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.v$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f168857d;

        /* renamed from: e */
        public final /* synthetic */ String f168858e;

        /* renamed from: f */
        public final /* synthetic */ EnumC42397d f168859f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f168860g;

        /* renamed from: h */
        public final /* synthetic */ String f168861h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, String str2, EnumC42397d enumC42397d, Function1<? super String, Unit> function1, String str3) {
            this.f168857d = str;
            this.f168858e = str2;
            this.f168859f = enumC42397d;
            this.f168860g = function1;
            this.f168861h = str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m133873i(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m133874k(Function1 function1, String str) {
            function1.invoke(str);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m133875h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-40036214, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.ChatBubbleUploadContent.<anonymous>.<anonymous>.<anonymous> (ChatBubble.kt:706)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 7, null);
            interfaceC3048a.mo12271u(617026331);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f168857d);
            final String str = this.f168857d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ky2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42500v.c.m133873i(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O);
            AbstractC72106j.c cVar = new AbstractC72106j.c(this.f168858e, EnumC72105i.f289076g, this.f168859f == EnumC42397d.f168170e, true, 0.0f, 0, null, 112, null);
            interfaceC3048a.mo12271u(617038065);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f168860g) | interfaceC3048a.mo12268t(this.f168861h);
            final Function1<String, Unit> function1 = this.f168860g;
            final String str2 = this.f168861h;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ky2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42500v.c.m133874k(function1, str2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18409b0.m45711a(cVar, modifierM241495c, (Function0) objMo12199O2, false, interfaceC3048a, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m133875h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ChatBubble.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.v$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f168862d;

        /* renamed from: e */
        public final /* synthetic */ String f168863e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, String, Unit> f168864f;

        /* renamed from: g */
        public final /* synthetic */ String f168865g;

        /* renamed from: h */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<String>> f168866h;

        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, String str2, Function2<? super String, ? super String, Unit> function2, String str3, Ref.ObjectRef<InterfaceC53449i1<String>> objectRef) {
            this.f168862d = str;
            this.f168863e = str2;
            this.f168864f = function2;
            this.f168865g = str3;
            this.f168866h = objectRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m133878i(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m133879k(Function2 function2, String str, Ref.ObjectRef objectRef) {
            function2.invoke(str, ((InterfaceC53449i1) objectRef.f160328d).getValue());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m133880h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1505693200, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.ChatBubbleUrlContent.<anonymous>.<anonymous>.<anonymous> (ChatBubble.kt:549)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 7, null);
            interfaceC3048a.mo12271u(864662627);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f168862d);
            final String str = this.f168862d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ky2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42500v.d.m133878i(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O);
            AbstractC72106j.c cVar = new AbstractC72106j.c(this.f168863e, EnumC72105i.f289076g, true, true, 0.0f, 0, null, 112, null);
            final Function2<String, String, Unit> function2 = this.f168864f;
            final String str2 = this.f168865g;
            final Ref.ObjectRef<InterfaceC53449i1<String>> objectRef = this.f168866h;
            C18409b0.m45711a(cVar, modifierM241495c, new Function0() { // from class: ky2.a0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C42500v.d.m133879k(function2, str2, objectRef);
                }
            }, false, interfaceC3048a, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m133880h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ChatBubble.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.v$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f168867d;

        /* renamed from: e */
        public final /* synthetic */ String f168868e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, String, Unit> f168869f;

        /* renamed from: g */
        public final /* synthetic */ String f168870g;

        /* renamed from: h */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<String>> f168871h;

        /* JADX WARN: Multi-variable type inference failed */
        public e(String str, String str2, Function2<? super String, ? super String, Unit> function2, String str3, Ref.ObjectRef<InterfaceC53449i1<String>> objectRef) {
            this.f168867d = str;
            this.f168868e = str2;
            this.f168869f = function2;
            this.f168870g = str3;
            this.f168871h = objectRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m133883i(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m133884k(Function2 function2, String str, Ref.ObjectRef objectRef) {
            function2.invoke(str, ((InterfaceC53449i1) objectRef.f160328d).getValue());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m133885h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1748658887, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.ChatBubbleUrlContent.<anonymous>.<anonymous>.<anonymous> (ChatBubble.kt:565)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 7, null);
            interfaceC3048a.mo12271u(864687587);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f168867d);
            final String str = this.f168867d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ky2.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42500v.e.m133883i(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O);
            AbstractC72106j.c cVar = new AbstractC72106j.c(this.f168868e, EnumC72105i.f289076g, true, true, 0.0f, 0, null, 112, null);
            final Function2<String, String, Unit> function2 = this.f168869f;
            final String str2 = this.f168870g;
            final Ref.ObjectRef<InterfaceC53449i1<String>> objectRef = this.f168871h;
            C18409b0.m45711a(cVar, modifierM241495c, new Function0() { // from class: ky2.c0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C42500v.e.m133884k(function2, str2, objectRef);
                }
            }, false, interfaceC3048a, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m133885h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m133827A(Function2 function2, Object obj, String uploadObserver) {
        Intrinsics.checkNotNullParameter(uploadObserver, "uploadObserver");
        AbstractC42403e.Upload upload = (AbstractC42403e.Upload) obj;
        function2.invoke(uploadObserver, new AttachmentData(upload.getAttachmentData().getName(), upload.getAttachmentData().getMediaType(), upload.getAttachmentData().getMediaUrl(), upload.getAttachmentData().getRelativePath(), Uri.parse(upload.getAttachmentData().getMediaUrl()), false, upload.getAttachmentData().getAccessibilityLabel(), 32, null));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m133828B(List list, Modifier modifier, EnumC42397d enumC42397d, AbstractC78528n0 abstractC78528n0, InterfaceC53449i1 interfaceC53449i1, List list2, Function1 function1, Function2 function2, Function1 function12, Function1 function13, C78531p c78531p, boolean z14, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m133856r(list, modifier, enumC42397d, abstractC78528n0, interfaceC53449i1, list2, function1, function2, function12, function13, c78531p, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a5 A[LOOP:0: B:117:0x019f->B:119:0x01a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0106  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133829C(@org.jetbrains.annotations.NotNull final java.lang.String r18, @org.jetbrains.annotations.NotNull final java.lang.String r19, final int r20, final int r21, @org.jetbrains.annotations.NotNull final ky2.EnumC42397d r22, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r23, final vx2.AbstractC78528n0 r24, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r25, java.util.List<p699wb.VirtualAgentControlChatbotPopupQuery.Child> r26, @org.jetbrains.annotations.NotNull final vx2.C78531p r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42500v.m133829C(java.lang.String, java.lang.String, int, int, ky2.d, androidx.compose.ui.Modifier, vx2.n0, n0.i1, java.util.List, vx2.p, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m133830D(String str, String str2, int i14, int i15, EnumC42397d enumC42397d, Modifier modifier, AbstractC78528n0 abstractC78528n0, InterfaceC53449i1 interfaceC53449i1, List list, C78531p c78531p, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m133829C(str, str2, i14, i15, enumC42397d, modifier, abstractC78528n0, interfaceC53449i1, list, c78531p, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133831E(final int r34, final int r35, @org.jetbrains.annotations.NotNull final ky2.EnumC42397d r36, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r37, @org.jetbrains.annotations.NotNull final java.lang.String r38, @org.jetbrains.annotations.NotNull final java.lang.String r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver> r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r41, java.lang.String r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42500v.m133831E(int, int, ky2.d, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m133832F(int i14, int i15, EnumC42397d enumC42397d, Modifier modifier, String str, String str2, Function1 function1, Function1 function12, String str3, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m133831E(i14, i15, enumC42397d, modifier, str, str2, function1, function12, str3, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v49, types: [T, java.lang.Object] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133833G(final int r27, final int r28, @org.jetbrains.annotations.NotNull final ky2.EnumC42397d r29, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull final java.lang.String r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, k22.DownloadStatusObserver> r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r34, java.lang.String r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 1264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42500v.m133833G(int, int, ky2.d, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final InterfaceC53449i1 m133834H() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: I */
    public static final Unit m133835I(int i14, int i15, EnumC42397d enumC42397d, Modifier modifier, String str, String str2, Function1 function1, Function2 function2, String str3, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m133833G(i14, i15, enumC42397d, modifier, str, str2, function1, function2, str3, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: J */
    public static final Pair<String, String> m133836J(@NotNull AbstractC42403e item) {
        VirtualAgentControlInboundDynamicCardMessageFragment.OnAvatar onAvatar;
        VirtualAgentControlInboundDynamicCardMessageFragment.OnAvatar onAvatar2;
        VirtualAgentControlInboundDynamicCardMessageFragment.Image image;
        VirtualAgentControlInboundDynamicCardMessageFragment.OnImage onImage;
        VirtualAgentControlInboundFileMessageFragment.OnAvatar onAvatar3;
        VirtualAgentControlInboundFileMessageFragment.OnAvatar onAvatar4;
        VirtualAgentControlInboundFileMessageFragment.Image image2;
        VirtualAgentControlInboundFileMessageFragment.OnImage onImage2;
        VirtualAgentControlInboundTextMessageFragment.OnAvatar onAvatar5;
        VirtualAgentControlInboundTextMessageFragment.OnAvatar onAvatar6;
        VirtualAgentControlInboundTextMessageFragment.Image image3;
        VirtualAgentControlInboundTextMessageFragment.OnImage onImage3;
        Intrinsics.checkNotNullParameter(item, "item");
        String text = null;
        if (item instanceof AbstractC42403e.Standard) {
            AbstractC42403e.Standard standard = (AbstractC42403e.Standard) item;
            VirtualAgentControlInboundTextMessageFragment.Avatar avatar = standard.getAvatar();
            String url = (avatar == null || (onAvatar6 = avatar.getOnAvatar()) == null || (image3 = onAvatar6.getImage()) == null || (onImage3 = image3.getOnImage()) == null) ? null : onImage3.getUrl();
            VirtualAgentControlInboundTextMessageFragment.Avatar avatar2 = standard.getAvatar();
            if (avatar2 != null && (onAvatar5 = avatar2.getOnAvatar()) != null) {
                text = onAvatar5.getText();
            }
            return new Pair<>(url, text);
        }
        if (item instanceof AbstractC42403e.Attachments) {
            AbstractC42403e.Attachments attachments = (AbstractC42403e.Attachments) item;
            VirtualAgentControlInboundFileMessageFragment.Avatar avatar3 = ((AbstractC42403e.Attachment) CollectionsKt.m123361v0(attachments.m133546a())).getAvatar();
            String url2 = (avatar3 == null || (onAvatar4 = avatar3.getOnAvatar()) == null || (image2 = onAvatar4.getImage()) == null || (onImage2 = image2.getOnImage()) == null) ? null : onImage2.getUrl();
            VirtualAgentControlInboundFileMessageFragment.Avatar avatar4 = ((AbstractC42403e.Attachment) CollectionsKt.m123361v0(attachments.m133546a())).getAvatar();
            if (avatar4 != null && (onAvatar3 = avatar4.getOnAvatar()) != null) {
                text = onAvatar3.getText();
            }
            return new Pair<>(url2, text);
        }
        if (!(item instanceof AbstractC42403e.DynamicCard)) {
            return new Pair<>(null, null);
        }
        AbstractC42403e.DynamicCard dynamicCard = (AbstractC42403e.DynamicCard) item;
        VirtualAgentControlInboundDynamicCardMessageFragment.Avatar avatar5 = dynamicCard.getAvatar();
        String url3 = (avatar5 == null || (onAvatar2 = avatar5.getOnAvatar()) == null || (image = onAvatar2.getImage()) == null || (onImage = image.getOnImage()) == null) ? null : onImage.getUrl();
        VirtualAgentControlInboundDynamicCardMessageFragment.Avatar avatar6 = dynamicCard.getAvatar();
        if (avatar6 != null && (onAvatar = avatar6.getOnAvatar()) != null) {
            text = onAvatar.getText();
        }
        return new Pair<>(url3, text);
    }

    /* renamed from: K */
    public static final long m133837K(EnumC42397d enumC42397d, InterfaceC3048a interfaceC3048a, int i14) {
        long jM47385Z0;
        interfaceC3048a.mo12271u(366619296);
        if (C3049b.m12463J()) {
            C3049b.m12472S(366619296, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.getChatBubbleBackgroundColor (ChatBubble.kt:837)");
        }
        if (enumC42397d == EnumC42397d.f168169d) {
            interfaceC3048a.mo12271u(-689193975);
            jM47385Z0 = C18516a.f60310a.m47731lp(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-689134145);
            jM47385Z0 = C18516a.f60310a.m47385Z0(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47385Z0;
    }

    @NotNull
    /* renamed from: L */
    public static final RoundedCornerShape m133838L(int i14, int i15, @NotNull EnumC42397d alignment, InterfaceC3048a interfaceC3048a, int i16) {
        RoundedCornerShape roundedCornerShapeM8721e;
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        interfaceC3048a.mo12271u(1796338191);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1796338191, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.messageCornerRadius (ChatBubble.kt:776)");
        }
        boolean z14 = false;
        boolean z15 = i14 == 0 && i15 == 1;
        boolean z16 = i14 == 0 && i15 != 1;
        if (i14 == i15 - 1 && i15 != 1) {
            z14 = true;
        }
        if (z15) {
            interfaceC3048a.mo12271u(-1352389862);
            roundedCornerShapeM8721e = C2329e.m8720d(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
        } else if (z16) {
            interfaceC3048a.mo12271u(-1352285423);
            if (alignment == EnumC42397d.f168169d) {
                interfaceC3048a.mo12271u(-1352230243);
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                roundedCornerShapeM8721e = C2329e.m8721e(c18518c.m48112A5(interfaceC3048a, i17), c18518c.m48112A5(interfaceC3048a, i17), c18518c.m48112A5(interfaceC3048a, i17), c18518c.m48461s5(interfaceC3048a, i17));
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1351972323);
                C18518c c18518c2 = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                roundedCornerShapeM8721e = C2329e.m8721e(c18518c2.m48112A5(interfaceC3048a, i18), c18518c2.m48112A5(interfaceC3048a, i18), c18518c2.m48461s5(interfaceC3048a, i18), c18518c2.m48112A5(interfaceC3048a, i18));
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else if (z14) {
            interfaceC3048a.mo12271u(-1351681295);
            if (alignment == EnumC42397d.f168169d) {
                interfaceC3048a.mo12271u(-1351626115);
                C18518c c18518c3 = C18518c.f60317a;
                int i19 = C18518c.f60318b;
                roundedCornerShapeM8721e = C2329e.m8721e(c18518c3.m48461s5(interfaceC3048a, i19), c18518c3.m48112A5(interfaceC3048a, i19), c18518c3.m48112A5(interfaceC3048a, i19), c18518c3.m48112A5(interfaceC3048a, i19));
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1351368195);
                C18518c c18518c4 = C18518c.f60317a;
                int i24 = C18518c.f60318b;
                roundedCornerShapeM8721e = C2329e.m8721e(c18518c4.m48112A5(interfaceC3048a, i24), c18518c4.m48461s5(interfaceC3048a, i24), c18518c4.m48112A5(interfaceC3048a, i24), c18518c4.m48112A5(interfaceC3048a, i24));
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1351094031);
            if (alignment == EnumC42397d.f168169d) {
                interfaceC3048a.mo12271u(-1351038851);
                C18518c c18518c5 = C18518c.f60317a;
                int i25 = C18518c.f60318b;
                roundedCornerShapeM8721e = C2329e.m8721e(c18518c5.m48461s5(interfaceC3048a, i25), c18518c5.m48112A5(interfaceC3048a, i25), c18518c5.m48112A5(interfaceC3048a, i25), c18518c5.m48461s5(interfaceC3048a, i25));
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1350780931);
                C18518c c18518c6 = C18518c.f60317a;
                int i26 = C18518c.f60318b;
                roundedCornerShapeM8721e = C2329e.m8721e(c18518c6.m48112A5(interfaceC3048a, i26), c18518c6.m48461s5(interfaceC3048a, i26), c18518c6.m48461s5(interfaceC3048a, i26), c18518c6.m48112A5(interfaceC3048a, i26));
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8721e;
    }

    /* renamed from: p */
    public static final void m133854p(@NotNull Modifier modifier, @NotNull final Pair<String, String> avatar, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2 = modifier;
        Intrinsics.checkNotNullParameter(modifier2, "modifier");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-829329125);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(avatar) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-829329125, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.Avatar (ChatBubble.kt:358)");
            }
            String strM122970e = avatar.m122970e();
            String strM122971f = avatar.m122971f();
            if (strM122970e != null && strM122970e.length() != 0) {
                interfaceC3048aMo12172C.mo12271u(170208930);
                C57178i.a aVarM178255d = new C57178i.a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(strM122970e);
                aVarM178255d.m178264m(C18515R.drawable.icon__account_circle);
                aVarM178255d.m178260i(C18515R.drawable.icon__account_circle);
                aVarM178255d.m178254c(false);
                aVarM178255d.m178273v(EnumC59715h.FILL);
                C57178i c57178iM178252a = aVarM178255d.m178252a();
                InterfaceC29139e interfaceC29139eM86713a = (InterfaceC29139e) interfaceC3048aMo12172C.mo12231e(C21585p.m63429j());
                interfaceC3048aMo12172C.mo12271u(1529524724);
                if (interfaceC29139eM86713a == null) {
                    interfaceC29139eM86713a = C29135a.m86713a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
                }
                interfaceC3048aMo12172C.mo12262r();
                ImageKt.m6659a(C8501a.m34558d(c57178iM178252a, interfaceC29139eM86713a, null, null, null, 0, interfaceC3048aMo12172C, 0, 60), "Inbound Message Avatar", C2043r1.m7587v(C3080h.m12843a(modifier2, C2329e.m8723g()), C18518c.f60317a.m48309Z4(interfaceC3048aMo12172C, C18518c.f60318b)), null, null, 0.0f, null, interfaceC3048aMo12172C, 48, Constants.SWIPE_MIN_DISTANCE);
                interfaceC3048aMo12172C.mo12262r();
            } else if (strM122971f == null || strM122971f.length() == 0) {
                int i16 = i15;
                interfaceC3048aMo12172C.mo12271u(171177990);
                modifier2 = modifier;
                C18407a.m45697b(new AbstractC75423c.b(new AbstractC62206h.Remote("", false, null, false, 14, null), null, 2, null), EnumC75422b.f305395k, modifier2, false, interfaceC3048aMo12172C, ((i16 << 6) & 896) | 3120, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(170985511);
                C18407a.m45697b(new AbstractC75423c.c(strM122971f), EnumC75422b.f305395k, modifier2, false, interfaceC3048aMo12172C, ((i15 << 6) & 896) | 3120, 0);
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42500v.m133855q(modifier2, avatar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m133855q(Modifier modifier, Pair pair, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133854p(modifier, pair, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013d  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133856r(@org.jetbrains.annotations.NotNull final java.util.List<? extends ky2.AbstractC42403e> r44, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r45, @org.jetbrains.annotations.NotNull final ky2.EnumC42397d r46, final vx2.AbstractC78528n0 r47, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r48, java.util.List<p699wb.VirtualAgentControlChatbotPopupQuery.Child> r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, k22.DownloadStatusObserver> r50, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.String, ? super k22.AttachmentData, kotlin.Unit> r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.ActionSourceData, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver> r53, @org.jetbrains.annotations.NotNull final vx2.C78531p r54, boolean r55, androidx.compose.runtime.InterfaceC3048a r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 2073
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42500v.m133856r(java.util.List, androidx.compose.ui.Modifier, ky2.d, vx2.n0, n0.i1, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, vx2.p, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m133857s(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m133858t(Function1 function1, Context context, AbstractC42403e abstractC42403e, VirtualAgentControlActionableFragment actionFrag) {
        Intrinsics.checkNotNullParameter(actionFrag, "actionFrag");
        function1.invoke(new ActionSourceData(context, actionFrag, null, null, null, ((AbstractC42403e.DynamicCard) abstractC42403e).getFragment().getWebviewUriAppender(), 28, null));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m133859u(Function1 function1, Context context, AbstractC42403e abstractC42403e, DynamicCardActionFragment dynamicCardActionFragment, String str) {
        function1.invoke(new ActionSourceData(context, null, dynamicCardActionFragment, str, null, ((AbstractC42403e.DynamicCard) abstractC42403e).getFragment().getWebviewUriAppender(), 18, null));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m133860v(AbstractC35723f.DcfCard dcfCard, InterfaceC35731n interfaceC35731n, VacDynamicCardFragment vacDynamicCardFragment, ClientSideAttributes clientSideAttributes, Function2 function2, DynamicCardActionFragment dynamicCardActionFragment, String str, String str2) {
        Object next;
        dcfCard.m106879c(str2);
        dcfCard.m106880d(str);
        List<VacDynamicCardFragment.Analytic> listM225879b = vacDynamicCardFragment.m225879b();
        VacAnalyticsFragment vacAnalyticsFragment = null;
        if (listM225879b != null) {
            Iterator<T> it = listM225879b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((VacDynamicCardFragment.Analytic) next).getVacAnalyticsFragment().getOnVirtualAgentControlInteractionAnalyticEvent() != null) {
                    break;
                }
            }
            VacDynamicCardFragment.Analytic analytic = (VacDynamicCardFragment.Analytic) next;
            if (analytic != null) {
                vacAnalyticsFragment = analytic.getVacAnalyticsFragment();
            }
        }
        InterfaceC35731n.a.m106908c(interfaceC35731n, vacAnalyticsFragment, clientSideAttributes, null, null, null, 24, null);
        function2.invoke(dynamicCardActionFragment, str);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m133861w(Function1 function1, Context context, AbstractC42403e abstractC42403e, DynamicCardActionFragment dynamicCardActionFragment, String str) {
        function1.invoke(new ActionSourceData(context, null, dynamicCardActionFragment, str, null, ((AbstractC42403e.DynamicCard) abstractC42403e).getFragment().getWebviewUriAppender(), 18, null));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m133862x(Function1 function1, Context context, AbstractC42403e abstractC42403e, VirtualAgentControlActionableFragment actionFrag) {
        Intrinsics.checkNotNullParameter(actionFrag, "actionFrag");
        function1.invoke(new ActionSourceData(context, actionFrag, null, null, null, ((AbstractC42403e.DynamicCard) abstractC42403e).getFragment().getWebviewUriAppender(), 28, null));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m133863y(Function2 function2, AbstractC42403e.Attachment attachment, String downloadObserver, String str) {
        Intrinsics.checkNotNullParameter(downloadObserver, "downloadObserver");
        function2.invoke(downloadObserver, new AttachmentData(attachment.getAttachment().getName(), attachment.getAttachment().getMediaType(), attachment.getAttachment().getMediaUrl(), attachment.getAttachment().getRelativePath(), str != null ? Uri.parse(str) : null, false, attachment.getAttachment().getAccessibilityLabel(), 32, null));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m133864z(Function2 function2, Object obj, String downloadObserver, String str) {
        Intrinsics.checkNotNullParameter(downloadObserver, "downloadObserver");
        AbstractC42403e.Attachment attachment = (AbstractC42403e.Attachment) obj;
        function2.invoke(downloadObserver, new AttachmentData(attachment.getAttachment().getName(), attachment.getAttachment().getMediaType(), attachment.getAttachment().getMediaUrl(), attachment.getAttachment().getRelativePath(), str != null ? Uri.parse(str) : null, false, attachment.getAttachment().getAccessibilityLabel(), 32, null));
        return Unit.f159932a;
    }
}
