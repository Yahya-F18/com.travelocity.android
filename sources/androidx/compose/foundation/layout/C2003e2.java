package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: WindowInsetsSize.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/layout/y1;", "insets", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/y1;)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.e2 */
/* loaded from: classes.dex */
public final class C2003e2 {

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.e2$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2064y1 f10088d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC2064y1 interfaceC2064y1) {
            super(1);
            this.f10088d = interfaceC2064y1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("insetsBottomHeight");
            c3523r1.getProperties().m15356c("insets", this.f10088d);
        }
    }

    /* compiled from: WindowInsetsSize.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/layout/y1;", "Ll2/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/y1;Ll2/d;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.e2$b */
    public static final class b extends Lambda implements Function2<InterfaceC2064y1, InterfaceC42755d, Integer> {

        /* renamed from: d */
        public static final b f10089d = new b();

        public b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull InterfaceC2064y1 interfaceC2064y1, @NotNull InterfaceC42755d interfaceC42755d) {
            return Integer.valueOf(interfaceC2064y1.mo7242b(interfaceC42755d));
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.e2$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2064y1 f10090d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2064y1 interfaceC2064y1) {
            super(1);
            this.f10090d = interfaceC2064y1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("insetsTopHeight");
            c3523r1.getProperties().m15356c("insets", this.f10090d);
        }
    }

    /* compiled from: WindowInsetsSize.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/layout/y1;", "Ll2/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/y1;Ll2/d;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.e2$d */
    public static final class d extends Lambda implements Function2<InterfaceC2064y1, InterfaceC42755d, Integer> {

        /* renamed from: d */
        public static final d f10091d = new d();

        public d() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull InterfaceC2064y1 interfaceC2064y1, @NotNull InterfaceC42755d interfaceC42755d) {
            return Integer.valueOf(interfaceC2064y1.mo7244d(interfaceC42755d));
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m7386a(@NotNull Modifier modifier, @NotNull InterfaceC2064y1 interfaceC2064y1) {
        return modifier.then(new DerivedHeightModifier(interfaceC2064y1, C3513p1.m15203b() ? new a(interfaceC2064y1) : C3513p1.m15202a(), b.f10089d));
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m7387b(@NotNull Modifier modifier, @NotNull InterfaceC2064y1 interfaceC2064y1) {
        return modifier.then(new DerivedHeightModifier(interfaceC2064y1, C3513p1.m15203b() ? new c(interfaceC2064y1) : C3513p1.m15202a(), d.f10091d));
    }
}
