package com.egcomponents.badge.egds;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import kotlin.C53513x2;
import kotlin.Function0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import vb3.AbstractC77610d;
import wc3.AbstractC79166b;
import x23.EGDSBadgeInfo;
import x23.IconInfo;

/* compiled from: EGDSBadge.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR/\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lcom/egcomponents/badge/egds/EGDSBadge;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Content", "(Landroidx/compose/runtime/a;I)V", "Lx23/b;", "<set-?>", "d", "Ln0/i1;", "getEgdsBadgeInfo", "()Lx23/b;", "setEgdsBadgeInfo", "(Lx23/b;)V", "egdsBadgeInfo", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGDSBadge extends AbstractComposeView {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 egdsBadgeInfo;

    /* compiled from: EGDSBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.egcomponents.badge.egds.EGDSBadge$a */
    public static final class C9499a implements Function2<InterfaceC3048a, Integer, Unit> {
        public C9499a() {
        }

        /* renamed from: a */
        public final void m37130a(InterfaceC3048a interfaceC3048a, int i14) {
            Integer iconId;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1054360079, i14, -1, "com.egcomponents.badge.egds.EGDSBadge.Content.<anonymous> (EGDSBadge.kt:25)");
            }
            EGDSBadgeInfo egdsBadgeInfo = EGDSBadge.this.getEgdsBadgeInfo();
            AbstractC77610d type = egdsBadgeInfo != null ? egdsBadgeInfo.getType() : null;
            if (type != null) {
                EGDSBadge eGDSBadge = EGDSBadge.this;
                EGDSBadgeInfo egdsBadgeInfo2 = eGDSBadge.getEgdsBadgeInfo();
                Intrinsics.m123812g(egdsBadgeInfo2);
                IconInfo iconInfo = egdsBadgeInfo2.getIconInfo();
                AbstractC79166b.a aVar = (iconInfo == null || (iconId = iconInfo.getIconId()) == null) ? null : new AbstractC79166b.a(iconId.intValue(), null, null, 6, null);
                EGDSBadgeInfo egdsBadgeInfo3 = eGDSBadge.getEgdsBadgeInfo();
                Intrinsics.m123812g(egdsBadgeInfo3);
                String text = egdsBadgeInfo3.getText();
                EGDSBadgeInfo egdsBadgeInfo4 = eGDSBadge.getEgdsBadgeInfo();
                Intrinsics.m123812g(egdsBadgeInfo4);
                C7810a.m32195a(type, null, text, aVar, egdsBadgeInfo4.getContentDescription(), interfaceC3048a, AbstractC77610d.f316499b | (AbstractC79166b.a.f326108e << 9), 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37130a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGDSBadge(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void Content(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1612784346);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1612784346, i14, -1, "com.egcomponents.badge.egds.EGDSBadge.Content (EGDSBadge.kt:23)");
        }
        Function0.m31514c(C76975c.m241308e(1054360079, true, new C9499a(), interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final EGDSBadgeInfo getEgdsBadgeInfo() {
        return (EGDSBadgeInfo) this.egdsBadgeInfo.getValue();
    }

    public final void setEgdsBadgeInfo(EGDSBadgeInfo eGDSBadgeInfo) {
        this.egdsBadgeInfo.setValue(eGDSBadgeInfo);
    }

    public /* synthetic */ EGDSBadge(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGDSBadge(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        this.egdsBadgeInfo = C53513x2.m167685f(null, null, 2, null);
    }
}
