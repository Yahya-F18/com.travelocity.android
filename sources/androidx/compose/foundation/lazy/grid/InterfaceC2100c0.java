package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyGridDsl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J]\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u001b\b\u0002\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0002\b\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0002\b\u0006H&¢\u0006\u0004\b\f\u0010\rJÅ\u0001\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2%\b\u0002\u0010\u0002\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000320\b\u0002\u0010\u0007\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013¢\u0006\u0002\b\u00062%\b\u0002\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00032,\u0010\u0014\u001a(\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0002\b\u0006H&¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0001\u0001\u0017ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/c0;", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/q;", "Landroidx/compose/foundation/lazy/grid/c;", "Lkotlin/ExtensionFunctionType;", "span", "contentType", "Landroidx/compose/foundation/lazy/grid/o;", "", "content", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "", "count", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlin/Function2;", "itemContent", "i", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/foundation/lazy/grid/j;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.grid.c0 */
/* loaded from: classes.dex */
public interface InterfaceC2100c0 {

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.grid.c0$a */
    public static final class a extends Lambda implements Function1 {

        /* renamed from: d */
        public static final a f10523d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final Void m7828a(int i14) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m7828a(((Number) obj).intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    static /* synthetic */ void m7824c(InterfaceC2100c0 interfaceC2100c0, Object obj, Function1 function1, Object obj2, Function3 function3, int i14, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i14 & 1) != 0) {
            obj = null;
        }
        if ((i14 & 2) != 0) {
            function1 = null;
        }
        if ((i14 & 4) != 0) {
            obj2 = null;
        }
        interfaceC2100c0.mo7826b(obj, function1, obj2, function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    static /* synthetic */ void m7825h(InterfaceC2100c0 interfaceC2100c0, int i14, Function1 function1, Function2 function2, Function1 function12, Function4 function4, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i15 & 2) != 0) {
            function1 = null;
        }
        if ((i15 & 4) != 0) {
            function2 = null;
        }
        if ((i15 & 8) != 0) {
            function12 = a.f10523d;
        }
        interfaceC2100c0.mo7827i(i14, function1, function2, function12, function4);
    }

    /* renamed from: b */
    void mo7826b(Object key, Function1<? super InterfaceC2121q, C2099c> span, Object contentType, @NotNull Function3<? super InterfaceC2119o, ? super InterfaceC3048a, ? super Integer, Unit> content);

    /* renamed from: i */
    void mo7827i(int count, Function1<? super Integer, ? extends Object> key, Function2<? super InterfaceC2121q, ? super Integer, C2099c> span, @NotNull Function1<? super Integer, ? extends Object> contentType, @NotNull Function4<? super InterfaceC2119o, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> itemContent);
}
