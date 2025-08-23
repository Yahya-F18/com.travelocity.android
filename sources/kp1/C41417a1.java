package kp1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import hp1.SmartFormTrackingData;
import ip1.C35296d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm1.ValidationError;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.eg3;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormHeading;
import p268gk.SmartFormSubSection;
import qq1.C62931l;

/* compiled from: SmartFormSubSectionElement.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001BÍ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u00070\u0006\u0012$\u0010\r\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u0007\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000b\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\tH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010+¨\u0006-"}, m122960d2 = {"Lkp1/a1;", "Lkp1/c0;", "Lgk/f2;", "data", "Lip1/d;", "elementFactory", "Law3/s0;", "", "", "", "inputValueFlow", "Lkotlin/Function1;", "", "onMultipleValuesChange", "Lkotlin/Function0;", "resetErrorMessage", "Lhp1/g;", "trackFormEvent", "", "isCollapsibleModule", "isPositiveValidationEnabled", "getOnlyCountryCodeValue", "onUserInteraction", "onShowToast", "isMultiRoomBookingEnabled", "<init>", "(Lgk/f2;Lip1/d;Law3/s0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Z)V", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lmd0/eg3;", "size", "Lmd0/um0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/eg3;)Lmd0/um0;", "Ljm1/b2;", "validate", "()Ljava/util/List;", "b", "()V", "Lgk/f2;", "Lip1/d;", "Ljava/util/List;", "subSectionElements", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp1.a1 */
/* loaded from: classes18.dex */
public final class C41417a1 implements InterfaceC41421c0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SmartFormSubSection data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C35296d elementFactory;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC41421c0> subSectionElements;

    /* compiled from: SmartFormSubSectionElement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp1.a1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f164608a;

        static {
            int[] iArr = new int[eg3.values().length];
            try {
                iArr[eg3.f190406j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[eg3.f190403g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[eg3.f190404h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[eg3.f190405i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[eg3.f190407k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[eg3.f190408l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[eg3.f190409m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[eg3.f190410n.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[eg3.f190411o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f164608a = iArr;
        }
    }

    public C41417a1(@NotNull SmartFormSubSection data, @NotNull C35296d elementFactory, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> interfaceC5625s0, @NotNull Function1<? super Map<String, ? extends List<String>>, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function1<? super SmartFormTrackingData, Unit> function12, boolean z14, boolean z15, @NotNull Function1<? super String, String> function13, @NotNull Function0<Unit> function02, @NotNull Function1<? super String, Unit> function14, boolean z16) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow = interfaceC5625s0;
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Function1<? super Map<String, ? extends List<String>>, Unit> onMultipleValuesChange = function1;
        Intrinsics.checkNotNullParameter(onMultipleValuesChange, "onMultipleValuesChange");
        Function0<Unit> resetErrorMessage = function0;
        Intrinsics.checkNotNullParameter(resetErrorMessage, "resetErrorMessage");
        Function1<? super SmartFormTrackingData, Unit> trackFormEvent = function12;
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Function1<? super String, String> getOnlyCountryCodeValue = function13;
        Intrinsics.checkNotNullParameter(getOnlyCountryCodeValue, "getOnlyCountryCodeValue");
        Function0<Unit> onUserInteraction = function02;
        Intrinsics.checkNotNullParameter(onUserInteraction, "onUserInteraction");
        Function1<? super String, Unit> onShowToast = function14;
        Intrinsics.checkNotNullParameter(onShowToast, "onShowToast");
        this.data = data;
        this.elementFactory = elementFactory;
        List<SmartFormSubSection.Element> listM90288a = data.m90288a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM90288a.iterator();
        while (it.hasNext()) {
            InterfaceC41421c0 interfaceC41421c0M105516a = this.elementFactory.m105516a((SmartFormSubSection.Element) it.next(), inputValueFlow, onMultipleValuesChange, resetErrorMessage, onUserInteraction, trackFormEvent, onShowToast, z14, getOnlyCountryCodeValue, z15, z16);
            if (interfaceC41421c0M105516a != null) {
                arrayList.add(interfaceC41421c0M105516a);
            }
            inputValueFlow = interfaceC5625s0;
            onMultipleValuesChange = function1;
            resetErrorMessage = function0;
            trackFormEvent = function12;
            getOnlyCountryCodeValue = function13;
            onUserInteraction = function02;
            onShowToast = function14;
        }
        this.subSectionElements = CollectionsKt.m123352q1(arrayList);
    }

    @Override // kp1.InterfaceC41421c0, ip1.InterfaceC35293a
    /* renamed from: a */
    public void mo105511a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(4395957);
        if (C3049b.m12463J()) {
            C3049b.m12472S(4395957, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.section.SmartFormSubSectionElement.Content (SmartFormSubSectionElement.kt:51)");
        }
        SmartFormSubSection.Heading heading = this.data.getHeading();
        SmartFormHeading smartFormHeading = heading != null ? heading.getSmartFormHeading() : null;
        interfaceC3048a.mo12271u(-285372868);
        if (smartFormHeading == null) {
            interfaceC3048a2 = interfaceC3048a;
        } else {
            interfaceC3048a2 = interfaceC3048a;
            C62931l.m195906b(C3519q2.m15206a(Modifier.INSTANCE, "smartFormSubSectionHeading"), new EgdsHeading(smartFormHeading.getText(), m130590c(smartFormHeading.getSize())), null, null, 0, interfaceC3048a2, 6, 28);
            Unit unit = Unit.f159932a;
        }
        interfaceC3048a2.mo12262r();
        interfaceC3048a2.mo12271u(-285362635);
        Iterator<T> it = this.subSectionElements.iterator();
        while (it.hasNext()) {
            ((InterfaceC41421c0) it.next()).mo105511a(Modifier.INSTANCE, interfaceC3048a2, 6);
        }
        interfaceC3048a2.mo12262r();
        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
    }

    @Override // kp1.InterfaceC41421c0
    /* renamed from: b */
    public void mo105515b() {
        Iterator<T> it = this.subSectionElements.iterator();
        while (it.hasNext()) {
            ((InterfaceC41421c0) it.next()).mo105515b();
        }
    }

    @NotNull
    /* renamed from: c */
    public final um0 m130590c(@NotNull eg3 size) {
        Intrinsics.checkNotNullParameter(size, "size");
        switch (a.f164608a[size.ordinal()]) {
            case 1:
                return um0.f202300g;
            case 2:
                return um0.f202307n;
            case 3:
                return um0.f202304k;
            case 4:
                return um0.f202303j;
            case 5:
                return um0.f202306m;
            case 6:
                return um0.f202305l;
            case 7:
                return um0.f202302i;
            case 8:
                return um0.f202301h;
            case 9:
                return um0.f202303j;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // kp1.InterfaceC41421c0
    @NotNull
    public List<ValidationError> validate() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.subSectionElements.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((InterfaceC41421c0) it.next()).validate());
        }
        return arrayList;
    }
}
