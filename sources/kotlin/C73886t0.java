package kotlin;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2839y0;
import androidx.compose.material.C2844z0;
import androidx.compose.material.EnumC2708a1;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import ii2.C34639c0;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.ClickstreamAnalyticsData;
import ke.UITertiaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.j42;
import md0.lp0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import or1.C58274b;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.InterfaceC77038w;
import qq1.C62915c0;
import qq1.C62919e0;
import qr1.C62959d;
import qr1.C62963h;
import re.IconFragment;
import re.LoyaltyAnchoredCurrencySection;
import re.LoyaltyLobRewardsExplanation;
import re.LoyaltyStandardLink;
import re.LoyaltyUniversalPopUpButton;
import re.LoyaltyUniversalPopUpButtonElement;
import re.LoyaltyUniversalPopUpDialog;
import re.LoyaltyUniversalPopUpDialogSection;
import re.LoyaltyUniversalPopUpSectionContent;
import re.UiGraphicFragment;
import re.UiToolbarFragment;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wp1.C80145a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import za3.C87004d;
import za3.C87005e;
import za3.C87006f;
import za3.C87007g;
import za3.C87008h;

/* compiled from: LoyaltyUniversalPopUpDialog.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aG\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a9\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u000f\u0010\r\u001a9\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u0010\u0010\r\u001a9\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u0011\u0010\r\u001aI\u0010\u0017\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a3\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020#H\u0003¢\u0006\u0004\b$\u0010%\u001a%\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b(\u0010)\u001a\u0015\u0010,\u001a\u00020+*\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b,\u0010-\u001a\u0015\u0010.\u001a\u00020\u001f*\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lre/y10;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "onLinkClick", "Lkotlin/Function0;", "onClose", "I", "(Lre/y10;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "D", "(Lre/y10;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "B", "x", Defaults.ABLY_VERSION_PARAM, "s", "", "Lre/y10$c;", "sections", "Lre/y10$a;", "dismissButton", "S", "(Ljava/util/List;Lre/y10$a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lre/e20;", "section", "N", "(Lre/e20;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lre/h20;", "content", "Li2/j;", OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT, "P", "(Lre/h20;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lre/b10;", "z", "(Lre/b10;Landroidx/compose/runtime/a;I)V", "Lke/d3;", "button", "F", "(Lke/d3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lmd0/j42;", "Landroidx/compose/ui/c$b;", "W", "(Lmd0/j42;)Landroidx/compose/ui/c$b;", "X", "(Lmd0/j42;)I", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tp1.t0 */
/* loaded from: classes18.dex */
public final class C73886t0 {

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyUniversalPopUpDialog f298476d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f298477e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f298478f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f298476d = loyaltyUniversalPopUpDialog;
            this.f298477e = function1;
            this.f298478f = function0;
        }

        /* renamed from: a */
        public final void m233030a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(471584179, i14, -1, "com.eg.shareduicomponents.common.LoyaltyBottomSheet.<anonymous>.<anonymous> (LoyaltyUniversalPopUpDialog.kt:290)");
            }
            C73886t0.m232998S(this.f298476d.m203895c(), this.f298476d.getDismissButton(), this.f298477e, this.f298478f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233030a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyUniversalPopUpDialog f298479d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f298480e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f298481f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f298479d = loyaltyUniversalPopUpDialog;
            this.f298480e = function1;
            this.f298481f = function0;
        }

        /* renamed from: a */
        public final void m233031a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(538018393, i14, -1, "com.eg.shareduicomponents.common.LoyaltyBottomSheet.<anonymous>.<anonymous> (LoyaltyUniversalPopUpDialog.kt:305)");
            }
            C73886t0.m232998S(this.f298479d.m203895c(), this.f298479d.getDismissButton(), this.f298480e, this.f298481f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233031a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyUniversalPopUpDialog f298482d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f298483e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f298484f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f298482d = loyaltyUniversalPopUpDialog;
            this.f298483e = function1;
            this.f298484f = function0;
        }

        /* renamed from: a */
        public final void m233032a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1612015801, i14, -1, "com.eg.shareduicomponents.common.LoyaltyCenteredSheet.<anonymous>.<anonymous> (LoyaltyUniversalPopUpDialog.kt:244)");
            }
            C73886t0.m232998S(this.f298482d.m203895c(), this.f298482d.getDismissButton(), this.f298483e, this.f298484f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233032a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyUniversalPopUpDialog f298485d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f298486e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f298487f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f298485d = loyaltyUniversalPopUpDialog;
            this.f298486e = function1;
            this.f298487f = function0;
        }

        /* renamed from: a */
        public final void m233033a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2061290525, i14, -1, "com.eg.shareduicomponents.common.LoyaltyCenteredSheet.<anonymous>.<anonymous> (LoyaltyUniversalPopUpDialog.kt:257)");
            }
            C73886t0.m232998S(this.f298485d.m203895c(), this.f298485d.getDismissButton(), this.f298486e, this.f298487f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233033a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyUniversalPopUpDialog f298488d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f298489e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f298490f;

        /* JADX WARN: Multi-variable type inference failed */
        public e(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f298488d = loyaltyUniversalPopUpDialog;
            this.f298489e = function1;
            this.f298490f = function0;
        }

        /* renamed from: a */
        public final void m233034a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-949840430, i14, -1, "com.eg.shareduicomponents.common.LoyaltyFullscreenSheet.<anonymous>.<anonymous> (LoyaltyUniversalPopUpDialog.kt:202)");
            }
            C73886t0.m232998S(this.f298488d.m203895c(), this.f298488d.getDismissButton(), this.f298489e, this.f298490f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233034a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyUniversalPopUpDialog f298491d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f298492e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f298493f;

        /* JADX WARN: Multi-variable type inference failed */
        public f(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f298491d = loyaltyUniversalPopUpDialog;
            this.f298492e = function1;
            this.f298493f = function0;
        }

        /* renamed from: a */
        public final void m233035a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1306439734, i14, -1, "com.eg.shareduicomponents.common.LoyaltyFullscreenSheet.<anonymous>.<anonymous> (LoyaltyUniversalPopUpDialog.kt:216)");
            }
            C73886t0.m232998S(this.f298491d.m203895c(), this.f298491d.getDismissButton(), this.f298492e, this.f298493f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233035a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tp1.t0$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconFragment f298494d;

        /* renamed from: e */
        public final /* synthetic */ LoyaltyLobRewardsExplanation f298495e;

        public g(IconFragment iconFragment, LoyaltyLobRewardsExplanation loyaltyLobRewardsExplanation) {
            this.f298494d = iconFragment;
            this.f298495e = loyaltyLobRewardsExplanation;
        }

        /* renamed from: a */
        public final void m233036a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1955657021, i14, -1, "com.eg.shareduicomponents.common.LoyaltyLobRewardsExplanation.<anonymous> (LoyaltyUniversalPopUpDialog.kt:438)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7434o = c2008g.m7434o(C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b));
            IconFragment iconFragment = this.f298494d;
            LoyaltyLobRewardsExplanation loyaltyLobRewardsExplanation = this.f298495e;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048a2, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a2.mo12271u(-344138877);
            if (iconFragment != null) {
                C62963h.m195963d(null, C58274b.m182303e(iconFragment, null, null, 3, null), null, null, null, null, interfaceC3048a, C62959d.f251130g << 3, 61);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a2, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            LoyaltyLobRewardsExplanation.Title title = loyaltyLobRewardsExplanation.getTitle();
            EgdsStylizedText egdsStylizedText = title != null ? title.getEgdsStylizedText() : null;
            interfaceC3048a2.mo12271u(2006635537);
            if (egdsStylizedText != null) {
                C62919e0.m195855b(null, egdsStylizedText, 0, 0, 0, interfaceC3048a2, 0, 29);
            }
            interfaceC3048a2.mo12262r();
            LoyaltyLobRewardsExplanation.Subtitle subtitle = loyaltyLobRewardsExplanation.getSubtitle();
            EgdsStylizedText egdsStylizedText2 = subtitle != null ? subtitle.getEgdsStylizedText() : null;
            interfaceC3048a2.mo12271u(2006640561);
            if (egdsStylizedText2 != null) {
                C62919e0.m195855b(null, egdsStylizedText2, 0, 0, 0, interfaceC3048a2, 0, 29);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233036a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyUniversalPopUpDialog f298496d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f298497e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f298498f;

        /* JADX WARN: Multi-variable type inference failed */
        public h(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f298496d = loyaltyUniversalPopUpDialog;
            this.f298497e = function1;
            this.f298498f = function0;
        }

        /* renamed from: a */
        public final void m233037a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(983805743, i14, -1, "com.eg.shareduicomponents.common.LoyaltyPopoverSheet.<anonymous>.<anonymous>.<anonymous> (LoyaltyUniversalPopUpDialog.kt:163)");
            }
            C73886t0.m232998S(this.f298496d.m203895c(), this.f298496d.getDismissButton(), this.f298497e, this.f298498f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233037a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyUniversalPopUpDialog f298499d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f298500e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f298501f;

        /* JADX WARN: Multi-variable type inference failed */
        public i(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f298499d = loyaltyUniversalPopUpDialog;
            this.f298500e = function1;
            this.f298501f = function0;
        }

        /* renamed from: a */
        public final void m233038a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(683167140, i14, -1, "com.eg.shareduicomponents.common.LoyaltyPopoverSheet.<anonymous>.<anonymous>.<anonymous> (LoyaltyUniversalPopUpDialog.kt:175)");
            }
            C73886t0.m232998S(this.f298499d.m203895c(), this.f298499d.getDismissButton(), this.f298500e, this.f298501f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233038a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.LoyaltyUniversalPopUpDialogKt$LoyaltySideSheet$1$1", m123675f = "LoyaltyUniversalPopUpDialog.kt", m123676l = {113}, m123677m = "invokeSuspend")
    /* renamed from: tp1.t0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f298502d;

        /* renamed from: e */
        public final /* synthetic */ C2844z0 f298503e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C2844z0 c2844z0, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f298503e = c2844z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f298503e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f298502d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2844z0 c2844z0 = this.f298503e;
                this.f298502d = 1;
                if (c2844z0.m11376g(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$k */
    public static final class k implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyUniversalPopUpDialog f298504d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f298505e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f298506f;

        /* JADX WARN: Multi-variable type inference failed */
        public k(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f298504d = loyaltyUniversalPopUpDialog;
            this.f298505e = function1;
            this.f298506f = function0;
        }

        /* renamed from: a */
        public final void m233039a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1573845194, i14, -1, "com.eg.shareduicomponents.common.LoyaltySideSheet.<anonymous>.<anonymous> (LoyaltyUniversalPopUpDialog.kt:124)");
            }
            C73886t0.m232998S(this.f298504d.m203895c(), this.f298504d.getDismissButton(), this.f298505e, this.f298506f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233039a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$l */
    public static final class l implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyUniversalPopUpDialog f298507d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f298508e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f298509f;

        /* JADX WARN: Multi-variable type inference failed */
        public l(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f298507d = loyaltyUniversalPopUpDialog;
            this.f298508e = function1;
            this.f298509f = function0;
        }

        /* renamed from: a */
        public final void m233040a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1423555738, i14, -1, "com.eg.shareduicomponents.common.LoyaltySideSheet.<anonymous>.<anonymous> (LoyaltyUniversalPopUpDialog.kt:136)");
            }
            C73886t0.m232998S(this.f298507d.m203895c(), this.f298507d.getDismissButton(), this.f298508e, this.f298509f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m233040a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tp1.t0$m */
    public /* synthetic */ class m {

        /* renamed from: a */
        public static final /* synthetic */ int[] f298510a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f298511b;

        static {
            int[] iArr = new int[lp0.values().length];
            try {
                iArr[lp0.f195140g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[lp0.f195141h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[lp0.f195142i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[lp0.f195143j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[lp0.f195144k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f298510a = iArr;
            int[] iArr2 = new int[j42.values().length];
            try {
                iArr2[j42.f193427h.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[j42.f193426g.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[j42.f193428i.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f298511b = iArr2;
        }
    }

    /* renamed from: A */
    public static final Unit m232980A(LoyaltyLobRewardsExplanation loyaltyLobRewardsExplanation, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233029z(loyaltyLobRewardsExplanation, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* renamed from: B */
    public static final void m232981B(final LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, final Function1<? super String, Unit> function1, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        int i17;
        ?? r15;
        InterfaceC3048a interfaceC3048a2;
        final Function0<Unit> function02 = function0;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1636133002);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyUniversalPopUpDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        int i18 = i15;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1636133002, i18, -1, "com.eg.shareduicomponents.common.LoyaltyPopoverSheet (LoyaltyUniversalPopUpDialog.kt:152)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "EGDSPopoverSheet");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            LoyaltyUniversalPopUpDialog.Toolbar toolbar = loyaltyUniversalPopUpDialog.getToolbar();
            Unit unit = null;
            UiToolbarFragment uiToolbarFragment = toolbar != null ? toolbar.getUiToolbarFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-2089166058);
            if (uiToolbarFragment == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i17 = i18;
                i16 = 54;
                r15 = 1;
            } else {
                String strValueOf = String.valueOf(uiToolbarFragment.getPrimary());
                String strValueOf2 = String.valueOf(uiToolbarFragment.getActions().getUIToolbarActionsFragment().getPrimary().getUiTertiaryButtonFragment().getOnEGDSButton().getEgdsButtonFragment().getPrimary());
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(983805743, true, new h(loyaltyUniversalPopUpDialog, function1, function02), interfaceC3048aMo12172C, 54);
                i16 = 54;
                i17 = i18;
                r15 = 1;
                function02 = function0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C87007g.m273062c(new AbstractC7990d.f(strValueOf, function0, strValueOf2, null, null, null, false, interfaceC76973aM241308e, Constants.SWIPE_MIN_DISTANCE, null), function02, null, 0L, null, 0.0f, 0.0f, interfaceC3048a2, AbstractC7990d.f.f41048q | ((i17 >> 3) & 112), 124);
                unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-2089166661);
            if (unit == null) {
                C87007g.m273062c(new AbstractC7990d.c(false, C76975c.m241308e(683167140, r15, new i(loyaltyUniversalPopUpDialog, function1, function02), interfaceC3048a2, i16), r15, null), function02, null, 0L, null, 0.0f, 0.0f, interfaceC3048a2, AbstractC7990d.c.f41033d | ((i17 >> 3) & 112), 124);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73886t0.m232982C(loyaltyUniversalPopUpDialog, function1, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m232982C(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232981B(loyaltyUniversalPopUpDialog, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* renamed from: D */
    public static final void m232983D(final LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, final Function1<? super String, Unit> function1, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C2844z0 c2844z0;
        int i16;
        ?? r14;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048a2;
        Unit unit;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1886920792);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyUniversalPopUpDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1886920792, i15, -1, "com.eg.shareduicomponents.common.LoyaltySideSheet (LoyaltyUniversalPopUpDialog.kt:109)");
            }
            C2844z0 c2844z0M11348j = C2839y0.m11348j(EnumC2708a1.Closed, null, interfaceC3048aMo12172C, 6, 2);
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1220712185);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c2844z0M11348j);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new j(c2844z0M11348j, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit2, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            LoyaltyUniversalPopUpDialog.Toolbar toolbar = loyaltyUniversalPopUpDialog.getToolbar();
            UiToolbarFragment uiToolbarFragment = toolbar != null ? toolbar.getUiToolbarFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-1220709198);
            if (uiToolbarFragment == null) {
                c2844z0 = c2844z0M11348j;
                function02 = function0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                unit = null;
                i16 = 54;
                r14 = 1;
            } else {
                String strValueOf = String.valueOf(uiToolbarFragment.getPrimary());
                String strValueOf2 = String.valueOf(uiToolbarFragment.getActions().getUIToolbarActionsFragment().getPrimary().getUiTertiaryButtonFragment().getOnEGDSButton().getEgdsButtonFragment().getPrimary());
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1573845194, true, new k(loyaltyUniversalPopUpDialog, function1, function0), interfaceC3048aMo12172C, 54);
                c2844z0 = c2844z0M11348j;
                i16 = 54;
                r14 = 1;
                function02 = function0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C87008h.m273071a(new AbstractC7990d.f(strValueOf, function0, strValueOf2, null, null, null, false, interfaceC76973aM241308e, Constants.SWIPE_MIN_DISTANCE, null), null, c2844z0, false, false, null, null, interfaceC3048a2, AbstractC7990d.f.f41048q, 122);
                unit = unit2;
            }
            interfaceC3048a2.mo12262r();
            if (unit == null) {
                C87008h.m273071a(new AbstractC7990d.c(false, C76975c.m241308e(1423555738, r14, new l(loyaltyUniversalPopUpDialog, function1, function02), interfaceC3048a2, i16), r14, null), null, c2844z0, false, false, null, null, interfaceC3048a2, AbstractC7990d.c.f41033d, 122);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73886t0.m232984E(loyaltyUniversalPopUpDialog, function1, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m232984E(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232983D(loyaltyUniversalPopUpDialog, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m232985F(final UITertiaryButton uITertiaryButton, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-354988263);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uITertiaryButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-354988263, i15, -1, "com.eg.shareduicomponents.common.LoyaltyUniversalPopUpButton (LoyaltyUniversalPopUpDialog.kt:463)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), null, uITertiaryButton.getPrimary(), false, !uITertiaryButton.getDisabled(), false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(-1346230338);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: tp1.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C73886t0.m232986G(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048aMo12172C, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73886t0.m232987H(uITertiaryButton, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m232986G(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m232987H(UITertiaryButton uITertiaryButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232985F(uITertiaryButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d2  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232988I(@org.jetbrains.annotations.NotNull final re.LoyaltyUniversalPopUpDialog r20, androidx.compose.p019ui.Modifier r21, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C73886t0.m232988I(re.y10, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m232989J(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m232990K() {
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m232991L(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C73888u0 c73888u0 = C73888u0.f298515a;
        lp0 type = loyaltyUniversalPopUpDialog.getType();
        if (type == null) {
            type = lp0.f195141h;
        }
        c73888u0.m233041a(semantics, type);
        c73888u0.m233042b(semantics, loyaltyUniversalPopUpDialog.getToolbar() != null);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m232992M(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Modifier modifier, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232988I(loyaltyUniversalPopUpDialog, modifier, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m232993N(final LoyaltyUniversalPopUpDialogSection loyaltyUniversalPopUpDialogSection, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-851535009);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyUniversalPopUpDialogSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-851535009, i16, -1, "com.eg.shareduicomponents.common.LoyaltyUniversalPopUpDialogSection (LoyaltyUniversalPopUpDialog.kt:362)");
            }
            j42 alignment = loyaltyUniversalPopUpDialogSection.getAlignment();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyUniversalPopUpDialogSection");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), m233002W(alignment), interfaceC3048aMo12172C, 0);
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
            String header = loyaltyUniversalPopUpDialogSection.getHeader();
            interfaceC3048aMo12172C.mo12271u(1875242541);
            if (header != null) {
                C18465v0.m46468a(header, new AbstractC52073a.e(EnumC52076d.f208150g, EnumC52075c.f208142m, m233003X(alignment), null, 8, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1875252567);
            Iterator<LoyaltyUniversalPopUpDialogSection.Content> it = loyaltyUniversalPopUpDialogSection.m200043b().iterator();
            while (it.hasNext()) {
                m232995P(it.next().getLoyaltyUniversalPopUpSectionContent(), m233003X(alignment), function1, interfaceC3048aMo12172C, (i16 << 3) & 896);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73886t0.m232994O(loyaltyUniversalPopUpDialogSection, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m232994O(LoyaltyUniversalPopUpDialogSection loyaltyUniversalPopUpDialogSection, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232993N(loyaltyUniversalPopUpDialogSection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m232995P(final LoyaltyUniversalPopUpSectionContent loyaltyUniversalPopUpSectionContent, int i14, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        final int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(769300957);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(loyaltyUniversalPopUpSectionContent) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        int i19 = i16;
        if ((i19 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i18 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(769300957, i19, -1, "com.eg.shareduicomponents.common.ParseSectionContent (LoyaltyUniversalPopUpDialog.kt:390)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            LoyaltyUniversalPopUpSectionContent.OnEGDSStylizedText onEGDSStylizedText = loyaltyUniversalPopUpSectionContent.getOnEGDSStylizedText();
            EgdsStylizedText egdsStylizedText = onEGDSStylizedText != null ? onEGDSStylizedText.getEgdsStylizedText() : null;
            interfaceC3048aMo12172C.mo12271u(-300089336);
            if (egdsStylizedText == null) {
                i17 = 0;
            } else {
                i17 = 0;
                C73843b.m232921b(null, egdsStylizedText, i14, 0, 0, interfaceC3048aMo12172C, (i19 << 3) & 896, 25);
            }
            i18 = i14;
            interfaceC3048aMo12172C.mo12262r();
            LoyaltyUniversalPopUpSectionContent.OnLoyaltyLobRewardsExplanation onLoyaltyLobRewardsExplanation = loyaltyUniversalPopUpSectionContent.getOnLoyaltyLobRewardsExplanation();
            LoyaltyLobRewardsExplanation loyaltyLobRewardsExplanation = onLoyaltyLobRewardsExplanation != null ? onLoyaltyLobRewardsExplanation.getLoyaltyLobRewardsExplanation() : null;
            interfaceC3048aMo12172C.mo12271u(-300083617);
            if (loyaltyLobRewardsExplanation != null) {
                m233029z(loyaltyLobRewardsExplanation, interfaceC3048aMo12172C, i17);
            }
            interfaceC3048aMo12172C.mo12262r();
            LoyaltyUniversalPopUpSectionContent.OnLoyaltyStandardLink onLoyaltyStandardLink = loyaltyUniversalPopUpSectionContent.getOnLoyaltyStandardLink();
            final LoyaltyStandardLink loyaltyStandardLink = onLoyaltyStandardLink != null ? onLoyaltyStandardLink.getLoyaltyStandardLink() : null;
            interfaceC3048aMo12172C.mo12271u(-300079089);
            if (loyaltyStandardLink != null) {
                Modifier modifierM15206a = C3519q2.m15206a(companion, "LoyaltyUniversalPopUpDialogEGDSStandardLink");
                EgdsStandardLink egdsStandardLink = loyaltyStandardLink.getLink().getEgdsStandardLink();
                interfaceC3048aMo12172C.mo12271u(16029208);
                int i24 = (interfaceC3048aMo12172C.mo12203Q(loyaltyStandardLink) ? 1 : 0) | (interfaceC3048aMo12172C.mo12203Q(tracking) ? 1 : 0) | (interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 1 : 0);
                if ((i19 & 896) == 256) {
                    i17 = 1;
                }
                int i25 = i24 | i17;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (i25 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: tp1.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C73886t0.m232996Q(loyaltyStandardLink, function1, tracking, interfaceC74589u);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O, modifierM15206a, 0.0f, null, interfaceC3048aMo12172C, 384, 24);
            }
            interfaceC3048aMo12172C.mo12262r();
            LoyaltyUniversalPopUpSectionContent.OnLoyaltyAnchoredCurrencySection onLoyaltyAnchoredCurrencySection = loyaltyUniversalPopUpSectionContent.getOnLoyaltyAnchoredCurrencySection();
            LoyaltyAnchoredCurrencySection loyaltyAnchoredCurrencySection = onLoyaltyAnchoredCurrencySection != null ? onLoyaltyAnchoredCurrencySection.getLoyaltyAnchoredCurrencySection() : null;
            interfaceC3048aMo12172C.mo12271u(-300053593);
            if (loyaltyAnchoredCurrencySection != null) {
                C34639c0.m103277p(loyaltyAnchoredCurrencySection.getAnchoredBalance().getLoyaltyAnchoredCurrencyDescription().getBalance().getEgdsStylizedText(), loyaltyAnchoredCurrencySection.getAnchoredBalance().getLoyaltyAnchoredCurrencyDescription().getSubtitle().getEgdsStylizedText(), loyaltyAnchoredCurrencySection.getPosaBalance().getLoyaltyAnchoredCurrencyDescription().getBalance().getEgdsStylizedText(), loyaltyAnchoredCurrencySection.getPosaBalance().getLoyaltyAnchoredCurrencyDescription().getSubtitle().getEgdsStylizedText(), loyaltyAnchoredCurrencySection.getTransferIcon().getIcon(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73886t0.m232997R(loyaltyUniversalPopUpSectionContent, i18, function1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m232996Q(LoyaltyStandardLink loyaltyStandardLink, Function1 function1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        ClickstreamAnalyticsData clickstreamAnalyticsData;
        LoyaltyStandardLink.Analytics analytics = loyaltyStandardLink.getAnalytics();
        if (analytics != null && (clickstreamAnalyticsData = analytics.getClickstreamAnalyticsData()) != null) {
            C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, null, 8, null);
        }
        function1.invoke(loyaltyStandardLink.getLink().getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getValue());
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m232997R(LoyaltyUniversalPopUpSectionContent loyaltyUniversalPopUpSectionContent, int i14, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232995P(loyaltyUniversalPopUpSectionContent, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m232998S(List<LoyaltyUniversalPopUpDialog.Section> list, final LoyaltyUniversalPopUpDialog.DismissButton dismissButton, final Function1<? super String, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        List<LoyaltyUniversalPopUpDialog.Section> list2;
        int i15;
        LoyaltyUniversalPopUpButton loyaltyUniversalPopUpButton;
        LoyaltyUniversalPopUpButton.Button button;
        LoyaltyUniversalPopUpButtonElement loyaltyUniversalPopUpButtonElement;
        LoyaltyUniversalPopUpButtonElement.OnUITertiaryButton onUITertiaryButton;
        LoyaltyUniversalPopUpButton loyaltyUniversalPopUpButton2;
        LoyaltyUniversalPopUpButton.Analytics analytics;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1289569345);
        if ((i14 & 6) == 0) {
            list2 = list;
            i15 = (interfaceC3048aMo12172C.mo12203Q(list2) ? 4 : 2) | i14;
        } else {
            list2 = list;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismissButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1289569345, i15, -1, "com.eg.shareduicomponents.common.SheetContent (LoyaltyUniversalPopUpDialog.kt:325)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            final ClickstreamAnalyticsData clickstreamAnalyticsData = (dismissButton == null || (loyaltyUniversalPopUpButton2 = dismissButton.getLoyaltyUniversalPopUpButton()) == null || (analytics = loyaltyUniversalPopUpButton2.getAnalytics()) == null) ? null : analytics.getClickstreamAnalyticsData();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(547237129);
            Iterator<LoyaltyUniversalPopUpDialog.Section> it = list2.iterator();
            while (it.hasNext()) {
                m232993N(it.next().getLoyaltyUniversalPopUpDialogSection(), function1, interfaceC3048aMo12172C, (i15 >> 3) & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            UITertiaryButton uITertiaryButton = (dismissButton == null || (loyaltyUniversalPopUpButton = dismissButton.getLoyaltyUniversalPopUpButton()) == null || (button = loyaltyUniversalPopUpButton.getButton()) == null || (loyaltyUniversalPopUpButtonElement = button.getLoyaltyUniversalPopUpButtonElement()) == null || (onUITertiaryButton = loyaltyUniversalPopUpButtonElement.getOnUITertiaryButton()) == null) ? null : onUITertiaryButton.getUITertiaryButton();
            interfaceC3048aMo12172C.mo12271u(547246964);
            if (uITertiaryButton != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "LoyaltyUniversalPopUpButton");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                interfaceC3048aMo12172C.mo12271u(392864347);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(clickstreamAnalyticsData) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i15 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: tp1.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C73886t0.m232999T(clickstreamAnalyticsData, function0, tracking, interfaceC74589u);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m232985F(uITertiaryButton, (Function0) objMo12199O, interfaceC3048aMo12172C, 0);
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
            final List<LoyaltyUniversalPopUpDialog.Section> list3 = list2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73886t0.m233000U(list3, dismissButton, function1, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m232999T(ClickstreamAnalyticsData clickstreamAnalyticsData, Function0 function0, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        if (clickstreamAnalyticsData != null) {
            C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, null, 8, null);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m233000U(List list, LoyaltyUniversalPopUpDialog.DismissButton dismissButton, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232998S(list, dismissButton, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: W */
    public static final InterfaceC3070c.b m233002W(j42 j42Var) {
        int i14 = j42Var == null ? -1 : m.f298511b[j42Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? InterfaceC3070c.INSTANCE.m12808k() : InterfaceC3070c.INSTANCE.m12807j() : InterfaceC3070c.INSTANCE.m12804g() : InterfaceC3070c.INSTANCE.m12808k();
    }

    /* renamed from: X */
    public static final int m233003X(j42 j42Var) {
        int i14 = j42Var == null ? -1 : m.f298511b[j42Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? C33519j.INSTANCE.m99530f() : C33519j.INSTANCE.m99526b() : C33519j.INSTANCE.m99525a() : C33519j.INSTANCE.m99530f();
    }

    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* renamed from: s */
    public static final void m233022s(final LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, final Function1<? super String, Unit> function1, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        ?? r15;
        final Function0<Unit> function02;
        C2738f2 c2738f2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-913399724);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyUniversalPopUpDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-913399724, i15, -1, "com.eg.shareduicomponents.common.LoyaltyBottomSheet (LoyaltyUniversalPopUpDialog.kt:276)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            interfaceC3048aMo12172C.mo12271u(1417965306);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: tp1.s0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C73886t0.m233023t((EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O, false, interfaceC3048aMo12172C, 3462, 2);
            LoyaltyUniversalPopUpDialog.Toolbar toolbar = loyaltyUniversalPopUpDialog.getToolbar();
            Unit unit = null;
            UiToolbarFragment uiToolbarFragment = toolbar != null ? toolbar.getUiToolbarFragment() : null;
            interfaceC3048aMo12172C.mo12271u(1417968828);
            if (uiToolbarFragment == null) {
                i16 = 54;
                c2738f2 = c2738f2M10779j;
                function02 = function0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                r15 = 1;
            } else {
                i16 = 54;
                r15 = 1;
                AbstractC7990d.f fVar = new AbstractC7990d.f(String.valueOf(uiToolbarFragment.getPrimary()), function0, String.valueOf(uiToolbarFragment.getActions().getUIToolbarActionsFragment().getPrimary().getUiTertiaryButtonFragment().getOnEGDSButton().getEgdsButtonFragment().getPrimary()), null, null, null, false, C76975c.m241308e(471584179, true, new a(loyaltyUniversalPopUpDialog, function1, function0), interfaceC3048aMo12172C, 54), Constants.SWIPE_MIN_DISTANCE, null);
                function02 = function0;
                c2738f2 = c2738f2M10779j;
                C87004d.m273024e(fVar, null, c2738f2, false, false, false, null, interfaceC3048aMo12172C, AbstractC7990d.f.f41048q | 221184 | (C2738f2.f14586e << 6), 74);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            if (unit == null) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(538018393, r15, new b(loyaltyUniversalPopUpDialog, function1, function02), interfaceC3048a2, i16), r15, null), null, c2738f2, false, false, false, null, interfaceC3048a3, AbstractC7990d.c.f41033d | 221184 | (C2738f2.f14586e << 6), 74);
                interfaceC3048a2 = interfaceC3048a3;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73886t0.m233024u(loyaltyUniversalPopUpDialog, function1, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final boolean m233023t(EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* renamed from: u */
    public static final Unit m233024u(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233022s(loyaltyUniversalPopUpDialog, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* renamed from: v */
    public static final void m233025v(final LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, final Function1<? super String, Unit> function1, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        ?? r15;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        final Function0<Unit> function02 = function0;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1668892629);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyUniversalPopUpDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        int i18 = i15;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1668892629, i18, -1, "com.eg.shareduicomponents.common.LoyaltyCenteredSheet (LoyaltyUniversalPopUpDialog.kt:235)");
            }
            LoyaltyUniversalPopUpDialog.Toolbar toolbar = loyaltyUniversalPopUpDialog.getToolbar();
            Unit unit = null;
            UiToolbarFragment uiToolbarFragment = toolbar != null ? toolbar.getUiToolbarFragment() : null;
            interfaceC3048aMo12172C.mo12271u(781761076);
            if (uiToolbarFragment == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = i18;
                i17 = 54;
                r15 = 1;
            } else {
                String strValueOf = String.valueOf(uiToolbarFragment.getPrimary());
                String strValueOf2 = String.valueOf(uiToolbarFragment.getActions().getUIToolbarActionsFragment().getPrimary().getUiTertiaryButtonFragment().getOnEGDSButton().getEgdsButtonFragment().getPrimary());
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1612015801, true, new c(loyaltyUniversalPopUpDialog, function1, function02), interfaceC3048aMo12172C, 54);
                i16 = i18;
                r15 = 1;
                i17 = 54;
                function02 = function0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C87005e.m273033a(new AbstractC7990d.f(strValueOf, function0, strValueOf2, null, null, null, false, interfaceC76973aM241308e, Constants.SWIPE_MIN_DISTANCE, null), null, false, EnumC7989c.f41016f, function02, interfaceC3048a2, AbstractC7990d.f.f41048q | 3072 | ((i16 << 6) & 57344), 6);
                unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            if (unit == null) {
                C87005e.m273033a(new AbstractC7990d.c(false, C76975c.m241308e(2061290525, r15, new d(loyaltyUniversalPopUpDialog, function1, function02), interfaceC3048a2, i17), r15, null), null, false, EnumC7989c.f41016f, function02, interfaceC3048a2, AbstractC7990d.c.f41033d | 3072 | ((i16 << 6) & 57344), 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73886t0.m233026w(loyaltyUniversalPopUpDialog, function1, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m233026w(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233025v(loyaltyUniversalPopUpDialog, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* renamed from: x */
    public static final void m233027x(final LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, final Function1<? super String, Unit> function1, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        ?? r132;
        InterfaceC3048a interfaceC3048a2;
        final Function0<Unit> function02 = function0;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1396846396);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyUniversalPopUpDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        int i17 = i15;
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1396846396, i17, -1, "com.eg.shareduicomponents.common.LoyaltyFullscreenSheet (LoyaltyUniversalPopUpDialog.kt:193)");
            }
            LoyaltyUniversalPopUpDialog.Toolbar toolbar = loyaltyUniversalPopUpDialog.getToolbar();
            Unit unit = null;
            UiToolbarFragment uiToolbarFragment = toolbar != null ? toolbar.getUiToolbarFragment() : null;
            interfaceC3048aMo12172C.mo12271u(1707298745);
            if (uiToolbarFragment == null) {
                r132 = 1;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 54;
            } else {
                String strValueOf = String.valueOf(uiToolbarFragment.getPrimary());
                String strValueOf2 = String.valueOf(uiToolbarFragment.getActions().getUIToolbarActionsFragment().getPrimary().getUiTertiaryButtonFragment().getOnEGDSButton().getEgdsButtonFragment().getPrimary());
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-949840430, true, new e(loyaltyUniversalPopUpDialog, function1, function02), interfaceC3048aMo12172C, 54);
                i16 = 54;
                r132 = 1;
                function02 = function0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C87006f.m273044b(null, null, function02, new AbstractC7990d.f(strValueOf, function02, strValueOf2, null, null, null, false, interfaceC76973aM241308e, Constants.SWIPE_MIN_DISTANCE, null), true, false, interfaceC3048a2, (i17 & 896) | 221184 | (AbstractC7990d.f.f41048q << 9), 3);
                unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            if (unit == null) {
                C87006f.m273044b(null, null, function02, new AbstractC7990d.c(false, C76975c.m241308e(1306439734, r132, new f(loyaltyUniversalPopUpDialog, function1, function02), interfaceC3048a2, i16), r132, null), true, false, interfaceC3048a2, (i17 & 896) | 221184 | (AbstractC7990d.c.f41033d << 9), 3);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73886t0.m233028y(loyaltyUniversalPopUpDialog, function1, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m233028y(LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233027x(loyaltyUniversalPopUpDialog, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m233029z(final LoyaltyLobRewardsExplanation loyaltyLobRewardsExplanation, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-266362478);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyLobRewardsExplanation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-266362478, i15, -1, "com.eg.shareduicomponents.common.LoyaltyLobRewardsExplanation (LoyaltyUniversalPopUpDialog.kt:431)");
            }
            LoyaltyLobRewardsExplanation.Icon icon = loyaltyLobRewardsExplanation.getIcon();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(-1955657021, true, new g((icon == null || (uiGraphicFragment = icon.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIconFragment(), loyaltyLobRewardsExplanation), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73886t0.m232980A(loyaltyLobRewardsExplanation, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
