package androidx.compose.foundation.lazy;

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

/* compiled from: LazyListAnimateScrollScope.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0016\u001a\u00020\n2'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011¢\u0006\u0002\b\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u0014\u0010!\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u0014\u0010%\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001e¨\u0006&"}, m122960d2 = {"Landroidx/compose/foundation/lazy/f;", "Landroidx/compose/foundation/lazy/layout/g;", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;)V", "Landroidx/compose/foundation/gestures/h0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "scrollOffset", "", "b", "(Landroidx/compose/foundation/gestures/h0;II)V", "targetIndex", "", "d", "(I)F", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/lazy/q;", "layoutInfo", "g", "(Landroidx/compose/foundation/lazy/q;)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/LazyListState;", "()I", "firstVisibleItemIndex", PhoneLaunchActivity.TAG, "firstVisibleItemScrollOffset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lastVisibleItemIndex", "getItemCount", "itemCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.f */
/* loaded from: classes.dex */
public final class C2085f implements InterfaceC2161g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyListState state;

    public C2085f(@NotNull LazyListState lazyListState) {
        this.state = lazyListState;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: a */
    public int mo7762a() {
        return this.state.m7712n();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: b */
    public void mo7763b(@NotNull InterfaceC1916h0 interfaceC1916h0, int i14, int i15) {
        this.state.m7704K(i14, i15, true);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: c */
    public int mo7764c() {
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123306I0(this.state.m7718t().mo7673h());
        if (interfaceC2135l != null) {
            return interfaceC2135l.getIndex();
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: d */
    public float mo7765d(int targetIndex) {
        InterfaceC2135l interfaceC2135l;
        InterfaceC2204q interfaceC2204qM7718t = this.state.m7718t();
        if (interfaceC2204qM7718t.mo7673h().isEmpty()) {
            return 0.0f;
        }
        List<InterfaceC2135l> listMo7673h = interfaceC2204qM7718t.mo7673h();
        int size = listMo7673h.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                interfaceC2135l = null;
                break;
            }
            interfaceC2135l = listMo7673h.get(i14);
            if (interfaceC2135l.getIndex() == targetIndex) {
                break;
            }
            i14++;
        }
        return interfaceC2135l == null ? (m7768g(interfaceC2204qM7718t) * (targetIndex - mo7762a())) - mo7767f() : r4.getOffset();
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
        return this.state.m7713o();
    }

    /* renamed from: g */
    public final int m7768g(InterfaceC2204q layoutInfo) {
        List<InterfaceC2135l> listMo7673h = layoutInfo.mo7673h();
        int size = listMo7673h.size();
        int size2 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            size2 += listMo7673h.get(i14).getSize();
        }
        return (size2 / listMo7673h.size()) + layoutInfo.getMainAxisItemSpacing();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    public int getItemCount() {
        return this.state.m7718t().getTotalItemsCount();
    }
}
