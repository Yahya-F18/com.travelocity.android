package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Background.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a(\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/f2;", "shape", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/f2;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/b0;", "brush", "", "alpha", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/b0;Landroidx/compose/ui/graphics/f2;F)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.e */
/* loaded from: classes.dex */
public final class C1882e {

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.e$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f9173d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3154b0 f9174e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3172f2 f9175f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, AbstractC3154b0 abstractC3154b0, InterfaceC3172f2 interfaceC3172f2) {
            super(1);
            this.f9173d = f14;
            this.f9174e = abstractC3154b0;
            this.f9175f = interfaceC3172f2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("background");
            c3523r1.getProperties().m15356c("alpha", Float.valueOf(this.f9173d));
            c3523r1.getProperties().m15356c("brush", this.f9174e);
            c3523r1.getProperties().m15356c("shape", this.f9175f);
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.e$b */
    public static final class b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f9176d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3172f2 f9177e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j14, InterfaceC3172f2 interfaceC3172f2) {
            super(1);
            this.f9176d = j14;
            this.f9177e = interfaceC3172f2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("background");
            c3523r1.m15215e(Color.m13116j(this.f9176d));
            c3523r1.getProperties().m15356c("color", Color.m13116j(this.f9176d));
            c3523r1.getProperties().m15356c("shape", this.f9177e);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m6775a(@NotNull Modifier modifier, @NotNull AbstractC3154b0 abstractC3154b0, @NotNull InterfaceC3172f2 interfaceC3172f2, float f14) {
        return modifier.then(new BackgroundElement(0L, abstractC3154b0, f14, interfaceC3172f2, C3513p1.m15203b() ? new a(f14, abstractC3154b0, interfaceC3172f2) : C3513p1.m15202a(), 1, null));
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m6776b(Modifier modifier, AbstractC3154b0 abstractC3154b0, InterfaceC3172f2 interfaceC3172f2, float f14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC3172f2 = C3220s1.m13574a();
        }
        if ((i14 & 4) != 0) {
            f14 = 1.0f;
        }
        return m6775a(modifier, abstractC3154b0, interfaceC3172f2, f14);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m6777c(@NotNull Modifier modifier, long j14, @NotNull InterfaceC3172f2 interfaceC3172f2) {
        return modifier.then(new BackgroundElement(j14, null, 1.0f, interfaceC3172f2, C3513p1.m15203b() ? new b(j14, interfaceC3172f2) : C3513p1.m15202a(), 2, null));
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m6778d(Modifier modifier, long j14, InterfaceC3172f2 interfaceC3172f2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC3172f2 = C3220s1.m13574a();
        }
        return m6777c(modifier, j14, interfaceC3172f2);
    }
}
