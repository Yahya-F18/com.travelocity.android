package xn2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsStandardBadge;
import iq1.C35325f;
import j30.AnsweringTravellerQuestionsQuery;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EGDSCardAttributes;
import sn2.AbstractC69419a;
import tn2.C73784b;
import tn2.C73788f;
import vn2.AbstractC78110a;
import vn2.AbstractC78111b;
import xn2.C83486g0;

/* compiled from: TravelerQAForm.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aL\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001ab\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a5\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00152\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#\u001aB\u0010%\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020$2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b%\u0010&¨\u0006'²\u0006\f\u0010!\u001a\u00020 8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lvn2/b;", "travelerQaState", "Lj30/a$c;", "formData", "Lkotlin/Function1;", "Lsn2/a;", "Lkotlin/ParameterName;", "name", "event", "", "onEvent", "n", "(Landroidx/compose/ui/Modifier;Lvn2/b;Lj30/a$c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "isAppShellModelEnabled", "state", "isHcomAiThemeUpdatesEnabled", "p", "(Landroidx/compose/ui/Modifier;ZLj30/a$c;Lkotlin/jvm/functions/Function1;Lvn2/b;ZLandroidx/compose/runtime/a;II)V", "", "heading", "s", "(Ljava/lang/String;ZZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lge/r7;", "badge", "k", "(Landroidx/compose/ui/Modifier;Lge/r7;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, "", "maxLines", "Lmd3/a;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "x", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ILmd3/a;Landroidx/compose/runtime/a;II)V", "Lvn2/a;", "A", "(Lvn2/a;Lkotlin/jvm/functions/Function1;Lj30/a$c;)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xn2.g0 */
/* loaded from: classes2.dex */
public final class C83486g0 {

    /* compiled from: TravelerQAForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.g0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardAttributes f344223d;

        /* renamed from: e */
        public final /* synthetic */ boolean f344224e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f344225f;

        public a(EGDSCardAttributes eGDSCardAttributes, boolean z14, Modifier modifier) {
            this.f344223d = eGDSCardAttributes;
            this.f344224e = z14;
            this.f344225f = modifier;
        }

