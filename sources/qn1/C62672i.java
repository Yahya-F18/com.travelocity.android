package qn1;

import a03.C0083j;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18461t0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import ge.EgdsHeading;
import ki.EGDSNumberInputField;
import ki.EGDSSpannableText;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.um0;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p320ii.OneKeyCheckoutBurnQuery;
import qq1.C62931l;
import rn1.C65733b;

/* compiled from: LoyaltyPartialBurn.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a_\u0010\u0017\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001au\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lii/b$h;", "data", "Lma/w0;", "", "checkoutSessionId", "Lqn1/l;", "loyaltyPartialBurnViewModel", "Lkotlin/Function1;", "", "", "partialBurnInputFocusState", "i", "(Lii/b$h;Lma/w0;Lqn1/l;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "isSwitchChecked", "Lki/f;", "titleToPresent", "descriptionToPresent", "La03/j;", "sharedUIMutationsViewModel", "Lmd0/u40;", "contextInput", "isTextBoxUntouched", "q", "(Ln0/i1;Lki/f;Ljava/lang/String;Lqn1/l;La03/j;Lmd0/u40;Ljava/lang/String;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lki/a;", "egdsInputField", "l", "(Lki/a;Ln0/i1;Ljava/lang/String;Lqn1/l;Lmd0/u40;Ljava/lang/String;La03/j;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;II)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qn1.i */
/* loaded from: classes18.dex */
public final class C62672i {

    /* compiled from: LoyaltyPartialBurn.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qn1.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn f249569d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f249570e;

        /* renamed from: f */
        public final /* synthetic */ EGDSSpannableText f249571f;

        /* renamed from: g */
        public final /* synthetic */ String f249572g;

        /* renamed from: h */
        public final /* synthetic */ C62675l f249573h;

        /* renamed from: i */
        public final /* synthetic */ C0083j f249574i;

        /* renamed from: j */
        public final /* synthetic */ ContextInput f249575j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC46506w0<String> f249576k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f249577l;

        /* renamed from: m */
        public final /* synthetic */ EGDSNumberInputField f249578m;

        /* renamed from: n */
        public final /* synthetic */ Function1<Boolean, Unit> f249579n;

        /* JADX WARN: Multi-variable type inference failed */
        public a(OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, InterfaceC53449i1<Boolean> interfaceC53449i1, EGDSSpannableText eGDSSpannableText, String str, C62675l c62675l, C0083j c0083j, ContextInput contextInput, AbstractC46506w0<String> abstractC46506w0, InterfaceC53449i1<Boolean> interfaceC53449i12, EGDSNumberInputField eGDSNumberInputField, Function1<? super Boolean, Unit> function1) {
            this.f249569d = oneKeyCheckoutBurn;
            this.f249570e = interfaceC53449i1;
            this.f249571f = eGDSSpannableText;
            this.f249572g = str;
            this.f249573h = c62675l;
            this.f249574i = c0083j;
            this.f249575j = contextInput;
            this.f249576k = abstractC46506w0;
            this.f249577l = interfaceC53449i12;
            this.f249578m = eGDSNumberInputField;
            this.f249579n = function1;
        }

