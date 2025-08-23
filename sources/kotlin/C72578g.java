package kotlin;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.AbstractC54976y;
import nd3.EnumC54970s;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import qd3.AbstractC62273b;

/* compiled from: CustomSearchformToolbar.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0084\u0001\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b2\u0019\b\u0002\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b2\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0084\u0001\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00062\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b2\u0019\b\u0002\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b2\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0010\u001ap\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b2\u0019\b\u0002\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b2\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001c\u0010\u001b\"\"\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lnd3/y;", "type", "Ll2/h;", "contentAboveViewHeadingHeight", "Lqd3/b;", "paddingAboveViewHeading", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "", "Lkotlin/ExtensionFunctionType;", "navigationContent", "mainContent", "actionsContent", "d", "(Landroidx/compose/ui/Modifier;Lnd3/y;FLqd3/b;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "toolbarPadding", PhoneLaunchActivity.TAG, "g", "(Lnd3/y;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "toolbarType", "Landroidx/compose/ui/graphics/Color;", "m", "(Lnd3/y;Landroidx/compose/runtime/a;I)J", "", "l", "(Lnd3/y;Landroidx/compose/runtime/a;I)Z", "k", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "j", "()Ln0/u1;", "LocalEGDSToolBarSheetColor", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: th2.g */
/* loaded from: classes19.dex */
public final class C72578g {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<Color> f293087a = C53482q.m167588d(null, b.f293092d, 1, null);

    /* compiled from: CustomSearchformToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: th2.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC54976y f293088d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f293089e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f293090f;

        /* renamed from: g */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f293091g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC54976y abstractC54976y, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function33) {
            this.f293088d = abstractC54976y;
            this.f293089e = function3;
            this.f293090f = function32;
            this.f293091g = function33;
        }

        /* renamed from: a */
        public final void m228680a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2095787056, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.CustomToolbarContainer.<anonymous>.<anonymous> (CustomSearchformToolbar.kt:120)");
            }
            C72574c.m228663b(C71327f.m223050a(this.f293088d.getMarginType().getCom.expediagroup.ui.platform.mojo.protocol.model.SpacingElement.JSON_PROPERTY_MARGIN java.lang.String(), interfaceC3048a, 0), this.f293089e, this.f293090f, this.f293091g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m228680a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CustomSearchformToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: th2.g$b */
    public static final class b implements Function0<Color> {

        /* renamed from: d */
        public static final b f293092d = new b();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Color invoke() {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0118  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m228670d(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final nd3.AbstractC54976y r18, float r19, qd3.AbstractC62273b r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C72578g.m228670d(androidx.compose.ui.Modifier, nd3.y, float, qd3.b, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m228671e(Modifier modifier, AbstractC54976y abstractC54976y, float f14, AbstractC62273b abstractC62273b, Function3 function3, Function3 function32, Function3 function33, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m228670d(modifier, abstractC54976y, f14, abstractC62273b, function3, function32, function33, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m228672f(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final nd3.AbstractC54976y r17, float r18, qd3.AbstractC62273b r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C72578g.m228672f(androidx.compose.ui.Modifier, nd3.y, float, qd3.b, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m228673g(final nd3.AbstractC54976y r19, androidx.compose.p019ui.Modifier r20, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C72578g.m228673g(nd3.y, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m228674h(AbstractC54976y abstractC54976y, Modifier modifier, Function3 function3, Function3 function32, Function3 function33, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m228673g(abstractC54976y, modifier, function3, function32, function33, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m228675i(Modifier modifier, AbstractC54976y abstractC54976y, float f14, AbstractC62273b abstractC62273b, Function3 function3, Function3 function32, Function3 function33, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m228672f(modifier, abstractC54976y, f14, abstractC62273b, function3, function32, function33, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: j */
    public static final AbstractC53500u1<Color> m228676j() {
        return f293087a;
    }

    /* renamed from: k */
    public static final boolean m228677k(@NotNull AbstractC54976y toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(-1127462072);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1127462072, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.isNonOverlayToolBar (CustomSearchformToolbar.kt:153)");
        }
        boolean z14 = !(toolbarType instanceof AbstractC54976y.d);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: l */
    public static final boolean m228678l(@NotNull AbstractC54976y toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(1034218697);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1034218697, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.isTransparentToolBar (CustomSearchformToolbar.kt:145)");
        }
        boolean z14 = (toolbarType instanceof AbstractC54976y.c) || (toolbarType instanceof AbstractC54976y.d);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: m */
    public static final long m228679m(@NotNull AbstractC54976y toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        long jM47149Po;
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(252333781);
        if (C3049b.m12463J()) {
            C3049b.m12472S(252333781, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.toolbarBackgroundColor (CustomSearchformToolbar.kt:132)");
        }
        if (m228678l(toolbarType, interfaceC3048a, (i14 & 14) | AbstractC54976y.f217504c)) {
            interfaceC3048a.mo12271u(282542996);
            interfaceC3048a.mo12262r();
            jM47149Po = Color.INSTANCE.m13137g();
        } else {
            Color colorM13116j = null;
            if (toolbarType.getElevationType() == EnumC54970s.f217470e) {
                interfaceC3048a.mo12271u(169001330);
                Color color = (Color) interfaceC3048a.mo12231e(f293087a);
                interfaceC3048a.mo12271u(282546683);
                if (color == null) {
                    EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
                    if (eGDSColorTheme != null) {
                        colorM13116j = Color.m13116j(eGDSColorTheme.getSurface());
                    }
                } else {
                    colorM13116j = color;
                }
                interfaceC3048a.mo12262r();
                jM47149Po = colorM13116j == null ? C18516a.f60310a.m47175Qo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(169183610);
                Color color2 = (Color) interfaceC3048a.mo12231e(f293087a);
                interfaceC3048a.mo12271u(282552571);
                if (color2 == null) {
                    EGDSColorTheme eGDSColorTheme2 = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
                    if (eGDSColorTheme2 != null) {
                        colorM13116j = Color.m13116j(eGDSColorTheme2.getSurface());
                    }
                } else {
                    colorM13116j = color2;
                }
                interfaceC3048a.mo12262r();
                jM47149Po = colorM13116j == null ? C18516a.f60310a.m47149Po(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47149Po;
    }
}
