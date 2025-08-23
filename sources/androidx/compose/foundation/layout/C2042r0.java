package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Intrinsic.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/layout/t0;", "intrinsicSize", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/t0;)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.r0 */
/* loaded from: classes.dex */
public final class C2042r0 {

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r0$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC2048t0 f10243d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EnumC2048t0 enumC2048t0) {
            super(1);
            this.f10243d = enumC2048t0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d(OTUXParamsKeys.OT_UX_HEIGHT);
            c3523r1.getProperties().m15356c("intrinsicSize", this.f10243d);
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.r0$b */
    public static final class b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC2048t0 f10244d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EnumC2048t0 enumC2048t0) {
            super(1);
            this.f10244d = enumC2048t0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d(OTUXParamsKeys.OT_UX_WIDTH);
            c3523r1.getProperties().m15356c("intrinsicSize", this.f10244d);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m7555a(@NotNull Modifier modifier, @NotNull EnumC2048t0 enumC2048t0) {
        return modifier.then(new IntrinsicHeightElement(enumC2048t0, true, C3513p1.m15203b() ? new a(enumC2048t0) : C3513p1.m15202a()));
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m7556b(@NotNull Modifier modifier, @NotNull EnumC2048t0 enumC2048t0) {
        return modifier.then(new IntrinsicWidthElement(enumC2048t0, true, C3513p1.m15203b() ? new b(enumC2048t0) : C3513p1.m15202a()));
    }
}
