package p443n8;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p339j8.C36227b;
import p402l8.C43230d;
import p402l8.C43237k;
import p402l8.C43240n;
import p402l8.InterfaceC43229c;
import p402l8.WindowMetrics;

/* compiled from: ExtensionsWindowLayoutInfoAdapter.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ln8/f;", "", "<init>", "()V", "Ll8/l;", "windowMetrics", "Landroidx/window/extensions/layout/FoldingFeature;", "oemFeature", "Ll8/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll8/l;Landroidx/window/extensions/layout/FoldingFeature;)Ll8/c;", "Landroid/content/Context;", "context", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "info", "Ll8/k;", "b", "(Landroid/content/Context;Landroidx/window/extensions/layout/WindowLayoutInfo;)Ll8/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll8/l;Landroidx/window/extensions/layout/WindowLayoutInfo;)Ll8/k;", "Lj8/b;", "bounds", "", "d", "(Ll8/l;Lj8/b;)Z", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n8.f */
/* loaded from: classes12.dex */
public final class C53846f {

    /* renamed from: a */
    @NotNull
    public static final C53846f f215854a = new C53846f();

    /* renamed from: a */
    public final InterfaceC43229c m168745a(@NotNull WindowMetrics windowMetrics, @NotNull FoldingFeature oemFeature) {
        C43230d.b bVarM136421a;
        InterfaceC43229c.c cVar;
        Intrinsics.checkNotNullParameter(windowMetrics, "windowMetrics");
        Intrinsics.checkNotNullParameter(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            bVarM136421a = C43230d.b.INSTANCE.m136421a();
        } else {
            if (type != 2) {
                return null;
            }
            bVarM136421a = C43230d.b.INSTANCE.m136422b();
        }
        int state = oemFeature.getState();
        if (state == 1) {
            cVar = InterfaceC43229c.c.f172822c;
        } else {
            if (state != 2) {
                return null;
            }
            cVar = InterfaceC43229c.c.f172823d;
        }
        Rect bounds = oemFeature.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "oemFeature.bounds");
        if (!m168748d(windowMetrics, new C36227b(bounds))) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds2, "oemFeature.bounds");
        return new C43230d(new C36227b(bounds2), bVarM136421a, cVar);
    }

    @NotNull
    /* renamed from: b */
    public final C43237k m168746b(@NotNull Context context, @NotNull WindowLayoutInfo info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        if (Build.VERSION.SDK_INT >= 30) {
            return m168747c(C43240n.f172870b.mo136452a(context), info);
        }
        if (context instanceof Activity) {
            return m168747c(C43240n.f172870b.mo136453b((Activity) context), info);
        }
        throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
    }

    @NotNull
    /* renamed from: c */
    public final C43237k m168747c(@NotNull WindowMetrics windowMetrics, @NotNull WindowLayoutInfo info) {
        InterfaceC43229c interfaceC43229cM168745a;
        Intrinsics.checkNotNullParameter(windowMetrics, "windowMetrics");
        Intrinsics.checkNotNullParameter(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        Intrinsics.checkNotNullExpressionValue(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                C53846f c53846f = f215854a;
                Intrinsics.checkNotNullExpressionValue(feature, "feature");
                interfaceC43229cM168745a = c53846f.m168745a(windowMetrics, feature);
            } else {
                interfaceC43229cM168745a = null;
            }
            if (interfaceC43229cM168745a != null) {
                arrayList.add(interfaceC43229cM168745a);
            }
        }
        return new C43237k(arrayList);
    }

    /* renamed from: d */
    public final boolean m168748d(WindowMetrics windowMetrics, C36227b bounds) {
        Rect rectM136451a = windowMetrics.m136451a();
        if (bounds.m108351e()) {
            return false;
        }
        if (bounds.m108350d() != rectM136451a.width() && bounds.m108347a() != rectM136451a.height()) {
            return false;
        }
        if (bounds.m108350d() >= rectM136451a.width() || bounds.m108347a() >= rectM136451a.height()) {
            return (bounds.m108350d() == rectM136451a.width() && bounds.m108347a() == rectM136451a.height()) ? false : true;
        }
        return false;
    }
}
