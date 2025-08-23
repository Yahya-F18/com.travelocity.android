package jp1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import hp1.SmartFormTrackingData;
import java.util.List;
import java.util.Map;
import jm1.ValidationError;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import pp1.C60778d;

/* compiled from: SmartFormPhoneNumberInputField.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001By\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\u001e\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00050\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012 \u0010\u000f\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR4\u0010\u000f\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ljp1/k;", "Ljp1/e;", "phoneNumberField", "countryCodeField", "Law3/s0;", "", "", "", "inputValueFlow", "Lpp1/d;", "smartFormValidationEngine", "Lkotlin/Function3;", "Ljm1/b2;", "", "", "updateErrorFieldsState", "Lkotlin/Function1;", "setFormFieldEntry", "<init>", "(Ljp1/e;Ljp1/e;Law3/s0;Lpp1/d;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "fromBookButtonClick", "u", "(Z)V", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "q", "Ljp1/e;", "r", "s", "Lkotlin/jvm/functions/Function3;", "l", "()Lkotlin/jvm/functions/Function3;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jp1.k */
/* loaded from: classes18.dex */
public final class C37737k extends AbstractC37731e {

    /* renamed from: q, reason: from kotlin metadata */
    public final AbstractC37731e phoneNumberField;

    /* renamed from: r, reason: from kotlin metadata */
    public final AbstractC37731e countryCodeField;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* compiled from: SmartFormPhoneNumberInputField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jp1.k$a */
    public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f144881d;

        /* renamed from: e */
        public final /* synthetic */ C37737k f144882e;

        public a(Modifier modifier, C37737k c37737k) {
            this.f144881d = modifier;
            this.f144882e = c37737k;
        }

        /* renamed from: a */
        public final void m112969a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-516041866, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.field.SmartFormPhoneNumberInputField.Content.<anonymous> (SmartFormPhoneNumberInputField.kt:64)");
            }
            if (C42759h.m134761m(BoxWithConstraints.mo7530f(), C42759h.m134762p(400)) > 0) {
                interfaceC3048a.mo12271u(980029235);
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
                Modifier modifierM15206a = C3519q2.m15206a(this.f144881d, "SmartFormPhoneNumberInputField");
                C37737k c37737k = this.f144882e;
                Modifier modifier = this.f144881d;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                AbstractC37731e abstractC37731e = c37737k.countryCodeField;
                interfaceC3048a.mo12271u(310764498);
                if (abstractC37731e != null) {
                    abstractC37731e.mo112930b(InterfaceC2035o1.m7538e(c2038p1, modifier, 1.0f, false, 2, null), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                AbstractC37731e abstractC37731e2 = c37737k.phoneNumberField;
                interfaceC3048a.mo12271u(310767205);
                if (abstractC37731e2 != null) {
                    abstractC37731e2.mo112930b(C2308d.m8650b(C3144z.m13102a(InterfaceC2035o1.m7538e(c2038p1, modifier, 2.0f, false, 2, null), c37737k.m112939f()), c37737k.m112937d()), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(980639749);
                C2008g.f fVarM7434o2 = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
                Modifier modifierM15206a2 = C3519q2.m15206a(this.f144881d, "SmartFormPhoneNumberInputField");
                C37737k c37737k2 = this.f144882e;
                Modifier modifier2 = this.f144881d;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o2, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a2);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                AbstractC37731e abstractC37731e3 = c37737k2.countryCodeField;
                interfaceC3048a.mo12271u(310784263);
                if (abstractC37731e3 != null) {
                    abstractC37731e3.mo112930b(modifier2, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                AbstractC37731e abstractC37731e4 = c37737k2.phoneNumberField;
                interfaceC3048a.mo12271u(310786589);
                if (abstractC37731e4 != null) {
                    abstractC37731e4.mo112930b(C2308d.m8650b(C3144z.m13102a(modifier2, c37737k2.m112939f()), c37737k2.m112937d()), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m112969a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C37737k(AbstractC37731e abstractC37731e, AbstractC37731e abstractC37731e2, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull C60778d smartFormValidationEngine, @NotNull Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState, @NotNull Function1<? super String, Unit> setFormFieldEntry) {
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(smartFormValidationEngine, "smartFormValidationEngine");
        Intrinsics.checkNotNullParameter(updateErrorFieldsState, "updateErrorFieldsState");
        Intrinsics.checkNotNullParameter(setFormFieldEntry, "setFormFieldEntry");
        String inputId = abstractC37731e != null ? abstractC37731e.getInputId() : null;
        super(inputId == null ? "" : inputId, null, null, inputValueFlow, smartFormValidationEngine, true, new Function2() { // from class: jp1.i
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C37737k.m112963A((String) obj, (List) obj2);
            }
        }, new Function1() { // from class: jp1.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C37737k.m112964B((SmartFormTrackingData) obj);
            }
        }, false, updateErrorFieldsState, 258, null);
        this.phoneNumberField = abstractC37731e;
        this.countryCodeField = abstractC37731e2;
        this.updateErrorFieldsState = updateErrorFieldsState;
        setFormFieldEntry.invoke(getInputId());
    }

    /* renamed from: A */
    public static final Unit m112963A(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m112964B(SmartFormTrackingData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // jp1.AbstractC37731e
    /* renamed from: b */
    public void mo112930b(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-303672416);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-303672416, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.field.SmartFormPhoneNumberInputField.Content (SmartFormPhoneNumberInputField.kt:61)");
        }
        super.mo112930b(modifier, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        C2027m.m7517a(null, null, false, C76975c.m241308e(-516041866, true, new a(modifier, this), interfaceC3048a, 54), interfaceC3048a, 3072, 7);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // jp1.AbstractC37731e
    /* renamed from: c */
    public void mo112936c() {
        AbstractC37731e abstractC37731e = this.phoneNumberField;
        if (abstractC37731e != null) {
            abstractC37731e.mo112936c();
        }
        super.mo112936c();
    }

    @Override // jp1.AbstractC37731e
    @NotNull
    /* renamed from: l */
    public Function3<String, ValidationError, Boolean, Unit> mo112931l() {
        return this.updateErrorFieldsState;
    }

    @Override // jp1.AbstractC37731e
    /* renamed from: u */
    public void mo112952u(boolean fromBookButtonClick) {
        AbstractC37731e abstractC37731e = this.phoneNumberField;
        if (abstractC37731e != null) {
            abstractC37731e.mo112952u(fromBookButtonClick);
            if (abstractC37731e.m112940g()) {
                m112948q(abstractC37731e.m112938e());
                mo112931l().invoke(getInputId(), new ValidationError(getInputId(), m112944k()), Boolean.FALSE);
            } else {
                mo112936c();
                mo112931l().invoke(getInputId(), null, Boolean.FALSE);
            }
        }
    }
}