        /* renamed from: a */
        public final void m263116a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1493558802, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAForm.<anonymous> (TravelerQAForm.kt:111)");
            }
            EGDSCardAttributes eGDSCardAttributes = this.f344223d;
            interfaceC3048a.mo12271u(-1483563352);
            Modifier modifierM7348k = this.f344224e ? this.f344225f : C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM7348k, null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263116a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQAForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.g0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f344226d;

        /* renamed from: e */
        public final /* synthetic */ AnsweringTravellerQuestionsQuery.Data f344227e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC69419a, Unit> f344228f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC78111b f344229g;

        /* renamed from: h */
        public final /* synthetic */ boolean f344230h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(boolean z14, AnsweringTravellerQuestionsQuery.Data data, Function1<? super AbstractC69419a, Unit> function1, AbstractC78111b abstractC78111b, boolean z15) {
            this.f344226d = z14;
            this.f344227e = data;
            this.f344228f = function1;
            this.f344229g = abstractC78111b;
            this.f344230h = z15;
        }

        /* renamed from: a */
        public final void m263117a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1857536385, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAForm.<anonymous> (TravelerQAForm.kt:92)");
            }
            C83486g0.m263105p(null, this.f344226d, this.f344227e, this.f344228f, this.f344229g, this.f344230h, interfaceC3048a, 196608, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m263117a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQAForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xn2.g0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AnsweringTravellerQuestionsQuery.Data f344231d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC69419a, Unit> f344232e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC78111b f344233f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AnsweringTravellerQuestionsQuery.Data data, Function1<? super AbstractC69419a, Unit> function1, AbstractC78111b abstractC78111b) {
            this.f344231d = data;
            this.f344232e = function1;
            this.f344233f = abstractC78111b;
        }

        /* renamed from: h */
        public static final Unit m263119h(Function1 function1, AnsweringTravellerQuestionsQuery.Data data, AbstractC78110a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C83486g0.m263089A(it, function1, data);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m263120g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(669439421, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAFormContent.<anonymous>.<anonymous> (TravelerQAForm.kt:189)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TravelerQAFormInputView");
            AnsweringTravellerQuestionsQuery.Data data = this.f344231d;
            Function1<AbstractC69419a, Unit> function1 = this.f344232e;
            AbstractC78111b abstractC78111b = this.f344233f;
            interfaceC3048a.mo12271u(-1634563696);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f344232e) | interfaceC3048a.mo12203Q(this.f344231d);
            final Function1<AbstractC69419a, Unit> function12 = this.f344232e;
            final AnsweringTravellerQuestionsQuery.Data data2 = this.f344231d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xn2.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83486g0.c.m263119h(function12, data2, (AbstractC78110a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C83519r0.m263207j(modifierM15206a, data, function1, abstractC78111b, (Function1) objMo12199O, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263120g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m263089A(@NotNull AbstractC78110a event, @NotNull Function1<? super AbstractC69419a, Unit> onEvent, AnsweringTravellerQuestionsQuery.Data data) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        if (event instanceof AbstractC78110a.a) {
            onEvent.invoke(new AbstractC69419a.h(C73788f.f298122a.m232673d(data)));
        } else {
            if (!(event instanceof AbstractC78110a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            onEvent.invoke(new AbstractC69419a.f(C73784b.m232632d(data)));
        }
    }

    /* renamed from: k */
    public static final void m263100k(Modifier modifier, @NotNull final EgdsStandardBadge badge, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Modifier modifierM241495c;
        Intrinsics.checkNotNullParameter(badge, "badge");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1256129687);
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
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(badge) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1256129687, i16, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQABadge (TravelerQAForm.kt:246)");
            }
            final String accessibility = badge.getAccessibility();
            interfaceC3048aMo12172C.mo12271u(1758548913);
            if (accessibility == null) {
                modifierM241495c = null;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(592203773);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibility);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: xn2.c0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C83486g0.m263101l(accessibility, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (modifierM241495c == null) {
                modifierM241495c = Modifier.INSTANCE;
            }
            C35325f.m105605c(modifier3.then(modifierM241495c), new EgdsStandardBadge(badge.getAccessibility(), "TravelerQABetaBadge", badge.getText(), badge.getTheme(), "large", badge.getGraphic(), null), null, interfaceC3048aMo12172C, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83486g0.m263102m(modifier2, badge, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m263101l(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m263102m(Modifier modifier, EgdsStandardBadge egdsStandardBadge, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263100k(modifier, egdsStandardBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00fb  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263103n(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final vn2.AbstractC78111b r24, final j30.AnsweringTravellerQuestionsQuery.Data r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super sn2.AbstractC69419a, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn2.C83486g0.m263103n(androidx.compose.ui.Modifier, vn2.b, j30.a$c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: o */
    public static final Unit m263104o(Modifier modifier, AbstractC78111b abstractC78111b, AnsweringTravellerQuestionsQuery.Data data, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263103n(modifier, abstractC78111b, data, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0177  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263105p(androidx.compose.p019ui.Modifier r27, boolean r28, final j30.AnsweringTravellerQuestionsQuery.Data r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super sn2.AbstractC69419a, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final vn2.AbstractC78111b r31, boolean r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn2.C83486g0.m263105p(androidx.compose.ui.Modifier, boolean, j30.a$c, kotlin.jvm.functions.Function1, vn2.b, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m263106q(Modifier modifier, boolean z14, AnsweringTravellerQuestionsQuery.Data data, Function1 function1, AbstractC78111b abstractC78111b, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m263105p(modifier, z14, data, function1, abstractC78111b, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m263107r(AnsweringTravellerQuestionsQuery.Data data, Function1 function1) {
        function1.invoke(new AbstractC69419a.i(C73784b.m232631c(data)));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263108s(final java.lang.String r15, boolean r16, boolean r17, final androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn2.C83486g0.m263108s(java.lang.String, boolean, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final AbstractC52073a m263109t(boolean z14) {
        return z14 ? new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null) : new AbstractC52073a.f(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null);
    }

    /* renamed from: u */
    public static final AbstractC52073a m263110u(InterfaceC53426d3<? extends AbstractC52073a> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: v */
    public static final Unit m263111v(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m263112w(String str, boolean z14, boolean z15, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m263108s(str, z14, z15, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263113x(androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final java.lang.String r20, int r21, md3.AbstractC52073a r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn2.C83486g0.m263113x(androidx.compose.ui.Modifier, java.lang.String, int, md3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m263114y(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m263115z(Modifier modifier, String str, int i14, AbstractC52073a abstractC52073a, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m263113x(modifier, str, i14, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
