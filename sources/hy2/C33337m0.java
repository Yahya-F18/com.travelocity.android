package hy2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2234m;
import androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2246y;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import hy2.C33337m0;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p638uc.AiAgentEntryPointFragment;
import p658v0.C76975c;
import tz2.InterfaceC74590v;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: AiAgentCarousel.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\u001aU\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a7\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aE\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001aE\u0010\u0018\u001a\u00020\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0001¢\u0006\u0004\b\u0018\u0010\u0015\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c¨\u0006$²\u0006\u000e\u0010\"\u001a\u00020!8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020!8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "isHcom", "Ln0/i1;", "", "selectedSuggestionState", "", "Lhy2/o0;", "suggestions", "Luc/j;", "aiAgentEntryPointFragment", "Lkotlin/Function0;", "", "onClick", "l", "(ZLn0/i1;Ljava/util/List;Luc/j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "z", "(Ln0/i1;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "w", "(Ljava/util/List;Ln0/i1;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Luc/d$a;", LayoutGridElement.JSON_PROPERTY_ROWS, "t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "getBexAiAgentListSuggestions", "()Ljava/util/List;", "BexAiAgentListSuggestions", "b", "getHcomAiAgentListSuggestions", "HcomAiAgentListSuggestions", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hy2.m0 */
/* loaded from: classes2.dex */
public final class C33337m0 {

    /* renamed from: a */
    @NotNull
    public static final List<AiAgentTextSuggestion> f125599a = C41063f.m123533t(new AiAgentTextSuggestion("Get travel inspiration"), new AiAgentTextSuggestion("Plan a trip"), new AiAgentTextSuggestion("Book a hotel"), new AiAgentTextSuggestion("Find things to do"), new AiAgentTextSuggestion("Find a restaurant"), new AiAgentTextSuggestion("Book a flight"), new AiAgentTextSuggestion("Plan on a budget"));

    /* renamed from: b */
    @NotNull
    public static final List<AiAgentTextSuggestion> f125600b = C41063f.m123533t(new AiAgentTextSuggestion("Plan a trip"), new AiAgentTextSuggestion("Change booking"), new AiAgentTextSuggestion("Get travel inspiration"), new AiAgentTextSuggestion("See cancel options"), new AiAgentTextSuggestion("Find a restaurant"), new AiAgentTextSuggestion("Track refund"), new AiAgentTextSuggestion("Message hotel"), new AiAgentTextSuggestion("Resend confirmation"));

    /* compiled from: AiAgentCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.m0$a */
    public static final class a implements Function4<InterfaceC2234m, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AiAgentTextSuggestion> f125601d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f125602e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f125603f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f125604g;

        public a(List<AiAgentTextSuggestion> list, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Function0<Unit> function0) {
            this.f125601d = list;
            this.f125602e = interfaceC53449i1;
            this.f125603f = interfaceC74590v;
            this.f125604g = function0;
        }

        /* renamed from: h */
        public static final Unit m98700h(InterfaceC53449i1 interfaceC53449i1, AiAgentTextSuggestion aiAgentTextSuggestion, InterfaceC74590v interfaceC74590v, Function0 function0) {
            interfaceC53449i1.setValue(aiAgentTextSuggestion.getPayload());
            InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98850b(aiAgentTextSuggestion.getPayload(), "pills"), null, 2, null);
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m98701g(InterfaceC2234m items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(161765953, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentStaticQuickReplies.<anonymous>.<anonymous>.<anonymous> (AiAgentCarousel.kt:147)");
            }
            final AiAgentTextSuggestion aiAgentTextSuggestion = this.f125601d.get(i14);
            if (aiAgentTextSuggestion.getPayload() != null) {
                Modifier modifierM7559C = C2043r1.m7559C(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48302Y4(interfaceC3048a, C18518c.f60318b), 1, null);
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340252f), new AbstractC82436f.Leading(C18515R.drawable.icon__subdirectory_arrow_right, null, 2, null), aiAgentTextSuggestion.getPayload(), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
                interfaceC3048a.mo12271u(1204503277);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f125602e) | interfaceC3048a.mo12268t(aiAgentTextSuggestion) | interfaceC3048a.mo12203Q(this.f125603f) | interfaceC3048a.mo12268t(this.f125604g);
                final InterfaceC53449i1<String> interfaceC53449i1 = this.f125602e;
                final InterfaceC74590v interfaceC74590v = this.f125603f;
                final Function0<Unit> function0 = this.f125604g;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hy2.l0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33337m0.a.m98700h(interfaceC53449i1, aiAgentTextSuggestion, interfaceC74590v, function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7559C, null, interfaceC3048a, 0, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2234m interfaceC2234m, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m98701g(interfaceC2234m, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m98669A() {
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m98670B(InterfaceC74590v interfaceC74590v, Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98850b(null, "disabledInput"), null, 2, null);
        if (function0 != null) {
            interfaceC53449i1.setValue("");
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m98671C(InterfaceC74590v interfaceC74590v, Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98850b(null, "disabledInput"), null, 2, null);
        if (function0 != null) {
            interfaceC53449i1.setValue("");
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m98672D(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98698z(interfaceC53449i1, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019b  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98684l(boolean r34, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r35, java.util.List<hy2.AiAgentTextSuggestion> r36, p638uc.AiAgentEntryPointFragment r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33337m0.m98684l(boolean, n0.i1, java.util.List, uc.j, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final int m98685m(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: n */
    public static final Unit m98686n(boolean z14, InterfaceC53449i1 interfaceC53449i1, List list, AiAgentEntryPointFragment aiAgentEntryPointFragment, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98684l(z14, interfaceC53449i1, list, aiAgentEntryPointFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m98687o(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: p */
    public static final int m98688p(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: q */
    public static final void m98689q(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: r */
    public static final Unit m98690r(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m98687o(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m98689q(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m98691s(InterfaceC74590v interfaceC74590v) {
        InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98849a(), null, 2, null);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0150  */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object, java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98692t(@org.jetbrains.annotations.NotNull final java.util.List<p638uc.AiAgentEntryPointCarouselFragment.Row> r31, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r32, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33337m0.m98692t(java.util.List, n0.i1, tz2.v, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m98693u(InterfaceC53449i1 interfaceC53449i1, String str, InterfaceC74590v interfaceC74590v, Function0 function0) {
        interfaceC53449i1.setValue(str);
        InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98850b(str, "pills"), null, 2, null);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m98694v(List list, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98692t(list, interfaceC53449i1, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98695w(@org.jetbrains.annotations.NotNull final java.util.List<hy2.AiAgentTextSuggestion> r19, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r20, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33337m0.m98695w(java.util.List, n0.i1, tz2.v, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m98696x(List list, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, Function0 function0, InterfaceC2246y LazyHorizontalStaggeredGrid) {
        Intrinsics.checkNotNullParameter(LazyHorizontalStaggeredGrid, "$this$LazyHorizontalStaggeredGrid");
        InterfaceC2246y.m8421l(LazyHorizontalStaggeredGrid, list.size(), null, null, null, C76975c.m241306c(161765953, true, new a(list, interfaceC53449i1, interfaceC74590v, function0)), 14, null);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m98697y(List list, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98695w(list, interfaceC53449i1, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98698z(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r27, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33337m0.m98698z(n0.i1, tz2.v, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }
}
