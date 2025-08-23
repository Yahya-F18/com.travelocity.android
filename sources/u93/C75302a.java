package u93;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CardElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import w93.C79027b;
import x93.C81893a;
import z93.C86968d;
import z93.EGDSCardAttributesCheckout;
import z93.EGDSCardContentCheckout;
import z93.EnumC86966b;
import z93.EnumC86967c;
import z93.EnumC86970f;

/* compiled from: EGDSTeamCardPositiveTheme.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a3\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aE\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001a²\u0001\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u001b\b\u0002\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019¢\u0006\u0002\b\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00050\u0019H\u0007¢\u0006\u0004\b\u001f\u0010 \u001aÄ\u0001\u0010!\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u001b\b\u0002\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019¢\u0006\u0002\b\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00050\u0019H\u0007¢\u0006\u0004\b!\u0010\"\u001a)\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0013H\u0001¢\u0006\u0004\b'\u0010(\u001a%\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b*\u0010+\u001ar\u0010-\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020,2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a/\u0010/\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b/\u00100\u001a)\u00103\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b3\u00104\u001a\u000f\u00106\u001a\u000205H\u0007¢\u0006\u0004\b6\u00107\u001a\u0017\u00108\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b8\u00109\u001a\u000f\u0010:\u001a\u00020\u0005H\u0003¢\u0006\u0004\b:\u0010;\u001a\u000f\u0010<\u001a\u00020\u0005H\u0003¢\u0006\u0004\b<\u0010;\u001a\u001b\u0010=\u001a\u00020\u001d*\u0002012\u0006\u0010\u0010\u001a\u00020\u000eH\u0003¢\u0006\u0004\b=\u0010>\u001a\u001f\u0010?\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0003¢\u0006\u0004\b?\u0010@\u001a'\u0010A\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0003¢\u0006\u0004\bA\u0010B\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006C"}, m122960d2 = {"Lz93/a;", C20314k.a.f69536h, "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onClick", PhoneLaunchActivity.TAG, "(Lz93/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "onLongClick", "g", "(Lz93/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lz93/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "withContentPadding", "useStandardCardPadding", "Lz93/b;", "background", "Lz93/c;", "border", "withActionAreaContentPadding", "isThemeBase", "hasGradient", CardElement.JSON_PROPERTY_HEADER_CONTENT, "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "actionAreaContent", "Landroidx/compose/foundation/layout/f1;", "content", "i", "(ZZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lz93/b;Lz93/c;ZZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "h", "(ZLandroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lz93/b;Lz93/c;ZZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "themeBase", "gradient", "cardBorder", "Landroidx/compose/foundation/j;", "s", "(ZZLz93/c;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "showPlaceholderBorder", "d", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "k", "(Lz93/c;JLandroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "b", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lz93/e;", "cardContent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLz93/e;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/shape/d;", "u", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "j", "(Landroidx/compose/runtime/a;I)V", "l", Defaults.ABLY_VERSION_PARAM, "(Lz93/e;ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "t", "(ZZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "w", "(Lz93/c;ZZLandroidx/compose/runtime/a;I)Z", "checkout_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u93.a */
/* loaded from: classes7.dex */
public final class C75302a {

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304062d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCardContentCheckout f304063e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f304064f;

        /* renamed from: g */
        public final /* synthetic */ int f304065g;

