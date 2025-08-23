package androidx.compose.animation;

import androidx.collection.C1768n0;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76936o1;
import kotlin.C76945q2;
import kotlin.C76960v1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42769r;
import p658v0.C76975c;
import p760y0.SnapshotStateList;

/* compiled from: AnimatedContent.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a±\u0001\u0010\u0015\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001f\b\u0002\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042,\u0010\u0014\u001a(\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aW\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172>\b\u0002\u0010\u001d\u001a8\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001c0\u0011¢\u0006\u0004\b\u001f\u0010 \u001a\u001c\u0010$\u001a\u00020\u0006*\u00020!2\u0006\u0010#\u001a\u00020\"H\u0086\u0004¢\u0006\u0004\b$\u0010%\u001a©\u0001\u0010'\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000&2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001f\b\u0002\u0010\b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042,\u0010\u0014\u001a(\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"S", "targetState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/animation/e;", "Landroidx/compose/animation/n;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Landroidx/compose/ui/c;", "contentAlignment", "", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/ParameterName;", "name", "", "contentKey", "Lkotlin/Function2;", "Landroidx/compose/animation/c;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "", "clip", "Ll2/r;", "initialSize", "targetSize", "Lv/n0;", "sizeAnimationSpec", "Landroidx/compose/animation/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLkotlin/jvm/functions/Function2;)Landroidx/compose/animation/t0;", "Landroidx/compose/animation/u;", "Landroidx/compose/animation/w;", "exit", "e", "(Landroidx/compose/animation/u;Landroidx/compose/animation/w;)Landroidx/compose/animation/n;", "Lv/v1;", "b", "(Lv/v1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "animation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.b */
/* loaded from: classes.dex */
public final class C1802b {

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* compiled from: AnimatedContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.b$a */
    public static final class a<S> extends Lambda implements Function1<InterfaceC1809e<S>, C1827n> {

        /* renamed from: d */
        public static final a f8670d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C1827n invoke(@NotNull InterfaceC1809e<S> interfaceC1809e) {
            return C1802b.m6345e(C1836s.m6522o(C76914j.m240974n(PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, 90, null, 4, null), 0.0f, 2, null).m6605c(C1836s.m6526s(C76914j.m240974n(PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, 90, null, 4, null), 0.92f, 0L, 4, null)), C1836s.m6524q(C76914j.m240974n(90, 0, null, 6, null), 0.0f, 2, null));
        }
    }

    /* compiled from: AnimatedContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.b$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ S f8672d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f8673e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC1809e<S>, C1827n> f8674f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3070c f8675g;

        /* renamed from: h */
        public final /* synthetic */ String f8676h;

        /* renamed from: i */
        public final /* synthetic */ Function1<S, Object> f8677i;

        /* renamed from: j */
        public final /* synthetic */ Function4<InterfaceC1804c, S, InterfaceC3048a, Integer, Unit> f8678j;

        /* renamed from: k */
        public final /* synthetic */ int f8679k;

