package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStylizedText;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p724x1.C81400d;
import p724x1.SpanStyle;
import qq1.C62919e0;
import re.CommunicationCenterMessageFragment;
import vr1.C78264a;
import vr1.C78267d;
import vr1.C78269f;

/* compiled from: BookingUpdates.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lre/dh;", GrowthMobileProviderImpl.MESSAGE, "", "b", "(Lre/dh;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.m */
/* loaded from: classes18.dex */
public final class C83789m {
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [i2.k, java.lang.Object, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* renamed from: b */
    public static final void m263836b(@NotNull final CommunicationCenterMessageFragment message, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Iterator it;
        ?? r24;
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-147218256);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(message) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-147218256, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.BookingUpdates (BookingUpdates.kt:28)");
            }
            List<CommunicationCenterMessageFragment.BookingUpdate> listM199922d = message.m199922d();
            if (listM199922d != null) {
                interfaceC3048aMo12172C.mo12271u(-6649956);
                if (!listM199922d.isEmpty()) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    boolean zM245865i = C78269f.m245865i(message);
                    interfaceC3048aMo12172C.mo12271u(1466485975);
                    Iterator it4 = listM199922d.iterator();
                    int i16 = 0;
                    while (it4.hasNext()) {
                        Object next = it4.next();
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            C41063f.m123537x();
                        }
                        CommunicationCenterMessageFragment.BookingUpdate bookingUpdate = (CommunicationCenterMessageFragment.BookingUpdate) next;
                        interfaceC3048aMo12172C.mo12271u(1466486040);
                        if (i16 != 0) {
                            C2049t1.m7612a(C2043r1.m7573h(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        EgdsStylizedText egdsStylizedTextM245829a = C78264a.m245829a(bookingUpdate);
                        interfaceC3048aMo12172C.mo12271u(1466491955);
                        if (egdsStylizedTextM245829a == null) {
                            it = it4;
                            r24 = 0;
                        } else {
                            it = it4;
                            r24 = 0;
                            C62919e0.m195855b(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), C78267d.m245855a(egdsStylizedTextM245829a, zM245865i), 0, 0, 0, interfaceC3048aMo12172C, 0, 28);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        EgdsStylizedText egdsStylizedTextM245830b = C78264a.m245830b(bookingUpdate);
                        EgdsStylizedText egdsStylizedTextM245855a = C78267d.m245855a(egdsStylizedTextM245830b, zM245865i);
                        C81400d.a aVar = new C81400d.a(0, 1, r24);
                        int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, C33520k.INSTANCE.m99539b(), null, null, null, 61439, null));
                        try {
                            aVar.m257448g(egdsStylizedTextM245830b.getText());
                            Unit unit = Unit.f159932a;
                            aVar.m257453l(iM257456o);
                            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                            C18465v0.m46469b(aVar.m257458q(), C62919e0.m195863j(egdsStylizedTextM245855a, r24, 0, 3, r24), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.f208120e << 3, 60);
                            interfaceC3048aMo12172C = interfaceC3048a2;
                            C62919e0.m195855b(null, C78267d.m245855a(C78264a.m245831c(bookingUpdate), zM245865i), 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                            it4 = it;
                            i16 = i17;
                        } catch (Throwable th4) {
                            aVar.m257453l(iM257456o);
                            throw th4;
                        }
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12244l();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83789m.m263837c(message, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m263837c(CommunicationCenterMessageFragment communicationCenterMessageFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263836b(communicationCenterMessageFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
