package kotlin;

import androidx.compose.animation.C1817i;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2797q1;
import androidx.compose.material.C2801r1;
import androidx.compose.material.C2811s2;
import androidx.compose.material.RippleConfiguration;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3190k0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import io.ably.lib.transport.Defaults;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p658v0.C76975c;

/* compiled from: RoundImageView.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aG\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aG\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aX\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\t0\u0011H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010!\u001a\u00020\u0000*\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0006H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010&\u001a\u0004\u0018\u00010\u001d2\u0006\u0010#\u001a\u00020\u0006H\u0003¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020\u0006H\u0007¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010-\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0007¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/b1;", "bitmap", "", "contentDescription", "", "enableBorder", "Lkotlin/Function0;", "", "onClick", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/b1;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lh1/c;", PlaceTypes.PAINTER, "h", "(Landroidx/compose/ui/Modifier;Lh1/c;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", OTUXParamsKeys.OT_UX_ICON_COLOR, "iconView", "i", "(Landroidx/compose/ui/Modifier;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "Landroidx/compose/material/q2;", "t", "(JLandroidx/compose/runtime/a;I)Landroidx/compose/material/q2;", "Landroidx/compose/foundation/j;", "border", "Landroidx/compose/ui/graphics/f2;", "shape", "s", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/j;Landroidx/compose/ui/graphics/f2;)Landroidx/compose/ui/Modifier;", "pressed", "q", "(ZLandroidx/compose/runtime/a;I)J", "r", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "Landroidx/compose/ui/graphics/j0;", Defaults.ABLY_VERSION_PARAM, "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/j0;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "inverse", "u", "(ZZLandroidx/compose/runtime/a;I)J", "eg-share-sheet_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c12.k */
/* loaded from: classes19.dex */
public final class C7367k {

    /* compiled from: RoundImageView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c12.k$a */
    public static final class a implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f38182d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3155b1 f38183e;

        /* renamed from: f */
        public final /* synthetic */ String f38184f;

        public a(Modifier modifier, InterfaceC3155b1 interfaceC3155b1, String str) {
            this.f38182d = modifier;
            this.f38183e = interfaceC3155b1;
            this.f38184f = str;
        }

