package n13;

import a23.C0148b;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import d23.C21199a;
import f23.InterfaceC26302c;
import java.util.List;
import kotlin.C45951c;
import kotlin.C45960l;
import kotlin.C45968t;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import o03.CheckBox;
import o03.IdentityButton;
import o03.IdentityLegalConsentPopupComponent;
import o03.IdentitySocialButton;
import o03.IdentitySpannableTextField;
import o03.PlainText;
import o03.SpannableText;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import v03.C76996b;
import v03.EventData;
import v03.InterfaceC76995a;
import z13.C86523a;
import z13.C86524b;
import z13.C86526d;
import za3.C87005e;

/* compiled from: LegalConsentPopup.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0011\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aa\u0010%\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u001f2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030!2\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0003¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010(\u001a\u00020\u0003*\u00020'2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010+\u001a\u00020\u0003*\u00020*H\u0007¢\u0006\u0004\b+\u0010,\u001a\u0011\u0010.\u001a\u00020\u001d*\u00020-¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lo03/b3;", "Lf23/c;", "viewModel", "", "g", "(Lo03/b3;Lf23/c;Landroidx/compose/runtime/a;I)V", "Ln13/a;", "legalConsentPopUpViewModel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/b3;Ln13/a;Lf23/c;Landroidx/compose/runtime/a;I)V", "Lv03/a;", "analytics", "d", "(Lo03/b3;Ln13/a;Lv03/a;Lf23/c;Landroidx/compose/runtime/a;I)V", "Lo03/i;", "Lw1/a;", "toggleableState", "n", "(Lo03/i;Lw1/a;Lv03/a;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lo03/l1;", "identityButton", "Lkotlin/Function0;", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lo03/l1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lo03/i$b;", "fragments", "", "isEnabled", "Ln0/i1;", "state", "Lkotlin/Function1;", "onCheckChanged", "", "error", "b", "(Landroidx/compose/ui/Modifier;Lo03/i$b;ZLn0/i1;Lkotlin/jvm/functions/Function1;Lf23/c;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lo03/b3$f;", "e", "(Lo03/b3$f;Lf23/c;Landroidx/compose/runtime/a;I)V", "Lo03/b3$e;", PhoneLaunchActivity.TAG, "(Lo03/b3$e;Landroidx/compose/runtime/a;I)V", "Lo03/w4;", "m", "(Lo03/w4;)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n13.c */
/* loaded from: classes3.dex */
public final class C53610c {

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: n13.c$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f214724d;

        /* renamed from: e */
        public final /* synthetic */ IdentityButton f214725e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f214726f;

