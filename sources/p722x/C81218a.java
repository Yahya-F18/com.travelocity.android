package p722x;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p050c1.C7329b;
import p050c1.C7336i;
import p423m3.C46081r;
import p501p1.C59272i;
import p501p1.InterfaceC59266g;

/* compiled from: DragAndDropRequestPermission.android.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lp1/g;", "Lc1/b;", "event", "", "b", "(Lp1/g;Lc1/b;)V", "Landroid/content/ClipData;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/ClipData;)Z", "Landroid/view/View;", "view", "Landroid/app/Activity;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/View;)Landroid/app/Activity;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x.a */
/* loaded from: classes.dex */
public final class C81218a {
    /* renamed from: a */
    public static final boolean m256773a(ClipData clipData) {
        int itemCount = clipData.getItemCount();
        for (int i14 = 0; i14 < itemCount; i14++) {
            Uri uri = clipData.getItemAt(i14).getUri();
            if (uri != null && Intrinsics.m123810e(uri.getScheme(), "content")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final void m256774b(@NotNull InterfaceC59266g interfaceC59266g, @NotNull C7329b c7329b) {
        Activity activityM256775c;
        if (m256773a(C7336i.m30907b(c7329b).getClipData()) && interfaceC59266g.getNode().getIsAttached() && (activityM256775c = m256775c(C59272i.m185276a(interfaceC59266g))) != null) {
            C46081r.m145384a(activityM256775c, C7336i.m30907b(c7329b));
        }
    }

    /* renamed from: c */
    public static final Activity m256775c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
