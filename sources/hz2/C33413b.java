package hz2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import uz2.AbstractC76863d;

/* compiled from: ComponentWrapper.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a{\u0010\u0010\u001a\u00020\u000e\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n2$\u0010\u000f\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "T", "Landroidx/compose/ui/Modifier;", "modifier", "", "enableRum", "", "componentId", "Lbk0/d;", "viewMetadata", "Ln0/d3;", "Luz2/d;", "state", "Lkotlin/Function2;", "", "content", "b", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Lbk0/d;Ln0/d3;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hz2.b */
/* loaded from: classes2.dex */
public final class C33413b {

    /* compiled from: ComponentWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hz2.b$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends T>>, InterfaceC3048a, Integer, Unit> f126048d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<T>> f126049e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function4<? super Modifier, ? super InterfaceC53426d3<? extends AbstractC76863d<? extends T>>, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC53426d3<? extends AbstractC76863d<? extends T>> interfaceC53426d3) {
            this.f126048d = function4;
            this.f126049e = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m99015a(Modifier rumModifier, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(rumModifier, "rumModifier");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(rumModifier) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1523955652, i14, -1, "com.eg.shareduicore.ComponentWrapper.<anonymous> (ComponentWrapper.kt:41)");
            }
            this.f126048d.invoke(rumModifier, this.f126049e, interfaceC3048a, Integer.valueOf(i14 & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m99015a(modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0156  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m99013b(androidx.compose.p019ui.Modifier r13, final boolean r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, bk0.ViewMetadata r16, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<? extends T>> r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super androidx.compose.p019ui.Modifier, ? super kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<? extends T>>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hz2.C33413b.m99013b(androidx.compose.ui.Modifier, boolean, java.lang.String, bk0.d, n0.d3, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m99014c(Modifier modifier, boolean z14, String str, ViewMetadata viewMetadata, InterfaceC53426d3 interfaceC53426d3, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m99013b(modifier, z14, str, viewMetadata, interfaceC53426d3, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
