package androidx.compose.foundation.layout;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlowLayoutOverflow.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0016B\u007f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012+\b\u0002\u0010\u000e\u001a%\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u0007\u0012+\b\u0002\u0010\u000f\u001a%\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR7\u0010\u000e\u001a%\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR7\u0010\u000f\u001a%\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e\u0082\u0001\u0001 ¨\u0006!"}, m122960d2 = {"Landroidx/compose/foundation/layout/e0;", "", "Landroidx/compose/foundation/layout/e0$a;", "type", "", "minLinesToShowCollapse", "minCrossAxisSizeToShowCollapse", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f0;", "Lkotlin/ParameterName;", "name", "state", "Lkotlin/Function0;", "", "seeMoreGetter", "collapseGetter", "<init>", "(Landroidx/compose/foundation/layout/e0$a;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "b", "()Landroidx/compose/foundation/layout/f0;", "", "list", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/f0;Ljava/util/List;)V", "Landroidx/compose/foundation/layout/e0$a;", "getType$foundation_layout_release", "()Landroidx/compose/foundation/layout/e0$a;", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lkotlin/jvm/functions/Function1;", "e", "Landroidx/compose/foundation/layout/j0;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC2001e0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final a type;

    /* renamed from: b, reason: from kotlin metadata */
    public final int minLinesToShowCollapse;

    /* renamed from: c, reason: from kotlin metadata */
    public final int minCrossAxisSizeToShowCollapse;

    /* renamed from: d, reason: from kotlin metadata */
    public final Function1<FlowLayoutOverflowState, Function2<InterfaceC3048a, Integer, Unit>> seeMoreGetter;

    /* renamed from: e, reason: from kotlin metadata */
    public final Function1<FlowLayoutOverflowState, Function2<InterfaceC3048a, Integer, Unit>> collapseGetter;

    /* compiled from: FlowLayoutOverflow.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/foundation/layout/e0$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.e0$a */
    public enum a {
        Visible,
        Clip,
        ExpandIndicator,
        ExpandOrCollapseIndicator
    }

    /* compiled from: FlowLayoutOverflow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.e0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10079a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.ExpandIndicator.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.ExpandOrCollapseIndicator.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10079a = iArr;
        }
    }

    public /* synthetic */ AbstractC2001e0(a aVar, int i14, int i15, Function1 function1, Function1 function12, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, i14, i15, function1, function12);
    }

    /* renamed from: a */
    public final void m7374a(@NotNull FlowLayoutOverflowState state, @NotNull List<Function2<InterfaceC3048a, Integer, Unit>> list) {
        Function1<FlowLayoutOverflowState, Function2<InterfaceC3048a, Integer, Unit>> function1 = this.seeMoreGetter;
        Function2<InterfaceC3048a, Integer, Unit> function2Invoke = function1 != null ? function1.invoke(state) : null;
        Function1<FlowLayoutOverflowState, Function2<InterfaceC3048a, Integer, Unit>> function12 = this.collapseGetter;
        Function2<InterfaceC3048a, Integer, Unit> function2Invoke2 = function12 != null ? function12.invoke(state) : null;
        int i14 = b.f10079a[this.type.ordinal()];
        if (i14 == 1) {
            if (function2Invoke != null) {
                list.add(function2Invoke);
            }
        } else {
            if (i14 != 2) {
                return;
            }
            if (function2Invoke != null) {
                list.add(function2Invoke);
            }
            if (function2Invoke2 != null) {
                list.add(function2Invoke2);
            }
        }
    }

    @NotNull
    /* renamed from: b */
    public final FlowLayoutOverflowState m7375b() {
        return new FlowLayoutOverflowState(this.type, this.minLinesToShowCollapse, this.minCrossAxisSizeToShowCollapse);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC2001e0(a aVar, int i14, int i15, Function1<? super FlowLayoutOverflowState, ? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> function1, Function1<? super FlowLayoutOverflowState, ? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> function12) {
        this.type = aVar;
        this.minLinesToShowCollapse = i14;
        this.minCrossAxisSizeToShowCollapse = i15;
        this.seeMoreGetter = function1;
        this.collapseGetter = function12;
    }
}
