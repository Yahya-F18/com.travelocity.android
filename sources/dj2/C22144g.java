package dj2;

import android.content.Context;
import androidx.compose.foundation.C2258n;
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
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import java.text.NumberFormat;
import jj2.C37004c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p447nh.LikeSocialInteractionElement;
import p447nh.SocialInteractionElementAnalyticEvent;
import pc3.EnumC59867a;
import rz2.C66903q;
import s72.C68036l;
import tz2.C74592x;
import tz2.InterfaceC74591w;

/* compiled from: LikeSocialInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\t²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lnh/a;", "likeSocialInteractionElement", "", "d", "(Lnh/a;Landroidx/compose/runtime/a;I)V", "", "likeSelected", "", "likeCount", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj2.g */
/* loaded from: classes2.dex */
public final class C22144g {
    /* renamed from: d */
    public static final void m64856d(@NotNull final LikeSocialInteractionElement likeSocialInteractionElement, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C37004c c37004c;
        Modifier.Companion companion;
        InterfaceC3048a.Companion companion2;
        final SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent;
        Modifier.Companion companion3;
        Intrinsics.checkNotNullParameter(likeSocialInteractionElement, "likeSocialInteractionElement");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1091521361);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(likeSocialInteractionElement) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1091521361, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.LikeSocialInteraction (LikeSocialInteraction.kt:36)");
            }
            interfaceC3048aMo12172C.mo12271u(299805137);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(likeSocialInteractionElement.getIsSelected()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(299808020);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                Integer count = likeSocialInteractionElement.getCount();
                objMo12199O2 = C53473n2.m167575a(count != null ? count.intValue() : 0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final C37004c c37004c2 = new C37004c(C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())));
            LikeSocialInteractionElement.LikeActionAnalytics likeActionAnalytics = likeSocialInteractionElement.getLikeActionAnalytics();
            final SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent2 = likeActionAnalytics != null ? likeActionAnalytics.getSocialInteractionElementAnalyticEvent() : null;
            LikeSocialInteractionElement.UnlikeActionAnalytics unlikeActionAnalytics = likeSocialInteractionElement.getUnlikeActionAnalytics();
            SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent3 = unlikeActionAnalytics != null ? unlikeActionAnalytics.getSocialInteractionElementAnalyticEvent() : null;
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion5 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion5);
            InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion6.m14357a();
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
            SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent4 = socialInteractionElementAnalyticEvent3;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion6.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion6.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(332245984);
            LikeSocialInteractionElement.PrimaryIcon primaryIcon = likeSocialInteractionElement.getPrimaryIcon();
            interfaceC3048aMo12172C.mo12271u(332246780);
            if (m64857e(interfaceC53449i1)) {
                c37004c = c37004c2;
                companion = companion5;
                companion2 = companion4;
                socialInteractionElementAnalyticEvent = socialInteractionElementAnalyticEvent4;
            } else {
                interfaceC3048aMo12172C.mo12271u(-369910701);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(socialInteractionElementAnalyticEvent2) | interfaceC3048aMo12172C.mo12203Q(c37004c2);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O3 == companion4.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: dj2.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C22144g.m64859g(socialInteractionElementAnalyticEvent2, interfaceC53449i1, interfaceC53434f1, c37004c2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                companion = companion5;
                c37004c = c37004c2;
                companion2 = companion4;
                socialInteractionElementAnalyticEvent = socialInteractionElementAnalyticEvent4;
                C18470y.m46503d(C68036l.m213517a(context, primaryIcon.getToken()), EnumC59867a.f237977h, C3519q2.m15206a(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O3, 7, null), "unselectedLikeIcon"), null, C18516a.f60310a.m48087zg(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 48, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12262r();
            LikeSocialInteractionElement.SelectedIcon selectedIcon = likeSocialInteractionElement.getSelectedIcon();
            interfaceC3048aMo12172C.mo12271u(332278004);
            if (selectedIcon == null) {
                companion3 = companion;
            } else {
                interfaceC3048aMo12172C.mo12271u(332279048);
                if (m64857e(interfaceC53449i1)) {
                    interfaceC3048aMo12172C.mo12271u(-369878470);
                    boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(socialInteractionElementAnalyticEvent) | interfaceC3048aMo12172C.mo12203Q(c37004c);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t2 || objMo12199O4 == companion2.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: dj2.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C22144g.m64858f(socialInteractionElementAnalyticEvent, interfaceC53449i1, interfaceC53434f1, c37004c);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    companion3 = companion;
                    C18470y.m46503d(C68036l.m213517a(context, selectedIcon.getToken()), EnumC59867a.f237977h, C3519q2.m15206a(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O4, 7, null), "selectedLikeIcon"), null, C18516a.f60310a.m48087zg(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 48, 8);
                } else {
                    companion3 = companion;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion3, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(NumberFormat.getNumberInstance().format(Integer.valueOf(m64862j(interfaceC53434f1))).toString(), new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), C3519q2.m15206a(companion3, "LikeCountLabel"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22144g.m64860h(likeSocialInteractionElement, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final boolean m64857e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final Unit m64858f(SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent, InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, C37004c c37004c) {
        m64861i(interfaceC53449i1, false);
        m64863k(interfaceC53434f1, m64862j(interfaceC53434f1) - 1);
        if (socialInteractionElementAnalyticEvent != null) {
            c37004c.m110568t("Travel Video", socialInteractionElementAnalyticEvent.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m64859g(SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent, InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, C37004c c37004c) {
        m64861i(interfaceC53449i1, true);
        m64863k(interfaceC53434f1, m64862j(interfaceC53434f1) + 1);
        if (socialInteractionElementAnalyticEvent != null) {
            c37004c.m110560l("Travel Video", socialInteractionElementAnalyticEvent.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m64860h(LikeSocialInteractionElement likeSocialInteractionElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64856d(likeSocialInteractionElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m64861i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final int m64862j(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: k */
    public static final void m64863k(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }
}