        /* renamed from: h */
        public final /* synthetic */ int f304066h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, EGDSCardContentCheckout eGDSCardContentCheckout, Modifier modifier, int i14, int i15) {
            super(2);
            this.f304062d = z14;
            this.f304063e = eGDSCardContentCheckout;
            this.f304064f = modifier;
            this.f304065g = i14;
            this.f304066h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236085a(this.f304062d, this.f304063e, this.f304064f, interfaceC3048a, C53512x1.m167679a(this.f304065g | 1), this.f304066h);
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f304067d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304068e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304069f;

        /* renamed from: g */
        public final /* synthetic */ int f304070g;

        /* renamed from: h */
        public final /* synthetic */ int f304071h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f304067d = modifier;
            this.f304068e = z14;
            this.f304069f = function2;
            this.f304070g = i14;
            this.f304071h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236086b(this.f304067d, this.f304068e, this.f304069f, interfaceC3048a, C53512x1.m167679a(this.f304070g | 1), this.f304071h);
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: u93.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f304072d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCardAttributesCheckout f304073e;

        /* renamed from: f */
        public final /* synthetic */ boolean f304074f;

        /* compiled from: EGDSTeamCardPositiveTheme.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: u93.a$c$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f304075d;

            /* renamed from: e */
            public final /* synthetic */ EGDSCardAttributesCheckout f304076e;

            /* compiled from: EGDSTeamCardPositiveTheme.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: u93.a$c$a$a, reason: collision with other inner class name */
            public static final class C90174a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304077d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90174a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                    super(2);
                    this.f304077d = function2;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-11620098, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.CardLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSTeamCardPositiveTheme.kt:137)");
                    }
                    this.f304077d.invoke(interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z14, EGDSCardAttributesCheckout eGDSCardAttributesCheckout) {
                super(2);
                this.f304075d = z14;
                this.f304076e = eGDSCardAttributesCheckout;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC3048a interfaceC3048a2;
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1328575127, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.CardLayout.<anonymous>.<anonymous> (EGDSTeamCardPositiveTheme.kt:131)");
                }
                if (this.f304075d) {
                    interfaceC3048a.mo12271u(1123115919);
                    this.f304076e.getContent().m272963a().invoke(interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(1123205137);
                    EGDSCardAttributesCheckout eGDSCardAttributesCheckout = this.f304076e;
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
                    Function2<InterfaceC3048a, Integer, Unit> function2M272951e = eGDSCardAttributesCheckout.m272951e();
                    interfaceC3048a.mo12271u(1057374545);
                    if (function2M272951e == null) {
                        interfaceC3048a2 = interfaceC3048a;
                    } else {
                        C75302a.m236086b(null, eGDSCardAttributesCheckout.getUseStandardCardPadding(), C76975c.m241308e(-11620098, true, new C90174a(function2M272951e), interfaceC3048a, 54), interfaceC3048a, 384, 1);
                        interfaceC3048a2 = interfaceC3048a;
                    }
                    interfaceC3048a2.mo12262r();
                    C75302a.m236085a(eGDSCardAttributesCheckout.getUseStandardCardPadding(), eGDSCardAttributesCheckout.getContent(), null, interfaceC3048a2, 0, 4);
                    EGDSCardContentCheckout actionContent = eGDSCardAttributesCheckout.getActionContent();
                    interfaceC3048a2.mo12271u(1057389361);
                    if (actionContent != null) {
                        C75302a.m236085a(eGDSCardAttributesCheckout.getUseStandardCardPadding(), actionContent, null, interfaceC3048a2, 0, 4);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14, EGDSCardAttributesCheckout eGDSCardAttributesCheckout, boolean z14) {
            super(2);
            this.f304072d = j14;
            this.f304073e = eGDSCardAttributesCheckout;
            this.f304074f = z14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1937967371, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.CardLayout.<anonymous> (EGDSTeamCardPositiveTheme.kt:130)");
            }
            C81893a.m259356a(this.f304072d, null, this.f304073e.getHasGradient(), C76975c.m241308e(1328575127, true, new a(this.f304074f, this.f304073e), interfaceC3048a, 54), interfaceC3048a, 3072, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardAttributesCheckout f304078d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f304079e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f304080f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f304081g;

        /* renamed from: h */
        public final /* synthetic */ int f304082h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EGDSCardAttributesCheckout eGDSCardAttributesCheckout, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02, int i14) {
            super(2);
            this.f304078d = eGDSCardAttributesCheckout;
            this.f304079e = modifier;
            this.f304080f = function0;
            this.f304081g = function02;
            this.f304082h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236087c(this.f304078d, this.f304079e, this.f304080f, this.f304081g, interfaceC3048a, C53512x1.m167679a(this.f304082h | 1));
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304083d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304084e;

        /* renamed from: f */
        public final /* synthetic */ int f304085f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f304083d = z14;
            this.f304084e = function2;
            this.f304085f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236088d(this.f304083d, this.f304084e, interfaceC3048a, C53512x1.m167679a(this.f304085f | 1));
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f304086d;

        /* renamed from: e */
        public final /* synthetic */ int f304087e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Modifier modifier, int i14) {
            super(2);
            this.f304086d = modifier;
            this.f304087e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236089e(this.f304086d, interfaceC3048a, C53512x1.m167679a(this.f304087e | 1));
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardAttributesCheckout f304088d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f304089e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f304090f;

        /* renamed from: g */
        public final /* synthetic */ int f304091g;

        /* renamed from: h */
        public final /* synthetic */ int f304092h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(EGDSCardAttributesCheckout eGDSCardAttributesCheckout, Modifier modifier, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f304088d = eGDSCardAttributesCheckout;
            this.f304089e = modifier;
            this.f304090f = function0;
            this.f304091g = i14;
            this.f304092h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236090f(this.f304088d, this.f304089e, this.f304090f, interfaceC3048a, C53512x1.m167679a(this.f304091g | 1), this.f304092h);
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: u93.a$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardAttributesCheckout f304093d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f304094e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f304095f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f304096g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(EGDSCardAttributesCheckout eGDSCardAttributesCheckout, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02) {
            super(2);
            this.f304093d = eGDSCardAttributesCheckout;
            this.f304094e = modifier;
            this.f304095f = function0;
            this.f304096g = function02;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-816635563, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.EGDSTeamCardPositiveTheme.<anonymous> (EGDSTeamCardPositiveTheme.kt:94)");
            }
            C75302a.m236087c(this.f304093d, this.f304094e, this.f304095f, this.f304096g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardAttributesCheckout f304097d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f304098e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f304099f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f304100g;

        /* renamed from: h */
        public final /* synthetic */ int f304101h;

        /* renamed from: i */
        public final /* synthetic */ int f304102i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(EGDSCardAttributesCheckout eGDSCardAttributesCheckout, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02, int i14, int i15) {
            super(2);
            this.f304097d = eGDSCardAttributesCheckout;
            this.f304098e = modifier;
            this.f304099f = function0;
            this.f304100g = function02;
            this.f304101h = i14;
            this.f304102i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236091g(this.f304097d, this.f304098e, this.f304099f, this.f304100g, interfaceC3048a, C53512x1.m167679a(this.f304101h | 1), this.f304102i);
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304103d;

        /* renamed from: e */
        public final /* synthetic */ boolean f304104e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f304105f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f304106g;

        /* renamed from: h */
        public final /* synthetic */ EnumC86966b f304107h;

        /* renamed from: i */
        public final /* synthetic */ EnumC86967c f304108i;

        /* renamed from: j */
        public final /* synthetic */ boolean f304109j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304110k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304111l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304112m;

        /* renamed from: n */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f304113n;

        /* renamed from: o */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f304114o;

        /* renamed from: p */
        public final /* synthetic */ int f304115p;

        /* renamed from: q */
        public final /* synthetic */ int f304116q;

        /* renamed from: r */
        public final /* synthetic */ int f304117r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(boolean z14, boolean z15, Modifier modifier, Function0<Unit> function0, EnumC86966b enumC86966b, EnumC86967c enumC86967c, boolean z16, boolean z17, boolean z18, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15, int i16) {
            super(2);
            this.f304103d = z14;
            this.f304104e = z15;
            this.f304105f = modifier;
            this.f304106g = function0;
            this.f304107h = enumC86966b;
            this.f304108i = enumC86967c;
            this.f304109j = z16;
            this.f304110k = z17;
            this.f304111l = z18;
            this.f304112m = function2;
            this.f304113n = function3;
            this.f304114o = function32;
            this.f304115p = i14;
            this.f304116q = i15;
            this.f304117r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236093i(this.f304103d, this.f304104e, this.f304105f, this.f304106g, this.f304107h, this.f304108i, this.f304109j, this.f304110k, this.f304111l, this.f304112m, this.f304113n, this.f304114o, interfaceC3048a, C53512x1.m167679a(this.f304115p | 1), C53512x1.m167679a(this.f304116q), this.f304117r);
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: u93.a$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC86967c f304118d;

        /* renamed from: e */
        public final /* synthetic */ long f304119e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f304120f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304121g;

        /* renamed from: h */
        public final /* synthetic */ boolean f304122h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f304123i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f304124j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304125k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f304126l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304127m;

        /* renamed from: n */
        public final /* synthetic */ boolean f304128n;

        /* renamed from: o */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304129o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f304130p;

        /* renamed from: q */
        public final /* synthetic */ boolean f304131q;

        /* compiled from: EGDSTeamCardPositiveTheme.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: u93.a$k$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ long f304132d;

            /* renamed from: e */
            public final /* synthetic */ boolean f304133e;

            /* renamed from: f */
            public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f304134f;

            /* renamed from: g */
            public final /* synthetic */ boolean f304135g;

            /* renamed from: h */
            public final /* synthetic */ boolean f304136h;

            /* renamed from: i */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304137i;

            /* renamed from: j */
            public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f304138j;

            /* renamed from: k */
            public final /* synthetic */ boolean f304139k;

            /* compiled from: EGDSTeamCardPositiveTheme.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: u93.a$k$a$a, reason: collision with other inner class name */
            public static final class C90175a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ boolean f304140d;

                /* renamed from: e */
                public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f304141e;

                /* renamed from: f */
                public final /* synthetic */ boolean f304142f;

                /* renamed from: g */
                public final /* synthetic */ boolean f304143g;

                /* renamed from: h */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304144h;

                /* renamed from: i */
                public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f304145i;

                /* renamed from: j */
                public final /* synthetic */ boolean f304146j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90175a(boolean z14, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z15, boolean z16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, boolean z17) {
                    super(2);
                    this.f304140d = z14;
                    this.f304141e = function3;
                    this.f304142f = z15;
                    this.f304143g = z16;
                    this.f304144h = function2;
                    this.f304145i = function32;
                    this.f304146j = z17;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    C2008g c2008g;
                    InterfaceC3070c.Companion companion;
                    float f14;
                    int i15;
                    boolean z14;
                    if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1937814336, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.EGDSTeamCardPositiveTheme.<anonymous>.<anonymous>.<anonymous> (EGDSTeamCardPositiveTheme.kt:263)");
                    }
                    if (this.f304140d) {
                        interfaceC3048a.mo12271u(-1917513604);
                        this.f304141e.invoke(C75302a.m236104t(this.f304142f, this.f304143g, interfaceC3048a, 0), interfaceC3048a, 0);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-1917199326);
                        Function2<InterfaceC3048a, Integer, Unit> function2 = this.f304144h;
                        Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> function3 = this.f304141e;
                        boolean z15 = this.f304142f;
                        boolean z16 = this.f304143g;
                        Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> function32 = this.f304145i;
                        boolean z17 = this.f304146j;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        C2008g c2008g2 = C2008g.f10113a;
                        C2008g.m mVarM7427h = c2008g2.m7427h();
                        InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048a, 0);
                        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
                        InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                        C2044s c2044s = C2044s.f10280a;
                        interfaceC3048a.mo12271u(897117872);
                        if (function2 == null) {
                            c2008g = c2008g2;
                            companion = companion3;
                            f14 = 0.0f;
                            i15 = 6;
                            z14 = z16;
                        } else {
                            c2008g = c2008g2;
                            companion = companion3;
                            f14 = 0.0f;
                            i15 = 6;
                            z14 = z16;
                            C75302a.m236086b(null, z14, function2, interfaceC3048a, 0, 1);
                            C75302a.m236089e(C2043r1.m7573h(companion2, 0.0f, 1, null), interfaceC3048a, 6);
                        }
                        interfaceC3048a.mo12262r();
                        function3.invoke(C75302a.m236104t(z15, z14, interfaceC3048a, 0), interfaceC3048a, 0);
                        interfaceC3048a.mo12271u(897138857);
                        if (function32 != null) {
                            C75302a.m236089e(C2043r1.m7573h(companion2, f14, 1, null), interfaceC3048a, i15);
                            Modifier modifierM7347j = C1998d1.m7347j(companion2, C75302a.m236104t(z17, z14, interfaceC3048a, 0));
                            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048a, 0);
                            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7347j);
                            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                            if (interfaceC3048a.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a.mo12250n();
                            if (interfaceC3048a.getInserting()) {
                                interfaceC3048a.mo12213V(function0M14357a2);
                            } else {
                                interfaceC3048a.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                            function32.invoke(C2038p1.f10238a, interfaceC3048a, Integer.valueOf(i15));
                            interfaceC3048a.mo12244l();
                        }
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12244l();
                        interfaceC3048a.mo12262r();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(long j14, boolean z14, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z15, boolean z16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, boolean z17) {
                super(2);
                this.f304132d = j14;
                this.f304133e = z14;
                this.f304134f = function3;
                this.f304135g = z15;
                this.f304136h = z16;
                this.f304137i = function2;
                this.f304138j = function32;
                this.f304139k = z17;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1085030946, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.EGDSTeamCardPositiveTheme.<anonymous>.<anonymous> (EGDSTeamCardPositiveTheme.kt:262)");
                }
                C81893a.m259356a(this.f304132d, null, false, C76975c.m241308e(1937814336, true, new C90175a(this.f304133e, this.f304134f, this.f304135g, this.f304136h, this.f304137i, this.f304138j, this.f304139k), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(EnumC86967c enumC86967c, long j14, Modifier modifier, boolean z14, boolean z15, Function0<Unit> function0, Function0<Unit> function02, boolean z16, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z17, boolean z18, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, boolean z19) {
            super(2);
            this.f304118d = enumC86967c;
            this.f304119e = j14;
            this.f304120f = modifier;
            this.f304121g = z14;
            this.f304122h = z15;
            this.f304123i = function0;
            this.f304124j = function02;
            this.f304125k = z16;
            this.f304126l = function3;
            this.f304127m = z17;
            this.f304128n = z18;
            this.f304129o = function2;
            this.f304130p = function32;
            this.f304131q = z19;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1737293087, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.EGDSTeamCardPositiveTheme.<anonymous> (EGDSTeamCardPositiveTheme.kt:253)");
            }
            EnumC86967c enumC86967c = this.f304118d;
            long j14 = this.f304119e;
            C75302a.m236095k(enumC86967c, j14, this.f304120f, this.f304121g, this.f304122h, this.f304123i, this.f304124j, C76975c.m241308e(1085030946, true, new a(j14, this.f304125k, this.f304126l, this.f304127m, this.f304128n, this.f304129o, this.f304130p, this.f304131q), interfaceC3048a, 54), interfaceC3048a, 12582912, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f304147d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f304148e;

        /* renamed from: f */
        public final /* synthetic */ boolean f304149f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f304150g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f304151h;

        /* renamed from: i */
        public final /* synthetic */ EnumC86966b f304152i;

        /* renamed from: j */
        public final /* synthetic */ EnumC86967c f304153j;

        /* renamed from: k */
        public final /* synthetic */ boolean f304154k;

        /* renamed from: l */
        public final /* synthetic */ boolean f304155l;

        /* renamed from: m */
        public final /* synthetic */ boolean f304156m;

        /* renamed from: n */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304157n;

        /* renamed from: o */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f304158o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f304159p;

        /* renamed from: q */
        public final /* synthetic */ int f304160q;

        /* renamed from: r */
        public final /* synthetic */ int f304161r;

        /* renamed from: s */
        public final /* synthetic */ int f304162s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(boolean z14, Modifier modifier, boolean z15, Function0<Unit> function0, Function0<Unit> function02, EnumC86966b enumC86966b, EnumC86967c enumC86967c, boolean z16, boolean z17, boolean z18, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15, int i16) {
            super(2);
            this.f304147d = z14;
            this.f304148e = modifier;
            this.f304149f = z15;
            this.f304150g = function0;
            this.f304151h = function02;
            this.f304152i = enumC86966b;
            this.f304153j = enumC86967c;
            this.f304154k = z16;
            this.f304155l = z17;
            this.f304156m = z18;
            this.f304157n = function2;
            this.f304158o = function3;
            this.f304159p = function32;
            this.f304160q = i14;
            this.f304161r = i15;
            this.f304162s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236092h(this.f304147d, this.f304148e, this.f304149f, this.f304150g, this.f304151h, this.f304152i, this.f304153j, this.f304154k, this.f304155l, this.f304156m, this.f304157n, this.f304158o, this.f304159p, interfaceC3048a, C53512x1.m167679a(this.f304160q | 1), C53512x1.m167679a(this.f304161r), this.f304162s);
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f304163d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i14) {
            super(2);
            this.f304163d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236094j(interfaceC3048a, C53512x1.m167679a(this.f304163d | 1));
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC86967c f304164d;

        /* renamed from: e */
        public final /* synthetic */ long f304165e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f304166f;

        /* renamed from: g */
        public final /* synthetic */ boolean f304167g;

        /* renamed from: h */
        public final /* synthetic */ boolean f304168h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f304169i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f304170j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f304171k;

        /* renamed from: l */
        public final /* synthetic */ int f304172l;

        /* renamed from: m */
        public final /* synthetic */ int f304173m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(EnumC86967c enumC86967c, long j14, Modifier modifier, boolean z14, boolean z15, Function0<Unit> function0, Function0<Unit> function02, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f304164d = enumC86967c;
            this.f304165e = j14;
            this.f304166f = modifier;
            this.f304167g = z14;
            this.f304168h = z15;
            this.f304169i = function0;
            this.f304170j = function02;
            this.f304171k = function2;
            this.f304172l = i14;
            this.f304173m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236095k(this.f304164d, this.f304165e, this.f304166f, this.f304167g, this.f304168h, this.f304169i, this.f304170j, this.f304171k, interfaceC3048a, C53512x1.m167679a(this.f304172l | 1), this.f304173m);
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f304174d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i14) {
            super(2);
            this.f304174d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75302a.m236096l(interfaceC3048a, C53512x1.m167679a(this.f304174d | 1));
        }
    }

    /* compiled from: EGDSTeamCardPositiveTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u93.a$p */
    public /* synthetic */ class p {

        /* renamed from: a */
        public static final /* synthetic */ int[] f304175a;

        static {
            int[] iArr = new int[EnumC86970f.values().length];
            try {
                iArr[EnumC86970f.f359251e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC86970f.f359253g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC86970f.f359252f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC86970f.f359254h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f304175a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ae  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236085a(boolean r16, @org.jetbrains.annotations.NotNull z93.EGDSCardContentCheckout r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 1434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u93.C75302a.m236085a(boolean, z93.e, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m236086b(Modifier modifier, boolean z14, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> headerContent, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        float fM48131D0;
        float fM48123C0;
        Intrinsics.checkNotNullParameter(headerContent, "headerContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1285154585);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 14) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(headerContent) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1285154585, i16, -1, "com.expediagroup.egds.components.checkout.composables.card.CardFeaturedHeader (EGDSTeamCardPositiveTheme.kt:377)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7561E(C2043r1.m7573h(modifier3, 0.0f, 1, null), null, false, 3, null), C86968d.f359246a.m272961c(interfaceC3048aMo12172C, 6), null, 2, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(882773628);
                fM48131D0 = C18518c.f60317a.m48147F0(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(882871588);
                fM48131D0 = C18518c.f60317a.m48131D0(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(883014715);
                fM48123C0 = C18518c.f60317a.m48139E0(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(883113667);
                fM48123C0 = C18518c.f60317a.m48123C0(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM7349l = C1998d1.m7349l(companion3, fM48123C0, fM48131D0);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            headerContent.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 6) & 14));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(modifier3, z14, headerContent, i14, i15));
        }
    }

    /* renamed from: c */
    public static final void m236087c(EGDSCardAttributesCheckout eGDSCardAttributesCheckout, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1959451286);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSCardAttributesCheckout) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 256 : 128;
        } else {
            function03 = function0;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1959451286, i15, -1, "com.expediagroup.egds.components.checkout.composables.card.CardLayout (EGDSTeamCardPositiveTheme.kt:109)");
            }
            boolean z14 = eGDSCardAttributesCheckout.m272951e() == null && eGDSCardAttributesCheckout.getActionContent() == null && !eGDSCardAttributesCheckout.getContent().getWithContentPadding();
            long jM272959a = C86968d.f359246a.m272959a(eGDSCardAttributesCheckout.getBackground(), eGDSCardAttributesCheckout.getIsThemeBase(), eGDSCardAttributesCheckout.getHasGradient(), interfaceC3048aMo12172C, 3072, 0);
            EnumC86967c border = eGDSCardAttributesCheckout.getBorder();
            Modifier modifierM7556b = z14 ? modifier : C2042r0.m7556b(C2043r1.m7561E(modifier, null, false, 3, null), EnumC2048t0.Max);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1937967371, true, new c(jM272959a, eGDSCardAttributesCheckout, z14), interfaceC3048aMo12172C, 54);
            int i16 = i15 << 9;
            m236095k(border, jM272959a, modifierM7556b, false, false, function03, function02, interfaceC76973aM241308e, interfaceC3048aMo12172C, (458752 & i16) | 12582912 | (i16 & 3670016), 24);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(eGDSCardAttributesCheckout, modifier, function0, function02, i14));
        }
    }

    /* renamed from: d */
    public static final void m236088d(boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1342316474);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1342316474, i15, -1, "com.expediagroup.egds.components.checkout.composables.card.CardPlaceholderBorder (EGDSTeamCardPositiveTheme.kt:318)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1418110486);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                float fM48111A4 = c18518c.m48111A4(interfaceC3048aMo12172C, i16);
                Modifier modifierM248079e = C79027b.m248079e(Modifier.INSTANCE, c18518c.m48107A0(interfaceC3048aMo12172C, i16), C86968d.f359246a.m272960b(interfaceC3048aMo12172C, 6), m236105u(interfaceC3048aMo12172C, 0), fM48111A4, fM48111A4);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM248079e);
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
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 3) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1417727047);
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 3) & 14));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(z14, function2, i14));
        }
    }

    /* renamed from: e */
    public static final void m236089e(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(670254830);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(670254830, i15, -1, "com.expediagroup.egds.components.checkout.composables.card.EGDSCardDivider (EGDSTeamCardPositiveTheme.kt:483)");
            }
            modifier2 = modifier;
            C2809s0.m11172a(modifier2, C86968d.f359246a.m272960b(interfaceC3048aMo12172C, 6), C18518c.f60317a.m48107A0(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, interfaceC3048aMo12172C, i15 & 14, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(modifier2, i14));
        }
    }

    /* renamed from: f */
    public static final void m236090f(@NotNull EGDSCardAttributesCheckout attributes, Modifier modifier, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Function0<Unit> function02;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(877083910);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(attributes) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function02 = function0;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            Function0<Unit> function03 = i18 != 0 ? null : function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(877083910, i16, -1, "com.expediagroup.egds.components.checkout.composables.card.EGDSTeamCardPositiveTheme (EGDSTeamCardPositiveTheme.kt:59)");
            }
            int i19 = (i16 & 14) | 3072 | (i16 & 112) | (i16 & 896);
            Function0<Unit> function04 = function03;
            Modifier modifier4 = modifier3;
            m236091g(attributes, modifier4, function04, null, interfaceC3048aMo12172C, i19, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function02 = function04;
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(attributes, modifier2, function02, i14, i15));
        }
    }

    /* renamed from: g */
    public static final void m236091g(@NotNull EGDSCardAttributesCheckout attributes, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1636491182);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(attributes) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i19 = i15 & 8;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i14 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                function0 = null;
            }
            if (i19 != 0) {
                function02 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1636491182, i16, -1, "com.expediagroup.egds.components.checkout.composables.card.EGDSTeamCardPositiveTheme (EGDSTeamCardPositiveTheme.kt:84)");
            }
            m236088d(m236107w(attributes.getBorder(), attributes.getIsThemeBase(), attributes.getHasGradient(), interfaceC3048aMo12172C, 0), C76975c.m241308e(-816635563, true, new h(attributes, modifier, function0, function02), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        Function0<Unit> function03 = function0;
        Function0<Unit> function04 = function02;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(attributes, modifier2, function03, function04, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236092h(boolean r34, androidx.compose.p019ui.Modifier r35, boolean r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, z93.EnumC86966b r39, z93.EnumC86967c r40, boolean r41, boolean r42, boolean r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2006f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, int r48, int r49, int r50) {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u93.C75302a.m236092h(boolean, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, z93.b, z93.c, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236093i(boolean r31, boolean r32, androidx.compose.p019ui.Modifier r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, z93.EnumC86966b r35, z93.EnumC86967c r36, boolean r37, boolean r38, boolean r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2006f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, int r44, int r45, int r46) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u93.C75302a.m236093i(boolean, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, z93.b, z93.c, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: j */
    public static final void m236094j(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1567155347);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1567155347, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.HorizontalCardBorder (EGDSTeamCardPositiveTheme.kt:492)");
            }
            m236089e(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011d  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236095k(z93.EnumC86967c r24, long r25, androidx.compose.p019ui.Modifier r27, boolean r28, boolean r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u93.C75302a.m236095k(z93.c, long, androidx.compose.ui.Modifier, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final void m236096l(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1118557183);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1118557183, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.VerticalCardBorder (EGDSTeamCardPositiveTheme.kt:495)");
            }
            m236089e(C2043r1.m7557A(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48107A0(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(i14));
        }
    }

    /* renamed from: s */
    public static final BorderStroke m236103s(boolean z14, boolean z15, @NotNull EnumC86967c cardBorder, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(cardBorder, "cardBorder");
        interfaceC3048a.mo12271u(-723260462);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-723260462, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.cardBorder (EGDSTeamCardPositiveTheme.kt:309)");
        }
        BorderStroke borderStrokeM272958b = (z14 || z15) ? null : cardBorder.m272958b(interfaceC3048a, (i14 >> 6) & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return borderStrokeM272958b;
    }

    /* renamed from: t */
    public static final InterfaceC2006f1 m236104t(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        float fM134762p;
        interfaceC3048a.mo12271u(2025725901);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2025725901, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.cardPadding (EGDSTeamCardPositiveTheme.kt:509)");
        }
        if (z14) {
            if (z15) {
                interfaceC3048a.mo12271u(-579335270);
                fM134762p = C18518c.f60317a.m48171I0(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(-579333966);
                fM134762p = C18518c.f60317a.m48163H0(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
        } else {
            fM134762p = C42759h.m134762p(0);
        }
        InterfaceC2006f1 interfaceC2006f1M7338a = C1998d1.m7338a(fM134762p);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    @NotNull
    /* renamed from: u */
    public static final RoundedCornerShape m236105u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2131052509);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2131052509, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.cardShape (EGDSTeamCardPositiveTheme.kt:480)");
        }
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48115B0(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    /* renamed from: v */
    public static final InterfaceC2006f1 m236106v(EGDSCardContentCheckout eGDSCardContentCheckout, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1232273606);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1232273606, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.contentPadding (EGDSTeamCardPositiveTheme.kt:502)");
        }
        InterfaceC2006f1 interfaceC2006f1M236104t = m236104t(eGDSCardContentCheckout.getWithContentPadding(), z14, interfaceC3048a, i14 & 112);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M236104t;
    }

    /* renamed from: w */
    public static final boolean m236107w(EnumC86967c enumC86967c, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(540679733);
        if (C3049b.m12463J()) {
            C3049b.m12472S(540679733, i14, -1, "com.expediagroup.egds.components.checkout.composables.card.shouldShowPlaceholderBorder (EGDSTeamCardPositiveTheme.kt:520)");
        }
        boolean z16 = (enumC86967c != EnumC86967c.f359241f || z14 || z15) ? false : true;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z16;
    }
}
