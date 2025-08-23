package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1928n0;
import androidx.compose.foundation.lazy.layout.InterfaceC2161g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42769r;

/* compiled from: LazyStaggeredGridAnimateScrollScope.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0016\u001a\u00020\n2'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011¢\u0006\u0002\b\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u0014\u0010!\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u0014\u0010%\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001e¨\u0006&"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/b;", "Landroidx/compose/foundation/lazy/layout/g;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;)V", "Landroidx/compose/foundation/gestures/h0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "scrollOffset", "", "b", "(Landroidx/compose/foundation/gestures/h0;II)V", "targetIndex", "", "d", "(I)F", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "layoutInfo", "g", "(Landroidx/compose/foundation/lazy/staggeredgrid/q;)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "()I", "firstVisibleItemIndex", PhoneLaunchActivity.TAG, "firstVisibleItemScrollOffset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lastVisibleItemIndex", "getItemCount", "itemCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.b */
/* loaded from: classes.dex */
public final class C2216b implements InterfaceC2161g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyStaggeredGridState state;

    public C2216b(@NotNull LazyStaggeredGridState lazyStaggeredGridState) {
        this.state = lazyStaggeredGridState;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: a */
    public int mo7762a() {
        return this.state.m8274m();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: b */
    public void mo7763b(@NotNull InterfaceC1916h0 interfaceC1916h0, int i14, int i15) {
        this.state.m8266J(i14, i15, true);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: c */
    public int mo7764c() {
        InterfaceC2230i interfaceC2230i = (InterfaceC2230i) CollectionsKt.m123306I0(this.state.m8279r().mo8351h());
        if (interfaceC2230i != null) {
            return interfaceC2230i.getIndex();
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: d */
    public float mo7765d(int targetIndex) {
        InterfaceC2230i interfaceC2230i;
        InterfaceC2238q interfaceC2238qM8279r = this.state.m8279r();
        if (interfaceC2238qM8279r.mo8351h().isEmpty()) {
            return 0.0f;
        }
        List<InterfaceC2230i> listMo8351h = interfaceC2238qM8279r.mo8351h();
        int size = listMo8351h.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                interfaceC2230i = null;
                break;
            }
            interfaceC2230i = listMo8351h.get(i14);
            if (interfaceC2230i.getIndex() == targetIndex) {
                break;
            }
            i14++;
        }
        if (interfaceC2230i != null) {
            return interfaceC2238qM8279r.getCom.expediagroup.ui.platform.mojo.protocol.model.ListElement.JSON_PROPERTY_ORIENTATION java.lang.String() == EnumC1906c0.Vertical ? C42765n.m134811k(r4.getOffset()) : C42765n.m134810j(r4.getOffset());
        }
        int iM8296g = m8296g(interfaceC2238qM8279r);
        int iM8277p = this.state.m8277p();
        return (iM8296g * ((targetIndex / iM8277p) - (mo7762a() / iM8277p))) - mo7767f();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: e */
    public Object mo7766e(@NotNull Function2<? super InterfaceC1916h0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM6972a = InterfaceC1928n0.m6972a(this.state, null, function2, continuation, 1, null);
        return objM6972a == C23268a.m68194g() ? objM6972a : Unit.f159932a;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: f */
    public int mo7767f() {
        return this.state.m8275n();
    }

    /* renamed from: g */
    public final int m8296g(InterfaceC2238q layoutInfo) {
        List<InterfaceC2230i> listMo8351h = layoutInfo.mo8351h();
        int size = listMo8351h.size();
        int iM134845f = 0;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC2230i interfaceC2230i = listMo8351h.get(i14);
            iM134845f += layoutInfo.getCom.expediagroup.ui.platform.mojo.protocol.model.ListElement.JSON_PROPERTY_ORIENTATION java.lang.String() == EnumC1906c0.Vertical ? C42769r.m134845f(interfaceC2230i.getSize()) : C42769r.m134846g(interfaceC2230i.getSize());
        }
        return (iM134845f / listMo8351h.size()) + layoutInfo.getMainAxisItemSpacing();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    public int getItemCount() {
        return this.state.m8279r().getTotalItemsCount();
    }
}
