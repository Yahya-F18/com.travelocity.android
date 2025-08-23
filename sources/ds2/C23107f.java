package ds2;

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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import kb3.EnumC39133a;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import z20.MultiListingAdHead;

/* compiled from: MultiListingAdHeadingCard.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u001a5\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lz20/s1;", "headerData", "Lmd3/a;", "headingStyle", "", "singleItemsGroupIdentifier", "", "i", "(Landroidx/compose/ui/Modifier;Lz20/s1;Lmd3/a;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "k", "(Lz20/s1;Landroidx/compose/runtime/a;I)V", "paragraph", "singleModuleIdentifier", "m", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "heading", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lmd3/a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ds2.f */
/* loaded from: classes2.dex */
public final class C23107f {
    /* renamed from: f */
    public static final void m67643f(@NotNull final String heading, final AbstractC52073a abstractC52073a, @NotNull final String singleModuleIdentifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(singleModuleIdentifier, "singleModuleIdentifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1327509468);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(singleModuleIdentifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1327509468, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.heading.MultiListingAdHeading (MultiListingAdHeadingCard.kt:108)");
            }
            AbstractC52073a eVar = abstractC52073a == null ? new AbstractC52073a.e(EnumC52076d.f208150g, EnumC52075c.f208134e, 0, null, 12, null) : abstractC52073a;
            int iM99604b = C33529t.INSTANCE.m99604b();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "MultiListingAdHeading " + singleModuleIdentifier);
            interfaceC3048aMo12172C.mo12271u(-1672961216);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ds2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C23107f.m67644g((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(heading, eVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), iM99604b, 2, null, interfaceC3048aMo12172C, (i15 & 14) | 27648 | (AbstractC52073a.f208120e << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23107f.m67645h(heading, abstractC52073a, singleModuleIdentifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m67644g(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m67645h(String str, AbstractC52073a abstractC52073a, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67643f(str, abstractC52073a, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m67646i(Modifier modifier, @NotNull final MultiListingAdHead headerData, AbstractC52073a abstractC52073a, @NotNull final String singleItemsGroupIdentifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(headerData, "headerData");
        Intrinsics.checkNotNullParameter(singleItemsGroupIdentifier, "singleItemsGroupIdentifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1802563098);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(headerData) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(singleItemsGroupIdentifier) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                abstractC52073a = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1802563098, i16, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.heading.MultiListingAdHeadingCard (MultiListingAdHeadingCard.kt:35)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            int i19 = i16 >> 3;
            m67648k(headerData, interfaceC3048aMo12172C, i19 & 14);
            String heading = headerData.getHeading();
            interfaceC3048aMo12172C.mo12271u(-476116799);
            if (heading != null) {
                m67643f(heading, abstractC52073a, singleItemsGroupIdentifier, interfaceC3048aMo12172C, (i19 & 896) | (AbstractC52073a.f208120e << 3) | (i19 & 112));
            }
            interfaceC3048aMo12172C.mo12262r();
            String paragraph = headerData.getParagraph();
            interfaceC3048aMo12172C.mo12271u(-476108689);
            if (paragraph != null) {
                m67650m(paragraph, singleItemsGroupIdentifier, interfaceC3048aMo12172C, (i16 >> 6) & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final AbstractC52073a abstractC52073a2 = abstractC52073a;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23107f.m67647j(modifier2, headerData, abstractC52073a2, singleItemsGroupIdentifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m67647j(Modifier modifier, MultiListingAdHead multiListingAdHead, AbstractC52073a abstractC52073a, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m67646i(modifier, multiListingAdHead, abstractC52073a, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x019c  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67648k(@org.jetbrains.annotations.NotNull final z20.MultiListingAdHead r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ds2.C23107f.m67648k(z20.s1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: l */
    public static final Unit m67649l(MultiListingAdHead multiListingAdHead, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67648k(multiListingAdHead, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m67650m(@NotNull String paragraph, @NotNull final String singleModuleIdentifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str;
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(singleModuleIdentifier, "singleModuleIdentifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1598863817);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(paragraph) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(singleModuleIdentifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = paragraph;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1598863817, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.heading.MultiListingAdParagraph (MultiListingAdHeadingCard.kt:92)");
            }
            str = paragraph;
            C18400a1.m45686b(str, AbstractC52077e.p.f208300b, C3519q2.m15206a(Modifier.INSTANCE, "MultiListingAdParagraph " + singleModuleIdentifier), null, true, EnumC39133a.f151750h, null, 0, interfaceC3048aMo12172C, (i15 & 14) | 221184 | (AbstractC52077e.p.f208309k << 3), 200);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ds2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23107f.m67651n(str, singleModuleIdentifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m67651n(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m67650m(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