        /* renamed from: a */
        public final void m31026a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12274v(z14) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1729698626, i15, -1, "com.eg.shareduicomponents.egsharesheet.ui.RoundImageView.<anonymous> (RoundImageView.kt:55)");
            }
            ImageKt.m6660b(this.f38183e, this.f38184f, C2043r1.m7571f(this.f38182d, 0.0f, 1, null), null, null, 0.0f, C7367k.m31025v(z14, interfaceC3048a, i15 & 14), 0, interfaceC3048a, 0, 184);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m31026a(bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RoundImageView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c12.k$b */
    public static final class b implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC31158c f38185d;

        /* renamed from: e */
        public final /* synthetic */ String f38186e;

        public b(AbstractC31158c abstractC31158c, String str) {
            this.f38185d = abstractC31158c;
            this.f38186e = str;
        }

        /* renamed from: a */
        public final void m31027a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12274v(z14) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1844402301, i14, -1, "com.eg.shareduicomponents.egsharesheet.ui.RoundImageView.<anonymous> (RoundImageView.kt:83)");
            }
            C2801r1.m11139a(this.f38185d, this.f38186e, C1998d1.m7348k(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), C7367k.m31024u(z14, false, interfaceC3048a, (i14 & 14) | 48), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m31027a(bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RoundImageView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c12.k$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f38187d;

        /* renamed from: e */
        public final /* synthetic */ BorderStroke f38188e;

        /* renamed from: f */
        public final /* synthetic */ RoundedCornerShape f38189f;

        /* renamed from: g */
        public final /* synthetic */ long f38190g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f38191h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0016l f38192i;

        /* renamed from: j */
        public final /* synthetic */ Function3<Boolean, InterfaceC3048a, Integer, Unit> f38193j;

        /* renamed from: k */
        public final /* synthetic */ boolean f38194k;

        /* compiled from: RoundImageView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: c12.k$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<Boolean, InterfaceC3048a, Integer, Unit> f38195d;

            /* renamed from: e */
            public final /* synthetic */ boolean f38196e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z14) {
                this.f38195d = function3;
                this.f38196e = z14;
            }

            /* renamed from: a */
            public final void m31029a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(500347401, i14, -1, "com.eg.shareduicomponents.egsharesheet.ui.RoundImageView.<anonymous>.<anonymous> (RoundImageView.kt:132)");
                }
                this.f38195d.invoke(Boolean.valueOf(this.f38196e), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m31029a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(Modifier modifier, BorderStroke borderStroke, RoundedCornerShape roundedCornerShape, long j14, Function0<Unit> function0, InterfaceC0016l interfaceC0016l, Function3<? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z14) {
            this.f38187d = modifier;
            this.f38188e = borderStroke;
            this.f38189f = roundedCornerShape;
            this.f38190g = j14;
            this.f38191h = function0;
            this.f38192i = interfaceC0016l;
            this.f38193j = function3;
            this.f38194k = z14;
        }

        /* renamed from: a */
        public final void m31028a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(835660141, i14, -1, "com.eg.shareduicomponents.egsharesheet.ui.RoundImageView.<anonymous> (RoundImageView.kt:117)");
            }
            Modifier modifier = this.f38187d;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2797q1.m11118a(this.f38191h, C3519q2.m15206a(C1817i.m6414b(C3080h.m12843a(C1882e.m6777c(C7367k.m31022s(C2043r1.m7589x(modifier, c18518c.m48444q4(interfaceC3048a, i15), c18518c.m48444q4(interfaceC3048a, i15)), this.f38188e, this.f38189f), this.f38190g, this.f38189f), this.f38189f), null, null, 3, null), "iconButton"), false, this.f38192i, C76975c.m241308e(500347401, true, new a(this.f38193j, this.f38194k), interfaceC3048a, 54), interfaceC3048a, 27648, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m31028a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31010g(androidx.compose.p019ui.Modifier r14, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.graphics.InterfaceC3155b1 r15, final java.lang.String r16, java.lang.Boolean r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C7367k.m31010g(androidx.compose.ui.Modifier, androidx.compose.ui.graphics.b1, java.lang.String, java.lang.Boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31011h(androidx.compose.p019ui.Modifier r14, @org.jetbrains.annotations.NotNull final p275h1.AbstractC31158c r15, final java.lang.String r16, java.lang.Boolean r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C7367k.m31011h(androidx.compose.ui.Modifier, h1.c, java.lang.String, java.lang.Boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31012i(androidx.compose.p019ui.Modifier r21, java.lang.Boolean r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, final kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C7367k.m31012i(androidx.compose.ui.Modifier, java.lang.Boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m31013j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m31014k(Modifier modifier, InterfaceC3155b1 interfaceC3155b1, String str, Boolean bool, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31010g(modifier, interfaceC3155b1, str, bool, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m31015l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m31016m(Modifier modifier, AbstractC31158c abstractC31158c, String str, Boolean bool, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31011h(modifier, abstractC31158c, str, bool, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m31017n() {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m31018o(Modifier modifier, Boolean bool, Function0 function0, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31012i(modifier, bool, function0, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final long m31020q(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47387Z2;
        interfaceC3048a.mo12271u(1654543218);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1654543218, i14, -1, "com.eg.shareduicomponents.egsharesheet.ui.backgroundColor (RoundImageView.kt:148)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(1505671443);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondaryContainer()) : null;
            jM47387Z2 = colorM13116j == null ? C18516a.f60310a.m47283V2(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1505780625);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceLowElevation()) : null;
            jM47387Z2 = colorM13116j == null ? C18516a.f60310a.m47387Z2(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47387Z2;
    }

    /* renamed from: r */
    public static final BorderStroke m31021r(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        long jM47414a3;
        interfaceC3048a.mo12271u(-1059328224);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1059328224, i14, -1, "com.eg.shareduicomponents.egsharesheet.ui.border (RoundImageView.kt:160)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-1923299910);
            jM47414a3 = C18516a.f60310a.m47309W2(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1923298213);
            jM47414a3 = C18516a.f60310a.m47414a3(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        float fM48344e0 = C18518c.f60317a.m48344e0(interfaceC3048a, C18518c.f60318b);
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            jM47414a3 = eGDSColorTheme.getOutline();
        }
        BorderStroke borderStrokeM7183a = C1962k.m7183a(fM48344e0, jM47414a3);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return borderStrokeM7183a;
    }

    /* renamed from: s */
    public static final Modifier m31022s(Modifier modifier, BorderStroke borderStroke, InterfaceC3172f2 interfaceC3172f2) {
        Modifier modifierM6643e;
        return (borderStroke == null || (modifierM6643e = BorderKt.m6643e(modifier, borderStroke, interfaceC3172f2)) == null) ? modifier : modifierM6643e;
    }

    /* renamed from: t */
    public static final RippleConfiguration m31023t(long j14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-13329973);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-13329973, i14, -1, "com.eg.shareduicomponents.egsharesheet.ui.buttonRipple (RoundImageView.kt:139)");
        }
        RippleConfiguration rippleConfiguration = (RippleConfiguration) interfaceC3048a.mo12231e(C2811s2.m11177d());
        RippleConfiguration rippleConfiguration2 = new RippleConfiguration(j14, rippleConfiguration != null ? rippleConfiguration.getRippleAlpha() : null, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return rippleConfiguration2;
    }

    /* renamed from: u */
    public static final long m31024u(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long value;
        interfaceC3048a.mo12271u(747562081);
        if (C3049b.m12463J()) {
            C3049b.m12472S(747562081, i14, -1, "com.eg.shareduicomponents.egsharesheet.ui.iconColor (RoundImageView.kt:189)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(1308093323);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSecondaryContainer()) : null;
            if (colorM13116j != null) {
                value = colorM13116j.getValue();
            } else if (z15) {
                interfaceC3048a.mo12271u(319293541);
                value = C18516a.f60310a.m47521e3(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(319295774);
                value = C18516a.f60310a.m47335X2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1308284500);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            if (colorM13116j != null) {
                value = colorM13116j.getValue();
            } else if (z15) {
                interfaceC3048a.mo12271u(319299366);
                value = C18516a.f60310a.m47602h3(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(319301631);
                value = C18516a.f60310a.m47441b3(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return value;
    }

    @NotNull
    /* renamed from: v */
    public static final C3186j0 m31025v(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        C3186j0 c3186j0M13416a;
        interfaceC3048a.mo12271u(-1603439317);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1603439317, i14, -1, "com.eg.shareduicomponents.egsharesheet.ui.imageColor (RoundImageView.kt:171)");
        }
        if (z14) {
            C3186j0.Companion companion = C3186j0.INSTANCE;
            float[] fArrM13441b = C3190k0.m13441b(null, 1, null);
            C3190k0.m13444e(fArrM13441b, 1.0f, 1.0f, 1.0f, 0.8f);
            c3186j0M13416a = companion.m13416a(fArrM13441b);
        } else {
            C3186j0.Companion companion2 = C3186j0.INSTANCE;
            float[] fArrM13441b2 = C3190k0.m13441b(null, 1, null);
            C3190k0.m13444e(fArrM13441b2, 1.0f, 1.0f, 1.0f, 1.0f);
            c3186j0M13416a = companion2.m13416a(fArrM13441b2);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c3186j0M13416a;
    }
}
