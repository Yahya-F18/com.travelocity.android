package xk0;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.checkout.CheckoutIdentifiers;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.checkout.presentation.C8940p;
import com.p063eg.checkout.presentation.webview.CheckoutWebViewFragment;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lk0.C44154b;

/* compiled from: CheckoutWebViewComponent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, m122960d2 = {"", "url", "Lcom/eg/checkout/presentation/p;", "activityViewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lcom/eg/checkout/presentation/p;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;", "checkoutIdentifiers", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xk0.c */
/* loaded from: classes17.dex */
public final class C83129c {

    /* compiled from: CheckoutWebViewComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xk0.c$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, C44154b> {

        /* renamed from: d */
        public static final a f343184d = new a();

        public a() {
            super(3, C44154b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/eg/checkout/databinding/CkoWebViewLayoutBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ C44154b invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m262342r(layoutInflater, viewGroup, bool.booleanValue());
        }

        /* renamed from: r */
        public final C44154b m262342r(LayoutInflater p04, ViewGroup viewGroup, boolean z14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return C44154b.m138989c(p04, viewGroup, z14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m262338c(@org.jetbrains.annotations.NotNull final java.lang.String r11, final com.p063eg.checkout.presentation.C8940p r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14, final int r15) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xk0.C83129c.m262338c(java.lang.String, com.eg.checkout.presentation.p, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final CheckoutIdentifiers m262339d(InterfaceC53426d3<CheckoutIdentifiers> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: e */
    public static final Unit m262340e(String str, InterfaceC53426d3 interfaceC53426d3, C44154b AndroidViewBinding) {
        Intrinsics.checkNotNullParameter(AndroidViewBinding, "$this$AndroidViewBinding");
        ((CheckoutWebViewFragment) AndroidViewBinding.f177045b.getFragment()).m35666e(str, m262339d(interfaceC53426d3).getUpsellOptions());
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m262341f(String str, C8940p c8940p, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m262338c(str, c8940p, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
