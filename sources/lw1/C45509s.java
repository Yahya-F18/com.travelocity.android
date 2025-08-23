package lw1;

import android.content.res.Resources;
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
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hw1.AbstractC33191e;
import hw1.C33192f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C88642a1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileGenderField;

/* compiled from: GenderFormSection.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Llw1/s;", "Llw1/q;", "Llw1/t;", "Ltm/b8;", "section", "Lhw1/f;", "fieldFactory", "<init>", "(Ltm/b8;Lhw1/f;)V", "", "n", "()V", "u", "()Llw1/t;", "", "enabled", "b", "(ZLandroidx/compose/runtime/a;I)V", "h", "Ltm/b8;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw1.s */
/* loaded from: classes18.dex */
public final class C45509s extends AbstractC45507q<GenderSectionValue> {

    /* renamed from: j */
    public static final int f182834j = 8;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileGenderField section;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C45509s(@NotNull UniversalProfileGenderField section, @NotNull C33192f fieldFactory) {
        super(C41063f.m123531r(C33192f.m98334b(fieldFactory, "gender", section.getGender().getUniversalProfileBasicRadioGroup(), 0, false, false, null, 60, null)), null, 2, null);
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(fieldFactory, "fieldFactory");
        this.section = section;
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: b */
    public void mo143318b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1982124293);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1982124293, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.GenderFormSection.Content (GenderFormSection.kt:37)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "UniversalProfileGenderSection");
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        C88642a1.m278523b(this.section.getHeading().getUniversalProfileContentHeading(), interfaceC3048a, 0);
        interfaceC3048a.mo12271u(1438579915);
        for (AbstractC33191e abstractC33191e : m143380e()) {
            abstractC33191e.mo98311c(z14, C3519q2.m15206a(Modifier.INSTANCE, abstractC33191e.getIdentifier()), interfaceC3048a, i14 & 14);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: n */
    public void mo143386n() {
        AbstractC33191e abstractC33191e = (AbstractC33191e) C41077t.m123591k(m143379d(), "gender");
        if (Intrinsics.m123810e(abstractC33191e.m98321h(), OneKeyLoyaltyFragment.DEFAULT)) {
            abstractC33191e.m98329q(false);
        }
    }

    @Override // lw1.AbstractC45507q
    @NotNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public GenderSectionValue mo143319i() {
        String strM98321h;
        AbstractC33191e abstractC33191e = m143379d().get("gender");
        if (abstractC33191e == null || (strM98321h = abstractC33191e.m98321h()) == null) {
            strM98321h = "";
        }
        return new GenderSectionValue(strM98321h);
    }
}
