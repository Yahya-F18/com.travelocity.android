package kp1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18468x;
import com.expediagroup.egds.tokens.C18518c;
import ip1.C35294b;
import ip1.C35295c;
import ip1.InterfaceC35293a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm1.ValidationError;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormFieldSet;

/* compiled from: SmartFormFieldSetSectionElement.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u001e\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 ¨\u0006\""}, m122960d2 = {"Lkp1/q;", "Lkp1/c0;", "Lgk/w;", "data", "Lip1/b;", "elementFactory", "", "isMultiRoomBookingEnabled", "Law3/s0;", "", "", "", "inputValueFlow", "<init>", "(Lgk/w;Lip1/b;ZLaw3/s0;)V", "Ljm1/b2;", "validate", "()Ljava/util/List;", "", "b", "()V", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "d", "(Lgk/w;ZLandroidx/compose/runtime/a;I)V", "Lgk/w;", "Lip1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "Lip1/a;", "Ljava/util/List;", "elements", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp1.q */
/* loaded from: classes18.dex */
public final class C41448q implements InterfaceC41421c0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SmartFormFieldSet data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C35294b elementFactory;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isMultiRoomBookingEnabled;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC35293a> elements;

    public C41448q(@NotNull SmartFormFieldSet data, @NotNull C35294b elementFactory, boolean z14, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        this.data = data;
        this.elementFactory = elementFactory;
        this.isMultiRoomBookingEnabled = z14;
        List<SmartFormFieldSet.Element> listM90511b = data.m90511b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM90511b.iterator();
        while (it.hasNext()) {
            InterfaceC35293a interfaceC35293aM105513b = this.elementFactory.m105513b(((SmartFormFieldSet.Element) it.next()).getSmartFormInput(), inputValueFlow);
            if (interfaceC35293aM105513b != null) {
                arrayList.add(interfaceC35293aM105513b);
            }
        }
        this.elements = CollectionsKt.m123352q1(arrayList);
    }

    /* renamed from: e */
    public static final Unit m130647e(C41448q c41448q, SmartFormFieldSet smartFormFieldSet, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c41448q.m130648d(smartFormFieldSet, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @Override // kp1.InterfaceC41421c0, ip1.InterfaceC35293a
    /* renamed from: a */
    public void mo105511a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(-1520966801);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1520966801, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormFieldSetSectionElement.Content (SmartFormFieldSetSectionElement.kt:51)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(modifier, "SmartFormFieldSetSectionElement");
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
        m130648d(this.data, this.isMultiRoomBookingEnabled, interfaceC3048a, (i14 << 3) & 896);
        interfaceC3048a.mo12271u(1623367221);
        Iterator<T> it = this.elements.iterator();
        while (it.hasNext()) {
            ((InterfaceC35293a) it.next()).mo105511a(modifier, interfaceC3048a, i14 & 14);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // kp1.InterfaceC41421c0
    /* renamed from: b */
    public void mo105515b() {
        for (InterfaceC35293a interfaceC35293a : this.elements) {
            if (interfaceC35293a instanceof C35295c) {
                ((C35295c) interfaceC35293a).mo105515b();
            }
        }
    }

    /* renamed from: d */
    public final void m130648d(final SmartFormFieldSet smartFormFieldSet, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String description;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1764536826);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(smartFormFieldSet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1764536826, i15, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormFieldSetSectionElement.SmartFormFieldSetHeader (SmartFormFieldSetSectionElement.kt:67)");
            }
            interfaceC3048aMo12172C.mo12271u(1321234623);
            if (smartFormFieldSet.getLabel().length() > 0) {
                C18468x.m46495a(smartFormFieldSet.getLabel(), null, smartFormFieldSet.getDescription(), smartFormFieldSet.getRequired(), interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z14 && (description = smartFormFieldSet.getDescription()) != null && description.length() != 0) {
                C18465v0.m46468a(smartFormFieldSet.getDescription(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41448q.m130647e(this.f164740d, smartFormFieldSet, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // kp1.InterfaceC41421c0
    @NotNull
    public List<ValidationError> validate() {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC35293a interfaceC35293a : this.elements) {
            if (interfaceC35293a instanceof C35295c) {
                arrayList.addAll(((C35295c) interfaceC35293a).validate());
            }
        }
        return arrayList;
    }
}
