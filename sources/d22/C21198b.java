package d22;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b22.AbstractC5880b;
import b22.C5886h;
import b22.InterfaceC5881c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mo.RandomAccessOneQuery;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: CheckInCheckOut.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lmo/a$b;", "result", "Lkotlin/Function0;", "", "navigationIntent", "b", "(Landroidx/compose/ui/Modifier;Luz2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d22.b */
/* loaded from: classes19.dex */
public final class C21198b {

    /* compiled from: CheckInCheckOut.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"d22/b$a", "Lb22/c;", "Lb22/b;", "action", "", "onAction", "(Lb22/b;)V", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d22.b$a */
    public static final class a implements InterfaceC5881c {

        /* renamed from: a */
        public final /* synthetic */ Function0<Unit> f73069a;

        public a(Function0<Unit> function0) {
            this.f73069a = function0;
        }

        @Override // b22.InterfaceC5881c
        public void onAction(AbstractC5880b action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.f73069a.invoke();
        }
    }

    /* renamed from: b */
    public static final void m62286b(@NotNull Modifier modifier, @NotNull AbstractC76863d<RandomAccessOneQuery.Data> result, @NotNull final Function0<Unit> navigationIntent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        final AbstractC76863d<RandomAccessOneQuery.Data> abstractC76863d;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(navigationIntent, "navigationIntent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1693915780);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navigationIntent) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            abstractC76863d = result;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1693915780, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.consumers.CheckInCheckOutV2 (CheckInCheckOut.kt:15)");
            }
            modifier2 = modifier;
            abstractC76863d = result;
            C5886h.m26540d(modifier2, null, abstractC76863d, new a(navigationIntent), interfaceC3048aMo12172C, (i15 & 14) | (AbstractC76863d.f311893d << 6) | ((i15 << 3) & 896), 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d22.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21198b.m62287c(modifier2, abstractC76863d, navigationIntent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m62287c(Modifier modifier, AbstractC76863d abstractC76863d, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62286b(modifier, abstractC76863d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
