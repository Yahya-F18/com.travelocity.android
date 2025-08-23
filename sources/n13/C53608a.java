package n13;

import a23.C0147a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.CheckBox;
import o03.IdentityLegalConsentPopupComponent;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import z13.C86524b;

/* compiled from: LegalConsentPopUpViewModel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u001bB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ1\u0010\u0014\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b!\u0010'R#\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060 0)8\u0006¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b%\u0010+R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b\u001f\u0010-R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u001f\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0$8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b\u001b\u0010'R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00120 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120$8\u0006¢\u0006\f\n\u0004\b\u0018\u0010&\u001a\u0004\b\u001d\u0010'¨\u00063"}, m122960d2 = {"Ln13/a;", "", "Lo03/b3$b;", "consentCheckBox", "<init>", "(Lo03/b3$b;)V", "Lw1/a;", "toggleableState", "", "i", "(Lw1/a;)V", "j", "()V", "g", PhoneLaunchActivity.TAG, "Lkotlin/Function0;", "onAccept", "onDeny", "", "invokedFromFacebook", "o", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V", "h", "l", "k", "n", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lo03/b3$b;", "b", "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "d", "Ln0/i1;", "_showConsentDialog", "Ln0/d3;", "e", "Ln0/d3;", "()Ln0/d3;", "showConsentDialog", "", "Ljava/util/List;", "()Ljava/util/List;", "subCheckBoxToggleableState", "()Ln0/i1;", "rootCheckboxToggleableState", "", "_error", "error", "_invokedFromFacebook", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n13.a */
/* loaded from: classes3.dex */
public final class C53608a {

    /* renamed from: m */
    public static final int f214709m = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final IdentityLegalConsentPopupComponent.ConsentCheckBox consentCheckBox;

    /* renamed from: b, reason: from kotlin metadata */
    public Function0<Unit> onAccept;

    /* renamed from: c, reason: from kotlin metadata */
    public Function0<Unit> onDeny;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> _showConsentDialog;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Boolean> showConsentDialog;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC53449i1<EnumC78664a>> subCheckBoxToggleableState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC78664a> rootCheckboxToggleableState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> _error;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<String> error;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> _invokedFromFacebook;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Boolean> invokedFromFacebook;

