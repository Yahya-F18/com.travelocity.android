package androidx.compose.animation;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76888c1;
import kotlin.C76960v1;
import kotlin.C76963w1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC53492s1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42769r;
import p396l2.C42770s;

/* compiled from: AnimatedVisibility.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001aX\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\\\u0010\u0012\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\\\u0010\u0015\u001a\u00020\f*\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a^\u0010\u0019\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001ah\u0010\u001e\u001a\u00020\f\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u008e\u0001\u0010%\u001a\u00020\f\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00000 2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b%\u0010&\u001a;\u0010(\u001a\u00020!\"\u0004\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010'\u001a\u00028\u0000H\u0003¢\u0006\u0004\b(\u0010)\"\u001e\u0010,\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020!0\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/²\u0006$\u0010-\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00000 \"\u0004\b\u0000\u0010\u001b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010.\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u001b8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "visible", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/animation/u;", "enter", "Landroidx/compose/animation/w;", "exit", "", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function1;", "Landroidx/compose/animation/g;", "", "Lkotlin/ExtensionFunctionType;", "content", "g", "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/o1;", "e", "(Landroidx/compose/foundation/layout/o1;ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "d", "(Landroidx/compose/foundation/layout/q;ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lv/c1;", "visibleState", PhoneLaunchActivity.TAG, "(Lv/c1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "T", "Lv/v1;", "transition", "h", "(Lv/v1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function2;", "Landroidx/compose/animation/p;", "shouldDisposeBlock", "Landroidx/compose/animation/d0;", "onLookaheadMeasured", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/d0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "targetState", "l", "(Lv/v1;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/a;I)Landroidx/compose/animation/p;", "k", "(Lv/v1;)Z", "exitFinished", "shouldDisposeBlockUpdated", "shouldDisposeAfterExit", "animation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.f */
/* loaded from: classes.dex */
public final class C1811f {

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"T", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.f$a */
    public static final class a extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

        /* compiled from: AnimatedVisibility.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.f$a$a, reason: collision with other inner class name */
        public static final class C89068a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3298c1 f8721d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89068a(AbstractC3298c1 abstractC3298c1) {
                super(1);
                this.f8721d = abstractC3298c1;
            }

            /* renamed from: a */
            public final void m6374a(@NotNull AbstractC3298c1.a aVar) {
                AbstractC3298c1.a.m14004i(aVar, this.f8721d, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m6374a(aVar);
                return Unit.f159932a;
            }
        }

