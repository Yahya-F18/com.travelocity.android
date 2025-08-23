package ks1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import db3.C21577h;
import db3.EGDSColorTheme;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.b50;
import ns1.C55985e;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pz2.C61719f;
import qr1.C62963h;
import re.CommunicationCenterMessageFragment;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import ur1.C76257d;
import vr1.C78269f;
import w12.EnumC78671a;

/* compiled from: ChatBubble.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a8\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\b\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a:\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\b\rH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\t*\u00020\u0000H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lre/dh;", GrowthMobileProviderImpl.MESSAGE, "Lns1/e;", "attachmentDetailViewModel", "Lur1/d;", "clickProvider", "", "g", "(Lre/dh;Lns1/e;Lur1/d;Landroidx/compose/runtime/a;I)V", "", "isControl", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/q;", "Lkotlin/ExtensionFunctionType;", "chatItems", "i", "(ZLre/dh;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "iconToken", "k", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "", "iconResource", "m", "(Ljava/lang/Integer;Landroidx/compose/runtime/a;I)V", "s", "(Lre/dh;Landroidx/compose/runtime/a;I)Z", "Lre/zg;", "descriptionFragment", "r", "(Lre/zg;Landroidx/compose/runtime/a;I)Z", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ks1.l1 */
/* loaded from: classes18.dex */
public final class C41656l1 {

    /* compiled from: ChatBubble.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ks1.l1$a */
    public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f165574d;

        /* renamed from: e */
        public final /* synthetic */ CommunicationCenterMessageFragment f165575e;

        /* renamed from: f */
        public final /* synthetic */ C76257d f165576f;

        public a(boolean z14, CommunicationCenterMessageFragment communicationCenterMessageFragment, C76257d c76257d) {
            this.f165574d = z14;
            this.f165575e = communicationCenterMessageFragment;
            this.f165576f = c76257d;
        }

