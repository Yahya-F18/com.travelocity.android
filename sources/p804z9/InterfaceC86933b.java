package p804z9;

import com.airbnb.lottie.C8619h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: LottieAnimatable.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J=\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0083\u0001\u0010\u0018\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m122960d2 = {"Lz9/b;", "Lz9/f;", "Lcom/airbnb/lottie/h;", "composition", "", "progress", "", "iteration", "", "resetLastFrameNanos", "", "u", "(Lcom/airbnb/lottie/h;FIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "iterations", "reverseOnRepeat", "speed", "Lz9/h;", "clipSpec", "initialProgress", "continueFromPreviousAnimate", "Lz9/g;", "cancellationBehavior", "ignoreSystemAnimationsDisabled", "useCompositionFrameRate", "d", "(Lcom/airbnb/lottie/h;IIZFLz9/h;FZLz9/g;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: z9.b */
/* loaded from: classes12.dex */
public interface InterfaceC86933b extends InterfaceC86937f {

    /* compiled from: LottieAnimatable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.b$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ Object m272783a(InterfaceC86933b interfaceC86933b, C8619h c8619h, int i14, int i15, boolean z14, float f14, AbstractC86939h abstractC86939h, float f15, boolean z15, EnumC86938g enumC86938g, boolean z16, boolean z17, Continuation continuation, int i16, Object obj) {
            boolean z18;
            InterfaceC86933b interfaceC86933b2;
            Continuation continuation2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animate");
            }
            int iMo272824t = (i16 & 2) != 0 ? interfaceC86933b.mo272824t() : i14;
            int iMo272819i = (i16 & 4) != 0 ? interfaceC86933b.mo272819i() : i15;
            boolean zMo272823q = (i16 & 8) != 0 ? interfaceC86933b.mo272823q() : z14;
            float fMo272820j = (i16 & 16) != 0 ? interfaceC86933b.mo272820j() : f14;
            AbstractC86939h abstractC86939hMo272825w = (i16 & 32) != 0 ? interfaceC86933b.mo272825w() : abstractC86939h;
            float fM272830c = (i16 & 64) != 0 ? C86935d.m272830c(c8619h, abstractC86939hMo272825w, fMo272820j) : f15;
            boolean z19 = (i16 & 128) != 0 ? false : z15;
            EnumC86938g enumC86938g2 = (i16 & 256) != 0 ? EnumC86938g.Immediately : enumC86938g;
            boolean z24 = (i16 & 512) != 0 ? false : z16;
            if ((i16 & 1024) != 0) {
                z18 = false;
                continuation2 = continuation;
                interfaceC86933b2 = interfaceC86933b;
            } else {
                z18 = z17;
                interfaceC86933b2 = interfaceC86933b;
                continuation2 = continuation;
            }
            return interfaceC86933b2.mo272781d(c8619h, iMo272824t, iMo272819i, zMo272823q, fMo272820j, abstractC86939hMo272825w, fM272830c, z19, enumC86938g2, z24, z18, continuation2);
        }

        /* renamed from: b */
        public static /* synthetic */ Object m272784b(InterfaceC86933b interfaceC86933b, C8619h c8619h, float f14, int i14, boolean z14, Continuation continuation, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: snapTo");
            }
            if ((i15 & 1) != 0) {
                c8619h = interfaceC86933b.mo272822o();
            }
            if ((i15 & 2) != 0) {
                f14 = interfaceC86933b.mo272821n();
            }
            if ((i15 & 4) != 0) {
                i14 = interfaceC86933b.mo272824t();
            }
            if ((i15 & 8) != 0) {
                z14 = !(f14 == interfaceC86933b.mo272821n());
            }
            return interfaceC86933b.mo272782u(c8619h, f14, i14, z14, continuation);
        }
    }

    /* renamed from: d */
    Object mo272781d(C8619h c8619h, int i14, int i15, boolean z14, float f14, AbstractC86939h abstractC86939h, float f15, boolean z15, @NotNull EnumC86938g enumC86938g, boolean z16, boolean z17, @NotNull Continuation<? super Unit> continuation);

    /* renamed from: u */
    Object mo272782u(C8619h c8619h, float f14, int i14, boolean z14, @NotNull Continuation<? super Unit> continuation);
}
