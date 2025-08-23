package ah1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uz2.AbstractC76863d;

/* compiled from: NonQueryBoundChoreographyWrapper.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aa\u0010\r\u001a\u00020\u000b\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00050\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "T", "Lah1/d;", "choreographyConfig", "Lkotlin/Function0;", "Law3/s0;", "Luz2/d;", "getComponentState", "", "componentTag", "Lkotlin/Function1;", "", "content", "b", "(Lah1/d;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "choreography_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah1.u */
/* loaded from: classes14.dex */
public final class C0878u {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: NonQueryBoundChoreographyWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah1.u$a */
    public static final class a<T> implements Function3<AbstractC76863d<? extends T>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<AbstractC76863d<? extends T>, InterfaceC3048a, Integer, Unit> f4305d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super AbstractC76863d<? extends T>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f4305d = function3;
        }

        /* renamed from: a */
        public final void m2778a(AbstractC76863d<? extends T> res, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(res, "res");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(res) : interfaceC3048a.mo12203Q(res) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1324465828, i14, -1, "com.eg.sharedui.choreography.NonQueryBoundChoreographyWrapper.<anonymous> (NonQueryBoundChoreographyWrapper.kt:38)");
            }
            this.f4305d.invoke(res, interfaceC3048a, Integer.valueOf((i14 & 14) | AbstractC76863d.f311893d));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, InterfaceC3048a interfaceC3048a, Integer num) {
            m2778a((AbstractC76863d) obj, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m2776b(@org.jetbrains.annotations.NotNull final ah1.ChoreographyConfig r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, ? extends aw3.InterfaceC5625s0<? extends uz2.AbstractC76863d<? extends T>>> r18, java.lang.String r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super uz2.AbstractC76863d<? extends T>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah1.C0878u.m2776b(ah1.d, kotlin.jvm.functions.Function2, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m2777c(ChoreographyConfig choreographyConfig, Function2 function2, String str, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2776b(choreographyConfig, function2, str, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
