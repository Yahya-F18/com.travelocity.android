package androidx.constraintlayout.compose;

import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.constraintlayout.compose.InterfaceC3687u;
import androidx.constraintlayout.core.parser.CLParsingException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p593s2.C67054c;
import p593s2.C67055d;
import p593s2.C67057f;
import p593s2.C67058g;

/* compiled from: JSONConstraintSet.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010$\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u0016\u0010'\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Landroidx/constraintlayout/compose/h0;", "Landroidx/constraintlayout/compose/b0;", "Landroidx/constraintlayout/compose/u;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Landroidx/compose/ui/layout/j0;", "measurables", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Z", "Ljava/util/ArrayList;", "Landroidx/constraintlayout/compose/v;", "designElements", "", "l", "(Ljava/util/ArrayList;)V", "Landroidx/constraintlayout/compose/n0;", "state", "g", "(Landroidx/constraintlayout/compose/n0;)V", "Landroidx/constraintlayout/compose/k0;", "layoutVariables", "k", "(Landroidx/constraintlayout/compose/k0;)V", "Landroidx/constraintlayout/compose/n;", "Landroidx/constraintlayout/compose/n;", "d", "()Landroidx/constraintlayout/compose/n;", "extendFrom", "Ljava/util/HashMap;", "", "", "Ljava/util/HashMap;", "overridedVariables", "m", "Ljava/lang/String;", "overrideVariables", "n", "Z", "_isDirty", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.h0 */
/* loaded from: classes.dex */
public final class C3665h0 extends AbstractC3653b0 implements InterfaceC3687u {

    /* renamed from: k, reason: from kotlin metadata */
    public final InterfaceC3676n extendFrom;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final HashMap<String, Float> overridedVariables;

    /* renamed from: m, reason: from kotlin metadata */
    public final String overrideVariables;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean _isDirty;

    @Override // androidx.constraintlayout.compose.InterfaceC3687u, androidx.constraintlayout.compose.InterfaceC3676n
    /* renamed from: a */
    public void mo15608a(@NotNull C3677n0 c3677n0, @NotNull List<? extends InterfaceC3318j0> list) {
        InterfaceC3687u.a.m15779a(this, c3677n0, list);
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3676n
    /* renamed from: c */
    public boolean mo15609c(@NotNull List<? extends InterfaceC3318j0> measurables) {
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        return this._isDirty;
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3687u
    /* renamed from: d, reason: from getter */
    public InterfaceC3676n getExtendFrom() {
        return this.extendFrom;
    }

    public boolean equals(Object other) {
        if (other instanceof C3665h0) {
            return Intrinsics.m123810e(getCurrentContent(), ((C3665h0) other).getCurrentContent());
        }
        return false;
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3687u
    /* renamed from: g */
    public void mo15611g(@NotNull C3677n0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C3671k0 c3671k0 = new C3671k0();
        m15668k(c3671k0);
        try {
            C3682q.m15767n(getCurrentContent(), state, c3671k0);
            this._isDirty = false;
        } catch (Exception unused) {
            this._isDirty = true;
        }
    }

    /* renamed from: k */
    public final void m15668k(C3671k0 layoutVariables) {
        String str = this.overrideVariables;
        if (str != null) {
            try {
                C67057f c67057fM210246d = C67058g.m210246d(str);
                int size = c67057fM210246d.size();
                if (size > 0) {
                    int i14 = 0;
                    while (true) {
                        int i15 = i14 + 1;
                        C67054c c67054cM210227v = c67057fM210246d.m210227v(i14);
                        if (c67054cM210227v == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.core.parser.CLKey");
                        }
                        C67055d c67055d = (C67055d) c67054cM210227v;
                        float fMo210233k = c67055d.m210242Q().mo210233k();
                        String strM210230b = c67055d.m210230b();
                        Intrinsics.checkNotNullExpressionValue(strM210230b, "key.content()");
                        layoutVariables.m15703g(strM210230b, fMo210233k);
                        if (i15 >= size) {
                            break;
                        } else {
                            i14 = i15;
                        }
                    }
                }
            } catch (CLParsingException e14) {
                System.err.println(Intrinsics.m123821p("exception: ", e14));
            }
        }
        for (String name : this.overridedVariables.keySet()) {
            Intrinsics.checkNotNullExpressionValue(name, "name");
            Float f14 = this.overridedVariables.get(name);
            Intrinsics.m123812g(f14);
            layoutVariables.m15703g(name, f14.floatValue());
        }
    }

    /* renamed from: l */
    public final void m15669l(@NotNull ArrayList<DesignElement> designElements) {
        Intrinsics.checkNotNullParameter(designElements, "designElements");
        try {
            designElements.clear();
            C3682q.m15760g(getCurrentContent(), designElements);
        } catch (Exception unused) {
        }
    }
}
