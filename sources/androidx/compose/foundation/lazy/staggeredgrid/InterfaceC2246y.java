package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyStaggeredGridDsl.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001Jº\u0001\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022%\b\u0002\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042%\b\u0002\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042%\b\u0002\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042,\u0010\u0010\u001a(\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0001\u0001\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/y;", "", "", "count", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, Element.JSON_PROPERTY_KEY, "contentType", "Landroidx/compose/foundation/lazy/staggeredgrid/h0;", "span", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/staggeredgrid/m;", "", "Lkotlin/ExtensionFunctionType;", "itemContent", "g", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/foundation/lazy/staggeredgrid/h;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.y */
/* loaded from: classes.dex */
public interface InterfaceC2246y {

    /* compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.y$a */
    public static final class a extends Lambda implements Function1 {

        /* renamed from: d */
        public static final a f11278d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final Void m8422a(int i14) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m8422a(((Number) obj).intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    static /* synthetic */ void m8421l(InterfaceC2246y interfaceC2246y, int i14, Function1 function1, Function1 function12, Function1 function13, Function4 function4, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i15 & 2) != 0) {
            function1 = null;
        }
        if ((i15 & 4) != 0) {
            function12 = a.f11278d;
        }
        if ((i15 & 8) != 0) {
            function13 = null;
        }
        interfaceC2246y.mo8313g(i14, function1, function12, function13, function4);
    }

    /* renamed from: g */
    void mo8313g(int count, Function1<? super Integer, ? extends Object> key, @NotNull Function1<? super Integer, ? extends Object> contentType, Function1<? super Integer, C2229h0> span, @NotNull Function4<? super InterfaceC2234m, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> itemContent);
}