        /* renamed from: a */
        public final void m131289a(InterfaceC2039q ChatBubbleCard, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(ChatBubbleCard, "$this$ChatBubbleCard");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-221860591, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.ChatBubble.<anonymous> (ChatBubble.kt:67)");
            }
            C41635e1.m131220q(this.f165574d, this.f165575e, this.f165576f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m131289a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ChatBubble.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ks1.l1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationCenterMessageFragment f165577d;

        /* renamed from: e */
        public final /* synthetic */ boolean f165578e;

        /* renamed from: f */
        public final /* synthetic */ boolean f165579f;

        /* renamed from: g */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f165580g;

        /* compiled from: ChatBubble.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ks1.l1$b$a */
        public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f165581d;

            /* renamed from: e */
            public final /* synthetic */ CommunicationCenterMessageFragment f165582e;

            /* renamed from: f */
            public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f165583f;

            /* JADX WARN: Multi-variable type inference failed */
            public a(boolean z14, CommunicationCenterMessageFragment communicationCenterMessageFragment, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                this.f165581d = z14;
                this.f165582e = communicationCenterMessageFragment;
                this.f165583f = function3;
            }

            /* renamed from: a */
            public final void m131291a(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(padding, "padding");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(padding) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1835006747, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.ChatBubbleCard.<anonymous>.<anonymous> (ChatBubble.kt:92)");
                }
                C41656l1.m131280k(C2043r1.m7561E(C1998d1.m7347j(this.f165581d ? C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null) : C2043r1.m7565I(Modifier.INSTANCE, null, false, 3, null), padding), null, false, 3, null), C78269f.m245862f(this.f165582e), this.f165583f, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m131291a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(CommunicationCenterMessageFragment communicationCenterMessageFragment, boolean z14, boolean z15, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f165577d = communicationCenterMessageFragment;
            this.f165578e = z14;
            this.f165579f = z15;
            this.f165580g = function3;
        }

        /* renamed from: a */
        public final void m131290a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(852342846, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.ChatBubbleCard.<anonymous> (ChatBubble.kt:80)");
            }
            boolean z14 = this.f165577d.getMessageType() == b50.f188358j;
            C18436j.m46022l(true, false, C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null), null, z14 ? EnumC68177b.f272713e : this.f165578e ? EnumC68177b.f272721m : EnumC68177b.f272714f, z14 ? EnumC68178c.f272727d : EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(1835006747, true, new a(this.f165579f, this.f165577d, this.f165580g), interfaceC3048a, 54), interfaceC3048a, 438, 48, 1992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m131290a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m131276g(@NotNull CommunicationCenterMessageFragment message, @NotNull C55985e attachmentDetailViewModel, @NotNull C76257d clickProvider, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final CommunicationCenterMessageFragment communicationCenterMessageFragment;
        final C55985e c55985e;
        final C76257d c76257d;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(attachmentDetailViewModel, "attachmentDetailViewModel");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1972533308);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(message) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(attachmentDetailViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            communicationCenterMessageFragment = message;
            c55985e = attachmentDetailViewModel;
            c76257d = clickProvider;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1972533308, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.ChatBubble (ChatBubble.kt:53)");
            }
            boolean zM192517b = C61719f.m192517b(EnumC78671a.f322572t3, true, interfaceC3048aMo12172C, 54, 0);
            int i16 = i15 << 3;
            communicationCenterMessageFragment = message;
            c55985e = attachmentDetailViewModel;
            c76257d = clickProvider;
            C41635e1.m131222s(zM192517b, communicationCenterMessageFragment, c55985e, c76257d, interfaceC3048aMo12172C, i16 & 8176);
            m131278i(zM192517b, communicationCenterMessageFragment, C76975c.m241308e(-221860591, true, new a(zM192517b, communicationCenterMessageFragment, c76257d), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i16 & 112) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41656l1.m131277h(communicationCenterMessageFragment, c55985e, c76257d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m131277h(CommunicationCenterMessageFragment communicationCenterMessageFragment, C55985e c55985e, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131276g(communicationCenterMessageFragment, c55985e, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m131278i(final boolean z14, final CommunicationCenterMessageFragment communicationCenterMessageFragment, final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSColorTheme eGDSColorThemeM63406e;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-681660073);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(communicationCenterMessageFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-681660073, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.ChatBubbleCard (ChatBubble.kt:76)");
            }
            if (m131288s(communicationCenterMessageFragment, interfaceC3048aMo12172C, (i15 >> 3) & 14) || z14) {
                boolean zM245865i = C78269f.m245865i(communicationCenterMessageFragment);
                if (zM245865i) {
                    interfaceC3048aMo12172C.mo12271u(467687505);
                    eGDSColorThemeM63406e = C21577h.m63412a(interfaceC3048aMo12172C, 0);
                } else {
                    interfaceC3048aMo12172C.mo12271u(467688770);
                    eGDSColorThemeM63406e = C21575f.m63406e(interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                C21575f.m63405d(eGDSColorThemeM63406e, C76975c.m241308e(852342846, true, new b(communicationCenterMessageFragment, zM245865i, z14, function3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41656l1.m131279j(z14, communicationCenterMessageFragment, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m131279j(boolean z14, CommunicationCenterMessageFragment communicationCenterMessageFragment, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131278i(z14, communicationCenterMessageFragment, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m131280k(final Modifier modifier, final String str, final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(825686326);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(825686326, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.ChatBubbleCardContent (ChatBubble.kt:109)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(984878706);
            Integer numM195972m = str == null ? null : C62963h.m195972m(str, "icon__", interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            m131282m(numM195972m, interfaceC3048aMo12172C, 0);
            C2008g.f fVarM7434o = c2008g.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            int i16 = (i15 << 3) & 7168;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            function3.invoke(C2044s.f10280a, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 6) & 112) | 6));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41656l1.m131281l(modifier, str, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m131281l(Modifier modifier, String str, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131280k(modifier, str, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m131282m(final Integer num, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(854538323);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(num) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(854538323, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.ChatBubbleIcon (ChatBubble.kt:125)");
            }
            if (num == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.h1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C41656l1.m131283n(num, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(641286426);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ks1.i1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41656l1.m131284o((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241495c(companion, (Function1) objMo12199O), "CenteredIcon");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18470y.m46503d(num.intValue(), EnumC59867a.f237979j, C1998d1.m7352o(modifierM15206a, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), null, C18516a.f60310a.m47571g(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, (i15 & 14) | 48, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ks1.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41656l1.m131285p(num, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m131283n(Integer num, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131282m(num, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m131284o(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m131285p(Integer num, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131282m(num, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m131287r(re.CommunicationCenterMessageDescriptionFragment r4, androidx.compose.runtime.InterfaceC3048a r5, int r6) {
        /*
            r0 = 1277824239(0x4c2a0cef, float:4.4577724E7)
            r5.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.hasDescriptionTitleOrText (ChatBubble.kt:147)"
            androidx.compose.runtime.C3049b.m12472S(r0, r6, r1, r2)
        L12:
            if (r4 != 0) goto L16
            r4 = 0
            goto L53
        L16:
            java.lang.String r6 = r4.getText()
            if (r6 != 0) goto L1e
            java.lang.String r6 = ""
        L1e:
            boolean r6 = kotlin.text.StringsKt.m130339n0(r6)
            w12.a r0 = w12.EnumC78671a.f322518g1
            r1 = 54
            r2 = 1
            r3 = 0
            boolean r0 = pz2.C61719f.m192516a(r0, r2, r5, r1, r3)
            if (r0 == 0) goto L42
            java.util.List r0 = r4.m204245b()
            if (r0 != 0) goto L38
            java.util.List r0 = kotlin.collections.C41063f.m123527n()
        L38:
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L42
            r0 = r2
            goto L43
        L42:
            r0 = r3
        L43:
            ge.c9 r4 = vr1.C78269f.m245863g(r4)
            if (r4 != 0) goto L4f
            if (r6 == 0) goto L4f
            if (r0 == 0) goto L4e
            goto L4f
        L4e:
            r2 = r3
        L4f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
        L53:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r6)
            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
            if (r6 == 0) goto L62
            androidx.compose.runtime.C3049b.m12471R()
        L62:
            r5.mo12262r()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ks1.C41656l1.m131287r(re.zg, androidx.compose.runtime.a, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m131288s(re.CommunicationCenterMessageFragment r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            r0 = -1959840076(0xffffffff8b2f36b4, float:-3.3744928E-32)
            r4.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.shouldShowMainCard (ChatBubble.kt:142)"
            androidx.compose.runtime.C3049b.m12472S(r0, r5, r1, r2)
        L12:
            re.zg r5 = vr1.C78269f.m245866j(r3)
            r0 = 0
            boolean r5 = m131287r(r5, r4, r0)
            if (r5 != 0) goto L35
            ge.c9 r5 = vr1.C78269f.m245864h(r3)
            if (r5 != 0) goto L35
            java.util.List r3 = r3.m199923e()
            if (r3 != 0) goto L2d
            java.util.List r3 = kotlin.collections.C41063f.m123527n()
        L2d:
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L36
        L35:
            r0 = 1
        L36:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L3f
            androidx.compose.runtime.C3049b.m12471R()
        L3f:
            r4.mo12262r()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ks1.C41656l1.m131288s(re.dh, androidx.compose.runtime.a, int):boolean");
    }
}
