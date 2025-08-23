package kotlin;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import d23.C21199a;
import f23.InterfaceC26302c;
import java.util.ArrayList;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.Icon;
import o03.IdentityTraderInfoAction;
import o03.IdentityTraderInfoComponent;
import o03.IdentityTraderInfoLink;
import o03.Link;
import o03.LinkAction;
import o03.PlainText;
import o03.SpannableText;
import o03.StandardLink;
import org.jetbrains.annotations.NotNull;
import r03.C63528a;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72105i;
import v03.C76996b;
import v03.InterfaceC76995a;
import v13.CenteredSheetInfoModel;
import v13.HttpURI;
import v13.InterfaceC77117i;
import x03.EnumC81359t;
import z13.C86525c;
import z13.C86529g;

/* compiled from: Link.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0005*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0005*\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u00002\u001a\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001aj\u0004\u0018\u0001`\u001cH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a?\u0010%\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!2\u001a\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001aj\u0004\u0018\u0001`\u001c2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lo03/l9;", "Lf23/c;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lo03/l9;Lf23/c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lo03/o9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/o9;Lf23/c;Landroidx/compose/runtime/a;I)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "size", "", "disabled", "", "id", "Lx03/t;", "iconPosition", "Ltc3/j;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;ZILx03/t;)Ltc3/j;", "Lo03/x6;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/x6;Lf23/c;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Lv13/i;", "Lcom/eg/universal_login/ui/common/model/OnLinkClick;", "onLinkClicked", "Ltc3/b;", "e", "(Lo03/l9;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ltc3/b;", "Lo03/f7;", "action", "Lv03/a;", "analytics", "g", "(Lo03/f7;Lkotlin/jvm/functions/Function1;Lv03/a;)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.l */
/* loaded from: classes3.dex */
public final class C45960l {

    /* compiled from: Link.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.l$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC77117i, Unit> {
        public a(Object obj) {
            super(1, obj, InterfaceC26302c.class, "onLinkTap", "onLinkTap(Lcom/eg/universal_login/ui/common/model/LinkActionModel;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77117i interfaceC77117i) {
            m144752r(interfaceC77117i);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m144752r(@NotNull InterfaceC77117i p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((InterfaceC26302c) this.receiver).mo78185i0(p04);
        }
    }

    /* compiled from: Link.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.l$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SpannableText f184601d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184602e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f184603f;

        /* renamed from: g */
        public final /* synthetic */ int f184604g;

