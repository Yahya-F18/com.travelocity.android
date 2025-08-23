package coil.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.platform.C3518q1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p265g9.InterfaceC29139e;
import p275h1.AbstractC31158c;
import p306i1.C33471b;
import p469o9.C57178i;
import p509p9.AbstractC59710c;
import p509p9.C59708a;
import p509p9.Size;
import p600s9.InterfaceC68086d;

/* compiled from: AsyncImagePainter.kt */
@Metadata(m122959d1 = {"\u0000c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u001e\u001ai\u0010\u000e\u001a\u00020\r2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\u001aH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u001b\u0010%\u001a\u00020\"*\u00020\u001a8BX\u0082\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b#\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006&"}, m122960d2 = {"", "model", "Lg9/e;", "imageLoader", "Lkotlin/Function1;", "Lcoil/compose/AsyncImagePainter$c;", "transform", "", "onState", "Landroidx/compose/ui/layout/l;", "contentScale", "Landroidx/compose/ui/graphics/u0;", "filterQuality", "Lcoil/compose/AsyncImagePainter;", "d", "(Ljava/lang/Object;Lg9/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/l;ILandroidx/compose/runtime/a;II)Lcoil/compose/AsyncImagePainter;", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "h", "(Lo9/i;)V", "", "name", "description", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;", "Ld1/m;", "Lp9/i;", "e", "(J)Lp9/i;", "coil/compose/a$a", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcoil/compose/a$a;", "FakeTransitionTarget", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)Z", "isPositive", "coil-compose-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: coil.compose.a */
/* loaded from: classes12.dex */
public final class C8501a {

    /* renamed from: a */
    @NotNull
    public static final a f43301a = new a();

    /* compiled from: AsyncImagePainter.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"coil/compose/a$a", "Ls9/d;", "Landroid/graphics/drawable/Drawable;", "d", "()Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.a$a */
    public static final class a implements InterfaceC68086d {
        @Override // p600s9.InterfaceC68086d
        /* renamed from: d */
        public Drawable mo34563d() {
            return null;
        }
    }

    /* renamed from: c */
    public static final boolean m34557c(long j14) {
        return ((double) C21067m.m61968i(j14)) >= 0.5d && ((double) C21067m.m61966g(j14)) >= 0.5d;
    }

    @NotNull
    /* renamed from: d */
    public static final AsyncImagePainter m34558d(Object obj, @NotNull InterfaceC29139e interfaceC29139e, Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1, Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function12, InterfaceC3323l interfaceC3323l, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12197N(-2020614074);
        if ((i16 & 4) != 0) {
            function1 = AsyncImagePainter.INSTANCE.m34538a();
        }
        if ((i16 & 8) != 0) {
            function12 = null;
        }
        if ((i16 & 16) != 0) {
            interfaceC3323l = InterfaceC3323l.INSTANCE.m14107e();
        }
        if ((i16 & 32) != 0) {
            i14 = InterfaceC26244f.INSTANCE.m77897b();
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2020614074, i15, -1, "coil.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:131)");
        }
        C57178i c57178iM34598e = C8513l.m34598e(obj, interfaceC3048a, 8);
        m34562h(c57178iM34598e);
        interfaceC3048a.mo12197N(-492369756);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new AsyncImagePainter(c57178iM34598e, interfaceC29139e);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        AsyncImagePainter asyncImagePainter = (AsyncImagePainter) objMo12199O;
        asyncImagePainter.m34527K(function1);
        asyncImagePainter.m34523F(function12);
        asyncImagePainter.m34520C(interfaceC3323l);
        asyncImagePainter.m34521D(i14);
        asyncImagePainter.m34524H(((Boolean) interfaceC3048a.mo12231e(C3518q1.m15205a())).booleanValue());
        asyncImagePainter.m34522E(interfaceC29139e);
        asyncImagePainter.m34525I(c57178iM34598e);
        asyncImagePainter.mo6433b();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return asyncImagePainter;
    }

    /* renamed from: e */
    public static final Size m34559e(long j14) {
        if (j14 == C21067m.INSTANCE.m61974a()) {
            return Size.f237228d;
        }
        if (!m34557c(j14)) {
            return null;
        }
        float fM61968i = C21067m.m61968i(j14);
        AbstractC59710c abstractC59710cM186672a = (Float.isInfinite(fM61968i) || Float.isNaN(fM61968i)) ? AbstractC59710c.b.f237215a : C59708a.m186672a(C38171b.m114355d(C21067m.m61968i(j14)));
        float fM61966g = C21067m.m61966g(j14);
        return new Size(abstractC59710cM186672a, (Float.isInfinite(fM61966g) || Float.isNaN(fM61966g)) ? AbstractC59710c.b.f237215a : C59708a.m186672a(C38171b.m114355d(C21067m.m61966g(j14))));
    }

    /* renamed from: f */
    public static final Void m34560f(String str, String str2) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + str2);
    }

    /* renamed from: g */
    public static /* synthetic */ Void m34561g(String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "If you wish to display this " + str + ", use androidx.compose.foundation.Image.";
        }
        return m34560f(str, str2);
    }

    /* renamed from: h */
    public static final void m34562h(C57178i c57178i) {
        Object data = c57178i.getData();
        if (data instanceof C57178i.a) {
            m34560f("ImageRequest.Builder", "Did you forget to call ImageRequest.Builder.build()?");
            throw new KotlinNothingValueException();
        }
        if (data instanceof InterfaceC3155b1) {
            m34561g("ImageBitmap", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (data instanceof C33471b) {
            m34561g("ImageVector", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (data instanceof AbstractC31158c) {
            m34561g("Painter", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (c57178i.getTarget() != null) {
            throw new IllegalArgumentException("request.target must be null.");
        }
    }
}
