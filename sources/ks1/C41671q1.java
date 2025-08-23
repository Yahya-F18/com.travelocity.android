package ks1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.clickstream.serde.Key;
import ge.EgdsButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.w20;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import ns1.C55985e;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import os1.AbstractC58315b;
import os1.ConversationModel;
import qq1.C62928j;
import re.CommunicationCenterButton;
import re.CommunicationCenterConversationMetadataFragment;
import re.CommunicationCenterMessageFragment;
import ur1.C76257d;
import wr1.C80806c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: MessageGroup.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001aC\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Los1/a;", "conversationModel", "Lre/vg;", Key.METADATA, "Landroidx/compose/ui/Modifier;", "modifier", "Lns1/e;", "attachmentDetailViewModel", "Lur1/d;", "clickProvider", "Lkotlin/Function1;", "", "retryClickAction", "g", "(Los1/a;Lre/vg;Landroidx/compose/ui/Modifier;Lns1/e;Lur1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lmd0/w20;", "alignment", "Landroidx/compose/foundation/layout/f1;", "l", "(Lmd0/w20;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "i", "(Los1/a;Lre/vg;Lns1/e;Lur1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "onRetryClicked", "e", "(Lre/vg;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ks1.q1 */
/* loaded from: classes18.dex */
public final class C41671q1 {

    /* compiled from: MessageGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ks1.q1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f165640a;

        static {
            int[] iArr = new int[w20.values().length];
            try {
                iArr[w20.f205205i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w20.f205203g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w20.f205206j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w20.f205207k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[w20.f205204h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f165640a = iArr;
        }
    }

    /* renamed from: e */
    public static final void m131354e(@NotNull final CommunicationCenterConversationMetadataFragment metadata, @NotNull final Function0<Unit> onRetryClicked, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(onRetryClicked, "onRetryClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1035349382);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(metadata) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRetryClicked) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1035349382, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.FailedMessage (MessageGroup.kt:155)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(companion, c18518c.m48279V4(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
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
            C62928j.m195884k(C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), 0.0f, C80806c.m255699c(metadata), new AbstractC52073a.d(null, EnumC52075c.f208137h, 0, null, 13, null), null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 9, 18);
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null);
            String accessibility = null;
            AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
            String strM255698b = C80806c.m255698b(metadata);
            CommunicationCenterButton.Button button = metadata.getRetry().getCommunicationCenterButton().getButton();
            if (button != null && (egdsButton = button.getEgdsButton()) != null) {
                accessibility = egdsButton.getAccessibility();
            }
            EGDSButtonKt.m45619h(tertiary, onRetryClicked, null, dVar, strM255698b, null, false, Intrinsics.m123810e(C80806c.m255697a(metadata), Boolean.FALSE), false, null, accessibility, interfaceC3048aMo12172C, (i16 & 112) | 3078, 0, 868);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41671q1.m131355f(metadata, onRetryClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m131355f(CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m131354e(communicationCenterConversationMetadataFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m131356g(@NotNull final ConversationModel conversationModel, @NotNull final CommunicationCenterConversationMetadataFragment metadata, @NotNull final Modifier modifier, @NotNull final C55985e attachmentDetailViewModel, @NotNull final C76257d clickProvider, @NotNull final Function1<? super ConversationModel, Unit> retryClickAction, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3070c.b bVarM12807j;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(conversationModel, "conversationModel");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(attachmentDetailViewModel, "attachmentDetailViewModel");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(retryClickAction, "retryClickAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1684368193);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(conversationModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(metadata) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(attachmentDetailViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retryClickAction) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1684368193, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.MessageGroup (MessageGroup.kt:54)");
            }
            w20 alignment = conversationModel.getConversation().getCommunicationCenterMessageFragment().getAlignment();
            int i16 = a.f165640a[alignment.ordinal()];
            if (i16 == 1) {
                bVarM12807j = InterfaceC3070c.INSTANCE.m12807j();
            } else if (i16 == 2 || i16 == 3) {
                bVarM12807j = InterfaceC3070c.INSTANCE.m12804g();
            } else {
                if (i16 != 4 && i16 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                bVarM12807j = InterfaceC3070c.INSTANCE.m12808k();
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM7347j = C1998d1.m7347j(C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(modifier, 0.0f, 1, null), null, false, 3, null), alignment.getRawValue()), m131361l(alignment, interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12807j, interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i17 = i15 & WebSocketProtocol.PAYLOAD_SHORT;
            int i18 = i15 >> 3;
            int i19 = i17 | (i18 & 896) | (i18 & 7168) | (i18 & 57344);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m131358i(conversationModel, metadata, attachmentDetailViewModel, clickProvider, retryClickAction, interfaceC3048a2, i19);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41671q1.m131357h(conversationModel, metadata, modifier, attachmentDetailViewModel, clickProvider, retryClickAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m131357h(ConversationModel conversationModel, CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment, Modifier modifier, C55985e c55985e, C76257d c76257d, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m131356g(conversationModel, communicationCenterConversationMetadataFragment, modifier, c55985e, c76257d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m131358i(final ConversationModel conversationModel, final CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment, final C55985e c55985e, final C76257d c76257d, final Function1<? super ConversationModel, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1569604323);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(conversationModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(communicationCenterConversationMetadataFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55985e) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1569604323, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.MessageGroupInternal (MessageGroup.kt:108)");
            }
            CommunicationCenterMessageFragment communicationCenterMessageFragment = conversationModel.getConversation().getCommunicationCenterMessageFragment();
            interfaceC3048aMo12172C.mo12271u(1816936948);
            String senderName = communicationCenterMessageFragment.getSenderName();
            if (senderName == null || StringsKt.m130339n0(senderName)) {
                i16 = i15;
                i17 = 16384;
            } else {
                i16 = i15;
                i17 = 16384;
                C18400a1.m45686b(communicationCenterMessageFragment.getSenderName(), AbstractC52077e.j.f208243b, null, null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.j.f208252k << 3, 252);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i16 >> 3;
            C41656l1.m131276g(communicationCenterMessageFragment, c55985e, c76257d, interfaceC3048aMo12172C, i18 & 1008);
            AbstractC58315b state = conversationModel.getState();
            if (state instanceof AbstractC58315b.c) {
                interfaceC3048aMo12172C.mo12271u(490859685);
                if (communicationCenterMessageFragment.getTimeStamp().length() > 0) {
                    C18465v0.m46468a(communicationCenterMessageFragment.getTimeStamp(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (state instanceof AbstractC58315b.d) {
                interfaceC3048aMo12172C.mo12271u(491103407);
                C18465v0.m46468a(communicationCenterConversationMetadataFragment.getDefaultMessageDeliveryText(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
                interfaceC3048aMo12172C.mo12262r();
            } else if (state instanceof AbstractC58315b.a) {
                interfaceC3048aMo12172C.mo12271u(491302427);
                interfaceC3048aMo12172C.mo12271u(1816964951);
                boolean zMo12203Q = ((i16 & 57344) == i17) | interfaceC3048aMo12172C.mo12203Q(conversationModel);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ks1.n1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C41671q1.m131359j(function1, conversationModel);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m131354e(communicationCenterConversationMetadataFragment, (Function0) objMo12199O, interfaceC3048aMo12172C, i18 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(state instanceof AbstractC58315b.b)) {
                    interfaceC3048aMo12172C.mo12271u(1816947843);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(491431790);
                C18465v0.m46468a(communicationCenterConversationMetadataFragment.getLoadingText(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41671q1.m131360k(conversationModel, communicationCenterConversationMetadataFragment, c55985e, c76257d, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m131359j(Function1 function1, ConversationModel conversationModel) {
        function1.invoke(conversationModel);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m131360k(ConversationModel conversationModel, CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment, C55985e c55985e, C76257d c76257d, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m131358i(conversationModel, communicationCenterConversationMetadataFragment, c55985e, c76257d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final InterfaceC2006f1 m131361l(w20 w20Var, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC2006f1 interfaceC2006f1M7341d;
        interfaceC3048a.mo12271u(1086711733);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1086711733, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.getPaddingByMessageAlignment (MessageGroup.kt:81)");
        }
        int i15 = a.f165640a[w20Var.ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(78658652);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC2006f1M7341d = C1998d1.m7341d(c18518c.m48501x5(interfaceC3048a, i16), c18518c.m48120B5(interfaceC3048a, i16), c18518c.m48120B5(interfaceC3048a, i16), c18518c.m48120B5(interfaceC3048a, i16));
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-1937118804);
            interfaceC2006f1M7341d = C1998d1.m7338a(C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(-1937116987);
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            interfaceC2006f1M7341d = C1998d1.m7339b(c18518c2.m48184J5(interfaceC3048a, i17), c18518c2.m48120B5(interfaceC3048a, i17));
            interfaceC3048a.mo12262r();
        } else {
            if (i15 != 4 && i15 != 5) {
                interfaceC3048a.mo12271u(-1937126001);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(79038588);
            C18518c c18518c3 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            interfaceC2006f1M7341d = C1998d1.m7341d(c18518c3.m48120B5(interfaceC3048a, i18), c18518c3.m48120B5(interfaceC3048a, i18), c18518c3.m48501x5(interfaceC3048a, i18), c18518c3.m48120B5(interfaceC3048a, i18));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7341d;
    }
}
