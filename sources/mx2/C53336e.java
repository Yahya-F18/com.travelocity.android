package mx2;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.p063eg.clickstream.serde.Key;
import fz2.C28638r;
import ix2.InterfaceC35731n;
import k22.C38626e;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ClientInfoInput;
import md0.ContextInput;
import md0.IdentityInput;
import md0.d50;
import nx2.C56392a;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import px2.InterfaceC61538a;
import rz2.C66892f0;
import rz2.C66903q;
import si2.C68779c;
import sx2.C70227d;
import sx2.C70229f;
import tz2.AbstractC74583o;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74591w;
import vx2.AbstractC78518i0;
import vx2.ChatOptions;

/* compiled from: ChatWrapper.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aL\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aB\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lvx2/j;", "chatOptions", "Lpx2/a;", "conversationDataSource", "", "isOnLandscapeAppShellMode", "Lkotlin/Function1;", "Lvx2/i0;", "Lkotlin/ParameterName;", "name", Key.EVENTS, "", "vacChatEventsCallback", "e", "(Lvx2/j;Lpx2/a;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lsx2/d;", "chatViewModel", "Lmd0/d50;", "mode", "i", "(Lsx2/d;Lkotlin/jvm/functions/Function1;Lmd0/d50;Landroidx/compose/runtime/a;I)V", "k", "(Lvx2/j;Lpx2/a;Landroidx/compose/runtime/a;I)Lsx2/d;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mx2.e */
/* loaded from: classes2.dex */
public final class C53336e {
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m167163e(@org.jetbrains.annotations.NotNull final vx2.ChatOptions r15, @org.jetbrains.annotations.NotNull final px2.InterfaceC61538a r16, boolean r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.AbstractC78518i0, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mx2.C53336e.m167163e(vx2.j, px2.a, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m167164f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m167165g(Function1 function1, C70227d c70227d, AbstractC78518i0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        c70227d.mo114993A4(it);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m167166h(ChatOptions chatOptions, InterfaceC61538a interfaceC61538a, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m167163e(chatOptions, interfaceC61538a, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m167167i(final C70227d c70227d, final Function1<? super AbstractC78518i0, Unit> function1, final d50 d50Var, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(597961929);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c70227d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(d50Var) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(597961929, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.ChatWrapperEventListener (ChatWrapper.kt:54)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c70227d.getChatWindowStates().m246567y(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(c70227d.m219025k4(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC35731n trackingProvider = c70227d.getTrackingProvider();
            if (((Boolean) interfaceC53426d3M242495c.getValue()).booleanValue() && ((Boolean) interfaceC53426d3M242495c2.getValue()).booleanValue()) {
                function1.invoke(new AbstractC78518i0.CreateConversationSuccess(d50Var));
                trackingProvider.mo98844f(c70227d.getConversationContextInput());
                c70227d.getChatWindowStates().m246536I(true);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mx2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53336e.m167168j(c70227d, function1, d50Var, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m167168j(C70227d c70227d, Function1 function1, d50 d50Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167167i(c70227d, function1, d50Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: k */
    public static final C70227d m167169k(@NotNull ChatOptions chatOptions, @NotNull InterfaceC61538a conversationDataSource, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC46506w0<String> abstractC46506w0M146517a;
        Intrinsics.checkNotNullParameter(chatOptions, "chatOptions");
        Intrinsics.checkNotNullParameter(conversationDataSource, "conversationDataSource");
        interfaceC3048a.mo12271u(400867425);
        if (C3049b.m12463J()) {
            C3049b.m12472S(400867425, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.getChatViewModel (ChatWrapper.kt:68)");
        }
        C56392a c56392a = new C56392a(((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking());
        InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        InterfaceC59117a interfaceC59117aCreate = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create();
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        C68779c c68779c = new C68779c(context);
        C38626e c38626e = new C38626e(context, "commCenter", c68779c);
        C28638r c28638r = new C28638r(context);
        String pointOfSaleUrl = ((InterfaceC74571c) interfaceC3048a.mo12231e(C66903q.m209710I())).getPointOfSaleUrl();
        C70229f c70229f = new C70229f(conversationDataSource, chatOptions, c68779c);
        String string = chatOptions.getConversationContext().m162106e().toString();
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C70227d.class), interfaceC4101i1M258235a, string, c70229f, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C70227d c70227d = (C70227d) abstractC4086d1M258242e;
        c70227d.m219037t4(interfaceC59117aCreate, interfaceC74589u, contextInputM209675E, c56392a, pointOfSaleUrl, c38626e, c28638r, (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        c56392a.m175687b(chatOptions.getPageName());
        if (c56392a.getConversationContextInput() == null) {
            c56392a.mo98844f(chatOptions.getConversationContext());
            Unit unit = Unit.f159932a;
        }
        IdentityInput identityInputM146515a = contextInputM209675E.m158964h().m146515a();
        c70227d.m218993H4(identityInputM146515a != null ? identityInputM146515a.getDuaid() : null);
        ClientInfoInput clientInfoInputM146515a = contextInputM209675E.m158959c().m146515a();
        if (clientInfoInputM146515a == null || (abstractC46506w0M146517a = clientInfoInputM146515a.m163145b()) == null) {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        }
        c70227d.m218991F4(abstractC46506w0M146517a);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c70227d;
    }
}
