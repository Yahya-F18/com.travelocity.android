package y52;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import ge.EgdsHeading;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import java.util.ArrayList;
import java.util.List;
import k32.C38661b;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import kotlin.C20513v1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.hn0;
import md0.um0;
import md3.AbstractC52077e;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsHeaderListing;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62931l;
import rz2.C66903q;
import s72.C68026b;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xc3.EnumC82459c;

/* compiled from: FlightsHeaderListing.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\u0006\u001a5\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010²\u0006\u0010\u0010\u000f\u001a\u0004\u0018\u00010\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Llq/k7;", "data", "", "g", "(Landroidx/compose/ui/Modifier;Llq/k7;Landroidx/compose/runtime/a;II)V", "k", "", "heading", "subheading", "Lmd3/e;", "headingStyle", "i", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lmd3/e;Landroidx/compose/runtime/a;II)V", "url", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y52.g */
/* loaded from: classes19.dex */
public final class C84868g {

    /* compiled from: FlightsHeaderListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y52.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f349522a;

        static {
            int[] iArr = new int[hn0.values().length];
            try {
                iArr[hn0.f192391g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[hn0.f192392h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[hn0.f192393i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[hn0.f192394j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f349522a = iArr;
        }
    }

    /* renamed from: g */
    public static final void m267060g(final Modifier modifier, @NotNull final FlightsHeaderListing data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-87344359);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-87344359, i16, -1, "com.eg.shareduicomponents.flights.listing.fragments.FlightsHeaderListing (FlightsHeaderListing.kt:30)");
            }
            if (data.m141042a().isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(-528521082);
                m267062i(modifier, data.getHeading(), data.getSubHeading(), C68026b.m213495a(C38661b.m115584a(data.getHeadingSize().name())), interfaceC3048aMo12172C, (i16 & 14) | (AbstractC52077e.f208154a << 9), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-528257830);
                m267064k(modifier, data, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y52.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84868g.m267061h(modifier, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m267061h(Modifier modifier, FlightsHeaderListing flightsHeaderListing, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267060g(modifier, flightsHeaderListing, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m267062i(Modifier modifier, final String str, final String str2, final AbstractC52077e abstractC52077e, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        String str3;
        Modifier modifier3;
        final Modifier modifier4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(826738685);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            str3 = str;
        } else {
            str3 = str;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str3) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52077e) : interfaceC3048aMo12172C.mo12203Q(abstractC52077e) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(826738685, i16, -1, "com.eg.shareduicomponents.flights.listing.fragments.FlightsHeaderListingNoContents (FlightsHeaderListing.kt:114)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier5, "FlightsHeaderListingNoContents");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18400a1.m45686b(str3, abstractC52077e == null ? AbstractC52077e.h.f208223b : abstractC52077e, null, null, false, null, null, 0, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (AbstractC52077e.f208154a << 3), 252);
            interfaceC3048aMo12172C.mo12271u(-870095285);
            if (str2 == null) {
                modifier3 = modifier5;
            } else {
                modifier3 = modifier5;
                C18400a1.m45686b(str2, AbstractC52077e.u.f208350b, null, null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.u.f208359k << 3, 252);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y52.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84868g.m267063j(modifier4, str, str2, abstractC52077e, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m267063j(Modifier modifier, String str, String str2, AbstractC52077e abstractC52077e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m267062i(modifier, str, str2, abstractC52077e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m267064k(Modifier modifier, final FlightsHeaderListing flightsHeaderListing, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Modifier modifier3;
        InterfaceC74590v interfaceC74590v;
        int i17;
        Object obj;
        boolean z14;
        ArrayList arrayList;
        InterfaceC74590v interfaceC74590v2;
        Unit unit;
        char c14;
        EnumC82459c enumC82459c;
        FlightsHeaderListing flightsHeaderListing2 = flightsHeaderListing;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2119145017);
        int i18 = i15 & 1;
        if (i18 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(flightsHeaderListing2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier4 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2119145017, i16, -1, "com.eg.shareduicomponents.flights.listing.fragments.FlightsHeaderListingWithContents (FlightsHeaderListing.kt:50)");
            }
            interfaceC3048aMo12172C.mo12271u(950477301);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM15206a = C3519q2.m15206a(modifier4, "FlightsHeaderListingWithContents");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-466540879);
            for (FlightsHeaderListing.Content content : flightsHeaderListing2.m141042a()) {
                interfaceC3048aMo12172C.mo12271u(-466541857);
                if (content.m141048b().isEmpty()) {
                    EgdsSpannableText egdsSpannableText = content.getEgdsSpannableText();
                    Modifier modifierM15206a2 = C3519q2.m15206a(modifier4, "FlightsHeaderListingSpannableText");
                    um0 um0VarM115584a = C38661b.m115584a(flightsHeaderListing2.getHeadingSize().name());
                    modifier3 = modifier4;
                    i17 = 1;
                    interfaceC74590v = tracking;
                    obj = null;
                    z14 = false;
                    C9098x.m35887w(egdsSpannableText, modifierM15206a2, null, null, um0VarM115584a, null, null, interfaceC3048aMo12172C, 0, 108);
                } else {
                    modifier3 = modifier4;
                    interfaceC74590v = tracking;
                    i17 = 1;
                    obj = null;
                    z14 = false;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-466528489);
                List<FlightsHeaderListing.InlineContent> listM141048b = content.m141048b();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM141048b, 10));
                for (FlightsHeaderListing.InlineContent inlineContent : listM141048b) {
                    if (inlineContent.getEgdsHeading() != null) {
                        interfaceC3048aMo12172C.mo12271u(529163811);
                        EgdsHeading egdsHeading = inlineContent.getEgdsHeading();
                        Intrinsics.m123812g(egdsHeading);
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        C62931l.m195906b(null, egdsHeading, null, C38661b.m115584a(flightsHeaderListing.getHeadingSize().name()), 0, interfaceC3048a2, 0, 21);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                        interfaceC3048aMo12172C.mo12262r();
                        unit = Unit.f159932a;
                        arrayList = arrayList2;
                        interfaceC74590v2 = interfaceC74590v;
                    } else if (inlineContent.getEgdsStandardLink() != null) {
                        interfaceC3048aMo12172C.mo12271u(529501091);
                        EgdsStandardLink egdsStandardLink = inlineContent.getEgdsStandardLink();
                        Intrinsics.m123812g(egdsStandardLink);
                        final UiLinkAction uiLinkAction = egdsStandardLink.getLinkAction().getUiLinkAction();
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        interfaceC3048aMo12172C.mo12271u(-1368385328);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(uiLinkAction);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: y52.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return C84868g.m267065l(uiLinkAction, (InterfaceC77038w) obj2);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM241498f = C77028m.m241498f(companion2, z14, (Function1) objMo12199O2, i17, obj);
                        String text = egdsStandardLink.getText();
                        int i19 = a.f349522a[egdsStandardLink.getLinkTextSize().ordinal()];
                        if (i19 == i17) {
                            c14 = 4;
                            enumC82459c = EnumC82459c.f340386g;
                        } else if (i19 != 2) {
                            if (i19 != 3) {
                                c14 = 4;
                                if (i19 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                c14 = 4;
                            }
                            enumC82459c = EnumC82459c.f340384e;
                        } else {
                            c14 = 4;
                            enumC82459c = EnumC82459c.f340385f;
                        }
                        interfaceC3048aMo12172C.mo12271u(-1368359302);
                        final InterfaceC74590v interfaceC74590v3 = interfaceC74590v;
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(uiLinkAction) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v3);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: y52.c
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C84868g.m267066m(uiLinkAction, interfaceC74590v3, interfaceC53449i1);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC74590v2 = interfaceC74590v3;
                        arrayList = arrayList2;
                        C18435i0.m46004a(modifierM241498f, text, null, null, enumC82459c, false, (Function0) objMo12199O3, interfaceC3048aMo12172C, 196992, 8);
                        interfaceC3048aMo12172C.mo12262r();
                        unit = Unit.f159932a;
                    } else {
                        arrayList = arrayList2;
                        interfaceC74590v2 = interfaceC74590v;
                        interfaceC3048aMo12172C.mo12271u(530959020);
                        interfaceC3048aMo12172C.mo12262r();
                        unit = null;
                    }
                    arrayList.add(unit);
                    arrayList2 = arrayList;
                    interfaceC74590v = interfaceC74590v2;
                    obj = null;
                }
                interfaceC3048aMo12172C.mo12262r();
                flightsHeaderListing2 = flightsHeaderListing;
                tracking = interfaceC74590v;
                modifier4 = modifier3;
            }
            Modifier modifier5 = modifier4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            String strM267069p = m267069p(interfaceC53449i1);
            if (strM267069p != null) {
                interfaceC3048aMo12172C.mo12271u(-466464767);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: y52.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84868g.m267067n(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20513v1.m59823i(true, strM267069p, (Function0) objMo12199O4, interfaceC3048aMo12172C, 390);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y52.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C84868g.m267068o(modifier2, flightsHeaderListing, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m267065l(UiLinkAction uiLinkAction, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = uiLinkAction.getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m267066m(UiLinkAction uiLinkAction, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        ClientSideAnalytics clientSideAnalytics = uiLinkAction.getAnalytics().getClientSideAnalytics();
        HttpURI httpURI = uiLinkAction.getResource().getUri().getHttpURI();
        m267070q(interfaceC53449i1, httpURI != null ? httpURI.getValue() : null);
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m267067n(InterfaceC53449i1 interfaceC53449i1) {
        m267070q(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m267068o(Modifier modifier, FlightsHeaderListing flightsHeaderListing, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267064k(modifier, flightsHeaderListing, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final String m267069p(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final void m267070q(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }
}
