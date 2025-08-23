package eq2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import gq2.C30573a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchPlaybackFragment;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import x10.LodgingSearchFormQuery;
import z10.LodgingSearchFormFragment;

/* compiled from: FocusedSearchCollapsedPlaybackQueryInternal.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aT\u0010\r\u001a\u00020\u000b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042'\u0010\f\u001a#\u0012\u0004\u0012\u00020\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lx10/a$b;", "state", "", "useIcons", "Lkotlin/Function2;", "Ll10/v0;", "Lkotlin/ParameterName;", "name", "isFallback", "", "onDataReceived", "b", "(Ln0/d3;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eq2.c */
/* loaded from: classes2.dex */
public final class C25454c {
    /* renamed from: b */
    public static final void m75457b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<LodgingSearchFormQuery.Data>> state, final boolean z14, @NotNull final Function2<? super EGDSSearchPlaybackFragment, ? super Boolean, Unit> onDataReceived, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LodgingSearchFormFragment.Playback playback;
        EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDataReceived, "onDataReceived");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1889657207);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDataReceived) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1889657207, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.focusedsearchentry.playback.FocusedSearchCollapsedPlaybackQueryInternal (FocusedSearchCollapsedPlaybackQueryInternal.kt:16)");
            }
            EGDSSearchPlaybackFragment eGDSSearchPlaybackFragmentM91257c = C30573a.f114240a.m91257c(z14);
            AbstractC76863d<LodgingSearchFormQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                LodgingSearchFormFragment lodgingSearchFormFragment = ((LodgingSearchFormQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getSearchForm().getLodging().getLodgingSearchFormFragment();
                if (lodgingSearchFormFragment == null || (playback = lodgingSearchFormFragment.getPlayback()) == null || (eGDSSearchPlaybackFragment = playback.getEGDSSearchPlaybackFragment()) == null) {
                    onDataReceived.invoke(eGDSSearchPlaybackFragmentM91257c, Boolean.TRUE);
                } else {
                    onDataReceived.invoke(eGDSSearchPlaybackFragment, Boolean.FALSE);
                }
            } else if (!(value instanceof AbstractC76863d.Loading)) {
                if (!(value instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                onDataReceived.invoke(eGDSSearchPlaybackFragmentM91257c, Boolean.TRUE);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eq2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25454c.m75458c(state, z14, onDataReceived, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m75458c(InterfaceC53426d3 interfaceC53426d3, boolean z14, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75457b(interfaceC53426d3, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
