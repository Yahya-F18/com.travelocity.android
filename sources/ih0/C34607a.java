package ih0;

import android.content.Context;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ScrollView;
import bf0.InterfaceC6449b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p423m3.InterfaceC46070o0;
import xh0.C82989s;
import xh0.InterfaceC82974d;

/* compiled from: AndroidActionTrackingStrategy.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0018R\u0014\u0010!\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u00020\u0016*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0018¨\u0006$"}, m122960d2 = {"Lih0/a;", "Lxh0/d;", "<init>", "()V", "Lbf0/b;", "sdkCore", "Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lbf0/b;Landroid/content/Context;)V", "unregister", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "", "x", "y", "Lxh0/s;", "b", "(Landroid/view/View;FF)Lxh0/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "h", "(Landroid/view/View;)Z", "", "container", "e", "(Landroid/view/View;FF[I)Z", "g", PhoneLaunchActivity.TAG, "d", "[I", "coordinatesContainer", "i", "isVisible", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ih0.a */
/* loaded from: classes17.dex */
public final class C34607a implements InterfaceC82974d {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final int[] coordinatesContainer = new int[2];

    @Override // xh0.InterfaceC82974d
    /* renamed from: a */
    public C82989s mo103099a(@NotNull View view, float x14, float y14) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (m103101e(view, x14, y14, this.coordinatesContainer) && m103103g(view)) {
            return new C82989s(new WeakReference(view), null, 2, null);
        }
        return null;
    }

    @Override // xh0.InterfaceC82974d
    /* renamed from: b */
    public C82989s mo103100b(@NotNull View view, float x14, float y14) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (m103101e(view, x14, y14, this.coordinatesContainer) && m103104h(view)) {
            return new C82989s(new WeakReference(view), null, 2, null);
        }
        return null;
    }

    @Override // xh0.InterfaceC82987q
    /* renamed from: c */
    public void mo95029c(@NotNull InterfaceC6449b sdkCore, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: e */
    public final boolean m103101e(View view, float x14, float y14, int[] container) {
        view.getLocationInWindow(container);
        int i14 = container[0];
        int i15 = container[1];
        return x14 >= ((float) i14) && x14 <= ((float) (i14 + view.getWidth())) && y14 >= ((float) i15) && y14 <= ((float) (i15 + view.getHeight()));
    }

    /* renamed from: f */
    public final boolean m103102f(View view) {
        return InterfaceC46070o0.class.isAssignableFrom(view.getClass()) || AbsListView.class.isAssignableFrom(view.getClass()) || ScrollView.class.isAssignableFrom(view.getClass());
    }

    /* renamed from: g */
    public final boolean m103103g(View view) {
        return m103105i(view) && m103102f(view);
    }

    /* renamed from: h */
    public final boolean m103104h(View view) {
        return view.isClickable() && m103105i(view);
    }

    /* renamed from: i */
    public final boolean m103105i(View view) {
        return view.getVisibility() == 0;
    }

    @Override // xh0.InterfaceC82987q
    public void unregister(Context context) {
    }
}