        /* renamed from: g */
        public final /* synthetic */ int f214727g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, IdentityButton identityButton, Function0<Unit> function0, int i14) {
            super(2);
            this.f214724d = modifier;
            this.f214725e = identityButton;
            this.f214726f = function0;
            this.f214727g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53610c.m168051a(this.f214724d, this.f214725e, this.f214726f, interfaceC3048a, C53512x1.m167679a(this.f214727g | 1));
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: n13.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f214728d;

        /* renamed from: e */
        public final /* synthetic */ CheckBox.EgdsTextLabel f214729e;

        /* renamed from: f */
        public final /* synthetic */ boolean f214730f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f214731g;

        /* renamed from: h */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f214732h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC26302c f214733i;

        /* renamed from: j */
        public final /* synthetic */ String f214734j;

        /* renamed from: k */
        public final /* synthetic */ int f214735k;

        /* renamed from: l */
        public final /* synthetic */ int f214736l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, CheckBox.EgdsTextLabel egdsTextLabel, boolean z14, InterfaceC53449i1<EnumC78664a> interfaceC53449i1, Function1<? super EnumC78664a, Unit> function1, InterfaceC26302c interfaceC26302c, String str, int i14, int i15) {
            super(2);
            this.f214728d = modifier;
            this.f214729e = egdsTextLabel;
            this.f214730f = z14;
            this.f214731g = interfaceC53449i1;
            this.f214732h = function1;
            this.f214733i = interfaceC26302c;
            this.f214734j = str;
            this.f214735k = i14;
            this.f214736l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53610c.m168052b(this.f214728d, this.f214729e, this.f214730f, this.f214731g, this.f214732h, this.f214733i, this.f214734j, interfaceC3048a, C53512x1.m167679a(this.f214735k | 1), this.f214736l);
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: n13.c$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f214737d;

        /* renamed from: e */
        public final /* synthetic */ CheckBox.EgdsTextLabel f214738e;

        /* renamed from: f */
        public final /* synthetic */ boolean f214739f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f214740g;

        /* renamed from: h */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f214741h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC26302c f214742i;

        /* renamed from: j */
        public final /* synthetic */ String f214743j;

        /* renamed from: k */
        public final /* synthetic */ int f214744k;

        /* renamed from: l */
        public final /* synthetic */ int f214745l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Modifier modifier, CheckBox.EgdsTextLabel egdsTextLabel, boolean z14, InterfaceC53449i1<EnumC78664a> interfaceC53449i1, Function1<? super EnumC78664a, Unit> function1, InterfaceC26302c interfaceC26302c, String str, int i14, int i15) {
            super(2);
            this.f214737d = modifier;
            this.f214738e = egdsTextLabel;
            this.f214739f = z14;
            this.f214740g = interfaceC53449i1;
            this.f214741h = function1;
            this.f214742i = interfaceC26302c;
            this.f214743j = str;
            this.f214744k = i14;
            this.f214745l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53610c.m168052b(this.f214737d, this.f214738e, this.f214739f, this.f214740g, this.f214741h, this.f214742i, this.f214743j, interfaceC3048a, C53512x1.m167679a(this.f214744k | 1), this.f214745l);
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: n13.c$d */
    public static final class d extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityLegalConsentPopupComponent f214746d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76995a f214747e;

        /* renamed from: f */
        public final /* synthetic */ C53608a f214748f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent, InterfaceC76995a interfaceC76995a, C53608a c53608a) {
            super(1);
            this.f214746d = identityLegalConsentPopupComponent;
            this.f214747e = interfaceC76995a;
            this.f214748f = c53608a;
        }

        /* renamed from: a */
        public final void m168065a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CheckBox checkBoxM271538c = C86524b.m271538c(this.f214746d.getConsentCheckBox());
            if (checkBoxM271538c != null) {
                C53610c.m168064n(checkBoxM271538c, it, this.f214747e);
            }
            this.f214748f.m168043i(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m168065a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: n13.c$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C53608a f214749d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C53608a c53608a) {
            super(1);
            this.f214749d = c53608a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String value = this.f214749d.m168035a().getValue();
            if (value != null) {
                C77035t.m241632d0(semantics, value);
            }
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n13.c$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityLegalConsentPopupComponent f214750d;

        /* renamed from: e */
        public final /* synthetic */ C53608a f214751e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76995a f214752f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent, C53608a c53608a, InterfaceC76995a interfaceC76995a) {
            super(0);
            this.f214750d = identityLegalConsentPopupComponent;
            this.f214751e = c53608a;
            this.f214752f = interfaceC76995a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC76995a interfaceC76995a;
            EventData eventDataM271543c = C86526d.m271543c(this.f214750d);
            if (eventDataM271543c != null && (interfaceC76995a = this.f214752f) != null) {
                C76996b.m241365b(interfaceC76995a, eventDataM271543c);
            }
            this.f214751e.m168041g();
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n13.c$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityLegalConsentPopupComponent f214753d;

        /* renamed from: e */
        public final /* synthetic */ C53608a f214754e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76995a f214755f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent, C53608a c53608a, InterfaceC76995a interfaceC76995a) {
            super(0);
            this.f214753d = identityLegalConsentPopupComponent;
            this.f214754e = c53608a;
            this.f214755f = interfaceC76995a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC76995a interfaceC76995a;
            EventData eventDataM271542b = C86526d.m271542b(this.f214753d);
            if (eventDataM271542b != null && (interfaceC76995a = this.f214755f) != null) {
                C76996b.m241365b(interfaceC76995a, eventDataM271542b);
            }
            this.f214754e.m168040f();
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: n13.c$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityLegalConsentPopupComponent f214756d;

        /* renamed from: e */
        public final /* synthetic */ C53608a f214757e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC26302c f214758f;

        /* renamed from: g */
        public final /* synthetic */ int f214759g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent, C53608a c53608a, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f214756d = identityLegalConsentPopupComponent;
            this.f214757e = c53608a;
            this.f214758f = interfaceC26302c;
            this.f214759g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53610c.m168053c(this.f214756d, this.f214757e, this.f214758f, interfaceC3048a, C53512x1.m167679a(this.f214759g | 1));
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: n13.c$i */
    public static final class i extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckBox f214760d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76995a f214761e;

        /* renamed from: f */
        public final /* synthetic */ C53608a f214762f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(CheckBox checkBox, InterfaceC76995a interfaceC76995a, C53608a c53608a) {
            super(1);
            this.f214760d = checkBox;
            this.f214761e = interfaceC76995a;
            this.f214762f = c53608a;
        }

        /* renamed from: a */
        public final void m168066a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C53610c.m168064n(this.f214760d, it, this.f214761e);
            this.f214762f.m168044j();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m168066a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: n13.c$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityLegalConsentPopupComponent f214763d;

        /* renamed from: e */
        public final /* synthetic */ C53608a f214764e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76995a f214765f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC26302c f214766g;

        /* renamed from: h */
        public final /* synthetic */ int f214767h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent, C53608a c53608a, InterfaceC76995a interfaceC76995a, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f214763d = identityLegalConsentPopupComponent;
            this.f214764e = c53608a;
            this.f214765f = interfaceC76995a;
            this.f214766g = interfaceC26302c;
            this.f214767h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53610c.m168054d(this.f214763d, this.f214764e, this.f214765f, this.f214766g, interfaceC3048a, C53512x1.m167679a(this.f214767h | 1));
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: n13.c$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityLegalConsentPopupComponent.TermsAndConditionsText f214768d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f214769e;

        /* renamed from: f */
        public final /* synthetic */ int f214770f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(IdentityLegalConsentPopupComponent.TermsAndConditionsText termsAndConditionsText, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f214768d = termsAndConditionsText;
            this.f214769e = interfaceC26302c;
            this.f214770f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53610c.m168055e(this.f214768d, this.f214769e, interfaceC3048a, C53512x1.m167679a(this.f214770f | 1));
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: n13.c$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityLegalConsentPopupComponent.RegulationInformationText f214771d;

        /* renamed from: e */
        public final /* synthetic */ int f214772e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(IdentityLegalConsentPopupComponent.RegulationInformationText regulationInformationText, int i14) {
            super(2);
            this.f214771d = regulationInformationText;
            this.f214772e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53610c.m168056f(this.f214771d, interfaceC3048a, C53512x1.m167679a(this.f214772e | 1));
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: n13.c$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityLegalConsentPopupComponent f214773d;

        /* renamed from: e */
        public final /* synthetic */ C53608a f214774e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC26302c f214775f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent, C53608a c53608a, InterfaceC26302c interfaceC26302c) {
            super(2);
            this.f214773d = identityLegalConsentPopupComponent;
            this.f214774e = c53608a;
            this.f214775f = interfaceC26302c;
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
                C3049b.m12472S(-1093093353, i14, -1, "com.eg.universal_login.ui.common.component.creation.consent.popup.ToLegalConsentPopup.<anonymous> (LegalConsentPopup.kt:65)");
            }
            C53610c.m168053c(this.f214773d, this.f214774e, this.f214775f, interfaceC3048a, 72);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: n13.c$n */
    public /* synthetic */ class n extends FunctionReferenceImpl implements Function0<Unit> {
        public n(Object obj) {
            super(0, obj, C53608a.class, "onDismiss", "onDismiss()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C53608a) this.receiver).m168042h();
        }
    }

    /* compiled from: LegalConsentPopup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: n13.c$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityLegalConsentPopupComponent f214776d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f214777e;

        /* renamed from: f */
        public final /* synthetic */ int f214778f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f214776d = identityLegalConsentPopupComponent;
            this.f214777e = interfaceC26302c;
            this.f214778f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53610c.m168057g(this.f214776d, this.f214777e, interfaceC3048a, C53512x1.m167679a(this.f214778f | 1));
        }
    }

    /* renamed from: a */
    public static final void m168051a(Modifier modifier, IdentityButton identityButton, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1057330339);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1057330339, i14, -1, "com.eg.universal_login.ui.common.component.creation.consent.popup.Button (LegalConsentPopup.kt:179)");
        }
        EGDSButtonKt.m45617f(C45951c.m144709c(identityButton, true), function0, modifier, null, interfaceC3048aMo12172C, ((i14 >> 3) & 112) | ((i14 << 6) & 896), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(modifier, identityButton, function0, i14));
        }
    }

    /* renamed from: b */
    public static final void m168052b(Modifier modifier, CheckBox.EgdsTextLabel egdsTextLabel, boolean z14, InterfaceC53449i1<EnumC78664a> interfaceC53449i1, Function1<? super EnumC78664a, Unit> function1, InterfaceC26302c interfaceC26302c, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Modifier modifier2;
        String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2111664211);
        Modifier modifier3 = (i15 & 1) != 0 ? Modifier.INSTANCE : modifier;
        String str3 = (i15 & 64) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(2111664211, i14, -1, "com.eg.universal_login.ui.common.component.creation.consent.popup.Checkbox (LegalConsentPopup.kt:199)");
        }
        if (egdsTextLabel == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new b(modifier3, egdsTextLabel, z14, interfaceC53449i1, function1, interfaceC26302c, str3, i14, i15));
                return;
            }
            return;
        }
        if (egdsTextLabel.getPlainText() != null) {
            interfaceC3048aMo12172C.mo12197N(-45078915);
            PlainText plainText = egdsTextLabel.getPlainText();
            String text = plainText != null ? plainText.getText() : null;
            if (text == null) {
                text = "";
            }
            int i16 = i14 << 3;
            String str4 = str3;
            C18448p.m46205g(text, modifier3, interfaceC53449i1, z14, false, null, null, str4, function1, null, interfaceC3048aMo12172C, (i16 & 29360128) | (i16 & 112) | ((i14 >> 3) & 896) | (i16 & 7168) | ((i14 << 12) & 234881024), 624);
            interfaceC3048aMo12172C.mo12221Z();
            modifier2 = modifier3;
            str2 = str4;
        } else {
            Modifier modifier4 = modifier3;
            String str5 = str3;
            interfaceC3048aMo12172C.mo12197N(-45078647);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion.m12809l();
            interfaceC3048aMo12172C.mo12197N(693286680);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048aMo12172C, 48);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifier4);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            modifier2 = modifier4;
            C18448p.m46205g("", C2043r1.m7557A(companion3, c18518c.m48144E5(interfaceC3048aMo12172C, i17)), interfaceC53449i1, false, false, null, null, null, function1, null, interfaceC3048aMo12172C, ((i14 >> 3) & 896) | 6 | (234881024 & (i14 << 12)), 760);
            Modifier modifierM7352o = C1998d1.m7352o(companion3, c18518c.m48516z4(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 12, null);
            interfaceC3048aMo12172C.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            SpannableText spannableText = egdsTextLabel.getSpannableText();
            interfaceC3048aMo12172C.mo12197N(1331062356);
            if (spannableText != null) {
                C45960l.m144746b(spannableText, interfaceC26302c, null, interfaceC3048aMo12172C, ((i14 >> 12) & 112) | 8, 2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(-785670950);
            if (str5 != null) {
                C18465v0.m46468a(str5, new AbstractC52073a.b(null, EnumC52075c.f208137h, 0, null, 13, null), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7565I(companion3, companion.m12808k(), false, 2, null), 0.0f, c18518c.m48275V0(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), "checkboxError"), 0, 0, null, interfaceC3048aMo12172C, ((i14 >> 18) & 14) | (AbstractC52073a.b.f208126f << 3), 56);
                str2 = str5;
            } else {
                str2 = str5;
            }
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new c(modifier2, egdsTextLabel, z14, interfaceC53449i1, function1, interfaceC26302c, str2, i14, i15));
        }
    }

    /* renamed from: c */
    public static final void m168053c(IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent, C53608a c53608a, InterfaceC26302c interfaceC26302c, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier.Companion companion;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1835119170);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1835119170, i14, -1, "com.eg.universal_login.ui.common.component.creation.consent.popup.ConsentPopupContent (LegalConsentPopup.kt:79)");
        }
        InterfaceC76995a interfaceC76995a = (InterfaceC76995a) interfaceC3048aMo12172C.mo12231e(C21199a.m62288a());
        Modifier.Companion companion2 = Modifier.INSTANCE;
        Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7573h(companion2, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
        InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
        interfaceC3048aMo12172C.mo12197N(-483455358);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM6667f);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048aMo12172C.mo12197N(948273967);
        if (c53608a.m168036b().getValue().booleanValue()) {
            IdentityLegalConsentPopupComponent.RegulationInformationText regulationInformationText = identityLegalConsentPopupComponent.getRegulationInformationText();
            interfaceC3048aMo12172C.mo12197N(948274066);
            if (regulationInformationText != null) {
                m168056f(regulationInformationText, interfaceC3048aMo12172C, 8);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            IdentityLegalConsentPopupComponent.TermsAndConditionsText termsAndConditionsText = identityLegalConsentPopupComponent.getTermsAndConditionsText();
            if (termsAndConditionsText != null) {
                m168055e(termsAndConditionsText, interfaceC26302c, interfaceC3048aMo12172C, 8 | ((i14 >> 3) & 112));
            }
        }
        interfaceC3048aMo12172C.mo12221Z();
        CheckBox checkBoxM271538c = C86524b.m271538c(identityLegalConsentPopupComponent.getConsentCheckBox());
        CheckBox.EgdsTextLabel egdsTextLabel = checkBoxM271538c != null ? checkBoxM271538c.getEgdsTextLabel() : null;
        CheckBox checkBoxM271538c2 = C86524b.m271538c(identityLegalConsentPopupComponent.getConsentCheckBox());
        m168052b(null, egdsTextLabel, checkBoxM271538c2 != null ? checkBoxM271538c2.getEnabled() : false, c53608a.m168037c(), new d(identityLegalConsentPopupComponent, interfaceC76995a, c53608a), interfaceC26302c, c53608a.m168035a().getValue(), interfaceC3048aMo12172C, ((i14 << 9) & 458752) | 64, 1);
        m168054d(identityLegalConsentPopupComponent, c53608a, interfaceC76995a, interfaceC26302c, interfaceC3048aMo12172C, ((i14 << 3) & 7168) | 584);
        IdentityLegalConsentPopupComponent.ContinueButton continueButton = identityLegalConsentPopupComponent.getContinueButton();
        IdentityButton identityButton = continueButton != null ? continueButton.getIdentityButton() : null;
        interfaceC3048aMo12172C.mo12197N(948274883);
        if (identityButton == null) {
            companion = companion2;
            i15 = 64;
        } else {
            IdentityButton identityButton2 = identityButton;
            companion = companion2;
            i15 = 64;
            m168051a(C77028m.m241498f(C2043r1.m7573h(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), false, new e(c53608a), 1, null), identityButton2, new f(identityLegalConsentPopupComponent, c53608a, interfaceC76995a), interfaceC3048aMo12172C, 64);
        }
        interfaceC3048aMo12172C.mo12221Z();
        IdentityLegalConsentPopupComponent.CancelButton cancelButton = identityLegalConsentPopupComponent.getCancelButton();
        IdentityButton identityButton3 = cancelButton != null ? cancelButton.getIdentityButton() : null;
        interfaceC3048aMo12172C.mo12197N(-1777518330);
        if (identityButton3 != null) {
            m168051a(C2043r1.m7573h(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), identityButton3, new g(identityLegalConsentPopupComponent, c53608a, interfaceC76995a), interfaceC3048aMo12172C, i15);
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(identityLegalConsentPopupComponent, c53608a, interfaceC26302c, i14));
        }
    }

    /* renamed from: d */
    public static final void m168054d(IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent, C53608a c53608a, InterfaceC76995a interfaceC76995a, InterfaceC26302c interfaceC26302c, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48461s5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1835753183);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1835753183, i14, -1, "com.eg.universal_login.ui.common.component.creation.consent.popup.SubCheckBoxes (LegalConsentPopup.kt:143)");
        }
        Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
        interfaceC3048aMo12172C.mo12197N(-483455358);
        boolean z14 = false;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7352o);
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
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2044s c2044s = C2044s.f10280a;
        List<CheckBox> listM271539d = C86524b.m271539d(identityLegalConsentPopupComponent.getConsentCheckBox());
        interfaceC3048aMo12172C.mo12197N(1001904356);
        if (listM271539d != null) {
            int i15 = 0;
            for (Object obj : listM271539d) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                CheckBox checkBox = (CheckBox) obj;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                if (i15 == 1) {
                    interfaceC3048aMo12172C.mo12197N(-722842046);
                    fM48461s5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                } else {
                    interfaceC3048aMo12172C.mo12197N(-722842020);
                    fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                }
                interfaceC3048aMo12172C.mo12221Z();
                Modifier modifierM7352o2 = C1998d1.m7352o(companion2, 0.0f, fM48461s5, 0.0f, 0.0f, 13, null);
                CheckBox.EgdsTextLabel egdsTextLabel = checkBox.getEgdsTextLabel();
                CheckBox checkBoxM271538c = C86524b.m271538c(identityLegalConsentPopupComponent.getConsentCheckBox());
                m168052b(modifierM7352o2, egdsTextLabel, checkBoxM271538c != null ? checkBoxM271538c.getEnabled() : z14, c53608a.m168039e().get(i15), new i(checkBox, interfaceC76995a, c53608a), interfaceC26302c, null, interfaceC3048aMo12172C, ((i14 << 6) & 458752) | 64, 64);
                i15 = i16;
                z14 = z14;
            }
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(identityLegalConsentPopupComponent, c53608a, interfaceC76995a, interfaceC26302c, i14));
        }
    }

    /* renamed from: e */
    public static final void m168055e(@NotNull IdentityLegalConsentPopupComponent.TermsAndConditionsText termsAndConditionsText, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC26302c interfaceC26302c;
        Intrinsics.checkNotNullParameter(termsAndConditionsText, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-71104457);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-71104457, i14, -1, "com.eg.universal_login.ui.common.component.creation.consent.popup.ToEGDSLink (LegalConsentPopup.kt:245)");
        }
        IdentitySpannableTextField.Text text = termsAndConditionsText.getIdentitySpannableTextField().getText();
        SpannableText spannableText = text != null ? text.getSpannableText() : null;
        if (spannableText == null) {
            interfaceC26302c = viewModel;
        } else {
            interfaceC26302c = viewModel;
            C45960l.m144746b(spannableText, interfaceC26302c, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, (i14 & 112) | 8, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(termsAndConditionsText, interfaceC26302c, i14));
        }
    }

    /* renamed from: f */
    public static final void m168056f(@NotNull IdentityLegalConsentPopupComponent.RegulationInformationText regulationInformationText, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(regulationInformationText, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1656715708);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1656715708, i14, -1, "com.eg.universal_login.ui.common.component.creation.consent.popup.ToEGDSText (LegalConsentPopup.kt:253)");
        }
        C45968t.m144821a(regulationInformationText.getIdentityText(), C33519j.INSTANCE.m99528d(), interfaceC3048aMo12172C, 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new l(regulationInformationText, i14));
        }
    }

    /* renamed from: g */
    public static final void m168057g(@NotNull IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(identityLegalConsentPopupComponent, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-805787032);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-805787032, i14, -1, "com.eg.universal_login.ui.common.component.creation.consent.popup.ToLegalConsentPopup (LegalConsentPopup.kt:55)");
        }
        interfaceC3048aMo12172C.mo12197N(1360911090);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        Object obj = objMo12199O;
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            C53608a c53608aM271541a = C86526d.m271541a(identityLegalConsentPopupComponent);
            viewModel.mo78074b3(c53608aM271541a);
            interfaceC3048aMo12172C.mo12187I(c53608aM271541a);
            obj = c53608aM271541a;
        }
        C53608a c53608a = (C53608a) obj;
        interfaceC3048aMo12172C.mo12221Z();
        if (c53608a.m168038d().getValue().booleanValue()) {
            C87005e.m273033a(new AbstractC7990d.c(false, C76975c.m241305b(interfaceC3048aMo12172C, -1093093353, true, new m(identityLegalConsentPopupComponent, c53608a, viewModel)), 1, null), Modifier.INSTANCE, true, C0148b.m379a(C86526d.m271544d(identityLegalConsentPopupComponent)), new n(c53608a), interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 432, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(identityLegalConsentPopupComponent, viewModel, i14));
        }
    }

    /* renamed from: m */
    public static final boolean m168063m(@NotNull IdentitySocialButton identitySocialButton) {
        Intrinsics.checkNotNullParameter(identitySocialButton, "<this>");
        String egdsElementId = identitySocialButton.getEgdsElementId();
        return egdsElementId != null && StringsKt.m130301U(egdsElementId, "facebook", false, 2, null);
    }

    /* renamed from: n */
    public static final void m168064n(CheckBox checkBox, EnumC78664a enumC78664a, InterfaceC76995a interfaceC76995a) {
        if (enumC78664a == EnumC78664a.On) {
            EventData eventDataM271534a = C86523a.m271534a(checkBox);
            if (eventDataM271534a == null || interfaceC76995a == null) {
                return;
            }
            C76996b.m241365b(interfaceC76995a, eventDataM271534a);
            return;
        }
        EventData eventDataM271535b = C86523a.m271535b(checkBox);
        if (eventDataM271535b == null || interfaceC76995a == null) {
            return;
        }
        C76996b.m241365b(interfaceC76995a, eventDataM271535b);
    }
}
