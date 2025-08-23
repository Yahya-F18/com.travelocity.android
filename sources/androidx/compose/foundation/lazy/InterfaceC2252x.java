package androidx.compose.foundation.lazy;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyDsl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J@\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0093\u0001\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2%\b\u0002\u0010\u0002\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042%\b\u0002\u0010\u0003\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042,\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00060\u0010¢\u0006\u0002\b\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J@\u0010\u0014\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H'¢\u0006\u0004\b\u0014\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", Element.JSON_PROPERTY_KEY, "contentType", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/c;", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "", "count", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlin/Function2;", "itemContent", "j", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "k", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.x */
/* loaded from: classes.dex */
public interface InterfaceC2252x {

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.x$a */
    public static final class a extends Lambda implements Function1 {

        /* renamed from: d */
        public static final a f11290d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final Void m8448a(int i14) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m8448a(((Number) obj).intValue());
        }
    }

    /* renamed from: d */
    static /* synthetic */ void m8445d(InterfaceC2252x interfaceC2252x, Object obj, Object obj2, Function3 function3, int i14, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stickyHeader");
        }
        if ((i14 & 1) != 0) {
            obj = null;
        }
        if ((i14 & 2) != 0) {
            obj2 = null;
        }
        interfaceC2252x.mo7968k(obj, obj2, function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    static /* synthetic */ void m8446e(InterfaceC2252x interfaceC2252x, int i14, Function1 function1, Function1 function12, Function4 function4, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i15 & 2) != 0) {
            function1 = null;
        }
        if ((i15 & 4) != 0) {
            function12 = a.f11290d;
        }
        interfaceC2252x.mo7967j(i14, function1, function12, function4);
    }

    /* renamed from: f */
    static /* synthetic */ void m8447f(InterfaceC2252x interfaceC2252x, Object obj, Object obj2, Function3 function3, int i14, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i14 & 1) != 0) {
            obj = null;
        }
        if ((i14 & 2) != 0) {
            obj2 = null;
        }
        interfaceC2252x.mo7966a(obj, obj2, function3);
    }

    /* renamed from: a */
    default void mo7966a(Object key, Object contentType, @NotNull Function3<? super InterfaceC2082c, ? super InterfaceC3048a, ? super Integer, Unit> content) {
        throw new IllegalStateException("The method is not implemented");
    }

    /* renamed from: j */
    default void mo7967j(int count, Function1<? super Integer, ? extends Object> key, @NotNull Function1<? super Integer, ? extends Object> contentType, @NotNull Function4<? super InterfaceC2082c, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> itemContent) {
        throw new IllegalStateException("The method is not implemented");
    }

    /* renamed from: k */
    void mo7968k(Object key, Object contentType, @NotNull Function3<? super InterfaceC2082c, ? super InterfaceC3048a, ? super Integer, Unit> content);
}
