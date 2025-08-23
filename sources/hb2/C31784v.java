package hb2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import kb2.TripsBadgeVM;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77609c;
import vb3.EnumC77611e;
import vb3.EnumC77615i;

/* compiled from: TripsBadge.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lkb2/j0;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lkb2/j0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hb2.v */
/* loaded from: classes19.dex */
public final class C31784v {

    /* compiled from: TripsBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hb2.v$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f119434a;

        static {
            int[] iArr = new int[EnumC77609c.values().length];
            try {
                iArr[EnumC77609c.f316482n.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC77609c.f316483o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC77609c.f316484p.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC77609c.f316485q.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC77609c.f316490v.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC77609c.f316475g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC77609c.f316476h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC77609c.f316477i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC77609c.f316478j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC77609c.f316479k.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC77609c.f316480l.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC77609c.f316481m.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            f119434a = iArr;
        }
    }

    /* renamed from: b */
    public static final void m94365b(@NotNull final TripsBadgeVM viewModel, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        AbstractC77610d loyalty;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(11224778);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(viewModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(11224778, i16, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsBadge (TripsBadge.kt:16)");
            }
            EnumC77609c theme = viewModel.getTheme();
            EnumC77608b size = viewModel.getSize();
            String text = viewModel.getText();
            int i18 = -1;
            String contentDescription = viewModel.getContentDescription();
            EnumC77609c theme2 = viewModel.getTheme();
            if (theme2 != null) {
                i18 = a.f119434a[theme2.ordinal()];
            }
            switch (i18) {
                case 1:
                    loyalty = new AbstractC77610d.Loyalty(EnumC77611e.f316513f, size);
                    break;
                case 2:
                    loyalty = new AbstractC77610d.Loyalty(EnumC77611e.f316514g, size);
                    break;
                case 3:
                    loyalty = new AbstractC77610d.Loyalty(EnumC77611e.f316515h, size);
                    break;
                case 4:
                    loyalty = new AbstractC77610d.Loyalty(EnumC77611e.f316516i, size);
                    break;
                case 5:
                    loyalty = new AbstractC77610d.Loyalty(EnumC77611e.f316521n, size);
                    break;
                case 6:
                    loyalty = new AbstractC77610d.Standard(EnumC77615i.f316544e, size);
                    break;
                case 7:
                    loyalty = new AbstractC77610d.Standard(EnumC77615i.f316545f, size);
                    break;
                case 8:
                    loyalty = new AbstractC77610d.Standard(EnumC77615i.f316546g, size);
                    break;
                case 9:
                    loyalty = new AbstractC77610d.Standard(EnumC77615i.f316547h, size);
                    break;
                case 10:
                    loyalty = new AbstractC77610d.Standard(EnumC77615i.f316548i, size);
                    break;
                case 11:
                    loyalty = new AbstractC77610d.Standard(EnumC77615i.f316549j, size);
                    break;
                case 12:
                    loyalty = new AbstractC77610d.Standard(EnumC77615i.f316550k, size);
                    break;
                default:
                    loyalty = new AbstractC77610d.Standard(EnumC77615i.f316544e, size);
                    break;
            }
            if (theme == null) {
                interfaceC3048aMo12172C.mo12271u(-890340010);
                C31767q2.m94309c(modifier2, text, contentDescription, size, interfaceC3048aMo12172C, (i16 >> 3) & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-890167247);
                C7810a.m32195a(loyalty, modifier2, text, null, contentDescription, interfaceC3048aMo12172C, AbstractC77610d.f316499b | (i16 & 112), 8);
                modifier2 = modifier2;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31784v.m94366c(viewModel, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m94366c(TripsBadgeVM tripsBadgeVM, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94365b(tripsBadgeVM, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