    public C53608a(IdentityLegalConsentPopupComponent.ConsentCheckBox consentCheckBox) {
        List<InterfaceC53449i1<EnumC78664a>> listM123527n;
        this.consentCheckBox = consentCheckBox;
        InterfaceC53449i1<Boolean> interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this._showConsentDialog = interfaceC53449i1M167685f;
        this.showConsentDialog = interfaceC53449i1M167685f;
        List<CheckBox> listM271539d = C86524b.m271539d(consentCheckBox);
        if (listM271539d != null) {
            List<CheckBox> list = listM271539d;
            listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(C53513x2.m167685f(C0147a.m378a(((CheckBox) it.next()).getState()), null, 2, null));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        this.subCheckBoxToggleableState = listM123527n;
        CheckBox checkBoxM271538c = C86524b.m271538c(this.consentCheckBox);
        this.rootCheckboxToggleableState = C53513x2.m167685f(C0147a.m378a(checkBoxM271538c != null ? checkBoxM271538c.getState() : null), null, 2, null);
        InterfaceC53449i1<String> interfaceC53449i1M167685f2 = C53513x2.m167685f(null, null, 2, null);
        this._error = interfaceC53449i1M167685f2;
        this.error = interfaceC53449i1M167685f2;
        InterfaceC53449i1<Boolean> interfaceC53449i1M167685f3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this._invokedFromFacebook = interfaceC53449i1M167685f3;
        this.invokedFromFacebook = interfaceC53449i1M167685f3;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC53426d3<String> m168035a() {
        return this.error;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC53426d3<Boolean> m168036b() {
        return this.invokedFromFacebook;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC53449i1<EnumC78664a> m168037c() {
        return this.rootCheckboxToggleableState;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC53426d3<Boolean> m168038d() {
        return this.showConsentDialog;
    }

    @NotNull
    /* renamed from: e */
    public final List<InterfaceC53449i1<EnumC78664a>> m168039e() {
        return this.subCheckBoxToggleableState;
    }

    /* renamed from: f */
    public final void m168040f() {
        m168048n();
    }

    /* renamed from: g */
    public final void m168041g() {
        IdentityLegalConsentPopupComponent.ConsentCheckBox consentCheckBox = this.consentCheckBox;
        if (consentCheckBox == null || !C86524b.m271537b(consentCheckBox) || this.rootCheckboxToggleableState.getValue() == EnumC78664a.On) {
            m168047m();
        } else {
            this._error.setValue(C86524b.m271536a(this.consentCheckBox));
        }
    }

    /* renamed from: h */
    public final void m168042h() {
        m168048n();
        this._invokedFromFacebook.setValue(Boolean.FALSE);
    }

    /* renamed from: i */
    public final void m168043i(@NotNull EnumC78664a toggleableState) {
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        if (toggleableState == EnumC78664a.On) {
            m168045k();
        }
        Iterator<T> it = this.subCheckBoxToggleableState.iterator();
        while (it.hasNext()) {
            ((InterfaceC53449i1) it.next()).setValue(toggleableState);
        }
    }

    /* renamed from: j */
    public final void m168044j() {
        EnumC78664a enumC78664a;
        InterfaceC53449i1<EnumC78664a> interfaceC53449i1 = this.rootCheckboxToggleableState;
        List<InterfaceC53449i1<EnumC78664a>> list = this.subCheckBoxToggleableState;
        if ((list instanceof Collection) && list.isEmpty()) {
            m168045k();
            enumC78664a = EnumC78664a.On;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC53449i1) it.next()).getValue() != EnumC78664a.On) {
                    enumC78664a = EnumC78664a.Off;
                    break;
                }
            }
            m168045k();
            enumC78664a = EnumC78664a.On;
        }
        interfaceC53449i1.setValue(enumC78664a);
    }

    /* renamed from: k */
    public final void m168045k() {
        this._error.setValue(null);
    }

    /* renamed from: l */
    public final void m168046l() {
        CheckBox checkBox;
        m168045k();
        this._showConsentDialog.setValue(Boolean.FALSE);
        Iterator<T> it = this.subCheckBoxToggleableState.iterator();
        int i14 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) next;
            List<CheckBox> listM271539d = C86524b.m271539d(this.consentCheckBox);
            if (listM271539d != null && (checkBox = (CheckBox) CollectionsKt.m123365x0(listM271539d, i14)) != null) {
                state = checkBox.getState();
            }
            interfaceC53449i1.setValue(C0147a.m378a(state));
            i14 = i15;
        }
        InterfaceC53449i1<EnumC78664a> interfaceC53449i12 = this.rootCheckboxToggleableState;
        CheckBox checkBoxM271538c = C86524b.m271538c(this.consentCheckBox);
        interfaceC53449i12.setValue(C0147a.m378a(checkBoxM271538c != null ? checkBoxM271538c.getState() : null));
    }

    /* renamed from: m */
    public final void m168047m() {
        m168046l();
        Function0<Unit> function0 = this.onAccept;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: n */
    public final void m168048n() {
        m168046l();
        Function0<Unit> function0 = this.onDeny;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: o */
    public final void m168049o(@NotNull Function0<Unit> onAccept, @NotNull Function0<Unit> onDeny, boolean invokedFromFacebook) {
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        Intrinsics.checkNotNullParameter(onDeny, "onDeny");
        this.onAccept = onAccept;
        this.onDeny = onDeny;
        this._showConsentDialog.setValue(Boolean.TRUE);
        this._invokedFromFacebook.setValue(Boolean.valueOf(invokedFromFacebook));
    }
}
