package iq2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import hq2.InterfaceC32732k;
import hq2.LodgingSupportFallbackConfig;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import wo2.C80114f;
import wo2.C80116h;
import wo2.FallbackStateData;
import x10.LodgingSearchFormQuery;
import xo2.C83556a;
import xo2.C83557b;
import z10.LodgingSearchFormFragment;

/* compiled from: RequestLodgingSearchFormInternal.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aq\u0010\u000f\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lx10/a$b;", "state", "Lhq2/s;", "lodgingSupportFallbackConfig", "Lkotlin/Function0;", "", "internalOnLoadingStartedAction", "Lkotlin/Function1;", "Lz10/q;", "internalOnLoadedAction", "internalOnFallbackLoadedAction", "Lhq2/k;", "publicAction", "b", "(Ln0/d3;Lhq2/s;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "d", "(Lhq2/s;)Lz10/q;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iq2.z1 */
/* loaded from: classes2.dex */
public final class C35403z1 {
    /* renamed from: b */
    public static final void m105775b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<LodgingSearchFormQuery.Data>> state, LodgingSupportFallbackConfig lodgingSupportFallbackConfig, @NotNull final Function0<Unit> internalOnLoadingStartedAction, @NotNull final Function1<? super LodgingSearchFormFragment, Unit> internalOnLoadedAction, @NotNull final Function0<Unit> internalOnFallbackLoadedAction, @NotNull final Function1<? super InterfaceC32732k, Unit> publicAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        LodgingSupportFallbackConfig lodgingSupportFallbackConfig2;
        boolean z14;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(internalOnLoadingStartedAction, "internalOnLoadingStartedAction");
        Intrinsics.checkNotNullParameter(internalOnLoadedAction, "internalOnLoadedAction");
        Intrinsics.checkNotNullParameter(internalOnFallbackLoadedAction, "internalOnFallbackLoadedAction");
        Intrinsics.checkNotNullParameter(publicAction, "publicAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1919546678);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            if ((i15 & 2) == 0) {
                lodgingSupportFallbackConfig2 = lodgingSupportFallbackConfig;
                int i17 = interfaceC3048aMo12172C.mo12268t(lodgingSupportFallbackConfig2) ? 32 : 16;
                i16 |= i17;
            } else {
                lodgingSupportFallbackConfig2 = lodgingSupportFallbackConfig;
            }
            i16 |= i17;
        } else {
            lodgingSupportFallbackConfig2 = lodgingSupportFallbackConfig;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(internalOnLoadingStartedAction) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(internalOnLoadedAction) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(internalOnFallbackLoadedAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(publicAction) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) != 0 && !interfaceC3048aMo12172C.mo12259q()) {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 2) != 0) {
                    i16 &= -113;
                }
            } else if ((i15 & 2) != 0) {
                i16 &= -113;
                lodgingSupportFallbackConfig2 = new LodgingSupportFallbackConfig(false, false, false, 7, null);
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(1919546678, i16, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.RequestLodgingSearchFormQueryInternal (RequestLodgingSearchFormInternal.kt:36)");
            }
            AbstractC76863d<LodgingSearchFormQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                LodgingSearchFormFragment lodgingSearchFormFragment = ((LodgingSearchFormQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getSearchForm().getLodging().getLodgingSearchFormFragment();
                if (lodgingSearchFormFragment != null) {
                    z14 = false;
                } else {
                    lodgingSearchFormFragment = m105777d(lodgingSupportFallbackConfig2);
                    z14 = true;
                }
                internalOnLoadedAction.invoke(lodgingSearchFormFragment);
                if (z14) {
                    internalOnFallbackLoadedAction.invoke();
                    publicAction.invoke(InterfaceC32732k.a.f123114a);
                }
            } else if (value instanceof AbstractC76863d.Loading) {
                internalOnLoadingStartedAction.invoke();
            } else if (value instanceof AbstractC76863d.Error) {
                internalOnLoadedAction.invoke(m105777d(lodgingSupportFallbackConfig2));
                internalOnFallbackLoadedAction.invoke();
                publicAction.invoke(InterfaceC32732k.a.f123114a);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final LodgingSupportFallbackConfig lodgingSupportFallbackConfig3 = lodgingSupportFallbackConfig2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.y1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35403z1.m105776c(state, lodgingSupportFallbackConfig3, internalOnLoadingStartedAction, internalOnLoadedAction, internalOnFallbackLoadedAction, publicAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m105776c(InterfaceC53426d3 interfaceC53426d3, LodgingSupportFallbackConfig lodgingSupportFallbackConfig, Function0 function0, Function1 function1, Function0 function02, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105775b(interfaceC53426d3, lodgingSupportFallbackConfig, function0, function1, function02, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final LodgingSearchFormFragment m105777d(LodgingSupportFallbackConfig lodgingSupportFallbackConfig) {
        return new FallbackStateData(C80116h.m253076c(new C80116h(), 0, false, null, null, null, 31, null), C80114f.m253037h(new C80114f(), lodgingSupportFallbackConfig.getIsSupportFallbackDateLess(), false, false, false, lodgingSupportFallbackConfig.getIsSupportFallbackFlexDateVrbo(), 14, null), lodgingSupportFallbackConfig.getIsSupportFallbackMultiRooms() ? C83557b.m263314j(new C83557b(null, 1, null), null, false, 3, null) : C83556a.m263287g(new C83556a(null, 1, null), false, false, false, 7, null)).m253105e();
    }
}
