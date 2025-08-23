package c92;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.insurtech.C9323R;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import ge.EgdsStandardLink;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.GeoURI;
import ke.HttpURI;
import ke.MailToURI;
import ke.TelURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ResidencyDetailsInput;
import md0.hn0;
import md0.io0;
import md0.m53;
import md0.um0;
import md0.uq4;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechLinkList;
import p390ku.InsurtechSetResidencyAction;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p607t1.C71330i;
import pc3.EnumC59867a;
import qq1.C62915c0;
import qq1.C62931l;
import qq1.C62940u;
import qr1.C62963h;
import ru.InsurtechMessagingCard;

/* compiled from: InsurtechResidency.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\f\u0010\r\u001a;\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\u000e\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lru/e;", "insurtechMessagingCard", "Lkotlin/Function2;", "Lmd0/l53;", "Lmd0/m53;", "", "onResidencyChange", "Lkotlin/Function0;", "", "hasResidencyError", "g", "(Lru/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "m", "(Lru/e;Landroidx/compose/runtime/a;I)V", "hasError", "i", "(Lru/e;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;I)V", "Lku/n3;", "insurtechLinkList", "o", "(Lku/n3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "", "errorMessage", "k", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.d3 */
/* loaded from: classes19.dex */
public final class C7668d3 {
    /* renamed from: g */
    public static final void m31776g(@NotNull final InsurtechMessagingCard insurtechMessagingCard, @NotNull final Function2<? super ResidencyDetailsInput, ? super m53, Unit> onResidencyChange, @NotNull final Function0<Boolean> hasResidencyError, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(insurtechMessagingCard, "insurtechMessagingCard");
        Intrinsics.checkNotNullParameter(onResidencyChange, "onResidencyChange");
        Intrinsics.checkNotNullParameter(hasResidencyError, "hasResidencyError");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1439454914);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechMessagingCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResidencyChange) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(hasResidencyError) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1439454914, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechResidency (InsurtechResidency.kt:51)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16));
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), "InsurtechResidency");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m31782m(insurtechMessagingCard, interfaceC3048aMo12172C, i15 & 14);
            m31778i(insurtechMessagingCard, onResidencyChange, hasResidencyError.invoke().booleanValue(), interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.x2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7668d3.m31777h(insurtechMessagingCard, onResidencyChange, hasResidencyError, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m31777h(InsurtechMessagingCard insurtechMessagingCard, Function2 function2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31776g(insurtechMessagingCard, function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m31778i(final InsurtechMessagingCard insurtechMessagingCard, final Function2<? super ResidencyDetailsInput, ? super m53, Unit> function2, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        int i17;
        int i18;
        C18518c c18518c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(854517192);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechMessagingCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        int i19 = i15;
        if ((i19 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(854517192, i19, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.ResidencyContent (InsurtechResidency.kt:87)");
            }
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
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C62931l.m195906b(C3519q2.m15206a(companion, "ResidencyContentHeading"), new EgdsHeading(insurtechMessagingCard.getHeading(), null), null, um0.f202305l, 0, interfaceC3048a2, 3078, 20);
            C18518c c18518c2 = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c2.m48112A5(interfaceC3048a2, i24)), interfaceC3048a2, 0);
            String message = insurtechMessagingCard.getMessage();
            interfaceC3048a2.mo12271u(-227637143);
            if (message == null || message.length() == 0) {
                i16 = i24;
                i17 = 0;
                i18 = i19;
                c18518c = c18518c2;
            } else {
                i18 = i19;
                i17 = 0;
                i16 = i24;
                c18518c = c18518c2;
                C62940u.m195924b(C3519q2.m15206a(companion, "ResidencyContentMessage"), null, false, null, null, 0, new EgdsParagraph(message, io0.f193081g), interfaceC3048a2, 6, 62);
                interfaceC3048a2 = interfaceC3048a2;
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            m31784o(insurtechMessagingCard.getActions().getInsurtechLinkList(), function2, interfaceC3048a2, i18 & 112);
            interfaceC3048a2.mo12271u(-227616530);
            if (z14) {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a2, i16)), interfaceC3048a2, i17);
                m31780k(insurtechMessagingCard.getErrorMessage(), interfaceC3048a2, i17);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.z2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7668d3.m31779j(insurtechMessagingCard, function2, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m31779j(InsurtechMessagingCard insurtechMessagingCard, Function2 function2, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31778i(insurtechMessagingCard, function2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m31780k(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-965394707);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-965394707, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.ResidencyError (InsurtechResidency.kt:197)");
            }
            interfaceC3048aMo12172C.mo12271u(1986441302);
            String strM223057b = (str == null || str.length() == 0) ? C71330i.m223057b(C9323R.string.residency_update_fallback_error_message, interfaceC3048aMo12172C, 0) : str;
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(strM223057b, new AbstractC52073a.b(null, EnumC52075c.f208137h, 0, null, 13, null), C3519q2.m15206a(Modifier.INSTANCE, "ResidencyError"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.c3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7668d3.m31781l(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m31781l(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31780k(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m31782m(final InsurtechMessagingCard insurtechMessagingCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1411044794);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechMessagingCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1411044794, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.ResidencyIcon (InsurtechResidency.kt:68)");
            }
            InsurtechMessagingCard.Graphic graphic = insurtechMessagingCard.getGraphic();
            Icon icon = (graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIcon();
            String id4 = icon != null ? icon.getId() : null;
            interfaceC3048aMo12172C.mo12271u(-250893939);
            Integer numM195972m = id4 != null ? C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), EnumC59867a.f237977h, C3519q2.m15206a(Modifier.INSTANCE, "ResidencyIcon"), icon.getDescription(), null, interfaceC3048aMo12172C, 432, 16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.y2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7668d3.m31783n(insurtechMessagingCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m31783n(InsurtechMessagingCard insurtechMessagingCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31782m(insurtechMessagingCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m31784o(final InsurtechLinkList insurtechLinkList, final Function2<? super ResidencyDetailsInput, ? super m53, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechSetResidencyAction.Value value;
        InsurtechSetResidencyAction.Value value2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-727379908);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechLinkList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-727379908, i16, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.ResidencyLinks (InsurtechResidency.kt:134)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            List<InsurtechLinkList.Link> listM132330a = insurtechLinkList.m132330a();
            interfaceC3048aMo12172C.mo12271u(-1890377128);
            Iterator it = listM132330a.iterator();
            while (it.hasNext()) {
                InsurtechLinkList.Link link = (InsurtechLinkList.Link) it.next();
                InsurtechSetResidencyAction insurtechSetResidencyAction = link.getInsurtechLink().getAction().getInsurtechActionFragment().getInsurtechSetResidencyAction();
                AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
                final ResidencyDetailsInput residencyDetailsInput = new ResidencyDetailsInput(companion3.m146518b((insurtechSetResidencyAction == null || (value2 = insurtechSetResidencyAction.getValue()) == null) ? null : value2.getCountryCode()), companion3.m146518b((insurtechSetResidencyAction == null || (value = insurtechSetResidencyAction.getValue()) == null) ? null : value.getRegionCode()));
                final m53 residencyState = insurtechSetResidencyAction != null ? insurtechSetResidencyAction.getResidencyState() : null;
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "InsurtechLink - " + link.getInsurtechLink().getText());
                Iterator it4 = it;
                EgdsStandardLink egdsStandardLink = new EgdsStandardLink(link.getInsurtechLink().getText(), false, hn0.f192392h, null, null, new EgdsStandardLink.LinkAction("", new UiLinkAction(null, new UiLinkAction.Resource("", new Uri("", "", new HttpURI("", ""), new GeoURI(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, null), new MailToURI(""), new TelURI(""))), uq4.f202406g, new UiLinkAction.Analytics("", new ClientSideAnalytics("", "", vr0.f205000g)))));
                interfaceC3048aMo12172C.mo12271u(566349532);
                boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(residencyDetailsInput) | interfaceC3048aMo12172C.mo12268t(residencyState);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: c92.a3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C7668d3.m31786q(function2, residencyDetailsInput, residencyState);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O, modifierM15206a, 0.0f, null, interfaceC3048aMo12172C, 0, 24);
                it = it4;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.b3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7668d3.m31785p(insurtechLinkList, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m31785p(InsurtechLinkList insurtechLinkList, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31784o(insurtechLinkList, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m31786q(Function2 function2, ResidencyDetailsInput residencyDetailsInput, m53 m53Var) {
        function2.invoke(residencyDetailsInput, m53Var);
        return Unit.f159932a;
    }
}
