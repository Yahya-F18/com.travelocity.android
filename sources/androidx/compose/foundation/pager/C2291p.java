package androidx.compose.foundation.pager;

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

/* compiled from: PagerLazyAnimateScrollScope.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/foundation/lazy/layout/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/pager/PagerState;)Landroidx/compose/foundation/lazy/layout/g;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.pager.p */
/* loaded from: classes.dex */
public final class C2291p {

    /* compiled from: PagerLazyAnimateScrollScope.kt */
    @Metadata(m122959d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0012\u001a\u00020\u00062'\u0010\u0011\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r¢\u0006\u0002\b\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015¨\u0006\u001f"}, m122960d2 = {"androidx/compose/foundation/pager/p$a", "Landroidx/compose/foundation/lazy/layout/g;", "Landroidx/compose/foundation/gestures/h0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "scrollOffset", "", "b", "(Landroidx/compose/foundation/gestures/h0;II)V", "targetIndex", "", "d", "(I)F", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "firstVisibleItemIndex", PhoneLaunchActivity.TAG, "firstVisibleItemScrollOffset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lastVisibleItemIndex", "getItemCount", "itemCount", "g", "visibleItemsAverageSize", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.pager.p$a */
    public static final class a implements InterfaceC2161g {

        /* renamed from: a */
        public final /* synthetic */ PagerState f11550a;

        public a(PagerState pagerState) {
            this.f11550a = pagerState;
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
        /* renamed from: a */
        public int mo7762a() {
            return this.f11550a.getFirstVisiblePage();
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
        /* renamed from: b */
        public void mo7763b(@NotNull InterfaceC1916h0 interfaceC1916h0, int i14, int i15) {
            this.f11550a.snapToItem$foundation_release(i14, i15 / this.f11550a.getPageSizeWithSpacing$foundation_release(), true);
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
        /* renamed from: c */
        public int mo7764c() {
            return ((InterfaceC2280e) CollectionsKt.m123304G0(this.f11550a.getLayoutInfo().mo8583j())).getIndex();
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
        /* renamed from: d */
        public float mo7765d(int targetIndex) {
            InterfaceC2280e interfaceC2280e;
            List<InterfaceC2280e> listMo8583j = this.f11550a.getLayoutInfo().mo8583j();
            int size = listMo8583j.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size) {
                    interfaceC2280e = null;
                    break;
                }
                interfaceC2280e = listMo8583j.get(i14);
                if (interfaceC2280e.getIndex() == targetIndex) {
                    break;
                }
                i14++;
            }
            return interfaceC2280e == null ? ((targetIndex - this.f11550a.getCurrentPage()) * m8588g()) - (this.f11550a.getCurrentPageOffsetFraction() * this.f11550a.getPageSizeWithSpacing$foundation_release()) : r3.getOffset();
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
        /* renamed from: e */
        public Object mo7766e(@NotNull Function2<? super InterfaceC1916h0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
            Object objM6972a = InterfaceC1928n0.m6972a(this.f11550a, null, function2, continuation, 1, null);
            return objM6972a == C23268a.m68194g() ? objM6972a : Unit.f159932a;
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
        /* renamed from: f */
        public int mo7767f() {
            return this.f11550a.getFirstVisiblePageOffset();
        }

        /* renamed from: g */
        public final int m8588g() {
            return this.f11550a.getPageSize$foundation_release() + this.f11550a.getPageSpacing$foundation_release();
        }

        @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
        public int getItemCount() {
            return this.f11550a.getPageCount();
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC2161g m8587a(@NotNull PagerState pagerState) {
        return new a(pagerState);
    }
}
