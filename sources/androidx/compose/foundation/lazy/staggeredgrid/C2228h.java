package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.AbstractC2173m;
import androidx.compose.foundation.lazy.layout.C2176n0;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyStaggeredGridIntervalContent.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ´\u0001\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2#\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00042#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042#\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00042,\u0010\u0016\u001a(\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u00110\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00050\u0014¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/h;", "Landroidx/compose/foundation/lazy/staggeredgrid/y;", "Landroidx/compose/foundation/lazy/layout/m;", "Landroidx/compose/foundation/lazy/staggeredgrid/g;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "count", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "contentType", "Landroidx/compose/foundation/lazy/staggeredgrid/h0;", "span", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/staggeredgrid/m;", "itemContent", "g", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/foundation/lazy/layout/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/layout/n0;", "q", "()Landroidx/compose/foundation/lazy/layout/n0;", "intervals", "Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "b", "Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "r", "()Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "spanProvider", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.h */
/* loaded from: classes.dex */
public final class C2228h extends AbstractC2173m<C2226g> implements InterfaceC2246y {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2176n0<C2226g> intervals = new C2176n0<>();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2221d0 spanProvider = new C2221d0(mo7878n());

    public C2228h(@NotNull Function1<? super InterfaceC2246y, Unit> function1) {
        function1.invoke(this);
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2246y
    /* renamed from: g */
    public void mo8313g(int count, Function1<? super Integer, ? extends Object> key, @NotNull Function1<? super Integer, ? extends Object> contentType, Function1<? super Integer, C2229h0> span, @NotNull Function4<? super InterfaceC2234m, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> itemContent) {
        mo7878n().m8154b(count, new C2226g(key, contentType, span, itemContent));
    }

    @Override // androidx.compose.foundation.lazy.layout.AbstractC2173m
    @NotNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C2176n0<C2226g> mo7878n() {
        return this.intervals;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final C2221d0 getSpanProvider() {
        return this.spanProvider;
    }
}
