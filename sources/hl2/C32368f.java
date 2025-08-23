package hl2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.C9064R;
import com.p063eg.shareduicomponents.pricing.C9450R;
import hl2.C32368f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import p607t1.C71330i;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: CenterPriceDisclaimer.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "disclaimerText", "Ln0/i1;", "", "showDialog", "alternateButton", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ln0/i1;ZLandroidx/compose/runtime/a;II)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hl2.f */
/* loaded from: classes2.dex */
public final class C32368f {

    /* compiled from: CenterPriceDisclaimer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hl2.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f121737d;

        /* renamed from: e */
        public final /* synthetic */ boolean f121738e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f121739f;

        public a(String str, boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f121737d = str;
            this.f121738e = z14;
            this.f121739f = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m95826h(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m95827g(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier.Companion companion;
            int i15;
            boolean z14;
            final InterfaceC53449i1<Boolean> interfaceC53449i1;
            float fM48517z5;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1603694120, i14, -1, "com.eg.shareduicomponents.pricedisclaimers.CenterPriceDisclaimer.<anonymous>.<anonymous> (CenterPriceDisclaimer.kt:41)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            String str = this.f121737d;
            boolean z15 = this.f121738e;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f121739f;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a2, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(701657260);
            if (str == null) {
                companion = companion2;
                i15 = 0;
            } else {
                EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, false, null, null, 0, 58, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                companion = companion2;
                i15 = 0;
                C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a2, i16), c18518c.m48144E5(interfaceC3048a2, i16), c18518c.m48144E5(interfaceC3048a2, i16), 0.0f, 8, null), "Disclaimer Sheet Text"), eGDSTypographyAttributes, AbstractC52077e.p.f208300b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.p.f208309k << 6), 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(701681960);
            if (z15) {
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c2.m48112A5(interfaceC3048a2, i17)), interfaceC3048a2, i15);
                z14 = z15;
                interfaceC53449i1 = interfaceC53449i12;
                C2809s0.m11172a(C1998d1.m7350m(companion, 0.0f, c18518c2.m48461s5(interfaceC3048a2, i17), 1, null), 0L, 0.0f, 0.0f, interfaceC3048a, 0, 14);
                interfaceC3048a2 = interfaceC3048a;
            } else {
                z14 = z15;
                interfaceC53449i1 = interfaceC53449i12;
            }
            interfaceC3048a2.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), AbstractC82436f.d.f340245d, C71330i.m223057b(z14 ? C9064R.string.close_dialog : C9450R.string.button_text_ok, interfaceC3048a2, i15), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            if (z14) {
                interfaceC3048a2.mo12271u(701710230);
                fM48517z5 = C18518c.f60317a.m48461s5(interfaceC3048a2, C18518c.f60318b);
            } else {
                interfaceC3048a2.mo12271u(701711062);
                fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7349l(companion, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b), fM48517z5), "Disclaimer Sheet Confirm Button");
            interfaceC3048a2.mo12271u(701718473);
            boolean zMo12268t = interfaceC3048a2.mo12268t(interfaceC53449i1);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hl2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32368f.a.m95826h(interfaceC53449i1);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 0, 8);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m95827g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m95822c(final java.lang.String r16, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r17, boolean r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hl2.C32368f.m95822c(java.lang.String, n0.i1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m95823d(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m95824e(String str, InterfaceC53449i1 interfaceC53449i1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m95822c(str, interfaceC53449i1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
