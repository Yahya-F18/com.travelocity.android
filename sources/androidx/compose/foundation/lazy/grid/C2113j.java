package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.AbstractC2173m;
import androidx.compose.foundation.lazy.layout.C2176n0;
import androidx.compose.runtime.C3049b;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LazyGridIntervalContent.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u0000 /2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0011B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJW\u0010\u0011\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004¢\u0006\u0002\b\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J°\u0001\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132#\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042\u001f\u0010\u000e\u001a\u001b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r\u0018\u00010\u0018¢\u0006\u0002\b\u00062#\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00042,\u0010\u0019\u001a(\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00060"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/j;", "Landroidx/compose/foundation/lazy/grid/c0;", "Landroidx/compose/foundation/lazy/layout/m;", "Landroidx/compose/foundation/lazy/grid/i;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", Element.JSON_PROPERTY_KEY, "Landroidx/compose/foundation/lazy/grid/q;", "Landroidx/compose/foundation/lazy/grid/c;", "span", "contentType", "Landroidx/compose/foundation/lazy/grid/o;", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "", "count", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlin/Function2;", "itemContent", "i", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/foundation/lazy/grid/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/grid/h0;", "s", "()Landroidx/compose/foundation/lazy/grid/h0;", "spanLayoutProvider", "Landroidx/compose/foundation/lazy/layout/n0;", "Landroidx/compose/foundation/lazy/layout/n0;", "r", "()Landroidx/compose/foundation/lazy/layout/n0;", "intervals", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "q", "()Z", "setHasCustomSpans$foundation_release", "(Z)V", "hasCustomSpans", "d", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.j */
/* loaded from: classes.dex */
public final class C2113j extends AbstractC2173m<C2111i> implements InterfaceC2100c0 {

    /* renamed from: e */
    public static final int f10582e = 8;

    /* renamed from: f */
    @NotNull
    public static final Function2<InterfaceC2121q, Integer, C2099c> f10583f = a.f10587d;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2110h0 spanLayoutProvider = new C2110h0(this);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2176n0<C2111i> intervals = new C2176n0<>();

    /* renamed from: c, reason: from kotlin metadata */
    public boolean hasCustomSpans;

    /* compiled from: LazyGridIntervalContent.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/q;", "", "it", "Landroidx/compose/foundation/lazy/grid/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/q;I)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.grid.j$a */
    public static final class a extends Lambda implements Function2<InterfaceC2121q, Integer, C2099c> {

        /* renamed from: d */
        public static final a f10587d = new a();

        public a() {
            super(2);
        }

        /* renamed from: a */
        public final long m7882a(@NotNull InterfaceC2121q interfaceC2121q, int i14) {
            return C2108g0.m7849a(1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C2099c invoke(InterfaceC2121q interfaceC2121q, Integer num) {
            return C2099c.m7817a(m7882a(interfaceC2121q, num.intValue()));
        }
    }

    /* compiled from: LazyGridIntervalContent.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.grid.j$c */
    public static final class c extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Object f10588d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj) {
            super(1);
            this.f10588d = obj;
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f10588d;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* compiled from: LazyGridIntervalContent.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/q;", "", "it", "Landroidx/compose/foundation/lazy/grid/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/q;I)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.grid.j$d */
    public static final class d extends Lambda implements Function2<InterfaceC2121q, Integer, C2099c> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC2121q, C2099c> f10589d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super InterfaceC2121q, C2099c> function1) {
            super(2);
            this.f10589d = function1;
        }

        /* renamed from: a */
        public final long m7883a(@NotNull InterfaceC2121q interfaceC2121q, int i14) {
            return this.f10589d.invoke(interfaceC2121q).getPackedValue();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C2099c invoke(InterfaceC2121q interfaceC2121q, Integer num) {
            return C2099c.m7817a(m7883a(interfaceC2121q, num.intValue()));
        }
    }

    /* compiled from: LazyGridIntervalContent.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.grid.j$e */
    public static final class e extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Object f10590d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj) {
            super(1);
            this.f10590d = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f10590d;
        }
    }

    /* compiled from: LazyGridIntervalContent.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/o;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/o;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.grid.j$f */
    public static final class f extends Lambda implements Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> f10591d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function3<? super InterfaceC2119o, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(4);
            this.f10591d = function3;
        }

        /* renamed from: a */
        public final void m7884a(@NotNull InterfaceC2119o interfaceC2119o, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 6) == 0) {
                i15 |= interfaceC3048a.mo12268t(interfaceC2119o) ? 4 : 2;
            }
            if ((i15 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-34608120, i15, -1, "androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.item.<anonymous> (LazyGridIntervalContent.kt:49)");
            }
            this.f10591d.invoke(interfaceC2119o, interfaceC3048a, Integer.valueOf(i15 & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m7884a(interfaceC2119o, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    public C2113j(@NotNull Function1<? super InterfaceC2100c0, Unit> function1) {
        function1.invoke(this);
    }

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2100c0
    /* renamed from: b */
    public void mo7826b(Object key, Function1<? super InterfaceC2121q, C2099c> span, Object contentType, @NotNull Function3<? super InterfaceC2119o, ? super InterfaceC3048a, ? super Integer, Unit> content) {
        mo7878n().m8154b(1, new C2111i(key != null ? new c(key) : null, span != null ? new d(span) : f10583f, new e(contentType), C76975c.m241306c(-34608120, true, new f(content))));
        if (span != null) {
            this.hasCustomSpans = true;
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2100c0
    /* renamed from: i */
    public void mo7827i(int count, Function1<? super Integer, ? extends Object> key, Function2<? super InterfaceC2121q, ? super Integer, C2099c> span, @NotNull Function1<? super Integer, ? extends Object> contentType, @NotNull Function4<? super InterfaceC2119o, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> itemContent) {
        mo7878n().m8154b(count, new C2111i(key, span == null ? f10583f : span, contentType, itemContent));
        if (span != null) {
            this.hasCustomSpans = true;
        }
    }

    /* renamed from: q, reason: from getter */
    public final boolean getHasCustomSpans() {
        return this.hasCustomSpans;
    }

    @Override // androidx.compose.foundation.lazy.layout.AbstractC2173m
    @NotNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C2176n0<C2111i> mo7878n() {
        return this.intervals;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final C2110h0 getSpanLayoutProvider() {
        return this.spanLayoutProvider;
    }
}
