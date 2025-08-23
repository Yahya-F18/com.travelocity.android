package kotlin;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.C1901a1;
import androidx.compose.foundation.gestures.C1948x0;
import androidx.compose.foundation.gestures.InterfaceC1952z0;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.C3177h;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.C3222t0;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import coil.compose.C8509h;
import coil.request.SuccessResult;
import com.expediagroup.egds.tokens.C18516a;
import du3.C23268a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.C53480p1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C61300r2;
import kotlin.C90423g0;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p222ey.UniversalProfileAvatarCropComponentFragment;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p396l2.C42769r;
import p469o9.C57178i;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;

/* compiled from: ImageCropperView.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a7\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010 \u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b \u0010!\u001a-\u0010'\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(\u001a\u0015\u0010+\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,\u001a\u001d\u0010/\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b/\u00100¨\u00062²\u0006\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00101\u001a\u0004\u0018\u00010)8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroid/net/Uri;", "uri", "Ley/k0;", "cropSection", "Lpw1/k;", "viewModel", "", "o", "(Landroidx/compose/ui/Modifier;Landroid/net/Uri;Ley/k0;Lpw1/k;Landroidx/compose/runtime/a;II)V", "Landroid/graphics/Bitmap;", "bitmap", "s", "(Landroidx/compose/ui/Modifier;Landroid/graphics/Bitmap;Ley/k0;Lpw1/k;Landroidx/compose/runtime/a;II)V", "", "scale", "Ld1/g;", "offset", "Landroidx/compose/foundation/gestures/z0;", "state", "i", "(Landroid/graphics/Bitmap;FJLandroidx/compose/foundation/gestures/z0;Lpw1/k;Landroidx/compose/runtime/a;I)V", "y", "(Landroidx/compose/runtime/a;I)V", "Ld1/i;", "rect", "K", "(Landroid/graphics/Bitmap;Ld1/i;)Landroid/graphics/Bitmap;", "originalBitmap", "newWidth", "newHeight", "I", "(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;", "src", "dstWidth", "dstHeight", "", "filter", "J", "(Landroid/graphics/Bitmap;FFZ)Landroid/graphics/Bitmap;", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "H", "(Landroidx/compose/ui/layout/w;)Ld1/i;", "Landroid/content/Context;", "context", "L", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/net/Uri;", "layoutCoordinatesState", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.r2 */
/* loaded from: classes18.dex */
public final class C61300r2 {

    /* compiled from: ImageCropperView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profileUpdate.ImageCropperViewKt$DrawImageWithTransformations$1$1", m123675f = "ImageCropperView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw1.r2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f243764d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<InterfaceC3348w> f243765e;

        /* renamed from: f */
        public final /* synthetic */ C61262k f243766f;

        /* renamed from: g */
        public final /* synthetic */ float f243767g;

