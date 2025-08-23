package lw1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import du3.C23268a;
import hw1.AbstractC33191e;
import hw1.C33192f;
import iw1.InterfaceC35679c;
import iw1.InterfaceC35680d;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C88643b;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileDefaultAttribute;
import tm.UniversalProfilePhoneView;
import tm.UniversalProfileStandardLink;
import tm.UniversalProfileUpdatePhoneAction;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: MobileNumberReadOnlyFormSection.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0019\u0010\u0015J+\u0010\u001f\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 J5\u0010%\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000f0#2\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, m122960d2 = {"Llw1/c0;", "Llw1/q;", "Llw1/e0;", "Ltm/hb;", "section", "Liw1/d;", "formActionHandler", "Lhw1/f;", "fieldFactory", "<init>", "(Ltm/hb;Liw1/d;Lhw1/f;)V", "N", "()Llw1/e0;", "", "enabled", "", "b", "(ZLandroidx/compose/runtime/a;I)V", "", PillElement.JSON_PROPERTY_LABEL, "E", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "value", "L", "hint", "C", GrowthMobileProviderImpl.MESSAGE, "Ltm/u1;", "analytics", "Ltz2/v;", "tracking", "J", "(Ljava/lang/String;Ltm/u1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Ltm/dd;", "editLink", "Lkotlin/Function1;", "onLinkClicked", "G", "(Ltm/dd;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "h", "Ltm/hb;", "i", "Liw1/d;", "Lhw1/e;", "j", "Lhw1/e;", "smsInfoField", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw1.c0 */
/* loaded from: classes18.dex */
public final class C45490c0 extends AbstractC45507q<PhoneNumberSectionValue> {

    /* renamed from: l */
    public static final int f182776l = 8;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfilePhoneView section;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35680d formActionHandler;

    /* renamed from: j, reason: from kotlin metadata */
    public final AbstractC33191e smsInfoField;

