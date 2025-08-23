package com.expedia.hotels.searchresults.helpers;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt;
import com.expedia.packages.psr.common.MapConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.quantummetric.instrument.BuildConfig;
import du3.C23268a;
import java.util.List;
import kotlin.C76878a;
import kotlin.C76914j;
import kotlin.C76926m;
import kotlin.C76927m0;
import kotlin.C76956u0;
import kotlin.C76959v0;
import kotlin.C76962w0;
import kotlin.C76969y1;
import kotlin.EnumC76908h1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: TripsIconAnimationUtil.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\u001a\u001f\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aF\u0010\u000e\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f\u001an\u0010\u0013\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014\u001aL\u0010\u0015\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016\u001a8\u0010\u0017\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018\u001a8\u0010\u0019\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0082@¢\u0006\u0004\b\u0019\u0010\u0018\u001a$\u0010\u001a\u001a\u00020\f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0082@¢\u0006\u0004\b\u001a\u0010\u001b\u001a8\u0010\u001c\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0082@¢\u0006\u0004\b\u001c\u0010\u0018\u001a$\u0010\u001d\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0082@¢\u0006\u0004\b\u001d\u0010\u001b\u001a8\u0010\u001e\u001a\u00020\f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0082@¢\u0006\u0004\b\u001e\u0010\u0018¨\u0006 ²\u0006\f\u0010\u001f\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "Landroidx/compose/ui/graphics/Color;", "colors", "animatedBorder", "(Landroidx/compose/ui/Modifier;Ljava/util/List;)Landroidx/compose/ui/Modifier;", "Lv/a;", "", "Lv/m;", "tripsIconRotationAnimatable", "tripsIconScaleAnimatable", "Lkotlin/Function0;", "", "onAnimationCompleted", "startTripIconRingAnimation", "(Lv/a;Lv/a;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "favoriteIconTranslationAnimatable", "favoriteIconScaleAnimatable", "favoriteIconAlphaAnimatable", "startTripIconHeartAnimation", "(Lv/a;Lv/a;Lv/a;Lv/a;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "heartIconReset", "(Lv/a;Lv/a;Lv/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "heartIconFadeIn", "(Lv/a;Lv/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "heartIconTranslation", "tripIconBeat", "(Lv/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tripRingScaleUp", "tripRingRotate", "tripRingScaleDown", "angle", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripsIconAnimationUtilKt {

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$animatedBorder$1 */
    public static final class C156831 implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {
        final /* synthetic */ List<Color> $colors;

        public C156831(List<Color> list) {
            this.$colors = list;
        }

        private static final float invoke$lambda$0(InterfaceC53426d3<Float> interfaceC53426d3) {
            return interfaceC53426d3.getValue().floatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(InterfaceC53426d3 interfaceC53426d3, AbstractC3154b0 abstractC3154b0, InterfaceC26244f drawBehind) {
            Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
            float fInvoke$lambda$0 = invoke$lambda$0(interfaceC53426d3);
            long jMo77895v0 = drawBehind.mo77895v0();
            InterfaceC26242d drawContext = drawBehind.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77872f(fInvoke$lambda$0, jMo77895v0);
                TripsIconAnimationConstants.RingAnimation ringAnimation = TripsIconAnimationConstants.RingAnimation.INSTANCE;
                float fMo6765w1 = drawBehind.mo6765w1(ringAnimation.m280000getANIMATION_BORDER_STROKE_INSETD9Ej5fM());
                drawBehind.getDrawContext().getTransform().mo77873g(fMo6765w1, fMo6765w1, fMo6765w1, fMo6765w1);
                try {
                    InterfaceC26244f.m77882Q(drawBehind, abstractC3154b0, 0.0f, 0L, 0.0f, new Stroke(drawBehind.mo6765w1(ringAnimation.m280001getANIMATION_BORDER_STROKE_WIDTHD9Ej5fM()), 0.0f, 0, 0, null, 30, null), null, 0, 110, null);
                    drawContext.mo77857b().mo13207n();
                    drawContext.mo77860e(jMo77859d);
                    return Unit.f159932a;
                } finally {
                    float f14 = -fMo6765w1;
                    drawBehind.getDrawContext().getTransform().mo77873g(f14, f14, f14, f14);
                }
            } catch (Throwable th4) {
                drawContext.mo77857b().mo13207n();
                drawContext.mo77860e(jMo77859d);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return invoke(modifier, interfaceC3048a, num.intValue());
        }

        public final Modifier invoke(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(265006707);
            if (C3049b.m12463J()) {
                C3049b.m12472S(265006707, i14, -1, "com.expedia.hotels.searchresults.helpers.animatedBorder.<anonymous> (TripsIconAnimationUtil.kt:94)");
            }
            final AbstractC3154b0 abstractC3154b0M13220j = AbstractC3154b0.Companion.m13220j(AbstractC3154b0.INSTANCE, this.$colors, 0L, 2, null);
            final InterfaceC53426d3<Float> interfaceC53426d3M241252a = C76962w0.m241252a(C76962w0.m241254c("animatedBorder", interfaceC3048a, 6, 0), 0.0f, 360.0f, C76914j.m240965e(C76914j.m240974n(600, 0, C76927m0.m241043e(), 2, null), EnumC76908h1.Restart, 0L, 4, null), "angleAnimation", interfaceC3048a, C76959v0.f312392f | 25008 | (C76956u0.f312377d << 9), 0);
            interfaceC3048a.mo12271u(-1397333209);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3M241252a) | interfaceC3048a.mo12268t(abstractC3154b0M13220j);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.helpers.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TripsIconAnimationUtilKt.C156831.invoke$lambda$4$lambda$3(interfaceC53426d3M241252a, abstractC3154b0M13220j, (InterfaceC26244f) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM12847b = C3082j.m12847b(composed, (Function1) objMo12199O);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM12847b;
        }
    }

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconFadeIn$2", m123675f = "TripsIconAnimationUtil.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconFadeIn$2 */
    public static final class C156842 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {
        final /* synthetic */ C76878a<Float, C76926m> $favoriteIconAlphaAnimatable;
        final /* synthetic */ C76878a<Float, C76926m> $favoriteIconScaleAnimatable;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: TripsIconAnimationUtil.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconFadeIn$2$1", m123675f = "TripsIconAnimationUtil.kt", m123676l = {165}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconFadeIn$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ C76878a<Float, C76926m> $favoriteIconAlphaAnimatable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C76878a<Float, C76926m> c76878a, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$favoriteIconAlphaAnimatable = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$favoriteIconAlphaAnimatable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.$favoriteIconAlphaAnimatable;
                    Float fM123671c = Boxing.m123671c(TripsIconAnimationConstants.HeartAnimation.INSTANCE.getFinalState().getFavoriteIconAlpha());
                    C76969y1 c76969y1M240974n = C76914j.m240974n(200, 0, null, 6, null);
                    this.label = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: TripsIconAnimationUtil.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconFadeIn$2$2", m123675f = "TripsIconAnimationUtil.kt", m123676l = {MapConstants.MAP_PADDING}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconFadeIn$2$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ C76878a<Float, C76926m> $favoriteIconScaleAnimatable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(C76878a<Float, C76926m> c76878a, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$favoriteIconScaleAnimatable = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$favoriteIconScaleAnimatable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.$favoriteIconScaleAnimatable;
                    Float fM123671c = Boxing.m123671c(TripsIconAnimationConstants.HeartAnimation.INSTANCE.getFinalState().getFavoriteIconScale());
                    C76969y1 c76969y1M240974n = C76914j.m240974n(200, 0, null, 6, null);
                    this.label = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C156842(C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Continuation<? super C156842> continuation) {
            super(2, continuation);
            this.$favoriteIconAlphaAnimatable = c76878a;
            this.$favoriteIconScaleAnimatable = c76878a2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C156842 c156842 = new C156842(this.$favoriteIconAlphaAnimatable, this.$favoriteIconScaleAnimatable, continuation);
            c156842.L$0 = obj;
            return c156842;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            C84086k.m264625d(interfaceC84103o0, null, null, new AnonymousClass1(this.$favoriteIconAlphaAnimatable, null), 3, null);
            return C84086k.m264625d(interfaceC84103o0, null, null, new AnonymousClass2(this.$favoriteIconScaleAnimatable, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((C156842) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt", m123675f = "TripsIconAnimationUtil.kt", m123676l = {151, 152, 156}, m123677m = "heartIconReset")
    /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconReset$1 */
    public static final class C156851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C156851(Continuation<? super C156851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsIconAnimationUtilKt.heartIconReset(null, null, null, this);
        }
    }

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconTranslation$2", m123675f = "TripsIconAnimationUtil.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconTranslation$2 */
    public static final class C156862 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {
        final /* synthetic */ C76878a<Float, C76926m> $favoriteIconScaleAnimatable;
        final /* synthetic */ C76878a<Float, C76926m> $favoriteIconTranslationAnimatable;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: TripsIconAnimationUtil.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconTranslation$2$1", m123675f = "TripsIconAnimationUtil.kt", m123676l = {189}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconTranslation$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ C76878a<Float, C76926m> $favoriteIconTranslationAnimatable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C76878a<Float, C76926m> c76878a, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$favoriteIconTranslationAnimatable = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$favoriteIconTranslationAnimatable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.$favoriteIconTranslationAnimatable;
                    Float fM123671c = Boxing.m123671c(TripsIconAnimationConstants.HeartAnimation.INSTANCE.getFinalState().getFavoriteIconTranslation());
                    C76969y1 c76969y1M240974n = C76914j.m240974n(400, 600, null, 4, null);
                    this.label = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: TripsIconAnimationUtil.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconTranslation$2$2", m123675f = "TripsIconAnimationUtil.kt", m123676l = {198}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconTranslation$2$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ C76878a<Float, C76926m> $favoriteIconScaleAnimatable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(C76878a<Float, C76926m> c76878a, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$favoriteIconScaleAnimatable = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$favoriteIconScaleAnimatable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.$favoriteIconScaleAnimatable;
                    Float fM123671c = Boxing.m123671c(TripsIconAnimationConstants.HeartAnimation.INSTANCE.getInitialState().getFavoriteIconScale());
                    C76969y1 c76969y1M240974n = C76914j.m240974n(400, 600, null, 4, null);
                    this.label = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C156862(C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Continuation<? super C156862> continuation) {
            super(2, continuation);
            this.$favoriteIconTranslationAnimatable = c76878a;
            this.$favoriteIconScaleAnimatable = c76878a2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C156862 c156862 = new C156862(this.$favoriteIconTranslationAnimatable, this.$favoriteIconScaleAnimatable, continuation);
            c156862.L$0 = obj;
            return c156862;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            C84086k.m264625d(interfaceC84103o0, null, null, new AnonymousClass1(this.$favoriteIconTranslationAnimatable, null), 3, null);
            return C84086k.m264625d(interfaceC84103o0, null, null, new AnonymousClass2(this.$favoriteIconScaleAnimatable, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((C156862) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt", m123675f = "TripsIconAnimationUtil.kt", m123676l = {BuildConfig.VERSION_CODE, ModuleDescriptor.MODULE_VERSION, 137, 138}, m123677m = "startTripIconHeartAnimation")
    /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$startTripIconHeartAnimation$1 */
    public static final class C156871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C156871(Continuation<? super C156871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsIconAnimationUtilKt.startTripIconHeartAnimation(null, null, null, null, null, this);
        }
    }

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt", m123675f = "TripsIconAnimationUtil.kt", m123676l = {122, 123, 124}, m123677m = "startTripIconRingAnimation")
    /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$startTripIconRingAnimation$1 */
    public static final class C156881 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C156881(Continuation<? super C156881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsIconAnimationUtilKt.startTripIconRingAnimation(null, null, null, this);
        }
    }

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt", m123675f = "TripsIconAnimationUtil.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED}, m123677m = "tripIconBeat")
    /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripIconBeat$1 */
    public static final class C156891 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C156891(Continuation<? super C156891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsIconAnimationUtilKt.tripIconBeat(null, this);
        }
    }

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleDown$2", m123675f = "TripsIconAnimationUtil.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleDown$2 */
    public static final class C156902 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {
        final /* synthetic */ C76878a<Float, C76926m> $tripsIconRotationAnimatable;
        final /* synthetic */ C76878a<Float, C76926m> $tripsIconScaleAnimatable;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: TripsIconAnimationUtil.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleDown$2$1", m123675f = "TripsIconAnimationUtil.kt", m123676l = {254}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleDown$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ C76878a<Float, C76926m> $tripsIconScaleAnimatable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C76878a<Float, C76926m> c76878a, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$tripsIconScaleAnimatable = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$tripsIconScaleAnimatable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.$tripsIconScaleAnimatable;
                    Float fM123671c = Boxing.m123671c(TripsIconAnimationConstants.RingAnimation.INSTANCE.getInitialState().getIconScale());
                    C76969y1 c76969y1M240974n = C76914j.m240974n(200, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, null, 4, null);
                    this.label = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: TripsIconAnimationUtil.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleDown$2$2", m123675f = "TripsIconAnimationUtil.kt", m123676l = {260}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleDown$2$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ C76878a<Float, C76926m> $tripsIconRotationAnimatable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(C76878a<Float, C76926m> c76878a, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$tripsIconRotationAnimatable = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$tripsIconRotationAnimatable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.$tripsIconRotationAnimatable;
                    Float fM123671c = Boxing.m123671c(TripsIconAnimationConstants.RingAnimation.INSTANCE.getInitialState().getIconRotation());
                    C76969y1 c76969y1M240974n = C76914j.m240974n(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, 0, null, 6, null);
                    this.label = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C156902(C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Continuation<? super C156902> continuation) {
            super(2, continuation);
            this.$tripsIconScaleAnimatable = c76878a;
            this.$tripsIconRotationAnimatable = c76878a2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C156902 c156902 = new C156902(this.$tripsIconScaleAnimatable, this.$tripsIconRotationAnimatable, continuation);
            c156902.L$0 = obj;
            return c156902;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            C84086k.m264625d(interfaceC84103o0, null, null, new AnonymousClass1(this.$tripsIconScaleAnimatable, null), 3, null);
            return C84086k.m264625d(interfaceC84103o0, null, null, new AnonymousClass2(this.$tripsIconRotationAnimatable, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((C156902) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsIconAnimationUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleUp$2", m123675f = "TripsIconAnimationUtil.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleUp$2 */
    public static final class C156912 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {
        final /* synthetic */ C76878a<Float, C76926m> $tripsIconRotationAnimatable;
        final /* synthetic */ C76878a<Float, C76926m> $tripsIconScaleAnimatable;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: TripsIconAnimationUtil.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleUp$2$1", m123675f = "TripsIconAnimationUtil.kt", m123676l = {PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleUp$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ C76878a<Float, C76926m> $tripsIconScaleAnimatable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C76878a<Float, C76926m> c76878a, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$tripsIconScaleAnimatable = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$tripsIconScaleAnimatable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.$tripsIconScaleAnimatable;
                    Float fM123671c = Boxing.m123671c(TripsIconAnimationConstants.RingAnimation.INSTANCE.getFinalState().getIconScale());
                    C76969y1 c76969y1M240974n = C76914j.m240974n(200, 0, null, 6, null);
                    this.label = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: TripsIconAnimationUtil.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleUp$2$2", m123675f = "TripsIconAnimationUtil.kt", m123676l = {226}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripRingScaleUp$2$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ C76878a<Float, C76926m> $tripsIconRotationAnimatable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(C76878a<Float, C76926m> c76878a, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$tripsIconRotationAnimatable = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$tripsIconRotationAnimatable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.$tripsIconRotationAnimatable;
                    Float fM123671c = Boxing.m123671c(TripsIconAnimationConstants.RingAnimation.INSTANCE.getFinalState().getIconRotation());
                    C76969y1 c76969y1M240974n = C76914j.m240974n(200, 0, null, 6, null);
                    this.label = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C156912(C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Continuation<? super C156912> continuation) {
            super(2, continuation);
            this.$tripsIconScaleAnimatable = c76878a;
            this.$tripsIconRotationAnimatable = c76878a2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C156912 c156912 = new C156912(this.$tripsIconScaleAnimatable, this.$tripsIconRotationAnimatable, continuation);
            c156912.L$0 = obj;
            return c156912;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            C84086k.m264625d(interfaceC84103o0, null, null, new AnonymousClass1(this.$tripsIconScaleAnimatable, null), 3, null);
            return C84086k.m264625d(interfaceC84103o0, null, null, new AnonymousClass2(this.$tripsIconRotationAnimatable, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((C156912) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    public static final Modifier animatedBorder(@NotNull Modifier modifier, @NotNull List<Color> colors) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(colors, "colors");
        return C3093f.m12880c(modifier, null, new C156831(colors), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object heartIconFadeIn(C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new C156842(c76878a, c76878a2, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c6, code lost:
    
        if (kotlin.C76878a.m240813g(r2, r3, r4, null, null, r7, 12, null) != r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object heartIconReset(kotlin.C76878a<java.lang.Float, kotlin.C76926m> r16, kotlin.C76878a<java.lang.Float, kotlin.C76926m> r17, kotlin.C76878a<java.lang.Float, kotlin.C76926m> r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            r0 = r19
            boolean r1 = r0 instanceof com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.C156851
            if (r1 == 0) goto L16
            r1 = r0
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconReset$1 r1 = (com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.C156851) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconReset$1 r1 = new com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$heartIconReset$1
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r7.label
            r10 = 3
            r11 = 2
            r12 = 0
            r13 = 0
            r14 = 1
            if (r2 == 0) goto L54
            if (r2 == r14) goto L46
            if (r2 == r11) goto L3e
            if (r2 != r10) goto L36
            kotlin.ResultKt.m122984b(r0)
            goto Lc9
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3e:
            java.lang.Object r2 = r7.L$0
            v.a r2 = (kotlin.C76878a) r2
            kotlin.ResultKt.m122984b(r0)
            goto La7
        L46:
            java.lang.Object r2 = r7.L$1
            v.a r2 = (kotlin.C76878a) r2
            java.lang.Object r3 = r7.L$0
            v.a r3 = (kotlin.C76878a) r3
            kotlin.ResultKt.m122984b(r0)
            r15 = r2
            r2 = r3
            goto L82
        L54:
            kotlin.ResultKt.m122984b(r0)
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants$HeartAnimation r0 = com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants.HeartAnimation.INSTANCE
            com.expedia.hotels.searchresults.helpers.TripsIconHeartAnimation r0 = r0.getInitialState()
            float r0 = r0.getFavoriteIconAlpha()
            java.lang.Float r3 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r0)
            v.k1 r4 = kotlin.C76914j.m240970j(r12, r14, r13)
            r0 = r17
            r7.L$0 = r0
            r15 = r18
            r7.L$1 = r15
            r7.label = r14
            r5 = 0
            r6 = 0
            r8 = 12
            r9 = 0
            r2 = r16
            java.lang.Object r2 = kotlin.C76878a.m240813g(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r2 != r1) goto L81
            goto Lc8
        L81:
            r2 = r0
        L82:
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants$HeartAnimation r0 = com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants.HeartAnimation.INSTANCE
            com.expedia.hotels.searchresults.helpers.TripsIconHeartAnimation r0 = r0.getInitialState()
            float r0 = r0.getFavoriteIconTranslation()
            java.lang.Float r3 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r0)
            v.k1 r4 = kotlin.C76914j.m240970j(r12, r14, r13)
            r7.L$0 = r15
            r7.L$1 = r13
            r7.label = r11
            r5 = 0
            r6 = 0
            r8 = 12
            r9 = 0
            java.lang.Object r0 = kotlin.C76878a.m240813g(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 != r1) goto La6
            goto Lc8
        La6:
            r2 = r15
        La7:
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants$HeartAnimation r0 = com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants.HeartAnimation.INSTANCE
            com.expedia.hotels.searchresults.helpers.TripsIconHeartAnimation r0 = r0.getInitialState()
            float r0 = r0.getFavoriteIconScale()
            java.lang.Float r3 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r0)
            v.k1 r4 = kotlin.C76914j.m240970j(r12, r14, r13)
            r7.L$0 = r13
            r7.label = r10
            r5 = 0
            r6 = 0
            r8 = 12
            r9 = 0
            java.lang.Object r0 = kotlin.C76878a.m240813g(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 != r1) goto Lc9
        Lc8:
            return r1
        Lc9:
            kotlin.Unit r0 = kotlin.Unit.f159932a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.heartIconReset(v.a, v.a, v.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object heartIconTranslation(C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new C156862(c76878a, c76878a2, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00dc, code lost:
    
        if (heartIconReset(r10, r12, r11, r0) != r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object startTripIconHeartAnimation(@org.jetbrains.annotations.NotNull kotlin.C76878a<java.lang.Float, kotlin.C76926m> r9, @org.jetbrains.annotations.NotNull kotlin.C76878a<java.lang.Float, kotlin.C76926m> r10, @org.jetbrains.annotations.NotNull kotlin.C76878a<java.lang.Float, kotlin.C76926m> r11, @org.jetbrains.annotations.NotNull kotlin.C76878a<java.lang.Float, kotlin.C76926m> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.startTripIconHeartAnimation(v.a, v.a, v.a, v.a, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x008e, code lost:
    
        if (tripRingScaleDown(r8, r9, r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object startTripIconRingAnimation(@org.jetbrains.annotations.NotNull kotlin.C76878a<java.lang.Float, kotlin.C76926m> r7, @org.jetbrains.annotations.NotNull kotlin.C76878a<java.lang.Float, kotlin.C76926m> r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            boolean r0 = r10 instanceof com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.C156881
            if (r0 == 0) goto L13
            r0 = r10
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$startTripIconRingAnimation$1 r0 = (com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.C156881) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$startTripIconRingAnimation$1 r0 = new com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$startTripIconRingAnimation$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L5d
            if (r2 == r5) goto L4b
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            kotlin.ResultKt.m122984b(r10)
            goto L91
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            java.lang.Object r7 = r0.L$2
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            java.lang.Object r8 = r0.L$1
            v.a r8 = (kotlin.C76878a) r8
            java.lang.Object r9 = r0.L$0
            v.a r9 = (kotlin.C76878a) r9
            kotlin.ResultKt.m122984b(r10)
            goto L81
        L4b:
            java.lang.Object r7 = r0.L$2
            r9 = r7
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            java.lang.Object r7 = r0.L$1
            r8 = r7
            v.a r8 = (kotlin.C76878a) r8
            java.lang.Object r7 = r0.L$0
            v.a r7 = (kotlin.C76878a) r7
            kotlin.ResultKt.m122984b(r10)
            goto L6f
        L5d:
            kotlin.ResultKt.m122984b(r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r5
            java.lang.Object r10 = tripRingScaleUp(r7, r8, r0)
            if (r10 != r1) goto L6f
            goto L90
        L6f:
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r10 = tripRingRotate(r7, r0)
            if (r10 != r1) goto L7e
            goto L90
        L7e:
            r6 = r9
            r9 = r7
            r7 = r6
        L81:
            r0.L$0 = r7
            r10 = 0
            r0.L$1 = r10
            r0.L$2 = r10
            r0.label = r3
            java.lang.Object r8 = tripRingScaleDown(r8, r9, r0)
            if (r8 != r1) goto L91
        L90:
            return r1
        L91:
            r7.invoke()
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.startTripIconRingAnimation(v.a, v.a, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008a, code lost:
    
        if (kotlin.C76878a.m240813g(r1, r2, r3, null, null, r6, 12, null) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object tripIconBeat(kotlin.C76878a<java.lang.Float, kotlin.C76926m> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            boolean r0 = r15 instanceof com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.C156891
            if (r0 == 0) goto L14
            r0 = r15
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripIconBeat$1 r0 = (com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.C156891) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripIconBeat$1 r0 = new com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt$tripIconBeat$1
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r6.result
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.label
            r9 = 6
            r10 = 0
            r11 = 100
            r12 = 2
            r2 = 1
            r13 = 0
            if (r1 == 0) goto L44
            if (r1 == r2) goto L3b
            if (r1 != r12) goto L33
            kotlin.ResultKt.m122984b(r15)
            goto L8d
        L33:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L3b:
            java.lang.Object r14 = r6.L$0
            v.a r14 = (kotlin.C76878a) r14
            kotlin.ResultKt.m122984b(r15)
            r1 = r14
            goto L6b
        L44:
            kotlin.ResultKt.m122984b(r15)
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants$HeartAnimation r15 = com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants.HeartAnimation.INSTANCE
            com.expedia.hotels.searchresults.helpers.TripsIconHeartAnimation r15 = r15.getFinalState()
            float r15 = r15.getTripsIconScale()
            java.lang.Float r15 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r15)
            v.y1 r3 = kotlin.C76914j.m240974n(r11, r10, r13, r9, r13)
            r6.L$0 = r14
            r6.label = r2
            r4 = 0
            r5 = 0
            r7 = 12
            r8 = 0
            r1 = r14
            r2 = r15
            java.lang.Object r14 = kotlin.C76878a.m240813g(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r14 != r0) goto L6b
            goto L8c
        L6b:
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants$HeartAnimation r14 = com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants.HeartAnimation.INSTANCE
            com.expedia.hotels.searchresults.helpers.TripsIconHeartAnimation r14 = r14.getInitialState()
            float r14 = r14.getTripsIconScale()
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r14)
            v.y1 r3 = kotlin.C76914j.m240974n(r11, r10, r13, r9, r13)
            r6.L$0 = r13
            r6.label = r12
            r4 = 0
            r5 = 0
            r7 = 12
            r8 = 0
            java.lang.Object r14 = kotlin.C76878a.m240813g(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r14 != r0) goto L8d
        L8c:
            return r0
        L8d:
            kotlin.Unit r14 = kotlin.Unit.f159932a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.tripIconBeat(v.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object tripRingRotate(C76878a<Float, C76926m> c76878a, Continuation<? super Unit> continuation) {
        Object objM240813g = C76878a.m240813g(c76878a, Boxing.m123671c(-TripsIconAnimationConstants.RingAnimation.INSTANCE.getFinalState().getIconRotation()), C76914j.m240968h(3, C76914j.m240974n(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, 0, C76927m0.m241043e(), 2, null), EnumC76908h1.Reverse, 0L, 8, null), null, null, continuation, 12, null);
        return objM240813g == C23268a.m68194g() ? objM240813g : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object tripRingScaleDown(C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new C156902(c76878a, c76878a2, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object tripRingScaleUp(C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new C156912(c76878a2, c76878a, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }
}
