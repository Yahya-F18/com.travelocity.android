package kotlin;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import f23.InterfaceC26302c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.AvailabilityRule;
import o03.IdentityButton;
import o03.IdentityOtherOptionsSignInAction;
import o03.IdentitySubmitAction;
import o03.NoErrorRule;
import o03.PrimaryButton;
import o03.TertiaryButton;
import o03.VisibilityRule;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import v13.ButtonModel;
import v13.InterfaceC77110b;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: Button.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\f*\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\f*\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\f*\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lo03/l1;", "Lf23/c;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/l1;Lf23/c;Landroidx/compose/runtime/a;I)V", "button", "", "isButtonEnabled", "Lxb3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/l1;Z)Lxb3/a;", "", "Lo03/l1$c;", "", "d", "(Ljava/util/List;)Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, "(Ljava/util/List;)Z", "g", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.c */
/* loaded from: classes3.dex */
public final class C45951c {

    /* compiled from: Button.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.c$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184528d;

        /* renamed from: e */
        public final /* synthetic */ String f184529e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC26302c interfaceC26302c, String str) {
            super(0);
            this.f184528d = interfaceC26302c;
            this.f184529e = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f184528d.mo78165Z(this.f184529e);
        }
    }

    /* compiled from: Button.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: m13.c$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f184530d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<String> interfaceC53449i1) {
            super(1);
            this.f184530d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f184530d.getValue());
        }
    }

    /* compiled from: Button.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.c$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityButton f184531d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184532e;

        /* renamed from: f */
        public final /* synthetic */ int f184533f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(IdentityButton identityButton, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f184531d = identityButton;
            this.f184532e = interfaceC26302c;
            this.f184533f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45951c.m144707a(this.f184531d, this.f184532e, interfaceC3048a, C53512x1.m167679a(this.f184533f | 1));
        }
    }

    /* renamed from: a */
    public static final void m144707a(@NotNull IdentityButton identityButton, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(identityButton, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1686580767);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1686580767, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSButton (Button.kt:16)");
        }
        String egdsElementId = identityButton.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        IdentitySubmitAction identitySubmitAction = identityButton.getAction().getIdentitySubmitAction();
        if (identitySubmitAction != null) {
            InterfaceC77110b.a.m241869a(viewModel, egdsElementId, m144710d(identityButton.m176584d()), m144711e(identityButton.m176584d()), m144708b(identityButton.m176584d()), identitySubmitAction, null, m144712f(identityButton.m176584d()), m144713g(identityButton.m176584d()), 32, null);
        }
        IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction = identityButton.getAction().getIdentityOtherOptionsSignInAction();
        if (identityOtherOptionsSignInAction != null) {
            viewModel.mo78166Z1(egdsElementId, m144710d(identityButton.m176584d()), m144711e(identityButton.m176584d()), m144708b(identityButton.m176584d()), null, identityOtherOptionsSignInAction, m144712f(identityButton.m176584d()), m144713g(identityButton.m176584d()));
        }
        ButtonModel buttonModelMo78134E2 = viewModel.mo78134E2(egdsElementId);
        boolean z14 = (buttonModelMo78134E2 != null ? buttonModelMo78134E2.getIsEnabled() : true) && viewModel.getPageState().m241892d().getValue() == null && !viewModel.getPageState().m241896h().getValue().booleanValue();
        boolean zM123810e = Intrinsics.m123810e(viewModel.getPageState().m241894f().getValue(), egdsElementId);
        ButtonModel buttonModelMo78134E22 = viewModel.mo78134E2(egdsElementId);
        boolean z15 = (buttonModelMo78134E22 != null ? buttonModelMo78134E22.getIsVisible() : false) && !zM123810e;
        interfaceC3048aMo12172C.mo12197N(96757649);
        if (z15) {
            interfaceC3048aMo12172C.mo12197N(96757709);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = viewModel.mo78189k();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12221Z();
            EGDSButtonAttributes eGDSButtonAttributesM144709c = m144709c(identityButton, z14);
            a aVar = new a(viewModel, egdsElementId);
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12197N(96758105);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new b(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributesM144709c, aVar, C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O2, 1, null), null, interfaceC3048a2, 0, 8);
        } else {
            interfaceC3048a2 = interfaceC3048aMo12172C;
        }
        interfaceC3048a2.mo12221Z();
        C45963o.m144782c(zM123810e, interfaceC3048a2, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(identityButton, viewModel, i14));
        }
    }

    @NotNull
    /* renamed from: b */
    public static final List<String> m144708b(@NotNull List<IdentityButton.Rule> list) {
        List<String> listM176058a;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        List<IdentityButton.Rule> list2 = list;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            AvailabilityRule availabilityRule = ((IdentityButton.Rule) it.next()).getAvailabilityRule();
            arrayList2.add((availabilityRule == null || (listM176058a = availabilityRule.m176058a()) == null) ? null : Boolean.valueOf(arrayList.addAll(listM176058a)));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c */
    public static final EGDSButtonAttributes m144709c(@NotNull IdentityButton button, boolean z14) {
        Intrinsics.checkNotNullParameter(button, "button");
        if (button.getElement().getPrimaryButton() != null) {
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            PrimaryButton primaryButton = button.getElement().getPrimaryButton();
            return new EGDSButtonAttributes(primary, null, primaryButton != null ? primaryButton.getPrimary() : null, false, z14, false, null, 106, null);
        }
        button.getElement().getTertiaryButton();
        AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null);
        TertiaryButton tertiaryButton = button.getElement().getTertiaryButton();
        return new EGDSButtonAttributes(tertiary, null, tertiaryButton != null ? tertiaryButton.getPrimary() : null, false, z14, false, null, 106, null);
    }

    @NotNull
    /* renamed from: d */
    public static final List<String> m144710d(@NotNull List<IdentityButton.Rule> list) {
        List<String> listM176936a;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        List<IdentityButton.Rule> list2 = list;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            NoErrorRule noErrorRule = ((IdentityButton.Rule) it.next()).getNoErrorRule();
            arrayList2.add((noErrorRule == null || (listM176936a = noErrorRule.m176936a()) == null) ? null : Boolean.valueOf(arrayList.addAll(listM176936a)));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: e */
    public static final List<String> m144711e(@NotNull List<IdentityButton.Rule> list) {
        List<String> listM176372a;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        List<IdentityButton.Rule> list2 = list;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            VisibilityRule visibilityRule = ((IdentityButton.Rule) it.next()).getVisibilityRule();
            arrayList2.add((visibilityRule == null || (listM176372a = visibilityRule.m176372a()) == null) ? null : Boolean.valueOf(arrayList.addAll(listM176372a)));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static final boolean m144712f(@NotNull List<IdentityButton.Rule> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<IdentityButton.Rule> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            AvailabilityRule availabilityRule = ((IdentityButton.Rule) it.next()).getAvailabilityRule();
            if (availabilityRule != null) {
                return availabilityRule.getInitialAvailability();
            }
            arrayList.add(null);
        }
        return true;
    }

    /* renamed from: g */
    public static final boolean m144713g(@NotNull List<IdentityButton.Rule> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<IdentityButton.Rule> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            VisibilityRule visibilityRule = ((IdentityButton.Rule) it.next()).getVisibilityRule();
            if (visibilityRule != null) {
                return visibilityRule.getInitialVisibility();
            }
            arrayList.add(null);
        }
        return true;
    }
}