        /* renamed from: h */
        public final /* synthetic */ int f184605h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SpannableText spannableText, InterfaceC26302c interfaceC26302c, Modifier modifier, int i14, int i15) {
            super(2);
            this.f184601d = spannableText;
            this.f184602e = interfaceC26302c;
            this.f184603f = modifier;
            this.f184604g = i14;
            this.f184605h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45960l.m144746b(this.f184601d, this.f184602e, this.f184603f, interfaceC3048a, C53512x1.m167679a(this.f184604g | 1), this.f184605h);
        }
    }

    /* compiled from: Link.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.l$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184606d;

        /* renamed from: e */
        public final /* synthetic */ StandardLink f184607e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76995a f184608f;

        /* compiled from: Link.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: m13.l$c$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC77117i, Unit> {
            public a(Object obj) {
                super(1, obj, InterfaceC26302c.class, "onLinkTap", "onLinkTap(Lcom/eg/universal_login/ui/common/model/LinkActionModel;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77117i interfaceC77117i) {
                m144753r(interfaceC77117i);
                return Unit.f159932a;
            }

            /* renamed from: r */
            public final void m144753r(@NotNull InterfaceC77117i p04) {
                Intrinsics.checkNotNullParameter(p04, "p0");
                ((InterfaceC26302c) this.receiver).mo78185i0(p04);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC26302c interfaceC26302c, StandardLink standardLink, InterfaceC76995a interfaceC76995a) {
            super(0);
            this.f184606d = interfaceC26302c;
            this.f184607e = standardLink;
            this.f184608f = interfaceC76995a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (C86529g.m271551a(this.f184606d)) {
                return;
            }
            C45960l.m144751g(this.f184607e.getAction().getLinkAction(), !C86529g.m271551a(this.f184606d) ? new a(this.f184606d) : null, this.f184608f);
        }
    }

    /* compiled from: Link.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.l$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ StandardLink f184609d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184610e;

        /* renamed from: f */
        public final /* synthetic */ int f184611f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(StandardLink standardLink, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f184609d = standardLink;
            this.f184610e = interfaceC26302c;
            this.f184611f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45960l.m144747c(this.f184609d, this.f184610e, interfaceC3048a, C53512x1.m167679a(this.f184611f | 1));
        }
    }

    /* compiled from: Link.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.l$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184612d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76995a f184613e;

        /* renamed from: f */
        public final /* synthetic */ IdentityTraderInfoAction.Analytics f184614f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC26302c interfaceC26302c, InterfaceC76995a interfaceC76995a, IdentityTraderInfoAction.Analytics analytics) {
            super(0);
            this.f184612d = interfaceC26302c;
            this.f184613e = interfaceC76995a;
            this.f184614f = analytics;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (C86529g.m271551a(this.f184612d)) {
                return;
            }
            InterfaceC76995a interfaceC76995a = this.f184613e;
            if (interfaceC76995a != null) {
                C76996b.m241365b(interfaceC76995a, C63528a.m197810a(this.f184614f.getClientSideAnalytics()));
            }
            this.f184612d.mo78078f0().setValue(Boolean.TRUE);
        }
    }

    /* compiled from: Link.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.l$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityTraderInfoLink f184615d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184616e;

        /* renamed from: f */
        public final /* synthetic */ int f184617f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(IdentityTraderInfoLink identityTraderInfoLink, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f184615d = identityTraderInfoLink;
            this.f184616e = interfaceC26302c;
            this.f184617f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45960l.m144745a(this.f184615d, this.f184616e, interfaceC3048a, C53512x1.m167679a(this.f184617f | 1));
        }
    }

    /* compiled from: Link.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.l$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ SpannableText.Content f184618d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC77117i, Unit> f184619e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76995a f184620f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(SpannableText.Content content, Function1<? super InterfaceC77117i, Unit> function1, InterfaceC76995a interfaceC76995a) {
            super(0);
            this.f184618d = content;
            this.f184619e = function1;
            this.f184620f = interfaceC76995a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Link link = this.f184618d.getLink();
            C45960l.m144751g(link != null ? C63528a.m197822m(link) : null, this.f184619e, this.f184620f);
        }
    }

    /* renamed from: a */
    public static final void m144745a(@NotNull IdentityTraderInfoLink identityTraderInfoLink, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(identityTraderInfoLink, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(399102493);
        if (C3049b.m12463J()) {
            C3049b.m12472S(399102493, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSLink (Link.kt:103)");
        }
        InterfaceC76995a interfaceC76995a = (InterfaceC76995a) interfaceC3048aMo12172C.mo12231e(C21199a.m62288a());
        IdentityTraderInfoComponent identityTraderInfoComponent = identityTraderInfoLink.getAction().getIdentityTraderInfoAction().getActionResponse().getIdentityTraderInfoComponent();
        IdentityTraderInfoAction.Analytics analytics = identityTraderInfoLink.getAction().getIdentityTraderInfoAction().getAnalytics();
        viewModel.mo78088u0(new CenteredSheetInfoModel(identityTraderInfoComponent.getHeading(), identityTraderInfoComponent.m176995a()));
        C18409b0.m45711a(new AbstractC72106j.c(identityTraderInfoLink.getLabel(), EnumC72105i.f289075f, false, false, 0.0f, 0, null, 124, null), null, new e(viewModel, interfaceC76995a, analytics), false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 10);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(identityTraderInfoLink, viewModel, i14));
        }
    }

    /* renamed from: b */
    public static final void m144746b(@NotNull SpannableText spannableText, @NotNull InterfaceC26302c viewModel, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(spannableText, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1153432133);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1153432133, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSLink (Link.kt:31)");
        }
        C18409b0.m45711a(new AbstractC72106j.a(m144749e(spannableText, !C86529g.m271551a(viewModel) ? new a(viewModel) : null, interfaceC3048aMo12172C, 8), 0, EnumC72105i.f289076g, false, (CharSequence) null, 26, (DefaultConstructorMarker) null), modifier2, null, false, interfaceC3048aMo12172C, AbstractC72106j.a.f289092m | ((i14 >> 3) & 112), 12);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(spannableText, viewModel, modifier2, i14, i15));
        }
    }

    /* renamed from: c */
    public static final void m144747c(@NotNull StandardLink standardLink, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        Icon icon;
        String token;
        Integer numM271540a;
        Intrinsics.checkNotNullParameter(standardLink, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(391998138);
        if (C3049b.m12463J()) {
            C3049b.m12472S(391998138, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSLink (Link.kt:45)");
        }
        InterfaceC76995a interfaceC76995a = (InterfaceC76995a) interfaceC3048aMo12172C.mo12231e(C21199a.m62288a());
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        StandardLink.Icon icon2 = standardLink.getIcon();
        AbstractC72106j abstractC72106jM144750f = null;
        if (icon2 != null && (icon = icon2.getIcon()) != null && (token = icon.getToken()) != null && (numM271540a = C86525c.m271540a(context, token)) != null) {
            abstractC72106jM144750f = m144750f(standardLink.getText(), standardLink.getSize().toString(), standardLink.getDisabled(), numM271540a.intValue(), standardLink.getIconPosition());
        }
        C18409b0.m45711a(abstractC72106jM144750f == null ? new AbstractC72106j.c(standardLink.getText(), EnumC72105i.valueOf(standardLink.getSize().toString()), false, !standardLink.getDisabled(), 0.0f, 0, null, 116, null) : abstractC72106jM144750f, null, new c(viewModel, standardLink, interfaceC76995a), false, interfaceC3048aMo12172C, AbstractC72106j.f289082j, 10);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(standardLink, viewModel, i14));
        }
    }

    /* renamed from: e */
    public static final EGDSInlineLinks m144749e(SpannableText spannableText, Function1<? super InterfaceC77117i, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1925064314);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1925064314, i14, -1, "com.eg.universal_login.ui.common.component.creation.createCompositeText (Link.kt:131)");
        }
        ArrayList arrayList = new ArrayList();
        InterfaceC76995a interfaceC76995a = (InterfaceC76995a) interfaceC3048a.mo12231e(C21199a.m62288a());
        String str = "";
        for (SpannableText.Content content : spannableText.m176612a()) {
            if (content.getPlainText() != null) {
                PlainText plainText = content.getPlainText();
                str = str + (plainText != null ? plainText.getText() : null);
            } else if (content.getLink() != null) {
                str = str + "%@";
                Link link = content.getLink();
                String text = link != null ? link.getText() : null;
                if (text == null) {
                    text = "";
                }
                arrayList.add(new EGDSInlineLinkModel(text, new g(content, function1, interfaceC76995a)));
            }
        }
        EGDSInlineLinks eGDSInlineLinks = new EGDSInlineLinks(str, "%@", arrayList);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return eGDSInlineLinks;
    }

    /* renamed from: f */
    public static final AbstractC72106j m144750f(String str, String str2, boolean z14, int i14, EnumC81359t enumC81359t) {
        return enumC81359t == EnumC81359t.f336051h ? new AbstractC72106j.d(str, EnumC72105i.valueOf(str2), false, !z14, i14, null, 36, null) : new AbstractC72106j.b(str, EnumC72105i.valueOf(str2), false, !z14, i14, null, 36, null);
    }

    /* renamed from: g */
    public static final void m144751g(LinkAction linkAction, Function1<? super InterfaceC77117i, Unit> function1, InterfaceC76995a interfaceC76995a) {
        LinkAction.Resource resource;
        String value = (linkAction == null || (resource = linkAction.getResource()) == null) ? null : resource.getValue();
        if (value == null || function1 == null) {
            return;
        }
        if (interfaceC76995a != null) {
            C76996b.m241365b(interfaceC76995a, C63528a.m197821l(linkAction));
        }
        function1.invoke(InterfaceC77117i.INSTANCE.m241888a(new HttpURI(value)));
    }
}
