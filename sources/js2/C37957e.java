package js2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import z20.SponsoredContentAdBadge;

/* compiled from: HelperUtils.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0006*\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000b\"\u001b\u0010\u0011\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Ll2/h;", "currentwidth", "", "e", "(F)Z", "Lz20/x1;", "", "b", "(Lz20/x1;)Ljava/lang/String;", "", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/google/gson/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/google/gson/e;", "gson", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: js2.e */
/* loaded from: classes2.dex */
public final class C37957e {

    /* renamed from: a */
    @NotNull
    public static final Lazy f146010a = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: js2.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C37957e.m113774d();
        }
    });

    @NotNull
    /* renamed from: b */
    public static final String m113772b(SponsoredContentAdBadge sponsoredContentAdBadge) {
        String text;
        String accessibility = sponsoredContentAdBadge != null ? sponsoredContentAdBadge.getAccessibility() : null;
        return (accessibility == null || accessibility.length() == 0) ? (sponsoredContentAdBadge == null || (text = sponsoredContentAdBadge.getText()) == null) ? "" : text : accessibility;
    }

    @NotNull
    /* renamed from: c */
    public static final C19427e m113773c() {
        return (C19427e) f146010a.getValue();
    }

    /* renamed from: d */
    public static final C19427e m113774d() {
        return new C19427e();
    }

    /* renamed from: e */
    public static final boolean m113775e(float f14) {
        return C42759h.m134761m(f14, C42759h.m134762p((float) 600)) > 0;
    }

    @NotNull
    /* renamed from: f */
    public static final String m113776f(Object obj) {
        String strM53917x = m113773c().m53917x(obj);
        return strM53917x == null ? "{}" : strM53917x;
    }
}