        public a(InterfaceC1808d0 interfaceC1808d0) {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 m6373a(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
            if (!interfaceC3327m0.mo8220N0()) {
                return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new C89068a(abstractC3298c1Mo14089Y0), 4, null);
            }
            C42770s.m134851a(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            throw null;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
            return m6373a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.f$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<T> f8722d;

        /* renamed from: e */
        public final /* synthetic */ Function1<T, Boolean> f8723e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f8724f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC1840u f8725g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC1844w f8726h;

        /* renamed from: i */
        public final /* synthetic */ Function2<EnumC1831p, EnumC1831p, Boolean> f8727i;

        /* renamed from: j */
        public final /* synthetic */ Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> f8728j;

        /* renamed from: k */
        public final /* synthetic */ int f8729k;

        /* renamed from: l */
        public final /* synthetic */ int f8730l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C76960v1<T> c76960v1, Function1<? super T, Boolean> function1, Modifier modifier, AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w, Function2<? super EnumC1831p, ? super EnumC1831p, Boolean> function2, InterfaceC1808d0 interfaceC1808d0, Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f8722d = c76960v1;
            this.f8723e = function1;
            this.f8724f = modifier;
            this.f8725g = abstractC1840u;
            this.f8726h = abstractC1844w;
            this.f8727i = function2;
            this.f8728j = function3;
            this.f8729k = i14;
            this.f8730l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1811f.m6361a(this.f8722d, this.f8723e, this.f8724f, this.f8725g, this.f8726h, this.f8727i, null, this.f8728j, interfaceC3048a, C53512x1.m167679a(this.f8729k | 1), this.f8730l);
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Ln0/s1;", "", "", "<anonymous>", "(Ln0/s1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1", m123675f = "AnimatedVisibility.kt", m123676l = {756}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.animation.f$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC53492s1<Boolean>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f8731d;

        /* renamed from: e */
        public /* synthetic */ Object f8732e;

        /* renamed from: f */
        public final /* synthetic */ C76960v1<EnumC1831p> f8733f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Function2<EnumC1831p, EnumC1831p, Boolean>> f8734g;

        /* compiled from: AnimatedVisibility.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"<anonymous>", "", "T", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.animation.f$c$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C76960v1<EnumC1831p> f8735d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C76960v1<EnumC1831p> c76960v1) {
                super(0);
                this.f8735d = c76960v1;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(C1811f.m6371k(this.f8735d));
            }
        }

        /* compiled from: AnimatedVisibility.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.f$c$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53492s1<Boolean> f8736d;

            /* renamed from: e */
            public final /* synthetic */ C76960v1<EnumC1831p> f8737e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53426d3<Function2<EnumC1831p, EnumC1831p, Boolean>> f8738f;

            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC53492s1<Boolean> interfaceC53492s1, C76960v1<EnumC1831p> c76960v1, InterfaceC53426d3<? extends Function2<? super EnumC1831p, ? super EnumC1831p, Boolean>> interfaceC53426d3) {
                this.f8736d = interfaceC53492s1;
                this.f8737e = c76960v1;
                this.f8738f = interfaceC53426d3;
            }

            /* renamed from: a */
            public final Object m6375a(boolean z14, @NotNull Continuation<? super Unit> continuation) {
                this.f8736d.setValue(Boxing.m123669a(z14 ? ((Boolean) C1811f.m6362b(this.f8738f).invoke(this.f8737e.m241198h(), this.f8737e.m241205o())).booleanValue() : false));
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m6375a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C76960v1<EnumC1831p> c76960v1, InterfaceC53426d3<? extends Function2<? super EnumC1831p, ? super EnumC1831p, Boolean>> interfaceC53426d3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f8733f = c76960v1;
            this.f8734g = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f8733f, this.f8734g, continuation);
            cVar.f8732e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f8731d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC53492s1 interfaceC53492s1 = (InterfaceC53492s1) this.f8732e;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new a(this.f8733f));
                b bVar = new b(interfaceC53492s1, this.f8733f, this.f8734g);
                this.f8731d = 1;
                if (interfaceC5604iM167632s.collect(bVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC53492s1<Boolean> interfaceC53492s1, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC53492s1, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.f$d */
    public static final class d extends Lambda implements Function1<Boolean, Boolean> {

        /* renamed from: d */
        public static final d f8739d = new d();

        public d() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m6376a(boolean z14) {
            return Boolean.valueOf(z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return m6376a(bool.booleanValue());
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.f$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f8740d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f8741e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC1840u f8742f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC1844w f8743g;

        /* renamed from: h */
        public final /* synthetic */ String f8744h;

        /* renamed from: i */
        public final /* synthetic */ Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> f8745i;

        /* renamed from: j */
        public final /* synthetic */ int f8746j;

        /* renamed from: k */
        public final /* synthetic */ int f8747k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(boolean z14, Modifier modifier, AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w, String str, Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f8740d = z14;
            this.f8741e = modifier;
            this.f8742f = abstractC1840u;
            this.f8743g = abstractC1844w;
            this.f8744h = str;
            this.f8745i = function3;
            this.f8746j = i14;
            this.f8747k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1811f.m6367g(this.f8740d, this.f8741e, this.f8742f, this.f8743g, this.f8744h, this.f8745i, interfaceC3048a, C53512x1.m167679a(this.f8746j | 1), this.f8747k);
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.f$f */
    public static final class f extends Lambda implements Function1<Boolean, Boolean> {

        /* renamed from: d */
        public static final f f8748d = new f();

        public f() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m6377a(boolean z14) {
            return Boolean.valueOf(z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return m6377a(bool.booleanValue());
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.f$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2035o1 f8749d;

        /* renamed from: e */
        public final /* synthetic */ boolean f8750e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f8751f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC1840u f8752g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC1844w f8753h;

        /* renamed from: i */
        public final /* synthetic */ String f8754i;

        /* renamed from: j */
        public final /* synthetic */ Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> f8755j;

        /* renamed from: k */
        public final /* synthetic */ int f8756k;

        /* renamed from: l */
        public final /* synthetic */ int f8757l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC2035o1 interfaceC2035o1, boolean z14, Modifier modifier, AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w, String str, Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f8749d = interfaceC2035o1;
            this.f8750e = z14;
            this.f8751f = modifier;
            this.f8752g = abstractC1840u;
            this.f8753h = abstractC1844w;
            this.f8754i = str;
            this.f8755j = function3;
            this.f8756k = i14;
            this.f8757l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1811f.m6365e(this.f8749d, this.f8750e, this.f8751f, this.f8752g, this.f8753h, this.f8754i, this.f8755j, interfaceC3048a, C53512x1.m167679a(this.f8756k | 1), this.f8757l);
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.f$h */
    public static final class h extends Lambda implements Function1<Boolean, Boolean> {

        /* renamed from: d */
        public static final h f8758d = new h();

        public h() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m6378a(boolean z14) {
            return Boolean.valueOf(z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return m6378a(bool.booleanValue());
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.f$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2039q f8759d;

        /* renamed from: e */
        public final /* synthetic */ boolean f8760e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f8761f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC1840u f8762g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC1844w f8763h;

        /* renamed from: i */
        public final /* synthetic */ String f8764i;

        /* renamed from: j */
        public final /* synthetic */ Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> f8765j;

        /* renamed from: k */
        public final /* synthetic */ int f8766k;

        /* renamed from: l */
        public final /* synthetic */ int f8767l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(InterfaceC2039q interfaceC2039q, boolean z14, Modifier modifier, AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w, String str, Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f8759d = interfaceC2039q;
            this.f8760e = z14;
            this.f8761f = modifier;
            this.f8762g = abstractC1840u;
            this.f8763h = abstractC1844w;
            this.f8764i = str;
            this.f8765j = function3;
            this.f8766k = i14;
            this.f8767l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1811f.m6364d(this.f8759d, this.f8760e, this.f8761f, this.f8762g, this.f8763h, this.f8764i, this.f8765j, interfaceC3048a, C53512x1.m167679a(this.f8766k | 1), this.f8767l);
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.f$j */
    public static final class j extends Lambda implements Function1<Boolean, Boolean> {

        /* renamed from: d */
        public static final j f8768d = new j();

        public j() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m6379a(boolean z14) {
            return Boolean.valueOf(z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return m6379a(bool.booleanValue());
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.f$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76888c1<Boolean> f8769d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f8770e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC1840u f8771f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC1844w f8772g;

        /* renamed from: h */
        public final /* synthetic */ String f8773h;

        /* renamed from: i */
        public final /* synthetic */ Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> f8774i;

        /* renamed from: j */
        public final /* synthetic */ int f8775j;

        /* renamed from: k */
        public final /* synthetic */ int f8776k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(C76888c1<Boolean> c76888c1, Modifier modifier, AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w, String str, Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f8769d = c76888c1;
            this.f8770e = modifier;
            this.f8771f = abstractC1840u;
            this.f8772g = abstractC1844w;
            this.f8773h = str;
            this.f8774i = function3;
            this.f8775j = i14;
            this.f8776k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1811f.m6366f(this.f8769d, this.f8770e, this.f8771f, this.f8772g, this.f8773h, this.f8774i, interfaceC3048a, C53512x1.m167679a(this.f8775j | 1), this.f8776k);
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"T", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.animation.f$l */
    public static final class l extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

        /* renamed from: d */
        public final /* synthetic */ Function1<T, Boolean> f8777d;

        /* renamed from: e */
        public final /* synthetic */ C76960v1<T> f8778e;

        /* compiled from: AnimatedVisibility.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.f$l$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3298c1 f8779d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC3298c1 abstractC3298c1) {
                super(1);
                this.f8779d = abstractC3298c1;
            }

            /* renamed from: a */
            public final void m6381a(@NotNull AbstractC3298c1.a aVar) {
                AbstractC3298c1.a.m14004i(aVar, this.f8779d, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m6381a(aVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(Function1<? super T, Boolean> function1, C76960v1<T> c76960v1) {
            super(3);
            this.f8777d = function1;
            this.f8778e = c76960v1;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 m6380a(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
            long jM134851a = (!interfaceC3327m0.mo8220N0() || this.f8777d.invoke(this.f8778e.m241205o()).booleanValue()) ? C42770s.m134851a(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) : C42769r.INSTANCE.m134850a();
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42769r.m134846g(jM134851a), C42769r.m134845f(jM134851a), null, new a(abstractC3298c1Mo14089Y0), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
            return m6380a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/animation/p;", "current", "target", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/p;Landroidx/compose/animation/p;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.f$m */
    public static final class m extends Lambda implements Function2<EnumC1831p, EnumC1831p, Boolean> {

        /* renamed from: d */
        public static final m f8780d = new m();

        public m() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull EnumC1831p enumC1831p, @NotNull EnumC1831p enumC1831p2) {
            return Boolean.valueOf(enumC1831p == enumC1831p2 && enumC1831p2 == EnumC1831p.PostExit);
        }
    }

    /* compiled from: AnimatedVisibility.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.f$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<T> f8781d;

        /* renamed from: e */
        public final /* synthetic */ Function1<T, Boolean> f8782e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f8783f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC1840u f8784g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC1844w f8785h;

        /* renamed from: i */
        public final /* synthetic */ Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> f8786i;

        /* renamed from: j */
        public final /* synthetic */ int f8787j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(C76960v1<T> c76960v1, Function1<? super T, Boolean> function1, Modifier modifier, AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w, Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14) {
            super(2);
            this.f8781d = c76960v1;
            this.f8782e = function1;
            this.f8783f = modifier;
            this.f8784g = abstractC1840u;
            this.f8785h = abstractC1844w;
            this.f8786i = function3;
            this.f8787j = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1811f.m6368h(this.f8781d, this.f8782e, this.f8783f, this.f8784g, this.f8785h, this.f8786i, interfaceC3048a, C53512x1.m167679a(this.f8787j | 1));
        }
    }

    /* renamed from: a */
    public static final <T> void m6361a(@NotNull C76960v1<T> c76960v1, @NotNull Function1<? super T, Boolean> function1, @NotNull Modifier modifier, @NotNull AbstractC1840u abstractC1840u, @NotNull AbstractC1844w abstractC1844w, @NotNull Function2<? super EnumC1831p, ? super EnumC1831p, Boolean> function2, InterfaceC1808d0 interfaceC1808d0, @NotNull Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        AbstractC1840u abstractC1840u2;
        AbstractC1844w abstractC1844w2;
        InterfaceC1808d0 interfaceC1808d02;
        int i17;
        EnumC1831p enumC1831p;
        InterfaceC1808d0 interfaceC1808d03;
        InterfaceC3048a interfaceC3048a2;
        Modifier modifierM14041a;
        InterfaceC1808d0 interfaceC1808d04 = interfaceC1808d0;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-891967166);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(c76960v1) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
            abstractC1840u2 = abstractC1840u;
        } else {
            abstractC1840u2 = abstractC1840u;
            if ((i14 & 3072) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(abstractC1840u2) ? 2048 : 1024;
            }
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
            abstractC1844w2 = abstractC1844w;
        } else {
            abstractC1844w2 = abstractC1844w;
            if ((i14 & 24576) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(abstractC1844w2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 131072 : 65536;
        }
        int i18 = i15 & 64;
        int i19 = 1572864;
        if (i18 != 0) {
            i16 |= i19;
        } else if ((i14 & 1572864) == 0) {
            i19 = (i14 & 2097152) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC1808d04) : interfaceC3048aMo12172C.mo12203Q(interfaceC1808d04) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
            i16 |= i19;
        }
        if ((i15 & 128) != 0) {
            i16 |= 12582912;
        } else if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 8388608 : 4194304;
        }
        int i24 = i16;
        if ((4793491 & i24) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC1808d03 = interfaceC1808d04;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i18 != 0) {
                interfaceC1808d04 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-891967166, i24, -1, "androidx.compose.animation.AnimatedEnterExitImpl (AnimatedVisibility.kt:737)");
            }
            if (function1.invoke(c76960v1.m241205o()).booleanValue() || function1.invoke(c76960v1.m241198h()).booleanValue() || c76960v1.m241210t() || c76960v1.m241199i()) {
                interfaceC3048aMo12172C.mo12271u(1787977937);
                int i25 = i24 & 14;
                int i26 = i25 | 48;
                int i27 = i26 & 14;
                boolean z14 = ((i27 ^ 6) > 4 && interfaceC3048aMo12172C.mo12268t(c76960v1)) || (i26 & 6) == 4;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = c76960v1.m241198h();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                if (c76960v1.m241210t()) {
                    objMo12199O = c76960v1.m241198h();
                }
                interfaceC3048aMo12172C.mo12271u(-466616829);
                if (C3049b.m12463J()) {
                    interfaceC1808d02 = interfaceC1808d04;
                    i17 = i25;
                    C3049b.m12472S(-466616829, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:742)");
                } else {
                    interfaceC1808d02 = interfaceC1808d04;
                    i17 = i25;
                }
                int i28 = i24 & WebSocketProtocol.PAYLOAD_SHORT;
                EnumC1831p enumC1831pM6372l = m6372l(c76960v1, function1, objMo12199O, interfaceC3048aMo12172C, i28);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048aMo12172C.mo12262r();
                T tM241205o = c76960v1.m241205o();
                interfaceC3048aMo12172C.mo12271u(-466616829);
                if (C3049b.m12463J()) {
                    enumC1831p = enumC1831pM6372l;
                    C3049b.m12472S(-466616829, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:742)");
                } else {
                    enumC1831p = enumC1831pM6372l;
                }
                EnumC1831p enumC1831pM6372l2 = m6372l(c76960v1, function1, tM241205o, interfaceC3048aMo12172C, i28);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048aMo12172C.mo12262r();
                int i29 = i27 | 3072;
                interfaceC1808d03 = interfaceC1808d02;
                int i34 = i17;
                C76960v1 c76960v1M241257b = C76963w1.m241257b(c76960v1, enumC1831p, enumC1831pM6372l2, "EnterExitTransition", interfaceC3048aMo12172C, i29);
                InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function2, interfaceC3048aMo12172C, (i24 >> 15) & 14);
                Boolean boolInvoke = function2.invoke(c76960v1M241257b.m241198h(), c76960v1M241257b.m241205o());
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c76960v1M241257b) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167631r);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new c(c76960v1M241257b, interfaceC53426d3M167631r, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                InterfaceC53426d3 interfaceC53426d3M167628o = C53493s2.m167628o(boolInvoke, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
                if (m6371k(c76960v1M241257b) && m6363c(interfaceC53426d3M167628o)) {
                    interfaceC3048aMo12172C.mo12271u(1790256282);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048aMo12172C.mo12271u(1788869559);
                    boolean z15 = i34 == 4;
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new C1815h(c76960v1M241257b);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    C1815h c1815h = (C1815h) objMo12199O3;
                    int i35 = i24 >> 6;
                    Modifier modifierM6514g = C1836s.m6514g(c76960v1M241257b, abstractC1840u2, abstractC1844w2, null, "Built-in", interfaceC3048aMo12172C, (i35 & 896) | (i35 & 112) | 24576, 4);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    if (interfaceC1808d03 != null) {
                        interfaceC3048a2.mo12271u(1789227361);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        boolean z16 = (3670016 & i24) == 1048576 || ((i24 & 2097152) != 0 && interfaceC3048a2.mo12203Q(interfaceC1808d03));
                        Object objMo12199O4 = interfaceC3048a2.mo12199O();
                        if (z16 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new a(interfaceC1808d03);
                            interfaceC3048a2.mo12187I(objMo12199O4);
                        }
                        modifierM14041a = C3303e0.m14041a(companion, (Function3) objMo12199O4);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(1581766416);
                        interfaceC3048a2.mo12262r();
                        modifierM14041a = Modifier.INSTANCE;
                    }
                    Modifier modifierThen = modifier.then(modifierM6514g.then(modifierM14041a));
                    Object objMo12199O5 = interfaceC3048a2.mo12199O();
                    if (objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new AnimatedEnterExitMeasurePolicy(c1815h);
                        interfaceC3048a2.mo12187I(objMo12199O5);
                    }
                    AnimatedEnterExitMeasurePolicy animatedEnterExitMeasurePolicy = (AnimatedEnterExitMeasurePolicy) objMo12199O5;
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierThen);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, animatedEnterExitMeasurePolicy, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    function3.invoke(c1815h, interfaceC3048a2, Integer.valueOf((i24 >> 18) & 112));
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1790262234);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC1808d03 = interfaceC1808d04;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(c76960v1, function1, modifier, abstractC1840u, abstractC1844w, function2, interfaceC1808d03, function3, i14, i15));
        }
    }

    /* renamed from: b */
    public static final Function2<EnumC1831p, EnumC1831p, Boolean> m6362b(InterfaceC53426d3<? extends Function2<? super EnumC1831p, ? super EnumC1831p, Boolean>> interfaceC53426d3) {
        return (Function2) interfaceC53426d3.getValue();
    }

    /* renamed from: c */
    public static final boolean m6363c(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6364d(@org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2039q r22, boolean r23, androidx.compose.p019ui.Modifier r24, androidx.compose.animation.AbstractC1840u r25, androidx.compose.animation.AbstractC1844w r26, java.lang.String r27, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.animation.InterfaceC1813g, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.C1811f.m6364d(androidx.compose.foundation.layout.q, boolean, androidx.compose.ui.Modifier, androidx.compose.animation.u, androidx.compose.animation.w, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6365e(@org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2035o1 r22, boolean r23, androidx.compose.p019ui.Modifier r24, androidx.compose.animation.AbstractC1840u r25, androidx.compose.animation.AbstractC1844w r26, java.lang.String r27, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.animation.InterfaceC1813g, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.C1811f.m6365e(androidx.compose.foundation.layout.o1, boolean, androidx.compose.ui.Modifier, androidx.compose.animation.u, androidx.compose.animation.w, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015d  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6366f(@org.jetbrains.annotations.NotNull kotlin.C76888c1<java.lang.Boolean> r22, androidx.compose.p019ui.Modifier r23, androidx.compose.animation.AbstractC1840u r24, androidx.compose.animation.AbstractC1844w r25, java.lang.String r26, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.animation.InterfaceC1813g, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.C1811f.m6366f(v.c1, androidx.compose.ui.Modifier, androidx.compose.animation.u, androidx.compose.animation.w, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6367g(boolean r22, androidx.compose.p019ui.Modifier r23, androidx.compose.animation.AbstractC1840u r24, androidx.compose.animation.AbstractC1844w r25, java.lang.String r26, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.animation.InterfaceC1813g, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.C1811f.m6367g(boolean, androidx.compose.ui.Modifier, androidx.compose.animation.u, androidx.compose.animation.w, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final <T> void m6368h(@NotNull C76960v1<T> c76960v1, @NotNull Function1<? super T, Boolean> function1, @NotNull Modifier modifier, @NotNull AbstractC1840u abstractC1840u, @NotNull AbstractC1844w abstractC1844w, @NotNull Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC1844w abstractC1844w2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(429978603);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c76960v1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC1840u) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            abstractC1844w2 = abstractC1844w;
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC1844w2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            abstractC1844w2 = abstractC1844w;
        }
        if ((i14 & 196608) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(429978603, i15, -1, "androidx.compose.animation.AnimatedVisibilityImpl (AnimatedVisibility.kt:693)");
            }
            int i16 = i15 & 112;
            int i17 = i15 & 14;
            boolean z14 = (i16 == 32) | (i17 == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new l(function1, c76960v1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            m6361a(c76960v1, function1, C3303e0.m14041a(modifier, (Function3) objMo12199O), abstractC1840u, abstractC1844w2, m.f8780d, null, function3, interfaceC3048aMo12172C, i16 | i17 | 196608 | (i15 & 7168) | (57344 & i15) | ((i15 << 6) & 29360128), 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(c76960v1, function1, modifier, abstractC1840u, abstractC1844w, function3, i14));
        }
    }

    /* renamed from: k */
    public static final boolean m6371k(C76960v1<EnumC1831p> c76960v1) {
        EnumC1831p enumC1831pM241198h = c76960v1.m241198h();
        EnumC1831p enumC1831p = EnumC1831p.PostExit;
        return enumC1831pM241198h == enumC1831p && c76960v1.m241205o() == enumC1831p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static final <T> EnumC1831p m6372l(C76960v1<T> c76960v1, Function1<? super T, Boolean> function1, T t14, InterfaceC3048a interfaceC3048a, int i14) {
        EnumC1831p enumC1831p;
        if (C3049b.m12463J()) {
            C3049b.m12472S(361571134, i14, -1, "androidx.compose.animation.targetEnterExit (AnimatedVisibility.kt:855)");
        }
        interfaceC3048a.mo12209T(-902048200, c76960v1);
        if (c76960v1.m241210t()) {
            interfaceC3048a.mo12271u(2101296683);
            interfaceC3048a.mo12262r();
            enumC1831p = function1.invoke(t14).booleanValue() ? EnumC1831p.Visible : function1.invoke(c76960v1.m241198h()).booleanValue() ? EnumC1831p.PostExit : EnumC1831p.PreEnter;
        } else {
            interfaceC3048a.mo12271u(2101530516);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            if (function1.invoke(c76960v1.m241198h()).booleanValue()) {
                interfaceC53449i1.setValue(Boolean.TRUE);
            }
            enumC1831p = function1.invoke(t14).booleanValue() ? EnumC1831p.Visible : ((Boolean) interfaceC53449i1.getValue()).booleanValue() ? EnumC1831p.PostExit : EnumC1831p.PreEnter;
            interfaceC3048a.mo12262r();
        }
        interfaceC3048a.mo12219Y();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return enumC1831p;
    }
}