        /* renamed from: h */
        public final /* synthetic */ Bitmap f243768h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<InterfaceC3348w> interfaceC53449i1, C61262k c61262k, float f14, Bitmap bitmap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f243765e = interfaceC53449i1;
            this.f243766f = c61262k;
            this.f243767g = f14;
            this.f243768h = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f243765e, this.f243766f, this.f243767g, this.f243768h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f243764d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC3348w interfaceC3348wM191365j = C61300r2.m191365j(this.f243765e);
            if (interfaceC3348wM191365j != null) {
                this.f243766f.m191284c4(new CroppedImageData(interfaceC3348wM191365j, this.f243767g, this.f243768h));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ImageCropperView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw1.r2$b */
    public static final class b implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f243769d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53429e1 f243770e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<C21061g> f243771f;

        /* renamed from: g */
        public final /* synthetic */ Bitmap f243772g;

        /* renamed from: h */
        public final /* synthetic */ C61262k f243773h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53429e1 f243774i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<C21061g> f243775j;

        /* compiled from: ImageCropperView.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profileUpdate.ImageCropperViewKt$ImageCroppingComponent$1$1$1$1", m123675f = "ImageCropperView.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: pw1.r2$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f243776d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53429e1 f243777e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<C21061g> f243778f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53429e1 f243779g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<C21061g> f243780h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53429e1 interfaceC53429e1, InterfaceC53449i1<C21061g> interfaceC53449i1, InterfaceC53429e1 interfaceC53429e12, InterfaceC53449i1<C21061g> interfaceC53449i12, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f243777e = interfaceC53429e1;
                this.f243778f = interfaceC53449i1;
                this.f243779g = interfaceC53429e12;
                this.f243780h = interfaceC53449i12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f243777e, this.f243778f, this.f243779g, this.f243780h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f243776d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C61300r2.m191378w(this.f243779g, this.f243777e.mo12771a());
                C61300r2.m191375t(this.f243780h, this.f243778f.getValue().getPackedValue());
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public b(float f14, InterfaceC53429e1 interfaceC53429e1, InterfaceC53449i1<C21061g> interfaceC53449i1, Bitmap bitmap, C61262k c61262k, InterfaceC53429e1 interfaceC53429e12, InterfaceC53449i1<C21061g> interfaceC53449i12) {
            this.f243769d = f14;
            this.f243770e = interfaceC53429e1;
            this.f243771f = interfaceC53449i1;
            this.f243772g = bitmap;
            this.f243773h = c61262k;
            this.f243774i = interfaceC53429e12;
            this.f243775j = interfaceC53449i12;
        }

        /* renamed from: h */
        public static final Unit m191383h(InterfaceC53429e1 interfaceC53429e1, float f14, InterfaceC2030n interfaceC2030n, InterfaceC53449i1 interfaceC53449i1, float f15, C21061g c21061g, float f16) {
            float f17 = 1;
            interfaceC53429e1.mo12772k(C41123b.m123978p(interfaceC53429e1.mo12771a() * (((f15 - f17) * f14) + f17), 1.0f, 4.0f));
            float fMo12771a = (interfaceC53429e1.mo12771a() - f17) * C42753b.m134727l(interfaceC2030n.getConstraints());
            float fMo12771a2 = (interfaceC53429e1.mo12771a() - f17) * C42753b.m134726k(interfaceC2030n.getConstraints());
            float f18 = 2;
            float f19 = fMo12771a / f18;
            float f24 = fMo12771a2 / f18;
            interfaceC53449i1.setValue(C21061g.m61887d(C21062h.m61909a(C41123b.m123978p(C21061g.m61896m(((C21061g) interfaceC53449i1.getValue()).getPackedValue()) + (interfaceC53429e1.mo12771a() * C21061g.m61896m(c21061g.getPackedValue())), -f19, f19), C41123b.m123978p(C21061g.m61897n(((C21061g) interfaceC53449i1.getValue()).getPackedValue()) + (interfaceC53429e1.mo12771a() * C21061g.m61897n(c21061g.getPackedValue())), -f24, f24))));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m191384g(final InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(587138418, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.ImageCroppingComponent.<anonymous>.<anonymous> (ImageCropperView.kt:100)");
            }
            interfaceC3048a.mo12271u(459980409);
            boolean zMo12277w = ((i15 & 14) == 4) | interfaceC3048a.mo12277w(this.f243769d);
            final InterfaceC53429e1 interfaceC53429e1 = this.f243770e;
            final float f14 = this.f243769d;
            final InterfaceC53449i1<C21061g> interfaceC53449i1 = this.f243771f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function3() { // from class: pw1.s2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C61300r2.b.m191383h(interfaceC53429e1, f14, BoxWithConstraints, interfaceC53449i1, ((Float) obj).floatValue(), (C21061g) obj2, ((Float) obj3).floatValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            InterfaceC1952z0 interfaceC1952z0M6819b = C1901a1.m6819b((Function3) objMo12199O, interfaceC3048a, 0);
            Float fValueOf = Float.valueOf(this.f243770e.mo12771a());
            C21061g value = this.f243771f.getValue();
            interfaceC3048a.mo12271u(460011405);
            InterfaceC53429e1 interfaceC53429e12 = this.f243770e;
            InterfaceC53449i1<C21061g> interfaceC53449i12 = this.f243771f;
            InterfaceC53429e1 interfaceC53429e13 = this.f243774i;
            InterfaceC53449i1<C21061g> interfaceC53449i13 = this.f243775j;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                a aVar = new a(interfaceC53429e12, interfaceC53449i12, interfaceC53429e13, interfaceC53449i13, null);
                interfaceC3048a.mo12187I(aVar);
                objMo12199O2 = aVar;
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167426f(fValueOf, value, (Function2) objMo12199O2, interfaceC3048a, 0);
            C61300r2.m191364i(this.f243772g, C61300r2.m191377v(this.f243774i), C61300r2.m191379x(this.f243775j), interfaceC1952z0M6819b, this.f243773h, interfaceC3048a, 0);
            C61300r2.m191380y(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m191384g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m191344A(long j14, InterfaceC26244f Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        InterfaceC26244f.m77888i1(Canvas, j14, 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        InterfaceC26244f.m77887a1(Canvas, Color.INSTANCE.m13137g(), 0.0f, 0L, 0.0f, null, null, C3237w.INSTANCE.m13726a(), 62, null);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m191345B(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191380y(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: H */
    public static final C21063i m191351H(@NotNull InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        long jM14160e = C3350x.m14160e(layoutCoordinates);
        long jM61909a = C21062h.m61909a(Math.abs(C21061g.m61896m(jM14160e)), Math.abs(C21061g.m61897n(jM14160e)));
        long jM14160e2 = C3350x.m14160e(layoutCoordinates);
        long jM61901r = C21061g.m61901r(C21062h.m61909a(Math.abs(C21061g.m61896m(jM14160e2)), Math.abs(C21061g.m61897n(jM14160e2))), C21062h.m61909a(C42769r.m134846g(layoutCoordinates.mo14052b()), C42769r.m134845f(layoutCoordinates.mo14052b())));
        return new C21063i(C21061g.m61896m(jM61909a), C21061g.m61897n(jM61909a), C21061g.m61896m(jM61901r), C21061g.m61897n(jM61901r));
    }

    @NotNull
    /* renamed from: I */
    public static final Bitmap m191352I(@NotNull Bitmap originalBitmap, float f14, float f15) {
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        return m191353J(originalBitmap, f14, f15, true);
    }

    @NotNull
    /* renamed from: J */
    public static final Bitmap m191353J(@NotNull Bitmap src, float f14, float f15, boolean z14) {
        Intrinsics.checkNotNullParameter(src, "src");
        Matrix matrix = new Matrix();
        float width = src.getWidth();
        float height = src.getHeight();
        float f16 = width / height > f14 / f15 ? f15 / height : f14 / width;
        matrix.setScale(f16, f16);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(src, 0, 0, (int) width, (int) height, matrix, z14);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int i14 = (int) f14;
        int i15 = (int) f15;
        try {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, (bitmapCreateBitmap.getWidth() - i14) / 2, (bitmapCreateBitmap.getHeight() - i15) / 2, i14, i15);
            if (!Intrinsics.m123810e(bitmapCreateBitmap, bitmapCreateBitmap2)) {
                bitmapCreateBitmap.recycle();
            }
            return bitmapCreateBitmap2;
        } catch (Exception unused) {
            return src;
        }
    }

    @NotNull
    /* renamed from: K */
    public static final Bitmap m191354K(@NotNull Bitmap bitmap, @NotNull C21063i rect) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rect, "rect");
        try {
            return Bitmap.createBitmap(bitmap, (int) rect.m61930o(), (int) rect.m61933r(), (int) rect.m61937v(), (int) rect.m61929n());
        } catch (Exception unused) {
            return bitmap;
        }
    }

    @NotNull
    /* renamed from: L */
    public static final Uri m191355L(@NotNull Context context, @NotNull Bitmap bitmap) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            File file = new File(context.getCacheDir(), "temp.jpeg");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
            fileOutputStream.close();
            return Uri.fromFile(file);
        } catch (Exception unused) {
            return Uri.EMPTY;
        }
    }

    /* renamed from: i */
    public static final void m191364i(@NotNull final Bitmap bitmap, final float f14, final long j14, @NotNull final InterfaceC1952z0 state, @NotNull final C61262k viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object aVar;
        int i16;
        final float f15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1855959017);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bitmap) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(state) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i17 = i15;
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1855959017, i17, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.DrawImageWithTransformations (ImageCropperView.kt:147)");
            }
            interfaceC3048aMo12172C.mo12271u(1898285697);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object[] objArr = {Float.valueOf(f14), C21061g.m61887d(j14), bitmap, m191365j(interfaceC53449i1)};
            interfaceC3048aMo12172C.mo12271u(1898289658);
            int i18 = i17 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | (i18 == 32) | interfaceC3048aMo12172C.mo12203Q(bitmap);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                i16 = i18;
                aVar = new a(interfaceC53449i1, viewModel, f14, bitmap, null);
                interfaceC53449i1 = interfaceC53449i1;
                f15 = f14;
                interfaceC3048aMo12172C.mo12187I(aVar);
            } else {
                f15 = f14;
                aVar = objMo12199O2;
                i16 = i18;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167428h(objArr, (Function2) aVar, interfaceC3048aMo12172C, 0);
            InterfaceC3155b1 interfaceC3155b1M13343c = C3177h.m13343c(bitmap);
            InterfaceC3323l interfaceC3323lM14103a = InterfaceC3323l.INSTANCE.m14103a();
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1898301993);
            boolean z14 = (i16 == 32) | ((i17 & 896) == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: pw1.m2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61300r2.m191367l(f15, j14, (InterfaceC3247z0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i12 = interfaceC53449i1;
            Modifier modifierM7138e = C1948x0.m7138e(C3244y0.m13758a(modifierM7571f, (Function1) objMo12199O3), state, false, false, 6, null);
            interfaceC3048aMo12172C.mo12271u(1898309163);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: pw1.n2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61300r2.m191368m(interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            ImageKt.m6660b(interfaceC3155b1M13343c, null, C3519q2.m15206a(C3343t0.m14150a(modifierM7138e, (Function1) objMo12199O4), "ImageCropperView"), null, interfaceC3323lM14103a, 0.0f, null, 0, interfaceC3048a2, 24624, 232);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.o2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61300r2.m191369n(bitmap, f14, j14, state, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final InterfaceC3348w m191365j(InterfaceC53449i1<InterfaceC3348w> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: k */
    public static final void m191366k(InterfaceC53449i1<InterfaceC3348w> interfaceC53449i1, InterfaceC3348w interfaceC3348w) {
        interfaceC53449i1.setValue(interfaceC3348w);
    }

    /* renamed from: l */
    public static final Unit m191367l(float f14, long j14, InterfaceC3247z0 graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo13171j(f14);
        graphicsLayer.mo13174l(f14);
        graphicsLayer.mo13176m(C21061g.m61896m(j14));
        graphicsLayer.mo13165e(C21061g.m61897n(j14));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m191368m(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m191366k(interfaceC53449i1, layoutCoordinates);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m191369n(Bitmap bitmap, float f14, long j14, InterfaceC1952z0 interfaceC1952z0, C61262k c61262k, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191364i(bitmap, f14, j14, interfaceC1952z0, c61262k, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m191370o(Modifier modifier, @NotNull final Uri uri, @NotNull final UniversalProfileAvatarCropComponentFragment cropSection, @NotNull final C61262k viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        final Modifier modifier4;
        SuccessResult result;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(cropSection, "cropSection");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2028449063);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(uri) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(cropSection) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2028449063, i18, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.ImageCropperView (ImageCropperView.kt:53)");
            }
            AsyncImagePainter asyncImagePainterM34586a = C8509h.m34586a(new C57178i.a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(uri).m178254c(true).m178274w(1024).m178252a(), null, null, null, 0, interfaceC3048aMo12172C, 0, 30);
            interfaceC3048aMo12172C.mo12271u(-351849993);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            AsyncImagePainter.AbstractC8493c abstractC8493cM34535y = asyncImagePainterM34586a.m34535y();
            AsyncImagePainter.AbstractC8493c.Success success = abstractC8493cM34535y instanceof AsyncImagePainter.AbstractC8493c.Success ? (AsyncImagePainter.AbstractC8493c.Success) abstractC8493cM34535y : null;
            Drawable drawable = (success == null || (result = success.getResult()) == null) ? null : result.getDrawable();
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            m191372q(interfaceC53449i1, bitmapDrawable != null ? bitmapDrawable.getBitmap() : null);
            Bitmap bitmapM191371p = m191371p(interfaceC53449i1);
            if (bitmapM191371p == null) {
                modifier3 = modifier5;
            } else {
                modifier3 = modifier5;
                m191374s(modifier3, bitmapM191371p, cropSection, viewModel, interfaceC3048aMo12172C, i18 & 8078, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.p2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61300r2.m191373r(modifier4, uri, cropSection, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Bitmap m191371p(InterfaceC53449i1<Bitmap> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final void m191372q(InterfaceC53449i1<Bitmap> interfaceC53449i1, Bitmap bitmap) {
        interfaceC53449i1.setValue(bitmap);
    }

    /* renamed from: r */
    public static final Unit m191373r(Modifier modifier, Uri uri, UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment, C61262k c61262k, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191370o(modifier, uri, universalProfileAvatarCropComponentFragment, c61262k, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m191374s(Modifier modifier, @NotNull final Bitmap bitmap, @NotNull final UniversalProfileAvatarCropComponentFragment cropSection, @NotNull final C61262k viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(cropSection, "cropSection");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(963153769);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(bitmap) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(cropSection) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(963153769, i16, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.ImageCroppingComponent (ImageCropperView.kt:80)");
            }
            float zoomSensitivity = (float) cropSection.getImageCropper().getUniversalProfileImageCropperFragment().getZoomSensitivity();
            interfaceC3048aMo12172C.mo12271u(-307624657);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53480p1.m167583a(1.0f);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53429e1 interfaceC53429e1 = (InterfaceC53429e1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-307622506);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(C21061g.m61887d(C21062h.m61909a(0.0f, 0.0f)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-307620093);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53480p1.m167583a(1.0f);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53429e1 interfaceC53429e12 = (InterfaceC53429e1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-307618198);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(C21061g.m61887d(C21062h.m61909a(0.0f, 0.0f)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2027m.m7517a(C3080h.m12843a(C3519q2.m15206a(C2012h.m7455b(C2043r1.m7571f(modifier4, 0.0f, 1, null), 1.0f, false, 2, null), "ImageCropperViewBox"), C3220s1.m13574a()), null, false, C76975c.m241308e(587138418, true, new b(zoomSensitivity, interfaceC53429e12, (InterfaceC53449i1) objMo12199O4, bitmap, viewModel, interfaceC53429e1, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048a2, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.q2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61300r2.m191376u(modifier3, bitmap, cropSection, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final void m191375t(InterfaceC53449i1<C21061g> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C21061g.m61887d(j14));
    }

    /* renamed from: u */
    public static final Unit m191376u(Modifier modifier, Bitmap bitmap, UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment, C61262k c61262k, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191374s(modifier, bitmap, universalProfileAvatarCropComponentFragment, c61262k, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final float m191377v(InterfaceC53429e1 interfaceC53429e1) {
        return interfaceC53429e1.mo12771a();
    }

    /* renamed from: w */
    public static final void m191378w(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    /* renamed from: x */
    public static final long m191379x(InterfaceC53449i1<C21061g> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: y */
    public static final void m191380y(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1120168009);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1120168009, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.SquareWithTransparentCircle (ImageCropperView.kt:174)");
            }
            final long jM47509dh = C18516a.f60310a.m47509dh(interfaceC3048aMo12172C, C18516a.f60311b);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "SquareWithTransparentCircle");
            interfaceC3048aMo12172C.mo12271u(-478317109);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: pw1.j2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61300r2.m191381z((InterfaceC3247z0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM13758a = C3244y0.m13758a(modifierM15206a, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-478314313);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jM47509dh);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: pw1.k2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61300r2.m191344A(jM47509dh, (InterfaceC26244f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1965l.m7193a(modifierM13758a, (Function1) objMo12199O2, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.l2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61300r2.m191345B(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m191381z(InterfaceC3247z0 graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo13179p(C3222t0.INSTANCE.m13589c());
        return Unit.f159932a;
    }
}