        /* renamed from: l */
        public final /* synthetic */ int f8680l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(S s14, Modifier modifier, Function1<? super InterfaceC1809e<S>, C1827n> function1, InterfaceC3070c interfaceC3070c, String str, Function1<? super S, ? extends Object> function12, Function4<? super InterfaceC1804c, ? super S, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i14, int i15) {
            super(2);
            this.f8672d = s14;
            this.f8673e = modifier;
            this.f8674f = function1;
            this.f8675g = interfaceC3070c;
            this.f8676h = str;
            this.f8677i = function12;
            this.f8678j = function4;
            this.f8679k = i14;
            this.f8680l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1802b.m6341a(this.f8672d, this.f8673e, this.f8674f, this.f8675g, this.f8676h, this.f8677i, this.f8678j, interfaceC3048a, C53512x1.m167679a(this.f8679k | 1), this.f8680l);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* compiled from: AnimatedContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.b$d */
    public static final class d<S> extends Lambda implements Function1<InterfaceC1809e<S>, C1827n> {

        /* renamed from: d */
        public static final d f8681d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C1827n invoke(@NotNull InterfaceC1809e<S> interfaceC1809e) {
            return C1802b.m6345e(C1836s.m6522o(C76914j.m240974n(PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, 90, null, 4, null), 0.0f, 2, null).m6605c(C1836s.m6526s(C76914j.m240974n(PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, 90, null, 4, null), 0.92f, 0L, 4, null)), C1836s.m6524q(C76914j.m240974n(90, 0, null, 6, null), 0.0f, 2, null));
        }
    }

    /* compiled from: AnimatedContent.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"S", "", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.animation.b$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<S> f8683d;

        /* renamed from: e */
        public final /* synthetic */ S f8684e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC1809e<S>, C1827n> f8685f;

        /* renamed from: g */
        public final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f8686g;

        /* renamed from: h */
        public final /* synthetic */ SnapshotStateList<S> f8687h;

        /* renamed from: i */
        public final /* synthetic */ Function4<InterfaceC1804c, S, InterfaceC3048a, Integer, Unit> f8688i;

        /* compiled from: AnimatedContent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"S", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.b$f$a */
        public static final class a extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ C1827n f8689d;

            /* compiled from: AnimatedContent.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"S", "Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.animation.b$f$a$a, reason: collision with other inner class name */
            public static final class C89066a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ AbstractC3298c1 f8690d;

                /* renamed from: e */
                public final /* synthetic */ C1827n f8691e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89066a(AbstractC3298c1 abstractC3298c1, C1827n c1827n) {
                    super(1);
                    this.f8690d = abstractC3298c1;
                    this.f8691e = c1827n;
                }

                /* renamed from: a */
                public final void m6349a(@NotNull AbstractC3298c1.a aVar) {
                    aVar.m14018h(this.f8690d, 0, 0, this.f8691e.m6467d());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m6349a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1827n c1827n) {
                super(3);
                this.f8689d = c1827n;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m6348a(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
                return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new C89066a(abstractC3298c1Mo14089Y0, this.f8689d), 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
                return m6348a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [S] */
        /* compiled from: AnimatedContent.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "S", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.animation.b$f$b */
        public static final class b<S> extends Lambda implements Function1<S, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ S f8692d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(S s14) {
                super(1);
                this.f8692d = s14;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(S s14) {
                return Boolean.valueOf(Intrinsics.m123810e(s14, this.f8692d));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
                return invoke((b<S>) obj);
            }
        }

        /* compiled from: AnimatedContent.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"S", "Landroidx/compose/animation/p;", "currentState", "targetState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/p;Landroidx/compose/animation/p;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.b$f$c */
        public static final class c extends Lambda implements Function2<EnumC1831p, EnumC1831p, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC1844w f8693d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AbstractC1844w abstractC1844w) {
                super(2);
                this.f8693d = abstractC1844w;
            }

            @Override // kotlin.jvm.functions.Function2
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(@NotNull EnumC1831p enumC1831p, @NotNull EnumC1831p enumC1831p2) {
                EnumC1831p enumC1831p3 = EnumC1831p.PostExit;
                return Boolean.valueOf(enumC1831p == enumC1831p3 && enumC1831p2 == enumC1831p3 && !this.f8693d.getData().getHold());
            }
        }

        /* compiled from: AnimatedContent.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"S", "Landroidx/compose/animation/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/g;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.animation.b$f$d */
        public static final class d extends Lambda implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ SnapshotStateList<S> f8694d;

            /* renamed from: e */
            public final /* synthetic */ S f8695e;

            /* renamed from: f */
            public final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f8696f;

            /* renamed from: g */
            public final /* synthetic */ Function4<InterfaceC1804c, S, InterfaceC3048a, Integer, Unit> f8697g;

            /* compiled from: AnimatedContent.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"S", "Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.animation.b$f$d$a */
            public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

                /* renamed from: d */
                public final /* synthetic */ SnapshotStateList<S> f8698d;

                /* renamed from: e */
                public final /* synthetic */ S f8699e;

                /* renamed from: f */
                public final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f8700f;

                /* compiled from: Effects.kt */
                @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/animation/b$f$d$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: androidx.compose.animation.b$f$d$a$a, reason: collision with other inner class name */
                public static final class C89067a implements InterfaceC53418c0 {

                    /* renamed from: a */
                    public final /* synthetic */ SnapshotStateList f8701a;

                    /* renamed from: b */
                    public final /* synthetic */ Object f8702b;

                    /* renamed from: c */
                    public final /* synthetic */ AnimatedContentTransitionScopeImpl f8703c;

                    public C89067a(SnapshotStateList snapshotStateList, Object obj, AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl) {
                        this.f8701a = snapshotStateList;
                        this.f8702b = obj;
                        this.f8703c = animatedContentTransitionScopeImpl;
                    }

                    @Override // kotlin.InterfaceC53418c0
                    public void dispose() {
                        this.f8701a.remove(this.f8702b);
                        this.f8703c.m6319i().m6174p(this.f8702b);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(SnapshotStateList<S> snapshotStateList, S s14, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
                    super(1);
                    this.f8698d = snapshotStateList;
                    this.f8699e = s14;
                    this.f8700f = animatedContentTransitionScopeImpl;
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
                    return new C89067a(this.f8698d, this.f8699e, this.f8700f);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(SnapshotStateList<S> snapshotStateList, S s14, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, Function4<? super InterfaceC1804c, ? super S, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
                super(3);
                this.f8694d = snapshotStateList;
                this.f8695e = s14;
                this.f8696f = animatedContentTransitionScopeImpl;
                this.f8697g = function4;
            }

            /* renamed from: a */
            public final void m6351a(@NotNull InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 6) == 0) {
                    i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(interfaceC1813g) : interfaceC3048a.mo12203Q(interfaceC1813g) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-616195562, i14, -1, "androidx.compose.animation.AnimatedContent.<anonymous>.<anonymous>.<anonymous> (AnimatedContent.kt:793)");
                }
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f8694d) | interfaceC3048a.mo12203Q(this.f8695e) | interfaceC3048a.mo12203Q(this.f8696f);
                SnapshotStateList<S> snapshotStateList = this.f8694d;
                S s14 = this.f8695e;
                AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl = this.f8696f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(snapshotStateList, s14, animatedContentTransitionScopeImpl);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                C90423g0.m167423c(interfaceC1813g, (Function1) objMo12199O, interfaceC3048a, i14 & 14);
                C1768n0 c1768n0M6319i = this.f8696f.m6319i();
                S s15 = this.f8695e;
                Intrinsics.m123813h(interfaceC1813g, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
                c1768n0M6319i.m6177s(s15, ((C1815h) interfaceC1813g).m6388b());
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new C1807d(interfaceC1813g);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                this.f8697g.invoke((C1807d) objMo12199O2, this.f8695e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
                m6351a(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(C76960v1<S> c76960v1, S s14, Function1<? super InterfaceC1809e<S>, C1827n> function1, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, SnapshotStateList<S> snapshotStateList, Function4<? super InterfaceC1804c, ? super S, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            super(2);
            this.f8683d = c76960v1;
            this.f8684e = s14;
            this.f8685f = function1;
            this.f8686g = animatedContentTransitionScopeImpl;
            this.f8687h = snapshotStateList;
            this.f8688i = function4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(885640742, i14, -1, "androidx.compose.animation.AnimatedContent.<anonymous>.<anonymous> (AnimatedContent.kt:757)");
            }
            Function1<InterfaceC1809e<S>, C1827n> function1 = this.f8685f;
            Object obj = this.f8686g;
            C1827n c1827nMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (c1827nMo12199O == companion.m12453a()) {
                c1827nMo12199O = function1.invoke(obj);
                interfaceC3048a.mo12187I(c1827nMo12199O);
            }
            C1827n c1827n = (C1827n) c1827nMo12199O;
            boolean zMo12274v = interfaceC3048a.mo12274v(Intrinsics.m123810e(this.f8683d.m241203m().mo6314b(), this.f8684e));
            C76960v1<S> c76960v1 = this.f8683d;
            S s14 = this.f8684e;
            Function1<InterfaceC1809e<S>, C1827n> function12 = this.f8685f;
            Object obj2 = this.f8686g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O == companion.m12453a()) {
                objMo12199O = Intrinsics.m123810e(c76960v1.m241203m().mo6314b(), s14) ? AbstractC1844w.INSTANCE.m6616a() : function12.invoke(obj2).getInitialContentExit();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            AbstractC1844w abstractC1844w = (AbstractC1844w) objMo12199O;
            S s15 = this.f8684e;
            C76960v1<S> c76960v12 = this.f8683d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new AnimatedContentTransitionScopeImpl.ChildData(Intrinsics.m123810e(s15, c76960v12.m241205o()));
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            AnimatedContentTransitionScopeImpl.ChildData childData = (AnimatedContentTransitionScopeImpl.ChildData) objMo12199O2;
            AbstractC1840u targetContentEnter = c1827n.getTargetContentEnter();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c1827n);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(c1827n);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Modifier modifierM14041a = C3303e0.m14041a(companion2, (Function3) objMo12199O3);
            childData.setTarget(Intrinsics.m123810e(this.f8684e, this.f8683d.m241205o()));
            Modifier modifierThen = modifierM14041a.then(childData);
            C76960v1<S> c76960v13 = this.f8683d;
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f8684e);
            S s16 = this.f8684e;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new b(s16);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            Function1 function13 = (Function1) objMo12199O4;
            boolean zMo12268t = interfaceC3048a.mo12268t(abstractC1844w);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new c(abstractC1844w);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            C1811f.m6361a(c76960v13, function13, modifierThen, targetContentEnter, abstractC1844w, (Function2) objMo12199O5, null, C76975c.m241308e(-616195562, true, new d(this.f8687h, this.f8684e, this.f8686g, this.f8688i), interfaceC3048a, 54), interfaceC3048a, 12582912, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: AnimatedContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.b$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<S> f8704d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f8705e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC1809e<S>, C1827n> f8706f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3070c f8707g;

        /* renamed from: h */
        public final /* synthetic */ Function1<S, Object> f8708h;

        /* renamed from: i */
        public final /* synthetic */ Function4<InterfaceC1804c, S, InterfaceC3048a, Integer, Unit> f8709i;

        /* renamed from: j */
        public final /* synthetic */ int f8710j;

        /* renamed from: k */
        public final /* synthetic */ int f8711k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(C76960v1<S> c76960v1, Modifier modifier, Function1<? super InterfaceC1809e<S>, C1827n> function1, InterfaceC3070c interfaceC3070c, Function1<? super S, ? extends Object> function12, Function4<? super InterfaceC1804c, ? super S, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i14, int i15) {
            super(2);
            this.f8704d = c76960v1;
            this.f8705e = modifier;
            this.f8706f = function1;
            this.f8707g = interfaceC3070c;
            this.f8708h = function12;
            this.f8709i = function4;
            this.f8710j = i14;
            this.f8711k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1802b.m6342b(this.f8704d, this.f8705e, this.f8706f, this.f8707g, this.f8708h, this.f8709i, interfaceC3048a, C53512x1.m167679a(this.f8710j | 1), this.f8711k);
        }
    }

    /* compiled from: AnimatedContent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Ll2/r;", "<anonymous parameter 0>", "<anonymous parameter 1>", "Lv/o1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJ)Lv/o1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.b$h */
    public static final class h extends Lambda implements Function2<C42769r, C42769r, C76936o1<C42769r>> {

        /* renamed from: d */
        public static final h f8712d = new h();

        public h() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final C76936o1<C42769r> m6353a(long j14, long j15) {
            return C76914j.m240972l(0.0f, 400.0f, C42769r.m134841b(C76945q2.m241078f(C42769r.INSTANCE)), 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C76936o1<C42769r> invoke(C42769r c42769r, C42769r c42769r2) {
            return m6353a(c42769r.getPackedValue(), c42769r2.getPackedValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0108  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <S> void m6341a(S r18, androidx.compose.p019ui.Modifier r19, kotlin.jvm.functions.Function1<? super androidx.compose.animation.InterfaceC1809e<S>, androidx.compose.animation.C1827n> r20, androidx.compose.p019ui.InterfaceC3070c r21, java.lang.String r22, kotlin.jvm.functions.Function1<? super S, ? extends java.lang.Object> r23, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.animation.InterfaceC1804c, ? super S, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.C1802b.m6341a(java.lang.Object, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.ui.c, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x023a A[LOOP:2: B:153:0x0238->B:154:0x023a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <S> void m6342b(@org.jetbrains.annotations.NotNull kotlin.C76960v1<S> r17, androidx.compose.p019ui.Modifier r18, kotlin.jvm.functions.Function1<? super androidx.compose.animation.InterfaceC1809e<S>, androidx.compose.animation.C1827n> r19, androidx.compose.p019ui.InterfaceC3070c r20, kotlin.jvm.functions.Function1<? super S, ? extends java.lang.Object> r21, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.animation.InterfaceC1804c, ? super S, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.C1802b.m6342b(v.v1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.ui.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC1839t0 m6343c(boolean z14, @NotNull Function2<? super C42769r, ? super C42769r, ? extends InterfaceC76931n0<C42769r>> function2) {
        return new C1841u0(z14, function2);
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC1839t0 m6344d(boolean z14, Function2 function2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        if ((i14 & 2) != 0) {
            function2 = h.f8712d;
        }
        return m6343c(z14, function2);
    }

    @NotNull
    /* renamed from: e */
    public static final C1827n m6345e(@NotNull AbstractC1840u abstractC1840u, @NotNull AbstractC1844w abstractC1844w) {
        return new C1827n(abstractC1840u, abstractC1844w, 0.0f, null, 12, null);
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* compiled from: AnimatedContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.b$b */
    public static final class b<S> extends Lambda implements Function1<S, S> {

        /* renamed from: d */
        public static final b f8671d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final S invoke(S s14) {
            return s14;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* compiled from: AnimatedContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.b$e */
    public static final class e<S> extends Lambda implements Function1<S, S> {

        /* renamed from: d */
        public static final e f8682d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final S invoke(S s14) {
            return s14;
        }
    }
}
