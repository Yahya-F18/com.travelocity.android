package ks1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.text.selection.C2638y;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.flexbox.EGDSFlexBoxKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C83789m;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.b50;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import ns1.C55985e;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p724x1.C81400d;
import ps1.AbstractC60918b;
import pz2.C61719f;
import re.CommunicationCenterMessageDescriptionFragment;
import re.CommunicationCenterMessageFragment;
import rz2.C66903q;
import s72.C68042r;
import sa3.InterfaceC68132e;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ur1.C76257d;
import vr1.C78269f;
import w12.EnumC78671a;

/* compiled from: ChatBubbleItems.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u000e\u001a#\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"", "isControl", "Lre/dh;", GrowthMobileProviderImpl.MESSAGE, "Lur1/d;", "clickProvider", "", "q", "(ZLre/dh;Lur1/d;Landroidx/compose/runtime/a;I)V", "Lns1/e;", "attachmentDetailViewModel", "s", "(ZLre/dh;Lns1/e;Lur1/d;Landroidx/compose/runtime/a;I)V", "n", "(Lre/dh;Lur1/d;Landroidx/compose/runtime/a;I)V", "l", "j", "(Lre/dh;Lns1/e;Lur1/d;Landroidx/compose/runtime/a;I)V", "u", "Lge/c9;", "titleText", "w", "(Lre/dh;Lge/c9;Landroidx/compose/runtime/a;II)V", "Lre/zg;", "Lx1/d;", "A", "(Lre/zg;Lur1/d;Landroidx/compose/runtime/a;I)Lx1/d;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ks1.e1 */
/* loaded from: classes18.dex */
public final class C41635e1 {

    /* compiled from: ChatBubbleItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ks1.e1$a */
    public static final class a implements Function3<CommunicationCenterMessageFragment.Attachment, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationCenterMessageFragment f165515d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f165516e;

        public a(CommunicationCenterMessageFragment communicationCenterMessageFragment, C76257d c76257d) {
            this.f165515d = communicationCenterMessageFragment;
            this.f165516e = c76257d;
        }

