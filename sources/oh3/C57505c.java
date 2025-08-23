package oh3;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oh3.AbstractC57503a;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormsStateRepository.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Loh3/c;", "", "<init>", "()V", "Loh3/a;", "signal", "", "b", "(Loh3/a;)V", "Law3/e0;", "Loh3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/e0;", "_searchFormState", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "searchState", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oh3.c */
/* loaded from: classes7.dex */
public final class C57505c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<SearchFormsState> _searchFormState;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<SearchFormsState> searchState;

    public C57505c() {
        InterfaceC5597e0<SearchFormsState> interfaceC5597e0M25784a = C5629u0.m25784a(new SearchFormsState(null, null, null, null, 15, null));
        this._searchFormState = interfaceC5597e0M25784a;
        this.searchState = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC5625s0<SearchFormsState> m179661a() {
        return this.searchState;
    }

    /* renamed from: b */
    public final void m179662b(@NotNull AbstractC57503a signal) {
        SearchFormsState value;
        SearchFormsState value2;
        SearchFormsState value3;
        SearchFormsState value4;
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof AbstractC57503a.UpdateRoute) {
            InterfaceC5597e0<SearchFormsState> interfaceC5597e0 = this._searchFormState;
            do {
                value4 = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value4, SearchFormsState.m179657b(value4, ((AbstractC57503a.UpdateRoute) signal).getRoute(), null, null, null, 14, null)));
            return;
        }
        if (signal instanceof AbstractC57503a.UpdateLodgingParam) {
            InterfaceC5597e0<SearchFormsState> interfaceC5597e02 = this._searchFormState;
            do {
                value3 = interfaceC5597e02.getValue();
            } while (!interfaceC5597e02.compareAndSet(value3, SearchFormsState.m179657b(value3, null, ((AbstractC57503a.UpdateLodgingParam) signal).getParam(), null, null, 13, null)));
        } else if (signal instanceof AbstractC57503a.UpdateCarsDeepLinkParam) {
            InterfaceC5597e0<SearchFormsState> interfaceC5597e03 = this._searchFormState;
            do {
                value2 = interfaceC5597e03.getValue();
            } while (!interfaceC5597e03.compareAndSet(value2, SearchFormsState.m179657b(value2, null, null, ((AbstractC57503a.UpdateCarsDeepLinkParam) signal).getParam(), null, 11, null)));
        } else {
            if (!(signal instanceof AbstractC57503a.UpdateWebViewUrl)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC5597e0<SearchFormsState> interfaceC5597e04 = this._searchFormState;
            do {
                value = interfaceC5597e04.getValue();
            } while (!interfaceC5597e04.compareAndSet(value, SearchFormsState.m179657b(value, null, null, null, ((AbstractC57503a.UpdateWebViewUrl) signal).getUrl(), 7, null)));
        }
    }
}
