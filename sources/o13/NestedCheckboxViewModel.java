package o13;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import f23.InterfaceC26302c;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.CheckBox;
import o03.ClientSideAnalytics;
import o03.ConsentNestedCheckBox;
import o03.RequiredInputValidation;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import p760y0.SnapshotStateMap;
import r03.C63528a;
import t03.C71303e;
import w13.AbstractC78679h;
import x03.EnumC81339p;

/* compiled from: NestedCheckboxViewModel.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0014H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0014H\u0002¢\u0006\u0004\b.\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010/\u001a\u0004\b0\u00101R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u00108\u001a\u0004\b6\u00109R\u0014\u0010<\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020&0=8\u0006¢\u0006\f\n\u0004\b0\u0010>\u001a\u0004\b:\u0010?R.\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020&0A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR(\u0010J\u001a\b\u0012\u0004\u0012\u00020\r0=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010>\u001a\u0004\b2\u0010?\"\u0004\bH\u0010I¨\u0006K"}, m122960d2 = {"Lo13/c;", "Lo13/b;", "Lo03/w$a;", "selectAllCheckbox", "", "Lo03/w$b;", "subCheckBoxList", "Lo03/w$c;", "validationRule", "Lf23/c;", "identityViewModel", "<init>", "(Lo03/w$a;Ljava/util/List;Ljava/util/List;Lf23/c;)V", "", "id", "Lw13/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lw13/h;", "Lw1/a;", "state", "", "n", "(Lw1/a;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "m", "(ILw1/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "o", "()Lw13/h;", "Lx03/p;", "d", "(Lx03/p;)Z", "l", "(I)V", "k", "j", "()V", "i", "Lo03/w$a;", PhoneLaunchActivity.TAG, "()Lo03/w$a;", "b", "Ljava/util/List;", "g", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getValidationRule", "Lf23/c;", "()Lf23/c;", "e", "Ljava/lang/String;", "selectAllCheckboxId", "Ln0/i1;", "Ln0/i1;", "()Ln0/i1;", "mainCheckboxState", "Ly0/x;", "Ly0/x;", "h", "()Ly0/x;", "setSubCheckboxesStates", "(Ly0/x;)V", "subCheckboxesStates", "setErrorMessage", "(Ln0/i1;)V", "errorMessage", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o13.c, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class NestedCheckboxViewModel implements InterfaceC56825b {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ConsentNestedCheckBox.SelectAllCheckbox selectAllCheckbox;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ConsentNestedCheckBox.SubCheckbox> subCheckBoxList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<ConsentNestedCheckBox.ValidationRule> validationRule;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC26302c identityViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String selectAllCheckboxId;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC81339p> mainCheckboxState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public SnapshotStateMap<Integer, EnumC81339p> subCheckboxesStates;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<String> errorMessage;

    public NestedCheckboxViewModel(@NotNull ConsentNestedCheckBox.SelectAllCheckbox selectAllCheckbox, @NotNull List<ConsentNestedCheckBox.SubCheckbox> subCheckBoxList, List<ConsentNestedCheckBox.ValidationRule> list, @NotNull InterfaceC26302c identityViewModel) {
        Intrinsics.checkNotNullParameter(selectAllCheckbox, "selectAllCheckbox");
        Intrinsics.checkNotNullParameter(subCheckBoxList, "subCheckBoxList");
        Intrinsics.checkNotNullParameter(identityViewModel, "identityViewModel");
        this.selectAllCheckbox = selectAllCheckbox;
        this.subCheckBoxList = subCheckBoxList;
        this.validationRule = list;
        this.identityViewModel = identityViewModel;
        String egdsElementId = selectAllCheckbox.getCheckBox().getEgdsElementId();
        this.selectAllCheckboxId = egdsElementId == null ? "" : egdsElementId;
        this.mainCheckboxState = C53513x2.m167685f(selectAllCheckbox.getCheckBox().getState(), null, 2, null);
        this.subCheckboxesStates = C53493s2.m167621h();
        this.errorMessage = C53513x2.m167685f("", null, 2, null);
        int i14 = 0;
        for (ConsentNestedCheckBox.SubCheckbox subCheckbox : subCheckBoxList) {
            this.subCheckboxesStates.put(Integer.valueOf(i14), this.subCheckBoxList.get(i14).getCheckBox().getState());
            i14++;
        }
    }

    @Override // o13.InterfaceC56825b
    /* renamed from: a */
    public AbstractC78679h mo177207a(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        if (Intrinsics.m123810e(id4, this.selectAllCheckboxId)) {
            return m177221o();
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC53449i1<String> m177208b() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final InterfaceC26302c getIdentityViewModel() {
        return this.identityViewModel;
    }

    /* renamed from: d */
    public final boolean m177210d(EnumC81339p state) {
        return state == EnumC81339p.f335983i || state == EnumC81339p.f335982h;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC53449i1<EnumC81339p> m177211e() {
        return this.mainCheckboxState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NestedCheckboxViewModel)) {
            return false;
        }
        NestedCheckboxViewModel nestedCheckboxViewModel = (NestedCheckboxViewModel) other;
        return Intrinsics.m123810e(this.selectAllCheckbox, nestedCheckboxViewModel.selectAllCheckbox) && Intrinsics.m123810e(this.subCheckBoxList, nestedCheckboxViewModel.subCheckBoxList) && Intrinsics.m123810e(this.validationRule, nestedCheckboxViewModel.validationRule) && Intrinsics.m123810e(this.identityViewModel, nestedCheckboxViewModel.identityViewModel);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ConsentNestedCheckBox.SelectAllCheckbox getSelectAllCheckbox() {
        return this.selectAllCheckbox;
    }

    @NotNull
    /* renamed from: g */
    public final List<ConsentNestedCheckBox.SubCheckbox> m177213g() {
        return this.subCheckBoxList;
    }

    @NotNull
    /* renamed from: h */
    public final SnapshotStateMap<Integer, EnumC81339p> m177214h() {
        return this.subCheckboxesStates;
    }

    public int hashCode() {
        int iHashCode = ((this.selectAllCheckbox.hashCode() * 31) + this.subCheckBoxList.hashCode()) * 31;
        List<ConsentNestedCheckBox.ValidationRule> list = this.validationRule;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.identityViewModel.hashCode();
    }

    /* renamed from: i */
    public final void m177215i() {
        ClientSideAnalytics clientSideAnalytics;
        CheckBox.CheckedAnalytics checkedAnalytics = this.selectAllCheckbox.getCheckBox().getCheckedAnalytics();
        if (checkedAnalytics == null || (clientSideAnalytics = checkedAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        this.identityViewModel.mo78087s1(new C71303e(C63528a.m197810a(clientSideAnalytics)));
    }

    /* renamed from: j */
    public final void m177216j() {
        ClientSideAnalytics clientSideAnalytics;
        CheckBox.UncheckedAnalytics uncheckedAnalytics = this.selectAllCheckbox.getCheckBox().getUncheckedAnalytics();
        if (uncheckedAnalytics == null || (clientSideAnalytics = uncheckedAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        this.identityViewModel.mo78087s1(new C71303e(C63528a.m197810a(clientSideAnalytics)));
    }

    /* renamed from: k */
    public final void m177217k(int index) {
        ClientSideAnalytics clientSideAnalytics;
        CheckBox.CheckedAnalytics checkedAnalytics = this.subCheckBoxList.get(index).getCheckBox().getCheckedAnalytics();
        if (checkedAnalytics == null || (clientSideAnalytics = checkedAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        this.identityViewModel.mo78087s1(new C71303e(C63528a.m197810a(clientSideAnalytics)));
    }

    /* renamed from: l */
    public final void m177218l(int index) {
        ClientSideAnalytics clientSideAnalytics;
        CheckBox.UncheckedAnalytics uncheckedAnalytics = this.subCheckBoxList.get(index).getCheckBox().getUncheckedAnalytics();
        if (uncheckedAnalytics == null || (clientSideAnalytics = uncheckedAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        this.identityViewModel.mo78087s1(new C71303e(C63528a.m197810a(clientSideAnalytics)));
    }

    /* renamed from: m */
    public final void m177219m(int index, @NotNull EnumC78664a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.errorMessage.setValue("");
        if (state == EnumC78664a.On) {
            m177218l(index);
            Integer numValueOf = Integer.valueOf(index);
            SnapshotStateMap<Integer, EnumC81339p> snapshotStateMap = this.subCheckboxesStates;
            EnumC81339p enumC81339p = EnumC81339p.f335983i;
            snapshotStateMap.put(numValueOf, enumC81339p);
            if (this.mainCheckboxState.getValue() == EnumC81339p.f335981g) {
                m177216j();
            }
            this.mainCheckboxState.setValue(enumC81339p);
            return;
        }
        m177217k(index);
        this.subCheckboxesStates.put(Integer.valueOf(index), EnumC81339p.f335981g);
        Iterator<Map.Entry<Integer, EnumC81339p>> it = this.subCheckboxesStates.entrySet().iterator();
        while (it.hasNext()) {
            EnumC81339p enumC81339p2 = this.subCheckboxesStates.get(Integer.valueOf(it.next().getKey().intValue()));
            EnumC81339p enumC81339p3 = EnumC81339p.f335983i;
            if (enumC81339p2 == enumC81339p3) {
                this.mainCheckboxState.setValue(enumC81339p3);
                return;
            }
            this.mainCheckboxState.setValue(EnumC81339p.f335981g);
        }
        if (this.mainCheckboxState.getValue() == EnumC81339p.f335981g) {
            m177215i();
        }
    }

    /* renamed from: n */
    public final void m177220n(@NotNull EnumC78664a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.errorMessage.setValue("");
        SnapshotStateMap<Integer, EnumC81339p> snapshotStateMapM167621h = C53493s2.m167621h();
        if (state == EnumC78664a.On) {
            m177216j();
            this.mainCheckboxState.setValue(EnumC81339p.f335983i);
            for (Map.Entry<Integer, EnumC81339p> entry : this.subCheckboxesStates.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                if (entry.getValue() == EnumC81339p.f335981g) {
                    m177218l(iIntValue);
                }
                snapshotStateMapM167621h.put(Integer.valueOf(iIntValue), EnumC81339p.f335983i);
            }
            this.subCheckboxesStates = snapshotStateMapM167621h;
            return;
        }
        m177215i();
        this.mainCheckboxState.setValue(EnumC81339p.f335981g);
        for (Map.Entry<Integer, EnumC81339p> entry2 : this.subCheckboxesStates.entrySet()) {
            int iIntValue2 = entry2.getKey().intValue();
            if (entry2.getValue() == EnumC81339p.f335983i) {
                m177217k(iIntValue2);
            }
            snapshotStateMapM167621h.put(Integer.valueOf(iIntValue2), EnumC81339p.f335981g);
        }
        this.subCheckboxesStates = snapshotStateMapM167621h;
    }

    /* renamed from: o */
    public final AbstractC78679h m177221o() {
        ConsentNestedCheckBox.ValidationRule validationRule;
        RequiredInputValidation requiredInputValidation;
        if (!m177210d(this.mainCheckboxState.getValue())) {
            return AbstractC78679h.b.f322605a;
        }
        InterfaceC53449i1<String> interfaceC53449i1 = this.errorMessage;
        List<ConsentNestedCheckBox.ValidationRule> list = this.validationRule;
        interfaceC53449i1.setValue(String.valueOf((list == null || (validationRule = list.get(0)) == null || (requiredInputValidation = validationRule.getRequiredInputValidation()) == null) ? null : requiredInputValidation.getErrorMessage()));
        return new AbstractC78679h.a(this.errorMessage.getValue());
    }

    @NotNull
    public String toString() {
        return "NestedCheckboxViewModel(selectAllCheckbox=" + this.selectAllCheckbox + ", subCheckBoxList=" + this.subCheckBoxList + ", validationRule=" + this.validationRule + ", identityViewModel=" + this.identityViewModel + ")";
    }
}
