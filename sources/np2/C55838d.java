package np2;

import android.os.Bundle;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.AdultsChangeableFields;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.BasicTravelerSelectorChangeableFields;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.ChildrenChangeableFields;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.InfantsChangeableFields;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp2.BasicSelectionCallback;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import ro2.C65767a;
import tz2.InterfaceC74590v;
import wp2.C80146a;

/* compiled from: BasicSelectionVMSaver.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0003*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lnp2/d;", "Lx0/k;", "Lnp2/e;", "Landroid/os/Bundle;", "Lq10/i;", "basicTravelerSelector", "Ltz2/v;", "tracking", "", "isExcludeInfantsMode", "showErrorForMaxTraveler", "Lro2/a;", "cabinClass", "<init>", "(Lq10/i;Ltz2/v;ZZLro2/a;)V", "Lx0/m;", "value", "d", "(Lx0/m;Lnp2/e;)Landroid/os/Bundle;", "b", "(Landroid/os/Bundle;)Lnp2/e;", "Lkp2/a;", "basicData", "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/BasicTravelerSelectorChangeableFields;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkp2/a;)Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/BasicTravelerSelectorChangeableFields;", "baseBasicData", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/os/Bundle;Lkp2/a;)Lkp2/a;", "Lq10/i;", "Ltz2/v;", "Z", "e", "Lro2/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: np2.d */
/* loaded from: classes2.dex */
public final class C55838d implements InterfaceC81233k<C55839e, Bundle> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EGDSBasicTravelerSelectorFragment basicTravelerSelector;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isExcludeInfantsMode;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean showErrorForMaxTraveler;

    /* renamed from: e, reason: from kotlin metadata */
    public final C65767a cabinClass;

    public C55838d(@NotNull EGDSBasicTravelerSelectorFragment basicTravelerSelector, @NotNull InterfaceC74590v tracking, boolean z14, boolean z15, C65767a c65767a) {
        Intrinsics.checkNotNullParameter(basicTravelerSelector, "basicTravelerSelector");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.basicTravelerSelector = basicTravelerSelector;
        this.tracking = tracking;
        this.isExcludeInfantsMode = z14;
        this.showErrorForMaxTraveler = z15;
        this.cabinClass = c65767a;
    }

    /* renamed from: a */
    public final BasicTravelerSelectorChangeableFields m174144a(BasicSelectionCallback basicData) {
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerInfantFragment.Count count2;
        EGDSTravelerChildrenFragment.Count count3;
        EGDSTravelerStepInputFragment adults = basicData.getAdults();
        if (adults == null) {
            return null;
        }
        EGDSTravelerChildrenFragment children = basicData.getChildren();
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = (children == null || (count3 = children.getCount()) == null) ? null : count3.getEGDSTravelerStepInputFragment();
        EGDSTravelerInfantFragment infantsOnLap = basicData.getInfantsOnLap();
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment2 = (infantsOnLap == null || (count2 = infantsOnLap.getCount()) == null) ? null : count2.getEGDSTravelerStepInputFragment();
        EGDSTravelerInfantFragment infantsInSeat = basicData.getInfantsInSeat();
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment3 = (infantsInSeat == null || (count = infantsInSeat.getCount()) == null) ? null : count.getEGDSTravelerStepInputFragment();
        AdultsChangeableFields adultsChangeableFields = new AdultsChangeableFields(adults.getMin(), adults.getMax(), adults.getValue());
        ChildrenChangeableFields childrenChangeableFields = eGDSTravelerStepInputFragment != null ? new ChildrenChangeableFields(eGDSTravelerStepInputFragment.getMin(), eGDSTravelerStepInputFragment.getMax(), eGDSTravelerStepInputFragment.getValue(), C80146a.m253217a(children.m192645d())) : null;
        InfantsChangeableFields infantsChangeableFields = eGDSTravelerStepInputFragment2 != null ? new InfantsChangeableFields(eGDSTravelerStepInputFragment2.getMin(), eGDSTravelerStepInputFragment2.getMax(), eGDSTravelerStepInputFragment2.getValue(), C80146a.m253218b(infantsOnLap.m192707d())) : null;
        InfantsChangeableFields infantsChangeableFields2 = eGDSTravelerStepInputFragment3 != null ? new InfantsChangeableFields(eGDSTravelerStepInputFragment3.getMin(), eGDSTravelerStepInputFragment3.getMax(), eGDSTravelerStepInputFragment3.getValue(), C80146a.m253218b(infantsInSeat.m192707d())) : null;
        EGDSBasicCheckBoxFragment pets = basicData.getPets();
        return new BasicTravelerSelectorChangeableFields(adultsChangeableFields, childrenChangeableFields, infantsChangeableFields, infantsChangeableFields2, pets != null ? pets.getState() : null);
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C55839e restore(@NotNull Bundle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C55839e c55839e = new C55839e(this.basicTravelerSelector, this.tracking, this.isExcludeInfantsMode, this.showErrorForMaxTraveler, this.cabinClass);
        c55839e.m174180U3(new BasicSelectionVMSavableState(m174146c(value, c55839e.m174192w3().getValue()), value.getBoolean("KEY_BUTTON_CLICKED", false)));
        return c55839e;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kp2.BasicSelectionCallback m174146c(android.os.Bundle r21, kp2.BasicSelectionCallback r22) {
        /*
            r20 = this;
            java.lang.String r0 = "KEY_BASIC_DATA"
            r1 = r21
            android.os.Parcelable r0 = r1.getParcelable(r0)
            com.eg.shareduicomponents.searchtools.forms.internal.serialization.BasicTravelerSelectorChangeableFields r0 = (com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.BasicTravelerSelectorChangeableFields) r0
            if (r0 != 0) goto Ld
            return r22
        Ld:
            q10.w0 r1 = r22.getAdults()
            r2 = 0
            if (r1 == 0) goto L1e
            com.eg.shareduicomponents.searchtools.forms.internal.serialization.AdultsChangeableFields r3 = r0.getAdults()
            q10.w0 r1 = wp2.C80146a.m253219c(r3, r1)
            r4 = r1
            goto L1f
        L1e:
            r4 = r2
        L1f:
            q10.d0 r1 = r22.getChildren()
            if (r1 == 0) goto L33
            com.eg.shareduicomponents.searchtools.forms.internal.serialization.ChildrenChangeableFields r3 = r0.getChildren()
            if (r3 == 0) goto L30
            q10.d0 r1 = wp2.C80146a.m253220d(r3, r1)
            goto L31
        L30:
            r1 = r2
        L31:
            r5 = r1
            goto L34
        L33:
            r5 = r2
        L34:
            q10.i0 r1 = r22.getInfantsInSeat()
            if (r1 == 0) goto L48
            com.eg.shareduicomponents.searchtools.forms.internal.serialization.InfantsChangeableFields r3 = r0.getInfantsInSeat()
            if (r3 == 0) goto L45
            q10.i0 r1 = wp2.C80146a.m253223g(r3, r1)
            goto L46
        L45:
            r1 = r2
        L46:
            r6 = r1
            goto L49
        L48:
            r6 = r2
        L49:
            q10.i0 r1 = r22.getInfantsOnLap()
            if (r1 == 0) goto L5d
            com.eg.shareduicomponents.searchtools.forms.internal.serialization.InfantsChangeableFields r3 = r0.getInfantsOnLap()
            if (r3 == 0) goto L5a
            q10.i0 r1 = wp2.C80146a.m253223g(r3, r1)
            goto L5b
        L5a:
            r1 = r2
        L5b:
            r7 = r1
            goto L5e
        L5d:
            r7 = r2
        L5e:
            md0.kl0 r13 = r0.getPetsState()
            if (r13 == 0) goto L81
            q10.a r8 = r22.getPets()
            if (r8 == 0) goto L7c
            r18 = 495(0x1ef, float:6.94E-43)
            r19 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            q10.a r2 = q10.EGDSBasicCheckBoxFragment.m192582b(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        L7c:
            if (r2 != 0) goto L7f
            goto L81
        L7f:
            r8 = r2
            goto L86
        L81:
            q10.a r2 = r22.getPets()
            goto L7f
        L86:
            r10 = 32
            r11 = 0
            r9 = 0
            r3 = r22
            kp2.a r0 = kp2.BasicSelectionCallback.m130704b(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: np2.C55838d.m174146c(android.os.Bundle, kp2.a):kp2.a");
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Bundle save(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C55839e value) {
        Intrinsics.checkNotNullParameter(interfaceC81235m, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        BasicSelectionVMSavableState basicSelectionVMSavableStateM174173J3 = value.m174173J3();
        return C33545c.m99648b(TuplesKt.m122991a("KEY_BASIC_DATA", m174144a(basicSelectionVMSavableStateM174173J3.getBasicData())), TuplesKt.m122991a("KEY_BUTTON_CLICKED", Boolean.valueOf(basicSelectionVMSavableStateM174173J3.getIsButtonClicked())));
    }

    public /* synthetic */ C55838d(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, InterfaceC74590v interfaceC74590v, boolean z14, boolean z15, C65767a c65767a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(eGDSBasicTravelerSelectorFragment, interfaceC74590v, (i14 & 4) != 0 ? true : z14, (i14 & 8) != 0 ? true : z15, c65767a);
    }
}
