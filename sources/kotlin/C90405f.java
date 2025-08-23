package kotlin;

import androidx.compose.animation.C1817i;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2790p;
import androidx.compose.material.C2801r1;
import androidx.compose.material.C2808s;
import androidx.compose.material.InterfaceC2785o;
import androidx.compose.material.InterfaceC2795q;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18521f;
import com.expediagroup.egds.tokens.C18525j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21573d;
import kf3.C40413b;
import kf3.EnumC40412a;
import kotlin.AbstractC7402n;
import kotlin.C53512x1;
import kotlin.FontWeight;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57259a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import p002a0.InterfaceC0016l;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42774w;
import p607t1.C71326e;
import p607t1.C71327f;
import p658v0.C76975c;
import xb3.AbstractC82436f;
import xb3.EGDSButtonDimens;
import xb3.EGDSButtonIconDimens;
import xb3.EGDSButtonLabelDimens;
import xb3.EGDSButtonSpacing;
import xb3.EGDSButtonSpacingDimens;

/* compiled from: EGDSLocalAdTransparencyButton.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\u001ac\u0010\u0010\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aa\u0010\u0012\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0011\u001ae\u0010\u0017\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010!\u001a\u00020\u0001*\u00020\u001e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0015\u001a\u00020\u0013H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0019H\u0003¢\u0006\u0004\b(\u0010)\u001a%\u0010-\u001a\u00020\u0003*\u00020\u00032\u0006\u0010*\u001a\u00020\t2\b\b\u0002\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "Lxb3/f;", "iconType", "", PillElement.JSON_PROPERTY_LABEL, "", "isEnabled", "isActive", "La0/l;", "interactionSource", "Lkf3/a;", "size", "n", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lxb3/f;Ljava/lang/String;ZZLa0/l;Lkf3/a;Landroidx/compose/runtime/a;II)V", "l", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "labelColor", OTUXParamsKeys.OT_UX_ICON_COLOR, "j", "(Ljava/lang/String;Lxb3/f;JJJZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;La0/l;Lkf3/a;Landroidx/compose/runtime/a;I)V", "Lxb3/e;", "iconDimens", "tint", PhoneLaunchActivity.TAG, "(Lxb3/e;Lxb3/f;JLandroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/o1;", "Lxb3/g;", "labelDimens", "h", "(Landroidx/compose/foundation/layout/o1;Ljava/lang/String;Lxb3/g;JLandroidx/compose/runtime/a;I)V", "Lxb3/d;", "dimens", "Landroidx/compose/foundation/layout/f1;", "r", "(Lxb3/d;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "s", "(Lxb3/f;Lxb3/e;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "enabled", "", "disabledOpacity", "t", "(Landroidx/compose/ui/Modifier;ZFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "sponsored-content_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ff3.f, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C90405f {

    /* compiled from: EGDSLocalAdTransparencyButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ff3.f$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC82436f f99341d;

        /* renamed from: e */
        public final /* synthetic */ EGDSButtonDimens f99342e;

        /* renamed from: f */
        public final /* synthetic */ long f99343f;

        /* renamed from: g */
        public final /* synthetic */ String f99344g;

        /* renamed from: h */
        public final /* synthetic */ long f99345h;

        public a(AbstractC82436f abstractC82436f, EGDSButtonDimens eGDSButtonDimens, long j14, String str, long j15) {
            this.f99341d = abstractC82436f;
            this.f99342e = eGDSButtonDimens;
            this.f99343f = j14;
            this.f99344g = str;
            this.f99345h = j15;
        }

        /* renamed from: a */
        public final void m80428a(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(Button) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1023890312, i15, -1, "com.expediagroup.egds.components.sponsored_content.composables.ButtonWithIconAndLabel.<anonymous> (EGDSLocalAdTransparencyButton.kt:153)");
            }
            interfaceC3048a.mo12271u(-66114538);
            if (this.f99341d instanceof AbstractC82436f.Leading) {
                C90405f.m80413f(this.f99342e.getIconDimens(), this.f99341d, this.f99343f, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C90405f.m80415h(Button, this.f99344g, this.f99342e.getLabelDimens(), this.f99345h, interfaceC3048a, i15 & 14);
            if (this.f99341d instanceof AbstractC82436f.Trailing) {
                C90405f.m80413f(this.f99342e.getIconDimens(), this.f99341d, this.f99343f, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m80428a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m80413f(final EGDSButtonIconDimens eGDSButtonIconDimens, final AbstractC82436f abstractC82436f, long j14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final long j15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-182910213);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSButtonIconDimens) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC82436f) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            j15 = j14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-182910213, i15, -1, "com.expediagroup.egds.components.sponsored_content.composables.ButtonIcon (EGDSLocalAdTransparencyButton.kt:164)");
            }
            Integer drawable = abstractC82436f.getDrawable();
            if (drawable == null) {
                j15 = j14;
            } else {
                int iIntValue = drawable.intValue();
                String contentDescription = abstractC82436f.getContentDescription();
                if (contentDescription == null) {
                    contentDescription = "";
                }
                int i16 = (i15 >> 3) & 14;
                int i17 = i15 << 3;
                C2801r1.m11139a(C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0), contentDescription, C3519q2.m15206a(C2043r1.m7587v(C1998d1.m7347j(Modifier.INSTANCE, m80426s(abstractC82436f, eGDSButtonIconDimens, interfaceC3048aMo12172C, i16 | (i17 & 112))), C71327f.m223050a(eGDSButtonIconDimens.getIconSize(), interfaceC3048aMo12172C, 0)), "buttonIcon"), j14, interfaceC3048aMo12172C, i17 & 7168, 0);
                j15 = j14;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ff3.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90405f.m80414g(eGDSButtonIconDimens, abstractC82436f, j15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m80414g(EGDSButtonIconDimens eGDSButtonIconDimens, AbstractC82436f abstractC82436f, long j14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80413f(eGDSButtonIconDimens, abstractC82436f, j14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m80415h(final InterfaceC2035o1 interfaceC2035o1, final String str, final EGDSButtonLabelDimens eGDSButtonLabelDimens, final long j14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1436931094);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2035o1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSButtonLabelDimens) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1436931094, i15, -1, "com.expediagroup.egds.components.sponsored_content.composables.ButtonLabel (EGDSLocalAdTransparencyButton.kt:184)");
            }
            if (eGDSButtonLabelDimens == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                long jM178521b = C57259a.m178521b(eGDSButtonLabelDimens.getFontSize(), interfaceC3048aMo12172C, 0);
                long jM178521b2 = C57259a.m178521b(eGDSButtonLabelDimens.getLineHeight(), interfaceC3048aMo12172C, 0);
                AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
                int iM99525a = C33519j.INSTANCE.m99525a();
                long jM134876f = C42774w.m134876f(0);
                int iM99604b = C33529t.INSTANCE.m99604b();
                FontWeight fontWeightM48529b = C18521f.f60322a.m48529b(interfaceC3048aMo12172C, C18521f.f60323b);
                Modifier modifierMo7511a = interfaceC2035o1.mo7511a(C3519q2.m15206a(Modifier.INSTANCE, "buttonLabel"), 1.0f, false);
                C33519j c33519jM99518h = C33519j.m99518h(iM99525a);
                int i16 = i15 >> 3;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, modifierMo7511a, j14, jM178521b, null, fontWeightM48529b, abstractC7402nM63398a, jM134876f, null, c33519jM99518h, jM178521b2, iM99604b, false, 2, 0, null, null, interfaceC3048a2, (i16 & 14) | 12582912 | (i16 & 896), 3120, 119056);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ff3.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90405f.m80416i(interfaceC2035o1, str, eGDSButtonLabelDimens, j14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m80416i(InterfaceC2035o1 interfaceC2035o1, String str, EGDSButtonLabelDimens eGDSButtonLabelDimens, long j14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80415h(interfaceC2035o1, str, eGDSButtonLabelDimens, j14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m80417j(final String str, final AbstractC82436f abstractC82436f, final long j14, final long j15, final long j16, final boolean z14, final Function0<Unit> function0, final Modifier modifier, final InterfaceC0016l interfaceC0016l, final EnumC40412a enumC40412a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        C42759h c42759hM134760k;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(308409240);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC82436f) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j16) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC0016l) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC40412a) ? 536870912 : 268435456;
        }
        if ((306783379 & i15) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(308409240, i15, -1, "com.expediagroup.egds.components.sponsored_content.composables.ButtonWithIconAndLabel (EGDSLocalAdTransparencyButton.kt:124)");
            }
            EGDSButtonDimens eGDSButtonDimensM121392a = C40413b.m121392a(enumC40412a);
            float fM223050a = C71327f.m223050a(eGDSButtonDimensM121392a.getHeight(), interfaceC3048aMo12172C, 0);
            Integer width = eGDSButtonDimensM121392a.getWidth();
            interfaceC3048aMo12172C.mo12271u(-629178972);
            C42759h c42759hM134760k2 = width == null ? null : C42759h.m134760k(C71327f.m223050a(width.intValue(), interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12262r();
            float fM134769v = c42759hM134760k2 != null ? c42759hM134760k2.m134769v() : C42759h.INSTANCE.m134772c();
            Integer cornerRadius = eGDSButtonDimensM121392a.getCornerRadius();
            int i17 = i15;
            interfaceC3048aMo12172C.mo12271u(-629175868);
            C42759h c42759hM134760k3 = cornerRadius == null ? null : C42759h.m134760k(C71327f.m223050a(cornerRadius.intValue(), interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-629176486);
            float fM48242R = c42759hM134760k3 == null ? C18518c.f60317a.m48242R(interfaceC3048aMo12172C, C18518c.f60318b) : c42759hM134760k3.m134769v();
            interfaceC3048aMo12172C.mo12262r();
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(fM48242R);
            Integer elevation = eGDSButtonDimensM121392a.getElevation();
            interfaceC3048aMo12172C.mo12271u(-629170716);
            if (elevation == null) {
                c42759hM134760k = null;
                i16 = 0;
            } else {
                i16 = 0;
                c42759hM134760k = C42759h.m134760k(C71327f.m223050a(elevation.intValue(), interfaceC3048aMo12172C, 0));
            }
            interfaceC3048aMo12172C.mo12262r();
            float fM134769v2 = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.m134762p(i16);
            InterfaceC2006f1 interfaceC2006f1M80425r = m80425r(eGDSButtonDimensM121392a, interfaceC3048aMo12172C, i16);
            C2790p c2790p = C2790p.f15262a;
            int i18 = (i17 >> 6) & WebSocketProtocol.PAYLOAD_SHORT;
            int i19 = C2790p.f15273l;
            InterfaceC2785o interfaceC2785oM11100h = c2790p.m11100h(j14, j15, 0L, interfaceC3048aMo12172C, i18 | (i19 << 9), 4);
            InterfaceC2795q interfaceC2795qM11094b = c2790p.m11094b(fM134769v2, fM134769v2, 0.0f, 0.0f, 0.0f, interfaceC3048aMo12172C, i19 << 15, 28);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2808s.m11167a(function0, C3519q2.m15206a(C1817i.m6414b(m80427t(C2043r1.m7566a(modifier, fM134769v, fM223050a), z14, C18525j.f60330a.m48594b(interfaceC3048aMo12172C, C18525j.f60331b), interfaceC3048aMo12172C, (i17 >> 12) & 112, 0), null, null, 3, null), "EGDSTeamButtonCustomExtraSmallWithIcon"), z14, interfaceC0016l, interfaceC2795qM11094b, roundedCornerShapeM8720d, null, interfaceC2785oM11100h, interfaceC2006f1M80425r, C76975c.m241308e(1023890312, true, new a(abstractC82436f, eGDSButtonDimensM121392a, j16, str, j15), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i17 >> 18) & 14) | 806879232 | ((i17 >> 9) & 896) | ((i17 >> 15) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ff3.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90405f.m80418k(str, abstractC82436f, j14, j15, j16, z14, function0, modifier, interfaceC0016l, enumC40412a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m80418k(String str, AbstractC82436f abstractC82436f, long j14, long j15, long j16, boolean z14, Function0 function0, Modifier modifier, InterfaceC0016l interfaceC0016l, EnumC40412a enumC40412a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80417j(str, abstractC82436f, j14, j15, j16, z14, function0, modifier, interfaceC0016l, enumC40412a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0115  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m80419l(final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.p019ui.Modifier r27, xb3.AbstractC82436f r28, java.lang.String r29, boolean r30, boolean r31, p002a0.InterfaceC0016l r32, final kf3.EnumC40412a r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90405f.m80419l(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, xb3.f, java.lang.String, boolean, boolean, a0.l, kf3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m80420m(Function0 function0, Modifier modifier, AbstractC82436f abstractC82436f, String str, boolean z14, boolean z15, InterfaceC0016l interfaceC0016l, EnumC40412a enumC40412a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m80419l(function0, modifier, abstractC82436f, str, z14, z15, interfaceC0016l, enumC40412a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011c  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m80421n(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.p019ui.Modifier r22, xb3.AbstractC82436f r23, java.lang.String r24, boolean r25, boolean r26, p002a0.InterfaceC0016l r27, kf3.EnumC40412a r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90405f.m80421n(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, xb3.f, java.lang.String, boolean, boolean, a0.l, kf3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m80422o(Function0 function0, Modifier modifier, AbstractC82436f abstractC82436f, String str, boolean z14, boolean z15, InterfaceC0016l interfaceC0016l, EnumC40412a enumC40412a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m80421n(function0, modifier, abstractC82436f, str, z14, z15, interfaceC0016l, enumC40412a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final InterfaceC2006f1 m80425r(EGDSButtonDimens eGDSButtonDimens, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(990453035);
        if (C3049b.m12463J()) {
            C3049b.m12472S(990453035, i14, -1, "com.expediagroup.egds.components.sponsored_content.composables.contentPadding (EGDSLocalAdTransparencyButton.kt:205)");
        }
        EGDSButtonSpacing spacing = eGDSButtonDimens.getSpacing();
        InterfaceC2006f1 interfaceC2006f1M7338a = null;
        EGDSButtonSpacingDimens innerSpacing = spacing != null ? spacing.getInnerSpacing() : null;
        if (innerSpacing != null) {
            float fM223050a = C71327f.m223050a(innerSpacing.getHorizontal(), interfaceC3048a, 0);
            float fM223050a2 = C71327f.m223050a(innerSpacing.getVertical(), interfaceC3048a, 0);
            interfaceC2006f1M7338a = C1998d1.m7341d(fM223050a, fM223050a2, fM223050a, fM223050a2);
        }
        if (interfaceC2006f1M7338a == null) {
            interfaceC2006f1M7338a = C1998d1.m7338a(C42759h.m134762p(0));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    /* renamed from: s */
    public static final InterfaceC2006f1 m80426s(AbstractC82436f abstractC82436f, EGDSButtonIconDimens eGDSButtonIconDimens, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-771570084);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-771570084, i14, -1, "com.expediagroup.egds.components.sponsored_content.composables.iconPadding (EGDSLocalAdTransparencyButton.kt:220)");
        }
        Integer iconSpacing = eGDSButtonIconDimens.getIconSpacing();
        C42759h c42759hM134760k = iconSpacing == null ? null : C42759h.m134760k(C71327f.m223050a(iconSpacing.intValue(), interfaceC3048a, 0));
        float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.m134762p(0);
        InterfaceC2006f1 interfaceC2006f1M7342e = abstractC82436f instanceof AbstractC82436f.Trailing ? C1998d1.m7342e(fM134769v, 0.0f, 0.0f, 0.0f, 14, null) : abstractC82436f instanceof AbstractC82436f.Leading ? C1998d1.m7342e(0.0f, 0.0f, fM134769v, 0.0f, 11, null) : C1998d1.m7338a(C42759h.m134762p(0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7342e;
    }

    /* renamed from: t */
    public static final Modifier m80427t(Modifier modifier, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1163512743);
        if ((i15 & 2) != 0) {
            f14 = C18525j.f60330a.m48601i(interfaceC3048a, C18525j.f60331b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1163512743, i14, -1, "com.expediagroup.egds.components.sponsored_content.composables.resolveAlpha (EGDSLocalAdTransparencyButton.kt:231)");
        }
        if (!z14) {
            modifier = C3073a.m12816a(modifier, f14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }
}