    /* compiled from: MobileNumberReadOnlyFormSection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.forms.sections.MobileNumberReadOnlyFormSection$Message$1$1", m123675f = "MobileNumberReadOnlyFormSection.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lw1.c0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f182780d;

        /* renamed from: e */
        public final /* synthetic */ UniversalProfileAnalyticEvent f182781e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f182782f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(UniversalProfileAnalyticEvent universalProfileAnalyticEvent, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f182781e = universalProfileAnalyticEvent;
            this.f182782f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f182781e, this.f182782f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f182780d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C88643b.m278525a(this.f182781e, this.f182782f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C45490c0(@NotNull UniversalProfilePhoneView section, @NotNull InterfaceC35680d formActionHandler, @NotNull C33192f fieldFactory) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(formActionHandler, "formActionHandler");
        Intrinsics.checkNotNullParameter(fieldFactory, "fieldFactory");
        UniversalProfilePhoneView.SmsInfo smsInfo = section.getSmsInfo();
        super(C41063f.m123531r(C33192f.m98334b(fieldFactory, "universal-profile-field-sms-info", smsInfo != null ? smsInfo.getUniversalProfileBasicCheckBox() : null, 0, false, false, null, 60, null)), null, 2, null);
        this.section = section;
        this.formActionHandler = formActionHandler;
        this.smsInfoField = (AbstractC33191e) CollectionsKt.firstOrNull(m143380e());
    }

    /* renamed from: B */
    public static final Unit m143324B(C45490c0 c45490c0, UniversalProfileStandardLink link) {
        Intrinsics.checkNotNullParameter(link, "link");
        if (link.getAction().getUniversalProfileUpdatePhoneAction() != null) {
            c45490c0.formActionHandler.handle(InterfaceC35679c.b.f136623a);
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m143325D(C45490c0 c45490c0, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c45490c0.m143337C(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m143326F(C45490c0 c45490c0, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        c45490c0.m143338E(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m143327H(Function1 function1, UniversalProfileStandardLink universalProfileStandardLink, UniversalProfileStandardLink universalProfileStandardLink2, InterfaceC74590v interfaceC74590v) {
        List<UniversalProfileUpdatePhoneAction.Analytic> listM231708a;
        UniversalProfileUpdatePhoneAction.Analytic analytic;
        function1.invoke(universalProfileStandardLink);
        UniversalProfileUpdatePhoneAction universalProfileUpdatePhoneAction = universalProfileStandardLink2.getAction().getUniversalProfileUpdatePhoneAction();
        C88643b.m278529e((universalProfileUpdatePhoneAction == null || (listM231708a = universalProfileUpdatePhoneAction.m231708a()) == null || (analytic = (UniversalProfileUpdatePhoneAction.Analytic) CollectionsKt.firstOrNull(listM231708a)) == null) ? null : analytic.getUniversalProfileInteractionAnalyticEvent(), interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m143328I(C45490c0 c45490c0, UniversalProfileStandardLink universalProfileStandardLink, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c45490c0.m143339G(universalProfileStandardLink, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m143329K(C45490c0 c45490c0, String str, UniversalProfileAnalyticEvent universalProfileAnalyticEvent, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c45490c0.m143340J(str, universalProfileAnalyticEvent, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m143330M(C45490c0 c45490c0, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c45490c0.m143341L(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public final void m143337C(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1570696020);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1570696020, i15, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.MobileNumberReadOnlyFormSection.Hint (MobileNumberReadOnlyFormSection.kt:116)");
            }
            if (str != null && str.length() != 0) {
                C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "UniversalProfileMobileNumberSection.Hint"), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lw1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45490c0.m143325D(this.f182852d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public final void m143338E(String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1105808709);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1105808709, i15, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.MobileNumberReadOnlyFormSection.Label (MobileNumberReadOnlyFormSection.kt:93)");
            }
            if (str == null || str.length() == 0) {
                str2 = str;
            } else {
                str2 = str;
                C18400a1.m45686b(str2, AbstractC52077e.i.f208233b, C3519q2.m15206a(Modifier.INSTANCE, "UniversalProfileMobileNumberSection.Label"), null, false, null, null, 0, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52077e.i.f208242k << 3), 248);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lw1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45490c0.m143326F(this.f182844d, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public final void m143339G(final UniversalProfileStandardLink universalProfileStandardLink, final Function1<? super UniversalProfileStandardLink, Unit> function1, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(85250345);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(universalProfileStandardLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(85250345, i15, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.MobileNumberReadOnlyFormSection.Link (MobileNumberReadOnlyFormSection.kt:149)");
            }
            if (universalProfileStandardLink != null) {
                AbstractC72106j.c cVar = new AbstractC72106j.c(universalProfileStandardLink.getText(), EnumC72105i.f289076g, false, !universalProfileStandardLink.getDisabled(), 0.0f, 0, universalProfileStandardLink.getText(), 52, null);
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "UniversalProfileMobileNumberSection.EditLink"), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(1175526349);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(universalProfileStandardLink) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(universalProfileStandardLink) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: lw1.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C45490c0.m143327H(function1, universalProfileStandardLink, universalProfileStandardLink, interfaceC74590v);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM7352o, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lw1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45490c0.m143328I(this.f182767d, universalProfileStandardLink, function1, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public final void m143340J(final String str, final UniversalProfileAnalyticEvent universalProfileAnalyticEvent, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(879421160);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(universalProfileAnalyticEvent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(879421160, i15, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.MobileNumberReadOnlyFormSection.Message (MobileNumberReadOnlyFormSection.kt:128)");
            }
            if (str != null && str.length() != 0) {
                interfaceC3048aMo12172C.mo12271u(1754102725);
                boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new b(universalProfileAnalyticEvent, interfaceC74590v, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i16 = i15 & 14;
                C90423g0.m167427g(str, (Function2) objMo12199O, interfaceC3048aMo12172C, i16);
                C18465v0.m46468a(str, new AbstractC52073a.b(null, EnumC52075c.f208137h, 0, null, 13, null), C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "UniversalProfileMobileNumberSection.Message"), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i16 | (AbstractC52073a.b.f208126f << 3), 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lw1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45490c0.m143329K(this.f182847d, str, universalProfileAnalyticEvent, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public final void m143341L(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(50787230);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(50787230, i15, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.MobileNumberReadOnlyFormSection.Value (MobileNumberReadOnlyFormSection.kt:104)");
            }
            if (str != null && str.length() != 0) {
                C18465v0.m46468a(str, new AbstractC52073a.d(null, null, 0, null, 15, null), C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "UniversalProfileMobileNumberSection.Value"), 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.d.f208128f << 3), 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lw1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45490c0.m143330M(this.f182841d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // lw1.AbstractC45507q
    @NotNull
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public PhoneNumberSectionValue mo143319i() {
        String strM98321h;
        AbstractC33191e abstractC33191e = m143379d().get("universal-profile-field-sms-info");
        return new PhoneNumberSectionValue(null, null, (abstractC33191e == null || (strM98321h = abstractC33191e.m98321h()) == null) ? null : StringsKt.m130350s1(strM98321h));
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: b */
    public void mo143318b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        List<UniversalProfileDefaultAttribute.Analytic> listM232160a;
        UniversalProfileDefaultAttribute.Analytic analytic;
        UniversalProfileDefaultAttribute.UpdateAttribute updateAttribute;
        interfaceC3048a.mo12271u(47871507);
        if (C3049b.m12463J()) {
            C3049b.m12472S(47871507, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.MobileNumberReadOnlyFormSection.Content (MobileNumberReadOnlyFormSection.kt:54)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent = null;
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "UniversalProfileMobileNumberSection");
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
        InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        UniversalProfileDefaultAttribute universalProfileDefaultAttribute = this.section.getPhone().getUniversalProfileDefaultAttribute();
        String attribute = universalProfileDefaultAttribute != null ? universalProfileDefaultAttribute.getAttribute() : null;
        String value = universalProfileDefaultAttribute != null ? universalProfileDefaultAttribute.getValue() : null;
        String hint = this.section.getHint();
        String message = universalProfileDefaultAttribute != null ? universalProfileDefaultAttribute.getMessage() : null;
        UniversalProfileStandardLink universalProfileStandardLink = (universalProfileDefaultAttribute == null || (updateAttribute = universalProfileDefaultAttribute.getUpdateAttribute()) == null) ? null : updateAttribute.getUniversalProfileStandardLink();
        if (universalProfileDefaultAttribute != null && (listM232160a = universalProfileDefaultAttribute.m232160a()) != null && (analytic = (UniversalProfileDefaultAttribute.Analytic) CollectionsKt.firstOrNull(listM232160a)) != null) {
            universalProfileAnalyticEvent = analytic.getUniversalProfileAnalyticEvent();
        }
        int i15 = i14 & 112;
        m143338E(attribute, interfaceC3048a, i15);
        m143341L(value, interfaceC3048a, i15);
        m143337C(hint, interfaceC3048a, i15);
        int i16 = (i14 << 6) & 7168;
        m143340J(message, universalProfileAnalyticEvent, tracking, interfaceC3048a, i16);
        interfaceC3048a.mo12271u(-1888980240);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: lw1.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C45490c0.m143324B(this.f182840d, (UniversalProfileStandardLink) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        m143339G(universalProfileStandardLink, (Function1) objMo12199O, tracking, interfaceC3048a, i16);
        AbstractC33191e abstractC33191e = this.smsInfoField;
        interfaceC3048a.mo12271u(-1888971067);
        if (abstractC33191e != null) {
            abstractC33191e.mo98311c(z14, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), "UniversalProfileMobileNumberSection.SmsInfoField"), interfaceC3048a, i14 & 14);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
