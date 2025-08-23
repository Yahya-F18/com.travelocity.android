package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: AffiliateUploadVideoHome.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rj1.g3 */
/* loaded from: classes18.dex */
public final class C65525g3 {

    /* renamed from: a */
    @NotNull
    public static final C65525g3 f262559a = new C65525g3();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f262560b = C76975c.m241306c(-608082538, false, a.f262561d);

    /* compiled from: AffiliateUploadVideoHome.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj1.g3$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f262561d = new a();

        /* renamed from: a */
        public final void m205009a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-608082538, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.ComposableSingletons$AffiliateUploadVideoHomeKt.lambda-1.<anonymous> (AffiliateUploadVideoHome.kt:62)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m205009a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m205008a() {
        return f262560b;
    }
}
