package androidx.compose.animation;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76885b2;
import kotlin.C76938p;
import kotlin.InterfaceC76972z1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p196e1.AbstractC23811c;
import p196e1.C23815g;

/* compiled from: ColorVectorConverter.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\";\u0010\n\u001a)\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"<\u0010\r\u001a)\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0000*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lkotlin/Function1;", "Le1/c;", "Lkotlin/ParameterName;", "name", "colorSpace", "Lv/z1;", "Landroidx/compose/ui/graphics/Color;", "Lv/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "ColorToVector", "Landroidx/compose/ui/graphics/Color$a;", "(Landroidx/compose/ui/graphics/Color$a;)Lkotlin/jvm/functions/Function1;", "VectorConverter", "animation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.m */
/* loaded from: classes.dex */
public final class C1825m {

    /* renamed from: a */
    @NotNull
    public static final Function1<AbstractC23811c, InterfaceC76972z1<Color, C76938p>> f8833a = a.f8834d;

    /* compiled from: ColorVectorConverter.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Le1/c;", "colorSpace", "Lv/z1;", "Landroidx/compose/ui/graphics/Color;", "Lv/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le1/c;)Lv/z1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.m$a */
    public static final class a extends Lambda implements Function1<AbstractC23811c, InterfaceC76972z1<Color, C76938p>> {

        /* renamed from: d */
        public static final a f8834d = new a();

        /* compiled from: ColorVectorConverter.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "color", "Lv/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lv/p;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.animation.m$a$a, reason: collision with other inner class name */
        public static final class C89069a extends Lambda implements Function1<Color, C76938p> {

            /* renamed from: d */
            public static final C89069a f8835d = new C89069a();

            public C89069a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final C76938p m6461a(long j14) {
                long jM13118l = Color.m13118l(j14, C23815g.f83478a.m70008t());
                return new C76938p(Color.m13123q(jM13118l), Color.m13127u(jM13118l), Color.m13126t(jM13118l), Color.m13124r(jM13118l));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C76938p invoke(Color color) {
                return m6461a(color.getValue());
            }
        }

        /* compiled from: ColorVectorConverter.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/p;", "vector", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/p;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.animation.m$a$b */
        public static final class b extends Lambda implements Function1<C76938p, Color> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC23811c f8836d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AbstractC23811c abstractC23811c) {
                super(1);
                this.f8836d = abstractC23811c;
            }

            /* renamed from: a */
            public final long m6462a(@NotNull C76938p c76938p) {
                float v24 = c76938p.getV2();
                if (v24 < 0.0f) {
                    v24 = 0.0f;
                }
                if (v24 > 1.0f) {
                    v24 = 1.0f;
                }
                float v34 = c76938p.getV3();
                if (v34 < -0.5f) {
                    v34 = -0.5f;
                }
                if (v34 > 0.5f) {
                    v34 = 0.5f;
                }
                float v44 = c76938p.getV4();
                float f14 = v44 >= -0.5f ? v44 : -0.5f;
                float f15 = f14 <= 0.5f ? f14 : 0.5f;
                float v14 = c76938p.getV1();
                float f16 = v14 >= 0.0f ? v14 : 0.0f;
                return Color.m13118l(ColorKt.Color(v24, v34, f15, f16 <= 1.0f ? f16 : 1.0f, C23815g.f83478a.m70008t()), this.f8836d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Color invoke(C76938p c76938p) {
                return Color.m13116j(m6462a(c76938p));
            }
        }

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC76972z1<Color, C76938p> invoke(@NotNull AbstractC23811c abstractC23811c) {
            return C76885b2.m240858a(C89069a.f8835d, new b(abstractC23811c));
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Function1<AbstractC23811c, InterfaceC76972z1<Color, C76938p>> m6459a(@NotNull Color.Companion companion) {
        return f8833a;
    }
}
