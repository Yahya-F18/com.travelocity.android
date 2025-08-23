package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p396l2.C42753b;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p501p1.InterfaceC59273i0;

/* compiled from: Placeable.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b'\u0018\u00002\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0019\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH$ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0014ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0003R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R0\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0004@DX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R0\u0010+\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020'8\u0004@DX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#\"\u0004\b*\u0010%R*\u0010.\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00048\u0004@BX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b-\u0010#R\u0014\u00100\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0019R\u0014\u00102\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m122960d2 = {"Landroidx/compose/ui/layout/c1;", "Landroidx/compose/ui/layout/n0;", "<init>", "()V", "Ll2/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "z1", "(JFLkotlin/jvm/functions/Function1;)V", "Lg1/c;", "layer", "x1", "(JFLg1/c;)V", "v1", "", "<set-?>", "d", "I", "s1", "()I", OTUXParamsKeys.OT_UX_WIDTH, "e", "m1", OTUXParamsKeys.OT_UX_HEIGHT, "Ll2/r;", "value", PhoneLaunchActivity.TAG, "J", "n1", "()J", "D1", "(J)V", "measuredSize", "Ll2/b;", "g", "p1", "E1", "measurementConstraints", "h", "l1", "apparentToRealOffset", "o1", "measuredWidth", "p0", "measuredHeight", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.c1 */
/* loaded from: classes.dex */
public abstract class AbstractC3298c1 implements InterfaceC3330n0 {

    /* renamed from: d, reason: from kotlin metadata */
    public int width;

    /* renamed from: e, reason: from kotlin metadata */
    public int height;

    /* renamed from: f, reason: from kotlin metadata */
    public long measuredSize = C42770s.m134851a(0, 0);

    /* renamed from: g, reason: from kotlin metadata */
    public long measurementConstraints = C3301d1.f18804b;

    /* renamed from: h, reason: from kotlin metadata */
    public long apparentToRealOffset = C42765n.INSTANCE.m134818a();

    /* compiled from: Placeable.kt */
    @Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\f\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0011\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J&\u0010\u0014\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\rJA\u0010\u0019\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0017ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJF\u0010\u001b\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u001b\u0010\u001cJF\u0010\u001d\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u001d\u0010\u001cJA\u0010\u000f\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0017ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u001aJ.\u0010\u0010\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u0010\u0010 J.\u0010!\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b!\u0010 J&\u0010#\u001a\u00020\u00052\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020\u000e8$X¤\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8$X¤\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0016\u00103\u001a\u0004\u0018\u0001008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", "<init>", "()V", "Landroidx/compose/ui/layout/c1;", "", "g", "(Landroidx/compose/ui/layout/c1;)V", "Ll2/n;", "position", "", "zIndex", "n", "(Landroidx/compose/ui/layout/c1;JF)V", "", "x", "y", "l", "(Landroidx/compose/ui/layout/c1;IIF)V", "h", "j", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "r", "(Landroidx/compose/ui/layout/c1;JFLkotlin/jvm/functions/Function1;)V", "p", "(Landroidx/compose/ui/layout/c1;IIFLkotlin/jvm/functions/Function1;)V", Defaults.ABLY_VERSION_PARAM, "Lg1/c;", "layer", "(Landroidx/compose/ui/layout/c1;JLg1/c;F)V", "s", "block", "B", "(Lkotlin/jvm/functions/Function1;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "motionFrameOfReferencePlacement", PhoneLaunchActivity.TAG, "()I", "parentWidth", "Ll2/t;", "e", "()Ll2/t;", "parentLayoutDirection", "Landroidx/compose/ui/layout/w;", "d", "()Landroidx/compose/ui/layout/w;", "coordinates", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.layout.c1$a */
    public static abstract class a {

        /* renamed from: a, reason: from kotlin metadata */
        public boolean motionFrameOfReferencePlacement;