        /* renamed from: a */
        public final void m195024a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-154614053, i14, -1, "com.eg.shareduicomponents.checkout.loyalty.partialburn.LoyaltyPartialBurn.<anonymous> (LoyaltyPartialBurn.kt:71)");
            }
            OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn = this.f249569d;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f249570e;
            EGDSSpannableText eGDSSpannableText = this.f249571f;
            String str = this.f249572g;
            C62675l c62675l = this.f249573h;
            C0083j c0083j = this.f249574i;
            ContextInput contextInput = this.f249575j;
            AbstractC46506w0<String> abstractC46506w0 = this.f249576k;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f249577l;
            EGDSNumberInputField eGDSNumberInputField = this.f249578m;
            Function1<Boolean, Unit> function1 = this.f249579n;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C62931l.m195906b(C3519q2.m15206a(companion, "LoyaltyBurnModuleHeading"), new EgdsHeading(oneKeyCheckoutBurn.getTitle(), null), null, um0.f202303j, 0, interfaceC3048a, 3078, 20);
            String str2 = str == null ? "" : str;
            String strM146515a = abstractC46506w0.m146515a();
            int i15 = C0083j.f360e;
            C62672i.m195019q(interfaceC53449i1, eGDSSpannableText, str2, c62675l, c0083j, contextInput, strM146515a, interfaceC53449i12, interfaceC3048a, (i15 << 12) | 12582918);
            C62672i.m195014l(eGDSNumberInputField, interfaceC53449i1, str == null ? "" : str, c62675l, contextInput, abstractC46506w0.m146515a(), c0083j, function1, interfaceC53449i12, interfaceC3048a, (i15 << 18) | 100663344, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m195024a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016a  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195011i(@org.jetbrains.annotations.NotNull final p320ii.OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn r25, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<java.lang.String> r26, @org.jetbrains.annotations.NotNull final qn1.C62675l r27, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qn1.C62672i.m195011i(ii.b$h, ma.w0, qn1.l, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m195012j(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m195013k(OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn oneKeyCheckoutBurn, AbstractC46506w0 abstractC46506w0, C62675l c62675l, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195011i(oneKeyCheckoutBurn, abstractC46506w0, c62675l, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f9  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195014l(final ki.EGDSNumberInputField r38, final kotlin.InterfaceC53449i1<java.lang.Boolean> r39, final java.lang.String r40, final qn1.C62675l r41, final md0.ContextInput r42, final java.lang.String r43, final a03.C0083j r44, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r45, final kotlin.InterfaceC53449i1<java.lang.Boolean> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qn1.C62672i.m195014l(ki.a, n0.i1, java.lang.String, qn1.l, md0.u40, java.lang.String, a03.j, kotlin.jvm.functions.Function1, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m195015m(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m195016n(InterfaceC53449i1 interfaceC53449i1, Function1 function1, C62675l c62675l, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, double d14, double d15, InterfaceC53449i1 interfaceC53449i14, C0083j c0083j, ContextInput contextInput, String str, InterfaceC3114f0 focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        if (focusState.mo12973b()) {
            interfaceC53449i1.setValue(Boolean.FALSE);
        }
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            function1.invoke(Boolean.valueOf(focusState.mo12973b()));
            c62675l.m195031v3(focusState.mo12973b(), interfaceC53449i12, interfaceC53449i13);
            c62675l.m195030u3(focusState.mo12973b(), d14, d15, interfaceC53449i14, interfaceC53449i12);
            if (!((Boolean) interfaceC53449i14.getValue()).booleanValue() && !focusState.mo12973b()) {
                c62675l.m195033x3(c0083j, contextInput, str, (String) interfaceC53449i12.getValue(), C53513x2.m167685f(Boolean.TRUE, null, 2, null));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m195017o(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m195018p(EGDSNumberInputField eGDSNumberInputField, InterfaceC53449i1 interfaceC53449i1, String str, C62675l c62675l, ContextInput contextInput, String str2, C0083j c0083j, Function1 function1, InterfaceC53449i1 interfaceC53449i12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195014l(eGDSNumberInputField, interfaceC53449i1, str, c62675l, contextInput, str2, c0083j, function1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m195019q(final InterfaceC53449i1<Boolean> interfaceC53449i1, final EGDSSpannableText eGDSSpannableText, final String str, final C62675l c62675l, final C0083j c0083j, final ContextInput contextInput, final String str2, final InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str3;
        InterfaceC53449i1<Boolean> interfaceC53449i13;
        int i16;
        C2038p1 c2038p1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1738154189);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(eGDSSpannableText) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c62675l) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(c0083j) : interfaceC3048aMo12172C.mo12203Q(c0083j) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(contextInput) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            str3 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            str3 = str2;
        }
        if ((12582912 & i14) == 0) {
            interfaceC53449i13 = interfaceC53449i12;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i13) ? 8388608 : 4194304;
        } else {
            interfaceC53449i13 = interfaceC53449i12;
        }
        if ((i15 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1738154189, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.partialburn.PartialBurnToggleSection (LoyaltyPartialBurn.kt:112)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p12 = C2038p1.f10238a;
            Modifier modifierM7352o2 = C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p12, companion, 0.18f, false, 2, null), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 11, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1570556253);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(c62675l) | ((57344 & i15) == 16384 || ((i15 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(c0083j))) | interfaceC3048aMo12172C.mo12203Q(contextInput) | ((3670016 & i15) == 1048576) | ((29360128 & i15) == 8388608);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                i16 = i15;
                final String str4 = str3;
                final InterfaceC53449i1<Boolean> interfaceC53449i14 = interfaceC53449i13;
                Function1 function1 = new Function1() { // from class: qn1.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62672i.m195020r(interfaceC53449i1, c62675l, c0083j, contextInput, str4, interfaceC53449i14, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O = function1;
            } else {
                i16 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18461t0.m46410a("", (Function1) objMo12199O, null, interfaceC53449i1.getValue().booleanValue(), null, false, null, interfaceC3048aMo12172C, 6, 116);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(1781057160);
            if (eGDSSpannableText == null) {
                c2038p1 = c2038p12;
            } else {
                c2038p1 = c2038p12;
                Modifier modifierMo7513c = c2038p1.mo7513c(InterfaceC2035o1.m7538e(c2038p12, companion, 0.82f, false, 2, null), companion2.m12806i());
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7513c);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                C9098x.m35887w(C65733b.m206038c(eGDSSpannableText), null, C2008g.a.f10122a.m7437a(), null, null, null, null, interfaceC3048aMo12172C, 384, 122);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC3070c.c cVarM12809l = companion2.m12809l();
            Modifier modifierM7352o3 = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048aMo12172C, 48);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o3);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            C2038p1 c2038p13 = c2038p1;
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p13, companion, 0.18f, false, 2, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1781073856);
            if (!interfaceC53449i1.getValue().booleanValue()) {
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p13, companion, 0.82f, false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a5 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
                Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a5);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7539a3, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
                if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                    interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                    interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                }
                C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
                C18465v0.m46468a(str, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (AbstractC52073a.b.f208126f << 3), 60);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qn1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62672i.m195021s(interfaceC53449i1, eGDSSpannableText, str, c62675l, c0083j, contextInput, str2, interfaceC53449i12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m195020r(InterfaceC53449i1 interfaceC53449i1, C62675l c62675l, C0083j c0083j, ContextInput contextInput, String str, InterfaceC53449i1 interfaceC53449i12, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            Boolean bool = Boolean.TRUE;
            interfaceC53449i12.setValue(bool);
            c62675l.m195033x3(c0083j, contextInput, str, null, C53513x2.m167685f(bool, null, 2, null));
        } else {
            c62675l.m195033x3(c0083j, contextInput, str, "0.0", C53513x2.m167685f(Boolean.FALSE, null, 2, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m195021s(InterfaceC53449i1 interfaceC53449i1, EGDSSpannableText eGDSSpannableText, String str, C62675l c62675l, C0083j c0083j, ContextInput contextInput, String str2, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195019q(interfaceC53449i1, eGDSSpannableText, str, c62675l, c0083j, contextInput, str2, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
