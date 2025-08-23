package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.SolidColor;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53493s2;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p002a0.C0009e;
import p002a0.InterfaceC0014j;
import p396l2.C42759h;

/* compiled from: TextFieldDefaults.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aH\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0003ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f²\u0006\f\u0010\u000e\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"", "enabled", "isError", "La0/j;", "interactionSource", "Landroidx/compose/material/t3;", "colors", "Ll2/h;", "focusedBorderThickness", "unfocusedBorderThickness", "Ln0/d3;", "Landroidx/compose/foundation/j;", "b", "(ZZLa0/j;Landroidx/compose/material/t3;FFLandroidx/compose/runtime/a;I)Ln0/d3;", "focused", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.v3 */
/* loaded from: classes.dex */
public final class C2827v3 {
    /* renamed from: b */
    public static final InterfaceC53426d3<BorderStroke> m11237b(boolean z14, boolean z15, InterfaceC0014j interfaceC0014j, InterfaceC2817t3 interfaceC2817t3, float f14, float f15, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC53426d3<C42759h> interfaceC53426d3M167631r;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1097899920, i14, -1, "androidx.compose.material.animateBorderStrokeAsState (TextFieldDefaults.kt:982)");
        }
        InterfaceC53426d3<Boolean> interfaceC53426d3M10a = C0009e.m10a(interfaceC0014j, interfaceC3048a, (i14 >> 6) & 14);
        InterfaceC53426d3<Color> interfaceC53426d3Mo11110c = interfaceC2817t3.mo11110c(z14, z15, interfaceC0014j, interfaceC3048a, i14 & 8190);
        float f16 = m11238c(interfaceC53426d3M10a) ? f14 : f15;
        if (z14) {
            interfaceC3048a.mo12271u(772641254);
            interfaceC53426d3M167631r = C76886c.m240889c(f16, C76914j.m240974n(150, 0, null, 6, null), null, null, interfaceC3048a, 48, 12);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(772737540);
            interfaceC53426d3M167631r = C53493s2.m167631r(C42759h.m134760k(f15), interfaceC3048a, (i14 >> 15) & 14);
            interfaceC3048a.mo12262r();
        }
        InterfaceC53426d3<BorderStroke> interfaceC53426d3M167631r2 = C53493s2.m167631r(new BorderStroke(interfaceC53426d3M167631r.getValue().m134769v(), new SolidColor(interfaceC53426d3Mo11110c.getValue().getValue(), null), null), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M167631r2;
    }

    /* renamed from: c */
    public static final boolean m11238c(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }
}
