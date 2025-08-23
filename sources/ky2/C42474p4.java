package ky2;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ix2.AbstractC35723f;
import ix2.C35733p;
import ix2.ClientSideAttributes;
import ix2.InterfaceC35731n;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import ky2.C42474p4;
import org.jetbrains.annotations.NotNull;
import p618te.ChatEGDSButtonFragment;
import p618te.VacQuickReplyItem;
import p658v0.C76975c;
import vx2.ActionSourceData;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: VacQuickReplies.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aR\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "messageId", "", "Lte/z3;", "quickReplyList", "Lkotlin/Function1;", "Lvx2/a;", "Lkotlin/ParameterName;", "name", "src", "", "actionHandler", "b", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lix2/n;", "tracker", "Lix2/f;", "analyticAttribute", ProductTemplateFailureEventKeys.EVENT_TYPE, "e", "(Lix2/n;Ljava/lang/String;Lix2/f;Ljava/lang/String;)V", TextNodeElement.JSON_PROPERTY_TEXT, PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ky2.p4 */
/* loaded from: classes2.dex */
public final class C42474p4 {

    /* compiled from: VacQuickReplies.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.p4$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<VacQuickReplyItem> f168669d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<String> f168670e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35731n f168671f;

        /* renamed from: g */
        public final /* synthetic */ String f168672g;

        /* renamed from: h */
        public final /* synthetic */ Function1<ActionSourceData, Unit> f168673h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<VacQuickReplyItem> list, Ref.ObjectRef<String> objectRef, InterfaceC35731n interfaceC35731n, String str, Function1<? super ActionSourceData, Unit> function1) {
            this.f168669d = list;
            this.f168670e = objectRef;
            this.f168671f = interfaceC35731n;
            this.f168672g = str;
            this.f168673h = function1;
        }

        /* renamed from: h */
        public static final Unit m133792h(ChatEGDSButtonFragment chatEGDSButtonFragment, int i14, InterfaceC35731n interfaceC35731n, String str, Function1 function1, List list) {
            C42474p4.m133789e(interfaceC35731n, str, new AbstractC35723f.QuickReply(chatEGDSButtonFragment.getPrimary(), Integer.valueOf(i14 + 1), null, 4, null), "virtual_agent_quick_reply.selected");
            function1.invoke(new ActionSourceData(null, null, null, null, (VacQuickReplyItem) list.get(i14), null, 47, null));
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.String] */
        /* renamed from: g */
        public final void m133793g(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(613595426, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacQuickReplies.<anonymous> (VacQuickReplies.kt:39)");
            }
            int size = this.f168669d.size();
            final int i15 = 0;
            while (i15 < size) {
                final ChatEGDSButtonFragment chatEGDSButtonFragment = this.f168669d.get(i15).getButton().getChatEGDSButtonFragment();
                interfaceC3048a2.mo12271u(982591547);
                if (chatEGDSButtonFragment.getPrimary() != null) {
                    Ref.ObjectRef<String> objectRef = this.f168670e;
                    String str = objectRef.f160328d;
                    objectRef.f160328d = ((Object) str) + chatEGDSButtonFragment.getPrimary() + "|";
                    String strM133790f = C42474p4.m133790f(chatEGDSButtonFragment.getPrimary());
                    AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340252f);
                    AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
                    String accessibility = chatEGDSButtonFragment.getAccessibility();
                    if (accessibility == null) {
                        accessibility = chatEGDSButtonFragment.getPrimary();
                    }
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(secondary, dVar, strM133790f, false, false, false, accessibility, 56, null);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048a2.mo12271u(982612090);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(chatEGDSButtonFragment) | interfaceC3048a2.mo12283y(i15) | interfaceC3048a2.mo12203Q(this.f168671f) | interfaceC3048a2.mo12268t(this.f168672g) | interfaceC3048a2.mo12268t(this.f168673h) | interfaceC3048a2.mo12203Q(this.f168669d);
                    final InterfaceC35731n interfaceC35731n = this.f168671f;
                    final String str2 = this.f168672g;
                    final Function1<ActionSourceData, Unit> function1 = this.f168673h;
                    final List<VacQuickReplyItem> list = this.f168669d;
                    Object objMo12199O = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        Function0 function0 = new Function0() { // from class: ky2.o4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C42474p4.a.m133792h(chatEGDSButtonFragment, i15, interfaceC35731n, str2, function1, list);
                            }
                        };
                        interfaceC3048a2.mo12187I(function0);
                        objMo12199O = function0;
                    }
                    interfaceC3048a2.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, companion, null, interfaceC3048a2, 384, 8);
                }
                interfaceC3048a.mo12262r();
                i15++;
                interfaceC3048a2 = interfaceC3048a;
            }
            Ref.ObjectRef<String> objectRef2 = this.f168670e;
            objectRef2.f160328d = C41407m.m130423B1(objectRef2.f160328d, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m133793g(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static final void m133786b(@NotNull final Modifier modifier, @NotNull String str, final List<VacQuickReplyItem> list, @NotNull final Function1<? super ActionSourceData, Unit> actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String messageId = str;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1023104930);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(messageId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1023104930, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacQuickReplies (VacQuickReplies.kt:29)");
            }
            if (list != null) {
                InterfaceC35731n interfaceC35731n = (InterfaceC35731n) interfaceC3048aMo12172C.mo12231e(C35733p.m106914c());
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.f160328d = "";
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                messageId = str;
                C1997d0.m7318a(C2043r1.m7573h(C1998d1.m7350m(modifier, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), 0.0f, 1, null), C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), null, 0, 0, null, C76975c.m241308e(613595426, true, new a(list, objectRef, interfaceC35731n, str, actionHandler), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 60);
                m133789e(interfaceC35731n, messageId, new AbstractC35723f.QuickReply((String) objectRef.f160328d, null, Integer.valueOf(list.size()), 2, null), "virtual_agent_quick_reply.presented");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.n4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42474p4.m133787c(modifier, messageId, list, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m133787c(Modifier modifier, String str, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133786b(modifier, str, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m133789e(@NotNull InterfaceC35731n tracker, @NotNull String messageId, @NotNull AbstractC35723f analyticAttribute, @NotNull String eventType) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(analyticAttribute, "analyticAttribute");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (Intrinsics.m123810e(eventType, "virtual_agent_quick_reply.selected")) {
            InterfaceC35731n.a.m106908c(tracker, null, new ClientSideAttributes(null, "virtual_agent_quick_reply.selected", C41076s.m123584f(TuplesKt.m122991a(analyticAttribute.getRawValue(), analyticAttribute)), messageId, 1, null), null, null, "Home", 12, null);
        } else if (Intrinsics.m123810e(eventType, "virtual_agent_quick_reply.presented")) {
            InterfaceC35731n.a.m106908c(tracker, null, new ClientSideAttributes(null, "virtual_agent_quick_reply.presented", C41076s.m123584f(TuplesKt.m122991a(analyticAttribute.getRawValue(), analyticAttribute)), messageId, 1, null), null, null, "Home", 12, null);
        }
    }

    /* renamed from: f */
    public static final String m133790f(String str) {
        if (str.length() <= 40) {
            return str;
        }
        return C41407m.m130429H1(str, 40) + "...";
    }
}
