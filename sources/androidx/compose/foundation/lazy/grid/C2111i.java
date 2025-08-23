package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.AbstractC2173m;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyGridIntervalContent.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u008f\u0001\u0012#\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u001d\u0010\r\u001a\u0019\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f\u0012#\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u001d\u0010\u0011\u001a\u0019\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\t¢\u0006\u0002\b\f¢\u0006\u0004\b\u0012\u0010\u0013R7\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R.\u0010\r\u001a\u0019\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR7\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R.\u0010\u0011\u001a\u0019\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\t¢\u0006\u0002\b\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0014\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/i;", "Landroidx/compose/foundation/lazy/layout/m$a;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/grid/q;", "Landroidx/compose/foundation/lazy/grid/c;", "Lkotlin/ExtensionFunctionType;", "span", "type", "Landroidx/compose/foundation/lazy/grid/o;", "", "item", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "getKey", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getType", "d", "Lkotlin/jvm/functions/Function4;", "()Lkotlin/jvm/functions/Function4;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.grid.i */
/* loaded from: classes.dex */
public final class C2111i implements AbstractC2173m.a {

    /* renamed from: a, reason: from kotlin metadata */
    public final Function1<Integer, Object> key;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC2121q, Integer, C2099c> span;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Object> type;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> item;

    /* JADX WARN: Multi-variable type inference failed */
    public C2111i(Function1<? super Integer, ? extends Object> function1, @NotNull Function2<? super InterfaceC2121q, ? super Integer, C2099c> function2, @NotNull Function1<? super Integer, ? extends Object> function12, @NotNull Function4<? super InterfaceC2119o, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
        this.key = function1;
        this.span = function2;
        this.type = function12;
        this.item = function4;
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> m7872a() {
        return this.item;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC2121q, Integer, C2099c> m7873b() {
        return this.span;
    }

    @Override // androidx.compose.foundation.lazy.layout.AbstractC2173m.a
    public Function1<Integer, Object> getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.layout.AbstractC2173m.a
    @NotNull
    public Function1<Integer, Object> getType() {
        return this.type;
    }
}