        /* renamed from: A */
        public static /* synthetic */ void m14000A(a aVar, AbstractC3298c1 abstractC3298c1, long j14, C28691c c28691c, float f14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i14 & 4) != 0) {
                f14 = 0.0f;
            }
            aVar.m14027y(abstractC3298c1, j14, c28691c, f14);
        }

        /* renamed from: i */
        public static /* synthetic */ void m14004i(a aVar, AbstractC3298c1 abstractC3298c1, int i14, int i15, float f14, int i16, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i16 & 4) != 0) {
                f14 = 0.0f;
            }
            aVar.m14018h(abstractC3298c1, i14, i15, f14);
        }

        /* renamed from: k */
        public static /* synthetic */ void m14005k(a aVar, AbstractC3298c1 abstractC3298c1, long j14, float f14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i14 & 2) != 0) {
                f14 = 0.0f;
            }
            aVar.m14019j(abstractC3298c1, j14, f14);
        }

        /* renamed from: m */
        public static /* synthetic */ void m14006m(a aVar, AbstractC3298c1 abstractC3298c1, int i14, int i15, float f14, int i16, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i16 & 4) != 0) {
                f14 = 0.0f;
            }
            aVar.m14020l(abstractC3298c1, i14, i15, f14);
        }

        /* renamed from: o */
        public static /* synthetic */ void m14007o(a aVar, AbstractC3298c1 abstractC3298c1, long j14, float f14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i14 & 2) != 0) {
                f14 = 0.0f;
            }
            aVar.m14021n(abstractC3298c1, j14, f14);
        }

        /* renamed from: q */
        public static /* synthetic */ void m14008q(a aVar, AbstractC3298c1 abstractC3298c1, int i14, int i15, float f14, Function1 function1, int i16, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i16 & 4) != 0) {
                f14 = 0.0f;
            }
            float f15 = f14;
            if ((i16 & 8) != 0) {
                function1 = C3301d1.f18803a;
            }
            aVar.m14022p(abstractC3298c1, i14, i15, f15, function1);
        }

        /* renamed from: t */
        public static /* synthetic */ void m14009t(a aVar, AbstractC3298c1 abstractC3298c1, long j14, float f14, Function1 function1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i14 & 2) != 0) {
                f14 = 0.0f;
            }
            float f15 = f14;
            if ((i14 & 4) != 0) {
                function1 = C3301d1.f18803a;
            }
            aVar.m14023r(abstractC3298c1, j14, f15, function1);
        }

        /* renamed from: u */
        public static /* synthetic */ void m14010u(a aVar, AbstractC3298c1 abstractC3298c1, long j14, C28691c c28691c, float f14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i14 & 4) != 0) {
                f14 = 0.0f;
            }
            aVar.m14024s(abstractC3298c1, j14, c28691c, f14);
        }

        /* renamed from: w */
        public static /* synthetic */ void m14011w(a aVar, AbstractC3298c1 abstractC3298c1, int i14, int i15, float f14, Function1 function1, int i16, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i16 & 4) != 0) {
                f14 = 0.0f;
            }
            float f15 = f14;
            if ((i16 & 8) != 0) {
                function1 = C3301d1.f18803a;
            }
            aVar.m14025v(abstractC3298c1, i14, i15, f15, function1);
        }

        /* renamed from: z */
        public static /* synthetic */ void m14012z(a aVar, AbstractC3298c1 abstractC3298c1, long j14, float f14, Function1 function1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i14 & 2) != 0) {
                f14 = 0.0f;
            }
            float f15 = f14;
            if ((i14 & 4) != 0) {
                function1 = C3301d1.f18803a;
            }
            aVar.m14026x(abstractC3298c1, j14, f15, function1);
        }

        /* renamed from: B */
        public final void m14013B(@NotNull Function1<? super a, Unit> block) {
            this.motionFrameOfReferencePlacement = true;
            block.invoke(this);
            this.motionFrameOfReferencePlacement = false;
        }

        /* renamed from: d */
        public InterfaceC3348w mo14014d() {
            return null;
        }

        @NotNull
        /* renamed from: e */
        public abstract EnumC42771t getParentLayoutDirection();

        /* renamed from: f */
        public abstract int getParentWidth();

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: g */
        public final void m14017g(AbstractC3298c1 abstractC3298c1) {
            if (abstractC3298c1 instanceof InterfaceC59273i0) {
                ((InterfaceC59273i0) abstractC3298c1).mo14476d1(this.motionFrameOfReferencePlacement);
            }
        }

        /* renamed from: h */
        public final void m14018h(@NotNull AbstractC3298c1 abstractC3298c1, int i14, int i15, float f14) {
            long jM134819a = C42766o.m134819a(i14, i15);
            m14017g(abstractC3298c1);
            abstractC3298c1.mo13999z1(C42765n.m134814n(jM134819a, abstractC3298c1.apparentToRealOffset), f14, null);
        }

        /* renamed from: j */
        public final void m14019j(@NotNull AbstractC3298c1 abstractC3298c1, long j14, float f14) {
            m14017g(abstractC3298c1);
            abstractC3298c1.mo13999z1(C42765n.m134814n(j14, abstractC3298c1.apparentToRealOffset), f14, null);
        }

        /* renamed from: l */
        public final void m14020l(@NotNull AbstractC3298c1 abstractC3298c1, int i14, int i15, float f14) {
            long jM134819a = C42766o.m134819a(i14, i15);
            if (getParentLayoutDirection() == EnumC42771t.Ltr || getParentWidth() == 0) {
                m14017g(abstractC3298c1);
                abstractC3298c1.mo13999z1(C42765n.m134814n(jM134819a, abstractC3298c1.apparentToRealOffset), f14, null);
            } else {
                long jM134819a2 = C42766o.m134819a((getParentWidth() - abstractC3298c1.getWidth()) - C42765n.m134810j(jM134819a), C42765n.m134811k(jM134819a));
                m14017g(abstractC3298c1);
                abstractC3298c1.mo13999z1(C42765n.m134814n(jM134819a2, abstractC3298c1.apparentToRealOffset), f14, null);
            }
        }

        /* renamed from: n */
        public final void m14021n(@NotNull AbstractC3298c1 abstractC3298c1, long j14, float f14) {
            if (getParentLayoutDirection() == EnumC42771t.Ltr || getParentWidth() == 0) {
                m14017g(abstractC3298c1);
                abstractC3298c1.mo13999z1(C42765n.m134814n(j14, abstractC3298c1.apparentToRealOffset), f14, null);
            } else {
                long jM134819a = C42766o.m134819a((getParentWidth() - abstractC3298c1.getWidth()) - C42765n.m134810j(j14), C42765n.m134811k(j14));
                m14017g(abstractC3298c1);
                abstractC3298c1.mo13999z1(C42765n.m134814n(jM134819a, abstractC3298c1.apparentToRealOffset), f14, null);
            }
        }

        /* renamed from: p */
        public final void m14022p(@NotNull AbstractC3298c1 abstractC3298c1, int i14, int i15, float f14, @NotNull Function1<? super InterfaceC3247z0, Unit> function1) {
            long jM134819a = C42766o.m134819a(i14, i15);
            if (getParentLayoutDirection() == EnumC42771t.Ltr || getParentWidth() == 0) {
                m14017g(abstractC3298c1);
                abstractC3298c1.mo13999z1(C42765n.m134814n(jM134819a, abstractC3298c1.apparentToRealOffset), f14, function1);
            } else {
                long jM134819a2 = C42766o.m134819a((getParentWidth() - abstractC3298c1.getWidth()) - C42765n.m134810j(jM134819a), C42765n.m134811k(jM134819a));
                m14017g(abstractC3298c1);
                abstractC3298c1.mo13999z1(C42765n.m134814n(jM134819a2, abstractC3298c1.apparentToRealOffset), f14, function1);
            }
        }

        /* renamed from: r */
        public final void m14023r(@NotNull AbstractC3298c1 abstractC3298c1, long j14, float f14, @NotNull Function1<? super InterfaceC3247z0, Unit> function1) {
            if (getParentLayoutDirection() == EnumC42771t.Ltr || getParentWidth() == 0) {
                m14017g(abstractC3298c1);
                abstractC3298c1.mo13999z1(C42765n.m134814n(j14, abstractC3298c1.apparentToRealOffset), f14, function1);
            } else {
                long jM134819a = C42766o.m134819a((getParentWidth() - abstractC3298c1.getWidth()) - C42765n.m134810j(j14), C42765n.m134811k(j14));
                m14017g(abstractC3298c1);
                abstractC3298c1.mo13999z1(C42765n.m134814n(jM134819a, abstractC3298c1.apparentToRealOffset), f14, function1);
            }
        }

        /* renamed from: s */
        public final void m14024s(@NotNull AbstractC3298c1 abstractC3298c1, long j14, @NotNull C28691c c28691c, float f14) {
            if (getParentLayoutDirection() == EnumC42771t.Ltr || getParentWidth() == 0) {
                m14017g(abstractC3298c1);
                abstractC3298c1.mo13998x1(C42765n.m134814n(j14, abstractC3298c1.apparentToRealOffset), f14, c28691c);
            } else {
                long jM134819a = C42766o.m134819a((getParentWidth() - abstractC3298c1.getWidth()) - C42765n.m134810j(j14), C42765n.m134811k(j14));
                m14017g(abstractC3298c1);
                abstractC3298c1.mo13998x1(C42765n.m134814n(jM134819a, abstractC3298c1.apparentToRealOffset), f14, c28691c);
            }
        }

        /* renamed from: v */
        public final void m14025v(@NotNull AbstractC3298c1 abstractC3298c1, int i14, int i15, float f14, @NotNull Function1<? super InterfaceC3247z0, Unit> function1) {
            long jM134819a = C42766o.m134819a(i14, i15);
            m14017g(abstractC3298c1);
            abstractC3298c1.mo13999z1(C42765n.m134814n(jM134819a, abstractC3298c1.apparentToRealOffset), f14, function1);
        }

        /* renamed from: x */
        public final void m14026x(@NotNull AbstractC3298c1 abstractC3298c1, long j14, float f14, @NotNull Function1<? super InterfaceC3247z0, Unit> function1) {
            m14017g(abstractC3298c1);
            abstractC3298c1.mo13999z1(C42765n.m134814n(j14, abstractC3298c1.apparentToRealOffset), f14, function1);
        }

        /* renamed from: y */
        public final void m14027y(@NotNull AbstractC3298c1 abstractC3298c1, long j14, @NotNull C28691c c28691c, float f14) {
            m14017g(abstractC3298c1);
            abstractC3298c1.mo13998x1(C42765n.m134814n(j14, abstractC3298c1.apparentToRealOffset), f14, c28691c);
        }
    }

    /* renamed from: D1 */
    public final void m13988D1(long j14) {
        if (C42769r.m134844e(this.measuredSize, j14)) {
            return;
        }
        this.measuredSize = j14;
        m13997v1();
    }

    /* renamed from: E1 */
    public final void m13989E1(long j14) {
        if (C42753b.m134721f(this.measurementConstraints, j14)) {
            return;
        }
        this.measurementConstraints = j14;
        m13997v1();
    }

    /* renamed from: l1, reason: from getter */
    public final long getApparentToRealOffset() {
        return this.apparentToRealOffset;
    }

    /* renamed from: m1, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* renamed from: n1, reason: from getter */
    public final long getMeasuredSize() {
        return this.measuredSize;
    }

    /* renamed from: o1 */
    public int mo13993o1() {
        return C42769r.m134846g(this.measuredSize);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3330n0
    /* renamed from: p0 */
    public int mo13994p0() {
        return C42769r.m134845f(this.measuredSize);
    }

    /* renamed from: p1, reason: from getter */
    public final long getMeasurementConstraints() {
        return this.measurementConstraints;
    }

    /* renamed from: s1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* renamed from: v1 */
    public final void m13997v1() {
        this.width = C41123b.m123979q(C42769r.m134846g(this.measuredSize), C42753b.m134729n(this.measurementConstraints), C42753b.m134727l(this.measurementConstraints));
        this.height = C41123b.m123979q(C42769r.m134845f(this.measuredSize), C42753b.m134728m(this.measurementConstraints), C42753b.m134726k(this.measurementConstraints));
        this.apparentToRealOffset = C42766o.m134819a((this.width - C42769r.m134846g(this.measuredSize)) / 2, (this.height - C42769r.m134845f(this.measuredSize)) / 2);
    }

    /* renamed from: x1 */
    public void mo13998x1(long position, float zIndex, @NotNull C28691c layer) {
        mo13999z1(position, zIndex, null);
    }

    /* renamed from: z1 */
    public abstract void mo13999z1(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock);
}
