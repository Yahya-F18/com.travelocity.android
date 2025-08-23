package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.InterfaceC42755d;

/* compiled from: Offset.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a*\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a*\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ll2/h;", "x", "y", "d", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Function1;", "Ll2/d;", "Ll2/n;", "Lkotlin/ExtensionFunctionType;", "offset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.z0 */
/* loaded from: classes.dex */
public final class C2066z0 {

    /* compiled from: Offset.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.z0$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10340d;

        /* renamed from: e */
        public final /* synthetic */ float f10341e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, float f15) {
            super(1);
            this.f10340d = f14;
            this.f10341e = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("absoluteOffset");
            c3523r1.getProperties().m15356c("x", C42759h.m134760k(this.f10340d));
            c3523r1.getProperties().m15356c("y", C42759h.m134760k(this.f10341e));
        }
    }

    /* compiled from: Offset.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.z0$b */
    public static final class b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10342d;

        /* renamed from: e */
        public final /* synthetic */ float f10343e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, float f15) {
            super(1);
            this.f10342d = f14;
            this.f10343e = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("offset");
            c3523r1.getProperties().m15356c("x", C42759h.m134760k(this.f10342d));
            c3523r1.getProperties().m15356c("y", C42759h.m134760k(this.f10343e));
        }
    }

    /* compiled from: Offset.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.z0$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC42755d, C42765n> f10344d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super InterfaceC42755d, C42765n> function1) {
            super(1);
            this.f10344d = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("offset");
            c3523r1.getProperties().m15356c("offset", this.f10344d);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m7640a(@NotNull Modifier modifier, float f14, float f15) {
        return modifier.then(new OffsetModifierElement(f14, f15, false, new a(f14, f15), null));
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m7641b(Modifier modifier, float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.m134762p(0);
        }
        return m7640a(modifier, f14, f15);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m7642c(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC42755d, C42765n> function1) {
        return modifier.then(new OffsetPxModifier(function1, true, new c(function1)));
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m7643d(@NotNull Modifier modifier, float f14, float f15) {
        return modifier.then(new OffsetModifierElement(f14, f15, true, new b(f14, f15), null));
    }

    /* renamed from: e */
    public static /* synthetic */ Modifier m7644e(Modifier modifier, float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.m134762p(0);
        }
        return m7643d(modifier, f14, f15);
    }
}
