package androidx.compose.foundation.lazy.grid;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42769r;

/* compiled from: LazyGridAnimateScrollScope.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0016\u001a\u00020\n2'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011¢\u0006\u0002\b\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u0014\u0010!\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u0014\u0010%\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001e¨\u0006&"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/e;", "Landroidx/compose/foundation/lazy/layout/g;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)V", "Landroidx/compose/foundation/gestures/h0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "scrollOffset", "", "b", "(Landroidx/compose/foundation/gestures/h0;II)V", "targetIndex", "", "d", "(I)F", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/lazy/grid/s;", "layoutInfo", "g", "(Landroidx/compose/foundation/lazy/grid/s;)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "()I", "firstVisibleItemIndex", PhoneLaunchActivity.TAG, "firstVisibleItemScrollOffset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lastVisibleItemIndex", "getItemCount", "itemCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.e */
/* loaded from: classes.dex */
public final class C2103e implements InterfaceC2161g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyGridState state;

    /* compiled from: LazyGridAnimateScrollScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.grid.e$a */
    public static final class a extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public final /* synthetic */ boolean f10534d;

        /* renamed from: e */
        public final /* synthetic */ List<InterfaceC2115k> f10535e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, List<? extends InterfaceC2115k> list) {
            super(1);
            this.f10534d = z14;
            this.f10535e = list;
        }

        @NotNull
        /* renamed from: a */
        public final Integer m7841a(int i14) {
            boolean z14 = this.f10534d;
            InterfaceC2115k interfaceC2115k = this.f10535e.get(i14);
            return Integer.valueOf(z14 ? interfaceC2115k.getRow() : interfaceC2115k.getCom.expedia.bookings.androidcommon.mojo.LayoutFlexConstants.DIR_VERTICAL java.lang.String());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m7841a(num.intValue());
        }
    }

    public C2103e(@NotNull LazyGridState lazyGridState) {
        this.state = lazyGridState;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: a */
    public int mo7762a() {
        return this.state.m7788l();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: b */
    public void mo7763b(@NotNull InterfaceC1916h0 interfaceC1916h0, int i14, int i15) {
        this.state.m7781G(i14, i15, true);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: c */
    public int mo7764c() {
        InterfaceC2115k interfaceC2115k = (InterfaceC2115k) CollectionsKt.m123306I0(this.state.m7792p().mo7916h());
        if (interfaceC2115k != null) {
            return interfaceC2115k.getIndex();
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    /* renamed from: d */
    public float mo7765d(int targetIndex) {
        InterfaceC2115k interfaceC2115k;
        InterfaceC2123s interfaceC2123sM7792p = this.state.m7792p();
        if (interfaceC2123sM7792p.mo7916h().isEmpty()) {
            return 0.0f;
        }
        List<InterfaceC2115k> listMo7916h = interfaceC2123sM7792p.mo7916h();
        int size = listMo7916h.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                interfaceC2115k = null;
                break;
            }
            interfaceC2115k = listMo7916h.get(i14);
            if (interfaceC2115k.getIndex() == targetIndex) {
                break;
            }
            i14++;
        }
        if (interfaceC2115k != null) {
            return interfaceC2123sM7792p.getCom.expediagroup.ui.platform.mojo.protocol.model.ListElement.JSON_PROPERTY_ORIENTATION java.lang.String() == EnumC1906c0.Vertical ? C42765n.m134811k(r5.getOffset()) : C42765n.m134810j(r5.getOffset());
        }
        int iM7802z = this.state.m7802z();
        return (m7840g(interfaceC2123sM7792p) * (((targetIndex - mo7762a()) + ((iM7802z - 1) * (targetIndex < mo7762a() ? -1 : 1))) / iM7802z)) - mo7767f();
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
        return this.state.m7789m();
    }

    /* renamed from: g */
    public final int m7840g(InterfaceC2123s layoutInfo) {
        boolean z14 = layoutInfo.getCom.expediagroup.ui.platform.mojo.protocol.model.ListElement.JSON_PROPERTY_ORIENTATION java.lang.String() == EnumC1906c0.Vertical;
        List<InterfaceC2115k> listMo7916h = layoutInfo.mo7916h();
        a aVar = new a(z14, listMo7916h);
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < listMo7916h.size()) {
            int iIntValue = aVar.invoke(Integer.valueOf(i14)).intValue();
            if (iIntValue == -1) {
                i14++;
            } else {
                int iMax = 0;
                while (i14 < listMo7916h.size() && aVar.invoke(Integer.valueOf(i14)).intValue() == iIntValue) {
                    iMax = Math.max(iMax, z14 ? C42769r.m134845f(listMo7916h.get(i14).getSize()) : C42769r.m134846g(listMo7916h.get(i14).getSize()));
                    i14++;
                }
                i15 += iMax;
                i16++;
            }
        }
        return (i15 / i16) + layoutInfo.getMainAxisItemSpacing();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2161g
    public int getItemCount() {
        return this.state.m7792p().getTotalItemsCount();
    }
}
