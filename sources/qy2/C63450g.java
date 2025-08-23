package qy2;

import android.webkit.JavascriptInterface;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wx2.C81041b;
import wx2.EnumC81040a;

/* compiled from: WebViewInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lqy2/g;", "", "Ln0/i1;", "", "titleState", "Lkotlin/Function0;", "", "onDismiss", "<init>", "(Ln0/i1;Lkotlin/jvm/functions/Function0;)V", GrowthMobileProviderImpl.MESSAGE, "postMessage", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "b", "Lkotlin/jvm/functions/Function0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qy2.g */
/* loaded from: classes2.dex */
public final class C63450g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> titleState;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onDismiss;

    public C63450g(@NotNull InterfaceC53449i1<String> titleState, @NotNull Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(titleState, "titleState");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.titleState = titleState;
        this.onDismiss = onDismiss;
    }

    @JavascriptInterface
    public final void postMessage(@NotNull String message) {
        AbstractC19433k abstractC19433kM53965D;
        AbstractC19433k abstractC19433kM53965D2;
        AbstractC19433k abstractC19433kM53965D3;
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            C19435m c19435m = (C19435m) new C19427e().m53906l(message, C19435m.class);
            Boolean boolValueOf = null;
            String strMo53949o = (c19435m == null || (abstractC19433kM53965D3 = c19435m.m53965D("title")) == null) ? null : abstractC19433kM53965D3.mo53949o();
            if (c19435m != null && (abstractC19433kM53965D2 = c19435m.m53965D("close")) != null) {
                boolValueOf = Boolean.valueOf(abstractC19433kM53965D2.mo53945b());
            }
            if (c19435m != null && (abstractC19433kM53965D = c19435m.m53965D("payload")) != null) {
                abstractC19433kM53965D.mo53949o();
            }
            if (strMo53949o != null) {
                this.titleState.setValue(strMo53949o);
            } else {
                if (boolValueOf == null || !boolValueOf.booleanValue()) {
                    return;
                }
                this.onDismiss.invoke();
            }
        } catch (Exception e14) {
            C81041b c81041b = C81041b.f334779a;
            EnumC81040a enumC81040a = EnumC81040a.f334775g;
            String message2 = e14.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            c81041b.m256330d(enumC81040a, "WebViewInterceptor:postMessage", message2, C41076s.m123584f(TuplesKt.m122991a("payload", message)));
        }
    }
}