        /* renamed from: a */
        public final void m131230a(CommunicationCenterMessageFragment.Attachment it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(706356935, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.Attachments.<anonymous> (ChatBubbleItems.kt:93)");
            }
            C41673r0.m131366e(it, this.f165516e, C78269f.m245865i(this.f165515d), interfaceC3048a, i14 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(CommunicationCenterMessageFragment.Attachment attachment, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m131230a(attachment, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ChatBubbleItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ks1.e1$b */
    public static final class b implements Function3<InterfaceC68132e, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationCenterMessageFragment f165517d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f165518e;

        public b(CommunicationCenterMessageFragment communicationCenterMessageFragment, C76257d c76257d) {
            this.f165517d = communicationCenterMessageFragment;
            this.f165518e = c76257d;
        }

        /* renamed from: a */
        public final void m131231a(InterfaceC68132e EGDSFlexBox, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(EGDSFlexBox, "$this$EGDSFlexBox");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-931047034, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.CTAButtons.<anonymous> (ChatBubbleItems.kt:74)");
            }
            List<CommunicationCenterMessageFragment.CallToActionButton> listM199923e = this.f165517d.m199923e();
            CommunicationCenterMessageFragment communicationCenterMessageFragment = this.f165517d;
            C76257d c76257d = this.f165518e;
            Iterator<T> it = listM199923e.iterator();
            while (it.hasNext()) {
                C41679u0.m131375c((CommunicationCenterMessageFragment.CallToActionButton) it.next(), C78269f.m245865i(communicationCenterMessageFragment), c76257d, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC68132e interfaceC68132e, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m131231a(interfaceC68132e, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ChatBubbleItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ks1.e1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationCenterMessageFragment f165519d;

        /* renamed from: e */
        public final /* synthetic */ CommunicationCenterMessageDescriptionFragment f165520e;

        /* renamed from: f */
        public final /* synthetic */ C76257d f165521f;

        public c(CommunicationCenterMessageFragment communicationCenterMessageFragment, CommunicationCenterMessageDescriptionFragment communicationCenterMessageDescriptionFragment, C76257d c76257d) {
            this.f165519d = communicationCenterMessageFragment;
            this.f165520e = communicationCenterMessageDescriptionFragment;
            this.f165521f = c76257d;
        }

        /* renamed from: a */
        public final void m131232a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1557240035, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.MessageDescription.<anonymous>.<anonymous> (ChatBubbleItems.kt:131)");
            }
            boolean z14 = this.f165519d.getMessageType() == b50.f188358j;
            InterfaceC3070c.b bVarM12804g = z14 ? InterfaceC3070c.INSTANCE.m12804g() : InterfaceC3070c.INSTANCE.m12808k();
            CommunicationCenterMessageFragment communicationCenterMessageFragment = this.f165519d;
            CommunicationCenterMessageDescriptionFragment communicationCenterMessageDescriptionFragment = this.f165520e;
            C76257d c76257d = this.f165521f;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C41635e1.m131226w(communicationCenterMessageFragment, C78269f.m245863g(communicationCenterMessageDescriptionFragment), interfaceC3048a, 0, 0);
            C81400d c81400dM131202A = C41635e1.m131202A(communicationCenterMessageDescriptionFragment, c76257d, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1380018690);
            if (c81400dM131202A == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                EnumC52075c enumC52075c = z14 ? EnumC52075c.f208143n : C78269f.m245865i(communicationCenterMessageFragment) ? EnumC52075c.f208140k : EnumC52075c.f208134e;
                C33519j.Companion companion3 = C33519j.INSTANCE;
                interfaceC3048a2 = interfaceC3048a;
                C18465v0.m46469b(c81400dM131202A, new AbstractC52073a.c(null, enumC52075c, z14 ? companion3.m99525a() : companion3.m99530f(), null, 9, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m131232a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final C81400d m131202A(CommunicationCenterMessageDescriptionFragment communicationCenterMessageDescriptionFragment, final C76257d c76257d, InterfaceC3048a interfaceC3048a, int i14) {
        C81400d c81400d;
        interfaceC3048a.mo12271u(-2121947548);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2121947548, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.getDescriptionBodyText (ChatBubbleItems.kt:182)");
        }
        interfaceC3048a.mo12271u(1400189112);
        List<CommunicationCenterMessageDescriptionFragment.TextList> listM204245b = communicationCenterMessageDescriptionFragment.m204245b();
        boolean z14 = listM204245b != null && (listM204245b.isEmpty() ^ true) && C61719f.m192516a(EnumC78671a.f322518g1, false, interfaceC3048a, 6, 1);
        interfaceC3048a.mo12262r();
        if (z14) {
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            List<CommunicationCenterMessageDescriptionFragment.TextList> listM204245b2 = communicationCenterMessageDescriptionFragment.m204245b();
            interfaceC3048a.mo12271u(1400196869);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590vM234673a) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12203Q(c76257d)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(context);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function3() { // from class: ks1.d1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C41635e1.m131203B(interfaceC74590vM234673a, c76257d, context, (String) obj, ((Boolean) obj2).booleanValue(), (ClientSideAnalytics) obj3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            c81400d = C78269f.m245861e(listM204245b2, (Function3) objMo12199O);
        } else {
            String text = communicationCenterMessageDescriptionFragment.getText();
            c81400d = text != null ? new C81400d(text, null, null, 6, null) : null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c81400d;
    }

    /* renamed from: B */
    public static final Unit m131203B(InterfaceC74590v interfaceC74590v, C76257d c76257d, Context context, String url, boolean z14, ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        C68042r.m213549l(interfaceC74590v, analytics);
        c76257d.m238893h(context, url, z14);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m131213j(final CommunicationCenterMessageFragment communicationCenterMessageFragment, C55985e c55985e, C76257d c76257d, InterfaceC3048a interfaceC3048a, final int i14) {
        ArrayList arrayList;
        ArrayList arrayList2;
        final C55985e c55985e2;
        final C76257d c76257d2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-296286131);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(communicationCenterMessageFragment) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55985e) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c55985e2 = c55985e;
            c76257d2 = c76257d;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-296286131, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentItems (ChatBubbleItems.kt:106)");
            }
            List<CommunicationCenterMessageFragment.AttachmentList> listM199920b = communicationCenterMessageFragment.m199920b();
            ArrayList arrayList3 = null;
            if (listM199920b != null) {
                List<CommunicationCenterMessageFragment.AttachmentList> list = listM199920b;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(AbstractC60918b.INSTANCE.m190298b((CommunicationCenterMessageFragment.AttachmentList) it.next()));
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (obj instanceof AbstractC60918b.b) {
                        arrayList2.add(obj);
                    }
                }
            } else {
                arrayList2 = null;
            }
            int i16 = i15 & 1008;
            C41686y.m131389l(arrayList2, c55985e, c76257d, interfaceC3048aMo12172C, i16);
            if (arrayList != null) {
                arrayList3 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (obj2 instanceof AbstractC60918b.c) {
                        arrayList3.add(obj2);
                    }
                }
            }
            c55985e2 = c55985e;
            c76257d2 = c76257d;
            C41652k0.m131251r(arrayList3, c55985e2, c76257d2, C78269f.m245865i(communicationCenterMessageFragment), interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C41635e1.m131214k(communicationCenterMessageFragment, c55985e2, c76257d2, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m131214k(CommunicationCenterMessageFragment communicationCenterMessageFragment, C55985e c55985e, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131213j(communicationCenterMessageFragment, c55985e, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m131215l(final CommunicationCenterMessageFragment communicationCenterMessageFragment, final C76257d c76257d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1669594986);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(communicationCenterMessageFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1669594986, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.Attachments (ChatBubbleItems.kt:88)");
            }
            C41673r0.m131369h(communicationCenterMessageFragment.m199921c(), C1998d1.m7342e(0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, C76975c.m241308e(706356935, true, new a(communicationCenterMessageFragment, c76257d), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41635e1.m131216m(communicationCenterMessageFragment, c76257d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m131216m(CommunicationCenterMessageFragment communicationCenterMessageFragment, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131215l(communicationCenterMessageFragment, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m131217n(final CommunicationCenterMessageFragment communicationCenterMessageFragment, final C76257d c76257d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1144948281);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(communicationCenterMessageFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1144948281, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.CTAButtons (ChatBubbleItems.kt:70)");
            }
            List<CommunicationCenterMessageFragment.CallToActionButton> listM199923e = communicationCenterMessageFragment.m199923e();
            if (listM199923e == null || listM199923e.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.a1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C41635e1.m131218o(communicationCenterMessageFragment, c76257d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            EGDSFlexBoxKt.m45903a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, null, null, 0.0f, null, 0.0f, null, C76975c.m241308e(-931047034, true, new b(communicationCenterMessageFragment, c76257d), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 100663296, 254);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ks1.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41635e1.m131219p(communicationCenterMessageFragment, c76257d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m131218o(CommunicationCenterMessageFragment communicationCenterMessageFragment, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131217n(communicationCenterMessageFragment, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m131219p(CommunicationCenterMessageFragment communicationCenterMessageFragment, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131217n(communicationCenterMessageFragment, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m131220q(final boolean z14, @NotNull final CommunicationCenterMessageFragment message, @NotNull final C76257d clickProvider, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(487675530);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(message) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(487675530, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.ChatBubbleMainContentItems (ChatBubbleItems.kt:43)");
            }
            int i16 = i15 >> 3;
            int i17 = i16 & 14;
            m131226w(message, null, interfaceC3048aMo12172C, i17, 2);
            C83789m.m263836b(message, interfaceC3048aMo12172C, i17);
            int i18 = i16 & WebSocketProtocol.PAYLOAD_SHORT;
            m131224u(message, clickProvider, interfaceC3048aMo12172C, i18);
            interfaceC3048aMo12172C.mo12271u(2132439137);
            if (z14) {
                m131215l(message, clickProvider, interfaceC3048aMo12172C, i18);
            }
            interfaceC3048aMo12172C.mo12262r();
            m131217n(message, clickProvider, interfaceC3048aMo12172C, i18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41635e1.m131221r(z14, message, clickProvider, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m131221r(boolean z14, CommunicationCenterMessageFragment communicationCenterMessageFragment, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131220q(z14, communicationCenterMessageFragment, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m131222s(final boolean z14, @NotNull final CommunicationCenterMessageFragment message, @NotNull final C55985e attachmentDetailViewModel, @NotNull final C76257d clickProvider, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(attachmentDetailViewModel, "attachmentDetailViewModel");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(353575190);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(message) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(attachmentDetailViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(353575190, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.ChatBubbleTopContentItems (ChatBubbleItems.kt:59)");
            }
            if (!z14) {
                m131213j(message, attachmentDetailViewModel, clickProvider, interfaceC3048aMo12172C, (i15 >> 3) & 1022);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41635e1.m131223t(z14, message, attachmentDetailViewModel, clickProvider, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m131223t(boolean z14, CommunicationCenterMessageFragment communicationCenterMessageFragment, C55985e c55985e, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131222s(z14, communicationCenterMessageFragment, c55985e, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m131224u(final CommunicationCenterMessageFragment communicationCenterMessageFragment, final C76257d c76257d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(70001557);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(communicationCenterMessageFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(70001557, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.MessageDescription (ChatBubbleItems.kt:128)");
            }
            CommunicationCenterMessageDescriptionFragment communicationCenterMessageDescriptionFragmentM245866j = C78269f.m245866j(communicationCenterMessageFragment);
            if (communicationCenterMessageDescriptionFragmentM245866j != null) {
                C2638y.m10363b(null, C76975c.m241308e(1557240035, true, new c(communicationCenterMessageFragment, communicationCenterMessageDescriptionFragmentM245866j, c76257d), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41635e1.m131225v(communicationCenterMessageFragment, c76257d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m131225v(CommunicationCenterMessageFragment communicationCenterMessageFragment, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131224u(communicationCenterMessageFragment, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m131226w(final re.CommunicationCenterMessageFragment r9, final ge.EgdsStylizedText r10, androidx.compose.runtime.InterfaceC3048a r11, final int r12, final int r13) {
        /*
            r0 = 990891740(0x3b0fcedc, float:0.0021943366)
            androidx.compose.runtime.a r6 = r11.mo12172C(r0)
            r11 = r13 & 1
            if (r11 == 0) goto Le
            r11 = r12 | 6
            goto L1e
        Le:
            r11 = r12 & 6
            if (r11 != 0) goto L1d
            boolean r11 = r6.mo12203Q(r9)
            if (r11 == 0) goto L1a
            r11 = 4
            goto L1b
        L1a:
            r11 = 2
        L1b:
            r11 = r11 | r12
            goto L1e
        L1d:
            r11 = r12
        L1e:
            r1 = r12 & 48
            if (r1 != 0) goto L32
            r1 = r13 & 2
            if (r1 != 0) goto L2f
            boolean r1 = r6.mo12203Q(r10)
            if (r1 == 0) goto L2f
            r1 = 32
            goto L31
        L2f:
            r1 = 16
        L31:
            r11 = r11 | r1
        L32:
            r1 = r11 & 19
            r2 = 18
            if (r1 != r2) goto L43
            boolean r1 = r6.mo12229d()
            if (r1 != 0) goto L3f
            goto L43
        L3f:
            r6.mo12256p()
            goto La6
        L43:
            r6.mo12207S()
            r1 = r12 & 1
            if (r1 == 0) goto L5b
            boolean r1 = r6.mo12259q()
            if (r1 == 0) goto L51
            goto L5b
        L51:
            r6.mo12256p()
            r1 = r13 & 2
            if (r1 == 0) goto L64
        L58:
            r11 = r11 & (-113(0xffffffffffffff8f, float:NaN))
            goto L64
        L5b:
            r1 = r13 & 2
            if (r1 == 0) goto L64
            ge.c9 r10 = vr1.C78269f.m245864h(r9)
            goto L58
        L64:
            r6.mo12189J()
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L73
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.TitleText (ChatBubbleItems.kt:165)"
            androidx.compose.runtime.C3049b.m12472S(r0, r11, r1, r2)
        L73:
            if (r10 == 0) goto L9d
            boolean r11 = vr1.C78269f.m245865i(r9)
            ge.c9 r2 = vr1.C78267d.m245855a(r10, r11)
            md0.b50 r11 = r9.getMessageType()
            md0.b50 r0 = md0.b50.f188358j
            if (r11 != r0) goto L8d
            i2.j$a r11 = p307i2.C33519j.INSTANCE
            int r11 = r11.m99525a()
        L8b:
            r5 = r11
            goto L94
        L8d:
            i2.j$a r11 = p307i2.C33519j.INSTANCE
            int r11 = r11.m99530f()
            goto L8b
        L94:
            r7 = 0
            r8 = 13
            r1 = 0
            r3 = 0
            r4 = 0
            qq1.C62919e0.m195855b(r1, r2, r3, r4, r5, r6, r7, r8)
        L9d:
            boolean r11 = androidx.compose.runtime.C3049b.m12463J()
            if (r11 == 0) goto La6
            androidx.compose.runtime.C3049b.m12471R()
        La6:
            n0.i2 r11 = r6.mo12181F()
            if (r11 == 0) goto Lb4
            ks1.y0 r0 = new ks1.y0
            r0.<init>()
            r11.mo12535a(r0)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ks1.C41635e1.m131226w(re.dh, ge.c9, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m131227x(CommunicationCenterMessageFragment communicationCenterMessageFragment, EgdsStylizedText egdsStylizedText, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m131226w(communicationCenterMessageFragment, egdsStylizedText, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
